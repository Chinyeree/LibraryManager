# Library Manager

![Java CI](https://github.com/Chinyeree/LibraryManager/actions/workflows/maven.yml/badge.svg)

A JavaFX desktop app for managing a library's book records, backed by a MySQL database. Built as a Coursera course project.

## Features

- View all books in a table
- Add, update and delete books
- Search books by title (case-insensitive)
- Sort books by title
- Input checks and error messages


## Built with

- Java 21
- JavaFX 22.0.2
- MySQL 8 and JDBC (MySQL Connector/J 8.4.0)
- Maven

## Screenshots

### Main Dashboard
<img width="797" height="628" alt="Screenshot 2026-12-29 at 8 01 58 PM" src="https://github.com/user-attachments/assets/f52b8f4a-1ed3-453e-8129-69b214eae226" />


## Setup

You need JDK 21, Maven and a running MySQL 8 server.

### 1. Create the database

From the project folder, in Command Prompt, macOS or Linux:

```bash
mysql -u root -p < schema.sql
```

In PowerShell:

```powershell
mysql -u root -p -e "source schema.sql"
```

**Warning:** this script drops and recreates the `Books`, `Borrowers` and `Loans` tables in `LibraryDB`.

### 2. Set your database - using your dblogin information

The app reads `DB_USER` (default `root`) and `DB_PASSWORD` from environment variables.

```bash
# macOS or Linux
export DB_USER=your_username
export DB_PASSWORD=your_password

# Windows PowerShell
$env:DB_USER="your_username"
$env:DB_PASSWORD="your_password"

# Windows Command Prompt
set DB_USER=your_username
set DB_PASSWORD=your_password
```

### 3. Run the app

```bash
mvn clean javafx:run
```

The app connects to `localhost:3306`.

## Testing

JUnit 5 is used for unit testing the `Book` class.

The test suite currently covers:

- **Book Creation:** Verifies that a book is initialized with the correct ID, title, author, and availability status.
- **Property Updates:** Verifies that book details can be updated correctly.
- **JavaFX Properties:** Checks that the JavaFX properties return the expected values.

To run the tests, execute:

```bash
mvn clean test
```

**Test Results:** 3 tests passed, 0 failures, 0 errors.

## Usage

- **Insert:** Fill in the title and author, set Available, then click Insert.
- **Update:** Select a book, enter all its new details, then click Update.
- **Delete:** Select a book and click Delete. Its loan records are deleted too.
- **Search:** Type part of a title and click Search. Click Refresh to show all books again.
