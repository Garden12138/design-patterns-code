package AbstractFactory;

/**
 * 抽象产品工厂
 * Created by Garden on 2019/5/13.
 */
public interface AbstractProductFactory {

    /**
     * 生产相应品牌的产品
     * @return
     */
    AbstractProduct makeProduct();

    /**
     * 生产相应品牌的产品服务
     * @return
     */
    AbstractProductService makeProductService();

}
