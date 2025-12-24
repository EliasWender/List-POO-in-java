 import entities.Employee;
import java.util.List;
 import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("How many emplooyes will be registered? ");
        int n = sc.nextInt();

        List<Employee> funcionarios = new ArrayList<>(); //Criação da lista.
        for(int i = 0; i<n; i++) {
            sc.nextLine();
            System.out.println("Emploee #" + (i+1) + ":");
            System.out.println("Id: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Name: ");
            String name = sc.nextLine();
            System.out.println("Salario: ");
            double salary = sc.nextDouble();

             funcionarios.add(new Employee(id, name, salary)); //Objetos sendo colocados na lista.
        }
        System.out.println("Enter the employee id that will have salary increase: ");
        Integer idIncrease = sc.nextInt();

        Employee emp = funcionarios.stream().filter(x -> x.getId() == idIncrease).findFirst().orElse(null);



            if (emp == null) {
                System.out.println("This id does not exist.");
            }
            else {
                System.out.println("Enter the percentage: ");
            double percentage = sc.nextDouble();
            emp.percentage(percentage);
            }



        System.out.println("List of employees");
        for(Employee x : funcionarios) {
            System.out.println(x);



        }

        sc.close();
    }
}