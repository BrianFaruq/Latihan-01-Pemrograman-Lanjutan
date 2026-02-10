/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author brian
 */
public class bujurSangkar extends bidangDuaDimensi {
     private double side;
    public bujurSangkar(String nama, double sisi) {
        super(nama);
        this.side = sisi;
    }
    @Override
    public double area() {
        return side * side;
    }
}
