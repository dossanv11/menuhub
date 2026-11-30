CREATE TABLE users
(
    id                 BIGSERIAL PRIMARY KEY,
    name               VARCHAR(120) NOT NULL,
    email              VARCHAR(150) NOT NULL UNIQUE,
    username           VARCHAR(50)  NOT NULL UNIQUE,
    password           VARCHAR(255) NOT NULL,
    last_update        TIMESTAMPTZ,
    street_address     VARCHAR(150) NOT NULL,
    number_address     VARCHAR(30)  NOT NULL,
    complement_address VARCHAR(100) NOT NULL,
    city_address       VARCHAR(100) NOT NULL,
    state_address      VARCHAR(50)  NOT NULL,
    zipcode_address    VARCHAR(20)  NOT NULL,
    user_type          INT          NOT NULL
);