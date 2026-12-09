package interfaceGrafica;

import cliente.CadastroClientes;
import cliente.Cliente;
import equipamento.CadastroEquipamentos;
import equipamento.Equipamento;
import excecao.EquipamentoNaoEncontradoException;
import locacao.ItemLocacao;
import locacao.Locacao;
import locacao.Locadora;
import locacao.StatusLocacao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaLocacao extends JFrame {
    private Locadora locadora;
    private CadastroClientes cadastroClientes;
    private CadastroEquipamentos cadastroEquipamentos;
    private ArrayList<Locacao> listaLocacoes;

    JLabel titulo = new JLabel("Locações e Devoluções");
    JPanel botoes = new JPanel();
    JButton botaoRegistrar = new JButton("Registrar Locação");
    JButton botaoDevolver = new JButton("Registrar Devolução");

    public TelaLocacao(Locadora locadora, CadastroClientes cadastroClientes,
                       CadastroEquipamentos cadastroEquipamentos, ArrayList<Locacao> listaLocacoes) {
        this.locadora = locadora;
        this.cadastroClientes = cadastroClientes;
        this.cadastroEquipamentos = cadastroEquipamentos;
        this.listaLocacoes = listaLocacoes;

        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        Font fonteBotao = new Font("Arial", Font.BOLD, 16);
        botaoRegistrar.setFont(fonteBotao);
        botaoDevolver.setFont(fonteBotao);

        botoes.setLayout(new GridLayout(1, 2, 25, 25));
        botoes.setBorder(BorderFactory.createEmptyBorder(120, 120, 140, 120));
        botoes.add(botaoRegistrar);
        botoes.add(botaoDevolver);

        add(titulo, BorderLayout.NORTH);
        add(botoes, BorderLayout.CENTER);

        botaoRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrarLocacao();
            }
        });

        botaoDevolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrarDevolucao();
            }
        });

        setVisible(true);
    }

    private void registrarLocacao() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "ID do cliente:");
            if (idStr == null) return;
            Cliente c = cadastroClientes.buscarPorId(Integer.parseInt(idStr.trim()));
            if (c == null) {
                JOptionPane.showMessageDialog(this, "Cliente não encontrado.");
                return;
            }

            String diasStr = JOptionPane.showInputDialog(this, "Quantidade de dias:");
            if (diasStr == null) return;
            int dias = Integer.parseInt(diasStr.trim());
            if (dias <= 0) {
                JOptionPane.showMessageDialog(this, "A quantidade de dias deve ser maior que 0.");
                return;
            }

            Locacao locacao = new Locacao(c, dias);

            while (true) {
                String codStr = JOptionPane.showInputDialog(this, "Código do equipamento (ou 0 para finalizar):");
                if (codStr == null || codStr.trim().equals("0")) {
                    break;
                }
                Equipamento eq;
                try {
                    eq = cadastroEquipamentos.buscarPorCodigo(Integer.parseInt(codStr.trim()));
                } catch (EquipamentoNaoEncontradoException ex) {
                    eq = null;
                }
                if (eq == null) {
                    JOptionPane.showMessageDialog(this, "Equipamento não encontrado.");
                } else if (!locacao.adicionarEquipamento(eq)) {
                    JOptionPane.showMessageDialog(this, "Equipamento já alugado ou duplicado nesta locação.");
                } else {
                    JOptionPane.showMessageDialog(this, eq.getDescricao() + " adicionado!");
                }
            }

            if (locacao.getItens().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Locação cancelada (nenhum equipamento).");
                return;
            }

            locadora.registrarLocacao(locacao);
            listaLocacoes.add(locacao);

            String resumo = "Locação registrada!\nCliente: " + c.getNome() + "\n";
            ArrayList<ItemLocacao> itens = locacao.getItens();
            for (int i = 0; i < itens.size(); i++) {
                ItemLocacao item = itens.get(i);
                resumo += item.getEquipamento().getDescricao() + ": R$ " + item.calcularValor() + "\n";
            }
            resumo += "Total: R$ " + locacao.calcularValorTotal();
            JOptionPane.showMessageDialog(this, resumo);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite apenas números válidos.");
        }
    }

    private void registrarDevolucao() {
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
            if (l.getStatus() == StatusLocacao.DEVOLVIDA) {
                JOptionPane.showMessageDialog(this, "Essa locação já foi devolvida.");
                return;
            }

            String diasUsadosStr = JOptionPane.showInputDialog(this,
                    "Dias contratados: " + l.getDias() + ". Quantos dias ficou com os equipamentos?");
            if (diasUsadosStr == null) return;
            int diasUsados = Integer.parseInt(diasUsadosStr.trim());
            if (diasUsados <= 0) {
                JOptionPane.showMessageDialog(this, "A quantidade de dias deve ser maior que 0.");
                return;
            }

            l.devolver(diasUsados);

            if (l.getMulta() > 0) {
                JOptionPane.showMessageDialog(this, "Devolvido! Multa por atraso: R$ " + l.getMulta());
            } else {
                JOptionPane.showMessageDialog(this, "Devolvido no prazo (sem multa)!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite apenas números.");
        }
    }
}