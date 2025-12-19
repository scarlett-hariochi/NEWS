# NEWS – ICU Patient Monitoring System

This project is a **console-based Java application** designed to simulate an ICU (Intensive Care Unit) patient monitoring system using the **NEWS (National Early Warning Score)** methodology.

The system allows healthcare staff to register patients, record clinical assessments, calculate risk scores, track patient evolution, and safely manage ICU admissions and discharges.

---

## 🩺 Features

- Admit new patients into ICU beds
- Register clinical parameters and calculate NEWS score
- Automatically classify patient risk level
- View patient score history
- Monitor patient clinical evolution
- Discharge patients
- Console-based interactive menu
- Unit tests for core logic

---

## 🛠️ Technologies Used

- **Java 17**
- **Maven**
- **JUnit 5**
- **IntelliJ IDEA**

---

## 📁 Project Structure

src
├── main
│ └── java
│ └── org.example
│ ├── app → Main class
│ ├── icu → Application menu and control
│ ├── model → Entities (Patient, Score, Parameters, RiskLevel)
│ ├── service → Calculation logic (Calculator)
│ ├── observer → System observer
│ └── util → Utilities (DateUtil)
└── test
└── java
└── org.example
├── service → Calculator tests
└── util → DateUtil tests

