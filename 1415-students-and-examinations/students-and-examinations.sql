# Write your MySQL query statement below
select s.student_id,s.student_name,u.subject_name,count(ex.subject_name) as attended_exams
from students s
cross join subjects u 
left join examinations ex
on s.student_id=ex.student_id and u.subject_name=ex.subject_name
group by s.student_id,u.subject_name 
order by s.student_id,u.subject_name; 