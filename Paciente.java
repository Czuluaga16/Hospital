
public class Paciente {
	
	private String documento;
	private String nombre;
	private String telefono;
	private int edad;
	private double costoTotal;
	
	public Paciente() {
		
	}

	
	public Paciente(String documento, String nombre, String telefono, int edad, double costoTotal) {
		this.documento = documento;
		this.nombre = nombre;
		this.telefono = telefono;
		this.edad = edad;
		this.costoTotal = costoTotal;
	}




	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public double getCostoTotal() {
		return costoTotal;
	}
	public void setCostoTotal(double costoTotal) {
		this.costoTotal = costoTotal;
	}


	@Override
	public String toString() {
		return "documento=" + documento + ", nombre=" + nombre + "\ntelefono=" + telefono + ", edad=" + edad
				+ "\ncostoTotal=" + costoTotal + "\n";
	}
	
	public void imprimirDatos() {
		System.out.println("Los datos del paciente son");
	}
	

}
