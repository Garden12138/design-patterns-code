package SimpleFactory;

/**
 * 简单工厂模式
 * Created by Garden on 2019/5/13.
 */
public class SimpleFactory {

    public AbstractProduct makeProduct(String type){
        if ("ProductOne".equals(type)){
            return new ProductOne();
        }
        return null;
    }

}
