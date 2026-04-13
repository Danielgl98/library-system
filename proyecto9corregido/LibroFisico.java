package proyecto9corregido;

public class LibroFisico extends Libro implements Prestable{
	
	public LibroFisico(String titulo, String autor, EstadoLibro estado) {
		super(titulo, autor, estado);
	}
	
	public boolean prestar() {
		if(getEstado() == EstadoLibro.DISPONIBLE) {
			setEstado(EstadoLibro.PRESTADO);
			return true;
		}
		return false;
	}
	
	public boolean devolver() {
		if(getEstado() == EstadoLibro.PRESTADO) {
			setEstado(EstadoLibro.DISPONIBLE);
			return true;
		}
		return false;
	}
}
