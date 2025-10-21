public class Main {
    public static void main(String[] args) {
        Funcionario[] listaDePagamento = new Funcionario[2];

        listaDePagamento[0] = new Gerente();
        listaDePagamento[1] = new Programador();

        for (Funcionario f : listaDePagamento) {
            System.out.println(f.calcularSalario());
        }
    }
}
