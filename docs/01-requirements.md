# Company Life Blog: Requirements (version 1)

## Problem
Funny and memorable moments at work are forgotten quickly. There is no single place where colleagues can enjoy them and look back.

## Users
- **Author:** one person, who publishes and manages posts.
- **Visitor:** a colleague who reads posts. The company has 11 workers.

## Success measure
Within one month of launch, at least 6 of the 11 workers have visited the blog at least once.

## User stories

### 1. Publish a post
As the author, I want to publish a post with a title, a story and a photo, so that I capture the moment while it is fresh.
- Title and story are required.
- A photo is optional, and a post has at most one.
- The publication date is recorded automatically.

### 2. See the latest posts
As a visitor, I want to see the newest posts first, so that I know what happened recently.
- If there are no posts, a friendly message is shown.

### 3. Read a post
As a visitor, I want to open a post and see its photo, so that I can enjoy the full story.
- If the post does not exist, a clear "not found" message is shown.

### 4. Edit or delete a post
As the author, I want to edit or delete a post, so that I can fix mistakes or remove something.
- Visitors cannot edit or delete posts.

## Rules
- Only colleagues can access the blog, so everyone must log in.
- People agree before their name or photo is posted.
- A post is removed if someone in it asks.
- Invented names and pictures are used during development.

## Not in version 1 (backlog)
- Comments, and replies to comments
- Reactions, such as like and dislike
- Several photos per post
- Several authors
- Categories, such as "Trips"
