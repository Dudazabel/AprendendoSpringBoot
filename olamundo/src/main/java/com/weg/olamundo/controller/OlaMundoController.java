package com.weg.olamundo.controller;

import com.weg.olamundo.DAO.UsuarioDAO;
import com.weg.olamundo.model.Usuario;
import com.weg.olamundo.service.UsuarioService;
import org.apache.catalina.Service;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping ("/olamundo")

public class OlaMundoController {

    private final UsuarioService service;
    public OlaMundoController(UsuarioService service){
        this.service = service;
    }

    @GetMapping
    public  List<Usuario> olaMundo(){
        try{
            return service.exibirUsuario();
        }catch(SQLException e){
            e.printStackTrace();
        }
       return null;
    }

    @PostMapping
    public void postUsuario(@RequestBody Usuario user){
        try{
            UsuarioDAO.criarUsuario(user);
        }catch(SQLException erro){
            erro.printStackTrace();
        }
    }

    @PutMapping("/{id}")
    public Usuario putUsuario(@PathVariable int id, @RequestBody Usuario usuario){
        try{
            return service.atualizarUsuario(usuario, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
