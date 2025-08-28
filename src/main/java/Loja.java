
import java.util.ArrayList;


public class Loja implements ICadastro {
//ATRIBUTOS
private ArrayList<Cliente> clientes;    
private ArrayList<Funcionario> funcionarios;
private ArrayList<Venda> vendas ;
private Estoque estoque;
 
//CONSTRUTOR
    public Loja(){
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }
            
    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {
     
    //CRIAR O OBIJETO ENDERECO
    Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
    //CRIAR O OBIJETO CLIENTE 
    Cliente clinte = new Cliente( nome, cpf, endereco);
    //ADICIONAR O CLIENTE NA LISTA DE CLIENTES
    clientes.add(clinte);
    //MENSAGEM
         System.out.println("Cliente"+nome+" cadastrado com sussesso.");
    }
    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
    // INSTANCIAR O ENDERECO
     Endereco endereco = new Endereco( rua, numero, bairro, cidade, estado,cep);
     //INSTANCIAR O FUNCIONARIO 
     Funcionario funcionario  = new Funcionario(nome, cpf, endereco, cargo, salario);
     //ADICIONAR FUNCIONARIO NA LISTA FUNCIONARIO 
     funcionarios.add(funcionario);
     //MENSAGEM 
        System.out.println("Funcionario"+nome+"cadastrado com sucesso.");
     }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
    //INSTANCIAR A CAMISETA 
    Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeEstoque);
    //CHAMAR METADO ADICIONAR CAMISETA QUE FIQUE DENTRO DO ESTOQUE
    estoque.adicionarCamiseta(camiseta);
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {
     //INSTANCIAR A CALCA 
     Calca calca = new Calca( nome, preco, tamanho, quantidadeEstoque);
     //ADICINAR A CALCA NO ESTOQUE USANDO O METADO ADICIONAR 
     estoque.adicionarCalca(calca);
   }
    
    //METADO REALIZAR E VENDER 
    public void realizarVenda(Venda v){
        v.finalizarVenda();// primeiro finalizamosa venda 
    //VERIFICAR SE A VENDA É VALIDA 
    if(v.getTotal()>0){//adicionando a venda ao historico geral da loja 
        this.vendas.add(v);
    //conectamos a venda ao clinte 
    Cliente clienteDaVenda = v.getClinte();//obtem o clinte da venda/compra.
    if(clienteDaVenda!=null){
        clienteDaVenda.adicionarCompra(v);//adicionar a venda ao historico do clinte
    }
        System.out.println("Venda registrada com sucesso no hitorico da loja e do clinte.");
        System.out.println(v.exibirDetalhes());
    }
}
    //METADO PARA LISTAR CLINTES
     public void listarClintes(){
         System.out.println("---Lista de Clientes---");
         if(clientes.isEmpty()){
             System.out.println("Nenhum clinte cadastrado.");
         }else{
             for(Cliente c : clientes){
                 System.out.println(c.exibirDetalhes());  
             }
         }
     }
    //METADOS PARA LISTA FUNCIONARIOS
     public void listarFuncionario(){
         System.out.println("---Lista de Funcionarios---");
         if(funcionarios.isEmpty()){
             System.out.println("Nenhum funcionario cadastrado");
         }else{
             for(Funcionario f : funcionarios){
                 System.out.println(f.exibirDetalhes());
             }
         }
     }
     
     //METADOS PARA LISTAR VENDAS
     public void listarVendas(){
         System.out.println("---Historico de venda da Loja---");
         if(vendas.isEmpty()){
             System.out.println("Nenhuma venda registrada.");
         }else{
             for(Venda v : vendas){
                 System.out.println(v.exibirDetalhes());
             }
         }
     }
     
     //METADO BUSCAR CLIENTE POR CPF
     public Cliente buscarClintePorCpf(String cpf){
         for(Cliente c: clientes){
             if(c.getCpf() .equals(cpf)){
                 return c;
             }
         }
         return null;
     }
     
     //METADO PARA BUSCAR FUNCIONARIO POR CPF
     public Funcionario buscarFuncionarioPorCpf(String cpf){
         for(Funcionario f: funcionarios){
             if(f.getCpf() .equals(cpf)){
                 return f;
             }
         }
         return null;
     }
     public Camiseta buscarCamisetaPorNome(String nome){
         return estoque.buscarCamisetaPorNome(nome);
     }
     public Calca buscarCalcaPorNome(String nome){
         return estoque.buscarCalcaPorNome(nome);
     }
     public void consultarEstoqueCamisetas(){
         estoque.consultarEstoqueCamiseta();
     }
     public void consultarEstoqueCalcas(){
         estoque.consultarEstoqueCalca();
     }
     
     public void reporEstoqueCamiseta(String nome, int quantidade){
         estoque.reporEstoqueCamiseta(nome, quantidade);
     }
     
     public void reporEstoqueCalca(String nome, int quantidade){
         estoque.reporEstoqueCalca(nome, quantidade);
     }
     
}