package interfaceGrafica;

import cliente.CadastroClientes;
import excecao.ClienteNaoEncontradoException;
import locacao.Locacao;
import locacao.Locadora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaRelatorios extends JFrame {
    private Locadora locadora;
    private CadastroClientes cadastroClientes;
    private ArrayList<Locacao> listaLocacoes;

    JLabel titulo = new JLabel("Relatórios e Consultas");
    JPanel botoes = new JPanel();
    JButton botaoAtivas = new JButton("Locações Ativas");
    JButton botaoCliente = new JButton("Histórico por Cliente");
    JButton botaoDetalhes = new JButton("Detalhes de uma Locação");

    public TelaRelatorios(Locadora locadora, CadastroClientes cadastroClientes, ArrayList<Locacao> listaLocacoes) {
        this.locadora = locadora;
        this.cadastroClientes = cadastroClientes;
        this.listaLocacoes = listaLocacoes;

        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        Font fonteBotao = new Font("Arial", Font.BOLD, 16);
        botaoAtivas.setFont(fonteBotao);
        botaoCliente.setFont(fonteBotao);
        botaoDetalhes.setFont(fonteBotao);

        botoes.setLayout(new GridLayout(3, 1, 20, 20));
        botoes.setBorder(BorderFactory.createEmptyBorder(60, 180, 80, 180));
        botoes.add(botaoAtivas);
        botoes.add(botaoCliente);
        botoes.add(botaoDetalhes);

        add(titulo, BorderLayout.NORTH);
        add(botoes, BorderLayout.CENTER);

        botaoAtivas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listarAtivas();
            }
        });

        botaoCliente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                historicoCliente();
            }
        });

        botaoDetalhes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                detalhesLocacao();
            }
        });

        setVisible(true);
    }

    private void listarAtivas() {
        exibir(locadora.listarLocacoesAtivas(), "Nenhuma locação ativa.");
    }

    private void historicoCliente() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "ID do cliente:");
            if (idStr == null || idStr.equals("")) return;
            int id = Integer.parseInt(idStr);

            exibir(locadora.consultarHistoricoCliente(id), "Nenhuma locação encontrada para este cliente.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um ID válido.");
        } catch (ClienteNaoEncontradoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void detalhesLocacao() {
        try {
            if (listaLocacoes.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhuma locação registrada.");
                return;
            }
            String posStr = JOptionPane.showInputDialog(this, "Número da locação (1 a " + listaLocacoes.size() + "):");
            if (posStr == null || posStr.equals("")) return;
            int pos = Integer.parseInt(posStr) - 1;

            if (pos < 0 || pos >= listaLocacoes.size()) {
                JOptionPane.showMessageDialog(this, "Locação não encontrada.");
                return;
            }

            Locacao l = listaLocacoes.get(pos);
            JOptionPane.showMessageDialog(this, l.exibirDetalhes());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um número válido.");
        }
    }

    private void exibir(ArrayList<Locacao> lista, String mensagemVazia) {
        String texto = "";
        for (int i = 0; i < lista.size(); i++) {
            Locacao l = lista.get(i);
            texto += "Locação n " + (listaLocacoes.indexOf(l)+1) +"\n" + l.exibirDetalhes() + "\n";
        }
        if (texto.equals("")) {
            texto = mensagemVazia;
        }
        JOptionPane.showMessageDialog(this, texto);
    }
}