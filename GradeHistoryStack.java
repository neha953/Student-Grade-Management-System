package com.studenttracker;

import java.util.Stack;

public class GradeHistoryStack {

    private Stack<String> history = new Stack<>();

    public void saveChange(String record) {
        history.push(record);
    }

    public String undo() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return "Nothing to Undo";
    }
}