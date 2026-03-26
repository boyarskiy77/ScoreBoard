/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scoreboard;

import java.awt.GridLayout;
import java.awt.Font;
import javax.swing.*;


public class PointPanel extends JPanel {
    private final JLabel name;
    private final JLabel score;

    public PointPanel(String teamName) {
        name = new JLabel(teamName, SwingConstants.CENTER);
        name.setFont(name.getFont().deriveFont(Font.BOLD, 24f));

        score = new JLabel("0", SwingConstants.CENTER);
        score.setFont(score.getFont().deriveFont(Font.BOLD, 64f));

        this.setLayout(new GridLayout(2, 1));
        this.add(name);
        this.add(score);
        this.setOpaque(true);
        this.setBackground(java.awt.Color.WHITE);
    }


    public void setScore(int s) {
        score.setText(String.valueOf(s));
    }

   
    public void setServe(boolean active) {
        if (active) {
            this.setBackground(java.awt.Color.YELLOW);
        } else {
            this.setBackground(java.awt.Color.WHITE);
        }
        this.setOpaque(true);
        this.repaint();
    }
}
