## init semua db:

```
CREATE DATABASE IF NOT EXISTS tiket_konser
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE tiket_konser;

CREATE TABLE events (
    event_id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    tanggal DATE NOT NULL,
    lokasi VARCHAR(150) NOT NULL,
    status VARCHAR(20) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE ticket_categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    event_id INT NOT NULL,
    nama_kategori VARCHAR(50) NOT NULL,
    kuota_total INT NOT NULL,
    kuota_terjual INT NOT NULL DEFAULT 0,
    harga DECIMAL(12,2) NOT NULL,
    CONSTRAINT fk_ticket_categories_event
        FOREIGN KEY (event_id) REFERENCES events(event_id)
) ENGINE=InnoDB;

CREATE TABLE buyers (
    buyer_id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    nomor_identitas VARCHAR(50) NOT NULL,
    nomor_hp VARCHAR(20) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    CONSTRAINT uq_users_username UNIQUE (username)
) ENGINE=InnoDB;

CREATE TABLE transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    kode_transaksi VARCHAR(50) NOT NULL,
    buyer_id INT NOT NULL,
    event_id INT NOT NULL,
    total_harga DECIMAL(12,2) NOT NULL,
    waktu_transaksi DATETIME NOT NULL,
    user_id_petugas INT NOT NULL,
    CONSTRAINT uq_transactions_kode UNIQUE (kode_transaksi),
    CONSTRAINT fk_transactions_buyer
        FOREIGN KEY (buyer_id) REFERENCES buyers(buyer_id),
    CONSTRAINT fk_transactions_event
        FOREIGN KEY (event_id) REFERENCES events(event_id),
    CONSTRAINT fk_transactions_user
        FOREIGN KEY (user_id_petugas) REFERENCES users(user_id)
) ENGINE=InnoDB;

CREATE TABLE tickets (
    ticket_id INT AUTO_INCREMENT PRIMARY KEY,
    event_id INT NOT NULL,
    category_id INT NOT NULL,
    buyer_id INT NOT NULL,
    transaction_id INT NOT NULL,
    kode_booking VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL,
    waktu_penjualan DATETIME NOT NULL,
    CONSTRAINT uq_tickets_kode_booking UNIQUE (kode_booking),
    CONSTRAINT fk_tickets_event
        FOREIGN KEY (event_id) REFERENCES events(event_id),
    CONSTRAINT fk_tickets_category
        FOREIGN KEY (category_id) REFERENCES ticket_categories(category_id),
    CONSTRAINT fk_tickets_buyer
        FOREIGN KEY (buyer_id) REFERENCES buyers(buyer_id),
    CONSTRAINT fk_tickets_transaction
        FOREIGN KEY (transaction_id) REFERENCES transactions(transaction_id)
) ENGINE=InnoDB;

CREATE TABLE checkin_logs (
    checkin_id INT AUTO_INCREMENT PRIMARY KEY,
    ticket_id INT NOT NULL,
    user_id_petugas INT NOT NULL,
    waktu_checkin DATETIME NOT NULL,
    CONSTRAINT fk_checkin_ticket
        FOREIGN KEY (ticket_id) REFERENCES tickets(ticket_id),
    CONSTRAINT fk_checkin_user
        FOREIGN KEY (user_id_petugas) REFERENCES users(user_id)
) ENGINE=InnoDB;

CREATE INDEX idx_tickets_kode_booking
    ON tickets (kode_booking);

CREATE INDEX idx_tickets_buyer
    ON tickets (buyer_id);

CREATE INDEX idx_tickets_event
    ON tickets (event_id);

CREATE INDEX idx_transactions_event_waktu
    ON transactions (event_id, waktu_transaksi);
```


---

## kasih dummy users:

```
USE tiket_konser;

INSERT INTO users (username, password_hash, role) 
VALUES ('admin', SHA2('admin123', 256), 'ADMIN');

INSERT INTO users (username, password_hash, role) 
VALUES ('petugas', SHA2('penjual123', 256), 'PENJUAL');

INSERT INTO users (username, password_hash, role) 
VALUES ('gatekeeper', SHA2('gate123', 256), 'CHECKIN');
```

-signed, kira