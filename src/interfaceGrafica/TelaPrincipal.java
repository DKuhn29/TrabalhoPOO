package interfaceGrafica;
import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame{
    JLabel titulo = new JLabel("Sistema de Locação");


    JPanel botoes = new JPanel();
    JButton botaoGE = new JButton("Gerenciar Equipamentos");
    JButton botaoGC = new JButton("Gerenciar Clientes");
    JButton botaoLD = new JButton("Locações e Devoluções");
    JButton botaoRC = new JButton("Relário e Consultas");

    public TelaPrincipal(){
        setSize(1000,700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Font fonteTitulo = new Font("Arial", Font.BOLD, 30);
        titulo.setFont(fonteTitulo);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        Font fonteBotao = new Font("Arial", Font.BOLD, 16);
        botaoGE.setFont(fonteBotao);
        botaoGC.setFont(fonteBotao);
        botaoLD.setFont(fonteBotao);
        botaoRC.setFont(fonteBotao);

        botoes.setLayout(new GridLayout(2, 2, 25, 25));
        botoes.setBorder(BorderFactory.createEmptyBorder(80, 180, 100, 180));
        botoes.add(botaoGE);
        botoes.add(botaoGC);
        botoes.add(botaoLD);
        botoes.add(botaoRC);

        add(titulo, BorderLayout.NORTH);
        add(botoes, BorderLayout.CENTER);

        setVisible(true);

    }

    public static void main (String[] args){
        new TelaPrincipal();
    }

}