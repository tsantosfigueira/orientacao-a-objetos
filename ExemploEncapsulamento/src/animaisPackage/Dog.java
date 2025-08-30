package animaisPackage;

//Class Declaration
public class Dog {

	 // Atributos
	 private String name;
	 /* Modificador de acesso private torna o atributo 
		visível somente para a classe */
	 private String breed; 
	 private int age;
	 private String color;
	
	 // Construtor da classe
	 public Dog(String name, String breed, int age,
	            String color)
	 {
	     this.name = name;
	     this.breed = breed;
	     this.age = age;
	     this.color = color;
	 }
	
	 // Método get() para acesso externo ao atributo name
	 public String getName() { 
	   return name; 
	 }

	// Método get() para acesso externo ao atributo breed
	 public String getBreed() { 
	   return breed; 
	 }
	
	 // Métodos get() para acesso externo ao atributo age
	 public int getAge() { 
	   return age; 
	 }
	
	 // Métodos get() para acesso externo ao atributo color
	 public String getColor() { 
	   return color; 
	 }
	
	 /* Sobreescrevendo o método toString para definir como o
	  * objeto se comportará quando estiver sendo impresso
	  */
	 @Override public String toString()
	 {
	     return ("O nome é: " + this.getName()
	             + "\nRaça, idade, e cor são: "
	             + this.getBreed() + ", " + this.getAge()
	             + ", " + this.getColor());
	 }
}
