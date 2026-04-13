package proyecto9corregido;

public abstract class Libro {
	public Libro(String titulo, String autor, EstadoLibro estado){
		this.titulo = titulo;
		this.autor = autor;
		this.estado = estado;
	}
	
	private final String titulo;
	private final String autor;
	private EstadoLibro estado;
	
	public EstadoLibro getEstado() {
		return estado;
	}
	public void setEstado(EstadoLibro estado) {
		this.estado = estado;
	}
	public String getTitulo() {
		return titulo;
	}
	public String getAutor() {
		return autor;
	}
	
	public String toString() {
		return "Titulo: " + titulo +
				", Aautor: " + autor +
				", Estado: " + estado;
	}
}
