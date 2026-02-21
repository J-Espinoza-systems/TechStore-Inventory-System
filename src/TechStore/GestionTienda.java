package TechStore;

import java.util.ArrayList;

public class GestionTienda {
    private ArrayList<Producto>listaproducto;
    private ArrayList<Usuario>listausuario;
    private Usuario usuarioIdentificado;

    public GestionTienda(){
        this.listaproducto= new ArrayList<>();
        this.listausuario= new ArrayList<>();
        this.usuarioIdentificado= null;
    }

    public void AgregarUsuario(Usuario u){
               this.listausuario.add(u);
               System.out.println("Usuario "+u.getUsername() +" agregado con exito");
    }
    public void AgregarPoducto(Producto p){
        this.listaproducto.add(p);
        System.out.println("Producto "+p.getNombre()+" Agregado Exitosamente.");
    }

    public Boolean login(String usuarioN, String passwordN){
        for (Usuario u: listausuario){
            if (u.getUsername().equals(usuarioN) && u.getPassword().equals(passwordN)){
                usuarioIdentificado= u;
                System.out.println("Logeado exitosamente!!!");
                return true;
            }
        }if (usuarioIdentificado == null){
            System.out.println("Usuario o contraseña Incorrectos!!");
        }
        return false;
    }
    public  void  mostrarUsuario(){
        System.out.println("\n========== USUARIOS TECHSTORE ==========");
        for (Usuario u: listausuario){
            System.out.println(u.toString());
        }
        System.out.println("\n==========================================");
    }
    public void mostrarProductos(){
        System.out.println("\n========== INVENTARIO TECHSTORE ==========");
        for (Producto p: listaproducto){

            System.out.println(p.toString());
        }
        System.out.println("\n==========================================");
    }
    public void buscarProducto(int idProducto){
        if (usuarioIdentificado==null){
            System.out.println("No se puede buscar producto(Usuario no logeado)");
            return;
        }
        for (Producto p: listaproducto){
            if (idProducto==p.getId()){
                System.out.println("Producto "+p.getNombre() +" encontrado");
                System.out.println(p);
                return;
            }

        }
            System.out.println("Producto no encontrado");

    }

    public void buscarUsuario(int idUsuario){
        if (usuarioIdentificado==null){
            System.out.println("No se puede buscar Usuario(Usuario no logeado)");
            return;
        }
        for (Usuario u: listausuario){
            if (idUsuario==u.getId()){
                System.out.println("Usuario "+u.getUsername() +" encontrado");
                System.out.println(u);
                return;
            }
        }
            System.out.println("Usuario no encontrado");
    }

    public void eliminarUsuario(int idUsuario){
        if (usuarioIdentificado==null){
            System.out.println("No se puede eliminar el usuario si usted no esta registrado");
            return;
        }
        Usuario aEliminar=null;
        for (Usuario u: listausuario){
            if (u.getId()==idUsuario){
                aEliminar=u;
                break;
            }
        }
        if (aEliminar!= null){
            listausuario.remove(aEliminar);
            System.out.println("Usuario "+aEliminar.getUsername()+" eliminado");
        }else {
            System.out.println("Usuario no encontrado");
        }
    }

    public void eliminarProducto(int idProducto){
        if (usuarioIdentificado==null){
            System.out.println("No puede eliminar ningun Producto (Usuario no logeado)");
            return;
        }
        Producto aEliminar=null;
        for (Producto p:listaproducto){
            if (idProducto==p.getId()){
                aEliminar=p;
                break;
            }

        }if (aEliminar!=null){
            listaproducto.remove(aEliminar);
            System.out.println("Producto"+aEliminar.getNombre()+" eliminado");
        }else {
            System.out.println("Producto no se pudo eliminar (No se encontro)");
        }
    }

    public void realizarVenta(int idProducto,int cantidad){
        if (usuarioIdentificado==null){
            System.out.println("Usuario no logeado");
            return;
        }
        boolean productoExiste=false;

            for (Producto p: listaproducto) {
                if (p.getId() == idProducto) {
                    productoExiste = true;
                    if (p.getStock() >= cantidad) {
                        var total = p.getPrecio() * cantidad;
                        p.setStock(p.getStock()-cantidad);
                        System.out.println("Venta total: S/" + total + "\nStock Actualizado: " + p.getStock());

                    } else {
                        System.out.println("Cantidad Insuficiente(Stock de " + p.getNombre() + " disponible:" + p.getStock() + ".)");
                    }
                    return;
                }
            }
                if (!productoExiste){
                    System.out.println("El Id "+idProducto +" de producto no encontrado!!");

                }


    }
}
