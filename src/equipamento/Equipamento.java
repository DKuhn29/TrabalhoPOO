package equipamento;
public abstract class Equipamento{
    private int codigoIndentificacao;
    private String descricao;
    private double valorDiaria;
    private boolean disponivel;

    public Equipamento(int codigoIdentificacao, String descricao, double valorDiaria){
        if(codigoIdentificacao <= 0){
           throw new IllegalArgumentException("O código deve ser um número maior que 0");
        }
        if(valorDiaria <= 0){
            throw new IllegalArgumentException("O valor da diaria precisa ser maior que 0");
        }
        if(descricao == null || descricao.equals("")){
            throw new IllegalArgumentException("A descricao nao pode ser vazia");
        }
        this.codigoIndentificacao = codigoIdentificacao;
        this.descricao = descricao;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }
    public abstract double calcularValorDiaria(int dias);

    public abstract String getCaracteristicas();
    public void validarDias(int dias){
        if(dias <= 0){
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que 0");
        }
    }

    public double getDiaria() {
        return valorDiaria;
    }
    public String getDescricao(){
        return descricao;
    }
    public  int getCodigo(){
        return codigoIndentificacao;
    }
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    public boolean isDisponivel(){
        return disponivel;
    }
    public String toString() {
        return codigoIndentificacao + " - " + descricao + " - R$ " + String.format("%.2f", valorDiaria) + "/dia | " + getCaracteristicas() + " | " + (disponivel ? "Disponível" : "Alugado");
    }

}