DROP TABLE category IF EXISTS;

CREATE TABLE category  (
category_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
name VARCHAR(20),
type VARCHAR(20),
characteristics VARCHAR(30)
);

CREATE TABLE game  (
game_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
title VARCHAR(100),
pegi SMALLINT,
stock INT
);

INSERT INTO game (title, pegi, stock) VALUES
('The Legend of Zelda: Breath of the Wild', 12, 10),
('Super Mario Odyssey', 7, 15),
('God of War', 18, 5),
('Red Dead Redemption 2', 18, 0),
('Minecraft', 7, 20);