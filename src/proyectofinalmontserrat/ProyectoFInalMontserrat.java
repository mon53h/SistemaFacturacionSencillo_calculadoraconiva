/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinalmontserrat;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author MontserratVargas
 */
public class ProyectoFInalMontserrat {
    public static ArrayList <Reposteria> baseDatos = new ArrayList();
            

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int consecutivoFactura = 1;
        String menu = "BIENVENIDO A REPOSTERIA BRISAS MÁGICAS\n"
                + "Menu Principal:\n "
                + "1. Registrar Reposteria\n"
                + "2. Modificar Reposteria\n"
                + "3. Consultar un Producto de Reposteria\n"
                + "4. Lista de Reposteria\n"
                + "5. Crear una factura\n"
                + "6. Salir";
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            Reposteria myReposteria = null;
            int id = 0;
            String nombre;
            int precio;
            switch (opcion) {
                case 1:
                    nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto de reposteria");
                    precio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el precio unitario del producto de reposteria"));
                    myReposteria = new Reposteria(id, nombre, precio);
                    boolean guardado = myReposteria.guardar();
                    if (guardado) {
                        JOptionPane.showMessageDialog(null, "El producto de reposteria se agrego correctamente");
                    } else {
                        JOptionPane.showMessageDialog(null, "El articulo no se guardo, Vuelve a intentarlo");
                    }
                    break;
                case 2:
                    boolean modificado = false;
                    id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el Id del producto de reposteria a modificar"));
                    myReposteria = new Reposteria(id);
                    myReposteria = myReposteria.consultar();
                    if (myReposteria != null) {
                        nombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre del producto de reposteria");
                        precio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el  nuevo precio unitario del producto de reposteria"));
                        myReposteria = new Reposteria(id, nombre, precio);
                        modificado = myReposteria.modificar();
                    }
                    if (modificado) {
                        JOptionPane.showMessageDialog(null, "Producto de reposteria modificado exitosamente");
                    } else {
                        JOptionPane.showMessageDialog(null, "El producto de reposteria no se modifico, intente nuevamente");
                    }
                    break;
                case 3:
                    id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el Id del producto de reposteria a consultar"));
                    myReposteria = new Reposteria(id);
                    myReposteria = myReposteria.consultar();
                    if (myReposteria != null) {
                        String contenido = "id: " + myReposteria.getId() + ", nombre: " + myReposteria.getNombre() + ", precio: ₡" + myReposteria.getPrecio() + "\n";
                        JOptionPane.showMessageDialog(null, contenido);
                    } else {
                        JOptionPane.showMessageDialog(null, "El producto de reposteria NO EXISTE");
                    }
                    break;
                case 4:
                    myReposteria = new Reposteria();
                    String reposteria = myReposteria.listar();
                    JOptionPane.showMessageDialog(null, reposteria);
                    break;
                case 5:
                    //factura
                    int cancelar = 0;
                    String nombreCliente = JOptionPane.showInputDialog("Ingrese el nombre del cliente");
                    String dirección = JOptionPane.showInputDialog("Ingrese la direccion del cliente");
                    String numeroTeléfono = JOptionPane.showInputDialog("Ingrese el numero telefonico del cliente");
                    ArrayList<Reposteria> carritoCompra = new ArrayList<>();
                    double precioNeto = 0;
                    double iva = 0;
                    double precioTotal = 0;
                                        
                    String factura = "Fac #"+consecutivoFactura+"\nNombre: "+ nombreCliente+"\nDireccion: "+dirección+"\nTelefono: "+ numeroTeléfono +"\nArticulos:\n";
                    do {
                        id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el Id del producto de reposteria a facturar"));
                        myReposteria = new Reposteria(id);
                        myReposteria = myReposteria.consultar();
                        if (myReposteria != null) {
                            carritoCompra.add(myReposteria);
                             JOptionPane.showMessageDialog(null, "Producto agregado con exito");
                        } else {
                            JOptionPane.showMessageDialog(null, "El producto de reposteria NO EXISTE");
                        }
                        cancelar = Integer.parseInt(JOptionPane.showInputDialog("1. Agregar otro producto\n2. Finalizar factura"));
                    } while (cancelar != 2);

                    for (Reposteria fila : carritoCompra) {
                        factura += "id: " + fila.getId() + ", nombre: " + fila.getNombre() + ", precio: ₡" + fila.getPrecio() + "\n";
                        precioNeto= precioNeto+ fila.getPrecio();
                    }
                    if (carritoCompra.isEmpty()) {
                          JOptionPane.showMessageDialog(null,"Debe ingresar almenos un producto, vuelva a intentar su facturacion");
                    }else{
                      iva = precioNeto * 0.13;
                    precioTotal =  precioNeto + iva;
                    factura+="Precio neto: "+precioNeto+"\nIVA: "+iva+"\nPrecio Total: "+precioTotal;
                     JOptionPane.showMessageDialog(null,factura);
                     consecutivoFactura++;  
                    }
                    
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema");
                    break;
                    default:
                      JOptionPane.showMessageDialog(null, "La opcion seleccionada no existe en este menu");  
            }

        } while (opcion != 6);
    }
    
}
