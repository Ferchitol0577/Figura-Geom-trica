package model;

public class Pentagono extends FiguraGeometrica {

    public Pentagono(double lado, double apotema) {

        super("Pentagono", lado, apotema);

        calcularArea();
        calcularPerimetro();
    }

    @Override
    public void calcularArea() {

        area = (calcularPerimetroAux() * dimension2) / 2;
    }

    @Override
    public void calcularPerimetro() {

        perimetro = dimension1 * 5;
    }

    private double calcularPerimetroAux() {

        return dimension1 * 5;
    }
}
