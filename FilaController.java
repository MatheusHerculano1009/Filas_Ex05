package controller;

import model.Fila;

public class FilaController {
		
		public int NovaSenha(Fila fila, int cont1) {
			cont1++;
			fila.insert(cont1);
			return cont1;
		}
		
		public int  NovaPrioritarios(Fila filaPrioritarios, int cont2) {
			cont2++;
			filaPrioritarios.insert(cont2);
			return cont2;
		}
		
		public void ChamarAtendimento(Fila fila, Fila filaPrioritarios) throws Exception {
			try {
				for (int i = 1; i <= 3; i++) {
					if (!filaPrioritarios.isEmpty()) {
						filaPrioritarios.remove();
					} else {
						break;
					}
				}
				if (!fila.isEmpty()) {
					fila.remove();
				} else  {
					throw new Exception ("Fila normal esta vazia!");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		public void VerificarFilas(Fila fila, Fila filaPrioritarios) {
			try {
				fila.lista();
				System.out.print("\n");
				filaPrioritarios.lista();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}	
		
}


