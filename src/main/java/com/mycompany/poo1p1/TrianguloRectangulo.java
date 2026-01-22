/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poo1p1;

/**
 *
 * @author chavez
 */
public class TrianguloRectangulo {

    double base;
    double altura;

    public TrianguloRectangulo() {
    }

    public TrianguloRectangulo(double b, double a) {
        this.base = b;
        this.altura = a;
    }

    public double getHipotenusa(double base, double altura) {
        try {
            double hipo = Math.sqrt((Math.pow(base, 2) + Math.pow(altura, 2)));

            return hipo;
        } catch (Exception e) {
        }
        return 0.00;
    }

    public double getHipotenusa() {
        try {
            return getHipotenusa(base, base);
        } catch (Exception e) {
        }
        return 0.00;
    }

    public double getPerimetro(double base, double altura) {
        try {
            return base + altura + getHipotenusa();
        } catch (Exception e) {
        }
        return 0.00;
    }

    public double getPerimetro() {
        try {
            return getPerimetro(base, altura);
        } catch (Exception e) {
        }
        return 0.00;
    }
    
    public double getArea(){
        try {
            return getArea(base, altura);
        } catch (Exception e) {
        }
        return 0.00;
    }
    
    public double getArea(double base, double altura){
        try {
            return (base * altura) / 2;
        } catch (Exception e) {
        }
        return 0.00;
    }
    
    public double getAltura() {
        return altura;
    }

    public double getBase() {
        return base;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setBase(double base) {
        this.base = base;
    }

}
