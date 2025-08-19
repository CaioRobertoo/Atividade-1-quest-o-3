public class Projetoaluno {
    public static void main(String[] args) {
        

        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();

        
        aluno1.nome = "João";
        aluno1.matricula = 12345;
        aluno1.notaAv1 = 8.5;
        aluno1.notaAv2 = 7.0;

        
        aluno2.nome = "Maria";
        aluno2.matricula = 67890;
        aluno2.notaAv1 = 5.0;
        aluno2.notaAv2 = 6.0;

        
        System.out.println("informações do aluno 1:");
        aluno1.exibirInfo();

        System.out.println("informações do aluno 2:");
        aluno2.exibirInfo();

        
        aluno2.notaAv2 = 8.0;
        System.out.println("informações do aluno 2:");
        aluno2.exibirInfo();

        
        System.out.println();
        aluno1.verificarAprovacao();
        aluno2.verificarAprovacao();
    }
}
