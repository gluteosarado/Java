
import java.util.Scanner;

public class Main {

    public static void Menu() {
        Scanner jeff = new Scanner(System.in);
        Professor jefao = null;
        Aluno jeffinho = null;
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n1. Cadastrar aluno\n2. Cadastrar professor\n3. Exibir aluno\n4. Exibir professor\n0. Sair");
            System.out.print("Escolha uma das opções: ");
            
            opcao = Integer.parseInt(jeff.nextLine());

            if (opcao == 1) {
                jeffinho = new Aluno();
                
                
                while (true) {
                    System.out.println("Digite o nome do aluno: ");
                    String nomeDigitado = jeff.nextLine(); 
                    
                    if (!nomeDigitado.trim().isEmpty()) {
                        jeffinho.setNome(nomeDigitado);
                        break; 
                    }
                    System.out.println("O nome não pode ser vazio!");
                }
                
                while (true) {
                    System.out.println("Digite a idade do aluno: ");
                    int idadealuno = Integer.parseInt(jeff.nextLine()); 
                    
                    if (idadealuno > 0) {
                        jeffinho.setIdade(idadealuno);
                        break; 
                    }
                    System.out.println("A idade não pode ser menor  ou igual a zero!");
                }
                
                
                while (true) {
                    System.out.println("Digite a matrícula do aluno: ");
                    String matricula = jeff.nextLine();
                    
                    if (!matricula.trim().isEmpty()) {
                        jeffinho.setMatricula(matricula);
                        break;
                    }
                    System.out.println("A disciplina não pode ser vazia!");
                }
            }

            else if (opcao == 2) {
                jefao = new Professor();
                
                while (true) {
                    System.out.println("Digite o nome do professor: ");
                    String nomeDigitado = jeff.nextLine();
                    
                    if (!nomeDigitado.trim().isEmpty()) {
                        jefao.setNome(nomeDigitado);
                        break;
                    }
                    System.out.println("O nome não pode ser vazio!");
                }
                
                while (true) {
                    System.out.println("Digite a idade do professor: ");
                    int idade = Integer.parseInt(jeff.nextLine()); 
                    
                    if (idade > 0) {
                        jefao.setIdade(idade);
                        break; 
                    }
                    System.out.println("A idade não pode ser menor que zero!");
                }
                
                while (true) {
                    System.out.println("Digite a disciplina do professor: ");
                    String disciplina = jeff.nextLine();
                    
                    if (!disciplina.trim().isEmpty()) {
                        jefao.setDisciplina(disciplina);
                        break;
                    }
                    System.out.println("A disciplina não pode ser vazia!");
                }
            }

            else if (opcao == 3) {
                if (jeffinho != null) {
                    System.out.println("Nome: " + jeffinho.getNome());
                    System.out.println("Idade: " + jeffinho.getIdade() + " anos");
                    System.out.println("RM: " + jeffinho.getMatricula());
                } 
                
                else {
                    System.out.println("Nenhum aluno cadastrado.");
                }
            }

            else if (opcao == 4) { 
                if (jefao != null) {
                    System.out.println("Nome: " + jefao.getNome());
                    System.out.println("Idade: " + jefao.getIdade() + " anos");
                    System.out.println("Disciplina: " + jefao.getDisciplina());
                } 







































































































                                                      
                
                else {
                    System.out.println("Nenhum professor cadastrado.");
                }
            }
        }
        jeff.close();
    }

    public static void main(String[] args) {
        Menu();
    }
}
