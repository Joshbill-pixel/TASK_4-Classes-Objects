# 🗓️ Days of the Week using Enum, Superclass, and Subclass in Java

## 📘 Project Overview
This Java program demonstrates the use of **Enums** to represent a fixed set of constants (the days of the week) and incorporates **Object-Oriented Programming (OOP)** concepts such as **inheritance** with a **superclass** and a **subclass**.

The goal of this project is to:
- Use an **enum** to define all days of the week.
- Create a **superclass** that contains logic to display all days.
- Create a **subclass** that extends the superclass and adds additional behavior.
- Use **inheritance** to call superclass methods from the subclass.

---

## 🧠 Concepts Demonstrated

### 1. **Enum**
An `enum` in Java is a special type used to define a set of named constants.  
In this project, the `Day` enum stores all seven days of the week.

```java
enum Day {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY
}


          +----------------+
          |     Week       |
          +----------------+
          | + showDays()   |
          +----------------+
                  ▲
                  │
          +----------------+
          |  DisplayWeek   |
          +----------------+
          | + displayMessage() |
          +----------------+

          +----------------+
          |     Day (enum) |
          +----------------+
          | SUNDAY         |
          | MONDAY         |
          | ...            |
          | SATURDAY       |
          +----------------+
