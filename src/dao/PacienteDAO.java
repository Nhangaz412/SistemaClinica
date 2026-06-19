/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connection.ConnectionFactory;
import model.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public void salvar(Paciente p) {

        String sql =
        "INSERT INTO paciente(nome,cpf,telefone,endereco) VALUES(?,?,?,?)";

        try {

            Connection con =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setString(3, p.getTelefone());
            stmt.setString(4, p.getEndereco());

            stmt.execute();

            System.out.println("Salvo com sucesso");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
    public boolean cpfExiste(String cpf) {

    String sql =
            "SELECT * FROM paciente WHERE cpf=?";

    try {

        Connection con =
                ConnectionFactory.getConnection();

        PreparedStatement stmt =
                con.prepareStatement(sql);

        stmt.setString(1, cpf);

        ResultSet rs =
                stmt.executeQuery();

        return rs.next();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return false;
}
    public void atualizar(Paciente p) {

    String sql =
    "UPDATE paciente SET nome=?, cpf=?, telefone=?, endereco=? WHERE id=?";

    try {

        Connection con = ConnectionFactory.getConnection();

        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, p.getNome());
        stmt.setString(2, p.getCpf());
        stmt.setString(3, p.getTelefone());
        stmt.setString(4, p.getEndereco());
        stmt.setInt(5, p.getId());

        stmt.execute();

        System.out.println("Atualizado com sucesso");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public void deletar(int id) {

    String sql = "DELETE FROM paciente WHERE id=?";

    try {

        Connection con = ConnectionFactory.getConnection();

        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.execute();

        System.out.println("Eliminado com sucesso");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public List<Paciente> pesquisar(String nome) {

    List<Paciente> lista = new ArrayList<>();

    String sql = "SELECT * FROM paciente WHERE nome LIKE ?";

    try {

        Connection con = ConnectionFactory.getConnection();

        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, "%" + nome + "%");

        ResultSet rs = stmt.executeQuery();

        while(rs.next()) {

            Paciente p = new Paciente();

            p.setId(rs.getInt("id"));
            p.setNome(rs.getString("nome"));
            p.setCpf(rs.getString("cpf"));
            p.setTelefone(rs.getString("telefone"));
            p.setEndereco(rs.getString("endereco"));

            lista.add(p);

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;
}

    public List<Paciente> listar() {

        List<Paciente> lista = new ArrayList<>();

        String sql = "SELECT * FROM paciente";

        try {

            Connection con =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {

                Paciente p = new Paciente();

                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setCpf(rs.getString("cpf"));
                p.setTelefone(rs.getString("telefone"));
                p.setEndereco(rs.getString("endereco"));

                lista.add(p);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;

    }

}