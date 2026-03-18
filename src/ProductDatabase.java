import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
	private static  List<Product> products=new ArrayList<Product>();
	public void addProduct(Product p){
		if(products.contains(p)){
			return;
		} else if(p.getName().isEmpty()){
			return;
		} else if(p.getPrice()<=0){
			return;
		}
		for(Product p1:products){
			if(p1.getId().equals(p.getId())){
				return;
			}
		}
		products.add(p);
		System.out.println("Added product "+p.getName()+" with price "+p.getPrice());
	}
	public void updateProduct(Product p, String id){
		for(Product p1:products){
			if(p1.getId().equals(id)){
				p1=p;
				System.out.println(p1.getName()+" "+p.getPrice()+" has been updated ");
				break;
			}
		}
	}
	public void deleteProduct(String id){
		products.stream().filter(p1->p1.getId().equals(id)).findFirst().ifPresent(p1->{
			products.remove(p1);
			System.out.println(p1.getName()+" has been deleted");
		});
	}
	public void getAllProducts(){
		for(Product p1:products){
			System.out.println(p1);
		}
	}
}
