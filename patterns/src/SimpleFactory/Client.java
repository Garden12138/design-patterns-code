package SimpleFactory;

/**
 * 客户端
 * Created by Garden on 2019/5/13.
 */
public class Client {

    public static void main(String[] args) {
        SimpleFactory simpleFactory = new SimpleFactory();
        AbstractProduct productOne = simpleFactory.makeProduct("ProductOne");
        productOne.introduce();
    }

}
