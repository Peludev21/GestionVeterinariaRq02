package co.edu.uniquindio.poo.app;
import co.edu.uniquindio.poo.model.Propietario;
import co.edu.uniquindio.poo.model.Mascota;
import co.edu.uniquindio.poo.model.Veterinaria;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Object[] opciones = {"Registrar Mascota","Buscar Mascota","Actualizar nombre Mascota","Eliminar Mascota","Calcular Costo Consulta","Cerrar Programa"};
        Veterinaria veterinaria = new Veterinaria("Vida Animal","900.567.890-5");
        boolean continuar = true;
        while(continuar) {
            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione una opcion",
                    "Seleccion",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );
            switch (seleccion) {
                case 0:
                    // Ingresar Datos de la mascota //
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre de la mascota");
                    String TipoDeAnimal = JOptionPane.showInputDialog("Ingrese que tipo de animal es");
                    String raza = JOptionPane.showInputDialog("Ingrese la raza de la mascota");
                    int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el edad de la mascota"));
                    String identificacion = JOptionPane.showInputDialog("Ingrese el numero de identificacion de la mascota");
                    // Ingresar Datos del propietario //
                    String nombreDelPropietario = JOptionPane.showInputDialog("Ingrese el nombre del propietario");
                    String telefonoDelPropietario = JOptionPane.showInputDialog("Ingrese el telefono de propietario");
                    String direccionDelPropietario = JOptionPane.showInputDialog("Ingrese el direccion del propietario");
                    // Se instancia el propietario //
                    Propietario propietario = new Propietario(nombreDelPropietario, telefonoDelPropietario, direccionDelPropietario);
                    // Se instancia mascota //
                    Mascota mascota = new Mascota(nombre, TipoDeAnimal, raza, identificacion, edad, propietario);
                    veterinaria.agregarMascota(mascota);
                    JOptionPane.showMessageDialog(null, "Mascota registrada con exito");
                    break;
                case 1:
                    String IdObjetivo = JOptionPane.showInputDialog("Ingrese el Id de la mascota");
                    Mascota mascotaEncontrada = veterinaria.buscarMascota(IdObjetivo);
                    JOptionPane.showMessageDialog(null, mascotaEncontrada.toString());
                    break;
                case 2:
                    // Primero se busca la mascota, para no segun el dato que necesite ser cambiado //
                    String identificacionMascota = JOptionPane.showInputDialog("Ingrese la identificacion de la mascota que busca");

                    String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre de la mascota");
                    veterinaria.actualizarNombreDeMascota(nuevoNombre,identificacionMascota);
                    JOptionPane.showMessageDialog(null, "Nombre de la mascota actualizada con exito");
                    break;
                case 3:
                    String Id = JOptionPane.showInputDialog("Ingrese el Id de la mascota a eliminar");
                    veterinaria.eliminarMascota(Id);
                    JOptionPane.showMessageDialog(null, "Mascota eliminada con exito");
                    break;
                case 4:
                    String identificacionABuscar =  JOptionPane.showInputDialog(null, "Ingrese el Id de la mascota que busca");
                    Mascota mascotaIdentificada = veterinaria.buscarMascota(identificacionABuscar);
                    int costoTotal = veterinaria.calcularCostoConsulta(identificacionABuscar);
                    JOptionPane.showMessageDialog(null,"El costo de la consulta es: " + costoTotal);

                case 5:
                    JOptionPane.showMessageDialog(null, "Cerrando Programa...");
                    continuar = false;
                    break;
            }
        }

    }

}
