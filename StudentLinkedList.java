package com.studenttracker;

import java.io.*;

public class StudentLinkedList {

    private Node head;

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    // ADD
    public void addStudent(Student s) {
        Node n = new Node(s);

        if (head == null) head = n;
        else {
            Node t = head;
            while (t.next != null) t = t.next;
            t.next = n;
        }
    }

    // SEARCH
    public Student searchStudent(int id) {
        Node t = head;
        while (t != null) {
            if (t.data.getId() == id) return t.data;
            t = t.next;
        }
        return null;
    }

    // DELETE
    public boolean deleteStudent(int id) {
        if (head == null) return false;

        if (head.data.getId() == id) {
            head = head.next;
            return true;
        }

        Node t = head;
        while (t.next != null) {
            if (t.next.data.getId() == id) {
                t.next = t.next.next;
                return true;
            }
            t = t.next;
        }
        return false;
    }

    // UPDATE
    public boolean updateStudent(int id, String name, int marks) {
        Node t = head;

        while (t != null) {
            if (t.data.getId() == id) {
                t.data.setName(name);
                t.data.setMarks(marks);
                return true;
            }
            t = t.next;
        }
        return false;
    }

    // TABLE DATA
    public String[][] getTableData() {

        int count = 0;
        Node t = head;

        while (t != null) {
            count++;
            t = t.next;
        }

        String[][] data = new String[count][4];

        t = head;
        int i = 0;

        while (t != null) {
            data[i][0] = String.valueOf(t.data.getId());
            data[i][1] = t.data.getName();
            data[i][2] = String.valueOf(t.data.getMarks());
            data[i][3] = t.data.getGrade();
            t = t.next;
            i++;
        }

        return data;
    }

    // SAVE FILE
    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter("students.txt")) {
            Node t = head;
            while (t != null) {
                pw.println(t.data.toString());
                t = t.next;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LOAD FILE
    public void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                addStudent(new Student(
                        Integer.parseInt(d[0]),
                        d[1],
                        Integer.parseInt(d[2])
                ));
            }
        } catch (Exception e) {
            // ignore
        }
    }
}