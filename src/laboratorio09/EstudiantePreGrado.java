package laboratorio09;

public class EstudiantePreGrado extends Estudiante {

    private String categoria;
    private double promedioPonderado;
    private String colegioProcedencia;

    private static int contador = 0;

    public EstudiantePreGrado(String apellidos,
                              String nombres,
                              String semestreIngreso,
                              String categoria,
                              double promedioPonderado,
                              String colegioProcedencia) {

        super("", apellidos, nombres, semestreIngreso);

        this.categoria = categoria;
        this.promedioPonderado = promedioPonderado;
        this.colegioProcedencia = colegioProcedencia;

        contador++;
        this.codigo = generarCodigo();
    }

    public String generarCodigo() {
        return String.format("EPRE%04d", contador);
    }

    @Override
    public double pagoParcialPension() {

        if (categoria.equalsIgnoreCase("A")) {

            if (colegioProcedencia.equalsIgnoreCase("Estatal"))
                return 320;
            else
                return 450;

        } else {

            if (colegioProcedencia.equalsIgnoreCase("Estatal"))
                return 300;
            else
                return 420;
        }
    }

    @Override
    public double descuentos() {

        if (promedioPonderado > 13)
            return pagoParcialPension() * 0.08;

        return 0;
    }

    // Método sobrecargado
    public String mostrar(boolean detalle) {

        return mostrar() +
                "\nCategoría: " + categoria +
                "\nPromedio Ponderado: " + promedioPonderado +
                "\nColegio de Procedencia: " + colegioProcedencia +
                "\nPago Parcial: " + pagoParcialPension() +
                "\nDescuento: " + descuentos() +
                "\nPago Final: " + pagoFinalPension();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPromedioPonderado() {
        return promedioPonderado;
    }

    public void setPromedioPonderado(double promedioPonderado) {
        this.promedioPonderado = promedioPonderado;
    }

    public String getColegioProcedencia() {
        return colegioProcedencia;
    }

    public void setColegioProcedencia(String colegioProcedencia) {
        this.colegioProcedencia = colegioProcedencia;
    }
}