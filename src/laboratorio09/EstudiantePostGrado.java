package laboratorio09;

public class EstudiantePostGrado extends Estudiante {

    private String gradoAcademico;

    private static int contador = 0;

    public EstudiantePostGrado(String apellidos,
                               String nombres,
                               String semestreIngreso,
                               String gradoAcademico) {

        super("", apellidos, nombres, semestreIngreso);

        this.gradoAcademico = gradoAcademico;

        contador++;
        this.codigo = generarCodigo();
    }

    public String generarCodigo() {
        return String.format("EPOS%04d", contador);
    }

    @Override
    public double pagoParcialPension() {

        if (gradoAcademico.equalsIgnoreCase("Bachiller"))
            return 400;

        return 350;
    }

    @Override
    public double descuentos() {
        return 0;
    }

    // Método sobrecargado
    public String mostrar(boolean detalle) {

        return mostrar() +
                "\nGrado Académico: " + gradoAcademico +
                "\nPago Parcial: " + pagoParcialPension() +
                "\nDescuento: " + descuentos() +
                "\nPago Final: " + pagoFinalPension();
    }

    public String getGradoAcademico() {
        return gradoAcademico;
    }

    public void setGradoAcademico(String gradoAcademico) {
        this.gradoAcademico = gradoAcademico;
    }
}