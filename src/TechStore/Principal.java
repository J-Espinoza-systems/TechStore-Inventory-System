package TechStore;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
       var s= new Scanner(System.in);
       GestionTienda tienda= new GestionTienda();
       //AGREGANDO PRODUCTOS
       Producto producto1= new Producto("Teclado","Perifericos",200.50,20);
       Producto producto2= new Producto("Mouse","Perifericos",20.50,10);
       Producto producto3= new Producto("Case Antryx 720","Cases",365.50,6);
       Producto producto4= new Producto("4060 RTX EAGLE WHITE","Graficas",1499.50,8);
       //LLENANDO LISTA PRODUCTOS
        tienda.AgregarPoducto(producto1);
        tienda.AgregarPoducto(producto2);
        tienda.AgregarPoducto(producto3);
        tienda.AgregarPoducto(producto4);
        //Creando Usuarios
        Usuario usuario1= new Usuario("admin","1223","Admin");
        //LLENANDO LISTA USUARIOS
        tienda.AgregarUsuario(usuario1);

        //INICIANDO LOGIN
        System.out.println("\n****INICIANDO APLICACCION****\n");
        boolean identificado= false;


        while (identificado==false){
            System.out.println("Ingresar nombre usuario:");
            var usuario= s.nextLine();
            System.out.println("Ingresar contraseña");
            String contraseña=s.nextLine();

                if (tienda.login(usuario,contraseña)){
                    identificado=true;
                    System.out.println("Bienvenido a Gestion Tienda!!");
                    int opcion;
                    do {
                        System.out.printf("""
                                ////////////////////////////
                                Elije una Opcion:
                                1-Ver Inventario.
                                2-Realizar Venta.
                                3-Buscar Producto.
                                4-Eliminar Producto.
                                5-Ver Usuarios.
                                6-Buscar Usuario.
                                7-Eliminar Usuario.
                                8-Salir.
                                ////////////////////////////
                                """);
                         opcion = Integer.parseInt(s.nextLine());

                         switch (opcion){
                             case 1-> tienda.mostrarProductos();
                             case 2-> {
                                 System.out.println("ingresa id producto: ");
                                 int idproducto= Integer.parseInt(s.nextLine());
                                 System.out.println("ingresa cantidad a vender: ");
                                 int cantidad= Integer.parseInt(s.nextLine());
                                 tienda.realizarVenta(idproducto,cantidad);
                             }
                             case 3 -> {
                                 System.out.println("Ingresar id Producto a buscar: ");
                                 int buscarP= Integer.parseInt(s.nextLine());
                                 tienda.buscarProducto(buscarP);
                             }
                             case 4 ->{
                                 System.out.println("Ingresar id Producto a eliminar: ");
                                 int eliminarP= Integer.parseInt(s.nextLine());
                                 tienda.eliminarProducto(eliminarP);
                             }
                             case 5 -> tienda.mostrarUsuario();
                             case 6 -> {
                                 System.out.println("Ingresar ID usuario: ");
                                 int idUsuario= Integer.parseInt(s.nextLine());
                                 tienda.buscarUsuario(idUsuario);
                             }
                             case 7 ->{
                                 System.out.println("Ingrese ID de usuario a Eliminar: ");
                                 int idUsuario= Integer.parseInt(s.nextLine());
                                 tienda.eliminarUsuario(idUsuario);
                             }
                             case 8 -> System.out.println("Saliendo del sistema!!");
                         }
                    }while (opcion !=8);


                }else {
                    System.out.println("Usuario o contraseña incorrectos!!");

                }

        }



    }
}
