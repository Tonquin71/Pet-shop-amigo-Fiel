package parte1;

public class Cliente {

	String nome;
	String telefone;
	
	ClassAnimal[] animais = new ClassAnimal[20];
	int quantidadeAnimais = 0;
	
	public Cliente(String nome, String telefone) {
		this.nome = nome;
		this.telefone = telefone;
		}
	public void adicionarAnimal(ClassAnimal animal) {
		if (quantidadeAnimais < animais.length) {
			animais[quantidadeAnimais] = animal;
			quantidadeAnimais++;
			System.out.println("Animal vinculado ao cliente !");
		}
		else {
			System.out.println("Liminite de animais atingido");
		}
	}
	public void exibirAnimais() {
		if(quantidadeAnimais == 0) {
			System.out.println("Este cliente nao possui animais.");
		}
		else {
			for (int i = 0; i< quantidadeAnimais; i++) {
				System.out.println("\nAnimal" + (i + 1));
				animais[i].exibirDados();
			}
		}
	}
}
