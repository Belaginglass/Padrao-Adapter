package sorveteria.adapter;

public class TamanhoAdapter extends TamanhoBolas {

    private ITamanho tamanhoNome;

    public TamanhoAdapter(ITamanho tamanhoNome) {
        this.tamanhoNome = tamanhoNome;
    }

    public String recuperarTamanho() {
        if (this.getQtdBolas() >= 3)
            tamanhoNome.setTamanho("Grande");
        else
        if (this.getQtdBolas() == 2)
            tamanhoNome.setTamanho("Médio");
        else
            tamanhoNome.setTamanho("Pequeno");

        return tamanhoNome.getTamanho();
    }

    public void salvarTamanho() {
        if (tamanhoNome.getTamanho().equals("Grande"))
            this.setQtdBolas(3);
        else
        if (tamanhoNome.getTamanho().equals("Médio"))
            this.setQtdBolas(2);
        else
            this.setQtdBolas(1);
    }
}