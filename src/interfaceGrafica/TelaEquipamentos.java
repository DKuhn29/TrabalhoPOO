package interfaceGrafica;

import equipamento.*;
import excecao.CadastroDuplicadoException;
import excecao.EquipamentoNaoEncontradoException;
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
            if (cat == null || cat.equals("")) return;

            String codStr = JOptionPane.showInputDialog(this, "Código:");
            if (codStr == null || codStr.equals("")) return;
            int codigo = Integer.parseInt(codStr);

            try {
                cadastroEquipamentos.buscarPorCodigo(codigo);
                JOptionPane.showMessageDialog(this, "Código já cadastrado!");
                return;
            } catch (EquipamentoNaoEncontradoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }

            String descricao = JOptionPane.showInputDialog(this, "Descrição:");
            if (descricao == null || descricao.equals("")) return;

            String diariaStr = JOptionPane.showInputDialog(this, "Valor da diária:");
            if (diariaStr == null || diariaStr.equals("")) return;
            double diaria = Double.parseDouble(diariaStr);

            Equipamento eq;
            if (cat.equals("1")) {
                String potStr = JOptionPane.showInputDialog(this, "Potência em watts:");
                if (potStr == null || potStr.equals("")) return;
                int potencia = Integer.parseInt(potStr);

                String canaisStr = JOptionPane.showInputDialog(this, "Quantidade de canais:");
                if (canaisStr == null || canaisStr.equals("")) return;
                int canais = Integer.parseInt(canaisStr);

                eq = new EquipamentoSom(codigo, descricao, diaria, potencia, canais);
            } else if (cat.equals("2")) {
                String potStr = JOptionPane.showInputDialog(this, "Potência em watts:");
                if (potStr == null || potStr.equals("")) return;
                int potencia = Integer.parseInt(potStr);

                String tipoStr = JOptionPane.showInputDialog(this, "Tipo (LED, REFLETOR ou LASER):");
                if (tipoStr == null || tipoStr.equals("")) return;
                eq = new EquipamentoIluminacao(codigo, descricao, diaria, potencia,
                        TipoIluminacao.valueOf(tipoStr.toUpperCase()));
            } else if (cat.equals("3")) {
                String lumStr = JOptionPane.showInputDialog(this, "Luminosidade em lúmens:");
                if (lumStr == null || lumStr.equals("")) return;
                int lumens = Integer.parseInt(lumStr);

                String resStr = JOptionPane.showInputDialog(this, "Resolução (HD, FULL_HD ou QUATRO_K):");
                if (resStr == null || resStr.equals("")) return;
                eq = new EquipamentoProjecao(codigo, descricao, diaria, lumens,
                        Resolucao.valueOf(resStr.toUpperCase()));
            } else {
                JOptionPane.showMessageDialog(this, "Categoria inválida.");
                return;
            }

            cadastroEquipamentos.cadastrarEquipamento(eq);
            JOptionPane.showMessageDialog(this, "Equipamento cadastrado com sucesso!");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Erro nos dados digitados: " + ex.getMessage());
        } catch (CadastroDuplicadoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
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
            if (codStr == null || codStr.equals("")) return;
            Equipamento eq = cadastroEquipamentos.buscarPorCodigo(Integer.parseInt(codStr));

            JOptionPane.showMessageDialog(this, dadosEquipamento(eq));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um código válido.");
        } catch (EquipamentoNaoEncontradoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private String dadosEquipamento(Equipamento eq) {
        return "Cód: " + eq.getCodigo() + " - " + eq.getDescricao()
                + " - R$ " + eq.getDiaria()
                + " - Disp: " + (eq.isDisponivel() ? "Sim" : "Não")
                + " (" + eq.getCaracteristicas() + ")";
    }
}