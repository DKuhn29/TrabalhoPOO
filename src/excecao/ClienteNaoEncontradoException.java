package excecao;

public class ClienteNaoEncontradoException extends  Exception{
    public ClienteNaoEncontradoException(int id){
        super("Cliente " + id + " não encontrado");
    }
}
