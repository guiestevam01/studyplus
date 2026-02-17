-- ========================================
-- CREATE TABLE: user_type
-- ========================================

CREATE TABLE user_type (
    user_type_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255)
);

-- ========================================
-- CREATE TABLE: subscriptions_type
-- ========================================

CREATE TABLE subscriptions_type (
    subscriptions_type_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    access_month INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    product_key VARCHAR(100) UNIQUE
);

-- ========================================
-- CREATE TABLE: users
-- ========================================

CREATE TABLE users (
    users_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(20),
    cpf VARCHAR(14) UNIQUE,
    dt_subscription DATE,
    dt_expiration DATE,
    user_type_id INT,
    subscriptions_type_id INT,

    CONSTRAINT fk_users_user_type
        FOREIGN KEY (user_type_id)
        REFERENCES user_type(user_type_id),

    CONSTRAINT fk_users_subscription_type
        FOREIGN KEY (subscriptions_type_id)
        REFERENCES subscriptions_type(subscriptions_type_id)
);

-- ========================================
-- CREATE TABLE: user_payment_info
-- ========================================

CREATE TABLE user_payment_info (
    user_payment_info_id INT AUTO_INCREMENT PRIMARY KEY,
    card_number VARCHAR(20),
    card_expiration_month INT NOT NULL,
    card_expiration_year INT NOT NULL,
    card_security_code VARCHAR(4),
    dt_payment DATE,
    price DECIMAL(10,2) NOT NULL,
    installments INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    user_id INT NOT NULL,

    CONSTRAINT fk_payment_user
        FOREIGN KEY (user_id)
        REFERENCES users(users_id)
        ON DELETE CASCADE
);

-- ========================================
-- INSERTS BASE
-- ========================================

INSERT INTO user_type (name, description) VALUES
('ADMIN', 'Administrador do sistema'),
('CLIENT', 'Usuário cliente da plataforma');

INSERT INTO subscriptions_type (name, access_month, price, product_key) VALUES
('PLANO_MENSAL', 1, 29.90, 'MONTHLY'),
('PLANO_ANUAL', 12, 249.90, 'YEARLY'),
('PLANO_VITALICIO', 9999, 999.90, 'LIFETIME');

INSERT INTO users (
    name,
    email,
    phone,
    cpf,
    dt_subscription,
    dt_expiration,
    user_type_id,
    subscriptions_type_id
) VALUES (
    'João Silva',
    'joao@email.com',
    '11999999999',
    '12345678900',
    CURRENT_DATE(),
    DATE_ADD(CURRENT_DATE(), INTERVAL 1 MONTH),
    2,
    1
);

INSERT INTO user_payment_info (
    card_number,
    card_expiration_month,
    card_expiration_year,
    card_security_code,
    dt_payment,
    price,
    installments,
    user_id
) VALUES (
    '4111111111111111',
    12,
    2028,
    '123',
    CURRENT_DATE(),
    29.90,
    1,
    1
);

