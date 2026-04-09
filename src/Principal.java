import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,##0.00", symbols);

        // 3.1 - Inserir todos os funcionários
        List<Funcionario> funcionarios = new ArrayList<>(Arrays.asList(
            new Funcionario("Maria",    LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"),
            new Funcionario("João",     LocalDate.of(1990, 5, 12),  new BigDecimal("2284.38"), "Operador"),
            new Funcionario("Caio",     LocalDate.of(1961, 5, 2),   new BigDecimal("9836.14"), "Coordenador"),
            new Funcionario("Miguel",   LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"),
            new Funcionario("Alice",    LocalDate.of(1995, 1, 5),   new BigDecimal("2234.68"), "Recepcionista"),
            new Funcionario("Heitor",   LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"),
            new Funcionario("Arthur",   LocalDate.of(1993, 3, 31),  new BigDecimal("4071.84"), "Contador"),
            new Funcionario("Laura",    LocalDate.of(1994, 7, 8),   new BigDecimal("3017.45"), "Gerente"),
            new Funcionario("Heloísa",  LocalDate.of(2003, 5, 24),  new BigDecimal("1606.85"), "Eletricista"),
            new Funcionario("Helena",   LocalDate.of(1996, 9, 2),   new BigDecimal("2799.93"), "Gerente")
        ));

        // 3.2 - Remover "João"
        funcionarios.removeIf(f -> f.getNome().equals("João"));

        // 3.3 - Imprimir todos os funcionários
        System.out.println("=== 3.3 - Todos os funcionários ===");
        for (Funcionario f : funcionarios) {
            System.out.printf("%-10s | %s | %s | %s%n",
                f.getNome(), f.getDataNascimento().format(fmt), df.format(f.getSalario()), f.getFuncao());
        }

        // 3.4 - Aumento de 10%
        System.out.println("\n=== 3.4 - Após aumento de 10% ===");
        for (Funcionario f : funcionarios) {
            f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")));
        }
        for (Funcionario f : funcionarios) {
            System.out.printf("%-10s | %s%n", f.getNome(), df.format(f.getSalario()));
        }

        // 3.5 e 3.6 - Agrupar por função e imprimir
        System.out.println("\n=== 3.6 - Funcionários agrupados por função ===");
        Map<String, List<Funcionario>> porFuncao = funcionarios.stream()
            .collect(Collectors.groupingBy(Funcionario::getFuncao));
        porFuncao.forEach((funcao, lista) -> {
            System.out.println("\n" + funcao + ":");
            lista.forEach(f -> System.out.printf("  %-10s | %s | %s%n",
                f.getNome(), f.getDataNascimento().format(fmt), df.format(f.getSalario())));
        });

        // 3.8 - Aniversário mês 10 e 12
        System.out.println("\n=== 3.8 - Aniversariantes de outubro e dezembro ===");
        funcionarios.stream()
            .filter(f -> f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12)
            .forEach(f -> System.out.printf("%-10s | %s%n", f.getNome(), f.getDataNascimento().format(fmt)));

        // 3.9 - Funcionário com maior idade
        System.out.println("\n=== 3.9 - Funcionário com maior idade ===");
        Funcionario maisVelho = funcionarios.stream()
            .min(Comparator.comparing(Funcionario::getDataNascimento)).orElse(null);
        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.printf("Nome: %s | Idade: %d anos%n", maisVelho.getNome(), idade);
        }

        // 3.10 - Ordem alfabética
        System.out.println("\n=== 3.10 - Funcionários em ordem alfabética ===");
        funcionarios.stream()
            .sorted(Comparator.comparing(Funcionario::getNome))
            .forEach(f -> System.out.println("  " + f.getNome()));

        // 3.11 - Total dos salários
        System.out.println("\n=== 3.11 - Total dos salários ===");
        BigDecimal total = funcionarios.stream()
            .map(Funcionario::getSalario)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total: " + df.format(total));

        // 3.12 - Quantos salários mínimos
        System.out.println("\n=== 3.12 - Salários mínimos por funcionário ===");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, RoundingMode.FLOOR);
            System.out.printf("%-10s | %s salários mínimos%n", f.getNome(), df.format(qtd));
        }
    }
}
