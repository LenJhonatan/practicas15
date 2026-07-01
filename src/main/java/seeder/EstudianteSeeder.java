package seeder;

import java.util.List;
import org.springframework.stereotype.Component;

import model.Estudiante;

@Component
public class EstudianteSeeder {

    public List<Estudiante> obtenerEstudiantesDemo() {
        return List.of(
            new Estudiante(null, "00331277", "Escalante", "Toribio", "Sandro Selim", "sandro.escalante@upn.pe"),
            new Estudiante(null, "00353863", "Sanchez", "Lozano", "Mirko Emerson", "mirko.sanchez@upn.pe"),
            new Estudiante(null, "00352336", "Zelada", "Centurion", "Carlo Aron", "carlo.zelada@upn.pe"),
            new Estudiante(null, "00354224", "Castrejon", "Tongombol", "Jamer Alexander", "jamer.castrejon@upn.pe"),
            new Estudiante(null, "00309779", "Rivera", "Garcia", "Franco Orestes", "franco.rivera@upn.pe"),
            new Estudiante(null, "00297543", "Sanchez", "Montoya", "Stefany Lizett", "stefany.sanchez@upn.pe"),
            new Estudiante(null, "00271864", "Arana", "Narro", "Cesar Enrique", "cesar.arana@upn.pe"),
            new Estudiante(null, "00229225", "Guevara", "Flores", "Luis Miguel", "luis.guevara@upn.pe"),
            new Estudiante(null, "00342055", "Huaripata", "Terrones", "Wilmer Jhanpier", "wilmer.huaripata@upn.pe"),
            new Estudiante(null, "00294896", "Jaeger", "Vigo", "Alejandro", "alejandro.jaeger@upn.pe"),
            new Estudiante(null, "00349051", "Alva", "Alvarez", "Diego Yerson", "diego.alva@upn.pe"),
            new Estudiante(null, "00345033", "Cerna", "Sanchez", "Standy Omar Alexander", "standy.cerna@upn.pe"),
            new Estudiante(null, "00389195", "Cotrina", "Ocas", "Keila Carmen", "keila.cotrina@upn.pe"),
            new Estudiante(null, "00193987", "Bonon", "Fernandez", "Josue Samuel", "josue.bonon@upn.pe"),
            new Estudiante(null, "00329682", "Huangal", "Briones", "Gibson Belizario", "gibson.huangal@upn.pe"),
            new Estudiante(null, "00323490", "Llanos", "Mendoza", "Lenis Jhonatan", "lenis.llanos@upn.pe"),
            new Estudiante(null, "00313511", "Medina", "Atalaya", "Edmar Arlen", "edmar.medina@upn.pe"),
            new Estudiante(null, "00373056", "Aguilar", "Garcia", "Luis Fernando", "luis.aguilar@upn.pe"),
            new Estudiante(null, "00371991", "Cortez", "Aguilar", "Yersi", "yersi.cortez@upn.pe"),
            new Estudiante(null, "00371313", "Quisquiche", "Carrera", "Brayan Jhoel", "brayan.quisquiche@upn.pe")
        );
    }
}