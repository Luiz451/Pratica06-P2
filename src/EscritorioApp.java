import java.util.Scanner;
import java.util.ArrayList;

public class EscritorioApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        int escolha;

        do{
        System.out.println("--------------Menu do escritório----------------");
        System.out.println("[1] Adicionar gerente");
        System.out.println("[2] Adicionar atendente");
        System.out.println("[3] Listar todos os funcionários");
        System.out.println("[4] Mostrar salário de funcionário");
        System.out.println("[0] Sair");
        System.out.println("Qual das operações você deseja fazer: ");

        escolha = input.nextInt();
        input.nextLine();

        switch (escolha) {
            case 1:
                System.out.println("-------------------------------------------------");
                System.out.println("Nome do gerente: ");
                String nomeGerente =  input.nextLine();
                System.out.println("CPF do gerente: ");
                String cpfGerente = input.nextLine();
                System.out.println("Salario do gerente: ");
                double salarioGerente = input.nextDouble();
                input.nextLine();
                System.out.println("Data de nascimento do gerente: ");
                String dataNascimentoGerente = input.nextLine();
                System.out.println("Adicionando gerente...");
                Gerente gerente = new Gerente(nomeGerente, cpfGerente, salarioGerente, dataNascimentoGerente);
                funcionarios.add(gerente);
                System.out.println("Gerente adicionado com sucesso");
                System.out.println("-------------------------------------------------");
                break;
            case 2:
                System.out.println("---------------------------------------------");
                System.out.println("Nome do atendente: ");
                String nomeAtendente = input.nextLine();
                System.out.println("CPF do atendente: ");
                String cpfAtendente = input.nextLine();
                System.out.println("Salario do atendente: ");
                double salarioAtendente = input.nextDouble();
                input.nextLine();
                System.out.println("Data de nascimento do atendente: ");
                String dataNascimentoAtendente = input.nextLine();
                System.out.println("Adicionando atendente...");
                Atendente atendente = new Atendente(nomeAtendente, cpfAtendente, salarioAtendente, dataNascimentoAtendente);
                funcionarios.add(atendente);
                System.out.println("Atendente adicionado com sucesso");
                System.out.println("-------------------------------------------------");
                break;
            case 3:
                System.out.println("--------------Lista de Funcionarios-----------------");
                if (funcionarios.isEmpty()) {
                   System.out.println("Nenhum funcionário encontrado!");
                }else{
                    for (Funcionario f : funcionarios){
                        System.out.println(f);
                    }
                }
                System.out.println("---------------------------------------------------");
                break;
            case 4:
                System.out.println("---------------------------------------------------");
                System.out.println("Digite o CPF do funcionário que deseja buscar: ");
                String cpfBusca = input.nextLine();

                boolean encontrado = false;
                for (Funcionario f : funcionarios) {
                    if (f.getCpf().equals(cpfBusca)) {
                        System.out.printf("Funcionário: %s, Salário: R$ %.2f\n", f.getNome(), f.getSalario());
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    System.out.println("Funcionário com CPF " + cpfBusca + " não foi encontrado.");
                }
                System.out.println("---------------------------------------------------");
                break;
            case 0:
                System.out.println("Encerrando o sistema");
                break;
            default:
                System.out.println("Opção inválida! Por favor digite uma das opções válidas");
        }
    }while(escolha != 0);
        input.close();
}}
