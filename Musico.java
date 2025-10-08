package dom_xml;


import java.util.ArrayList;

public class Musico {

	private String nombre;
	private int formacion;
	private String genero;
    private String forntman;
    private String Discografia;
    private String origen;
    private ArrayList<String> disco;
	
	public Musico(String nombre, int formacion, String genero, String forntman, String Discografia, String origen, ArrayList disco) {
		super();
		this.nombre = nombre;
		this.formacion = formacion;
		this.genero = genero;
        this.forntman = forntman;
        this.Discografia = Discografia;
        this.origen = origen;
        this.disco = disco;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getFormacion() {
		return formacion;
	}
	public void setFormacion(int formacion) {
		this.formacion = formacion;
	}
	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
    public String getForntman() {
        return forntman;
    }
    public void setForntman(String forntman) {
        this.forntman = forntman;
    }
    public String getDiscografia() {
        return Discografia;
    }
    public void setDiscografia(String Discografia) {
        this.Discografia = Discografia;
    }
    public String getOrigen() {
        return origen;
    }
    public void setOrigen(String origen) {
        this.origen = origen;
    }
	public ArrayList<String> getDisco() {
        return disco;
    }
    public void setDisco(ArrayList<String> disco) {
        this.disco = disco;
    }
	@Override
	public String toString() {
		return "El grupo se llama " + nombre + " formado en " + formacion + " y su estilo musical es " + genero + "forntman:  " + forntman;
	}
	
}