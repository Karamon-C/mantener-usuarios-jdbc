package org.karamon.java.jdbc.administrar.usuarios.features.presentation;

import org.karamon.java.jdbc.administrar.usuarios.features.data.local.UsuarioRepositorio;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.modelo.Usuario;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.repositorio.Repositorio;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.servicio.ConexionBaseDatos;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AdministrarUsuariosMap {

    public static void main(String[] args) {

        try (Connection connection = ConexionBaseDatos.getInstance();
             Scanner scanner = new Scanner(System.in)) {

            Repositorio<Usuario> usuarioRepositorio = new UsuarioRepositorio();

            int opcionIndice;

            Map<String, Integer> operaciones = new LinkedHashMap<>();
            operaciones.put("Actualizar", 1);
            operaciones.put("Eliminar", 2);
            operaciones.put("Agregar", 3);
            operaciones.put("Listar", 4);
            operaciones.put("Salir", 5);

            do {
                System.out.println("\n===== MANTENEDOR DE USUARIOS =====");

                operaciones.forEach((operacion, numero) ->
                        System.out.println(numero + ". " + operacion));

                System.out.print("\nSeleccione una operación: ");

                opcionIndice = scanner.nextInt();
                scanner.nextLine();

                Long id;
                String username;
                String password;
                String email;

                switch (opcionIndice) {

                    case 1 -> {
                        System.out.print("Ingresar el ID del usuario para actualizar: ");
                        id = scanner.nextLong();
                        scanner.nextLine();

                        Usuario usuario = usuarioRepositorio.porId(id);

                        if (usuario != null) {
                            System.out.print("Ingresar el username: ");
                            username = scanner.nextLine();

                            System.out.print("Ingresar el password: ");
                            password = scanner.nextLine();

                            System.out.print("Ingresar el email: ");
                            email = scanner.nextLine();

                            usuario.setUsername(username);
                            usuario.setPassword(password);
                            usuario.setEmail(email);

                            usuarioRepositorio.guardar(usuario);

                            System.out.println("Usuario actualizado correctamente.");

                        } else {
                            System.out.println("No existe un usuario con ese ID en la base de datos.");
                        }
                    }

                    case 2 -> {
                        System.out.print("Ingresar el ID del usuario para eliminar: ");
                        id = scanner.nextLong();
                        scanner.nextLine();

                        usuarioRepositorio.eliminar(id);

                        System.out.println("Usuario eliminado correctamente.");
                    }

                    case 3 -> {
                        System.out.print("Ingresar el username: ");
                        username = scanner.nextLine();

                        System.out.print("Ingresar el password: ");
                        password = scanner.nextLine();

                        System.out.print("Ingresar el email: ");
                        email = scanner.nextLine();

                        Usuario usuario = new Usuario();
                        usuario.setUsername(username);
                        usuario.setPassword(password);
                        usuario.setEmail(email);

                        usuarioRepositorio.guardar(usuario);

                        System.out.println("Usuario agregado correctamente.");
                    }

                    case 4 -> {
                        System.out.println("\n===== LISTADO DE USUARIOS =====");

                        usuarioRepositorio.listar()
                                .forEach(System.out::println);
                    }

                    case 5 -> System.out.println("Cerrando aplicación...");

                    default -> System.out.println("Opción no válida. Intente nuevamente.");
                }

            } while (opcionIndice != operaciones.get("Salir"));

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }




}
