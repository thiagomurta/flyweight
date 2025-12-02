package flyweight;

import java.util.HashMap;
import java.util.Map;

public class EnderecoFactory {
    private static Map<String, Endereco> enderecos = new HashMap<>();

    public static Endereco getEndereco(String bairro, String rua){
        Endereco endereco = enderecos.get(bairro);
        if(endereco == null){
            endereco = new Endereco(bairro, rua);
            enderecos.put(bairro, endereco);
        }
        return endereco;
    }

    public static int getTotalEnderecos(){
        return enderecos.size();
    }
}
