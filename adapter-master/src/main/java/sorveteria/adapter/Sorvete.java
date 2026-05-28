package sorveteria.adapter;

public class Sorvete {

    ITamanho tamanho;
    TamanhoAdapter persistencia;

    public Sorvete() {
        tamanho = new TamanhoNome();
        persistencia = new TamanhoAdapter(tamanho);
    }

    public void setTamanho(String descricao) {
        tamanho.setTamanho(descricao);
        persistencia.salvarTamanho();
    }

    public String getTamanho() {
        return persistencia.recuperarTamanho();
    }


    public int getQtdBolas() {
        return persistencia.getQtdBolas();
    }
}