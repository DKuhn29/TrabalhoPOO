package locacao;

import java.util.ArrayList;
import cliente.CadastroClientes;
import equipamento.CadastroEquipamentos;
import excecao.ClienteNaoEncontradoException;
import excecao.EquipamentoIndisponivelException;
import excecao.LocacaoInvalidaException;

public class Locadora {
    private ArrayList<Locacao> historico = new ArrayList<>();
    private CadastroClientes cadastroClientes = new CadastroClientes();
    private CadastroEquipamentos cadastroEquipamentos = new CadastroEquipamentos();

    public CadastroClientes getCadastroClientes() {
        return this.cadastroClientes;
    }

    public CadastroEquipamentos getCadastroEquipamentos() {
        return this.cadastroEquipamentos;
    }

    public void registrarLocacao(Locacao l) throws LocacaoInvalidaException, EquipamentoIndisponivelException {
        if (l == null) {
            throw new IllegalArgumentException("A locação não pode ser nula");
        }
        if (l.getItens().size() == 0) {
            throw new LocacaoInvalidaException("A locação precisa ter pelo menos um equipamento");
        }
        for (Locacao locacaoExistente : this.historico) {
            if (locacaoExistente == l) {
                throw new LocacaoInvalidaException("Esta locação já foi registrada");
            }
        }
        for (ItemLocacao item : l.getItens()) {
            if (!item.getEquipamento().isDisponivel()) {
                throw new EquipamentoIndisponivelException("O equipamento " + item.getEquipamento().getDescricao() + " ja está alugado");
            }
        }
        for (ItemLocacao item : l.getItens()) {
            item.getEquipamento().setDisponivel(false);
        }
        this.historico.add(l);
    }

    public ArrayList<Locacao> listarLocacoesAtivas() {
        ArrayList<Locacao> ativas = new ArrayList<>();
        for (Locacao l : this.historico) {
            if (l.getStatus() == StatusLocacao.ATIVA) {
                ativas.add(l);
            }
        }
        return ativas;
    }

    public ArrayList<Locacao> consultarHistoricoCliente(int idCliente) throws ClienteNaoEncontradoException {
        this.cadastroClientes.buscarPorId(idCliente);
        ArrayList<Locacao> doCliente = new ArrayList<>();
        for (Locacao l : this.historico) {
            if (l.getCliente().getId() == idCliente) {
                doCliente.add(l);
            }
        }
        return doCliente;
    }

    public ArrayList<Locacao> getHistorico(){
        return this.historico;
    }
}