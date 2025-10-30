import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MetodosArchivos {

	String filePath;
	
	public MetodosArchivos(String filePath) {
		this.filePath = filePath;
	}
	
	public void creatFile() {
		File file = new File(filePath);
	
	try {
		if (file.createNewFile() == true) {
			System.out.println("Archivo creado correctamente");
		} else {
			System.out.println("No se pude craer el archivo");
		}
	} catch (IOException e) {
		System.out.println("Error al crear el archivo" + e.getMessage());
	}
}

	public void writeFile(Atributos[] atributitos) {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath,true))){
			for(int i = 0; i < atributitos.length;i++) {
				writer.write(atributitos[i].toString() + "\n");
			} 
			}catch (IOException e) {
				
				System.out.println("Error al escrbir en el archivo" + e.getMessage());
			}
		
	}
		
	
	public Atributos[] readFile() {
		int contador = 0;
		
		int cantidadDeRegistos = (int) countRegistros();
		
		Atributos[] atributo = new Atributos[1];
		try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
			
			String line = reader.readLine();
			
			while(line != null) {
				String[] valores = line.split("|");
				atributo[contador] = new Atributos(valores[0],valores[1], Integer.parseInt(valores[2]), valores[3], valores[4], LocalDateTime.parse(valores[5],DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
			
				line = reader.readLine();
			
			}
		} catch (IOException e) {
			System.out.println("Error al escrbir en el archivo" + e.getMessage());
		}
		return atributo;
		
		
	}
	
	public long countRegistros() {
		long cantidad=0 ;
		
		try {
			Files.lines(Paths.get(filePath)).count();
			
		}catch(IOException e) {
			System.out.println("Error al escrbir en el archivo" + e.getMessage());
		}
		return cantidad;
	}

}
