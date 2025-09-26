/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinalmontserrat;
import static proyectofinalmontserrat.ProyectoFInalMontserrat.baseDatos;
/**
 *
 * @author MontserratVargas
 *///
public class Reposteria {
    private int id;
    private String nombre;
    private double precio;
//constructores
    public Reposteria(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
//get y set
    public Reposteria(int id) {
        this.id = id;
    }

    public Reposteria() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }


//metodos
    public boolean guardar() {
        boolean guardado = false;
        this.setId(baseDatos.size() + 1);
        guardado = baseDatos.add(this);
        return guardado;
    }

    public boolean modificar() {
        boolean editado = false;
        for (Reposteria fila : baseDatos) {
            if (fila.getId() == this.getId()) {
                fila.setNombre(this.getNombre());
                fila.setPrecio(this.getPrecio());
                editado = true;
                break;
            }
        }
        return editado;
    }
    
    public Reposteria consultar() {
        Reposteria consultado = null;
        for (Reposteria fila : baseDatos) {
            if (fila.getId() == this.getId()) {
                consultado = fila; 
            }

        }
        return consultado;
    }
    
    public String listar() {
        String aux = "Reposteria:\n";
        for (Reposteria fila : baseDatos) {
            aux += "id: " + fila.getId() + ", nombre: " + fila.getNombre() + ", precio: ₡" + fila.getPrecio() +"\n";
        }
        if (aux.equals("Reposteria:\n")) {
            aux="No hay registros disponibles";
        }
        return aux;
    }
    
}
