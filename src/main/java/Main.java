import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

import static model.constants.Colour.*;


public class Main {
    public static void main(String[] args) {

        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, RED);
        Apple greenApple = new Apple(8, 60, GREEN);

        Food[] food = {meat, redApple, greenApple};
        ShoppingCart shopping = new ShoppingCart(food);
        System.out.println(shopping.amountWithoutDiscount());
        System.out.println(shopping.amountWithDiscount());
        System.out.println(shopping.amountVegWithoutDiscount());


    }
}