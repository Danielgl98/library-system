package proyecto9corregido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LibroService ls = new LibroService();
		Map<String, Usuario> usuarios = new HashMap<>();
		List<Libro> libros = new ArrayList<>();
		
		ls.añadirLibro(libros, new LibroFisico ("Biblia", "Muchos autores", EstadoLibro.DISPONIBLE));
		ls.añadirLibro(libros, new LibroFisico ("La conjura de los necios", "Marc Anthony", EstadoLibro.DISPONIBLE));
		ls.añadirLibro(libros, new LibroFisico("Satanás", "Mario Mendoza", EstadoLibro.DISPONIBLE));
		

		ls.añadirUsuario(usuarios, "Daniel", new Usuario("Daniel"));
		
		Validaciones res1 = ls.prestarLibro(usuarios, libros, "Daniel", "Biblia");
		System.out.println(res1.getMensaje());
		
		
		Validaciones res2 = ls.prestarLibro(usuarios, libros, "Daniel", "Satanás");
		System.out.println(res2.getMensaje());
		
		
		//System.out.println(libros);
		//System.out.println(usuarios.get("Daniel").getLibrosPrestados());
		
		//System.out.println(usuarios.get("Daniel").getLibrosPrestados());
		//System.out.println(libros);
		
		System.out.println(ls.mostrarLibrosUsuario(usuarios, "Daniel"));
	}

}
