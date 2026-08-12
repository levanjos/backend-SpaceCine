public class Combo {

    private float preco;
    private String tipoCombo;
    private String brinde;

    public float getPreco() {
        return preco;
    }
    public void setPreco(float preco) {
        this.preco = preco;
    }

    public String getTipoCombo() {
        return tipoCombo;
    }
    public void setTipoCombo(String tipoCombo) {
        this.tipoCombo = tipoCombo;
    }

    public String getBrinde() {
        return brinde;
    }
    public void setBrinde(String brinde) {
        this.brinde = brinde;
    }

    public Combo(float preco, String tipoCombo, String brinde) {
        this.preco = preco;
        this.tipoCombo = tipoCombo;
        this.brinde = brinde;
    }
}
