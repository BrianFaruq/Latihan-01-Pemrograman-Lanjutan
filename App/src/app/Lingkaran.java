/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author brian
 */
public class Lingkaran extends bidangDuaDimensi{
     private double radius;
    public Lingkaran(String nama, double radius) {
        super(nama);
        this.radius = radius;
    }
    @Override
    public double area() {
        return 3.14 * radius * radius;
    }
}
