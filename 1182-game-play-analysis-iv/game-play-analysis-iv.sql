select round((count(distinct a.player_id)) / (select count(distinct player_id) from Activity ),2)
 as fraction from Activity a
 join 
(select player_id,min(event_date) as first_login from Activity group by player_id)
 as temp
 on temp.player_id = a.player_id and DATE_ADD(temp.first_login , interval 1 day) = a.event_date