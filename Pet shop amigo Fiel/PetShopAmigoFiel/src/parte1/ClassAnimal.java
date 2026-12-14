package parte1;

public class ClassAnimal {
String nome;
String especie;
String raca;
int idade;
double peso;

public ClassAnimal(String nome, String especie, String raca, int idade, double peso) {
	this.nome = nome;
	this.especie = especie;
	this.raca = raca;
	this.idade = idade;
	this.peso = peso;
}
public void exibirDados() {
	System.out.println("Nome: "+ nome);
	System.out.println("Especie: "+ especie);
	System.out.println("Raca: "+ raca);
	System.out.println("Idade: "+ idade + " Anos");
	System.out.println("Peso: "+ peso + " Kg");
	
 }
	


}
