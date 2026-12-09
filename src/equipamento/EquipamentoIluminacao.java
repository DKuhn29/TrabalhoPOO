package equipamento;
public class EquipamentoIluminacao extends Equipamento{
    private int potenciaWatts;
    private TipoIluminacao tipo;

    public EquipamentoIluminacao(int codigoIndentificacao, String descricao, double valorDiaria, int potenciaWatts, TipoIluminacao tipo){
        super(codigoIndentificacao, descricao, valorDiaria);
        if(potenciaWatts <= 0){
            throw new IllegalArgumentException("A potência deve ser maior que zero");
        }
        this.potenciaWatts = potenciaWatts;
        this.tipo = tipo;
    }

    public int getPotenciaWatts() {
        return this.potenciaWatts;
    }
    public TipoIluminacao getTipo(){
        return this.tipo;
    }

    public String getCaracteristicas(){
        return ("Iluminação: " + tipo + " - " + potenciaWatts + " W");
    }
    public double calcularValorDiaria(int dias){
        return getDiaria() *dias*1.10;
    }
}