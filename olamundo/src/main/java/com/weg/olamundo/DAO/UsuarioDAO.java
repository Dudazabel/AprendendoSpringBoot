package com.weg.olamundo.DAO;

import com.weg.olamundo.model.Usuario;
import com.weg.olamundo.util.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioDAO {

    public static List<Usuario> mostrarUsuario()throws SQLException{
        String query = "SELECT nome, idade FROM userr";

        List<Usuario> user = new ArrayList<>();

        try(Connection  conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                String nome =  rs.getString("nome");
                int idade = rs.getInt("idade");

                var usuario = new Usuario(nome, idade);
                user.add(usuario);
            }
        }

        return user;
    }

    public static void criarUsuario(Usuario usuario) throws SQLException{
        String query = "INSERT INTO userr(nome, idade) VALUES (?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1, usuario.getNome());
            stmt.setInt(2, usuario.getIdade());
            stmt.executeUpdate();
        }
    }
}
