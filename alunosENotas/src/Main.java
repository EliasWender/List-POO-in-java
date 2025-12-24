import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import entities.*;


public class Main {
    public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

        List<Student>lista = new ArrayList<>();
        System.out.println("Quantos alunos deseja adicionar na lista? ");
        Integer n = sc.nextInt();


        for(int i = 1; i<= n; i++) {
            System.out.println("Student #" + i + ":" );
            System.out.println("Id of student: ");
            int idAluno = sc.nextInt();
            sc.nextLine();
            System.out.println("Name of student: ");
            String name = sc.nextLine();
            System.out.println("Grade of student: ");
            Double grade = sc.nextDouble();
            lista.add(new Student(idAluno, name, grade));
        }

        System.out.println("Digite um id para modificar a nota: ");
        int id = sc.nextInt();


        Student stu = lista.stream().filter(x -> x.getId() == id).findFirst().orElse(null);

        if(stu == null) {
            System.out.println("Id does not exist.");
        }
        else {
            System.out.println("Informe a nova nota: ");
            double grade = sc.nextDouble();
            stu.atualizarNota(grade);

        }
       lista.forEach(System.out::println);
        }


        }

