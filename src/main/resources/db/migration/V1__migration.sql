CREATE TABLE dealers (
                         id CHAR(36) PRIMARY KEY DEFAULT (UUID()),
                         tenant_id VARCHAR(100) NOT NULL,
                         name VARCHAR(100),
                         email VARCHAR(100),
                         subscription_type VARCHAR(20)
);

CREATE TABLE vehicles (
                          id CHAR(36) PRIMARY KEY DEFAULT (UUID()),
                          tenant_id VARCHAR(100) NOT NULL,
                          dealer_id CHAR(36),
                          model VARCHAR(100),
                          price DECIMAL(10,2),
                          status VARCHAR(20),
                          FOREIGN KEY (dealer_id) REFERENCES dealers(id)
);
