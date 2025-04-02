create table coupon (
    id uuid not null,
    code varchar(255),
    discount float4,
    is_for_single_product boolean,
    primary key (id)
);