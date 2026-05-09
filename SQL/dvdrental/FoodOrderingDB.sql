
CREATE TYPE user_type AS ENUM (
    'ADMIN',
    'CUSTOMER',
    'DELIVERY_PARTNER'
);

CREATE TYPE order_status AS ENUM (
    'ACCEPTED',
    'OUT_FOR_DELIVERY',
    'DELIVERED'
);

CREATE TYPE payment_mode_type AS ENUM(
	'UPI',
	'COD'
);


Create table cuisine(
	cuisine_id BIGSERIAL primary key,
	name varchar unique not null,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE price_discount (
    discount_id SERIAL PRIMARY KEY,
    minimum_amount NUMERIC(10,2) NOT NULL CHECK (minimum_amount > 0),
    discount_percentage NUMERIC(5,2) CHECK (discount_percentage BETWEEN 0 AND 100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE users (
    user_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone BIGINT NOT NULL,
    password VARCHAR(255) NOT NULL,
    user_type user_type NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_seen_notifications BIGINT DEFAULT 0,
    
    UNIQUE (phone, user_type)
);

CREATE TABLE admin (
    user_id BIGINT PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE customer (
    user_id BIGINT PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE,
    address TEXT
);

CREATE TABLE delivery_partner (
    user_id BIGINT PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE,
	is_available BOOLEAN DEFAULT TRUE,
    is_active BOOLEAN DEFAULT TRUE,
    last_delivery_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

create table food_item(
	food_item_id BIGSERIAL primary key,
	cuisine_id BIGINT not null references cuisine(cuisine_id) on delete cascade,
	name varchar not null,
	price numeric(10,2) not null,
	available boolean default true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	UNIQUE(cuisine_id,name)
);

CREATE TABLE carts (
    cart_id BIGSERIAL PRIMARY KEY,
    user_id BIGINT UNIQUE REFERENCES customer(user_id) ON DELETE CASCADE
);


CREATE TABLE cart_items (
    id BIGSERIAL PRIMARY KEY,
    cart_id BIGINT REFERENCES carts(cart_id) ON DELETE CASCADE,
    food_item_id BIGINT REFERENCES food_item(food_item_id)ON DELETE CASCADE,
    quantity INT NOT NULL CHECK (quantity > 0),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	UNIQUE(cart_id,food_item_id)
);


CREATE TABLE orders (
    order_id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT REFERENCES customer(user_id) ON DELETE CASCADE,
    final_amount NUMERIC(10,2) NOT NULL,
    status order_status DEFAULT 'ACCEPTED',
    payment_mode payment_mode_type NOT NULL,
	discount_id INT REFERENCES price_discount(discount_id),
    placed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	delivered_at TIMESTAMP
);


CREATE TABLE order_items (
    order_item_id BIGSERIAL PRIMARY KEY,
    order_id BIGINT REFERENCES orders(order_id) ON DELETE CASCADE,
    food_item_id BIGINT REFERENCES food_item(food_item_id),
    quantity INT NOT NULL CHECK (quantity > 0),
    price NUMERIC(10,2) NOT NULL
);


CREATE TABLE order_assignment(
	order_id BIGINT REFERENCES orders(order_id) ON DELETE CASCADE,
	delivery_partner_id BIGINT REFERENCES delivery_partner(user_id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	PRIMARY KEY(order_id,delivery_partner_id)
);


CREATE TABLE notification (
    notification_id BIGSERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users(user_id) ON DELETE CASCADE,
    sender user_type,
    message TEXT NOT NULL,
	receiver user_type,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE OR REPLACE FUNCTION update_last_delivery_time()
RETURNS TRIGGER AS $$
BEGIN
    IF OLD.is_available = FALSE AND NEW.is_available = TRUE THEN
        NEW.last_delivery_at = CURRENT_TIMESTAMP;
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_update_last_delivery_time
BEFORE UPDATE OF is_available ON delivery_partner
FOR EACH ROW
EXECUTE FUNCTION update_last_delivery_time();


CREATE OR REPLACE FUNCTION update_order_completion_time()
RETURNS TRIGGER AS $$
BEGIN
    IF OLD.status IS DISTINCT FROM NEW.status
       AND NEW.status = 'DELIVERED' THEN
        NEW.delivered_at = CURRENT_TIMESTAMP;
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_update_order_completion_time
BEFORE UPDATE OF status ON orders
FOR EACH ROW
EXECUTE FUNCTION update_order_completion_time();


-- DROP SCHEMA public CASCADE;
-- CREATE SCHEMA public;

-- select * from food_item;

-- select * from users;

-- select * from orders;

-- select * from delivery_partner;x

-- select * from order_assignment;