CREATE TABLE IF NOT EXISTS LAPTOP (
    id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    category VARCHAR(20) NOT NULL,
    price DOUBLE NOT NULL,
    quantity INT NOT NULL,
    gpu VARCHAR(30),
    refresh_rate INT,
    battery_hours INT,
    has_numpad BOOLEAN,
    weight_kg DOUBLE,
    screen_size DOUBLE
);

INSERT INTO LAPTOP (id, name, category, price, quantity, gpu, refresh_rate) VALUES (1, 'ROG Strix', 'Gaming laptop', 1500, 5, 'RTX 4060', 144);
INSERT INTO LAPTOP (id, name, category, price, quantity, battery_hours, has_numpad) VALUES (2, 'ThinkBook', 'Office laptop', 800, 8, 10, TRUE);
INSERT INTO LAPTOP (id, name, category, price, quantity, weight_kg, screen_size) VALUES (3, 'MacBook Air', 'Ultrabook', 1200, 6, 1.2, 13.6);
COMMIT;

SELECT * FROM LAPTOP;
SELECT * FROM LAPTOP WHERE id = 2;
SELECT * FROM LAPTOP WHERE category = 'Gaming laptop';
SELECT * FROM LAPTOP WHERE price <= 1000 ORDER BY price;

UPDATE LAPTOP SET price = 750 WHERE id = 2;
DELETE FROM LAPTOP WHERE id = 3;
COMMIT;

SELECT COUNT(*), SUM(price * quantity) FROM LAPTOP;
