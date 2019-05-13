package SimpleFactory;

/**
 * 简单工厂模式客户端
 * Created by Garden on 2019/5/13.
 */
public class Client {

    public static void main(String[] args) {
        ProductOneFactory productOneFactory = new ProductOneFactory();
        AbstractProduct productOne = productOneFactory.makeProduct("AssemblyOne");
        productOne.introduce();
    }

}
