import java.time.LocalDate;

public class Sessao {

    public  String especificacao_ingresso;
    public  String sala;
    public  String horario;
    public  String local;
    public LocalDate data;
    public  String tipo_sessao;

    public String getEspecificacao_ingresso() {
        return especificacao_ingresso;
    }
    public void setEspecificacao_ingresso(String especificacao_ingresso) {
        this.especificacao_ingresso = especificacao_ingresso;
    }

    public String getSala() {
        return sala;
    }
    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getHorario() {
        return horario;
    }
    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }
    public void setLocal(String local) {
        this.local = local;
    }

    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getTipo_sessao() {
        return tipo_sessao;
    }
    public void setTipo_sessao(String tipo_sessao) {
        this.tipo_sessao = tipo_sessao;
    }

    public Sessao(String especificacao_ingresso, String sala, String horario, String local, LocalDate data, String tipo_sessao) {
        this.especificacao_ingresso = especificacao_ingresso;
        this.sala = sala;
        this.horario = horario;
        this.local = local;
        this.data = data;
        this.tipo_sessao = tipo_sessao;
    }
}
