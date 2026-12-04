/** 
 * Creates a timetable system to generate course-venue-professor timetable sheets complete with  *exportable files (as excel and PDF)
 
 @author Oduniyi Chelsea Oluwasijibomi
 @version 1.0
*/


package com.academic.timetable;

import com.academic.timetable.ui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MainFrame window = new MainFrame();
			window.setVisible(true);

        });
    }
}