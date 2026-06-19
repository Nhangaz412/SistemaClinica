/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connection.ConnectionFactory;
import model.Consulta;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ArrayList;

public class ConsultaDAO {

    public void salvar(Consulta c) {

        String sql =
        "INSERT INTO consulta(paciente,medico,data_consulta,horario) VALUES(?,?,?,?)";
       

        try {

            Connection con =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            stmt.setString(1, c.getPaciente());
            stmt.setString(2, c.getMedico());
            stmt.setString(3, c.getDataConsulta());
            stmt.setString(4, c.getHorario());

            stmt.execute();

            System.out.println("Consulta marcada");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
    public boolean verificarConsulta(
        String medico,
        String data,
        String horario) {

    String sql =
    "SELECT * FROM consulta WHERE medico=? AND data_consulta=? AND horario=?";

    try {

        Connection con =
                ConnectionFactory.getConnection();

        PreparedStatement stmt =
                con.prepareStatement(sql);

        stmt.setString(1, medico);
        stmt.setString(2, data);
        stmt.setString(3, horario);

        ResultSet rs = stmt.executeQuery();

        if(rs.next()) {

            return true;

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return false;

}

    public List<Consulta> listar() {

        List<Consulta> lista = new ArrayList<>();

        String sql = "SELECT * FROM consulta";

        try {

            Connection con =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            java.sql.ResultSet rs = stmt.executeQuery();

            while(rs.next()) {

                Consulta c = new Consulta();

                c.setId(rs.getInt("id"));
                c.setPaciente(rs.getString("paciente"));
                c.setMedico(rs.getString("medico"));
                c.setDataConsulta(rs.getString("data_consulta"));
                c.setHorario(rs.getString("horario"));

                lista.add(c);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;
    }
    public void excluir(int id) {

    String sql = "DELETE FROM consulta WHERE id=?";

    try {

        Connection con =
                ConnectionFactory.getConnection();

        PreparedStatement stmt =
                con.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.execute();

        System.out.println("Consulta eliminada!");

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    public void editar(Consulta c) {

    String sql =
    "UPDATE consulta SET paciente=?, medico=?, data_consulta=?, horario=? WHERE id=?";

    try {

        Connection con =
                ConnectionFactory.getConnection();

        PreparedStatement stmt =
                con.prepareStatement(sql);

        stmt.setString(1, c.getPaciente());
        stmt.setString(2, c.getMedico());
        stmt.setString(3, c.getDataConsulta());
        stmt.setString(4, c.getHorario());
        stmt.setInt(5, c.getId());

        stmt.executeUpdate();

        System.out.println("Consulta editada");

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    

}