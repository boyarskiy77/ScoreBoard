 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scoreboard;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;


public class ScoreBoard extends JFrame {

    private final TimeOutButton team1_button1 = new TimeOutButton("team1_1");
    private final TimeOutButton team1_button2 = new TimeOutButton("team1_2");
    private final TimeOutButton team2_button1 = new TimeOutButton("team2_1");
    private final TimeOutButton team2_button2 = new TimeOutButton("team2_2");

    private final TimeOutButton[] buttons = {
        team1_button1, team2_button1, team1_button2, team2_button2
    };

    private final TimeOutLabel team_1 = new TimeOutLabel("Team 1", SwingConstants.CENTER);
    private final TimeOutLabel team_2 = new TimeOutLabel("Team 2", SwingConstants.CENTER);
    private final TimeOutLabel[] labels = {team_1, team_2};

 
    private final PointPanel pointPanel1 = new PointPanel("Team 1");
    private final PointPanel pointPanel2 = new PointPanel("Team 2");

    public ScoreBoard() {
        super.setTitle("Volleyball-Anzeigetafel");

        JPanel board = new JPanel(new BorderLayout());

 
        JButton oben = new JButton("oben");
        board.add(oben, BorderLayout.PAGE_START);

        JButton rechts = new JButton("rechts");
        board.add(rechts, BorderLayout.LINE_END);

        JButton unten = new JButton("unten");
        board.add(unten, BorderLayout.PAGE_END);


        JPanel pointPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        pointPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pointPanel.add(pointPanel1);
        pointPanel.add(pointPanel2);
        board.add(pointPanel, BorderLayout.CENTER);


        JPanel timeOutPanel = new JPanel(new GridLayout(4, 2));
        timeOutPanel.setPreferredSize(new Dimension(300, 300));

        JLabel textStart = new JLabel("Ausz", JLabel.RIGHT);
        textStart.setFont(textStart.getFont().deriveFont(22f));
        JLabel textEnd = new JLabel("eiten", JLabel.LEFT);
        textEnd.setFont(textEnd.getFont().deriveFont(22f));

        timeOutPanel.add(textStart);
        timeOutPanel.add(textEnd);
        timeOutPanel.add(this.labels[0]);
        timeOutPanel.add(this.labels[1]);
        for (TimeOutButton b : this.buttons) {
            timeOutPanel.add(b);
        }

        board.add(timeOutPanel, BorderLayout.LINE_START);

        this.add(board);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(0, 50);
        this.setSize(1000, 600);
        this.setVisible(true);
    }


    public TimeOutButton[] getButtons() { 
	return this.buttons; 
	}
    public TimeOutLabel[]  getLabels()  { 
	return this.labels; 
	}
    public PointPanel getPointPanel1()  { 
	return pointPanel1; 
	}
    public PointPanel getPointPanel2()  { 
	return pointPanel2; 
	}
}
