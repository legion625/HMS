-- 0.7.1 -> 1.0.0
CREATE TABLE sys_attr (
    uid character varying NOT NULL,
    type_idx smallint,
    attr_key character varying,
    attr_value character varying,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);

CREATE TABLE system_seq (
    item_id character varying NOT NULL,
    current_num bigint,
    last_num bigint,
    max_num bigint,
    PRIMARY KEY (item_id)
);

CREATE TABLE consumption (
    uid varchar NOT NULL,
    type_index integer,
    direction_index integer,
    amount integer,
    description varchar,
    payment_type_index integer,
    date varchar,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);

CREATE TABLE payment (
    uid varchar NOT NULL,
    consumption_uid varchar NOT NULL,
    date varchar,
    amount integer,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);

-- 1.1.3 -> 2.0.0
CREATE TABLE mbr_entity
(
    uid character varying NOT NULL,
    alias character varying,
    type_idx smallint,
    birth_date bigint,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);

CREATE TABLE mbr_guloo_stamp
(
    uid character varying NOT NULL,
    stamp_date bigint,
    desp character varying,
    remark character varying,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);

CREATE TABLE mbr_guloo_stamp_entity_conj
(
    uid character varying NOT NULL,
    stamp_uid character varying,
    entity_uid character varying,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);

CREATE TABLE mbr_guloo_stamp_cate
(
    uid character varying NOT NULL,
    name character varying,
    color character varying,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);


CREATE TABLE mbr_guloo_stamp_cate_conj
(
    uid character varying NOT NULL,
    stamp_uid character varying,
    cate_uid character varying,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);

-- hms_dev
-- hms_release

-- 2.0.0 -> unstaging
CREATE TABLE mbr_point_subj
(
    uid character varying NOT NULL,
    desp character varying,
    point integer,
    remark character varying,
    
    birth_date bigint,
    object_create_time bigint,
    object_update_time bigint,
    PRIMARY KEY (uid)
);


ALTER TABLE mbr_entity 
    ADD COLUMN point_active boolean default false,
    ADD COLUMN point_bal integer;

