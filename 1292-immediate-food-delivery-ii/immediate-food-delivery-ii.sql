# Write your MySQL query statement below
select round(sum(if(min(order_date)=min(customer_pref_delivery_date),1,0)) over() /count(delivery_id)over()*100,2) as immediate_percentage
from delivery
group by customer_id
limit 1;