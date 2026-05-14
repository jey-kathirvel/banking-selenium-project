# 🏦 Banking UI Selenium Automation Framework

A robust, production-ready Selenium + Java + TestNG + Maven automation framework for the **Guru99 Banking Demo Application**.

---

## 🛠️ Tech Stack

| Tool | Version |
|---|---|
| Java | 11+ |
| Selenium WebDriver | 4.18.1 |
| TestNG | 7.9.0 |
| WebDriverManager | 5.7.0 |
| Extent Reports | 5.1.1 |
| Apache POI | 5.2.5 |
| Log4j2 | 2.22.1 |
| Maven | 3.8+ |

---

## 📁 Project Structure

```
banking-selenium-project/
├── pom.xml
├── src/
│   └── test/
│       ├── java/com/banking/
│       │   ├── listeners/
│       │   │   └── TestListener.java         # TestNG listener (pass/fail/screenshot)
│       │   ├── pages/                        # Page Object Model classes
│       │   │   ├── BasePage.java
│       │   │   ├── LoginPage.java
│       │   │   ├── DashboardPage.java
│       │   │   ├── NewCustomerPage.java
│       │   │   ├── EditCustomerPage.java
│       │   │   ├── NewAccountPage.java
│       │   │   ├── DepositPage.java
│       │   │   ├── WithdrawalPage.java
│       │   │   ├── FundTransferPage.java
│       │   │   └── BalanceEnquiryPage.java
│       │   ├── tests/                        # TestNG test classes
│       │   │   ├── BaseTest.java
│       │   │   ├── LoginTest.java
│       │   │   ├── CustomerTest.java
│       │   │   ├── AccountTest.java
│       │   │   └── TransactionTest.java
│       │   └── utils/
│       │       ├── ConfigReader.java          # config.properties reader
│       │       ├── DriverManager.java         # ThreadLocal WebDriver
│       │       ├── WaitUtil.java              # Explicit waits
│       │       ├── ScreenshotUtil.java        # Screenshot on failure
│       │       └── ExtentReportManager.java   # HTML report
│       └── resources/
│           ├── config.properties             # App URL, credentials, timeouts
│           ├── testng.xml                    # TestNG suite definition
│           └── log4j2.xml                   # Logging configuration
├── screenshots/                              # Auto-created at runtime
└── reports/                                  # HTML report + logs
```

---

## ⚙️ Setup

### Prerequisites
- Java 11+
- Maven 3.8+
- Chrome / Firefox / Edge browser

### 1. Clone the repository
```bash
git clone https://github.com/<your-username>/banking-selenium-project.git
cd banking-selenium-project
```

### 2. Configure credentials
Edit `src/test/resources/config.properties`:
```properties
# Register at https://demo.guru99.com/V4/index.php to get credentials
admin.username=mngr123456
admin.password=Abcdef@123
```

### 3. Run tests
```bash
# Run full suite
mvn clean test

# Run with a specific browser
mvn clean test -Dbrowser=firefox

# Run headless
mvn clean test -Dheadless=true

# Pass account IDs for transaction tests
mvn clean test -Dtest.account.id1=138735 -Dtest.account.id2=138736
```

---

## 📊 Test Coverage

| Module | Test Cases |
|---|---|
| Login / Authentication | 7 |
| Customer Management | 8 |
| Account Management | 6 |
| Transactions (Deposit / Withdrawal / Transfer / Balance) | 8 |
| **Total** | **29** |

---

## 📸 Reports & Screenshots
- HTML report: `reports/BankingAutomationReport_<timestamp>.html`
- Logs: `reports/automation.log`
- Screenshots (on failure): `screenshots/<TestName>_<timestamp>.png`

---

## 🔑 Getting Test Credentials

1. Visit [https://demo.guru99.com/V4/index.php](https://demo.guru99.com/V4/index.php)
2. Enter your email to receive a Manager ID and password
3. Update `config.properties` with the received credentials

---

## 🤝 Contributing
Pull requests are welcome. For major changes, please open an issue first.
