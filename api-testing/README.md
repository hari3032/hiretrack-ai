# HireTrack AI - API Testing (REST Assured + Postman)

## REST Assured suite (Java + TestNG)
- `AuthApiTest` - health, login JWT, wrong password, 401 without token, profile
- `JobAndApplicationApiTest` - pagination, search/filter, create job,
  create application, stage move, pipeline
- `SkillMatchAndChatApiTest` - skill-match %, chatbot reply/mode,
  dashboard/reports, mock questions hide correct answers

Run (backend must be running on http://localhost:8080):
```bash
mvn test
mvn test -DbaseUrl=http://localhost:8080
```

## Postman collection
Import `HireTrack-AI.postman_collection.json` into Postman.
1. Run **Auth > Login (demo candidate)**.
2. Copy `token` from the response into the collection variable `token`.
3. Run the other requests (Jobs, Applications, AI & Skill Match, Mock Tests).
