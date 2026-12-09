package interfaceGrafica;

import cliente.CadastroClientes;
import cliente.Cliente;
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
        ArrayList<Locacao> ativas = new ArrayList<>();
        for (int i = 0; i < listaLocacoes.size(); i++) {
            Locacao l = listaLocacoes.get(i);
            if (l.getStatus() == StatusLocacao.ATIVA) {
                ativas.add(l);
            }
        }
        exibir(ativas, "Nenhuma locação ativa.");
    }

    private void historicoCliente() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "ID do cliente:");
            if (idStr == null) return;
            int id = Integer.parseInt(idStr.trim());

            Cliente c = cadastroClientes.buscarPorId(id);
            if (c == null) {
                JOptionPane.showMessageDialog(this, "Cliente não encontrado.");
                return;
            }

            ArrayList<Locacao> doCliente = new ArrayList<>();
            for (int i = 0; i < listaLocacoes.size(); i++) {
                Locacao l = listaLocacoes.get(i);
                if (l.getCliente().getId() == id) {
                    doCliente.add(l);
                }
            }
            exibir(doCliente, "Nenhuma locação encontrada para este cliente.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um ID válido.");
        }
    }

    private void detalhesLocacao() {
        try {
            if (listaLocacoes.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhuma locação registrada.");
                return;
            }
            String posStr = JOptionPane.showInputDialog(this, "Número da locação (1 a " + listaLocacoes.size() + "):");
            if (posStr == null) return;
            int pos = Integer.parseInt(posStr.trim()) - 1;

            if (pos < 0 || pos >= listaLocacoes.size()) {
                JOptionPane.showMessageDialog(this, "Locação não encontrada.");
                return;
            }

            Locacao l = listaLocacoes.get(pos);
            JOptionPane.showMessageDialog(this, formatarDetalhes(l));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um número válido.");
        }
    }

    private String formatarDetalhes(Locacao l) {
        String texto = "Cliente: " + l.getCliente().getNome() + "\n"
                + "Dias: " + l.getDias() + " - Situação: " + l.getStatus() + "\n";

        ArrayList<ItemLocacao> itens = l.getItens();
        for (int i = 0; i < itens.size(); i++) {
            ItemLocacao item = itens.get(i);
            texto += " - " + item.getEquipamento().getDescricao() + ": R$ " + item.calcularValor() + "\n";
        }
        texto += "Total: R$ " + l.calcularValorTotal();
        if (l.getStatus() == StatusLocacao.DEVOLVIDA) {
            texto += "\nMulta: R$ " + l.getMulta();
        }
        return texto;
    }

    private void exibir(ArrayList<Locacao> lista, String mensagemVazia) {
        String texto = "";
        for (int i = 0; i < lista.size(); i++) {
            texto += formatarDetalhes(lista.get(i)) + "\n------------------------\n";
        }
        if (texto.equals("")) {
            texto = mensagemVazia;
        }
        JOptionPane.showMessageDialog(this, texto);
    }
}