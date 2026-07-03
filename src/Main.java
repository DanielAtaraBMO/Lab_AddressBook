//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Agenda agenda = new Agenda();
        Contacto Zara = new Contacto("Zara", "+57 311001123", "zara@email");
        Contacto Lina = new Contacto("Lina", "+57 311111123", "lina@email");
        Contacto Miguel = new Contacto("Miguel","+57 3101231231","miguel@gmail.com");
        Contacto Andres = new Contacto("Andres","+57 3212000052","andres@outlook.com");
        Contacto Daniel = new Contacto("Daniel","+57 3104829999","daniel@gmail.com");
        Contacto Carol = new Contacto("Carol","+57 3201253128","Carol@yahoo.es");

        agenda.agregarContacto(Zara);
        agenda.agregarContacto(Lina);
        agenda.agregarContacto(Miguel);
        agenda.agregarContacto(Andres);

        //Grupo2
        agenda.agregarContacto(Daniel);
        agenda.agregarContacto(Carol);

        agenda.buscarContacto("Daniel");
        agenda.listarContactos();

        agenda.agregarGrupo("Familia");
        agenda.agregarContactoAGrupo("Cristian");

    }
}