package parte1;

public class servico {
	
	String nomeAnimal;
	String tipoServico;
	String data;
	double valor;
	
	String status;
	
public servico(String nomeAnimal, String tipoServico, String data, double valor) {
	this.nomeAnimal= nomeAnimal;
	this.tipoServico = tipoServico;
	this.data = data;
	this.valor = valor;
	this.status = "Agendado";
	
}
public void exibirDados() {
	System.out.println("Animal: "+ nomeAnimal);
	System.out.println("Servico: "+ tipoServico);
	System.out.println("Data: "+ data);
	System.out.println("Valor: R$" + valor);
	System.out.println("Status: "+ status);
	
}
}
