import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Atributos {
	
	private String nombre;
	private String cedula;
	private int edad;
	private String correo;
	private String telefono;
	private LocalDateTime fechaHora;

	public Atributos(String nombre, String cedula, int edad, String correo, String telefono, LocalDateTime fechaHora) {
		// TODO Auto-generated constructor stub
		this.nombre=nombre;
		this.cedula=cedula;
		this.edad=edad;
		this.correo=correo;
		this.telefono=telefono;
		this.setFechaHora(LocalDateTime.now());
		
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public LocalDateTime getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(LocalDateTime fechaHora) {
		this.fechaHora = fechaHora;
	}
	
	public String toString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		return nombre+"|"+cedula+"|"+edad+"|"+correo+"|"+telefono+"|"+fechaHora.format(formatter);
	}

}
