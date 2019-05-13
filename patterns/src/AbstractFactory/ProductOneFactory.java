package AbstractFactory;

/**
 * 实例产品-1工厂
 * Created by Garden on 2019/5/13.
 */
public class ProductOneFactory implements AbstractProductFactory{
    @Override
    public AbstractProduct makeProduct() {
        return new ProductOne();
    }

    @Override
    public AbstractProductService makeProductService() {
        return new ProductServiceOne();
    }
}
