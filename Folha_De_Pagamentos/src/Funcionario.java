public class Funcionario {

    protected int matricula;
    protected String nome;

    public static final double SALARIO_BASE = 2000.00;

    public Funcionario(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public double calcularSalario() {
        return SALARIO_BASE;
    }

    public double calcularExtra() {
        return 0;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário Base: R$ " + SALARIO_BASE);
        System.out.println("Extras: R$ " + calcularExtra());
        System.out.println("Salário Final: R$ " + calcularSalario());
        System.out.println("-------------------------");
    }
}