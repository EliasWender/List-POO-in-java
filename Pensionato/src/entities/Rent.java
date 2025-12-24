package entities;

public class Rent {
    private String name;
    private String email;
    private int quarto;
    public Rent (String name, String email) {
        this.name = name;
        this.email = email;
        this.quarto = quarto;}
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public int quarto() {
        return quarto;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setQuarto(int quarto) {
        this.quarto = quarto;
    }


    @Override
    public String toString() {
        return name + ", " + email;


    }






}
