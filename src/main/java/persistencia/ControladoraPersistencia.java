package persistencia;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import logica.Duenio;
import logica.Mascota;
import persistencia.exceptions.NonexistentEntityException;

public class ControladoraPersistencia {
    DuenioJpaController duenioJpaController = new DuenioJpaController();
    MascotaJpaController mascotaJpaController = new MascotaJpaController();

    public void guardar(Duenio duenio, Mascota mascota) {
//        Creamos en la DB el dueño y la mascota
        duenioJpaController.create(duenio);
        mascotaJpaController.create(mascota);
    }

    public List<Mascota> mostrarMascotas() {
        return mascotaJpaController.findMascotaEntities();
    }

    public void eliminarMascota(int num_cliente) {
        try{
            mascotaJpaController.destroy(num_cliente);
        } catch(NonexistentEntityException ex){
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Mascota mostrarMascota(int num_cliente) {
        return mascotaJpaController.findMascota(num_cliente);
    }

    public void modificarMascota(Mascota mascota) {
        try {
            mascotaJpaController.edit(mascota);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Duenio mostrarDuenio(int id_duenio) {
        return duenioJpaController.findDuenio(id_duenio);
    }

    public void modificarDuenio(Duenio duenio) {
        try {
            duenioJpaController.edit(duenio);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
