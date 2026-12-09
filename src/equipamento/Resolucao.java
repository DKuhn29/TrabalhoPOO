package equipamento;

public enum Resolucao{
    HD("HD"),FULL_HD("Full HD"),QUATRO_K("4K");

    private String nome;
    Resolucao(String nome){
        this.nome = nome;
    }
    public String toString(){
        return nome;
    }
}