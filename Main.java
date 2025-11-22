import model.User;
import repository.UserRepository;
import repository.ProductRepository;
import service.AuthService;
import service.ProductService;

public class Main {

    public static void main(String[] args) {

        // 初始化資料
        UserRepository userRepo = new UserRepository();
        ProductRepository productRepo = new ProductRepository();

        // 初始化服務
        AuthService authService = new AuthService(userRepo);
        ProductService productService = new ProductService(productRepo);

    

        System.out.println("後端初始化完成。可供前端呼叫服務層進行整合。");
    }
}
