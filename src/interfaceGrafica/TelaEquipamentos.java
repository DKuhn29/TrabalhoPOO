package interfaceGrafica;

import equipamento.*;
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
            if (cat == null) return;
            cat = cat.trim();

            String codStr = JOptionPane.showInputDialog(this, "Código:");
            if (codStr == null) return;
            int codigo = Integer.parseInt(codStr.trim());

            try {
                cadastroEquipamentos.buscarPorCodigo(codigo);
                JOptionPane.showMessageDialog(this, "Código já cadastrado!");
                return;
            } catch (EquipamentoNaoEncontradoException ex) {
                // código livre, segue o cadastro
            }

            String descricao = JOptionPane.showInputDialog(this, "Descrição:");
            if (descricao == null || descricao.trim().isEmpty()) return;

            String diariaStr = JOptionPane.showInputDialog(this, "Valor da diária:");
            if (diariaStr == null) return;
            double diaria = Double.parseDouble(diariaStr.trim());

            Equipamento eq;
            if (cat.equals("1")) {
                String potStr = JOptionPane.showInputDialog(this, "Potência em watts:");
                if (potStr == null) return;
                int potencia = Integer.parseInt(potStr.trim());

                String canaisStr = JOptionPane.showInputDialog(this, "Quantidade de canais:");
                if (canaisStr == null) return;
                int canais = Integer.parseInt(canaisStr.trim());

                eq = new EquipamentoSom(codigo, descricao.trim(), diaria, potencia, canais);
            } else if (cat.equals("2")) {
                String potStr = JOptionPane.showInputDialog(this, "Potência em watts:");
                if (potStr == null) return;
                int potencia = Integer.parseInt(potStr.trim());

                String tipoStr = JOptionPane.showInputDialog(this, "Tipo (LED, REFLETOR ou LASER):");
                if (tipoStr == null) return;
                eq = new EquipamentoIluminacao(codigo, descricao.trim(), diaria, potencia,
                        TipoIluminacao.valueOf(tipoStr.trim().toUpperCase()));
            } else if (cat.equals("3")) {
                String lumStr = JOptionPane.showInputDialog(this, "Luminosidade em lúmens:");
                if (lumStr == null) return;
                int lumens = Integer.parseInt(lumStr.trim());

                String resStr = JOptionPane.showInputDialog(this, "Resolução (HD, FULL_HD ou QUATRO_K):");
                if (resStr == null) return;
                eq = new EquipamentoProjecao(codigo, descricao.trim(), diaria, lumens,
                        Resolucao.valueOf(resStr.trim().toUpperCase()));
            } else {
                JOptionPane.showMessageDialog(this, "Categoria inválida.");
                return;
            }

            cadastroEquipamentos.cadastrarEquipamento(eq);
            listaEquipamentos.add(eq);
            JOptionPane.showMessageDialog(this, "Equipamento cadastrado com sucesso!");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Erro nos dados digitados: " + ex.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar equipamento.");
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
            Equipamento eq = cadastroEquipamentos.buscarPorCodigo(Integer.parseInt(codStr.trim()));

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