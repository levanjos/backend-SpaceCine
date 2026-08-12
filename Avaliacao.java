import java.time.LocalDate;

public class Avaliacao {

    public String usuario;
    public String estrelas;
    public String resenha;
    public LocalDate dtResenha;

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

    public LocalDate getDtResenha() {
        return dtResenha;
    }
    public void setDtResenha(LocalDate dt_resenha) {
        this.dtResenha = dt_resenha;
    }

    public Avaliacao(String usuario, String estrelas, String resenha, LocalDate dtResenha) {
        this.usuario = usuario;
        this.estrelas = estrelas;
        this.resenha = resenha;
        this.dtResenha = dtResenha;
    }
}
