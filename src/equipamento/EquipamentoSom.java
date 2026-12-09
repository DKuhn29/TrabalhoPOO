package equipamento;
public class EquipamentoSom extends Equipamento{
    private int potenciaWatts;
    private int qtdCanaisAudio;


    public EquipamentoSom(int codigoIndentificacao, String descricao, double valorDiaria, int potenciaWatts, int qtdCanaisAudio){
        super(codigoIndentificacao, descricao, valorDiaria);
        if(potenciaWatts <= 0 || qtdCanaisAudio <= 0){
            throw new IllegalArgumentException("Potência e canais devem ser maiores que 0");
        }
        this.potenciaWatts = potenciaWatts;
        this.qtdCanaisAudio = qtdCanaisAudio;
    }

    public int getPotenciaWatts(){
        return this.potenciaWatts;
    }
    public int getQtdCanaisAudio(){
        return this.qtdCanaisAudio;
    }

    public String getCaracteristicas(){
        return ("Som: " + potenciaWatts + "W - " + qtdCanaisAudio + "canais");
    }
    public double calcularValorDiaria(int dias){
        return getDiaria()*dias;
    }
}