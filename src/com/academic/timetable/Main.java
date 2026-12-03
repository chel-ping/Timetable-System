package com.academic.timetable;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame(
                "Academic Timetable System"
            );

            frame.setSize(900, 600);

            frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
            );

            frame.setLocationRelativeTo(null);

            JLabel welcome = new JLabel(
                "Welcome to the Academic Timetable System!",
                SwingConstants.CENTER
            );

            frame.add(welcome, BorderLayout.CENTER);

            frame.setVisible(true);

        });
    }
}