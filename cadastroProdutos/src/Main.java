import java.util.Scanner;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import entities.Product;
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Product> lista = new ArrayList<>();
        System.out.println("Quantos produtos deseja adicionar? ");
        int n = sc.nextInt();


        for(int i = 0; i<n; i++) {
            sc.nextLine();
            System.out.println("Id do produto: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Nome do produto: ");
            String name = sc.nextLine();
            System.out.println("Preço do produto: ");
            double price = sc.nextDouble();

            lista.add(new Product(id, name, price));}

        System.out.println("Insira o id que você deseja atualizar o preço: ");
        int id = sc.nextInt();
        Product prod = lista.stream().filter(x -> x.getId() == id).findFirst().orElse(null);

        if (prod == null) {
            System.out.println("Id not found.");
        }
            else {


        System.out.println("Insira o percentual de aumento: ");
        double percentual = sc.nextDouble();
        prod.aumentarPreco(percentual);





    }

            for(Product p: lista) {
                System.out.println(p);
            }



















        sc.close();

    }
}