import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductDatabase {
	private static  List<Product> products=new ArrayList<Product>();
	public void addProduct(Product p){
		if(p.getName() == null || p.getName().isEmpty()){
			System.out.println("Tên không hợp lệ");
			return;
		}
		if(p.getPrice() <= 0){
			System.out.println("Giá không hợp lệ");
			return;
		}

		for(Product p1:products){
			if(p1.getId().equals(p.getId())){
				System.out.println("ID đã tồn tại");
				return;
			}
		}

		products.add(p);
		System.out.println("Added product "+p.getName());
	}
	public void updateProduct(Product p, String id){
		for(Product p1:products){
			if(p1.getId().equals(id)){
				p1.setId(p.getId());
				p1.setName(p.getName());
				p1.setPrice(p.getPrice());

				if(p1 instanceof PhysicalProduct && p instanceof PhysicalProduct){
					((PhysicalProduct) p1).setWeight(((PhysicalProduct) p).getWeight());
				}

				if(p1 instanceof DigitalProduct && p instanceof DigitalProduct){
					((DigitalProduct) p1).setSize(((DigitalProduct) p).getSize());
				}

				System.out.println("Updated successfully!");
				return;
			}
		}
		System.out.println("Product not found!");
	}
	public void deleteProduct(String id){
		Iterator<Product> it = products.iterator();
		while(it.hasNext()){
			Product p = it.next();
			if(p.getId().equals(id)){
				it.remove();
				System.out.println(p.getName()+" deleted");
				return;
			}
		}
	}
	public void getAllProducts(){
		for(Product p1:products){
			System.out.println(p1);
		}
	}
}
