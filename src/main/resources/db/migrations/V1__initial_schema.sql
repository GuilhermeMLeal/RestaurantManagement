-- ============================================================
-- ADDRESSES TABLE | TABELA DE ENDEREÇOS
-- ============================================================

-- EN: Stores the individual address information of each user.
-- PT: Armazena as informações individuais de endereço de cada usuário.

CREATE TABLE addresses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    street VARCHAR(150) NOT NULL,
    street_number VARCHAR(20) NOT NULL,
    city VARCHAR(100) NOT NULL,
    postal_code VARCHAR(15) NOT NULL
);

-- ============================================================
-- USERS TABLE | TABELA DE USUÁRIOS
-- ============================================================

-- EN: Associates each user with a mandatory and exclusive address.
-- PT: Associa cada usuário a um endereço obrigatório e exclusivo.

CREATE TABLE users (
    id BINARY(16) PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    email VARCHAR(254) NOT NULL,
    login VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    user_type SMALLINT NOT NULL,
    address_id BIGINT NOT NULL,
    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_users_email UNIQUE (email),
    CONSTRAINT uk_users_login UNIQUE (login),
    CONSTRAINT uk_users_address_id UNIQUE (address_id),

    CONSTRAINT fk_users_address FOREIGN KEY (address_id) 
        REFERENCES addresses(id) ON DELETE RESTRICT
);