public class Aluno {
    String nome;
    int matricula;
    double notaAv1;
    double notaAv2;

    
    void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota AV1: " + notaAv1);
        System.out.println("Nota AV2: " + notaAv2);
    }

    
    double calcularMedia() {
        return (notaAv1 + notaAv2) / 2;
    }

    
    void verificarAprovacao() {
        double media = calcularMedia();
        if (media >= 7.0) {
            System.out.println(nome + " esta aprovado com média " + media);
        } else {
            System.out.println(nome + " esta reprovado com média " + media);
        }
    }
}
