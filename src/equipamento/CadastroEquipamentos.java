package equipamento;
import java.util.ArrayList;
import excecao.CadastroDuplicadoException;
import excecao.EquipamentoNaoEncontradoException;


public class CadastroEquipamentos {
    private ArrayList<Equipamento> equipamentos = new ArrayList<>();

    public Equipamento buscarPorCodigo(int codigo) throws EquipamentoNaoEncontradoException{
        for (int i = 0; i < this.equipamentos.size(); i++) {
            Equipamento aux = this.equipamentos.get(i);
            if (aux.getCodigo() == codigo) {
                return aux;
            }
        }
        throw new EquipamentoNaoEncontradoException(codigo);
    }

    public void cadastrarEquipamento(Equipamento e) throws CadastroDuplicadoException{
        for(int i = 0; i < this.equipamentos.size(); i++){
            if(this.equipamentos.get(i).getCodigo() == e.getCodigo()){
                throw new CadastroDuplicadoException("Já existe um equipamento com o código " + e.getCodigo());
            }
        }
        this.equipamentos.add(e);
    }

    public ArrayList<Equipamento> listarEquipamentos() {
        return this.equipamentos;
    }

}
