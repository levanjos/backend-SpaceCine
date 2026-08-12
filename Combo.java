public class Combo {

    private float preco;
    private String tipo_combo;
    private String brinde;

    public float getPreco() {
        return preco;
    }
    public void setPreco(float preco) {
        this.preco = preco;
    }

    public String getTipo_combo() {
        return tipo_combo;
    }
    public void setTipo_combo(String tipo_combo) {
        this.tipo_combo = tipo_combo;
    }

    public String getBrinde() {
        return brinde;
    }
    public void setBrinde(String brinde) {
        this.brinde = brinde;
    }

    public Combo(float preco, String tipo_combo, String brinde) {
        this.preco = preco;
        this.tipo_combo = tipo_combo;
        this.brinde = brinde;
    }
}
