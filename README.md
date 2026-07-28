# 🎬 ScreenMatch

A Java application built with **Java 17** and **Spring Boot** that consumes data from the **OMDb API** to search for TV series, retrieve seasons and episodes, and generate statistics using the Java Streams API.

This project was developed during the Java learning path at Alura to practice REST API consumption, JSON deserialization, and functional programming with modern Java.

---

## ✨ Features

- 🔍 Search TV series by title
- 🌐 Consume data from the OMDb API
- 📄 Deserialize JSON responses into Java objects
- 📺 Display series, seasons, and episodes
- ⭐ Calculate the average rating for each season
- 📊 Generate statistics for episode ratings
- 🔄 Process collections using the Java Streams API

---

## 🛠️ Technologies

- Java 17
- Spring Boot
- Maven
- Jackson
- OMDb API

---

## 📚 Concepts Practiced

This project explores several modern Java concepts, including:

- Object-Oriented Programming (OOP)
- REST API consumption
- JSON deserialization with Jackson
- Java Records
- Streams API
- Lambda Expressions
- `flatMap`
- `Collectors`
- `groupingBy`
- `averagingDouble`
- `DoubleSummaryStatistics`
- `Comparator`
- `Optional`
- Date manipulation with `LocalDate`
- Environment variables for API key management

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or later
- Maven

### Clone the repository

```bash
git clone https://github.com/clariceregina/screenmatch-cli.git
```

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

- Series information
- Seasons
- Episodes
- Average rating by season
- Episode rating statistics (average, highest, lowest, and total rated episodes)

---

## 📸 Preview

<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/1b59eb14-beb7-41a9-a27d-f679bf782d2a" />
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/9b29da62-06a0-43c0-86a8-f2ba0aea4c6e" />

---
