package AbstractFactory;



/**
 * 实例-1产品
 * Created by Garden on 2019/5/13.
 */
public class ProductOne implements AbstractProduct {
    @Override
    public void introduce() {
        System.out.println("==== this is product-one ====");
    }
}
