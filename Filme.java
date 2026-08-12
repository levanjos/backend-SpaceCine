import enums.GeneroFilme;
import java.time.LocalDate;

public class Filme {

    private  int id;
    private String nome;
    private GeneroFilme generoFilme;
    private double duracao;
    private String idioma;
    private String sinopse;
    private LocalDate dt_estreia;

    public int getId(){
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }


    public GeneroFilme getGeneroFilme(){
        return generoFilme;
    }
    public void setGeneroFilme(GeneroFilme generoFilme){
        this.generoFilme = generoFilme;
    }


    public double getDuracao(){
        return duracao;
    }
    public void setDuracao(double duracao){
        if (duracao <0){
            IO.println("A duração não pode ser negativa");
        }else {
            this.duracao = duracao;
        }
    }

    public String getIdioma() {
        return idioma;
    }
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getSinopse() {
        return sinopse;
    }
    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public LocalDate getDt_estreia(){
        return dt_estreia;
    }
    public void setDt_estreia(LocalDate dt_estreia){
        this.dt_estreia = dt_estreia;
    }


    //CONSTRUTOR VAZIO
    public Filme (){
    }

    //CONSTRUTOR COM ARGUMENTOS
    public Filme(int id, String nome, GeneroFilme generoFilme, double duracao, String idoma, String sinopse, LocalDate dt_estreia) {
        this.id = id;
        this.nome = nome;
        this.generoFilme = generoFilme;
        this.duracao = duracao;
        this.idioma = idoma;
        this.sinopse = sinopse;
        this.dt_estreia = dt_estreia;
    }
}
