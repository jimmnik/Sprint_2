import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

import static model.constants.Colour.green;
import static model.constants.Colour.red;


public class Main {
    public static void main(String[] args) {

        Meat meat = new Meat(5, 100);
        Apple readApple = new Apple(10, 50, red);
        Apple readGreen = new Apple(8, 60, green);

        Food[] food = {meat, readApple, readGreen};
        ShoppingCart sopping = new ShoppingCart(food);
        System.out.println(sopping.amountWithoutDiscount());
        System.out.println(sopping.amountWithDiscount());
        System.out.println(sopping.amountVegWithoutDiscount());


    }
}