package com.weg.olamundo.DAO;

import com.weg.olamundo.model.Usuario;
import com.weg.olamundo.util.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioDAO {

    public static List<Usuario> mostrarUsuario()throws SQLException{
        String query = "SELECT id, nome, idade FROM userr";

        List<Usuario> user = new ArrayList<>();

        try(Connection  conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome =  rs.getString("nome");
                int idade = rs.getInt("idade");

                var usuario = new Usuario(nome, idade);
                user.add(usuario);
            }
        }

        return user;
    }

    public static void criarUsuario(Usuario usuario) throws SQLException{
        String query = "INSERT INTO userr(id, nome, idade) VALUES (?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            stmt.setInt(1, usuario.getId());
            stmt.setString(2, usuario.getNome());
            stmt.setInt(3, usuario.getIdade());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){

            }

        }
    }

    public void atualizarUsuario(Usuario usuario) throws SQLException{
        String query = "UPDATE userr set nome = ?, idade = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, usuario.getNome());
            stmt.setInt(2, usuario.getIdade());
            stmt.executeUpdate();
        }
    }
}
