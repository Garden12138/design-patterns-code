package AbstractFactory;

/**
 * 实例产品服务2
 * Created by Garden on 2019/5/13.
 */
public class ProductServiceTwo implements AbstractProductService {
    @Override
    public void add() {
        System.out.println("==== product-service-two add service finished ====");
    }
}
