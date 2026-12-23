package org.karamon.java.jdbc.administrar.usuarios.features.data.local;

import org.karamon.java.jdbc.administrar.usuarios.features.domain.modelo.Usuario;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.repositorio.Repositorio;
import org.karamon.java.jdbc.administrar.usuarios.features.domain.servicio.ConexionBaseDatos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositorio implements Repositorio<Usuario> {
    private Connection getConnection() throws SQLException {
        return ConexionBaseDatos.getInstance();
    }
    @Override
    public List<Usuario> listar() {
        List<Usuario> usuarioList = new ArrayList<>();
        try(Statement stmt = getConnection().createStatement();
            ResultSet rst = stmt.executeQuery("SELECT * FROM usuarios")) {
            while (rst.next()){
                Usuario usuario = crearUsuario(rst);
                usuarioList.add(usuario);
            }
        }catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
        return usuarioList;
    }

    @Override
    public Usuario porId(Long id) {
        Usuario usuario = null;
        try(PreparedStatement stmt = getConnection().prepareStatement("SELECT * FROM usuarios WHERE id=?")) {
            stmt.setLong(1,id);
            try(ResultSet rst = stmt.executeQuery()) {
                if (rst.next()){
                    usuario = crearUsuario(rst);
                }

            }
        }catch (SQLException sqlException){
            sqlException.printStackTrace();
        }

        return usuario;
    }

    @Override
    public void guardar(Usuario usuario) {
          String sql;
          if (usuario.getId() != null && usuario.getId() > 0){
              sql = "UPDATE usuarios SET username=?, password=?,email=? WHERE id=?";
          }else {
            sql = "INSERT INTO usuarios (username,password,email) VALUES(?,?,?)";
          }
          try(PreparedStatement stmt = getConnection().prepareStatement(sql)) {
              stmt.setString(1, usuario.getUsername());
              stmt.setString(2, usuario.getPassword());
              stmt.setString(3, usuario.getEmail());
              if (usuario.getId() != null && usuario.getId() > 0){
                  stmt.setLong(4,usuario.getId());
              }
              stmt.executeUpdate();
          }catch (SQLException sqlException){
              sqlException.printStackTrace();
          }
    }

    @Override
    public void eliminar(Long id) {
        try(PreparedStatement stmt = getConnection().prepareStatement("DELETE FROM usuarios WHERE id=?")) {
            stmt.setLong(1,id);
            stmt.executeUpdate();
        }catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
    }
    private Usuario crearUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getLong("id"));
        usuario.setUsername(rs.getString("username"));
        usuario.setPassword(rs.getString("password"));
        usuario.setEmail(rs.getString("email"));
        return usuario;
    }

}
