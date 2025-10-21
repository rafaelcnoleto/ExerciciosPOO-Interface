package ex5;

public class ContaBancaria implements Autenticavel, Registravel {
    String senhaCorreta = "1234";

    @Override
    public boolean autenticar(String senha) {
        return senha.equals(senhaCorreta);
    }

    @Override
    public void registrar(String operacao) {
        System.out.println("Operação registrada: " + operacao);
    }
}
