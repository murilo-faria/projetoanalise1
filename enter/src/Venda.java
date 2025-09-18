import java.sql.Date;


public class Venda {

    private Date data;
    private Produto produto;
    private int numeroVenda;
    public Date getData() {
        return data;
    }
    public void setData(Date data) {
        this.data = data;
    }
    public Produto getProduto() {
        return produto;
    }
    public void setProduto(Produto produto) {
        this.produto = produto;
    }
    public int getNumeroVenda() {
        return numeroVenda;
    }
    public void setNumeroVenda(int numeroVenda) {
        this.numeroVenda = numeroVenda;
    }
    

    
}
