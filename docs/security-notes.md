# AutoLoc – Security Notes

## Route rules
| Route | Access |
|---|---|
| `/api/public/**` | Everyone (permitAll) |
| `/api/admin/**` | ADMIN only |
| `/api/**` | USER or ADMIN |
| anything else | authenticated |

## Test results (curl, port 8081)
| Request | Anonymous | USER (student) | ADMIN |
|---|---|---|---|
| GET /api/public/ping | 200 | 200 | 200 |
| GET /api/hello | 401 | 200 | 200 |
| GET /api/admin/report | 401 | 403 | 200 |

## Questions
**1. Why must `/api/admin/**` be declared before `/api/**`?**
Spring Security checks rules in order and applies the first match. If `/api/**` came first, `/api/admin/report` would match it and any USER could access admin routes.

**2. 401 Unauthorized vs 403 Forbidden?**
401 = not authenticated (no or wrong credentials). 403 = authenticated, but the role is not allowed (e.g. USER on an admin route).

**3. Why BCrypt instead of plain text?**
BCrypt is a slow, salted one-way hash. If the database leaks, passwords cannot be read directly and brute-forcing is expensive.

**4. Why are in-memory users OK here but not in production?**
They are hard-coded, lost on restart, cannot be managed at runtime and the credentials live in the source code. Fine for a classroom demo only.

**5. What would be needed to load users from MySQL?**
A `User` entity (username, BCrypt password, roles), a `UserRepository` (Spring Data JPA), and a custom `UserDetailsService` that loads the user with `findByUsername` and returns a `UserDetails` object.