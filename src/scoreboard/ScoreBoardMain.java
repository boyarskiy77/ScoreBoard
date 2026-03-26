/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scoreboard;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Arbeit_hk
 */
public class ScoreBoardMain {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) throws InterruptedException {
        ScoreBoard myScoreBoard=new ScoreBoard();
        ScoreBoardController myController=new ScoreBoardController(myScoreBoard);
    }
   
}
