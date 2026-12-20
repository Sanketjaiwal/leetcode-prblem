# Write your MySQL query statement below
select author_id as id
from views
where author_id=viewer_id
group by viewer_id
order by author_id asc;