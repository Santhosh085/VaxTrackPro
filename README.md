
# VaxTrack Pro — Vaccine Clinic Management System

> **Full-Stack Web Application** | Spring Boot 3 · ReactJS · MySQL · Docker · CI/CD

[![Live Demo](https://img.shields.io/badge/Live%20Demo-Vercel-black?style=flat-square&logo=vercel)](https://vaccine-system-beta.vercel.app)
[![Backend](https://img.shields.io/badge/API-Render-blue?style=flat-square)](https://hethongquanlytiemchungvaccine.onrender.com)
[![CI/CD](https://img.shields.io/badge/CI%2FCD-GitHub%20Actions-green?style=flat-square&logo=github)](https://github.com/Santhosh085/VaxTrackPro/actions)

---

## 📌 Project Overview

**VaxTrack Pro** is a secure, scalable full-stack platform for managing vaccine clinic operations — built to replace manual paper-based workflows with a centralized digital system.

The system handles end-to-end clinic operations across three core pillars:
- **Clinical Management** — Electronic health records, vaccination scheduling, and post-vaccination monitoring
- **Inventory & Logistics** — Real-time vaccine stock tracking, batch management, and supplier coordination
- **Financial Operations** — Automated invoice generation, revenue reporting, and transaction reconciliation

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| **Backend** | Spring Boot 3, Java 21, Spring Security, JWT |
| **Frontend** | ReactJS, Vite, Tailwind CSS |
| **Database** | MySQL (TiDB Cloud — Distributed SQL) |
| **ORM** | Spring Data JPA + Hibernate |
| **Auth** | JWT (Access + Refresh Token), RBAC |
| **Testing** | JUnit 5, Mockito, H2 (in-memory) |
| **DevOps** | Docker, Docker Compose, GitHub Actions (CI/CD) |
| **Deployment** | Vercel (Frontend), Render (Backend) |

---

## ✨ Key Features

### 🔐 Role-Based Access Control (6 Roles)
- **Administrator** — Full system control, user management
- **Inventory Manager** — Stock tracking, import/export operations
- **Finance Staff** — Invoice management, revenue analytics
- **Medical Staff** — Patient records, prescription, vaccination
- **Customer Support** — Appointment reminders, client consultation
- **Customer** — Online registration, personal health records

### 🏥 Clinical Module
- Electronic Medical Records (EMR) with full vaccination history
- Automated follow-up scheduling and appointment reminders
- Post-vaccination reaction tracking per vaccine batch

### 📦 Inventory Module
- Real-time vaccine stock dashboard with multi-filter search
- Auto-generates financial invoice on stock import
- Export quantity validation — prevents over-dispensing

### 💰 Finance Module
- Automatic invoice creation linked to inventory and patient billing
- Periodic revenue and supplier debt reports
- Digital receipt generation post-vaccination

### 🔒 Security Architecture
- JWT-based stateless authentication (Access + Refresh tokens)
- `JwtAuthenticationFilter` validates every incoming request
- `@PreAuthorize` annotation-based method-level authorization
- Centralized error handling with standardized error codes (1009–1017)

---

## 🏗️ Architecture
