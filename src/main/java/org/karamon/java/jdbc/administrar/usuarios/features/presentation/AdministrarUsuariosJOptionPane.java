package org.karamon.java.jdbc.administrar.usuarios.features.presentation;

import org.karamon.java.jdbc.administrar.usuarios.features.data.local.UsuarioRepositorio;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.modelo.Usuario;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.repositorio.Repositorio;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.servicio.ConexionBaseDatos;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AdministrarUsuariosJOptionPane {


    public static void main(String[] args) {

        try (Connection connection = ConexionBaseDatos.getInstance();
             Scanner scanner = new Scanner(System.in)) {

            Repositorio<Usuario> usuarioRepositorio = new UsuarioRepositorio();

            int opcionIndice = 0;

            Map<String, Integer> operaciones = new LinkedHashMap<>();
            operaciones.put("Actualizar", 1);
            operaciones.put("Eliminar", 2);
            operaciones.put("Agregar", 3);
            operaciones.put("Listar", 4);
            operaciones.put("Salir", 5);

            do {
                Object[] opArreglo = operaciones.keySet().toArray();

                Object opcion = JOptionPane.showInputDialog(
                        null,
                        "Seleccione una operación",
                        "Mantenedor de Usuarios",
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        opArreglo,
                        opArreglo[0]
                );

                if (opcion == null) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Debe seleccionar una operación."
                    );
                    continue;
                }

                opcionIndice = operaciones.get(opcion.toString());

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

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Usuario actualizado correctamente."
                            );

                        } else {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "No existe un usuario con ese ID en la base de datos."
                            );
                        }
                    }

                    case 2 -> {
                        System.out.print("Ingresar el ID del usuario para eliminar: ");
                        id = scanner.nextLong();
                        scanner.nextLine();

                        usuarioRepositorio.eliminar(id);

                        JOptionPane.showMessageDialog(
                                null,
                                "Usuario eliminado correctamente."
                        );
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

                        JOptionPane.showMessageDialog(
                                null,
                                "Usuario agregado correctamente."
                        );
                    }

                    case 4 -> {
                        StringBuilder listadoUsuarios = new StringBuilder();

                        usuarioRepositorio.listar().forEach(usuario ->
                                listadoUsuarios.append(usuario).append("\n")
                        );

                        JOptionPane.showMessageDialog(
                                null,
                                listadoUsuarios.length() > 0
                                        ? listadoUsuarios.toString()
                                        : "No existen usuarios registrados.",
                                "Listado de usuarios",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }

                    case 5 -> JOptionPane.showMessageDialog(
                            null,
                            "Cerrando aplicación..."
                    );
                }

            } while (opcionIndice != operaciones.get("Salir"));

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }





}
