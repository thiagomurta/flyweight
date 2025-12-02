package flyweight;

import java.util.ArrayList;
import java.util.List;

public class UBS {

    private List<Pessoa> pessoas = new ArrayList<>();

    public void adicionar(String nomePessoa, String nomeBairro, String rua) {
        Endereco endereco = EnderecoFactory.getEndereco(nomeBairro, rua);
        Pessoa pessoa = new Pessoa(nomePessoa, endereco);
        pessoas.add(pessoa);
    }

    public List<String> obterAlunos() {
        List<String> saida = new ArrayList<String>();
        for (Pessoa pessoa : this.pessoas) {
            saida.add(pessoa.obterPessoa());
        }
        return saida;
    }
}
