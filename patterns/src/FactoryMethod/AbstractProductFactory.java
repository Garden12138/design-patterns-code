package FactoryMethod;

/**
 * 抽象产品工厂
 * Created by Garden on 2019/5/13.
 */
public abstract class AbstractProductFactory {

    /**
     * 生产相应品牌的产品
     * @param assembly
     * @return
     */
    abstract AbstractProduct makeProduct(String assembly);

    /**
     * 展示产品
     * @param assembly
     * PS:不同品牌的通用逻辑
     */
    public void showProduct(String assembly){
        AbstractProduct abstractProduct = this.makeProduct(assembly);
        abstractProduct.introduce();
    }

}
