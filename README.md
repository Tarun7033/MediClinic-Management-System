# MediClinic Management System

A Java desktop application developed as part of my Data Structures and Algorithms coursework for the BSc (Hons) Software Engineering programme at the University of Technology, Mauritius.

## Project Overview

MediClinic is a clinic management application designed to manage patient, doctor, and consultation information through a graphical user interface.

The project demonstrates object-oriented programming and the use of Java's LinkedList data structure to store and manage application records.

## Features

### Patient Management
- Add, view, update, and delete patient records.
- Manage patient details through a graphical interface.
- Prevent deletion of patients associated with existing consultations.

### Doctor Management
- Add, view, update, and delete doctor records.
- Search for doctors using their IDs.
- Prevent deletion of doctors associated with existing consultations.

### Consultation Management
- Create and manage consultations between patients and doctors.
- Automatically generate consultation IDs.
- Select patients and doctors from lists.
- Maintain relationships between consultation, patient, and doctor records.

## Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **IDE:** Apache NetBeans
- **Data Structure:** Java LinkedList
- **Concepts:** Object-Oriented Programming, CRUD Operations, Data Management

## How to Run

1. Install the Java Development Kit (JDK).
2. Install Apache NetBeans IDE.
3. Download or clone this repository.
4. Open the project folder in NetBeans.
5. Run the application's main class to launch the GUI.

**Note:** This application uses in-memory linked lists rather than a database. Records are not permanently stored when the application closes.

## Project Structure

- `Patient.java` — Patient information and related methods.
- `Doctor.java` — Doctor information and related methods.
- `Consultation.java` — Consultation information and related methods.
- `MediClinicForm.java` — Main application interface and functionality.
- `MediClinicForm.form` — NetBeans GUI Builder form definition.

## Learning Outcomes

Through this project, I gained practical experience in:

- Developing desktop applications using Java Swing.
- Applying object-oriented programming principles.
- Implementing linked lists for data management.
- Handling relationships between different records.
- Building and testing CRUD functionality.

## Developer

**Tarun Kawal**  
BSc (Hons) Software Engineering  
University of Technology, Mauritius (UTM)

