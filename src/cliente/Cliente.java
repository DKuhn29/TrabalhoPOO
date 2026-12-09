package cliente;

public class Cliente {
    private int identificacao;
    private String nome;
    private String email;
    private String telefone;


    public Cliente(int id, String nome, String email, String telefone){
        if(id <= 0){
            throw new IllegalArgumentException("O id deve ser maior que zero");
        }
        if(nome == null || nome.equals("")){
            throw new IllegalArgumentException("O nome não pode ser vazio");
        }
        if(email == null || email.equals("")){
            throw new IllegalArgumentException("O e-mail não pode ser vazio");
        }
        if(telefone == null || telefone.equals("")){
            throw new IllegalArgumentException("O telefone não pode ser vazio");
        }
        this.email = email;
        this.identificacao = id;
        this.nome = nome;
        this.telefone = telefone;
    }
    public int getId(){
        return this.identificacao;
    }

    public String getNome(){
        return this.nome;
    }

    public String getEmail(){
        return this.email;
    }

    public String getTelefone(){
        return this.telefone;
    }

    public String toString(){
        return (this.identificacao + " - " + this.nome + " - " + this.email + " - " + this.telefone);
    }

}
