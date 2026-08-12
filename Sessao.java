import java.time.LocalDate;

public class Sessao {

    private  String especificacaoIngresso;
    private  String sala;
    private  String horario;
    private  String local;
    private LocalDate data;
    private  String tipoSessao;

    public String getEspecificacaoIngresso() {
        return especificacaoIngresso;
    }
    public void setEspecificacaoIngresso(String especificacaoIngresso) {
        this.especificacaoIngresso = especificacaoIngresso;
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

    public String getTipoSessao() {
        return tipoSessao;
    }
    public void setTipoSessao(String tipoSessao) {
        this.tipoSessao = tipoSessao;
    }

    public Sessao(String especificacao_ingresso, String sala, String horario, String local, LocalDate data, String tipoSessao) {
        this.especificacaoIngresso = especificacao_ingresso;
        this.sala = sala;
        this.horario = horario;
        this.local = local;
        this.data = data;
        this.tipoSessao = tipoSessao;
    }
}
