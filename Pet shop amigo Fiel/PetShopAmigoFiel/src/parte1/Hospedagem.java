
package parte1;

public class Hospedagem {

    String nomeAnimal;
    String nomeCliente;
    int idade;
    int dias;
    String dataInicio;
    int espaco;

    public Hospedagem(String nomeAnimal, String nomeCliente, int idade,
            int dias, String dataInicio) {

        this.nomeAnimal = nomeAnimal;
        this.nomeCliente = nomeCliente;
        this.idade = idade;
        this.dias = dias;
        this.dataInicio = dataInicio;

        if (idade <= 10) {
            this.espaco = 1;
        } else if (idade <= 20) {
            this.espaco = 2;
        } else {
            this.espaco = 3;
        }
    }

    public void exibirDados() {
        System.out.println("Animal: " + nomeAnimal);
        System.out.println("Cliente: " + nomeCliente);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Dias hospedado: " + dias);
        System.out.println("Inicio da hospedagem: " + dataInicio);
        System.out.println("Espaco: " + espaco);
        System.out.println("--------------------------");
    }
}

