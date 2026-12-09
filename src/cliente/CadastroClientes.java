package cliente;
import java.util.ArrayList;
import excecao.CadastroDuplicadoException;
import excecao.ClienteNaoEncontradoException;

public class CadastroClientes {
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public Cliente buscarPorId(int id) throws ClienteNaoEncontradoException{
        for (int i = 0; i < this.clientes.size(); i++) {
            Cliente aux = this.clientes.get(i);
            if (aux.getId() == id) {
                return aux;
            }
        }
        throw new ClienteNaoEncontradoException(id);
    }

    public void cadastrarCliente(Cliente c) throws CadastroDuplicadoException{
        if(c == null){
            throw new IllegalArgumentException("O cliente não pode ser nulo");
        }
        for(int i = 0; i < this.clientes.size(); i++){
            if(this.clientes.get(i).getId() == c.getId()){
                throw new CadastroDuplicadoException("Já existe um cliente com o id " + c.getId());
            }
        }
        this.clientes.add(c);
    }

    public ArrayList<Cliente> getClientes(){
        return this.clientes;
    }
}