package com.academic.timetable.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
	private final Color BLACK = new Color(23, 23, 23);
	private final Color ORANGE = new Color(242, 140, 40);
	private final Color WHITE = Color.WHITE;
	private final Color LIGHT_GREY = new Color(242, 242, 242);


private CardLayout cardLayout;
private JPanel contentPanel;

public MainFrame() {
	setTitle("Academic Timetable System");
	setSize(1100, 700);
	
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setLocationRelativeTo(null);
	setLayout(new BorderLayout());
	
	
	JPanel sidebar = new JPanel();
	sidebar.setBackground(BLACK);
	sidebar.setPreferredSize(new Dimension(220, 700));
	sidebar.setLayout(new GridLayout(7, 1, 0, 5));
	
	JLabel title = new JLabel(
		" TIMETABLE SYSTEM",
		SwingConstants.CENTER
	);
	
	title.setForeground(ORANGE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        sidebar.add(title);

      
        addNavigationButton(sidebar, "Dashboard", "Dashboard");
        addNavigationButton(sidebar, "Timetable", "Timetable");
        addNavigationButton(sidebar, "Courses", "Courses");
        addNavigationButton(sidebar, "Lecturers", "Lecturers");
        addNavigationButton(sidebar, "Classrooms", "Classrooms");
        addNavigationButton(sidebar, "Settings", "Settings");

    
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(LIGHT_GREY);


        addPage("Dashboard", "Welcome to the Academic Timetable System");
        addPage("Timetable", "Timetable Management");
        addPage("Courses", "Course Management");
        addPage("Lecturers", "Lecturer Management");
        addPage("Classrooms", "Classroom Management");
        addPage("Settings", "Application Settings");


        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);


        cardLayout.show(contentPanel, "Dashboard");
    }


    private void addNavigationButton(
        JPanel sidebar,
        String buttonText,
        String pageName
    ) {

        JButton button = new JButton(buttonText);

        button.setBackground(BLACK);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.addActionListener(e ->
            cardLayout.show(contentPanel, pageName)
        );

        sidebar.add(button);
    }


    private void addPage(String pageName, String heading) {

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(LIGHT_GREY);

        JLabel headingLabel = new JLabel(
            heading,
            SwingConstants.CENTER
        );

        headingLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headingLabel.setForeground(BLACK);

        page.add(headingLabel, BorderLayout.CENTER);

        contentPanel.add(page, pageName);
    }

}



