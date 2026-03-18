import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ProductDatabase pdb = new ProductDatabase();
		int choice;
		do {
			System.out.print("""
					---------------QUẢN LÝ SẢN PHẨM---------------
					1. Thêm mới sản phẩm
					2. Xem danh sách sản phẩm
					3. Cập nhật thông tin sản phẩm
					4. Xóa sản phẩm
					5. Thoát
					----------------------------------------------
					Lựa chọn: 
					""");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
				case 1:
					System.out.println("Lựa chọn loại sản phẩm mà bạn muốn thêm(1, Physical| 2, Digital): ");
					int number = Integer.parseInt(sc.nextLine());
					switch (number) {
						case 1:
							PhysicalProduct php = new PhysicalProduct();
							System.out.println("Nhập vào id của sản phẩm mới: ");
							php.setId(sc.nextLine());
							System.out.println("Nhập vào tên của sản phẩm mới: ");
							php.setName(sc.nextLine());
							System.out.println("Nhập vào giá của sản phẩm mới: ");
							php.setPrice(Double.parseDouble(sc.nextLine()));
							System.out.println("Nhập vào trọng lượng của sản phẩm mới: ");
							php.setWeight(Double.parseDouble(sc.nextLine()));
							pdb.addProduct(php);
							break;
						case 2:
							DigitalProduct dgp = new DigitalProduct();
							System.out.println("Nhập vào id của sản phẩm mới: ");
							dgp.setId(sc.nextLine());
							System.out.println("Nhập vào tên của sản phẩm mới: ");
							dgp.setName(sc.nextLine());
							System.out.println("Nhập vào giá của sản phẩm mới: ");
							dgp.setPrice(Double.parseDouble(sc.nextLine()));
							System.out.println("Nhập vào kích cỡ của sản phẩm mới: ");
							dgp.setWeight(Double.parseDouble(sc.nextLine()));
							pdb.addProduct(dgp);
							break;
					}
					break;
				case 2:
					pdb.getAllProducts();
					break;
				case 3:
					System.out.println("Nhập vào id sản phẩm muốn sửa: ");
					String id = sc.nextLine();
					System.out.println("Lựa chọn loại sản phẩm mà bạn muốn thêm(1, Physical| 2, Digital): ");
					int n = Integer.parseInt(sc.nextLine());
					switch (n) {
						case 1:
							PhysicalProduct php = new PhysicalProduct();
							System.out.println("Nhập vào id mới của sản phẩm : ");
							php.setId(sc.nextLine());
							System.out.println("Nhập vào tên mới của sản phẩm : ");
							php.setName(sc.nextLine());
							System.out.println("Nhập vào giá mới của sản phẩm : ");
							php.setPrice(Double.parseDouble(sc.nextLine()));
							System.out.println("Nhập vào trọng lượng mới của sản phẩm : ");
							php.setWeight(Double.parseDouble(sc.nextLine()));
							pdb.updateProduct(php,id);
							break;
						case 2:
							DigitalProduct dgp = new DigitalProduct();
							System.out.println("Nhập vào id mới của sản phẩm : ");
							dgp.setId(sc.nextLine());
							System.out.println("Nhập vào tên mới của sản phẩm : ");
							dgp.setName(sc.nextLine());
							System.out.println("Nhập vào giá mới của sản phẩm : ");
							dgp.setPrice(Double.parseDouble(sc.nextLine()));
							System.out.println("Nhập vào kích cỡ mới của sản phẩm : ");
							dgp.setWeight(Double.parseDouble(sc.nextLine()));
							pdb.updateProduct(dgp,id);
							break;
					}
					break;
				case 4:
					System.out.println("Nhập vào id sản phẩm muốn xóa: ");
					String target= sc.nextLine();
					pdb.deleteProduct(target);
					break;
				case 5:
					System.out.println("Thoát chương trình !!!");
					break;
				default:
					System.out.println("Lựa chọn không hợp lệ: ");
			}
		}while (choice!=5);
	}
}
