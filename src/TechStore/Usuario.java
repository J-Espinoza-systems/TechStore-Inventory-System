package TechStore;

public class Usuario {
    private static int contadorId;
    private int id;
    private String username;
    private String password;
    private String rol;

    public Usuario(String username, String password, String rol){
        this.id=++contadorId;
        this.username=username;
        this.password=password;
        this.rol=rol;
    }

    public int getId() {
        return this.id;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return this.rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return String.format("""
                ---Usuario---
                ID: %d
                Usuario: %s
                Rol: %s
                """, this.id,this.username,this.rol);
    }
}
