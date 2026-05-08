package ExercicioDois;

import java.util.ArrayList;
import java.util.List;
public class SistemaRH {
// Dados: [Nome, Cargo, SalarioBase (ou ValorHora), HorasTrabalhadas (se aplicável)]
    private static List<Funcionario> funcionarios = new ArrayList<>();
    public static void main(String[] args) {
// Adicionando funcionários de tipos diferentes
        funcionarios.add( new Gerente("João", 5000));
        funcionarios.add(new Estagiario("Maria", 20.0, 160)); //20/hora * 160h
        funcionarios.add(new Gerente("Carlos", 6000.0));
        processarFolha();
    }
    public static void processarFolha() {
        System.out.println("\n--- FOLHA DE PAGAMENTO ---");
        double totalEmpresa = 0;

        for (Funcionario f : funcionarios) {
            double salario = f.calcularSalario();
            System.out.println(
                    "Funcionário: " + f.getNome() +
                            " | Salário: R$ " + salario
            );
            totalEmpresa += salario;
        }
        System.out.println("Total a pagar: R$" + totalEmpresa);
    }
}