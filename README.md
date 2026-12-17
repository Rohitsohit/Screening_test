# Screening Test – Author History

A small Java program that builds the activity history of an author from the HackerRank mock articles API (`https://jsonmock.hackerrank.com/api/`).

## What it does

For a given username, `getAuthorHistory(author)`:

1. Fetches the author's profile from `article_users` and adds their `about` text, if present.
2. Goes through every page of `articles?author=<name>` and collects each article's `title`, using `story_title` when `title` is missing.
3. Skips null or blank values and returns the list of collected strings.

`Main.main` runs it for the author `epaga` and prints the total and each item.

## Tech

- Java 11+ (`java.net.http.HttpClient`)
- Gradle
- Gson for JSON parsing

## Run

Open the project in IntelliJ IDEA and run `org.example.Main`, or build it from the command line:

```bash
./gradlew build
```
