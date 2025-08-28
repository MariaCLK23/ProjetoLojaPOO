import java.util.ArrayList;
public class Cliente extends Pessoa {
    //ATRIBITO 
    private ArrayList<Venda> historicoCompras;
    
    //CONSTRUTOR 
    public Cliente(String nome, String cpf,Endereco endereco){
        super(nome,cpf,endereco);
        this.historicoCompras = new ArrayList<Venda>();
    }
    
    //METADO ADICIONAR COMPRA
    public void adicionarCompra(Venda venda){
        historicoCompras.add(venda);
    }
    
    //METADO PARA LISTAR COMPRA
    public void listarCompras(){
        System.out.println("Historico de compras de"+getNome()+":");
        if (historicoCompras.isEmpty()){
            System.out.println("Nenhuma compra registrada");
        }else{
            for (Venda venda: historicoCompras){
                System.out.println(venda.exibirDetalhes());
            }
        }
    }
    
    //METADO EXIBIR DETALHES
    public String exibirDetalhes(){
        return super.exibirDetalhes() + ", Numero de compra: "+historicoCompras.size();
    }
}
