package proyecto9corregido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibroService {	
	
	
	public boolean añadirUsuario(Map<String, Usuario> usuarios, String nombreUsuario, Usuario nuevoUsuario) {
		Usuario u = usuarios.get(nombreUsuario);
		
		if(u != null) {
			return false;
		}
		
		usuarios.put(nombreUsuario, nuevoUsuario);
		return true;
	}
	
	public void añadirLibro(List<Libro> libros, Libro libro) {
		libros.add(libro);
	}
	
	public Validaciones prestarLibro(Map<String, Usuario> usuarios, List<Libro> libros, String nombre, String titulo
			) {
		Usuario u = usuarios.get(nombre);
		
		if(u == null) {
			return Validaciones.USUARIO_NO_ENCONTRADO; 
		}
		
		for(Libro l: libros) {
			if(l.getTitulo().equalsIgnoreCase(titulo)) {
				if(l instanceof Prestable) {
					Prestable li = (Prestable) l;
					
					if(u.getLibrosPrestados().contains(l)) {
						return Validaciones.USUARIO_YA_TIENE_LIBRO;
					}
					
					if(li.prestar()) {	
						u.añadirLibro(l);
						return Validaciones.LIBRO_PRESTADO;
					} else {
						return Validaciones.LIBRO_NO_DISPONIBLE;
					}
				}
				return Validaciones.LIBRO_NO_PRESTABLE;
			}
			
		}
		return Validaciones.LIBRO_NO_ENCONTRADO;
	}
	
	public Validaciones devolverLibro(Map<String,Usuario> usuarios, List<Libro> libros, String nombre, String titulo) {
		Usuario u = usuarios.get(nombre);
		
		if(u == null) {
			return Validaciones.USUARIO_NO_ENCONTRADO;
		}
		
		for(Libro l: libros) {
			if(l.getTitulo().equalsIgnoreCase(titulo)) {
				if(l instanceof Prestable) {
					Prestable li = (Prestable) l;
					
					if(!u.getLibrosPrestados().contains(l)) {
						return Validaciones.USUARIO_NO_TIENE_LIBRO;
					}
					
					if(li.devolver()) {
						u.devolverLibro(l);
						return Validaciones.LIBRO_DEVUELTO;
					} else {
						return Validaciones.LIBRO_NO_DISPONIBLE;
					}
				}
				return Validaciones.LIBRO_NO_PRESTABLE;
			}
		}
		return Validaciones.LIBRO_NO_ENCONTRADO;
	}
	
	public List<Libro> mostrarLibrosUsuario(Map<String, Usuario>usuarios, String nombreUsuario) {
		Usuario u = usuarios.get(nombreUsuario);
		
		if(u == null) {
			return new ArrayList<>();
		}
		
		if(u.getLibrosPrestados().size() < 1) {
			return null;
		}
		
		return u.getLibrosPrestados();
		
	}
}
