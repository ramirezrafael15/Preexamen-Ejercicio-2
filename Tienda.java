import java.util.*;

public class Tienda {
    Map<String, Producto> listaproductos = new HashMap<>();

    Scanner sc = new Scanner(System.in);

    public Tienda(Map<String, Producto> listaproductos) {
        this.listaproductos = listaproductos;
    }

    public void alta(){
        System.out.println("Para dar de alta el nuevo producto introduce su código: ");
        String codigo = sc.nextLine();
        for (Producto p : listaproductos.values()){
            if (codigo.equalsIgnoreCase(p.getCodigo())){
                System.out.println("Ese producto ya está dado de alta");
                return;
            }
        }
        System.out.println("Introduce el nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Introduce el precio: ");
        double precio = sc.nextDouble();

        System.out.println("Introduce el stock: ");
        int stock = sc.nextInt();

        System.out.println("Introduce si está disponible: ");
        boolean disponible = sc.nextBoolean();
        sc.nextLine();

        listaproductos.put(codigo, new Producto(codigo, nombre, precio, stock, disponible));
    }

    public void modStock(){
        
    }

//    public void modStock() {
//
//        System.out.println("Introduce el código del producto para modificar su stock: ");
//        String codigo = sc.nextLine();
//
//        Producto p = listaproductos.get(codigo);
//        if (p != null) {
//            System.out.println("Introduce el nuevo stock: ");
//            int stock = sc.nextInt();
//            sc.nextLine();
//
//            p.setStock(stock);
//            System.out.println("Stock actualizado correctamente");
//        } else {
//            System.out.println("Producto no encontrado");
//        }
//    }

    public void disponibles(){
        System.out.println("Los productos disponibles son: ");

        ArrayList<Producto> disponibles = new ArrayList<>();
        for (Producto p : listaproductos.values()){
            if (p.disponible == true){
                disponibles.add(p);
            }
        }
        Collections.sort(disponibles, (a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
        for (Producto p : disponibles){
            System.out.println(p);
        }
    }

    public void sinStock(){
        ArrayList<Producto> stock = new ArrayList<>();

        for (Producto p : listaproductos.values()){
            if (p.stock == 0){
                stock.add(p);
            }
        }

        for (Producto p : stock){
            System.out.println("Los productos sin stock son: " + p);
        }
    }

    public void borrar(){
        System.out.println("Introduce el código del producto que quieres borrar: ");
        String codigo = sc.nextLine();

        if (listaproductos.containsKey(codigo)){
            listaproductos.remove(codigo);
            System.out.println("El producto ha sido eliminado correctamente");
        }else {
            System.out.println("El producto no existe");
        }
    }
}
