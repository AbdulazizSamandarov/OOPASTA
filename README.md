OOP
  a
  s
  t
  a
	
OOPasta is a java program to order pasta at the terminal. Available options are Spaghetti Carbonara or Penne Pesto which you can add a topping to before ordering.

## How to run it

Open the project in IntelliJ IDEA.
2. Open `Main.java`.
3) Click the green Run button next to main.
4. Enter your choices in the Run window.

## What you can do

- Select a pasta from the list on the menu.
Add additional cheese for $1.50, add additional mushrooms for $2.00, or do not add it.
View updated prices after adding topping.
- Restore the toppings to bring dish and price back to original.
- Make sure to review your order and decide whether or not to order or cancel.

The program handles one order each time you run it. When ordering, there is no real money, it is just a simulation.

For this class, we implemented the following design patterns:

- Singleton (creational) — One common menu for pasta is used. We've used this so that the dishes and prices are centralized.
Decorator (structural) – an accent that is placed on the selected pasta and charges an additional name and cost. We used this so the same topping can go with any pasta that is offered on the menu.
- Memento (behavioral): The program will keep memory of the dish prior to adding the topping. We used this so the customer can undo the topping and get the original dish and price back.

## Group members

| Name shown in the Git log | Student ID |
| Samandarov Abdulaziz| 00021534 |
| Jalolov Shohjahon | 00020596 |
| Axmadjonov Abdulloh | 00024595 |