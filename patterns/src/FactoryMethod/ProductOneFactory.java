package FactoryMethod;




/**
 * 简单工厂模式
 * Created by Garden on 2019/5/13.
 */
public class ProductOneFactory extends AbstractProductFactory{
    @Override
    AbstractProduct makeProduct(String assembly) {
        //产品1下的一个产品，其他产品AssemblyTwo,以此类推
        if ("AssemblyOne".equals(assembly)){
            return new ProductOne();
        }
        return null;
    }
}
