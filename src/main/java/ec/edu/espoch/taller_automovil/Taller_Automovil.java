/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.taller_automovil;

/**
 *
 * @author alvar
 */
public class Taller_Automovil {

    public static void main(String[] args) {
        Automovil autoUno = new Automovil ("Ford ", 2018, 3, 4, 4, 190, tipoColor.ROJO, 100, tipoCom.DIESEL, tipoA.COMPACTO);
        autoUno.imprimir();
        autoUno.setVelocidadActual(100);
        System.out.println("Velocidad actual= "+autoUno.getVelocidadActual());
        autoUno.acelerar(20);
        System.out.println("Velocidad actual= "+autoUno.getVelocidadActual() );
        autoUno.desacelerar(50);
        System.out.println("Velocidad actual= "+autoUno.getVelocidadActual());
        autoUno.frenar();
        System.out.println("Velocidad actual= "+autoUno.getVelocidadActual());
        autoUno.desacelerar(20);
    }
}
