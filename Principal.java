package view;

import model.Fila;
import javax.swing.JOptionPane;
import controller.FilaController;

public class Principal {

	public static void main(String[] args) {
		int cont1 = 1, cont2 = 500;
		FilaController m = new FilaController();
		Fila fila = new Fila();
		Fila filaPrioritarios = new Fila();
		fila.insert(cont1);
		filaPrioritarios.insert(cont2);
		int opcao = 0;
		while (opcao != 9) {
			opcao = Integer.parseInt(JOptionPane.showInputDialog("MENU PRINCIPAL\n\n Digite a opção desejada:\n\n 1 - Nova senha\n 2 - Nova senha (PRIORITÁRIOS)\n 3 - Chamar p/ o atendimento\n\n"));
			switch (opcao) {
				case 1: 
					cont1 = m.NovaSenha(fila, cont1);
					break;
				case 2:
					cont2 = m.NovaPrioritarios(filaPrioritarios, cont2);
					break;
				case 3:
					try {
						m.ChamarAtendimento(fila, filaPrioritarios);
						break;
					} catch (Exception e) {
						e.printStackTrace();
					}
				case 4:
					m.VerificarFilas(fila, filaPrioritarios);
					break;
				case 9: JOptionPane.showMessageDialog(null, "Encerrando...");
					break;
				default: JOptionPane.showMessageDialog(null, "Opção inválida!");
			}
		}

		

	}

}
