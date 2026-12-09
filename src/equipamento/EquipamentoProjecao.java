package equipamento;

public class EquipamentoProjecao extends Equipamento{
    private int luminosidadeLumens;
    private Resolucao resolucao;


    public EquipamentoProjecao(int codigoIndentificacao, String descricao, double valorDiaria, int luminosidadeLumens, Resolucao resolucao){
        super(codigoIndentificacao, descricao, valorDiaria);
        if(luminosidadeLumens <= 0){
            throw new IllegalArgumentException("A luminosidade deve ser maior que 0");
        }
        if(resolucao == null){
            throw new IllegalArgumentException("A resolução é obrigatória");
        }
        this.luminosidadeLumens = luminosidadeLumens;
        this.resolucao = resolucao;
    }

    public int getLuminosidadeLumens(){
        return this.luminosidadeLumens;
    }
    public Resolucao getResolucao(){
        return this.resolucao;
    }

    public double calcularValorDiaria(int dias){
        if(dias >= 5){
            return getDiaria() * dias * 0.90;
        }
        else{
            return getDiaria() * dias;
        }
    }
    public String getCaracteristicas(){
        return ("Projecao: " + resolucao + " - " + luminosidadeLumens + " lúmens");
    }
}