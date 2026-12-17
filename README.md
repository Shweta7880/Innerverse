# Innerverse ✦
### Your Personal Space to Write, Reflect & Understand Yourself

Innerverse is an AI-powered personal journaling application designed to help users express their thoughts, understand their emotions, and recognize recurring experiences over time.

Unlike a traditional journaling application, Innerverse goes beyond storing entries. It uses AI-powered emotion analysis and experience-theme detection to help users revisit similar past experiences, reflect on what helped them, and gain a better understanding of their emotional journey.

## ✨ Features

- **Personal Journaling:** Create, view, edit, delete, and search journal entries.
- **AI Emotion Analysis:** Analyze journal entries to identify emotions and estimate model confidence.
- **Experience Theme Detection:** Identify recurring themes such as feeling left behind and comparison with others.
- **Recurring Experience Insights:** Recognize similar experiences across previous journal entries.
- **Similar Past Entries:** Revisit earlier experiences and reflect on what helped at the time.
- **Reflection Support:** Save personal reflections and answers to guided questions.
- **Calendar View:** Explore journal entries by date.
- **Mood Overview:** View emotional summaries and patterns.
- **Weekly and Monthly Insights:** Explore summaries of journal activity over different periods.
- **Dark and Light Themes:** Switch between themes for a comfortable writing experience.
- **Journal Management:** Filter, search, and export journal entries.

## 🛠️ Tech Stack

| Component | Technologies |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java, Spring Boot |
| API | REST APIs |
| ORM | Spring Data JPA, Hibernate |
| Database | H2 Database |
| AI Service | Python, FastAPI |
| Build Tool | Maven |
| Development Tools | IntelliJ IDEA, Git, GitHub |

## 🏗️ Architecture

Innerverse uses a modular architecture with separate responsibilities for the user interface, application backend, database, and AI analysis service.

- **Frontend:** Provides the journaling interface, calendar, insights, and theme controls.
- **Spring Boot Backend:** Handles journal operations, reflections, database interactions, and communication with the AI service.
- **H2 Database:** Stores journal entries and reflection data.
- **Python FastAPI Service:** Processes journal text for AI-based emotion and experience-theme analysis.

## 📂 Project Structure

```text
Innerverse/
│
├── project/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/innerverse/project/
│   │   │   │   ├── Controller/
│   │   │   │   ├── ai/
│   │   │   │   ├── config/
│   │   │   │   ├── dto/
│   │   │   │   ├── entity/
│   │   │   │   ├── model/
│   │   │   │   ├── repository/
│   │   │   │   └── service/
│   │   │   │
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java JDK
- Maven (or the included Maven Wrapper)
- Python 3.11 for the AI service
- A modern web browser
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/Shweta7880/Innerverse.git
cd Innerverse
```

### 2. Start the Spring Boot Backend

```bash
cd project
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend runs at:

`http://localhost:8081`

### 3. Start the AI Service

The Python FastAPI service runs separately on port `8000`.

Start the service using its Python environment and dependencies. The backend communicates with its `/analyze` endpoint.

### 4. Open the Frontend

Open the frontend's `index.html` using a local development server, such as VS Code Live Server, if the frontend files are included in your local project.

Make sure the required backend services are running.

## 🔗 Backend API Endpoints

Base URL: `http://localhost:8081`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/journal` | Create a journal entry |
| GET | `/api/journal` | Retrieve journal entries |
| GET | `/api/journal/{id}` | Retrieve a specific entry |
| PUT | `/api/journal/{id}` | Update a journal entry |
| DELETE | `/api/journal/{id}` | Delete a journal entry |
| GET | `/api/journal/mood/{mood}` | Filter entries by mood |
| GET | `/api

## 📸 Application Screenshots

### Dashboard
![Dashboard](screenshots/dashboard.png)

### Journal History
![Journal History](screenshots/journal%20history.png)

### Calendar
![Calendar](screenshots/calendar.png)

### Mood Overview
![Mood Overview](screenshots/mood%20overview.png)

### Weekly Insights
![Weekly Insights](screenshots/weekly%20insights.png)

### Monthly Insights
![Monthly Insights](screenshots/monthly%20insights.png)

### Recurring Patterns
![Recurring Patterns](screenshots/recurring%20patterns.png)

### Reflection History
![Reflection History](screenshots/reflection%20history.png)