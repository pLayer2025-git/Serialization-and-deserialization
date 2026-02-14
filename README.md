# Serialization-and-deserialization
This project demonstrates Java Object Serialization, a mechanism where an object's state is transformed into a byte stream. This stream includes the object's data as well as information about the object's type and the types of data stored in the object.
# Task 12: Java Serialization & Object Persistence

A demonstration of saving and retrieving Java objects using the native Serialization API. This project showcases how to persist a `Student` object to a file and restore it while maintaining data integrity and security.

## 🚀 Features

- **Object Persistence:** Save the state of a Java object to a `.ser` file.
- **Data Privacy:** Uses the `transient` keyword to prevent sensitive information (SSN) from being stored.
- **Version Safety:** Implements `serialVersionUID` to prevent `InvalidClassException` during class evolution.
- **Validation:** Performs checks on restored objects to ensure they are logically sound.
- **Error Handling:** Robust management of `IOException` and `ClassNotFoundException`.

## 🛠️ Tools Used

- **Language:** Java 8+
- **IDE:** IntelliJ IDEA / Eclipse
- **API:** java.io (Serializable, ObjectOutputStream, ObjectInputStream)

## 📂 Project Structure

- `Student`: The POJO (Plain Old Java Object) implementing `Serializable`.
- `StudentPersistence`: The main entry point containing the serialization and deserialization logic.

## 📝 How to Run

1. Clone or copy the provided source code into a file named `StudentPersistence.java`.
2. Open your terminal or IDE.
3. Compile the code:
   ```bash
   javac StudentPersistence.java
