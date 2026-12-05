package com.dashboard.dao;

import com.dashboard.model.Usuario;
import java.util.Scanner;

public class CrearAdministrador {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String correo = "admin.dashboard@outlook.com";

        UsuarioDAO dao = new UsuarioDAO();

        // Verificar si ya existe la cuenta
        if (dao.buscarPorCorreo(correo) != null) {
            System.out.println("La cuenta administradora ya existe.");
            return;
        }

        System.out.println("=== CREAR ADMINISTRADOR ===");

        System.out.print("Ingresa una contraseña: ");
        String contrasena = scanner.nextLine();

        System.out.print("Confirma la contraseña: ");
        String confirmacion = scanner.nextLine();

        if (contrasena.length() < 10) {
            System.out.println(
                    "La contraseña debe tener al menos 10 caracteres."
            );
            return;
        }

        if (!contrasena.equals(confirmacion)) {
            System.out.println("Las contraseñas no coinciden.");
            return;
        }

        Usuario administrador = new Usuario();

        administrador.setNombre("Administrador");
        administrador.setCorreo(correo);
        administrador.setContrasena(contrasena);
        administrador.setRol("ADMINISTRADOR");

        if (dao.registrar(administrador)) {

            System.out.println("Administrador creado correctamente.");
            System.out.println(
                    "ID generado: " + administrador.getIdUsuario()
            );

        } else {

            System.out.println("No se pudo crear el administrador.");
        }
    }
}
