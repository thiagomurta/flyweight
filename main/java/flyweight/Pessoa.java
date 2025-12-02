package flyweight;

public class Pessoa {
    private String nome;
    private Endereco enderecoResidencia;

    public Pessoa(String nome, Endereco enderecoResidencia){
        this.nome = nome;
        this.enderecoResidencia = enderecoResidencia;
    }

    public String obterPessoa(){
        return "Pessoa{" +
                "nome='" + this.nome + '\'' +
                ", bairro='" + this.enderecoResidencia.getBairro() + '\'' +
                '}';
    }
}
