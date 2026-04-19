package org.example;

public class Auto {

    public Auto (String color){
        this.setColor(color);
    }
    private String color = "rojo";

    public boolean darMarcha(){
        return true;
    }

    public void parar(){
        System.out.println("Está detenido");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
