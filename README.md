# 🏨 Mamboleo Hotel Reservation System

A full-stack hotel booking and management system built with **Spring Boot** (backend) and **React.js** (frontend).

---

## 📁 Project Structure



---

## ⚙️ Tech Stack

**Frontend**
- React.js (with React Router DOM)
- Axios
- React Datepicker
- Tailwind / CSS (custom)

**Backend**
- Spring Boot 3
- Spring Security + JWT
- MySQL (JPA + Hibernate)
- Cloudinary for image uploads
- Lombok

---

## 🚀 Getting Started

### 1️⃣ Clone the repository

```bash
git clone https://github.com/<your-username>/mamboleohotel.git
cd mamboleohotel

2️⃣ Run the Backend (Spring Boot)

cd mamboleo-backend

./mvnw spring-boot:run

The backend runs on: http://localhost:9290

You may need to set your own MySQL credentials in:

src/main/resources/application.properties


3️⃣ Run the Frontend (React)


cd mamboleo-frontend
npm install
npm start

The frontend runs on: http://localhost:5173

🔐 Environment Variables

Create .env files as needed:

Frontend .env

REACT_APP_API_URL=http://localhost:9290/api

Backend application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/mamboleo_hotel_db
spring.datasource.username=root
spring.datasource.password=yourpassword

🧰 Build Commands

Backend: mvn clean package

Frontend: npm run build

🧑‍💻 Author

Nickson Okwemba
Full Stack Developer | Java & React


🪪 License

This project is licensed under the MIT License - see the LICENSE
























