class Empleado {

    private String nombre;
    private double salario;

    Empleado(String nombre, double salario){

        this.nombre = nombre;
        this.salario = salario;

    }

    double getSalario(){

        return this.salario;

    }

    double calcularSalario(){

        return this.salario * 12;

    }

    void mostrarDatos(){

        System.out.println("Nombre: " + this.nombre);
        System.out.println("Salario mensual: " + getSalario());
        System.out.println("Salario anual: " + calcularSalario());

    }

}

class Main {

    public static void main(String[] args){

        Empleado empleado1 = new Empleado("Anthony", 1500);

        empleado1.mostrarDatos();

    }

}