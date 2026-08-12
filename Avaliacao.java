import java.time.LocalDate;

public class Avaliacao {

    public String usuario;
    public String estrelas;
    public String resenha;
    public LocalDate dt_resenha;

    public String getUsuario() {
        return usuario;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getEstrelas() {
        return estrelas;
    }
    public void setEstrelas(String estrelas) {
        this.estrelas = estrelas;
    }

    public String getResenha() {
        return resenha;
    }
    public void setResenha(String resenha) {
        this.resenha = resenha;
    }

    public LocalDate getDt_resenha() {
        return dt_resenha;
    }
    public void setDt_resenha(LocalDate dt_resenha) {
        this.dt_resenha = dt_resenha;
    }

    public Avaliacao(String usuario, String estrelas, String resenha, LocalDate dt_resenha) {
        this.usuario = usuario;
        this.estrelas = estrelas;
        this.resenha = resenha;
        this.dt_resenha = dt_resenha;
    }
}
