public class ProductFactory {
	public static Product handleCreateProduct(String type){
		if(type.equals("Physical")){
			return new PhysicalProduct();
		}
		if(type.equals("Digital")){
			return new DigitalProduct();
		}
		return null;
	}
}
