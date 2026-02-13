package com.weg.olamundo.service;

import com.weg.olamundo.DAO.UsuarioDAO;
import com.weg.olamundo.model.Usuario;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioDAO usuarioDAO;

    public UsuarioService(UsuarioDAO usuarioDAO){
        this.usuarioDAO = usuarioDAO;
    }

    public List<Usuario> exibirUsuario() throws SQLException {
        return usuarioDAO.mostrarUsuario();
    }

    public Usuario atualizarUsuario(Usuario usuario, int id) throws SQLException{
        usuario.setId(id);
        usuarioDAO.atualizarUsuario(usuario);
        return usuario;
    }

}
