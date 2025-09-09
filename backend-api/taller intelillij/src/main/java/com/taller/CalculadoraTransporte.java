// src/main/java/com/taller/CalculadoraTransporte.java
package com.taller;

public class CalculadoraTransporte {

    private double costoCombustible;
    private double costoSalario;
    private double ingresos;
    private double ganancia;

    public void calcularCostos(double valorGalon, double cantidadGalones, double salarioConductor) {
        this.costoCombustible = valorGalon * cantidadGalones;
        this.costoSalario = salarioConductor;
    }

    public void calcularIngresos(String tipoVehiculo, double valorTonelada) {
        int toneladas;
        switch (tipoVehiculo.toLowerCase()) {
            case "camion":
                toneladas = 10;
                break;
            case "turbo":
                toneladas = 5;
                break;
            case "doble troque":
                toneladas = 20;
                break;
            case "mula":
                toneladas = 30;
                break;
            default:
                System.out.println("Tipo de vehículo no válido. Usando valor por defecto de 0 toneladas.");
                toneladas = 0;
                break;
        }
        this.ingresos = toneladas * valorTonelada;
    }

    public void calcularGanancia() {
        this.ganancia = this.ingresos - (this.costoCombustible + this.costoSalario);
    }

    public double getCostoTotal() {
        return this.costoCombustible + this.costoSalario;
    }

    public double getIngresos() {
        return this.ingresos;
    }

    public double getGanancia() {
        return this.ganancia;
    }
}