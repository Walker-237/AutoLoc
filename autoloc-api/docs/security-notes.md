# Security notes

## Route rules
Rules are evaluated in order and the first match wins.

| Route | Access |
|---|---|
| `/actuator/health`, `/actuator/prometheus` | public (needed by Prometheus) |
| `/api/public/**` | public |
| `/api/admin/**` | role ADMIN |
| `/api/**` | role USER or ADMIN |
| anything else | authenticated |

Authentication is HTTP Basic. Expected results:

| Request | Anonymous | USER (`student`) | ADMIN (`admin`) |
|---|---|---|---|
| GET /api/public/ping | 200 | 200 | 200 |
| GET /api/hello | 401 | 200 | 200 |
| GET /api/admin/report | 401 | 403 | 200 |

## Questions
**Why must `/api/admin/**` come before `/api/**`?**
Matching stops at the first rule that fits. `/api/**` also matches `/api/admin/report`, so if it came first, a USER would be allowed in and the admin rule would never apply.

**401 vs 403?**
401 means the caller is not authenticated (no or wrong credentials). 403 means the caller is known but does not have the right role.

**Why BCrypt?**
Plain text passwords are exposed if the store leaks. BCrypt is a slow, salted one-way hash, so the same password gives different hashes and brute force is expensive.

**Why in-memory users only for the exercise?**
They are hard-coded, lost on restart, cannot be changed at runtime, and the passwords sit in the source code. Not workable with real users.

**Loading users from MySQL?**
A `User` entity (username, encoded password, role) with a repository, and a custom `UserDetailsService` that loads the user by username and maps the role to a `GrantedAuthority`. The `SecurityFilterChain` stays the same.
