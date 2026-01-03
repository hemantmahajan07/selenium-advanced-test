# LambdaTest Selenium Advanced Assignment 

## 📌 Overview
This repository contains a Selenium 4 automation framework developed using:
- Java
- Selenium 4
- TestNG
- Page Object Model (PageFactory)
- Driver Factory
- LambdaTest Cloud
- Selenium 4 Grid compatible
- Gitpod-ready execution

The test scenario automates window handling, scrolling, assertions, and navigation on https://www.lambdatest.com.

---

## 🧱 Tech Stack
- Java 17
- Selenium 4
- TestNG
- Maven
- LambdaTest Selenium Grid
- Gitpod Dev Environment

---

## 🔐 Prerequisites

### LambdaTest Account
You need:
- LambdaTest Username
- LambdaTest Access Key

These **must be set as environment variables**.

---

## 🔑 Set Environment Variables (IMPORTANT)

### In Gitpod Terminal
```bash
export LT_USERNAME=your_lambdatest_username
export LT_ACCESS_KEY=your_lambdatest_access_key
```

** Verify **

```bash
echo $LT_USERNAME
```
---

##  ▶️ How to Run Tests in Gitpod

**Step 1: Open Repository in Gitpod**

```bash
https://gitpod.io/#https://github.com/hemantmahajan07/selenium-advanced-test/tree/master
```

**Step 2: Install Dependencies**

```bash
mvn clean install
```

**Step 3: Execute Tests***

```bash
mvn test
```


