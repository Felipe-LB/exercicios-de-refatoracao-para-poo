package ExercicioDois;

public class Gerente extends Funcionario {
    private double salarioFixo;

    public Gerente(String nome, double salarioFixo) {
        super(nome);
        this.salarioFixo = salarioFixo;
    }

    @Override
    double calcularSalario() {
        return salarioFixo;
    }
}
