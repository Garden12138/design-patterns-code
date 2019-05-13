package FactoryMethod;

/**
 * 客户端
 * Created by Garden on 2019/5/13.
 */
public class Client {

    public static void main(String[] args) {

         //展示产品1
        AbstractProductFactory productOneFactory = new ProductOneFactory();
        productOneFactory.showProduct("AssemblyOne");
        //展示产品2
        AbstractProductFactory productTwoFactory = new ProductTwoFactory();
        productTwoFactory.showProduct("AssemblyTwo");
    }

}
