public class DigitalProduct extends Product {
	private double size;

	public DigitalProduct() {
	}

	public DigitalProduct(String id, String name, double price, double weight) {
		super(id, name, price);
		this.size = weight;
	}

	public double getWeight() {
		return size;
	}

	public void setWeight(double weight) {
		this.size = weight;
	}
	@Override
	public String toString() {
		return "ID: "+ this.getId()+ "| Name: "
				       + this.getName()+ "| Price: "
				       + this.getPrice() +"| Type: DigitalProduct | Size: "
				       + this.getWeight() + " MB";
	}
}