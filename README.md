# 🎬 ScreenMatch

A Java application built with **Java 17** and **Spring Boot** that consumes data from the **OMDb API** to search for TV series, retrieve seasons and episodes, persist data in a database, and perform queries using **Spring Data JPA**.

This project was developed during the Java learning path at Alura to practice REST API consumption, JSON deserialization, object-oriented programming, database persistence, Spring Data JPA, and Java Streams.

---

## ✨ Features

- 🔍 Search TV series by title using the OMDb API
- 🌐 Consume data from the OMDb API
- 📄 Deserialize JSON responses into Java objects using Jackson
- 📺 Search and retrieve seasons and episodes
- 💾 Persist searched series and episodes in a database
- 📋 List all searched series
- 🔎 Search series by title
- 🎭 Search series by cast member and minimum rating
- ⭐ Search the Top 5 series by rating
- 🏷️ Search series by category/genre
- 🔢 Filter series by number of seasons and minimum rating
- 🎬 Search episodes by part of their title
- 🏆 Search the Top 5 episodes from a series
- 📅 Search episodes by release year
- 🔄 Process collections using the Java Streams API

---

## 🛠️ Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- Jackson
- PostgreSQL
- OMDb API

---

## 📚 Concepts Practiced

This project explores several Java and Spring concepts, including:

- Object-Oriented Programming (OOP)
- REST API consumption
- JSON deserialization with Jackson
- Java Records
- Java Streams API
- Lambda Expressions
- `flatMap`
- `Collectors`
- `Comparator`
- `Optional`
- Date manipulation with `LocalDate`
- Spring Data JPA
- Hibernate
- ORM
- Database persistence
- Repository pattern
- Derived query methods
- Custom database queries
- Environment variables for API key management

---

## 🗄️ Database Operations

The application uses **Spring Data JPA** to persist and query series and episode data.

The application supports queries such as:

- Finding series by title
- Finding series by cast member
- Filtering series by rating
- Finding the Top 5 series by rating
- Finding series by genre
- Filtering series by number of seasons and rating
- Finding episodes by title
- Finding the Top 5 episodes from a series
- Finding episodes by release year

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or later
- Maven
- PostgreSQL
- An OMDb API key

### Clone the repository

```bash
git clone https://github.com/clariceregina/screenmatch-cli.git
```

### Configure the database

Create a PostgreSQL database for the application and configure the database connection in your Spring Boot configuration.

### Configure the API key

Get a free API key from:

https://www.omdbapi.com/apikey.aspx

Then configure the environment variable:

```text
OMDB_API_KEY=your_api_key
```

### Run the application

Run the `ScreenmatchApplication` class directly from your IDE.

---

## 📈 Example Output

The application allows users to search for a TV series and displays:

- Search for series
- Search for episodes
- List searched series
- Search series by title
- Search series by cast member
- Search the Top 5 series
- Search series by category
- Filter series by seasons and rating
- Search episodes by title
- Search the Top 5 episodes from a series
- Search episodes by release year

---

## 📸 Preview
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/32d28982-cbc2-4194-9e4d-b3a5f973c762" />
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/b925f2f8-88c4-4386-b753-039684b77b9c" />

---
