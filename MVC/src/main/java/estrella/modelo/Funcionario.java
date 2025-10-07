package main.java.estrella.modelo;

public class Funcionario {
    private int idFuncionario;
    private String nombre;

    public Funcionario(int idFuncionario, String nombre) {
        this.idFuncionario = idFuncionario;
        this.nombre = nombre;
    }

    public int getIdFuncionario() { return idFuncionario; }
    public String getNombre() { return nombre; }
    
    @Override
    public String toString() {
        return nombre;
    }
}