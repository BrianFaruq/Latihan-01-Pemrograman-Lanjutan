/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

/**
 *
 * @author brian
 */
public class App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        bidangDuaDimensi square = new bujurSangkar("Bujur Sangkar", 6);
        bidangDuaDimensi circle = new Lingkaran("Lingkaran", 7);

        square.info();
        System.out.println("Area: " + square.area());

        System.out.println();

        circle.info();
        System.out.println("Area: " + circle.area());
    }
    
}
