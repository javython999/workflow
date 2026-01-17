# 데이터베이스, 테이블 생성
```sql
CREATE DATABASE IF NOT EXISTS finance_app;
```
```sql
use finance_app;
```
```sql
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    customer_id VARCHAR(10),
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

```sql
DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
    account_id VARCHAR(15),
    account_name VARCHAR(50) NOT NULL,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    status ENUM('ACTIVE', 'FROZEN', 'CLOSED') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

```sql
DROP TABLE IF EXISTS transactions;

CREATE TABLE transactions (
    transaction_id VARCHAR(20),
    from_account_id VARCHAR(15),
    to_account_id VARCHAR(15),
    transaction_type ENUM ('DEPOSIT', 'WITHDRAWAL', 'TRANSFER') NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    description VARCHAR(100),
    status ENUM ('PENDING', 'COMPLETED', 'FAILED') DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

# binlog 설정 확인(CDC 필수)
```sql
SHOW VARIABLES LIKE 'log_bin';
```

# CDC 전용 계정 생성, 권한 부여
```sql
CREATE USER IF NOT EXISTS 'debezium'@'%' IDENTIFIED BY 'debezium_password';

GRANT SELECT, RELOAD, SHOW DATABASES, REPLICATION SLAVE, REPLICATION CLIENT ON *.* TO 'debezium'@'%';

FLUSH PRIVILEGES;
SHOW GRANTS FOR 'debezium'@'%';
```

# 데이터 추가
```sql
INSERT INTO
    customers (customer_id, name, email, phone, status)
VALUES
    ('12', '김철수', 'kim@email.com', '01012345678', 'ACTIVE'),
    ('22', '이영희', 'lee@email.com', '01023456789', 'ACTIVE'),
    ('33', '박민수', 'park@email.com', '01034567890', 'ACTIVE');
```
```sql
INSERT INTO
    accounts (account_id,  account_name, balance, status)
VALUES
    ('ACC001-z',  '김철수 통장', 1500000.00, 'ACTIVE'),
    ('ACC002-b',  '이영희 통장', 2300000.00, 'ACTIVE'),
    ('ACC003-c',  '박민수 통장', 800000.00, 'ACTIVE');
```
```sql
INSERT INTO
    transactions (transaction_id, from_account_id, to_account_id, transaction_type, amount, description, status)
VALUES
    ('TXN001-4111', 'ACC001', 'ACC002', 'TRANSFER', 100000.00, '용돈', 'COMPLETED'),
    ('TXN002-5222', 'ACC002', 'ACC001', 'DEPOSIT', 300000.00, '급여', 'COMPLETED'),
    ('TXN003-6333', 'ACC003', 'ACC001', 'WITHDRAWAL', 50000.00, 'ATM출금', 'COMPLETED');
```