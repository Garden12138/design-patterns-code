package SimpleFactory;

/**
 * 实例产品-1
 * Created by Garden on 2019/5/13.
 */
public class ProductOne implements AbstractProduct{
    @Override
    public void introduce() {
        System.out.println("==== this is product-one ====");
    }
}
