package interfaceGrafica;

import cliente.CadastroClientes;
import cliente.Cliente;
import excecao.CadastroDuplicadoException;
import excecao.ClienteNaoEncontradoException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaClientes extends JFrame {
    private CadastroClientes cadastroClientes;

    JLabel titulo = new JLabel("Gerenciar Clientes");
    JPanel botoes = new JPanel();
    JButton botaoCadastrar = new JButton("Cadastrar Cliente");
    JButton botaoConsultar = new JButton("Consultar Clientes");

    public TelaClientes(CadastroClientes cadastroClientes) {
        this.cadastroClientes = cadastroClientes;

        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        Font fonteBotao = new Font("Arial", Font.BOLD, 16);
        botaoCadastrar.setFont(fonteBotao);
        botaoConsultar.setFont(fonteBotao);

        botoes.setLayout(new GridLayout(1, 2, 25, 25));
        botoes.setBorder(BorderFactory.createEmptyBorder(120, 120, 140, 120));
        botoes.add(botaoCadastrar);
        botoes.add(botaoConsultar);

        add(titulo, BorderLayout.NORTH);
        add(botoes, BorderLayout.CENTER);

        botaoCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cadastrar();
            }
        });

        botaoConsultar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                consultar();
            }
        });

        setVisible(true);
    }

    private void cadastrar() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "ID do cliente:");
            if (idStr == null || idStr.equals("")) return;
            int id = Integer.parseInt(idStr);

            try {
                cadastroClientes.buscarPorId(id);
                JOptionPane.showMessageDialog(this, "Cliente já cadastrado!");
                return;
            } catch (ClienteNaoEncontradoException ex) {
                // ID disponível, segue o cadastro
            }

            String nome = JOptionPane.showInputDialog(this, "Nome:");
            if (nome == null || nome.equals("")) return;

            String telefone = JOptionPane.showInputDialog(this, "Telefone:");
            if (telefone == null || telefone.equals("")) return;

            String email = JOptionPane.showInputDialog(this, "E-mail:");
            if (email == null || email.equals("")) return;

            cadastroClientes.cadastrarCliente(new Cliente(id, nome, email, telefone));
            JOptionPane.showMessageDialog(this, "Cliente cadastrado!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um número válido no ID.");
        } catch (CadastroDuplicadoException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void consultar() {
        ArrayList<Cliente> lista = cadastroClientes.getClientes();
        String texto = "";
        for (int i = 0; i < lista.size(); i++) {
            Cliente c = lista.get(i);
            texto += "ID: " + c.getId() + " - " + c.getNome() + " - " + c.getTelefone() + " - " + c.getEmail() + "\n";
        }
        if (texto.equals("")) {
            texto = "Nenhum cliente cadastrado.";
        }
        JOptionPane.showMessageDialog(this, texto);
    }
}