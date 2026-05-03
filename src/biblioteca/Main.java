package biblioteca;

import biblioteca.modelo.Libro;
import biblioteca.modelo.Material;
import biblioteca.modelo.Revista;
import biblioteca.sistema.SistemaBiblioteca;

public class Main {

    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Libro libro1 = new Libro("LIB-001", "Java desde cero", 2024, "Ana Alvarado", "978-001");
        Libro libro2 = new Libro("LIB-002", "Estructuras de Datos", 2023, "Carlos Perez", "978-002");

        Revista revista1 = new Revista("REV-001", "Tecnologia Hoy", 2025, 12, "Tecnologia");
        Revista revista2 = new Revista("REV-002", "Ciencia Universitaria", 2022, 8, "Ciencia");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(revista1);
        sistema.registrarMaterial(revista2);

        System.out.println("CATALOGO COMPLETO:");
        sistema.mostrarCatalogo();

        System.out.println();

        System.out.println("BUSCAR MATERIAL EXISTENTE:");
        Material materialEncontrado = sistema.buscarMaterial("LIB-001");

        if (materialEncontrado != null) {
            materialEncontrado.mostrarInfo();
        } else {
            System.out.println("Material no encontrado.");
        }

        System.out.println();

        System.out.println("BUSCAR MATERIAL INEXISTENTE:");
        Material materialInexistente = sistema.buscarMaterial("LIB-999");

        if (materialInexistente != null) {
            materialInexistente.mostrarInfo();
        } else {
            System.out.println("Material no encontrado.");
        }

        System.out.println();

        System.out.println("LISTA DE ESPERA:");
        libro1.setDisponible(false);
        sistema.agregarEspera("LIB-001", "Manuel");
        sistema.agregarEspera("LIB-001", "Laura");
        sistema.agregarEspera("LIB-001", "Sofia");

        System.out.println("Primer usuario en espera: " + sistema.siguienteEnEspera("LIB-001"));
        System.out.println("Segundo usuario en espera: " + sistema.siguienteEnEspera("LIB-001"));

        System.out.println();

        System.out.println("MEMBRESIAS:");
        System.out.println("Registrar Manuel: " + sistema.registrarMiembro("Manuel"));
        System.out.println("Registrar Laura: " + sistema.registrarMiembro("Laura"));
        System.out.println("Registrar Sofia: " + sistema.registrarMiembro("Sofia"));
        System.out.println("Registrar Manuel otra vez: " + sistema.registrarMiembro("Manuel"));

        System.out.println("Manuel tiene membresia: " + sistema.tieneMembresia("Manuel"));
        System.out.println("Carlos tiene membresia: " + sistema.tieneMembresia("Carlos"));
    }
}

