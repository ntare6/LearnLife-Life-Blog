# Company Life Blog: Domain Model

## Version 1: Post

| Field | Java type | Required? | Notes |
|---|---|---|---|
| id | `Long` | yes | Unique, created by the system, never changes |
| title | `String` | yes | Two posts may share a title |
| story | `String` | yes | The full text |
| photoFileName | `String` | no | Name of the image file, not the image itself |
| publishedAt | `Instant` | yes | Set by the system, used to show newest first |

## Later (backlog)
Comments and reactions are separate things, not fields of a post, because one post can have many of them.

- A **Post** has many **Comments**.
- A **Comment** can have many replies, and each reply is also a comment.
- A **Post** has many **Reactions**.
