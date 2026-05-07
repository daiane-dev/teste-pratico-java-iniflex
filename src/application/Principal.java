package application;

import entities.Funcionario;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.format.DateTimeFormatter;
import java.text.NumberFormat;
import java.util.Locale;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Locale localeBrasil = new Locale("pt", "BR");

        NumberFormat formatoMoeda = NumberFormat.getNumberInstance(localeBrasil);

        formatoMoeda.setMinimumFractionDigits(2);
        formatoMoeda.setMaximumFractionDigits(2);

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios
                .add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios
                .add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        for (Funcionario funcionario : funcionarios) {

            BigDecimal novoSalario = funcionario.getSalario()
                    .multiply(new BigDecimal("1.10"));

            funcionario.setSalario(novoSalario);
        }

        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        System.out.println("\nFuncionários:");

        for (Funcionario funcionario : funcionarios) {

            System.out.println(
                    "Nome: " + funcionario.getNome()
                            + " | Data nascimento: " + funcionario.getDataNascimento().format(formatoData)
                            + " | Salário: " + formatoMoeda.format(funcionario.getSalario())
                            + " | Função: " + funcionario.getFuncao());
        }

        System.out.println("\nFuncionários agrupados por função:");

        funcionariosPorFuncao.forEach((funcao, listaFuncionarios) -> {

            System.out.println("\nFunção: " + funcao);

            for (Funcionario funcionario : listaFuncionarios) {

                System.out.println(
                        "Nome: " + funcionario.getNome()
                                + " | Salário: " + formatoMoeda.format(funcionario.getSalario()));
            }
        });

        System.out.println("\nFuncionários que fazem aniversário nos meses 10 e 12:");

        for (Funcionario funcionario : funcionarios) {

            int mes = funcionario.getDataNascimento().getMonthValue();

            if (mes == 10 || mes == 12) {

                System.out.println(
                        "Nome: " + funcionario.getNome()
                                + " | Data nascimento: "
                                + funcionario.getDataNascimento().format(formatoData));
            }
        }

        Funcionario funcionarioMaisVelho = funcionarios.get(0);

        for (Funcionario funcionario : funcionarios) {

            if (funcionario.getDataNascimento().isBefore(funcionarioMaisVelho.getDataNascimento())) {
                funcionarioMaisVelho = funcionario;
            }
        }

        int idade = java.time.Period.between(
                funcionarioMaisVelho.getDataNascimento(),
                LocalDate.now()).getYears();

        System.out.println("\nFuncionário com maior idade:");
        System.out.println("Nome: " + funcionarioMaisVelho.getNome() + " | Idade: " + idade);

        System.out.println("\nFuncionários em ordem alfabética:");

        funcionarios.sort(Comparator.comparing(Funcionario::getNome));

        for (Funcionario funcionario : funcionarios) {

            System.out.println(funcionario.getNome());
        }

        BigDecimal totalSalarios = BigDecimal.ZERO;

        for (Funcionario funcionario : funcionarios) {

            totalSalarios = totalSalarios.add(funcionario.getSalario());
        }

        System.out.println("\nTotal dos salários:");
        System.out.println(formatoMoeda.format(totalSalarios));

        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("\nQuantidade de salários mínimos por funcionário:");

        for (Funcionario funcionario : funcionarios) {

            BigDecimal quantidadeSalarios = funcionario.getSalario().divide(salarioMinimo, 2,
                    java.math.RoundingMode.HALF_UP);

            System.out.println(
                    funcionario.getNome()
                            + " ganha "
                            + quantidadeSalarios.toString().replace(".", ",")
                            + " salários mínimos");
        }

    }

}