/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connection.ConnectionFactory;
import model.Medico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    public void salvar(Medico m) {

        String sql =
        "INSERT INTO medico(nome,especialidade,telefone) VALUES(?,?,?)";

        try {

            Connection con =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getEspecialidade());
            stmt.setString(3, m.getTelefone());

            stmt.execute();

            stmt.close();
            con.close();

            System.out.println("Médico salvo com sucesso!");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public List<Medico> listar() {

        List<Medico> lista = new ArrayList<>();

        String sql = "SELECT * FROM medico";

        try {

            Connection con =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {

                Medico m = new Medico();

                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setEspecialidade(rs.getString("especialidade"));
                m.setTelefone(rs.getString("telefone"));

                lista.add(m);

            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;

    }
    public void atualizar(Medico m) {

    String sql =
    "UPDATE medico SET nome=?, especialidade=?, telefone=? WHERE id=?";

    try {

        Connection con =
                ConnectionFactory.getConnection();

        PreparedStatement stmt =
                con.prepareStatement(sql);

        stmt.setString(1, m.getNome());
        stmt.setString(2, m.getEspecialidade());
        stmt.setString(3, m.getTelefone());
        stmt.setInt(4, m.getId());

        stmt.executeUpdate();

        stmt.close();
        con.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    public void deletar(int id) {

    String sql =
    "DELETE FROM medico WHERE id=?";

    try {

        Connection con =
                ConnectionFactory.getConnection();

        PreparedStatement stmt =
                con.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.execute();

        stmt.close();
        con.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    public List<Medico> pesquisar(String nome) {

    List<Medico> lista = new ArrayList<>();

    String sql =
    "SELECT * FROM medico WHERE nome LIKE ?";

    try {

        Connection con =
                ConnectionFactory.getConnection();

        PreparedStatement stmt =
                con.prepareStatement(sql);

        stmt.setString(1, "%" + nome + "%");

        ResultSet rs = stmt.executeQuery();

        while(rs.next()) {

            Medico m = new Medico();

            m.setId(rs.getInt("id"));
            m.setNome(rs.getString("nome"));
            m.setEspecialidade(rs.getString("especialidade"));
            m.setTelefone(rs.getString("telefone"));

            lista.add(m);

        }

        rs.close();
        stmt.close();
        con.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}

}