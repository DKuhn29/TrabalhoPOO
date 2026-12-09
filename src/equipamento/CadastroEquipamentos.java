package equipamento;
import java.util.ArrayList;

public class CadastroEquipamentos {
    private ArrayList<Equipamento> equipamentos = new ArrayList<>();

    public Equipamento buscarPorCodigo(int codigo) {
        for (int i = 0; i < this.equipamentos.size(); i++) {
            Equipamento aux = this.equipamentos.get(i);
            if (aux.getCodigo() == codigo) {
                return aux;
            }
        }
        return null;
    }

    public void cadastrarCliente(Equipamento e) {
        if (buscarPorCodigo(e.getCodigo()) != null) {
            System.out.println("Este cliente já está cadastrado!! ");
            return;
        }
        this.equipamentos.add(e);
    }

    public void listarClientes() {
        for (int i = 0; i < this.equipamentos.size(); i++) {
            Equipamento aux = this.equipamentos.get(i);
            System.out.println("Equipamento " + (i + 1) + ": " + aux.getCodigo() + " - " + aux.getDescricao() + " - R$ " + aux.getDiaria() + " - Disponível: " + (aux.isDisponivel() ? "Sim" : "Não"));
        }
    }

}
