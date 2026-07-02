# Employee Data Initialization using Spring Setter Injection

A simple Spring Core project that demonstrates **Setter Injection** using **XML Configuration** to initialize an Employee object.

## 🚀 Features

- Spring Core Framework
- XML-based Bean Configuration
- Setter Injection
- Employee Data Initialization
- Maven Project

## 🛠️ Technologies Used

- Java 8
- Spring Core
- Maven
- XML

## 📂 Project Structure

```text
EmployeeDataInitialization
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.configuration
│   │           ├── application-context.xml
│   │           └── core.EmployeeDataInitialization
│   │               ├── App.java
│   │               └── Employee.java
│   │
│   └── test
│
├── pom.xml
└── README.md
```

## 📄 XML Configuration

```xml
<bean id="employee" class="core.Employee">
    <property name="employeeId" value="101"/>
    <property name="employeeName" value="Prakhar"/>
    <property name="employeeSalary" value="50000"/>
</bean>
```

## ▶️ Output

```text
Employee ID : 101
Employee Name : Prakhar
Employee Salary : 50000.0
```