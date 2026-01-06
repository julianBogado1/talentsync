
CREATE TABLE IF NOT EXISTS photos(
                       id bigserial primary key,
                       photo BYTEA
);

CREATE TABLE IF NOT EXISTS enterprise(
                           id bigserial primary key,
                           name text CHECK ( length(name) < 100 ) UNIQUE NOT NULL,
                           mission text CHECK ( length(mission) < 500 ),
                           e_values text CHECK ( length(e_values) < 500 ),
                           photo_id bigserial,
                           creation_date DATE DEFAULT CURRENT_DATE,
                           FOREIGN KEY ( photo_id ) REFERENCES photos(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS users(
                      user_id bigserial primary key,
                      enterprise_id bigserial NOT NULL,
                      username text CHECK ( length(username) < 100 ) UNIQUE NOT NULL,
                      user_email text UNIQUE NOT NULL,
                      password text NOT NULL,
                      vac_left int CHECK ( vac_left >= 0 ),
                      birthday DATE,
                      job_title TEXT,
                      bio TEXT,
                      user_enabled BOOLEAN NOT NULL DEFAULT FALSE,
                      role int,
                      user_state int,
                      user_area INTEGER DEFAULT 0,
                      photo_id BIGINT REFERENCES photos(id) ON DELETE CASCADE,
                      language_tag VARCHAR(5) NOT NULL DEFAULT 'en_US',
                      FOREIGN KEY ( enterprise_id ) REFERENCES enterprise(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS verification_tokens(
                            token_id BIGSERIAL PRIMARY KEY,
                            token VARCHAR(255) NOT NULL UNIQUE,
                            user_id BIGSERIAL NOT NULL,
                            expiry_date DATE NOT NULL,
                            enterprise_id BIGSERIAL NOT NULL,
                            FOREIGN KEY ( user_id ) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS rooms(
                      id bigserial PRIMARY KEY ,
                      enterprise_id bigserial,
                      building text CHECK ( length(building) < 100 ) NOT NULL,
                      name text CHECK ( length(name) < 100 ) NOT NULL,
                      floor int CHECK ( floor >= 0 ),
                      capacity int CHECK ( capacity > 0 ),
                      UNIQUE (enterprise_id, name, building, floor),
                      FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE

);

CREATE TABLE IF NOT EXISTS reservations(
                                           id bigserial primary key,
                                           room_id bigserial,
                                           user_id bigserial,
                                           time_from timestamp NOT NULL,
                                           time_to timestamp NOT NULL,
                                           FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE,
                                           FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS vacations (
        vacation_id BIGSERIAL PRIMARY KEY,
        user_id BIGSERIAL,
        from_date DATE,
        to_date DATE,
        state int,
        FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS events(
    event_id bigserial primary key,
    room_id bigserial NOT NULL,
    enterprise_id bigserial NOT NULL,
    time_from timestamp NOT NULL,
    time_to timestamp NOT NULL,
    event_title text CHECK ( length(event_title) < 99 ) NOT NULL,
    event_description text CHECK ( length(event_description) < 500 ) NOT NULL,
    FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS event_participants(
    event_id bigserial NOT NULL,
    user_id bigserial NOT NULL,
    attending BOOLEAN NOT NULL DEFAULT true,
    PRIMARY KEY (event_id, user_id),
    FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS amenity_types(
    id bigserial PRIMARY KEY,
    enterprise_id bigserial,
    name text NOT NULL CHECK ( length(name) < 100 ),
    UNIQUE (enterprise_id, name),
    FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS amenities(
    amenity_id bigserial NOT NULL,
    room_id bigserial NOT NULL,
    PRIMARY KEY (amenity_id, room_id),
    FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE,
    FOREIGN KEY (amenity_id) REFERENCES amenity_types(id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS announcements(
    announcement_id bigserial PRIMARY KEY,
    enterprise_id bigserial NOT NULL,
    photo_id bigserial,
    title text NOT NULL CHECK ( length(title) < 100 ),
    description text CHECK ( length(description) < 500 ),
    date timestamp NOT NULL,
    FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE,
    FOREIGN KEY (photo_id) REFERENCES photos(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS teams (
    team_id BIGSERIAL PRIMARY KEY,
    team_name TEXT CHECK (length(team_name) < 50),
    team_description TEXT CHECK (length(team_description) < 255),
    enterprise_id BIGSERIAL,
    FOREIGN KEY (enterprise_id) REFERENCES enterprise(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS team_participants (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGSERIAL,
    team_id BIGSERIAL,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (team_id) REFERENCES teams(team_id)
);

CREATE TABLE IF NOT EXISTS self_evaluations (
    evaluation_id BIGSERIAL PRIMARY KEY,
    user_id BIGSERIAL,
    performance INT CHECK(performance > 0 AND performance < 6),
    focus INT CHECK(focus > 0 AND focus < 6),
    communication INT CHECK(communication > 0 AND communication < 6),
    initiative INT CHECK(initiative > 0 AND initiative < 6),
    learning INT CHECK(learning > 0 AND learning < 6),
    climate INT CHECK(climate > 0 AND climate < 11),
    created_at TIMESTAMP NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);


-- ALTER TABLE photos DROP COLUMN photo;
-- ALTER TABLE users ADD COLUMN user_enabled BOOLEAN NOT NULL DEFAULT FALSE;
-- ALTER TABLE users ADD COLUMN role int;
-- ALTER TABLE users ADD COLUMN user_state int;
-- ALTER TABLE photos ADD COLUMN photo BYTEA;
-- ALTER TABLE photos DROP COLUMN metadata, DROP COLUMN description;
-- ALTER TABLE verification_tokens ADD COLUMN enterprise_id BIGSERIAL NOT NULL;
-- ALTER TABLE users
--     ADD COLUMN photo_id BIGINT REFERENCES photos(id) ON DELETE CASCADE,
--     ADD COLUMN birthday DATE,
--     ADD COLUMN job_title TEXT,
--    ADD COLUMN bio TEXT


-- ALTER TABLE events ADD COLUMN enterprise_id BIGSERIAL NOT NULL;
-- ALTER TABLE enterprise ADD COLUMN creation_date DATE DEFAULT CURRENT_DATE;
-- To add the column language_tag and for it to be not null add a default, if users already exist
-- ALTER TABLE users ADD COLUMN language_tag VARCHAR(5) DEFAULT 'en_US';
--
-- ALTER TABLE users ADD COLUMN user_area INTEGER DEFAULT 0;
--
-- ALTER TABLE amenities
-- ADD CONSTRAINT pk_amenities PRIMARY KEY (amenity_id, room_id);
--
-- ALTER TABLE users ADD COLUMN pending_evaluation BOOLEAN NOT NULL DEFAULT FALSE;

-- ALTER TABLE amenity_types
-- ALTER COLUMN name SET NOT NULL;
--
-- ALTER TABLE amenity_types
--     ALTER COLUMN enterprise_id SET NOT NULL;
--
-- ALTER TABLE rooms
-- DROP COLUMN occupied;
--
-- ALTER TABLE amenities
--     ALTER COLUMN amenity_id SET NOT NULL;
--  ALTER TABLE amenities
--     ALTER COLUMN room_id SET NOT NULL;
-- ALTER TABLE announcements
-- ALTER COLUMN title SET NOT NULL;
-- ALTER TABLE announcements
-- ALTER COLUMN enterprise_id SET NOT NULL;
--
-- ALTER TABLE enterprise
-- ALTER COLUMN name SET NOT NULL;
--
-- ALTER TABLE events
-- ALTER COLUMN room_id SET NOT NULL;
-- ALTER TABLE events
-- ALTER COLUMN enterprise_id SET NOT NULL;
-- ALTER TABLE events
-- ALTER COLUMN event_title SET NOT NULL;
-- ALTER TABLE events
-- ALTER COLUMN event_description SET NOT NULL;
--
-- ALTER TABLE users
-- ALTER COLUMN enterprise_id SET NOT NULL,
-- ALTER COLUMN username SET NOT NULL,
-- ALTER COLUMN user_email SET NOT NULL,
-- ALTER COLUMN password SET NOT NULL;
--
-- ALTER TABLE rooms
-- ALTER COLUMN building SET NOT NULL,
-- ALTER COLUMN name SET NOT NULL;
--
-- ALTER TABLE event_participants
-- ALTER COLUMN event_id SET NOT NULL,
-- ALTER COLUMN user_id SET NOT NULL;
--
-- ALTER TABLE event_participants ADD COLUMN attending BOOLEAN;
-- UPDATE event_participants SET attending = TRUE WHERE attending IS NULL;
-- ALTER TABLE event_participants ALTER COLUMN attending SET NOT NULL;
-- ALTER TABLE event_participants ALTER COLUMN attending SET DEFAULT TRUE;

-- <-------------------- NEW ALTERS ------------------------>