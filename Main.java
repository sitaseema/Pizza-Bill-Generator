class Main{

    public static void main(String[] args)
    {
        Pizza basePizza=new Pizza(false);

        basePizza.addExtraToppings();
        basePizza.addExtraCheese();
        basePizza.addTakeAway();

        basePizza.getBill();

        System.out.println("________________________________________________");
        System.out.println();

        DeluxPizza deluxPizza=new DeluxPizza(true);
        deluxPizza.addTakeAway();
        deluxPizza.getBill();

    }
}