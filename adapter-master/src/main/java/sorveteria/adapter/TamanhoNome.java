package sorveteria.adapter;

public class TamanhoNome implements ITamanho {

    private String tamanho;

    @Override
    public String getTamanho() {
        return this.tamanho;
    }

    @Override
    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }
}