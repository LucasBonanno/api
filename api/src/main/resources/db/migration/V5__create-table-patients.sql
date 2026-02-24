create table patients(

    id bigint not null auto_increment,
    name varchar(100) not null,
    email varchar(100) not null unique,
    street varchar(100) not null,
    neighborhood varchar(100) not null,
    zipcode varchar(9) not null,
    city varchar(100) not null,
    uf char(2) not null,
    number varchar(20),
    complement varchar(100),
    phone varchar(20) not null,

    primary key(id)

);