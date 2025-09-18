import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;

public class App {
    public static void main(String[] args) throws Exception {
        Produto produto = new Produto();

        produto.setNome("Coca-Cola");
        produto.setMarca("Pepsi");
        produto.setPreco(7.50);
        produto.setQtde(10);


         Produto produto1 = new Produto();

        produto1.setNome("Heineken");
        produto1.setMarca("Champions");
        produto1.setPreco(8.50);
        produto1.setQtde(5);



        Venda venda = new Venda ();

        venda.setNumeroVenda(1);
        venda.setProduto(produto1);  
        venda.setData(java.sql.Date.valueOf(LocalDate.now()));   
        
        
    
        
        
       System.out.println("dAdos da venda");
         System.out.println("Numero da venda: " + venda.getNumeroVenda());  

         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
         String dataFormatada = ((java.sql.Date) venda.getData()).toLocalDate().format(formatter);
         System.out.println("Data da venda: " + dataFormatada);

         System.out.println("Dados do Produto vendido:");
            System.out.println("Nome do produto: " + venda.getProduto().getNome());
            System.out.println("Marca do produto: " + venda.getProduto().getMarca());
            System.out.println("Preco do produto: " + venda.getProduto().getPreco());
            System.out.println("Quantidade do produto: " + venda.getProduto().getQtde());
            System.out.println("------------------------------");
       


    }

    private static String Venda() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Venda'");
    }

}
