
import javax.swing.JOptionPane;

public class Procesos {

	Paciente miPaciente;
	final double COSTO_DIAS_HOSP = 100000;
	int totalPacientes = 0;

	public Procesos() {

		int condicion;

		do {

			crearPaciente();
			totalPacientes++;
			System.out.println("_______________");

			condicion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese 1 para continuar, 0 para salir"));

		} while (condicion == 1);

		imprimirReporte();

	}
	
	private void imprimirReporte() {
		System.out.println("\n------------------ REPORTE FINAL----------------------------------");
		System.out.println("Total de pacientes procesados: " + totalPacientes);
		System.out.println("----------------------------n");
	}

	private void crearPaciente() {

		miPaciente = new Paciente();
		miPaciente.setDocumento(JOptionPane.showInputDialog("Ingrese el documento"));
		miPaciente.setNombre(JOptionPane.showInputDialog("Ingrese el nombre"));
		miPaciente.setTelefono(JOptionPane.showInputDialog("Ingrese el telefono"));

		int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad"));

		miPaciente.setEdad(edad);

		imprimirDatosPaciente(miPaciente);

		calcularTotalTratamiento();

		System.out.println();
		imprimirDatosPaciente(miPaciente);

	}

	private void calcularTotalTratamiento() {

		String nombreTratamiento = JOptionPane.showInputDialog("Ingrese el nombre del tratamiento");
		double costoTratamiento = validarDatos("Costo tratamiento");
		int numDiasHosp = (int) validarDatos("Numero dias de hospital");
		double costoMedicamentos = validarDatos("Costo Medicamentos");

		double totalHospitalizacion = numDiasHosp * COSTO_DIAS_HOSP;

		double valorTotalCancelar = costoTratamiento + costoMedicamentos + totalHospitalizacion;

		System.out.println("\n========== DETALLES DEL TRATAMIENTO ==========");
		System.out.println("Nombre Tratamiento: " + nombreTratamiento);
		System.out.println("Costo Tratamiento: $" + costoTratamiento);
		System.out.println("Dias Hospitalizacion: " + numDiasHosp + " dias");
		System.out.println("Costo Hospitalizacion: $" + totalHospitalizacion);
		System.out.println("Costo Medicamentos: $" + costoMedicamentos);
		System.out.println("------");
		System.out.println("TOTAL A PAGAR: $" + valorTotalCancelar);
		System.out.println("=============================================\n");

		miPaciente.setCostoTotal(valorTotalCancelar);

	}

	private double validarDatos(String msj) {

		double valor;

		do {

			valor = Double.parseDouble(JOptionPane.showInputDialog(msj));
			if (valor < 0) {
				JOptionPane.showMessageDialog(null, "Dato negativo");
			}

		} while (valor < 0);

		return valor;

	}

	public void imprimirDatosPaciente(Paciente miPaciente) {
		System.out.println(miPaciente);
	}

}
