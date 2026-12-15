<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:081426,50:0052CC,100:00C6FF&height=230&section=header&text=E-Commerce%20Testing&fontSize=45&fontColor=FFFFFF&animation=fadeIn&fontAlignY=38&desc=SPRINT%2002%20%7C%20JAVA%20%7C%20MAVEN%20%7C%20TESTNG&descAlignY=60&descSize=16" width="100%"/>

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=23&duration=2800&pause=1000&color=00A8FF&center=true&vCenter=true&width=750&lines=E-Commerce+Application+Testing;Java+Object-Oriented+Programming;Automated+Testing+with+TestNG;Maven+Build+Management;14+Automated+Test+Cases;Developed+by+Shivansh+Dubey" alt="Typing Animation"/>

<br>

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build_Tool-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-2EA44F?style=for-the-badge)
![Eclipse](https://img.shields.io/badge/Eclipse-IDE-2C2255?style=for-the-badge&logo=eclipseide&logoColor=white)

![Sprint](https://img.shields.io/badge/SPRINT-02-0078D4?style=flat-square)
![Project](https://img.shields.io/badge/Project-Software_Testing-blue?style=flat-square)
![Tests](https://img.shields.io/badge/Test_Cases-14-success?style=flat-square)
![Language](https://img.shields.io/badge/Language-Java-orange?style=flat-square)

<br>

[![Documentation](https://img.shields.io/badge/VIEW-PROJECT_DOCUMENTATION-0052CC?style=for-the-badge&logo=googledocs&logoColor=white)](docs/PROJECT_DOCUMENTATION.pdf)

[![GitHub](https://img.shields.io/badge/GitHub-Shivansh_Dubey-181717?style=for-the-badge&logo=github)](https://github.com/shivanshdubeytech)

</div>

---

## ◈ 01 / Project Overview

The E-Commerce Application Testing System is a Java-based automated functional testing project developed using Apache Maven and TestNG.

The application simulates essential e-commerce operations and verifies their functionality through structured positive, negative and boundary value test cases.

The primary objective is to demonstrate the practical implementation of Java Object-Oriented Programming and automated software testing.

> **Build. Validate. Test. Improve.**

This project focuses on application business logic rather than a complete e-commerce website.

---

## ◈ 02 / Developer Profile

<div align="center">

| INFORMATION | DETAILS |
|:---|:---|
| Developer | Shivansh Dubey |
| AF Code | AF05376841 |
| Project | Sprint 02 |
| Domain | Software Testing |
| Language | Core Java |
| Framework | TestNG |
| Build Tool | Apache Maven |
| IDE | Eclipse |
| GitHub | [shivanshdubeytech](https://github.com/shivanshdubeytech) |

</div>

---

## ◈ 03 / Project Statistics

<div align="center">

<table>
<tr>
<td align="center" width="25%">
<h1>05</h1>
<b>Application Modules</b>
</td>
<td align="center" width="25%">
<h1>14</h1>
<b>Automated Tests</b>
</td>
<td align="center" width="25%">
<h1>06</h1>
<b>Positive Tests</b>
</td>
<td align="center" width="25%">
<h1>08</h1>
<b>Negative Tests</b>
</td>
</tr>
</table>

</div>

---

## ◈ 04 / Technology Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=java,maven,eclipse,git,github&theme=dark" alt="Technology Stack"/>

</div>

| Technology | Version | Responsibility |
|---|---|---|
| Java | 17 | Application development |
| TestNG | 7.10.2 | Automated testing |
| Maven | Build Tool | Dependency management |
| Surefire | 3.2.5 | Test execution and reporting |
| Compiler Plugin | 3.13.0 | Java compilation |
| SLF4J Simple | 1.7.36 | Logging |
| Eclipse | IDE | Development and debugging |

---

## ◈ 05 / Application Modules

```mermaid
flowchart TD
    A[E-Commerce Application] --> B[Login]
    A --> C[Registration]
    A --> D[Product Validation]
    A --> E[Payment Validation]
    A --> F[Logout]

    B --> G[Automated Testing]
    C --> G
    D --> G
    F --> G
    E --> H[Manual Testing]

    G --> I[TestNG Assertions]
    I --> J[Maven Test Reports]

    style A fill:#0052CC,color:#fff
    style G fill:#0078D4,color:#fff
    style H fill:#D97706,color:#fff
    style J fill:#16803C,color:#fff
```

| Module | Description | Testing Type |
|---|---|---|
| Login | Validates user credentials | Automated |
| Registration | Validates user information | Automated |
| Products | Validates product IDs | Automated |
| Payment | Validates payment amounts | Manual |
| Logout | Validates login status | Automated |

---

## ◈ 06 / Module Functionality

<details>
<summary><b>01 — Login Module</b></summary>

<br>

The login module compares entered credentials with predefined sample user credentials.

| Condition | Expected Output |
|---|---|
| Correct username and password | true |
| Incorrect username | false |
| Incorrect password | false |
| Empty credentials | false |

Both the username and password must match for successful login validation.

</details>

<details>
<summary><b>02 — Registration Module</b></summary>

<br>

Registration validates the information entered by a user.

**Validation Rules**

- Username must not be empty.
- Email must contain an @ symbol and a dot.
- Password must contain at least six characters.
- Invalid registration details return false.

Registration does not permanently store user information.

</details>

<details>
<summary><b>03 — Product Validation Module</b></summary>

<br>

The product module accepts product IDs between 1 and 30.

```java
if (productId >= 1 && productId <= 30) {
    return true;
} else {
    return false;
}
```

| Product ID | Expected Output |
|---|---|
| 1 | true |
| 15 | true |
| 30 | true |
| 31 | false |

This module demonstrates selected boundary value testing scenarios.

</details>

<details>
<summary><b>04 — Payment Validation Module</b></summary>

<br>

The payment module verifies whether the payment amount is positive and matches the required total.

```java
if (amount == total && amount > 0) {
    return true;
} else {
    return false;
}
```

| Amount | Total | Expected |
|---:|---:|---|
| 1500 | 1500 | true |
| 1000 | 1500 | false |
| 2000 | 1500 | false |
| 0 | 0 | false |
| -100 | -100 | false |

Payment is reserved for manual testing in the current version.

No actual financial transactions are processed.

</details>

<details>
<summary><b>05 — Logout Module</b></summary>

<br>

The logout module verifies the supplied login status.

| Login Status | Expected Output |
|---|---|
| true | true |
| false | false |

The application demonstrates logout validation without maintaining a persistent user session.

</details>

---

## ◈ 07 / System Architecture

```mermaid
classDiagram
    class User {
        -String username
        -String email
        -String password
        +getUsername()
        +getEmail()
        +getPassword()
    }

    class Ecommerce {
        <<abstract>>
        +login()
        +register()
        +product()
        +payment()
        +logout()
    }

    class EcommerceService {
        +login()
        +register()
        +product()
        +payment()
        +logout()
    }

    class EcommerceTest {
        +beforeTest()
        +afterTest()
        +testLogin()
        +testRegister()
        +testProduct()
        +testLogout()
    }

    Ecommerce <|-- EcommerceService
    EcommerceService *-- User
    EcommerceTest --> Ecommerce
```

The diagram represents the conceptual class architecture. Individual test methods are grouped by functionality.

---

## ◈ 08 / Project Directory

```text
Sprint02/
│
├── docs/
│   └── PROJECT_DOCUMENTATION.pdf
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── main/
│   │               ├── User.java
│   │               ├── Ecommerce.java
│   │               └── EcommerceService.java
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── test/
│                   └── EcommerceTest.java
│
├── pom.xml
├── .gitignore
└── README.md
```

| File | Responsibility |
|---|---|
| User.java | Stores sample user information |
| Ecommerce.java | Defines abstract methods |
| EcommerceService.java | Implements business logic |
| EcommerceTest.java | Contains automated test cases |
| pom.xml | Manages Maven dependencies |
| README.md | Repository documentation |

---

## ◈ 09 / Object-Oriented Programming

<div align="center">

![Encapsulation](https://img.shields.io/badge/01-Encapsulation-0052CC?style=for-the-badge)
![Abstraction](https://img.shields.io/badge/02-Abstraction-0078D4?style=for-the-badge)
![Inheritance](https://img.shields.io/badge/03-Inheritance-0096C7?style=for-the-badge)
![Polymorphism](https://img.shields.io/badge/04-Polymorphism-00A8CC?style=for-the-badge)

</div>

| Concept | Implementation |
|---|---|
| Encapsulation | Private variables with getters and setters |
| Abstraction | Abstract Ecommerce class |
| Inheritance | EcommerceService extends Ecommerce |
| Polymorphism | Parent reference invokes child methods |
| Composition | EcommerceService contains a User object |

### Runtime Polymorphism

```java
private Ecommerce service = new EcommerceService();
```

The parent-class reference accesses the overridden methods implemented in the child class.

---

## ◈ 10 / Automated Test Cases

<div align="center">

![Total](https://img.shields.io/badge/TOTAL-14-0052CC?style=for-the-badge)
![Positive](https://img.shields.io/badge/POSITIVE-06-2EA44F?style=for-the-badge)
![Negative](https://img.shields.io/badge/NEGATIVE-08-D97706?style=for-the-badge)

</div>

| Test ID | Module | Test Scenario | Expected |
|---|---|---|:---:|
| TC_01 | Login | Valid credentials | true |
| TC_02 | Login | Incorrect password | false |
| TC_03 | Login | Incorrect username | false |
| TC_04 | Login | Empty credentials | false |
| TC_05 | Registration | Valid registration | true |
| TC_06 | Registration | Empty fields | false |
| TC_07 | Registration | Invalid email | false |
| TC_08 | Registration | Short password | false |
| TC_09 | Product | Product ID 1 | true |
| TC_10 | Product | Product ID 15 | true |
| TC_11 | Product | Product ID 30 | true |
| TC_12 | Product | Product ID 31 | false |
| TC_13 | Logout | Logged-in user | true |
| TC_14 | Logout | User not logged in | false |

---

## ◈ 11 / Test Case Distribution

```mermaid
pie showData
    title Automated Test Case Distribution
    "Login" : 4
    "Registration" : 4
    "Products" : 4
    "Logout" : 2
```

### Positive vs Negative Testing

```mermaid
pie showData
    title Testing Classification
    "Positive Tests" : 6
    "Negative Tests" : 8
```

| Module | Positive | Negative | Total |
|---|:---:|:---:|:---:|
| Login | 1 | 3 | 4 |
| Registration | 1 | 3 | 4 |
| Products | 3 | 1 | 4 |
| Logout | 1 | 1 | 2 |
| **Total** | **6** | **8** | **14** |

---

## ◈ 12 / Testing Methodology

| Testing Technique | Purpose |
|---|---|
| Functional Testing | Validates application functionality |
| Positive Testing | Verifies valid inputs |
| Negative Testing | Verifies invalid inputs |
| Boundary Value Testing | Checks selected minimum and maximum limits |
| Unit-Level Testing | Tests individual Java methods |
| Assertion-Based Testing | Compares actual and expected results |

### Assertion Example

```java
boolean result = service.product(15);

Assert.assertEquals(result, true);
```

A negative test passes when the application correctly rejects invalid input and returns the expected false result.

---

## ◈ 13 / Test Execution Lifecycle

```mermaid
sequenceDiagram
    participant M as Maven
    participant T as TestNG
    participant E as EcommerceService
    participant A as Assertions

    M->>T: Start Test Execution
    T->>T: BeforeMethod
    T->>E: Execute Application Method
    E-->>T: Return Actual Result
    T->>A: Compare Actual and Expected
    A-->>T: Assertion Result
    T->>T: AfterMethod
    T-->>M: Generate Test Results
```

### TestNG Annotations

| Annotation | Responsibility |
|---|---|
| @BeforeMethod | Executes before every test |
| @Test | Defines an automated test |
| @AfterMethod | Executes after every test |

---

## ◈ 14 / Installation and Setup

### Prerequisites

- Java Development Kit 17 or compatible newer version
- Apache Maven
- Eclipse IDE
- Git

### Clone Repository

```bash
git clone https://github.com/shivanshdubeytech/Sprint02.git
```

### Navigate to Project

```bash
cd Sprint02
```

### Verify Java

```bash
java -version
```

### Verify Maven

```bash
mvn -version
```

### Execute Automated Tests

```bash
mvn clean test
```

<details>
<summary><b>Run using Eclipse IDE</b></summary>

<br>

1. Open Eclipse IDE.
2. Navigate to File → Import.
3. Select Maven → Existing Maven Projects.
4. Select the downloaded project directory.
5. Locate pom.xml.
6. Click Finish.
7. Right-click the project.
8. Select Maven → Update Project, if required.
9. Select Run As → Maven test.
10. Verify the console output.

</details>

---

## ◈ 15 / Expected Console Output

```console
========================================
       ECOMMERCE APPLICATION TESTING
========================================

Test Case Started
Valid Login Test Passed
Test Case Completed

Test Case Started
Invalid Password Test Passed
Test Case Completed

...

[INFO] Tests run: 14
[INFO] Failures: 0
[INFO] Errors: 0
[INFO] Skipped: 0

[INFO] BUILD SUCCESS
```

<div align="center">

![Expected Build](https://img.shields.io/badge/EXPECTED_BUILD-SUCCESS-2EA44F?style=for-the-badge)
![Expected Tests](https://img.shields.io/badge/EXPECTED_TESTS-14%2F14-0052CC?style=for-the-badge)

</div>

> The above console output represents an illustrative successful execution. Actual results must be verified by running the current project.

### Output Explanation

| Output | Meaning |
|---|---|
| Test Case Started | Test execution has started |
| Test Passed | Actual result matches expected result |
| Test Case Completed | Test method execution has finished |
| Tests run | Number of executed tests |
| Failures | Assertion failures |
| Errors | Unexpected execution errors |
| Skipped | Tests that were not executed |
| BUILD SUCCESS | Maven completed successfully |

---

## ◈ 16 / Test Pass Percentage

```text
Pass Percentage = (Passed Tests / Executed Tests) × 100

Example:

Passed Tests   = 14
Executed Tests = 14

Pass Percentage = (14 / 14) × 100
                = 100%
```

A 100% pass percentage indicates that all executed tests produced the expected results. It does not guarantee complete application coverage.

---

## ◈ 17 / Test Reports

Maven Surefire automatically generates test execution reports in:

```text
target/surefire-reports/
```

Reports contain:

- Executed test cases
- Passed and failed tests
- Skipped tests
- Execution duration
- Assertion failures
- Execution errors

The target directory is generated automatically during Maven execution.

---

## ◈ 18 / Project Documentation

<div align="center">

<img src="https://img.shields.io/badge/PROJECT_DOCUMENTATION-PDF-D32F2F?style=for-the-badge&logo=adobeacrobatreader&logoColor=white"/>

### Complete Technical Documentation

[![Open PDF](https://img.shields.io/badge/OPEN-DOCUMENTATION-0052CC?style=for-the-badge)](docs/PROJECT_DOCUMENTATION.pdf)

</div>

The documentation includes system architecture, project requirements, class design, testing scenarios, execution instructions, limitations and future enhancements.

---

## ◈ 19 / Current Limitations

- No graphical user interface.
- No database connectivity.
- Predefined sample login credentials.
- Registration does not store accounts.
- Basic email validation.
- No persistent session management.
- No real payment processing.
- Payment automation is not implemented.
- Complete boundary coverage is not implemented.
- Explicit null input handling is not implemented.

---

## ◈ 20 / Development Roadmap

- [x] Java project structure
- [x] Object-Oriented Programming
- [x] Login validation
- [x] Registration validation
- [x] Product validation
- [x] Payment validation logic
- [x] Logout validation
- [x] Maven configuration
- [x] TestNG automated test cases
- [x] Project documentation
- [ ] Database integration
- [ ] Automated payment testing
- [ ] Secure authentication
- [ ] Selenium WebDriver integration
- [ ] Data-driven testing
- [ ] GitHub Actions CI/CD
- [ ] Advanced testing reports

---

## ◈ 21 / Repository Analytics

<div align="center">

![Repository Size](https://img.shields.io/github/repo-size/shivanshdubeytech/Sprint02?style=for-the-badge&color=0052CC)
![Last Commit](https://img.shields.io/github/last-commit/shivanshdubeytech/Sprint02?style=for-the-badge&color=0078D4)
![Stars](https://img.shields.io/github/stars/shivanshdubeytech/Sprint02?style=for-the-badge&color=EAB308)
![Forks](https://img.shields.io/github/forks/shivanshdubeytech/Sprint02?style=for-the-badge&color=0096C7)

<img src="https://komarev.com/ghpvc/?username=shivanshdubeytech&label=PROFILE%20VIEWS&color=0052CC&style=for-the-badge"/>

</div>

---

## ◈ 22 / Learning Outcomes

<div align="center">

![Java](https://img.shields.io/badge/Core_Java-ED8B00?style=flat-square)
![OOP](https://img.shields.io/badge/Object_Oriented_Programming-0052CC?style=flat-square)
![Testing](https://img.shields.io/badge/Software_Testing-2EA44F?style=flat-square)
![Automation](https://img.shields.io/badge/Test_Automation-0078D4?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square)
![TestNG](https://img.shields.io/badge/TestNG-16803C?style=flat-square)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=flat-square)

</div>

This project demonstrates practical knowledge of Java programming, automated functional testing, test case design, assertions, dependency management and technical documentation.

---

## ◈ 23 / References

- [Oracle Java Documentation](https://docs.oracle.com/en/java/)
- [Apache Maven](https://maven.apache.org/)
- [TestNG Documentation](https://testng.org/)
- [Maven Surefire Plugin](https://maven.apache.org/surefire/maven-surefire-plugin/)
- [Eclipse Documentation](https://help.eclipse.org/)

---

## ◈ 24 / Developer

<div align="center">

<img src="https://github.com/shivanshdubeytech.png" width="110" alt="Shivansh Dubey"/>

### Shivansh Dubey

**AF Code: AF05376841**

Sprint 02 | Java | Maven | TestNG

[![GitHub](https://img.shields.io/badge/FOLLOW_ON_GITHUB-181717?style=for-the-badge&logo=github)](https://github.com/shivanshdubeytech)

<br>

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=19&duration=3000&pause=1000&color=00A8FF&center=true&vCenter=true&width=650&lines=Thank+You+For+Visiting!;Keep+Learning.+Keep+Testing.;Build+Better+Software.;Developed+by+Shivansh+Dubey" alt="Footer Animation"/>

### If you find this project useful, consider giving it a star.

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:081426,50:0052CC,100:00C6FF&height=130&section=footer" width="100%"/>

</div>
