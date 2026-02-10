/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author brian
 */
public abstract class bidangDuaDimensi {
    protected String name;
    public bidangDuaDimensi(String nama) {
        this.name = nama;
    }
    public void info() {
        System.out.println("Nama Bidang: " + name);
    }
    public abstract double area();
}
