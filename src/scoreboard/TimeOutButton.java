/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scoreboard;

 

 

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

/**
 *
 * @author andre
 */
public class TimeOutButton extends JButton {

    private int countPushes;

    public TimeOutButton(String name) {
        this.setBackground(Color.GREEN);
        this.setName(name);
    }

    public void setAuszeit() {

        this.setText("A");

        Font fettSchrift = new Font(this.getFont().getName(), Font.BOLD, this.getFont().getSize() + 2);
        this.setFont(fettSchrift);

        this.setFont(this.getFont().deriveFont(Font.BOLD));
    }


    public void auszeitVerbrauchen() {
        this.setText("");
        this.setBackground(Color.red);
    }
    
    public void setPushes(){
        this.countPushes++;
    }
    
    public int getPushes(){
        return this.countPushes;
    }

}
