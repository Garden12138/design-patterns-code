package AbstractFactory;

/**
 * 实例产品服务1
 * Created by Garden on 2019/5/13.
 */
public class ProductServiceOne implements AbstractProductService {
    @Override
    public void add() {
        System.out.println("==== product-service-one add service finished ====");
    }
}
