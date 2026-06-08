package com.studenttracker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    private JTextField idField, nameField, marksField;
    private JTable table;
    private DefaultTableModel model;
    private StudentLinkedList list;

    public MainFrame() {

        list = new StudentLinkedList();
        list.loadFromFile();

        setTitle("Student Grade System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // INPUT PANEL
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("ID"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Name"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Marks"));
        marksField = new JTextField();
        panel.add(marksField);

        JButton add = new JButton("Add");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton search = new JButton("Search");

        panel.add(add);
        panel.add(update);
        panel.add(delete);
        panel.add(search);

        add(panel, BorderLayout.NORTH);

        // TABLE
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Name", "Marks", "Grade"});

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refreshTable();

        // ADD (SAFE)
        add.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                int marks = Integer.parseInt(marksField.getText().trim());

                list.addStudent(new Student(id, name, marks));
                list.saveToFile();
                refreshTable();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid input! ID & Marks must be numbers.");
            }
        });

        // UPDATE (SAFE)
        update.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                int marks = Integer.parseInt(marksField.getText().trim());

                list.updateStudent(id, name, marks);
                list.saveToFile();
                refreshTable();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid input!");
            }
        });

        // DELETE
        delete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());

                list.deleteStudent(id);
                list.saveToFile();
                refreshTable();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter valid ID!");
            }
        });

        // SEARCH
        search.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());

                Student s = list.searchStudent(id);

                if (s != null)
                    JOptionPane.showMessageDialog(this,
                            "ID: " + s.getId() +
                            "\nName: " + s.getName() +
                            "\nMarks: " + s.getMarks() +
                            "\nGrade: " + s.getGrade());
                else
                    JOptionPane.showMessageDialog(this, "Not Found");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter valid ID!");
            }
        });
    }

    private void refreshTable() {
        model.setRowCount(0);

        String[][] data = list.getTableData();

        for (String[] row : data) {
            model.addRow(row);
        }
    }
}