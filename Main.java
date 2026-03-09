//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Map<String, Producto> listaproductos = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    Tienda t = new Tienda(listaproductos);

    listaproductos.put("23tr45", new Producto("23tr45", "Coche", 50000, 4, true));
    listaproductos.put("65pñ54", new Producto("65pñ54", "Moto", 5000, 60, true));
    listaproductos.put("71jf98", new Producto("71jf98", "Avión", 500000, 2, true));
    listaproductos.put("67jh87", new Producto("67jh87", "Barco", 100000, 1, true));
    listaproductos.put("45gh67", new Producto("45gh67", "Patín", 200, 3000, true));

    int opcion = 0;

    while (opcion != 6){

        System.out.println("--MENÚ--");
        System.out.println("--Pulse el siguiente número dependiendo de lo que desee:");
        System.out.println("--1: Alta de producto");
        System.out.println("--2: Modificar stock");
        System.out.println("--3: Listado de productos disponibles");
        System.out.println("--4: Listado de productos sin stock");
        System.out.println("--5: Borrar producto");
        System.out.println("--6: Salir");

        opcion = sc.nextInt();

        switch (opcion){
            case 1:
                t.alta();
                break;
            case 2:
                t.modStock();
                break;
            case 3:
                t.disponibles();
                break;
            case 4:
                t.sinStock();
                break;
            case 5:
                t.borrar();
                break;
        }
    }
}
