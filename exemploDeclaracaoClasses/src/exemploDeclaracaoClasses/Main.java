package exemploDeclaracaoClasses;

public class Main {

	public static void main(String[] args) {
		Student s1 = new Student(1, "Pedro"); // instância (objeto) da classe Student
		
		System.out.println("O aluno " + s1.id + " se chama " + s1.nome);
	}

}
