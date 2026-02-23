package contabancaria;

public class Agencia {
    public static void main (String[] args){
        ContaBancaria minhaconta = new ContaBancaria("Gustavoo", 500);
        System.out.println("O titular da conta é: " + minhaconta.getTitular() + " e o saldo final é: " + minhaconta.getSaldo());

        //corriginho nome
        minhaconta.setTitular("Gustavo Aprigio");
        //somando valor de 500$
        minhaconta.setSaldo(minhaconta.getSaldo() + 500);

        String titularConta = minhaconta.getTitular();
        double saldoFinal = minhaconta.getSaldo();

        System.out.println("O titular da conta é: " + titularConta + " e o saldo final é: " + saldoFinal);

        //abrindo outra conta bancária
        ContaBancaria contaMinhaMae = new ContaBancaria(" Maria");
        System.out.println("O titular da conta da minha mãe: " + contaMinhaMae.getTitular() + " e o saldo final é: " + contaMinhaMae.getSaldo());

    }
}
