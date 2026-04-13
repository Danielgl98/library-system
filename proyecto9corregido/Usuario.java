package proyecto9corregido;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
	public Usuario(String nombre) {
		this.nombre = nombre;
		librosPrestados = new ArrayList<>();
	}
	
	private final String nombre;
	private List<Libro> librosPrestados;
	
	
	
	public List<Libro> getLibrosPrestados() {
		return librosPrestados;
	}


	//Posible cambio
	public void añadirLibro(Libro libro) {
		librosPrestados.add(libro);
	}

	public void devolverLibro(Libro libro) {
		librosPrestados.remove(libro);
	}


	public String getNombre() {
		return nombre;
	}



	@Override
	public String toString() {
		return "Nombre: " + nombre;
	}
}
