create database ss14_1;
use ss14_1;

create table Students(
                         id int primary key auto_increment,
                         name varchar(100),
                         age int
);

create table Accounts(
    id int primary key auto_increment,
    balance decimal(10,2)
);

DELIMITER //
create procedure add_student(name_in varchar(100), age_in int)
begin
    insert into Students(name, age) values (name_in, age_in);
end //

DELIMITER //
create procedure update_student(id_in int, name_in varchar(100), age_in int)
begin
    update Students
        set name = name_in,
            age = age_in
        where id = id_in;
end //

DELIMITER //
create procedure delete_students_by_age(age_in int)
begin
    delete from Students where age < age_in;
end //

DELIMITER //
create procedure transfer_funds(id_from int, id_to int, amount decimal, out result varchar(255))
begin
    declare count_id_from int;
    declare count_id_to int;
    declare balance_from decimal;
    declare balance_to decimal;

    select (count(id)) into count_id_from from Accounts where id = id_from;
    select (count(id)) into count_id_to from Accounts where id = id_to;
    select balance into balance_from from Accounts where id = id_from;


    if count_id_from = 0 then set result = 'Không tìm thấy người gửi';
    elseif count_id_to = 0 then set result = 'Không tìm thấy người nhận';
    elseif balance_from - amount < 0 then set result = 'Tài khoản người gửi không đủ';
    else
        update Accounts set balance = balance - amount where id = id_from;
        update Accounts set balance = balance + amount where id = id_to;
        set result = 'Chuyển tiền thành công';
    end if;
end //