/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poo1p1;

/**
 *
 * @author chavez
 */
public class Numbers {
    double num1;
    double num2;
    
    public void setNum1(double n){
        this.num1 = n;
    }
    public void setNum2(double n){
        this.num2 = n;
    }

    public double getNum1() {
        return num1;
    }

    public double getNum2() {
        return num2;
    }
    
    
    
    public double sumar(){
        try {
            return num1 + num2;
        } catch (Exception e) {
        }
        return 0.0;
    }

    public Numbers(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }
    
    public Numbers(){}
    
    
    
}
