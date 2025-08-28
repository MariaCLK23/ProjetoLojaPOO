import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Venda {
    //ATRIBUTO
   private Cliente cliente;
    private Funcionario funcionario;
    
    //ADICIONAR PRODUTOS DEPOIS 
    private Cliente clientes;
    private Funcionario funcionarios;
    private ArrayList<Camiseta> camisetas;
    private ArrayList<Calca> calcas;
    private LocalDateTime data;
    private double total;
    
    //CONSTRUTOR
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente=cliente;
        this.funcionario=funcionario;
        this.camisetas= new ArrayList<>();
        this.calcas= new ArrayList<>();
        this.data = LocalDateTime.now();
        this.total = 0.0;
        //ADICIONAR DEPOIS PRODUTOS
    }
    
    //METADOS GETTER PARA TOTAL CLIENTE E FUNCIONARIO
    public double getTotal(){
        return total;
    }
    public Cliente getClinte(){
        return cliente;
    }
     public Funcionario getFuncionario(){
         return funcionario;
    }
     
     //CRIAR DEPOIS METADOS PARA ADICINAR PRODUTOS
     public void adicionarCamiseta(Camiseta c, int quant){
         if(c.diminuirEstoque(quant)){
             for(int i=0; i<quant;i++){
                 this.camisetas.add(c);
             }
             this.total+=c.getPreco()*quant;
             System.out.println(quant+"x "+c.getNome()+"Adicionar a venda.");
         }else{
             System.out.println("Erro: nao tem estoque para "+c.getNome()+". Disponivel:"+c.getQuantidadeDeEstoque());
         }
     }
     //ADICIONAR CALCA
     public void adicionarCalca(Calca c, int quant){
         if(c.diminuirEstoque(quant)){
             for(int i=0; i<quant;i++){
                 this.calcas.add(c);
             }
              this.total+=c.getPreco()*quant;
             System.out.println(quant+"x "+c.getNome()+"Adicionar a venda.");
         }else{
             System.out.println("Erro: nao tem estoque para "+c.getNome()+". Disponivel:"+c.getQuantidadeDeEstoque());
         }
     }
     //CRIAR DEPOIS METADOS PARA FINALIZAR A VENDA 
     public void finalizarVenda(){
         if (this.total>0){
             System.out.println("Venda finalizada! Total: R$"+String.format("%.2f", total));
         }else{
             System.out.println("Venda cancelado pois nehum item foi adicionado.");
         }
     }
     //METADO EXIBIR DETAHES
     public String exibirDetalhes(){
         //Formata a data para o padrao brasileiro
         String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
         //Cabecalho do recibo 
         String recibo = "==== RECIBO DE VENDA ====\n";
         recibo+="Data: "+dataFormatada+"\n";
         recibo+="Cliente: "+cliente.getNome()+"\n";
         recibo+="Funcionario: "+funcionario.getNome()+"\n";
         recibo+="-------------------------------\n";
         recibo+="Itens:\n";
         
         //Verificar se tem algum item
         if(camisetas. isEmpty()&&calcas.isEmpty()){
             recibo+="Sem itens na venda.\n";
         }else{
             //Adicionar cada camiseta no recibo 
             for(Camiseta camiseta: camisetas){
                 recibo+="- Camiseta:"+camiseta.getNome()+"- R$"+String.format("%.2f",camiseta.getPreco())+"\n";
             }
             //Adicionar cada calca ne recibo
             for(Calca calca : calcas){
                 recibo+="- Calca:"+calca.getNome()+"- R$"+String.format("%.2f",calca.getPreco())+"\n";
             }
         }
            //Adicionar o total no rodapé
            recibo+="-------------------------------\n";
            recibo+="TOTAL: R$"+String.format("%.2f", total)+"\n";
            recibo+="===============================\n";
            
       return recibo;
     }
}