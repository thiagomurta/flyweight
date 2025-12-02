package flyweight;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UBSTest {

    @Test
    void deveRetornarPessoas() {
        UBS ubs = new UBS();
        ubs.adicionar("Jose", "Bairro 1", "rua 1");
        ubs.adicionar("Maria", "Bairro 1", "rua 1");
        ubs.adicionar("Ana", "Bairro 1", "rua 1");
        ubs.adicionar("Joao", "Bairro 2", "rua 2");

        List<String> saida = Arrays.asList(
                "Pessoa{nome='Jose', bairro='Bairro 1'}",
                "Pessoa{nome='Maria', bairro='Bairro 1'}",
                "Pessoa{nome='Ana', bairro='Bairro 1'}",
                "Pessoa{nome='Joao', bairro='Bairro 2'}");

        assertEquals(saida, ubs.obterAlunos());
    }

    @Test
    void deveRetornarTotalCidades() {
        UBS ubs = new UBS();
        ubs.adicionar("Jose", "Bairro 1", "rua 1");
        ubs.adicionar("Maria", "Bairro 1", "rua 1");
        ubs.adicionar("Ana", "Bairro 1", "rua 1");
        ubs.adicionar("Joao", "Bairro 2", "rua 2");

        assertEquals(2, EnderecoFactory.getTotalEnderecos());
    }
}