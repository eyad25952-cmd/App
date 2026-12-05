const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function validProgressPayload(uid, now) {
  return {
    userId: uid,
    displayName: "سارة",
    xp: 20,
    streakDays: 1,
    dailyXp: 20,
    dailyGoalXp: 50,
    dailyWordsReviewed: 2,
    dailyLessonsDone: 1,
    dailyGamesPlayed: 0,
    claimedDailyChallenges: [],
    completedStories: [],
    lastPracticeDate: "2026-11-26",
    completedLessons: ["greetings"],
    masteredWords: ["w_bonjour", "w_merci"],
    favoriteWords: ["w_bonjour"],
    quizzesCompleted: 1,
    createdAt: now,
    updatedAt: now,
  };
}

test("Unauthenticated user: cannot read or write user progress or customWords", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).set(validProgressPayload(ALICE_UID, past)));
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("customWords").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("customWords").doc("w1").set({
      userId: ALICE_UID,
      french: "Bonjour",
      arabic: "صباح الخير",
      mastered: false,
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("Authenticated owner: valid UserProgress create and partial update succeed", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProgressPayload(ALICE_UID, created))
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).get()
  );

  // Partial update of progress, daily challenges, and completed stories while preserving createdAt & userId
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 70,
      dailyXp: 70,
      dailyWordsReviewed: 5,
      dailyGamesPlayed: 1,
      claimedDailyChallenges: ["2026-11-26:daily_words_5"],
      completedStories: ["story_boulangerie"],
      masteredWords: ["w_bonjour", "w_merci", "w_salut"],
      quizzesCompleted: 2,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost field on update (Shadow Update Test)
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject createdAt modification
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject negative XP
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: -10,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 60,
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Authenticated owner: CustomWord CRUD without id field succeeds and rejects invalid payloads", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);
  const wordsCol = aliceDb.collection("users").doc(ALICE_UID).collection("customWords");

  // Create without optional phonetic/note (nulls omitted)
  await assertSucceeds(
    wordsCol.doc("word_1").set({
      userId: ALICE_UID,
      french: "S'il vous plaît",
      arabic: "من فضلك",
      mastered: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Create with optional phonetic and note
  await assertSucceeds(
    wordsCol.doc("word_2").set({
      userId: ALICE_UID,
      french: "À bientôt",
      arabic: "أراك قريباً",
      phonetic: "آ بيانتو",
      note: "للوداع اللطيف",
      mastered: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  // List own customWords
  await assertSucceeds(wordsCol.get());

  // Partial update
  await assertSucceeds(
    wordsCol.doc("word_1").update({
      mastered: true,
      note: "تُقال باحترام",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject @DocumentId 'id' inside document payload
  await assertFails(
    wordsCol.doc("word_3").set({
      id: "word_3",
      userId: ALICE_UID,
      french: "Merci",
      arabic: "شكراً",
      mastered: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Reject oversized French string (> 120 chars)
  await assertFails(
    wordsCol.doc("word_4").set({
      userId: ALICE_UID,
      french: "a".repeat(121),
      arabic: "نص طويل",
      mastered: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Delete own word
  await assertSucceeds(wordsCol.doc("word_1").delete());
});

test("Cross-user isolation: Alice cannot read, list, create, update, or delete Bob's data", async () => {
  const past = new Date(Date.now() - 5000);
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const bobDb = ctx.firestore();
    await bobDb.collection("users").doc(BOB_UID).set(validProgressPayload(BOB_UID, past));
    await bobDb.collection("users").doc(BOB_UID).collection("customWords").doc("bob_w1").set({
      userId: BOB_UID,
      french: "Pardon",
      arabic: "عذراً",
      mastered: false,
      createdAt: past,
      updatedAt: past,
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).update({ xp: 999, updatedAt: past }));
  await assertFails(aliceDb.collection("users").doc(BOB_UID).delete());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("customWords").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("customWords").doc("bob_w1").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("customWords").doc("bob_w1").delete());
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set(validProgressPayload(BOB_UID, past))
  );
});
