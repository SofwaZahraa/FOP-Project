/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
public class Main {
    public static void main(String[] args) {
        try {
            WebServer.main(args);
        } catch (Exception e) {
            System.out.println("Unable to start website:");
            e.printStackTrace();
        }
    }
}
