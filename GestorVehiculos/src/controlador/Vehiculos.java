/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;
import java.util.Date;
/**
 *
 * @author FRANCISCO JAVIER
 */
public class Vehiculos {
   private String modelo;
    private String placas;
    private String marca;
    private int añoFabricacion;
    private String tipoMotor;
    private int numeroPuertas;
    private String edicion;
    private Date fechaRegistro;

    public Vehiculos(String modelo, String placas, String marca, int añoFabricacion,
                    String tipoMotor, int numeroPuertas, String edicion, Date fechaRegistro) {
        this.modelo = modelo;
        this.placas = placas;
        this.marca = marca;
        this.añoFabricacion = añoFabricacion;
        this.tipoMotor = tipoMotor;
        this.numeroPuertas = numeroPuertas;
        this.edicion = edicion;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y Setters
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getPlacas() { return placas; }
    public void setPlacas(String placas) { this.placas = placas; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getAñoFabricacion() { return añoFabricacion; }
    public void setAñoFabricacion(int añoFabricacion) { this.añoFabricacion = añoFabricacion; }

    public String getTipoMotor() { return tipoMotor; }
    public void setTipoMotor(String tipoMotor) { this.tipoMotor = tipoMotor; }

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }

    public String getEdicion() { return edicion; }
    public void setEdicion(String edicion) { this.edicion = edicion; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    @Override
    public String toString() {
        return modelo + " - " + placas + " - " + marca + " - " + añoFabricacion;
    }
}
