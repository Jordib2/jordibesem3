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
                                   cinema_room_id BIGINT NOT NULL,
                                   movie_id BIGINT NOT NULL,
                                   PRIMARY KEY (cinema_room_id, movie_id),
                                   FOREIGN KEY (cinema_room_id) REFERENCES cinema_room(id),
                                   FOREIGN KEY (movie_id) REFERENCES movie(id)
);