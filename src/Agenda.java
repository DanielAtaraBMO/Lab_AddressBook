import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class Agenda {

    private Map<String ,Contacto > contacto = new HashMap<>();
    private Set<String> gruposdeContacto = new HashSet<>();
    private List<Contacto> orden = new ArrayList<>();

    public void agregarContacto(Contacto c){
        if ( contacto.containsKey(c.getNombre()) ){
            System.out.println("Contacto ya existente");
        }else {
            contacto.put(c.getNombre(),c);
            System.out.println("El contacto: " + c.getNombre() + " fue agragado");
            System.out.println("¡Contacto guardado exitosamente!");
        }
    }

    public void buscarContacto(String nombre){

        Contacto informacion = contacto.get(nombre);
        if ( informacion != null ) {
            System.out.println("El contacto que buscas es: " + informacion);
        }else {
            System.out.println("El contacto no fue encontrado");
        }
    }

    public void eliminarContacto(String nombre){

        Contacto informacion = contacto.get(nombre);
        if( informacion != null ){
            contacto.remove(nombre);
            System.out.println("El contacto de: " + informacion.getNombre() + " fue eliminado correctamente");
        }else{
            System.out.println("El contacto no fue eliminado, debido a que no existe");
        }
    }

    public void listarContactos(){
        Map<String,Contacto> listarcontacto = new TreeMap<>();
        listarcontacto.putAll(this.contacto);
        for (String nombre : listarcontacto.keySet()) {
            System.out.println(nombre);
        }
    }

    public void agregarGrupo(String nombreGrupo){

        gruposdeContacto.add(nombreGrupo);
        System.out.println("Nuevo grupo agregado con el nombre de: " + nombreGrupo);
    }

    public void agregarContactoAGrupo(String nombreDeContacto, String nombreGrupo){

        if(!contacto.containsKey(nombreDeContacto)){
            System.out.println("Error: " + nombreDeContacto + " 'no exite");
            return;
        } else if (!gruposdeContacto.contains(nombreGrupo)) {
            System.out.println("Error: " + nombreGrupo + "no existe");
            return;
        }
        agregarContactoAGrupo().get(nombreGrupo).add(nombreDeContacto);
        System.out.println("Contacto agregado al grupo" + nombreGrupo );


        // Map<String,String> agregarAGrupo = new HashMap<>();

        //agregarAGrupo.put(this.contacto.get(),this.gruposdeContacto);
    }
}
