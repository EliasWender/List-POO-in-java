package entities;

public class Livros {
    private Integer idLivro;
    private String nomeLivro;
    private String autorLivro;
    private Double priceLivro;

    public Livros(Integer idLivro, String nomeLivro, String autorLivro, double priceLivro) {
        this.idLivro = idLivro;
        this.nomeLivro = nomeLivro;
        this.autorLivro = autorLivro;
        this.priceLivro = priceLivro;
    }

    public String getAutorLivro() {
        return autorLivro;
    }

    public void setAutorLivro(String autorLivro) {
        this.autorLivro = autorLivro;
    }

    public Integer getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(Integer idLivro) {
        this.idLivro = idLivro;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    public double getPriceLivro() {
        return priceLivro;
    }

    public void setPriceLivro(double priceLivro) {
        this.priceLivro = priceLivro;
    }
}
