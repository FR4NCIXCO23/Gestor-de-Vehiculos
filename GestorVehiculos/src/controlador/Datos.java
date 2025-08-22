/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;
import java.util.ArrayList;
import controlador.Vehiculos;
/**
 *
 * @author FRANCISCO JAVIER
 */
public class Datos {
  private ArrayList<Vehiculos> listaVehiculos;

    public Datos() {
        listaVehiculos = new ArrayList<>();
    }

    // Agregar vehículo
    public void agregarVehiculo(Vehiculos v) {
        listaVehiculos.add(v);
    }

    // Eliminar vehículo por índice
    public void eliminarVehiculo(int index) {
        if (index >= 0 && index < listaVehiculos.size()) {
            listaVehiculos.remove(index);
        }
    }

    // Modificar vehículo
    public void modificarVehiculo(int index, Vehiculos v) {
        if (index >= 0 && index < listaVehiculos.size()) {
            listaVehiculos.set(index, v);
        }
    }

    // Obtener lista completa
    public ArrayList<Vehiculos> getListaVehiculos() {
        return listaVehiculos;
    }

    // Buscar vehículo por placas
    public Vehiculos buscarPorPlacas(String placas) {
        for (Vehiculos v : listaVehiculos) {
            if (v.getPlacas().equalsIgnoreCase(placas)) {
                return v;
            }
        }
        return null; // si no lo encuentra
    } 
}
