/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.classactivity4_2darr;

import static com.mycompany.classactivity4_2darr.majors.ACC;
import static com.mycompany.classactivity4_2darr.majors.CIS;
import javax.swing.JOptionPane;

enum majors {
    ACC, CHEM, CIS, ENG, HIST, PHYS;
}

public class ClassActivity4_2DArr {

    public static void main(String[] args) {
        //Enum code
        System.out.println("The majors offered are");
        for (majors maj : majors.values()) {
            System.out.println(maj + "\t\t");
        }
        String inp = JOptionPane.showInputDialog("Enter a Major: ");
        majors userInp = majors.valueOf(inp.toUpperCase());
          switch (userInp) {
            case ACC, CIS -> System.out.print("Selected major falls in the Business Division");
            case CHEM, PHYS -> System.out.print("Selected major falls in the Business Division");   
            case ENG, HIST -> System.out.print("Selected major falls in the Business Division");
              
        //update to use 
        }
        switch (userInp) {
            case ACC:
                System.out.println("Selected major falls in the Business Division");
                break;
            case CHEM:
                System.out.println("Selected major falls in the Sci Division");
                break;
            case CIS:
                System.out.println("Selected major falls in the Business Division");
                break;
            case ENG:
                System.out.println("Selected major falls in the Humanities Division");
                break;
            case HIST:
                System.out.println("Selected major falls in the Humanities Division");
                break;
            case PHYS:
                System.out.println("Selected major falls in the Sci Division");
                break;
            default:
                System.out.println("KYS");
        }

    }//main class
}//class
