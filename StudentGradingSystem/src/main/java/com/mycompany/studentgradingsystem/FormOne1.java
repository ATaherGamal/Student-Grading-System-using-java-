package com.mycompany.studentgradingsystem;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class FormOne1 extends JFrame {

    private GradeManager gradeManager = new GradeManager();

    // --- Components ---
    private JTextField txtStudentId = new JTextField(10);
    private JTextField txtStudentName = new JTextField(10);
    private JTextField txtStudentMajor = new JTextField(10);

    private JTextField txtCourseCode = new JTextField(8);
    private JTextField txtCourseName = new JTextField(12);
    private JTextField txtCourseCredits = new JTextField(3);

    private JTextField txtGradeStudentId = new JTextField(10);
    private JTextField txtGradeCourseCode = new JTextField(8);
    private JTextField txtGradeLetter = new JTextField(3);

    private JTextField txtFilter = new JTextField(15);
    private JComboBox<String> cmbFilterType = new JComboBox<>(new String[]{"Student", "Course"});

    private JTextArea txtReport = new JTextArea(18, 35);
    private JTable tableStudents = new JTable();
    private JTable tableCourses = new JTable();

    private JTextField txtTotalGPA = new JTextField("Total GPA: ", 12);

    private final String DATA_FILE = "student_data.ser";

    public FormOne1() {
        setTitle("Student Grading System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // Prevent editing "Total GPA:" label
        txtTotalGPA.setEditable(true);
        txtTotalGPA.setText("Total GPA: ");
        txtTotalGPA.setForeground(Color.BLACK);
        txtTotalGPA.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                // Block deleting "Total GPA:"
                if (txtTotalGPA.getText().length() <= 11) {
                    e.consume();
                    txtTotalGPA.setText("Total GPA: ");
                    txtTotalGPA.setCaretPosition(txtTotalGPA.getText().length());
                }
            }
        });
        txtTotalGPA.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                if (!txtTotalGPA.getText().startsWith("Total GPA: ")) {
                    txtTotalGPA.setText("Total GPA: ");
                }
            }
        });

        // Panels for data input
        JPanel inputPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add / Assign"));

        // Add Student Panel
        JPanel panelAddStudent = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAddStudent.add(new JLabel("Student ID:"));
        panelAddStudent.add(txtStudentId);
        panelAddStudent.add(new JLabel("Name:"));
        panelAddStudent.add(txtStudentName);
        panelAddStudent.add(new JLabel("Major:"));
        panelAddStudent.add(txtStudentMajor);
        JButton btnAddStudent = new JButton("Add Student");
        panelAddStudent.add(btnAddStudent);
        inputPanel.add(panelAddStudent);

        // Add Course Panel
        JPanel panelAddCourse = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAddCourse.add(new JLabel("Course Code:"));
        panelAddCourse.add(txtCourseCode);
        panelAddCourse.add(new JLabel("Name:"));
        panelAddCourse.add(txtCourseName);
        panelAddCourse.add(new JLabel("Credits:"));
        panelAddCourse.add(txtCourseCredits);
        JButton btnAddCourse = new JButton("Add Course");
        panelAddCourse.add(btnAddCourse);
        inputPanel.add(panelAddCourse);

        // Assign Grade Panel
        JPanel panelAssignGrade = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAssignGrade.add(new JLabel("Student ID:"));
        panelAssignGrade.add(txtGradeStudentId);
        panelAssignGrade.add(new JLabel("Course Code:"));
        panelAssignGrade.add(txtGradeCourseCode);
        panelAssignGrade.add(new JLabel("Grade:"));
        panelAssignGrade.add(txtGradeLetter);
        JButton btnAssignGrade = new JButton("Assign Grade");
        panelAssignGrade.add(btnAssignGrade);
        inputPanel.add(panelAssignGrade);

        add(inputPanel, BorderLayout.NORTH);

        // Center panel: tables and report
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        // Students Table
        JPanel panelStudents = new JPanel(new BorderLayout());
        panelStudents.setBorder(BorderFactory.createTitledBorder("Students"));
        tableStudents.setModel(new DefaultTableModel(new Object[]{"ID", "Name", "Major", "Year", "GPA"}, 0));
        JScrollPane scrollStudents = new JScrollPane(tableStudents);
        panelStudents.add(scrollStudents, BorderLayout.CENTER);
        centerPanel.add(panelStudents);

        // Courses Table
        JPanel panelCourses = new JPanel(new BorderLayout());
        panelCourses.setBorder(BorderFactory.createTitledBorder("Courses"));
        tableCourses.setModel(new DefaultTableModel(new Object[]{"Code", "Name", "Credits"}, 0));
        JScrollPane scrollCourses = new JScrollPane(tableCourses);
        panelCourses.add(scrollCourses, BorderLayout.CENTER);
        centerPanel.add(panelCourses);

        // Report and filter panel
        JPanel panelReportFilter = new JPanel(new BorderLayout(5, 5));
        panelReportFilter.setBorder(BorderFactory.createTitledBorder("Transcript / Filter"));

        // Filter controls
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.add(new JLabel("Filter by:"));
        filterPanel.add(cmbFilterType);
        filterPanel.add(txtFilter);
        JButton btnFilter = new JButton("Filter");
        filterPanel.add(btnFilter);
        JButton btnClearFilter = new JButton("Clear Filter");
        filterPanel.add(btnClearFilter);
        panelReportFilter.add(filterPanel, BorderLayout.NORTH);

        // Report text area
        txtReport.setEditable(false);
        txtReport.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollReport = new JScrollPane(txtReport);
        panelReportFilter.add(scrollReport, BorderLayout.CENTER);

        // GPA panel
        JPanel gpaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        gpaPanel.add(txtTotalGPA);
        panelReportFilter.add(gpaPanel, BorderLayout.SOUTH);

        centerPanel.add(panelReportFilter);

        add(centerPanel, BorderLayout.CENTER);

        // South panel: Save, Load, Generate Report, Exit buttons
        JPanel panelSouth = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnGenerateReport = new JButton("Generate Report");
        JButton btnSave = new JButton("Save Data");
        JButton btnLoad = new JButton("Load Data");
        JButton btnExit = new JButton("Exit");
        panelSouth.add(btnGenerateReport);
        panelSouth.add(btnSave);
        panelSouth.add(btnLoad);
        panelSouth.add(btnExit);
        add(panelSouth, BorderLayout.SOUTH);

        // Button listeners

        btnAddStudent.addActionListener(e -> {
            String id = txtStudentId.getText().trim();
            String name = txtStudentName.getText().trim();
            String major = txtStudentMajor.getText().trim();

            if (id.isEmpty() || name.isEmpty() || major.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all student fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!id.matches("\\d{8}")) {
                JOptionPane.showMessageDialog(this, "Student ID must be exactly 8 digits.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (gradeManager.addStudent(id, name, major)) {
                JOptionPane.showMessageDialog(this, "Student added successfully.");
                clearStudentInputs();
                refreshTables();
            } else {
                JOptionPane.showMessageDialog(this, "Student ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnAddCourse.addActionListener(e -> {
            String code = txtCourseCode.getText().trim();
            String name = txtCourseName.getText().trim();
            String creditsStr = txtCourseCredits.getText().trim();

            if (code.isEmpty() || name.isEmpty() || creditsStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all course fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int credits;
            try {
                credits = Integer.parseInt(creditsStr);
                if (credits <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Credits must be a positive integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (gradeManager.addCourse(code, name, credits)) {
                JOptionPane.showMessageDialog(this, "Course added successfully.");
                clearCourseInputs();
                refreshTables();
            } else {
                JOptionPane.showMessageDialog(this, "Course code already exists.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnAssignGrade.addActionListener(e -> {
            String studentId = txtGradeStudentId.getText().trim();
            String courseCode = txtGradeCourseCode.getText().trim();
            String grade = txtGradeLetter.getText().trim().toUpperCase();

            if (studentId.isEmpty() || courseCode.isEmpty() || grade.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all grade fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!gradeManager.isValidGrade(grade)) {
                JOptionPane.showMessageDialog(this, "Invalid grade. Use A, B, C, D, or F.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (gradeManager.assignGrade(studentId, courseCode, grade)) {
                JOptionPane.showMessageDialog(this, "Grade assigned successfully.");
                clearGradeInputs();
                refreshTables();
            } else {
                JOptionPane.showMessageDialog(this, "Student or Course not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnFilter.addActionListener(e -> {
            String filterText = txtFilter.getText().trim();
            if (filterText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter filter text.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String filterType = (String) cmbFilterType.getSelectedItem();
            if ("Student".equals(filterType)) {
                filterStudentsByName(filterText);
            } else {
                filterCoursesByName(filterText);
            }
        });

        btnClearFilter.addActionListener(e -> {
            txtFilter.setText("");
            refreshTables();
        });

        btnGenerateReport.addActionListener(e -> {
            int selectedRow = tableStudents.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student from the Students table.", "Selection Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String studentId = (String) tableStudents.getValueAt(selectedRow, 0);
            showReport(studentId);
        });

        btnSave.addActionListener(e -> {
            try {
                gradeManager.saveToFile(DATA_FILE);
                JOptionPane.showMessageDialog(this, "Data saved successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to save data: " + ex.getMessage(), "Save Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnLoad.addActionListener(e -> {
            try {
                gradeManager.loadFromFile(DATA_FILE);
                JOptionPane.showMessageDialog(this, "Data loaded successfully.");
                refreshTables();
                txtReport.setText("");
                txtTotalGPA.setText("Total GPA: ");
            } catch (IOException | ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "Failed to load data: " + ex.getMessage(), "Load Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnExit.addActionListener(e -> System.exit(0));

        // Initialize tables and data
        refreshTables();
    }

    private void clearStudentInputs() {
        txtStudentId.setText("");
        txtStudentName.setText("");
        txtStudentMajor.setText("");
    }

    private void clearCourseInputs() {
        txtCourseCode.setText("");
        txtCourseName.setText("");
        txtCourseCredits.setText("");
    }

    private void clearGradeInputs() {
        txtGradeStudentId.setText("");
        txtGradeCourseCode.setText("");
        txtGradeLetter.setText("");
    }

    private void refreshTables() {
        DefaultTableModel studentModel = (DefaultTableModel) tableStudents.getModel();
        studentModel.setRowCount(0);

        // Sort students by year, then GPA descending
        List<Student> sortedStudents = gradeManager.getStudents().values().stream()
                .sorted(Comparator.comparingInt(this::getStudentStartYear).thenComparing((Student s) -> -gradeManager.calculateGPA(s.getId())))
                .collect(Collectors.toList());

        for (Student s : sortedStudents) {
            String yearStr = String.valueOf(getStudentStartYear(s));
            double gpa = gradeManager.calculateGPA(s.getId());
            studentModel.addRow(new Object[]{s.getId(), s.getName(), s.getMajor(), yearStr, String.format("%.2f", gpa)});
        }

        DefaultTableModel courseModel = (DefaultTableModel) tableCourses.getModel();
        courseModel.setRowCount(0);

        for (Course c : gradeManager.getCourses().values()) {
            courseModel.addRow(new Object[]{c.getCode(), c.getName(), c.getCredits()});
        }
    }

    private int getStudentStartYear(Student s) {
        // Assumes ID like "23100142" -> "23" means 2023 start year
        try {
            String prefix = s.getId().substring(0, 2);
            int year = Integer.parseInt(prefix);
            if (year < 50) return 2000 + year;
            else return 1900 + year;
        } catch (Exception e) {
            return 0; // Unknown year if malformed
        }
    }

    private void filterStudentsByName(String filter) {
        DefaultTableModel studentModel = (DefaultTableModel) tableStudents.getModel();
        studentModel.setRowCount(0);

        String lowerFilter = filter.toLowerCase();
        List<Student> filtered = gradeManager.getStudents().values().stream()
                .filter(s -> s.getName().toLowerCase().contains(lowerFilter) || s.getId().toLowerCase().contains(lowerFilter))
                .sorted(Comparator.comparingInt(this::getStudentStartYear).thenComparing((Student s) -> -gradeManager.calculateGPA(s.getId())))
                .collect(Collectors.toList());

        for (Student s : filtered) {
            int year = getStudentStartYear(s);
            double gpa = gradeManager.calculateGPA(s.getId());
            studentModel.addRow(new Object[]{s.getId(), s.getName(), s.getMajor(), year, String.format("%.2f", gpa)});
        }
    }

    private void filterCoursesByName(String filter) {
        DefaultTableModel courseModel = (DefaultTableModel) tableCourses.getModel();
        courseModel.setRowCount(0);

        String lowerFilter = filter.toLowerCase();
        List<Course> filtered = gradeManager.getCourses().values().stream()
                .filter(c -> c.getName().toLowerCase().contains(lowerFilter) || c.getCode().toLowerCase().contains(lowerFilter))
                .collect(Collectors.toList());

        for (Course c : filtered) {
            courseModel.addRow(new Object[]{c.getCode(), c.getName(), c.getCredits()});
        }
    }

    private void showReport(String studentId) {
        String report = gradeManager.generateReportCard(studentId);
        txtReport.setText(report);
        double gpa = gradeManager.calculateGPA(studentId);
        txtTotalGPA.setText(String.format("Total GPA: %.2f", gpa));
    }

    // Entry point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormOne1().setVisible(true));
    }
}
