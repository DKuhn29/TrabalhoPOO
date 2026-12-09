package equipamento;
public enum TipoIluminacao{
    LED("LED"), REFLETOR("Refletor"),LASER("Laser");

    private String nome;
    TipoIluminacao(String nome){
        this.nome = nome;
    }

    public String toString(){
        return nome;
    }
}