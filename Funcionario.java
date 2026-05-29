
public abstract class Funcionario {

    private String nome;
    private int matricula;
    private static final double SALARIO_BASE = 2000;

    public Funcionario(String nome, int matricula) {
        this.nome = nome.trim();
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public double getSalarioBase() {
        return SALARIO_BASE;
    }

    public abstract String getTipoFuncionario();

    public void setNome(String nome) {
        this.nome = nome.trim();
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public abstract double calcularSalario();

    public String exibirDados() {
        return "Nome: " + nome
                + "\nMatrícula: " + matricula
                + "\nSalário fixo: " + getSalarioBase();

    }
}
