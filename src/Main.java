public class Main {
    public static void main(String[] args) {

        IdadePessoa idadePessoa = new IdadePessoa();
        idadePessoa.setIdade(19);
        idadePessoa.verificarIdade();

        Produto produto = new Produto();
        produto.setPreco(87);
        produto.aplicarDesconto(20);
        System.out.println("Valor atual com desconto: " + produto.getPreco());

        Aluno aluno1 = new Aluno("Marcos",7,9,6.5);

        System.out.println("Aluno 1:");
        System.out.println("Nome: " + aluno1.getNome());
        System.out.println("Nota 1: " + aluno1.getNota1());
        System.out.println("Nota 2: " + aluno1.getNota2());
        System.out.println("Nota 3: " + aluno1.getNota3());
        System.out.println("Média: " + aluno1.calcularMedia());
        System.out.println();
    }
}