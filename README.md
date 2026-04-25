# Student Grading System

A Java-based desktop application for managing student information, courses, and grades. This project uses a graphical user interface (GUI) to allow educators to efficiently track and manage student academic performance.

## Features

- **Student Management**: Add, edit, and manage student information
- **Course Management**: Create and manage courses
- **Grade Tracking**: Record and update student grades for different courses
- **Data Persistence**: Automatically save and load student and course data using serialization
- **User-Friendly GUI**: Intuitive interface built with Java Swing (FormOne1)
- **Grade Analysis**: Manage and calculate grades with the GradeManager

## Project Structure

```
StudentGradingSystem/
├── pom.xml                          # Maven project configuration
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/mycompany/studentgradingsystem/
│   │           ├── StudentGradingSystem.java    # Main entry point
│   │           ├── Student.java                  # Student model class
│   │           ├── Course.java                   # Course model class
│   │           ├── GradeManager.java             # Grade management logic
│   │           └── FormOne1.java                 # GUI interface
│   └── test/
│       └── java/                    # Unit tests directory
├── studentData.ser                  # Serialized student data
└── student_data.ser                 # Backup student data file
```

## Core Components

### Student.java
Represents a student entity with properties like:
- Student ID
- Name
- Contact information
- Enrolled courses
- Grades

### Course.java
Represents a course with:
- Course ID
- Course name
- Course code
- Credit hours
- Maximum students

### GradeManager.java
Handles grade-related operations:
- Calculate GPA
- Update grades
- Generate grade reports
- Manage grade thresholds

### FormOne1.java
Provides the graphical user interface for:
- Adding/editing students
- Managing courses
- Entering and updating grades
- Viewing student information

### StudentGradingSystem.java
Main application entry point that:
- Initializes the application
- Loads saved data
- Launches the GUI

## Technology Stack

- **Language**: Java
- **Build Tool**: Maven
- **GUI Framework**: Java Swing
- **Data Storage**: Java Serialization (`.ser` files)
- **IDE**: NetBeans (based on project structure)

## Getting Started

### Prerequisites
- Java Development Kit (JDK 8 or higher)
- Maven 3.6 or higher

### Building the Project

```bash
cd StudentGradingSystem
mvn clean install
```

### Running the Application

```bash
mvn exec:java -Dexec.mainClass="com.mycompany.studentgradingsystem.StudentGradingSystem"
```

Or run directly from your IDE by executing the `StudentGradingSystem` class.

## Usage

1. **Launch the Application**: Run the main StudentGradingSystem class
2. **Add Students**: Use the GUI to add new student records
3. **Create Courses**: Define courses available in the system
4. **Enroll Students**: Assign students to courses
5. **Record Grades**: Enter grades for students in each course
6. **View Reports**: Check student performance and grades
7. **Save Data**: Data is automatically saved to serialized files

## Data Persistence

The application uses Java serialization to persist data:
- `studentData.ser` - Primary data file containing all student, course, and grade information
- `student_data.ser` - Backup/alternative data file

Data is automatically loaded when the application starts and saved when changes are made.

## File Formats

- **pom.xml**: Maven configuration file defining project dependencies and build properties
- **.ser files**: Java serialized object files containing persistent data

## Future Enhancements

Possible improvements for future versions:
- Database integration (MySQL, PostgreSQL)
- Export grades to PDF/Excel
- Email notifications for students
- Advanced reporting features
- User authentication and roles
- REST API for mobile access

## Author

**Ahmad Taher El-Feky**

## License

This project is provided for educational purposes.

---

**Last Updated**: April 2026
