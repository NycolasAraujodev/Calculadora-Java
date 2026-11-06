package ui;

import operacoes.Operacoes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

public class    CalculadoraGUI extends JFrame implements ActionListener {
    private final JTextField display;
    private final JLabel expressaoLabel;
    private double num1 = 0;
    private String operador = "";
    private boolean iniciarNovoNumero = true;
    private boolean temErro = false;

    private static final Color COR_FUNDO = new Color(32, 32, 32);
    private static final Color COR_DISPLAY = new Color(32, 32, 32);
    private static final Color COR_TEXTO_BRANCO = Color.WHITE;
    private static final Color COR_TEXTO_CINZA = new Color(170, 170, 170);
    private static final Color COR_NUMERO = new Color(50, 50, 50);
    private static final Color COR_OPERADOR = new Color(255, 149, 0);
    private static final Color COR_FUNCAO = new Color(165, 165, 165);
    private static final Color COR_FUNCAO_TEXTO = Color.BLACK;

    public CalculadoraGUI() {
        setTitle("Calculadora");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(COR_FUNDO);

        JPanel topo = new JPanel(new BorderLayout());
        topo.setBackground(COR_FUNDO);
        topo.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        expressaoLabel = new JLabel(" ");
        expressaoLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        expressaoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        expressaoLabel.setForeground(COR_TEXTO_CINZA);
        topo.add(expressaoLabel, BorderLayout.NORTH);

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Segoe UI", Font.BOLD, 56));
        display.setBackground(COR_DISPLAY);
        display.setForeground(COR_TEXTO_BRANCO);
        display.setBorder(BorderFactory.createEmptyBorder());
        topo.add(display, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridBagLayout());
        painelBotoes.setBackground(COR_FUNDO);
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(4, 4, 4, 4);

        String[][] botoes = {
            {"%", "CE", "C", "←"},
            {"7", "8", "9", "/"},
            {"4", "5", "6", "*"},
            {"1", "2", "3", "-"},
            {"±", "0", ".", "+"},
            {"=", "", "", ""}
        };

        for (int linha = 0; linha < botoes.length; linha++) {
            for (int coluna = 0; coluna < botoes[linha].length; coluna++) {
                String texto = botoes[linha][coluna];
                if (texto.isEmpty()) {
                    continue;
                }
                
                JButton botao = criarBotao(texto);
                gbc.gridx = coluna;
                gbc.gridy = linha;
                
                if (texto.equals("0")) {
                    gbc.gridwidth = 2;
                } else if (texto.equals("=") && linha == 5) {
                    gbc.gridwidth = 4;
                    botao.setBackground(COR_OPERADOR);
                    botao.setForeground(COR_TEXTO_BRANCO);
                } else {
                    gbc.gridwidth = 1;
                }
                
                if (!(texto.equals("0") && coluna == 1)) {
                    painelBotoes.add(botao, gbc);
                }
            }
        }

        add(painelBotoes, BorderLayout.CENTER);
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Segoe UI", Font.PLAIN, 26));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.addActionListener(this);
        botao.setPreferredSize(new Dimension(65, 65));
        botao.setOpaque(true);

        if (texto.equals("=")) {
            botao.setBackground(COR_OPERADOR);
            botao.setForeground(COR_TEXTO_BRANCO);
        } else if (texto.matches("[/*\\-+]")) {
            botao.setBackground(COR_OPERADOR);
            botao.setForeground(COR_TEXTO_BRANCO);
        } else if (texto.equals("%") || texto.equals("CE") || texto.equals("C") || texto.equals("←") || texto.equals("±")) {
            botao.setBackground(COR_FUNCAO);
            botao.setForeground(COR_FUNCAO_TEXTO);
        } else {
            botao.setBackground(COR_NUMERO);
            botao.setForeground(COR_TEXTO_BRANCO);
        }

        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (texto.equals("=") || texto.matches("[/*\\-+]")) {
                    botao.setBackground(new Color(255, 170, 50));
                } else if (texto.equals("%") || texto.equals("CE") || texto.equals("C") || texto.equals("←") || texto.equals("±")) {
                    botao.setBackground(new Color(190, 190, 190));
                } else {
                    botao.setBackground(new Color(70, 70, 70));
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (texto.equals("=") || texto.matches("[/*\\-+]")) {
                    botao.setBackground(COR_OPERADOR);
                } else if (texto.equals("%") || texto.equals("CE") || texto.equals("C") || texto.equals("←") || texto.equals("±")) {
                    botao.setBackground(COR_FUNCAO);
                } else {
                    botao.setBackground(COR_NUMERO);
                }
            }
        });

        return botao;
    }

    public void iniciar() {
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if (temErro && !comando.equals("C") && !comando.equals("CE")) {
            return;
        }

        if (comando.matches("[0-9]")) {
            if (iniciarNovoNumero || display.getText().equals("0") || display.getText().equals("Erro")) {
                display.setText(comando);
                iniciarNovoNumero = false;
                temErro = false;
            } else {
                display.setText(display.getText() + comando);
            }
        } else if (comando.equals(".")) {
            if (temErro) return;
            if (iniciarNovoNumero) {
                display.setText("0.");
                iniciarNovoNumero = false;
                temErro = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        } else if (comando.equals("CE")) {
            display.setText("0");
            iniciarNovoNumero = true;
            temErro = false;
            if (operador.isEmpty()) {
                num1 = 0;
                expressaoLabel.setText(" ");
            }
        } else if (comando.equals("C")) {
            display.setText("0");
            num1 = 0;
            operador = "";
            iniciarNovoNumero = true;
            temErro = false;
            expressaoLabel.setText(" ");
        } else if (comando.equals("←")) {
            if (temErro || iniciarNovoNumero) return;
            String texto = display.getText();
            if (texto.length() == 1) {
                display.setText("0");
                iniciarNovoNumero = true;
            } else {
                display.setText(texto.substring(0, texto.length() - 1));
            }
        } else if (comando.equals("±")) {
            if (temErro) return;
            try {
                double valor = Double.parseDouble(display.getText());
                valor = valor * -1;
                display.setText(formatarResultado(valor));
                iniciarNovoNumero = true;
            } catch (NumberFormatException ex) {
                mostrarErro();
            }
        } else if (comando.equals("%")) {
            if (temErro) return;
            try {
                double valor = Double.parseDouble(display.getText());
                valor = valor / 100;
                display.setText(formatarResultado(valor));
                iniciarNovoNumero = true;
            } catch (NumberFormatException ex) {
                mostrarErro();
            }
        } else if (comando.matches("[/*\\-+]")) {
            if (temErro) return;
            try {
                if (!operador.isEmpty() && !iniciarNovoNumero) {
                    calcular();
                    if (temErro) return;
                }
                num1 = Double.parseDouble(display.getText());
                operador = comando;
                expressaoLabel.setText(formatarResultado(num1) + " " + getOperadorSimbolo(comando));
                iniciarNovoNumero = true;
            } catch (NumberFormatException ex) {
                mostrarErro();
            }
        } else if (comando.equals("=")) {
            if (temErro || operador.isEmpty()) return;
            calcular();
        }
    }

    private void calcular() {
        try {
            double num2 = Double.parseDouble(display.getText());
            double resultado = 0;

            switch (operador) {
                case "+" -> resultado = Operacoes.somar(num1, num2);
                case "-" -> resultado = Operacoes.subtrair(num1, num2);
                case "*" -> resultado = Operacoes.multiplicar(num1, num2);
                case "/" -> {
                    resultado = Operacoes.dividir(num1, num2);
                    if (Double.isNaN(resultado)) {
                        mostrarErro();
                        return;
                    }
                }
            }

            if (Double.isNaN(resultado) || Double.isInfinite(resultado)) {
                mostrarErro();
                return;
            }

            expressaoLabel.setText(formatarResultado(num1) + " " + getOperadorSimbolo(operador) + " " + formatarResultado(num2) + " =");
            display.setText(formatarResultado(resultado));
            num1 = resultado;
            operador = "";
            iniciarNovoNumero = true;
        } catch (NumberFormatException ex) {
            mostrarErro();
        }
    }

    private void mostrarErro() {
        display.setText("Erro");
        expressaoLabel.setText("Operação inválida");
        operador = "";
        iniciarNovoNumero = true;
        temErro = true;
    }

    private String getOperadorSimbolo(String op) {
        return switch (op) {
            case "*" -> "×";
            case "/" -> "÷";
            default -> op;
        };
    }

    private String formatarResultado(double resultado) {
        if (Double.isNaN(resultado) || Double.isInfinite(resultado)) {
            return "Erro";
        }

        if (resultado == (long) resultado && Math.abs(resultado) < Long.MAX_VALUE) {
            return String.valueOf((long) resultado);
        }

        DecimalFormat df = new DecimalFormat("0.##########");
        String formatado = df.format(resultado);
        
        if (formatado.contains("E") || formatado.contains("e")) {
            if (Math.abs(resultado) < 1e-10 || Math.abs(resultado) > 1e10) {
                return "Erro";
            }
        }
        
        if (formatado.length() > 12) {
            df = new DecimalFormat("0.#####");
            formatado = df.format(resultado);
        }
        
        return formatado;
    }
}
