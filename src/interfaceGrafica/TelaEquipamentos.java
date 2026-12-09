package interfaceGrafica;

import equipamento.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaEquipamentos extends JFrame {
    private CadastroEquipamentos cadastroEquipamentos;
    private ArrayList<Equipamento> listaEquipamentos;

    JLabel titulo = new JLabel("Gerenciar Equipamentos");
    JPanel botoes = new JPanel();
    JButton botaoCadastrar = new JButton("Cadastrar Equipamento");
    JButton botaoListarTodos = new JButton("Listar Todos");
    JButton botaoListarDisp = new JButton("Listar Disponíveis");
    JButton botaoConsultar = new JButton("Consultar por Código");

    public TelaEquipamentos(CadastroEquipamentos cadastroEquipamentos, ArrayList<Equipamento> listaEquipamentos) {
        this.cadastroEquipamentos = cadastroEquipamentos;
        this.listaEquipamentos = listaEquipamentos;

        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        Font fonteBotao = new Font("Arial", Font.BOLD, 16);
        botaoCadastrar.setFont(fonteBotao);
        botaoListarTodos.setFont(fonteBotao);
        botaoListarDisp.setFont(fonteBotao);
        botaoConsultar.setFont(fonteBotao);

        botoes.setLayout(new GridLayout(2, 2, 20, 20));
        botoes.setBorder(BorderFactory.createEmptyBorder(60, 120, 80, 120));
        botoes.add(botaoCadastrar);
        botoes.add(botaoListarTodos);
        botoes.add(botaoListarDisp);
        botoes.add(botaoConsultar);

        add(titulo, BorderLayout.NORTH);
        add(botoes, BorderLayout.CENTER);

        botaoCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cadastrar();
            }
        });

        botaoListarTodos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listar(false);
            }
        });

        botaoListarDisp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listar(true);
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
            String cat = JOptionPane.showInputDialog(this, "Categoria (1 - Som, 2 - Iluminação, 3 - Projeção):");
            if (cat == null) return;

            int codigo = Integer.parseInt(JOptionPane.showInputDialog(this, "Código:"));
            if (cadastroEquipamentos.buscarPorCodigo(codigo) != null) {
                JOptionPane.showMessageDialog(this, "Código já cadastrado!");
                return;
            }

            String descricao = JOptionPane.showInputDialog(this, "Descrição:");
            double diaria = Double.parseDouble(JOptionPane.showInputDialog(this, "Valor da diária:"));

            Equipamento eq;
            if (cat.equals("1")) {
                int potencia = Integer.parseInt(JOptionPane.showInputDialog(this, "Potência em watts:"));
                int canais = Integer.parseInt(JOptionPane.showInputDialog(this, "Quantidade de canais:"));
                eq = new EquipamentoSom(codigo, descricao, diaria, true, potencia, canais);
            } else if (cat.equals("2")) {
                int potencia = Integer.parseInt(JOptionPane.showInputDialog(this, "Potência em watts:"));
                String tipoStr = JOptionPane.showInputDialog(this, "Tipo (LED, refletor ou laser):");
                eq = new EquipamentoIluminacao(codigo, descricao, diaria, true, potencia, TipoIluminacao.valueOf(tipoStr));
            } else if (cat.equals("3")) {
                int lumens = Integer.parseInt(JOptionPane.showInputDialog(this, "Luminosidade em lúmens:"));
                String resStr = JOptionPane.showInputDialog(this, "Resolução (HD, FULL_HD ou _4K):");
                eq = new EquipamentoProjecao(codigo, descricao, diaria, true, lumens, Resolucao.valueOf(resStr));
            } else {
                JOptionPane.showMessageDialog(this, "Categoria inválida.");
                return;
            }

            cadastroEquipamentos.cadastrarCliente(eq);
            listaEquipamentos.add(eq);
            JOptionPane.showMessageDialog(this, "Equipamento cadastrado com sucesso!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro nos dados digitados.");
        }
    }

    private void listar(boolean apenasDisponiveis) {
        String texto = "";
        for (int i = 0; i < listaEquipamentos.size(); i++) {
            Equipamento eq = listaEquipamentos.get(i);
            if (apenasDisponiveis && !eq.isDisponivel()) {
                continue;
            }
            texto += dadosEquipamento(eq) + "\n";
        }
        if (texto.equals("")) {
            texto = "Nenhum equipamento encontrado.";
        }
        JOptionPane.showMessageDialog(this, texto);
    }

    private void consultar() {
        try {
            String codStr = JOptionPane.showInputDialog(this, "Digite o código do equipamento:");
            if (codStr == null) return;
            Equipamento eq = cadastroEquipamentos.buscarPorCodigo(Integer.parseInt(codStr));

            if (eq == null) {
                JOptionPane.showMessageDialog(this, "Equipamento não encontrado.");
            } else {
                JOptionPane.showMessageDialog(this, dadosEquipamento(eq));
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um código válido.");
        }
    }

    private String dadosEquipamento(Equipamento eq) {
        String s = "Cód: " + eq.getCodigo() + " - " + eq.getDescricao()
                + " - R$ " + eq.getDiaria() + " - Disp: " + (eq.isDisponivel() ? "Sim" : "Não");

        if (eq instanceof EquipamentoSom) {
            EquipamentoSom som = (EquipamentoSom) eq;
            s += " (" + som.getPotenciaWatts() + "W, " + som.getQtdCanaisAudio() + " canais)";
        } else if (eq instanceof EquipamentoIluminacao) {
            EquipamentoIluminacao ilum = (EquipamentoIluminacao) eq;
            s += " (" + ilum.getTipo() + ", " + ilum.getPotenciaWatts() + "W)";
        } else if (eq instanceof EquipamentoProjecao) {
            EquipamentoProjecao proj = (EquipamentoProjecao) eq;
            s += " (" + proj.getResolucao() + ", " + proj.getLuminosidadeLumens() + " lúmens)";
        }
        return s;
    }
}