package principal;

import javax.swing.JOptionPane;
import model.Aluno;

public class Principal {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();

        aluno1.setNome(JOptionPane.showInputDialog("Digite o nome do aluno"));

        aluno1.setNota1(Double.parseDouble(
            JOptionPane.showInputDialog("Digite a nota 1")));
        aluno1.setNota2(Double.parseDouble(
            JOptionPane.showInputDialog("Digite a nota 2")));
        aluno1.setNota3(Double.parseDouble(
            JOptionPane.showInputDialog("Digite a nota 3")));

        JOptionPane.showMessageDialog(null,
            "Aluno: " + aluno1.getNome() +
            "\nMédia: " + aluno1.getMedia());
    }
}