# Write your MySQL query statement below
select person_name from (
    select person_name , sum(weight) over(order by turn) as tot_wei from Queue
) as temp 
where tot_wei <= 1000
order by tot_wei desc
limit 1
