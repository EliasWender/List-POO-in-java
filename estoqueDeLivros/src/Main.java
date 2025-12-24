import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import entities.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantos livros deseja cadastrar? ");
        int n = sc.nextInt();
        List<Livros> lista = new ArrayList<>();

        for(int i = 1; i< n; i++) {

            System.out.println("Livro #" + i + ":");

            System.out.println("Id do livro");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Nome do livro: ");
            String name = sc.nextLine();
            System.out.println("Autor do livro: ");
            String autor = sc.nextLine();
            System.out.println("Preço: ");
            Double preco = sc.nextDouble();



            




        }


















        sc.close();

        }
    }
