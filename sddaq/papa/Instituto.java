
public class Instituto {
	 public static void main(String[] args) {
		 private String nombre;
		 private String direccion;
		 private String email;
		 private int nivel;
		 private String web;
		 private String tipo;
		 private int telefono;
		 
		 public Instituto() {
			 this.nombre = "sin nombre"
			 this.direccion = "pepe causa";
			 this.email = "instituto@gmail.com";
			 this.nivel = 2;
			 this.web = "Instituto.com";
			 this.tipo = "publico";
			 this.telefono = 5592873459182;
			 
			 }
		 
		 public Instituto(String nombre, String direccion, String email, int nivel, String web, String tipo, int telefono) {
			 
			 this.nombre = nombre;
			 this.direccion = direccion;
			 this.email = email;
			 this.nivel = nivel;
			 this.web = web;
			 this.tipo = tipo;
			 this.telefono = telefono;
		 }
		 
		 public String getNombre() {
			 return nombre;
		 }
		 public void setNombre() {
			 this.nombre = nombre;
		 }
		 public String getDireccion() {
			 return direccion;
		 }
		 public void setdireccion() {
			 this.direccion = direccion;
		 }
		 public String getEmail() {
			 return email;
		 }
		 public String setEmail() {
			 this.email = email;
		 }
		 }

}
