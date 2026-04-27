# ⌚ BalanceBit — Activity Tracker UML Design & Java Implementation

A **full UML system design and Java implementation** for BalanceBit — a wearable activity tracking desktop application that syncs with a wrist device, stores records locally and in the cloud via PostgreSQL, and communicates via SMTP. The project includes a class diagram, state machine, deployment diagram, Java source code, and JUnit unit tests.

---

## 📋 System Overview

BalanceBit is a Windows desktop application (`balanceBit.exe`) that:
- Records daily activities classified as `working`, `off`, or `holidays`
- Syncs data with a wrist wearable device
- Stores data locally (SQLite) and in cloud storage (PostgreSQL via DB_Server)
- Sends notifications via SMTP (hMailServer)
- Tracks achievements, groups, and member accounts

---

## 🏗️ Class Design

| Class | Description |
|-------|-------------|
| `Member` | Core user entity — profile, account, group membership |
| `Account` | Authentication and account management |
| `Activity` | A logged activity — start time, end time, type, unique ID |
| `DailyRecord` | Aggregated daily list of activities — validates and stores entries |
| `Achievement` | Earned milestones based on activity targets |
| `Group` | Social grouping for shared tracking |
| `Email` | Email notification entity |
| `Controller` | Main application controller |
| `IRecordsSubsystem` | Interface for records management |
| `IDatabaseConnector` | Interface for database connectivity |
| `SQLiteConnector` | Local SQLite database implementation |
| `CloudController` | Manages iCloud/cloud synchronisation |
| `iCloud` | Cloud storage backend |

---

## 🔄 State Machine

Models the lifecycle of a `DailyRecord` — transitioning from `Empty` (no activities) through `WithActivities` (activities logged) to `Archiving` (end-of-day archival process).

---

## 🖥️ Deployment Diagram

| Node | Description |
|------|-------------|
| `Desktop Device` | Windows 10 — runs `balanceBit.exe`, connects to local DB |
| `DB_Server (VM)` | Windows Server + Xen v6.5 hypervisor — hosts PostgreSQL 14.0 + `BalanceBit.DBF` |
| `Wrist Device` | Wearable — runs wrist software, syncs with desktop app |
| `SMTP Server` | Windows Server + hMailServer — handles email notifications |

**Protocols:**
- `PostgresProtocol` — Desktop ↔ Local DB and Desktop ↔ Cloud DB
- `SMTP Protocol` — BalanceBit Software ↔ hMailServer

---

## ☕ Java Implementation

### `DailyRecord.java`

Core class implementing activity logging with three validation rules:

| Validation | Rule |
|-----------|------|
| Time order | `startT` must not be greater than `endT` |
| Valid type | Must be `"working"`, `"off"`, or `"holidays"` |
| Unique ID | `activityID` must not already exist in the record |

```java
public Activity addActivity(String startT, String endT, String type, long activityID)
```
Returns the new `Activity` object on success, or `null` if any validation fails.

---

## 🧪 JUnit Tests (`DailyRecordTest.java`)

| Test | Scenario | Expected |
|------|----------|----------|
| `testAddActivity_ValidParameters` | Valid time, type, and unique ID | `assertNotNull` |
| `testAddActivity_InvalidTimeOrder` | `endT` before `startT` | `assertNull` |
| `testAddActivity_InvalidType` | Unknown activity type | `assertNull` |
| `testAddActivity_NonUniqueID` | Duplicate `activityID` | `assertNull` |

---

## 📁 Project Structure

```
balancebit-app/
├── README.md
├── .gitignore
├── .gitattributes
├── src/
│   ├── main/java/
│   │   └── DailyRecord.java         # Core activity record class
│   └── test/java/
│       └── DailyRecordTest.java     # JUnit 4 unit tests
└── docs/
    └── diagrams/
        ├── class-diagram.svg            # Class diagram (open in browser)
        ├── deployment-diagram.svg       # Deployment diagram (open in browser)
        ├── state-machine-diagram.svg    # State machine diagram (open in browser)
        └── balancebit.vpp              # Visual Paradigm source file
```

---

## 🚀 Getting Started

### Compile & Run Tests
```bash
# Compile
javac -cp .:junit.jar src/main/java/DailyRecord.java src/test/java/DailyRecordTest.java

# Run tests
java -cp .:junit.jar:hamcrest.jar org.junit.runner.JUnitCore DailyRecordTest
```

### Requirements
- Java 8+
- JUnit 4

---

## 🛠️ Tech Stack

| Tool | Purpose |
|------|---------|
| Java | Core implementation language |
| JUnit 4 | Unit testing framework |
| PostgreSQL 14.0 | Cloud database (DB_Server) |
| SQLite | Local database |
| hMailServer | SMTP email server |
| Visual Paradigm | UML diagram design |

---

## 👤 Author

**Hashir Tariq** — Software Engineering / Java Development / System Design  
*Created: January 2024*

---

## 📄 License

MIT License — Open for educational and portfolio reference.
