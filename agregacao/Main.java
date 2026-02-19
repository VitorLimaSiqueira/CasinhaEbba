package agregacao;

public class Main {
    public static void main(String[] args) {
        Departamento mkt = new Departamento("Marketng");
        Funcionario f1 = new Funcionario("Vitor");
        Funcionario f2 = new Funcionario("cara legal");

        mkt.alocaFuncionario(f1);
        mkt.alocaFuncionario(f2);
    }
}
