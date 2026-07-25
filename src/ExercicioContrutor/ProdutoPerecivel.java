package ExercicioContrutor;

import java.util.Date;

public class ProdutoPerecivel extends Produto {
    public String dataValidade;

    public ProdutoPerecivel(String nome, int preco, int quantidade, String dataValidade) {
        super(nome, preco, quantidade);
        this.dataValidade = dataValidade;
    }
}
