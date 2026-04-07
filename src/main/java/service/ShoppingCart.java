package service;

import model.Food;

public class ShoppingCart {
    private Food[] food;

    public ShoppingCart(Food[] food){
        this.food = food;
    }

    public double amountWithoutDiscount(){
        double result = 0;
        for (Food foodItem: food) {
            result += (foodItem.getAmount() * foodItem.getPrice());
        }
        return result;
    }

    public double amountWithDiscount(){
        double result = 0;

        for (Food foodItem: food) {
            result += foodItem.getAmount() * foodItem.getPrice() * discount(foodItem);
        }
        return result;
    }

    public double amountVegWithoutDiscount(){
        double result = 0;
        for (Food foodItem: food) {
            if (foodItem.isVegetarian()) {
                result += foodItem.getAmount() * foodItem.getPrice();
            }
        }
        return result;
    }

    public double discount(Food food){
        if (food.getDiscount() != 0){
            return 1 - (food.getDiscount() * 0.01);
        }else{
            return 1;
        }
    }
}