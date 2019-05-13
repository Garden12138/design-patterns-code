package FactoryMethod;



/**
 * 简单工厂模式
 * Created by Garden on 2019/5/13.
 */
public class ProductTwoFactory extends AbstractProductFactory{
    @Override
    AbstractProduct makeProduct(String assembly) {
        //产品2下的一个产品，其他产品AssemblyTwo,以此类推
        if ("AssemblyTwo".equals(assembly)){
            return new ProductTwo();
        }
        return null;
    }
}
