# 🌍 Spring Boot USSD Service Twilio

A lightweight and extensible **USSD backend service** built with **Spring Boot**.  
It handles USSD session logic, parses user input, and responds to gateway requests in the standard `CON`/`END` format.

---

## 🚀 Features

- Built with **Spring Boot 3** and **Java 17+** Twilio**
- Handles USSD requests dynamically via `/ussd/gateway`
- Simple **DTO + Service + Controller** architecture
- Ready for integration with **Africa’s Talking**, **Twilio**, or any telco USSD gateway
- Includes **Swagger/OpenAPI** documentation
- Uses **Spring Data JPA** (no Flyway dependency)

---


---

## ⚙️ Getting Started

### 1️⃣ Prerequisites

- Java 17+
- Maven 3+
- PostgreSQL (or any supported JPA DB)
- Optional: [Ngrok](https://ngrok.com/) (to expose localhost for phone testing)

---

### 2️⃣ Clone the Repository

```bash
git clone https://github.com/Charles-Wambua/springboot-ussd-service.git
cd springboot-ussd-service

```
`{
"sessionId": "123456",
"phoneNumber": "254712345678",
"text": "1",
"serviceCode": "*384*123#"
`}
`````#Response
CON Welcome to USSD Service
1. Register
2. Check Balance
3. Exit

