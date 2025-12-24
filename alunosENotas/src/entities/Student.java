package entities;

public class Student {
    private Integer id;
    private String name;
    private Double grade;

    public Student(Integer id, String name, Double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void atualizarNota(double grade) {
        if(grade > 0 && grade <= 10)
        this.grade = grade;
        else{
            System.out.println("Nota inválida.");
        }
    }



    @Override
    public String toString() {
        return id + ", " + name + ", " + String.format("%.2f", grade);
    }
}
