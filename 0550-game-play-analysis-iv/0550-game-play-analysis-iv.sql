# Write your MySQL query statement below
with FirstLogin as (
    select player_id, min(event_date) as first_date
    from Activity
    group by player_id
)
select round(
    count(distinct a.player_id)*1.0/
    (select count(distinct player_id)
    from Activity), 2) as fraction
from Activity a
join FirstLogin f
on a.player_id = f.player_id
where a.event_date = date_add(f.first_date, interval 1 day);
