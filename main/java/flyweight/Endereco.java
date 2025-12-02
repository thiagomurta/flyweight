package flyweight;

public class Endereco {
    private String bairro;
    private String rua;

    public Endereco(String bairro, String rua){
        this.bairro = bairro;
        this.rua = rua;
    }

    public String getBairro() {
        return bairro;
    }

    public String getRua() {
        return rua;
    }
}
