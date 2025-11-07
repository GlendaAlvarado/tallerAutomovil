/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.taller_automovil;

/**
 *
 * @author alvar
 */
public class Automovil {
    private String marca;
    private int modelo;
    private int motor;
    private int numeroPuerta;
    private int cantidadAsientos;
    private int velocidadMaxima;
    private tipoColor color;
    private int velocidadActual;
    private tipoCom combustible;    
    private tipoA tipoAutomovil;

    public Automovil(String marca, int modelo, int motor, int numeroPuerta, int cantidadAsientos, int velocidadMaxima, tipoColor color, int velocidadActual, tipoCom combustible, tipoA tipoAutomovil) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.numeroPuerta = numeroPuerta;
        this.cantidadAsientos = cantidadAsientos;
        this.velocidadMaxima = velocidadMaxima;
        this.color = color;
        this.velocidadActual = velocidadActual;
        this.combustible = combustible;
        this.tipoAutomovil = tipoAutomovil;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public void setMotor(int motor) {
        this.motor = motor;
    }

    public void setNumeroPuerta(int numeroPuerta) {
        this.numeroPuerta = numeroPuerta;
    }

    public void setCantidadAsientos(int cantidadAsientos) {
        this.cantidadAsientos = cantidadAsientos;
    }

    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    public void setColor(tipoColor color) {
        this.color = color;
    }

    public void setVelocidadActual(int velocidadActual) {
        if (velocidadActual >= 0 && velocidadActual <= this.velocidadMaxima) { // Validación
            this.velocidadActual = velocidadActual;
        } else {
            System.out.println("Velocidad no válida.");
        }
    }

    public void setCombustible(tipoCom combustible) {
        this.combustible = combustible;
    }

    public void setTipoAutomovil(tipoA tipoAutomovil) {
        this.tipoAutomovil = tipoAutomovil;
    }

    public String getMarca() {
        return marca;
    }

    public int getModelo() {
        return modelo;
    }

    public int getMotor() {
        return motor;
    }

    public int getNumeroPuerta() {
        return numeroPuerta;
    }

    public int getCantidadAsientos() {
        return cantidadAsientos;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public tipoColor getColor() {
        return color;
    }

    public int getVelocidadActual() {
        return velocidadActual;
    }

    public tipoCom getCombustible() {
        return combustible;
    }

    public tipoA getTipoAutomovil() {
        return tipoAutomovil;
    }
    
    public void acelerar(int incremento) {
        if (incremento > 0) {
            this.velocidadActual += incremento;
            if (this.velocidadActual > this.velocidadMaxima) {
                this.velocidadActual = this.velocidadMaxima;
            }
        } else {
            System.out.println("El incremento debe ser positivo.");
        }
    }
    public void desacelerar(int decremento) {
        if (decremento > 0) {
            this.velocidadActual -= decremento;
            if (this.velocidadActual < 0) {
                this.velocidadActual = 0;
            }
        } else {
            System.out.println("El decremento debe ser positivo.");
        }
    }
    public void frenar() {
        this.velocidadActual = 0;
    }
    public double calcularTiempoLlegada(int distancia) {
        if (this.velocidadActual > 0) {
            return (double) distancia / this.velocidadActual;
        } else {
            System.out.println("No se puede calcular el tiempo con velocidad 0.");
            return Double.POSITIVE_INFINITY; 
        }
    }
    public void imprimir() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Motor: " + motor);
        System.out.println("Numero de Puertas: " + numeroPuerta);
        System.out.println("Cantidad de Asientos: " + cantidadAsientos);
        System.out.println("Velocidad Maxima: " + velocidadMaxima);
        System.out.println("Color: " + color);
        System.out.println("Tipo de Combustible: " + combustible);
        System.out.println("Velocidad Actual: " + velocidadActual);        
        System.out.println("Tipo de Automovil: " + tipoAutomovil);

    }

}
