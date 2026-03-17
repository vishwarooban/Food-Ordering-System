CREATE DATABASE food;
use food;
insert into  food_orders (customer_name,food_item,quantity,price,delivery_address,payment_method) 
                  values ("Zoro","Chicken Noodles",1, 120.00,"353 line road ,salem","Cash");
select * from food_orders;
insert into  food_orders (customer_name,food_item,quantity,price,delivery_address,payment_method) 
                  values ("Ram","Meals",1, 100.00,"45 west street ,salem","Cash");
truncate table food_orders;






