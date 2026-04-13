package proyecto9corregido;

public enum Validaciones {
	USUARIO_NO_ENCONTRADO("Usuario no encontrado"),
	LIBRO_NO_ENCONTRADO("Libro no encontrado"),
	LIBRO_NO_DISPONIBLE("Libro no disponible"),
	USUARIO_YA_TIENE_LIBRO("El usuario ya tiene este libro"),
	LIBRO_NO_PRESTABLE("Este libro no se puede prestar"),
	LIBRO_PRESTADO("Libro prestado correctamente"),
	LIBRO_DEVUELTO("Libro devuelto correctamente"),
	USUARIO_NO_TIENE_LIBRO("El usuario no tiene este libro");
	
	private String mensaje;
	
	Validaciones(String mensaje){
		this.mensaje = mensaje;
	}
	
	public String getMensaje() {
		return mensaje;
	}
}
