import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.WindowConstants;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        JFrame janela = new JFrame();
        JLabel labelNome = new JLabel("Nome: ");
        JTextField name = new JTextField();
        JLabel labelAdress = new JLabel("Endereço: ");
        JTextField adress = new JTextField();
        JLabel labelHood = new JLabel("Bairro: ");
        JTextField hood = new JTextField();
        JLabel labelCity = new JLabel("Cidade: ");
        JTextField city = new JTextField();
        JLabel labelState = new JLabel("Estado: ");
        JTextField state = new JTextField();
        JLabel labelCEP = new JLabel("CEP: ");
        JTextField cep = new JTextField();
        JLabel labelPhone = new JLabel("Telefone: ");
        JTextField phone = new JTextField();
        JLabel labelEmail = new JLabel("E-mail: ");
        JTextField email = new JTextField();
        JLabel labelPosition = new JLabel("Cargo: ");
        JTextField position = new JTextField();
        JLabel labelContractDay = new JLabel("Data de contratação: ");
        JTextField contractDay = new JTextField();
        JLabel labelSalary = new JLabel("Salário: ");
        JTextField salary = new JTextField();
        JButton sendButton = new JButton();
        JButton change = new JButton("Alterar");
        JButton search = new JButton("Consultar");
        JButton delete = new JButton("Excluir");
        JButton clear = new JButton("Limpar");
        JOptionPane optionPane = new JOptionPane();
        janela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        janela.setTitle("Cadastro de funcionário");
        janela.setSize(1200,700 );

        sendButton.addActionListener(event -> {
            String writtenName = name.getText();
            JOptionPane.showMessageDialog(janela, "Funcionário " + writtenName + " inserido com sucesso");
        });
        change.addActionListener(event -> {
            String writtenName = name.getText();
            JOptionPane.showMessageDialog(janela, "Funcionário " + writtenName + " alterado com sucesso");
        });
        search.addActionListener(event -> {
            name.setText("Joao");
            adress.setText("Rua 666");
            hood.setText("Ramelao");
            city.setText("SeteAlem");
            state.setText("Sao Paulo");
            email.setText("Joao.gomes@gmail.com");
            position.setText("Analista de custos");
            contractDay.setText("20/08/1998");
            salary.setText("R$3000");
            cep.setText("43129475021");
            phone.setText("11 947205739");


        });
        delete.addActionListener(event -> {
            String writtenName = name.getText();
            JOptionPane.showMessageDialog(janela, "Funcionário " + writtenName + " deletado com sucesso");
        });
        clear.addActionListener(event -> {
            name.setText("");
            adress.setText("");
            hood.setText("");
            city.setText("");
            state.setText("");
            email.setText("");
            position.setText("");
            contractDay.setText("");
            salary.setText("");
            cep.setText("");
            phone.setText("");
        });
        name.setBounds(20, 40, 100, 20);
        labelNome.setBounds(20, 20, 50, 20);
        labelAdress.setBounds(20,60,200,20);
        adress.setBounds(20, 80, 200, 20);
        labelHood.setBounds(20,100,200,20);
        hood.setBounds(20, 120, 200, 20);
        labelCity.setBounds(20,140,200,20);
        city.setBounds(20, 160, 200, 20);
        labelState.setBounds(20,180,200,20);
        state.setBounds(20, 200, 200, 20);
        labelCEP.setBounds(20,220,200,20);
        cep.setBounds(20, 240, 200, 20);
        labelPhone.setBounds(20,260,200,20);
        phone.setBounds(20, 280, 200, 20);
        labelEmail.setBounds(20,300,200,20);
        email.setBounds(20, 320, 200, 20);
        labelPosition.setBounds(20,340,200,20);
        position.setBounds(20, 360, 200, 20);
        labelContractDay.setBounds(20,380,200,20);
        contractDay.setBounds(20, 400, 200, 20);
        labelSalary.setBounds(20,420,200,20);
        salary.setBounds(20, 440, 100, 20);
        change.setBounds(120, 460, 100, 20);
        search.setBounds(220, 460, 100, 20);
        delete.setBounds(320, 460, 100, 20);
        clear.setBounds(420, 460, 100, 20);



        sendButton.setBounds(20, 460, 100, 20);


        sendButton.setText("Incluir");


        janela.getContentPane().add(sendButton);
        janela.getContentPane().add(search);
        janela.getContentPane().add(clear);
        janela.getContentPane().add(delete);
        janela.getContentPane().add(change);
        janela.getContentPane().add(name);
        janela.getContentPane().add(labelNome);
        janela.getContentPane().add(labelCity);
        janela.getContentPane().add(labelEmail);
        janela.getContentPane().add(labelCEP);
        janela.getContentPane().add(labelHood);
        janela.getContentPane().add(labelContractDay);
        janela.getContentPane().add(labelPhone);
        janela.getContentPane().add(labelPosition);
        janela.getContentPane().add(labelAdress);
        janela.getContentPane().add(labelSalary);
        janela.getContentPane().add(labelState);
        janela.getContentPane().add(city);
        janela.getContentPane().add(email);
        janela.getContentPane().add(cep);
        janela.getContentPane().add(hood);
        janela.getContentPane().add(contractDay);
        janela.getContentPane().add(phone);
        janela.getContentPane().add(position);
        janela.getContentPane().add(adress);
        janela.getContentPane().add(salary);
        janela.getContentPane().add(state);

        janela.setLayout(null);
        janela.setVisible(true);




    }
}
