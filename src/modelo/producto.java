package modelo;

public class producto {

	private int id;
	private String cliente;
	private String producto;
	private String marca;
	private String color;
	private int cantidad;
	private double precioUnitario;
	private double precioTotal;
	
	
	public producto() {
		
	}
	
	public producto( int id, String cliente, String producto, int cantidad) {
		this.id = id;
		this.cliente = cliente;
		this.producto = producto;
		this.cantidad = cantidad;		
	}
	
	public producto(int id, String cliente, String producto, String referencia, String color, int cantidad,
			double precioUnitario, double precioTotal) {
		super();
		this.id = id;
		this.cliente = cliente;
		this.producto = producto;
		this.marca = referencia;
		this.color = color;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.precioTotal = precioTotal;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getCliente() {
		return cliente;
	}


	public void setCliente(String cliente) {
		this.cliente = cliente;
	}


	public String getProducto() {
		return producto;
	}


	public void setProducto(String producto) {
		this.producto = producto;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	public int getCantidad() {
		return cantidad;
	}


	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}


	public double getPrecioUnitario() {
		return precioUnitario;
	}


	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}


	public double getPrecioTotal() {
		return precioTotal;
	}


	public void setPrecioTotal(double precioTotal) {
		this.precioTotal = precioTotal;
	}
	
	
	
	
}
