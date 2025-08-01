import java.awt.*;
import javax.swing.*;


public class primeiroApp{

    public static void main(String[] args){
        System.out.println("Olá mundo GUI");
    
        JFrame frame = new JFrame("Minha Primeira Janela");
        frame.setSize(400, 300);        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(Color.pink);
        panel.setLayout(new BorderLayout());

        JButton button = new JButton("Clique em mim!!");
        button.setBackground(Color.WHITE);
        button.setForeground(Color.red);
        button.setPreferredSize(new Dimension(150, 50));
        button.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel label = new JLabel("Digite o seu nome!!");
        label.setFont(new Font("Serif", Font.BOLD, 36));
        
        JTextField textField = new JTextField(10);
        textField.setFont(new Font("Serif", Font.BOLD, 36));
        
        //Adicionar um Listener no click do botão
        button.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, label.getText(), "Titulo", 2);
        });
        
        JTextArea textArea = new JTextArea("Hoje está sendo frio e ensolarado");
        JTextArea textArea1 = new JTextArea("Hoje está sendo frio e ensolarado");

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        formPanel.add(label);
        formPanel.add(textField);

        //panel.add(label, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(button, BorderLayout.SOUTH);
        panel.add(textArea, BorderLayout.EAST);
        panel.add(textArea1, BorderLayout.WEST);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        //JOptionPane.showMessageDialog(null, "Mensagem", "Titulo", 0);

    }
}