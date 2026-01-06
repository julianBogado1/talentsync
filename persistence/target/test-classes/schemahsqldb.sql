CREATE TABLE IF NOT EXISTS photos(
    id BIGSERIAL PRIMARY KEY,
    photo BINARY LARGE OBJECT
);

CREATE TABLE IF NOT EXISTS enterprise(
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    mission VARCHAR(500),
    e_values VARCHAR(500),
    photo_id BIGINT,
    creation_date DATE DEFAULT CURRENT_DATE,
    FOREIGN KEY (photo_id) REFERENCES photos(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS users(
    user_id SERIAL PRIMARY KEY,
    enterprise_id BIGINT NOT NULL,
    username VARCHAR(100) UNIQUE NOT NULL,
    user_email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    vac_left INT CHECK (vac_left >= 0),
    user_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    user_state INT,
    role INT,
    photo_id BIGINT,
    birthday DATE,
    job_title TEXT,
    bio TEXT,
    language_tag VARCHAR(5) NOT NULL DEFAULT 'en_US',
    user_area INTEGER DEFAULT 0,
    pending_evaluation BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE SET NULL,
    FOREIGN KEY (photo_id) REFERENCES photos(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS rooms(
                                id SERIAL PRIMARY KEY,
                                enterprise_id BIGINT,
                                building VARCHAR(100) NOT NULL,
                                name VARCHAR(100) NOT NULL,
                                floor INT CHECK (floor >= 0),
                                capacity INT CHECK (capacity > 0),
                                FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE,
                                UNIQUE (enterprise_id, name, building, floor)
    );
CREATE TABLE IF NOT EXISTS reservations(
                                           id SERIAL PRIMARY KEY,
                                           room_id BIGINT NOT NULL,
                                           user_id BIGINT NOT NULL,
                                           time_from TIMESTAMP NOT NULL,
                                           time_to TIMESTAMP NOT NULL,
                                           FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE,
                                            FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
                                            CHECK (time_from < time_to)
    );
CREATE TABLE IF NOT EXISTS vacations (
                                         vacation_id SERIAL PRIMARY KEY,
                                         user_id BIGINT,
                                         from_date DATE,
                                         to_date DATE,
                                         state int,
                                         FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS events(
                                     event_id BIGSERIAL primary key,
                                     room_id BIGINT NOT NULL,
                                     enterprise_id BIGINT NOT NULL,
                                     time_from timestamp NOT NULL,
                                     time_to timestamp NOT NULL,
                                     event_title TEXT CHECK ( length(event_title) < 50 ) NOT NULL,
                                     event_description TEXT CHECK ( length(event_description) < 100 ) NOT NULL,
                                     FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS event_participants(
                                                 event_id BIGINT NOT NULL,
                                                 user_id BIGINT NOT NULL,
                                                 attending BOOLEAN NOT NULL DEFAULT true,
                                                 PRIMARY KEY (event_id, user_id),
                                                 FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE,
                                                 FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS amenity_types(
                                            id SERIAL PRIMARY KEY,
                                            enterprise_id BIGINT NOT NULL,
                                            name TEXT NOT NULL CHECK ( length(name) < 100 ),
                                            UNIQUE (enterprise_id, name),
                                            FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS amenities(
                                        amenity_id BIGINT NOT NULL,
                                        room_id BIGINT NOT NULL,
                                        PRIMARY KEY (amenity_id, room_id),
                                        FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE,
                                        FOREIGN KEY (amenity_id) REFERENCES amenity_types(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS announcements(
                                            announcement_id SERIAL PRIMARY KEY,
                                            enterprise_id BIGINT NOT NULL,
                                            photo_id BIGINT,
                                            title TEXT NOT NULL CHECK ( length(title) < 100 ),
                                            description TEXT CHECK ( length(description) < 500 ),
                                            date timestamp NOT NULL,
                                            FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE,
                                            FOREIGN KEY (photo_id) REFERENCES photos(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS verification_tokens(
                                                  token_id SERIAL PRIMARY KEY,
                                                  token VARCHAR(255) NOT NULL UNIQUE,
                                                  user_id BIGINT NOT NULL,
                                                  expiry_date DATE NOT NULL,
                                                  enterprise_id BIGINT NOT NULL,
                                                  FOREIGN KEY ( user_id ) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS teams (
                                team_id BIGSERIAL PRIMARY KEY,
                                team_name VARCHAR(50),
                                team_description VARCHAR(255),
                                enterprise_id BIGINT,
                                FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS team_participants (
                                                 id BIGSERIAL PRIMARY KEY,
                                                 user_id BIGINT,
                                                 team_id BIGINT,
                                                 FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
                                                    FOREIGN KEY (team_id) REFERENCES teams(team_id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS self_evaluations (
                                                evaluation_id BIGSERIAL PRIMARY KEY,
                                                user_id BIGINT,
                                                performance INT CHECK(performance > 0 AND performance < 6),
                                                focus INT CHECK(focus > 0 AND focus < 6),
                                                communication INT CHECK(communication > 0 AND communication < 6),
                                                initiative INT CHECK(initiative > 0 AND initiative < 6),
                                                learning INT CHECK(learning > 0 AND learning < 6),
                                                climate INT CHECK(climate > 0 AND climate < 11),
                                                created_at TIMESTAMP NOT NULL,
                                                FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
    );