# 🇸🇦 RegRadar — Saudi Regulation Intelligence Platform

> Automatically monitors Saudi government websites (ZATCA, MISA) for regulatory updates, enriches them with AI-powered English summaries, and serves them via REST API to a React dashboard.

## 🚀 Live Demo
- Frontend: [Coming Soon]
- Backend API: [Coming Soon]

## 🎯 What Problem Does It Solve?

600+ international companies have set up regional HQs in Riyadh under Vision 2030. Every company must comply with regulations from ZATCA (tax authority), MISA (investment ministry), and other Saudi government bodies — all published in Arabic.

**RegRadar solves this by:**
- Automatically scraping Saudi government websites every 6 hours
- Using AI (Groq LLaMA) to translate and summarize regulations in plain English
- Assigning urgency scores (1-10) and sector tags (Fintech, Healthcare, etc.)
- Exposing everything via REST API consumed by a React dashboard

## 🏗️ Architecture


## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 25, Spring Boot 4.0 |
| Database | PostgreSQL 18 |
| AI | Groq API (LLaMA 3.1) |
| Frontend | React 18, Tailwind CSS |
| Scraping | Jsoup |
| ORM | Spring Data JPA / Hibernate |

## 📦 Project Structure

## 🚀 Getting Started

### Prerequisites
- Java 25+
- PostgreSQL 18+
- Node.js 22+
- Groq API key (free at console.groq.com)

### Backend Setup

```bash
# 1. Create PostgreSQL database
psql -U postgres
CREATE DATABASE regradar_db;

# 2. Configure application.yaml
spring.datasource.url=jdbc:postgresql://localhost:5432/regradar_db
spring.datasource.password=YOUR_PASSWORD
groq.api.key=YOUR_GROQ_KEY

# 3. Run Spring Boot
./mvnw spring-boot:run
```

### Frontend Setup

```bash
cd regradar-frontend
npm install
npm start
```

### API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/regulations` | Get all regulations |
| POST | `/api/regulations` | Save a regulation |
| POST | `/api/regulations/scrape` | Trigger manual scrape |

## 🎯 Target Market

This tool is built for companies entering Saudi Arabia under Vision 2030 — specifically:
- International firms setting up Riyadh HQ
- Fintech startups seeking SAMA sandbox approval
- Healthcare companies navigating MOH regulations
- Any business needing ZATCA/MISA compliance monitoring

## 👨‍💻 Built By

Mohammad Farhan — Java Backend Developer
- B.Tech in Cloud Computing & Cybersecurity
- Building for the Saudi tech market

---

*Built with ❤️ for Vision 2030*