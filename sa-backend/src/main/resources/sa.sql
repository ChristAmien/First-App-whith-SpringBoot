CREATE DATABASE sa_db
/* use sa_db */ /*pour utiliser la base de donnée*/
CREATE TABLE users(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100),
    email VARCHAR(100),
    age int,
    telephone VARCHAR(15)
)

CREATE TABLE sentiment(
    id INT AUTO_INCREMENT PRIMARY KEY,
    texte VARCHAR(50),
    type VARCHAR(50),
    user_id INT,
    CONSTRAINT users_fk FOREIGN KEY (user_id) REFERENCES users(id)
)