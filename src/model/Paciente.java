/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Paciente {

    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String endereco;

    // GET ID
    public int getId() {
        return id;
    }

    // SET ID
    public void setId(int id) {
        this.id = id;
    }

    // GET NOME
    public String getNome() {
        return nome;
    }

    // SET NOME
    public void setNome(String nome) {
        this.nome = nome;
    }

    // GET CPF
    public String getCpf() {
        return cpf;
    }

    // SET CPF
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // GET TELEFONE
    public String getTelefone() {
        return telefone;
    }

    // SET TELEFONE
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // GET ENDERECO
    public String getEndereco() {
        return endereco;
    }

    // SET ENDERECO
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

}