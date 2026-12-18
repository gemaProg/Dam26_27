package Animales.Polimorfismo;

import java.util.Random;

public class Fecha {
    //atributos
    private int dia;
    private int mes;
    private int anyo;

    public Fecha(int dia, int mes, int anyo){
        this.dia = dia;
        this.mes = mes;
        this.anyo = anyo;
    }
    public Fecha(){
        Random random = new Random();
        dia = random.nextInt(1,32);
        mes = random.nextInt(1,13);
        anyo = random.nextInt(2000,2030);
    }

    public Fecha(String fecha){
        //1/1/2027->split

    }



//    public Fecha(int d, int m, int a){
//        dia = d;
//        mes = m;
//        anyo = a;
//    }

    public int getDia(){
        return dia;
    }
    public int getMes(){
        return mes;
    }
    public int getAnyo(){
        return anyo;
    }

    public void setDia(int dia){
        this.dia = dia;
    }
    public void setMes(int mes){
        this.mes = mes;
    }
    public void setAnyo(int anyo){
        this.anyo = anyo;
    }

    public String toString(){
        return dia+ "/"+ mes+"/"+ anyo;
    }

}
