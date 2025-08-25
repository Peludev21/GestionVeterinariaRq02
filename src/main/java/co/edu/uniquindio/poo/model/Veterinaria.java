package co.edu.uniquindio.poo.model;
import java.util.ArrayList;
public class Veterinaria {
    private String nombre;
    private String nit;
    private ArrayList<Mascota> listaMascotas;

    public Veterinaria(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        this.listaMascotas = new ArrayList<>();
    }

    public void agregarMascota(Mascota mascota) {
        this.listaMascotas.add(mascota);
    }
    public Mascota buscarMascota(String id){
        for(int i = 0; i < listaMascotas.size(); i++){
            if(listaMascotas.get(i).getNumeroDeIdentificacion().equals(id)){
                return listaMascotas.get(i);
            }
        }
        return null;
    }
    public void actualizarNombreDeMascota(String nuevoNombre, String Id) {
        for(int i = 0; i < listaMascotas.size(); i++){
            if(listaMascotas.get(i).getNumeroDeIdentificacion().equals(nuevoNombre)){
                listaMascotas.get(i).setNombreMascota(nuevoNombre);
                break;
            }
        }
    }
    public void eliminarMascota(String id) {
        for(int i = 0; i < listaMascotas.size(); i++){
            if(listaMascotas.get(i).getNumeroDeIdentificacion().equals(id)){
                listaMascotas.remove(i);
                break;
            }
        }
    }
    public int calcularCostoConsulta(String id){
        int costoBase = 30000;
        Mascota mascotaIdentificada = buscarMascota(id);
        String tipoDeAnimal = mascotaIdentificada.getTipoDeAnimal().toLowerCase();
        if(tipoDeAnimal.equals("gato")) {
            costoBase = costoBase + 15000;
        }else if(tipoDeAnimal.equals("perro")) {
            costoBase = costoBase + 30000;
        }
        if(mascotaIdentificada.getEdad() >= 7 && mascotaIdentificada.getEdad() < 15) {
            costoBase = (int) (costoBase * 1.5);
        } else if (mascotaIdentificada.getEdad() >= 15) {
            costoBase = costoBase * 2;
        }
        return costoBase;
    }
}
