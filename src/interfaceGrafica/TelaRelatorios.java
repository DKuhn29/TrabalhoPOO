package interfaceGrafica;

import locacao.ItemLocacao;
import locacao.Locacao;
import locacao.Locadora;
import locacao.StatusLocacao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaRelatorios extends JFrame {
    private Locadora locadora;
    private ArrayList<Locacao> listaLocacoes;

    JLabel titulo = new JLabel("Relatórios e Consultas");
    JPanel botoes = new JPanel();
    JButton botaoAtivas = new JButton("Locações Ativas");
    JButton botaoCliente = new JButton("Histórico por Cliente");
    JButton botaoDetalhes = new JButton("Detalhes de uma Locação");

    public TelaRelatorios(Locadora locadora, ArrayList<Locacao> listaLocacoes) {
        this.locadora = locadora;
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
        String texto = "";
        for (int i = 0; i < listaLocacoes.size(); i++) {
            Locacao l = listaLocacoes.get(i);
            if (l.getStatus() == StatusLocacao.ATIVA) {
                texto += formatarLocacao(i + 1, l) + "\n";
            }
        }
        if (texto.equals("")) {
            texto = "Nenhuma locação ativa.";
        }
        JOptionPane.showMessageDialog(this, texto);
    }

    private void historicoCliente() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "ID do cliente:");
            if (idStr == null) return;
            int id = Integer.parseInt(idStr);

            String texto = "";
            for (int i = 0; i < listaLocacoes.size(); i++) {
                Locacao l = listaLocacoes.get(i);
                if (l.getCliente().getId() == id) {
                    texto += formatarLocacao(i + 1, l) + "\n";
                }
            }
            if (texto.equals("")) {
                texto = "Nenhuma locação encontrada para este cliente.";
            }
            JOptionPane.showMessageDialog(this, texto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um ID válido.");
        }
    }

    private void detalhesLocacao() {
        try {
            String posStr = JOptionPane.showInputDialog(this, "Número da locação (1 a " + listaLocacoes.size() + "):");
            if (posStr == null) return;
            int pos = Integer.parseInt(posStr) - 1;

            if (pos < 0 || pos >= listaLocacoes.size()) {
                JOptionPane.showMessageDialog(this, "Locação não encontrada.");
                return;
            }
            JOptionPane.showMessageDialog(this, formatarLocacao(pos + 1, listaLocacoes.get(pos)));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um número válido.");
        }
    }

    private String formatarLocacao(int numero, Locacao l) {
        String s = "Locação " + numero + " - Cliente: " + l.getCliente().getNome()
                + " - Dias: " + l.getDias() + " - Status: " + l.getStatus() + "\n";
        ArrayList<ItemLocacao> itens = l.getItens();
        for (int i = 0; i < itens.size(); i++) {
            ItemLocacao item = itens.get(i);
            s += "  - " + item.getEquipamento().getDescricao() + ": R$ " + item.calcularValor() + "\n";
        }
        s += "Total: R$ " + l.calcularValorTotal() + "\n";
        if (l.getStatus() == StatusLocacao.DEVOLVIDA) {
            s += "Multa: R$ " + l.getMulta() + "\n";
        }
        return s;
    }
}