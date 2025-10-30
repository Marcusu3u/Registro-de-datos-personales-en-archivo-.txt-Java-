
public class Main {
	

	public static void main(String[] args) {
		MetodosArchivos personaArchivo = new  MetodosArchivos("personas.txt");

		Metodos metoditos = new Metodos ();
		Atributos persona = metoditos.registrarPersona();
		
		System.out.println("Registro guardado en personas.txt");
		
		Atributos [] atriarreglo = {persona};
		personaArchivo.creatFile();
		personaArchivo.writeFile(atriarreglo);
	}

}
