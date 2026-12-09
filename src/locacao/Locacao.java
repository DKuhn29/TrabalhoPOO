package locacao;
import java.util.ArrayList;
import equipamento.Equipamento;
import cliente.Cliente;
import excecao.EquipamentoDuplicadoException;
import excecao.EquipamentoIndisponivelException;
import excecao.LocacaoInvalidaException;

public class Locacao {
    private Cliente cliente;
    private ArrayList <ItemLocacao> itens = new ArrayList<>();
    private int dias;
    private StatusLocacao status;
    private double multa;

    public Locacao(Cliente cliente, int dias) {
        if(cliente == null){
            throw new IllegalArgumentException("O cliente não pode ser nulo");
        }
        if(dias <= 0){
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que 0");
        }
        this.cliente = cliente;
        this.dias = dias;
        this.status = StatusLocacao.ATIVA;
    }

    public Cliente getCliente(){
        return this.cliente;
    }
    public ArrayList<ItemLocacao> getItens(){
        return this.itens;
    }
    public int getDias(){
        return this.dias;
    }
    public StatusLocacao getStatus(){
        return this.status;
    }
    public double getMulta(){
        return this.multa;
    }

    public void adicionarEquipamento(Equipamento e) throws EquipamentoDuplicadoException, EquipamentoIndisponivelException {

        if(e == null){
            throw new IllegalArgumentException("O equipamento não pode ser nulo");
        }
        for (int i = 0; i < this.itens.size(); i++) {
            if (itens.get(i).getEquipamento().getCodigo() == e.getCodigo()) {
                throw new EquipamentoDuplicadoException(e.getDescricao());
            }
        }

        if (!e.isDisponivel()) {
            throw new EquipamentoIndisponivelException(e.getDescricao());
        }

        ItemLocacao item = new ItemLocacao(e, dias);
        itens.add(item);
    }

    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < itens.size(); i++) {
            total += itens.get(i).calcularValor();
        }
        return total;
    }

    public double calculaValorFinal(){
        return calcularValorTotal() + this.multa;
    }

    public void devolver(int diasUsados) throws LocacaoInvalidaException{
        if (this.status == StatusLocacao.DEVOLVIDA) {
           throw new LocacaoInvalidaException("Essa locação já foi devolvida");
        }
        if(diasUsados <= 0){
            throw new LocacaoInvalidaException("Os dias utilizados precisam ser maiores que 0");
        }
        int diasAtraso = diasUsados - this.dias;
        if (diasAtraso > 0) {
            for (int i = 0; i < itens.size(); i++) {
                multa += itens.get(i).getEquipamento().getDiaria() * 0.5 * diasAtraso;
            }
        }

        for (int i = 0; i < itens.size(); i++) {
            itens.get(i).getEquipamento().setDisponivel(true);
        }
        status = StatusLocacao.DEVOLVIDA;
    }

    public String exibirDetalhes() {
        String texto = "Cliente: " + this.cliente.getNome() + " | Dias: " + this.dias + " - Situação: " + this.status + " | Itens: ";
        for (int i = 0; i < itens.size(); i++) {
            ItemLocacao item = itens.get(i);
            texto += item.getEquipamento().getDescricao() + ": R$ " + String.format("%.2f", item.calcularValor()) + (i < itens.size() - 1 ? ", " : "");
        }
        texto += " | Total: R$ " + String.format("%.2f", calcularValorTotal());
        if (status == StatusLocacao.DEVOLVIDA) {
            texto += " | Multa: R$ " + String.format("%.2f", multa) + " | Valor final: R$ " + String.format("%.2f", calculaValorFinal());
        }
        return texto;
    }
}