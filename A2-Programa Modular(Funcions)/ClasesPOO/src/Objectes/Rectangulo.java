package Objectes;

public class Rectangulo {
    private int x1;
    private int y1; //punto inferior
    private int x2;
    private int y2; //punto superior

    public Rectangulo(int x1, int y1, int x2, int y2) {
//        this.x1 = x1;
//        this.y1 = y1;
//        //this.setX1(x1);
//        this.setX2(x2);
//        //this.setY1(y1);
//        this.setY2(y2);
        
        
        if ((x1 < x2) && (y1 < y2)) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
        } else {
            System.err.println("ERROR al instanciar Rectangulo: (" + x1 + "," + y1 + ")(" + x2 + "," + y2 + ") no es válido. (x1,y1) debe ser inferior izquierda y (x2,y2) superior derecha.");
        }
    }

    public int getX1() {
        return x1;
    }

    public void setX1(int x1) {
        if (x1 < this.x2) {
            this.x1 = x1;
        } else {
            System.err.println("ERROR en setX1(" + x1 + "): x1 debe ser menor que x2 (" + this.x2 + "). No se guarda el valor.");
        }
    }

    public int getY1() {
        return y1;
    }

    public void setY1(int y1) {
        if (y1 < this.y2) {
            this.y1 = y1;
        } else {
            System.err.println("ERROR en setY1(" + y1 + "): y1 debe ser menor que y2 (" + this.y2 + "). No se guarda el valor.");
        }
    }

    public int getX2() {
        return x2;
    }

    public void setX2(int x2) {
        if (x2 > this.x1) {
            this.x2 = x2;
        } else {
            System.err.println("ERROR en setX2(" + x2 + "): x2 debe ser mayor que x1 (" + this.x1 + "). No se guarda el valor.");
        }
    }

    public int getY2() {
        return y2;
    }

    public void setY2(int y2) {
        if (y2 > this.y1) {
            this.y2 = y2;
        } else {
            System.err.println("ERROR en setY2(" + y2 + "): y2 debe ser mayor que y1 (" + this.y1 + "). No se guarda el valor.");
        }
    }

    public int getPerimetro() {
        int ancho = x2 - x1;
        int alto = y2 - y1;
        return (ancho*2 + alto*2);
    }

    public int getArea() {
        int ancho = x2 - x1;
        int alto = y2 - y1;
        return ancho * alto;
    }

    public void imprimir() {
//        System.out.println("Rectángulo [(" + x1 + "," + y1 + ")(" + x2 + "," + y2 + ")]");
        System.out.println("Rectángulo [(" + x1 + "," + y1 + ")(" + x2 + "," + y2 + ")]"
                + " | Perímetro: " + this.getPerimetro()
                + " | Área: " + getArea());
    }

}