
public interface ICadastro {
    //QUATRO CONTRATOS     
    //CADASTRAR CLIENTES 
    void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep);
    //CADASTRAR FUNCIONARIO 
    void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double Salario);
    //CADASTRO CAMISETA 
    void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque);
    // CADASTRAR CALSA 
    void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque);
}
