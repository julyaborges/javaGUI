import java.awt.*;
import javax.swing.*;

public class exemplo{

    public static void main(String[] args){
        JFrame frame = new JFrame("Minha Interface");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Título no topo
        JLabel tituloNorth = new JLabel("Título Principal", JLabel.CENTER);
        tituloNorth.setFont(new Font("Serif", Font.BOLD, 24));
        mainPanel.add(tituloNorth, BorderLayout.NORTH);

        // Painel central com 2 linhas: cada uma com título + caixa de texto
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        centerPanel.add(new JLabel("Nome:"));
        centerPanel.add(new JTextField(10));
        centerPanel.add(new JLabel("Sobrenome:"));
        centerPanel.add(new JTextField(10));
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Botão na parte inferior
        JButton botao = new JButton("Enviar");
        botao.addActionListener(e -> JOptionPane.showMessageDialog(null, "Você clicou!"));
        mainPanel.add(botao, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}