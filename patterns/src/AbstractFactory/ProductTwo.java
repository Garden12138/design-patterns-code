package AbstractFactory;



/**
 * 实例-2产品
 * Created by Garden on 2019/5/13.
 */
public class ProductTwo implements AbstractProduct {
    @Override
    public void introduce() {
        System.out.println("==== this is product-two ====");
    }
}
