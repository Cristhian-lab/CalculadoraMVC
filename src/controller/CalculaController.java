package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Calculo;
import view.CalculaView;

public class CalculaController {

    private Calculo model;
    private CalculaView view;

    public CalculaController(Calculo model, CalculaView view) {
        this.model = model;
        this.view = view;

        this.view.getBotaoSomar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double num1 = Double.parseDouble(view.getCampoValor1().getText());
                double num2 = Double.parseDouble(view.getCampoValor2().getText());
                exibirResultado(model.somar(num1, num2));
            }
        });

        this.view.getBotaoSub().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double num1 = Double.parseDouble(view.getCampoValor1().getText());
                double num2 = Double.parseDouble(view.getCampoValor2().getText());
                exibirResultado(model.subtrair(num1, num2));
            }
        });

        this.view.getBotaoMulti().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double num1 = Double.parseDouble(view.getCampoValor1().getText());
                double num2 = Double.parseDouble(view.getCampoValor2().getText());
                exibirResultado(model.multiplicar(num1, num2));
            }
        });

        this.view.getBotaoDiv().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double num1 = Double.parseDouble(view.getCampoValor1().getText());
                double num2 = Double.parseDouble(view.getCampoValor2().getText());
                exibirResultado(model.dividir(num1, num2));
            }
        });
    }

    private void exibirResultado(double resultado) {
        view.getLabelResultado().setText("Resultado: " + resultado);
    }
}
