import java.util.ArrayList;

public class Estoque {
  //ATRIBUTOS
    private ArrayList<Camiseta>estoqueCamisetas;
    private ArrayList<Calca>estoqueCalca;
    
    //CONSTRUTOR 
    public Estoque(){
        this.estoqueCamisetas= new ArrayList<Camiseta>();
        this.estoqueCalca= new ArrayList<Calca>();
    }
    
    //METADO PARA ADICIONAR CAMISETA 
    public void adicionarCamiseta(Camiseta camiseta){
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+"adicionar ao estoque.");
    }
    //METADO PARA BUSCAR CAMISETA POR NOME
    public Camiseta buscarCamisetaPorNome(String nome){
        for (Camiseta c: estoqueCamisetas){
            if(c.getNome().equalsIgnoreCase(nome)){
                
                return c;
            }
        }
        return null;
    }
    //METADO PARA CONSULTAR ESTOQUE CAMISETAS
    public void consultarEstoqueCamiseta(){
        System.out.println("---- Estoque de Camiseta ----");
        if(estoqueCamisetas.isEmpty()){
            System.out.println("Nenhuma camiseta em estoque.");
        }else{
            for(Camiseta c : estoqueCamisetas){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    //METADO PARA REPOR ESTOQUE CAMISETA
    public void reporEstoqueCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome(nome);
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Camiseta nao encontrada no estoque.");
        }
    }
    
     //METADO PARA ADICIONAR CALCA
     public void adicionarCalca(Calca calca){
        estoqueCalca.add(calca);
        System.out.println("Camiseta "+calca.getNome()+"adicionar ao estoque.");
    }
      //METADO PARA BUSCAR CALCA POR NOME
    public Calca buscarCalcaPorNome(String nome){
        for (Calca c: estoqueCalca){
            if(c.getNome().equalsIgnoreCase(nome)){
                
                return c;
            }
        }
        return null;
    }
     //METADO PARA CONSULTAR ESTOQUE CALCA
    public void consultarEstoqueCalca(){
        System.out.println("---- Estoque de Calca ----");
        if(estoqueCalca.isEmpty()){
            System.out.println("Nenhuma calca em estoque.");
        }else{
            for(Calca c : estoqueCalca){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    //METADO PARA REPOR ESTOQUE CALCA
    public void reporEstoqueCalca(String nome, int quantidade){
        Calca c = buscarCalcaPorNome(nome);
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Calca nao encontrada no estoque.");
        }
    }
}
