package logica;

import java.util.List;
import persistencia.ControladoraPersistencia;

public class Controladora {
    ControladoraPersistencia controladoraPersistencia = new ControladoraPersistencia();
    
    public void guardar(String nombreMascota, String raza, String color, String nombreDuenio, String observaciones, String celularDuenio, String alergico, String atencionEspecial) {
        
//        Creamos el dueño y asignamos sus valores
        Duenio duenio = new Duenio();
        duenio.setNombre(nombreDuenio);
        duenio.setCelDuenio(celularDuenio);
        
//        Cramos la mascota y asignamos sus valores
        Mascota mascota = new Mascota();
        mascota.setNombre(nombreMascota);
        mascota.setRaza(raza);
        mascota.setColor(color);
        mascota.setAlergico(alergico);
        mascota.setAtencion_especial(atencionEspecial);
        mascota.setObservaciones(observaciones);
        mascota.setDuenio(duenio);
        
        controladoraPersistencia.guardar(duenio, mascota);
    }

    public List<Mascota> mostrarMascotas() {
        return controladoraPersistencia.mostrarMascotas();
    }

    public void eliminarMascota(int num_cliente) {
        controladoraPersistencia.eliminarMascota(num_cliente);
    }

    public Mascota mostrarMascota(int num_cliente) {
        return controladoraPersistencia.mostrarMascota(num_cliente);
    }

    public void modificarMascota(Mascota mascota, String nombreMascota, String raza, String color, String observaciones, String alergico, String atencionEspecial, String nombreDuenio, String celularDuenio) {
        mascota.setNombre(nombreMascota);
        mascota.setRaza(raza);
        mascota.setColor(color);
        mascota.setObservaciones(observaciones);
        mascota.setAlergico(alergico);
        mascota.setAtencion_especial(atencionEspecial);
        
        controladoraPersistencia.modificarMascota(mascota);
        
        Duenio duenio = this.buscarDuenio(mascota.getDuenio().getId_duenio());
        duenio.setNombre(nombreDuenio);
        duenio.setCelDuenio(celularDuenio);
        
        this.modificarDuenio(duenio);
    }

    private Duenio buscarDuenio(int id_duenio) {
        return controladoraPersistencia.mostrarDuenio(id_duenio);
    }

    private void modificarDuenio(Duenio duenio) {
        controladoraPersistencia.modificarDuenio(duenio);
    }
    
    
}
