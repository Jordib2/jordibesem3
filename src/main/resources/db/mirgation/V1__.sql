CREATE TABLE cinema_room
(
    id               BIGINT AUTO_INCREMENT NOT NULL,
    room_name        VARCHAR(255) NOT NULL,
    seating_capacity INT          NOT NULL,
    CONSTRAINT pk_cinema_room PRIMARY KEY (id)
);

CREATE TABLE movie
(
    id           VARCHAR(255) NOT NULL,
    title        VARCHAR(255) NOT NULL,
    year         VARCHAR(255) NULL,
    release_date date NULL,
    runtime      INT          NOT NULL,
    director     VARCHAR(255) NULL,
    genre        VARCHAR(255) NULL,
    image_url    VARCHAR(255) NULL,
    CONSTRAINT pk_movie PRIMARY KEY (id)
);
CREATE TABLE cinema_room_movie (
                                   id BIGINT AUTO_INCREMENT PRIMARY KEY,          -- Surrogate primary key
                                   cinema_room_id BIGINT NOT NULL,
                                   movie_id VARCHAR(255) NOT NULL,
                                   assignment_date DATE NOT NULL,
                                   begin_time TIME NOT NULL,
                                   UNIQUE (cinema_room_id, movie_id, assignment_date, begin_time), -- Enforce uniqueness
                                   FOREIGN KEY (cinema_room_id) REFERENCES cinema_room(id),
                                   FOREIGN KEY (movie_id) REFERENCES movie(id)
);
CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
                       username VARCHAR(255) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       active BOOLEAN NOT NULL,
                       CONSTRAINT chk_user_active CHECK (active IN (0, 1))
);

CREATE TABLE user_roles (
                            user_id BIGINT NOT NULL,
                            role VARCHAR(255) NOT NULL,
                            PRIMARY KEY (user_id, role),
                            FOREIGN KEY (user_id) REFERENCES users(id)
);
CREATE TABLE tickets (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         user_id BIGINT NOT NULL,
                         cinema_room_movie_id BIGINT NOT NULL,
                         seat_number VARCHAR(10) NOT NULL,
                         purchase_time DATETIME NOT NULL,
                         price DECIMAL(10, 2) NOT NULL,
                         FOREIGN KEY (user_id) REFERENCES users(id),
                         FOREIGN KEY (cinema_room_movie_id) REFERENCES cinema_room_movie(id)
);
ALTER TABLE tickets
    ADD COLUMN movie_id VARCHAR(255) NOT NULL,
    ADD CONSTRAINT fk_movie FOREIGN KEY (movie_id) REFERENCES movie(id);

CREATE TABLE messages (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          text VARCHAR(255) NOT NULL,
                          from_user VARCHAR(255) NOT NULL,
                          to_user VARCHAR(255) DEFAULT NULL
);