package AbstractFactory;

/**
 * 实例产品-1工厂
 * Created by Garden on 2019/5/13.
 */
public class ProductTwoFactory implements AbstractProductFactory{
    @Override
    public AbstractProduct makeProduct() {
        return new ProductTwo();
    }

    @Override
    public AbstractProductService makeProductService() {
        return new ProductServiceTwo();
    }
}
