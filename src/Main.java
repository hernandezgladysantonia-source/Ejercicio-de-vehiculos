public class Main{
    public static void main(String [] args) {


        vehiculo Vehiculo = new vehiculo("RUHSO85YTI9", "Toyota", "Yaris", "negro", 1980);
        vehiculo Vehiculo1 = new vehiculo("YH7865UU", "Honda", "Navi", "Dorado",2010);
        vehiculo Vehiculo2 = new vehiculo("698XDAJA", "Audi", "Deportivo", "Amarillo", 3045);

        System.out.println("Vehiculo 1:");
        System.out.println("Placa: " + Vehiculo.getPlaca());
        System.out.println("Marca: " + Vehiculo.getMarca());
        System.out.println("Modelo: " + Vehiculo.getModelo());
        System.out.println("Color: " + Vehiculo.getColor());
        System.out.println("Año: " + Vehiculo.getYear());

        System.out.println("Vehiculo 2:");
        System.out.println("Placa: " + Vehiculo1.getPlaca());
        System.out.println("Marca: " + Vehiculo1.getMarca());
        System.out.println("Modelo: " + Vehiculo1.getModelo());
        System.out.println("Color: " + Vehiculo1.getColor());
        System.out.println("Año: " + Vehiculo1.getYear());

        System.out.println("Vehiculo 3:");
        System.out.println("Placa: " + Vehiculo2.getPlaca());
        System.out.println("Marca: " + Vehiculo2.getMarca());
        System.out.println("Modelo: " + Vehiculo2.getModelo());
        System.out.println("Color: " + Vehiculo2.getColor());
        System.out.println("Año: " + Vehiculo2.getYear());
    }
}