/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
class KonversiSuhu1{
    double celciusfahrenheit(double c){
        return (c * 9/5) + 32;
    }
    double celciusreamur(double c){
        return c * 4/5;
    }
}

class KonversiSuhu2 extends KonversiSuhu1{
    double fahrenheitreamur(double f){
        return (f-32) * 4/9;
    }
}

public class DemoKonversiSuhu {
    public static void main(String[] args) {

    KonversiSuhu2 suhu = new KonversiSuhu2();
    double nilai = 100;

    System.out.println("Celcius ke Fahrenheit : " + suhu.celciusfahrenheit(26));
    System.out.println("Celcius ke Reamur     : " + suhu.celciusreamur(18));
    System.out.println("Fahrenheit ke Reamur  : " + suhu.fahrenheitreamur(186));
    } 
}
