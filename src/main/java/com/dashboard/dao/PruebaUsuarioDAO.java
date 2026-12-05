
package com.dashboard.dao;

import com.dashboard.model.Usuario;

public class PruebaUsuarioDAO {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        String correo = "prueba@dashboard.com";
        String contrasena = "Prueba123";

        Usuario usuario = dao.iniciarSesion(
                correo,
                contrasena
        );

        if (usuario != null) {

            System.out.println("Inicio de sesión exitoso.");
            System.out.println("ID: " + usuario.getIdUsuario());
            System.out.println("Nombre: " + usuario.getNombre());
            System.out.println("Rol: " + usuario.getRol());

        } else {

            System.out.println("Correo o contraseña incorrectos.");
        }
    }
}
