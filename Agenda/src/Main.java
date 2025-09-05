import java.sql.SQLOutput;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Contato agenda[] = new Contato[3];

        //recebendo dados da agenda
        for (int i = 0; i < agenda.length; i++){
            System.out.println("dados do " + (i+1) + "º contato");
            Scanner input = new Scanner(System.in);
            System.out.print("Nome: ");
            String nome = input.nextLine();
            System.out.print("Nascimento: ");
            String nascimento = input.nextLine();
            System.out.print("Telefone: ");
            String telefone = input.nextLine();
            System.out.print("Email: ");
            String email = input.nextLine();
            agenda[i] = new Contato(nome, nascimento, telefone, email);
        }

        //mostrando dados da agenda
        System.out.println("**** mostrando dados da agenda ****");
        for(int i = 0; i < agenda.length; i++){
            System.out.println("*** "+ (i+1) + "º contato");
            System.out.println(agenda[i]);
        }

        //pegar meios de contato
        System.out.println("*** mostrando meios de contato ***");
        for(int i = 0; i < agenda.length; i++){
            if ((agenda[i].getEmail() != "") && (agenda[i].getTelefone() != "")){
                System.out.println("Nome: " + agenda[i].getNome());
                System.out.println("Email: " + agenda[i].getEmail());
                System.out.println("Telefone: " + agenda[i].getTelefone());
                System.out.println("------");
            } else if ((agenda[i].getEmail() != "")){
                System.out.println("Nome: " + agenda[i].getNome());
                System.out.println("Email: " + agenda[i].getEmail());
                System.out.println("------");
            } else if (agenda[i].getTelefone() != ""){
                System.out.println("Nome: " + agenda[i].getNome());
                System.out.println("Telefone: " + agenda[i].getTelefone());
                System.out.println("------");
            } else {
                System.out.println("Nome: " + agenda[i].getNome());
                System.out.println("Sem meios de contato");
                System.out.println("------");
            }
        }

        //mostrar contato com nome mais longo
        int indiceMaiorLargura = 0;
        int maiorLargura = 0;
        for (int i = 0; i < agenda.length; i++){
            if (agenda[i].larguraNome() > maiorLargura){
                maiorLargura = agenda[i].larguraNome();
                indiceMaiorLargura = i;
            }
        }
        System.out.println("*** Contato com maior largura no nome");
        System.out.println(agenda[indiceMaiorLargura]);
        System.out.println("------");
        System.out.println("....");




    }


}