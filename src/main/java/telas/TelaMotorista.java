package telas;

import dados.MotoristaDAO;
import modelo.Motorista;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class TelaMotorista {

    private final Scanner teclado = new Scanner(System.in);
    private final MotoristaDAO dao = new MotoristaDAO();

    public void menu() {

        while (true) {

            System.out.println();
            System.out.println("===================================");
            System.out.println("      CADASTRO DE MOTORISTAS");
            System.out.println("===================================");
            System.out.println("1 - Listar motoristas");
            System.out.println("2 - Incluir motorista");
            System.out.println("3 - Alterar motorista");
            System.out.println("4 - Excluir motorista");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            int opcao = Integer.parseInt(teclado.nextLine());

            try {

                switch (opcao) {
                    case 1 -> listar();
                    case 2 -> incluir();
                    case 3 -> alterar();
                    case 4 -> excluir();
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Opção inválida.");
                }

            } catch (SQLException e) {
                System.out.println("Erro de banco de dados:");
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro:");
                System.out.println(e.getMessage());
            }

        }

    }

    private void listar() throws SQLException {

        List<Motorista> lista = dao.listar();

        if (lista.isEmpty()) {
            System.out.println("\nNenhum motorista cadastrado.");
            return;
        }

        System.out.println();
        System.out.println("ID   NOME                           FONE");
        System.out.println("----------------------------------------------------");

        for (Motorista m : lista) {
            System.out.printf("%-4d %-30s %s%n",
                    m.getId(),
                    m.getNome(),
                    m.getFone());
        }

    }

    private void incluir() throws SQLException {

        Motorista motorista = new Motorista();

        System.out.print("Nome: ");
        motorista.setNome(teclado.nextLine());

        System.out.print("Telefone: ");
        motorista.setFone(teclado.nextLine());

        dao.inserir(motorista);

        System.out.println("Motorista incluído com sucesso.");
        System.out.println("ID gerado: " + motorista.getId());

    }

    private void alterar() throws SQLException {

        System.out.print("ID do motorista: ");
        Integer id = Integer.parseInt(teclado.nextLine());

        Motorista motorista = dao.buscar(id);

        if (motorista == null) {
            System.out.println("Motorista não encontrado.");
            return;
        }

        System.out.println();
        System.out.println("Registro encontrado:");
        System.out.println(motorista);
        System.out.println();

        System.out.print("Novo nome (" + motorista.getNome() + "): ");
        String nome = teclado.nextLine();
        if (!nome.isBlank()) {
            motorista.setNome(nome);
        }

        System.out.print("Novo telefone (" + motorista.getFone() + "): ");
        String fone = teclado.nextLine();
        if (!fone.isBlank()) {
            motorista.setFone(fone);
        }

        dao.alterar(motorista);

        System.out.println("Motorista alterado com sucesso.");

    }

    private void excluir() throws SQLException {

        System.out.print("ID do motorista: ");
        Integer id = Integer.parseInt(teclado.nextLine());

        Motorista motorista = dao.buscar(id);

        if (motorista == null) {
            System.out.println("Motorista não encontrado.");
            return;
        }

        System.out.println();
        System.out.println("Registro encontrado:");
        System.out.println(motorista);
        System.out.println();

        System.out.print("Confirma exclusão (S/N)? ");
        String resposta = teclado.nextLine();

        if (resposta.equalsIgnoreCase("S")) {
            dao.excluir(id);
            System.out.println("Motorista excluído com sucesso.");
        } else {
            System.out.println("Exclusão cancelada.");
        }

    }

}