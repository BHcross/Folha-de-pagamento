
public class FuncionarioPadrao extends Funcionario {

    public FuncionarioPadrao(String nome, int matricula) {
        super(nome, matricula);
    }

    @Override
    public String getTipoFuncionario() {
        return "Funcionário padrão.";
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase();
    }


    @Override
    public String exibirDados() {
        return "Tipo: " + getTipoFuncionario() + "\n" + super.exibirDados()
                + "\nSalário total: " + calcularSalario();

    }
}
