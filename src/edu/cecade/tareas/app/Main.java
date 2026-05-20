package edu.cecade.tareas.app;

import edu.cecade.tareas.repositorio.RepositorioMemoriaTareas;
import edu.cecade.tareas.repositorio.RepositorioTareas;
import edu.cecade.tareas.servicio.ServicioTareas;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ServicioTareas servicio = new ServicioTareas(new RepositorioMemoriaTareas());

        int option = -1;

        while (option !=0 ) {

            System.out.println("\n---Registro tareas");
            System.out.println("0. Salir");
            System.out.println("1. Registrar estudiante: ");
            System.out.println("2. Registrar Docente: ");
            System.out.println("3. Hacer tareas: ");
            System.out.println("4. Ver tarea entregada: ");
            System.out.println("5. Marcar tarea como entregada: ");
            System.out.println("6. Cuantos entregaron: ");
            System.out.println("Opciones: ");
            option = Integer.parseInt(sc.nextLine());


            try {
                switch (option) {
                    case 1 -> {
                        System.out.println("Nombre: ");
                        String nom = sc.nextLine();
                        System.out.print("Carnet: ");
                        String car = sc.nextLine();
                        System.out.print("Grado: ");
                        String gra = sc.nextLine();
                        servicio.registrarEstudiante(nom, car, gra);
                        System.out.println("Estudiante registrado: ");


                    }

                    case 2 -> {

                        System.out.print("Nombre: ");
                        String n = sc.nextLine();
                        System.out.print("Código: ");
                        String cod = sc.nextLine();
                        System.out.print("Curso: ");
                        String cur = sc.nextLine();
                        servicio.registrarDocente(n, cod, cur);
                        System.out.println("Docente ");
                    }
                    case 3 -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Título: ");
                        String ti = sc.nextLine();
                        System.out.print("Descripción: ");
                        String des = sc.nextLine();
                        System.out.print("Fecha (AAAA-MM-DD): ");
                        LocalDate fec = LocalDate.parse(sc.nextLine());
                        System.out.print("Carnet del estudiante: ");
                        String ce = sc.nextLine();
                        servicio.crearTarea(id, ti, des, fec, ce);
                        System.out.println("Tarea Finalizada: ");
                    }
                    case 4 -> {

                        System.out.print("Ingresa tu Carnet: ");
                        String ce = sc.nextLine();
                        servicio.tareasPorEstudiante(ce).forEach(System.out::println);

                    }
                    case 5 -> {
                        System.out.print("ID tarea: ");
                        int id = Integer.parseInt(sc.nextLine());
                        servicio.marcarEntregada(id);
                        System.out.println("Tarea Realizadas: ");
                    }
                    case 6 -> {
                        System.out.print("Carnet: ");
                        String ce = sc.nextLine();
                        System.out.println("Porcentajes:  " + servicio.porcentaje(ce) + "%");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: " + e.getMessage());
            }


        }

    }
}

