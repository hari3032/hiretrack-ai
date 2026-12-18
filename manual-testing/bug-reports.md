# Bug Report Template + Sample Bug Reports

## Template
- **Bug ID:**
- **Title:**
- **Module:**
- **Severity:** Critical / High / Medium / Low
- **Priority:** High / Medium / Low
- **Environment:** Browser, frontend URL, backend mode (live/demo)
- **Steps to reproduce:**
- **Expected result:**
- **Actual result:**
- **Screenshot/video:**
- **Status:** New -> Assigned -> Open -> Fixed -> Retest -> Closed / Reopened

---

## Sample Bug 1
- **Bug ID:** HT-BUG-001
- **Title:** Skill match does not recognise "ReactJS" alias for "React.js"
- **Module:** Skill Match
- **Severity:** Medium | **Priority:** High
- **Steps:** Candidate skills "ReactJS", job skills "React.js", Compute Match.
- **Expected:** Counted as matched skill.
- **Actual:** Shown under missing skills (before alias fix).
- **Status:** Fixed -> Retest -> Closed (alias map added in SkillMatchService + skillMatch.js)

## Sample Bug 2
- **Bug ID:** HT-BUG-002
- **Title:** Pipeline card count changes after moving stage
- **Module:** Pipeline
- **Severity:** High | **Priority:** High
- **Steps:** Note total cards, move one card forward, recount.
- **Expected:** Total cards remain the same.
- **Actual:** Duplicate card appeared (before state-update fix).
- **Status:** Fixed -> Retest -> Closed (covered by PipelineTest assertion)

## Sample Bug 3
- **Bug ID:** HT-BUG-003
- **Title:** Mock test timer continues after submission
- **Module:** Mock Tests
- **Severity:** Low | **Priority:** Medium
- **Steps:** Start test, submit, observe timer.
- **Expected:** Timer stops after submission.
- **Actual:** Timer kept counting (before effect cleanup fix).
- **Status:** Fixed -> Retest -> Closed
