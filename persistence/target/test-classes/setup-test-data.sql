
DELETE FROM self_evaluations;
DELETE FROM team_participants;
DELETE FROM event_participants;
DELETE FROM vacations;
DELETE FROM event_participants;
DELETE FROM reservations;
DELETE FROM amenities;
DELETE FROM announcements;
DELETE FROM events;
DELETE FROM rooms;
DELETE FROM users;
DELETE FROM teams;
DELETE FROM amenity_types;
DELETE FROM enterprise;
DELETE FROM photos;


ALTER SEQUENCE users_user_id_seq RESTART WITH 1;
ALTER SEQUENCE rooms_id_seq RESTART WITH 1;
ALTER SEQUENCE amenities_id_seq RESTART WITH 1;
ALTER SEQUENCE announcement_id_seq RESTART WITH 1;
ALTER SEQUENCE photos_id_seq RESTART WITH 1;
ALTER SEQUENCE enterprise_id_seq RESTART WITH 1;
ALTER SEQUENCE events_event_id_seq RESTART WITH 1;
ALTER SEQUENCE reservations_id_seq RESTART WITH 1;

INSERT INTO photos (id, photo) VALUES (32, NULL);

INSERT INTO enterprise (id, name, mission, e_values, photo_id, creation_date)
VALUES (next value for enterprise_id_seq, 'AAA', 'build1', 'work1', 32, CURRENT_DATE),
       (next value for enterprise_id_seq, 'BBB', 'build2', 'work2', 32, CURRENT_DATE),
       (next value for enterprise_id_seq, 'CCC', 'build3', 'work3', 32, CURRENT_DATE),
       (next value for enterprise_id_seq, 'DDD', 'build4', 'work4', 32, CURRENT_DATE),
       (next value for enterprise_id_seq, 'EEE', 'build5', 'work5', 32, CURRENT_DATE),
       (next value for enterprise_id_seq, 'FFF', 'build6', 'work6', 32, CURRENT_DATE);

INSERT INTO users (user_id, enterprise_id, username, user_email, password, vac_left, user_enabled, user_state, role, birthday,user_area, language_tag, pending_evaluation)
VALUES (next value for users_user_id_seq, 1, 'user1', 'email1', 'pass', 5, true, 2, 2, '1990-05-15',6, 'en_US', true),
       (next value for users_user_id_seq, 1, 'user2', 'email2', 'pass', 5, true, 2, 2, '1991-06-15', 2,'en_US', true),
        (next value for users_user_id_seq, 1, 'user3', 'email3', 'pass', 5, true, 0, 2, '1992-07-15',1,'en_US', false),
       (next value for users_user_id_seq, 2, 'user4', 'email4', 'pass', 5, true, 0, 2, '1995-08-15', 4,'en_US', false),
       (next value for users_user_id_seq, 1, 'user5', 'email5', 'pass', 5, true, 1, 2, '1989-09-15', 3,'en_US', false),
       (next value for users_user_id_seq, 1, 'user6', 'email6', 'pass', 5, true, 2, 2, '1990-01-15', 2,'en_US', false),
       (next value for users_user_id_seq, 2, 'user7', 'email7', 'pass', 5, true, 0, 2, '1991-07-15', 1,'en_US', false),
       (next value for users_user_id_seq, 2, 'user8', 'email8', 'pass', 5, true, 0, 2, '1991-05-15', 1,'en_US', true),
       (next value for users_user_id_seq, 2, 'user9', 'email9', 'pass', 5, true, 0, 2, '1990-06-15', 1,'en_US', false),
       (next value for users_user_id_seq, 1, 'user10', 'email10', 'pass', 5, true, 0, 2, '1990-03-25', 3,'en_US',true),
       (next value for users_user_id_seq, 1, 'user11', 'email11', 'pass', 5, true, 1, 2, '1991-06-05', 2,'en_US',false),
       (next value for users_user_id_seq, 1, 'user12', 'email12', 'pass', 5, true, 1, 2, '1991-09-27', 1,'en_US',true),
       (next value for users_user_id_seq, 1, 'user13', 'email13', 'pass', 5, true, 1, 2, '1990-01-15', 2,'en_US',true),
       (next value for users_user_id_seq, 1, 'user14', 'email14', 'pass', 5, true, 0, 2, '1990-02-13', 4,'en_US',false),
       (next value for users_user_id_seq, 2, 'user15', 'email15', 'pass', 5, true, 2, 2, '1990-09-07', 5,'en_US',false),
       (next value for users_user_id_seq, 2, 'user16', 'email16', 'pass', 5, true, 2, 2, '1990-10-20', 5,'en_US',true),
       (next value for users_user_id_seq, 2, 'user17', 'email17', 'pass', 5, true, 2, 2, '1991-09-21', 6,'en_US',false),
       (next value for users_user_id_seq, 2, 'user18', 'email18', 'pass', 5, true, 1, 2, '1991-07-01', 6,'en_US',true),
       (next value for users_user_id_seq, 2, 'user19', 'email19', 'pass', 5, true, 2, 2, '1990-11-11', 5,'en_US',false),
       (next value for users_user_id_seq, 1, 'user20', 'email20', 'pass', 5, true, 2, 2, '1990-12-31', 4,'en_US',false),
       (next value for users_user_id_seq, 1, 'user21', 'email21', 'pass', 5, true, 1, 2, '1990-08-18', 4,'en_US',false),
       (next value for users_user_id_seq, 2, 'user22', 'email22', 'pass', 5, true, 0, 2, '1990-03-11', 2,'en_US',false),
       (next value for users_user_id_seq, 2, 'user23', 'email23', 'pass', 5, true, 0, 2, '1990-04-29', 2,'en_US',false),
       (next value for users_user_id_seq, 2, 'user24', 'email24', 'pass', 5, true, 0, 2, '1990-02-10', 3,'en_US',false),
       (next value for users_user_id_seq, 3, 'user25', 'email25', 'pass', 5, true, 0, 2, '1990-01-2', 3,'en_US', false),
       (next value for users_user_id_seq, 1, 'user26', 'email26', 'pass', 5, true, 0, 2, '0030-12-25', 1,'en_US', false),
       (next value for users_user_id_seq, 1, 'user27', 'email27', 'pass', 5, false, 0, 2, '2002-01-02', 4,'en_US', false),
       (next value for users_user_id_seq, 1, 'user28', 'email28', 'pass', 5, false, 0, 2, '2002-01-03', 1,'en_US', false),
       (next value for users_user_id_seq, 1, 'user29', 'email29', 'pass', 5, true, 0, 2, '2000-02-29', 2,'en_US', false),
       (next value for users_user_id_seq, 3, 'user30', 'email30', 'pass', 5, true, 0, 2, '2000-04-14', 2,'en_US', false),
       (next value for users_user_id_seq, 4, 'user31', 'email31', 'pass', 5, true, 0, 2, '2000-02-09', 2,'en_US', true),
       (next value for users_user_id_seq, 4, 'user32', 'email32', 'pass', 5, true, 0, 2, '2000-08-14', 2,'en_US', true),
       (next value for users_user_id_seq, 6, 'user33', 'email33', 'pass', 5, true, 0, 2, '2000-08-15', 2,'en_US', false),
       (next value for users_user_id_seq, 6, 'user34', 'email34', 'pass', 5, true, 0, 2, '2000-08-16', 2,'en_US', false);

INSERT INTO amenity_types (id, enterprise_id, name) VALUES
        (next value for amenities_id_seq, 1, 'inodoro'),
        (next value for amenities_id_seq, 1, 'linterna'),
        (next value for amenities_id_seq, 2, 'baño'),
        (next value for amenities_id_seq, 1, 'repisa');

INSERT INTO rooms (id, enterprise_id, building, name, floor, capacity)
VALUES (next value for rooms_id_seq, 1, 'Madero', 'Sala 1', 1, 10),
       (next value for rooms_id_seq, 1, 'Madero', 'Sala 1', 0, 10),
       (next value for rooms_id_seq, 1, 'Financiero', 'Sala 1', 0, 10),
       (next value for rooms_id_seq, 2, 'Madero', 'Sala 1', 0, 10),
       (next value for rooms_id_seq, 2, 'Madero', 'Sala 2', 0, 10);

-- Now insert amenities after both amenity_types and rooms exist
INSERT INTO amenities (amenity_id, room_id) VALUES
       (1, 3),
       (1, 2),
       (1, 1),
       (2, 1),
       (2, 3);

INSERT INTO reservations (id, room_id, user_id, time_from, time_to) VALUES
       (next value for reservations_id_seq, 1, 1, '2017-01-01 10:00:00', '2017-01-01 11:00:00'),
       (next value for reservations_id_seq, 1, 2, '2017-01-01 16:00:00', '2017-01-01 17:00:00'),
       (next value for reservations_id_seq, 1, 1, '2017-01-03 10:00:00', '2017-01-01 11:00:00'),
       (next value for reservations_id_seq, 1, 1, '2017-01-04 10:00:00', '2017-01-01 11:00:00'),
       (next value for reservations_id_seq, 1, 1, '2017-01-05 10:00:00', '2017-01-01 11:00:00'),
       (next value for reservations_id_seq, 1, 2, '2017-02-01 11:00:00', '2017-02-01 12:00:00'),
       (next value for reservations_id_seq, 1, 2, '2017-02-02 11:00:00', '2017-02-02 12:00:00'),
       (next value for reservations_id_seq, 1, 2, '2017-02-03 11:00:00', '2017-02-03 12:00:00'),
       (next value for reservations_id_seq, 1, 2, '2017-02-04 11:00:00', '2017-02-04 12:00:00');

INSERT INTO events (event_id, room_id, enterprise_id, time_from, time_to, event_title, event_description) VALUES
        (next value for events_event_id_seq, 1, 1, '2017-01-01 13:00:00', '2017-01-01 14:00:00', 'test1', 'test'),
        (next value for events_event_id_seq, 1, 1, '2017-01-01 8:00:00', '2017-01-01 10:00:00', 'test2', 'test'),
        (next value for events_event_id_seq, 1, 1, '2017-01-01 22:00:00', '2017-01-01 23:00:00', 'test3', 'test'),
        (next value for events_event_id_seq, 1, 1, '2017-06-01 10:00:00', '2017-06-01 11:00:00', 'test4', 'test');

INSERT INTO event_participants (event_id, user_id, attending) VALUES
       (1, 3, true),
       (1, 2, true),
       (2, 1, true),
       (3, 1, true),
       (4, 1, true);

INSERT INTO vacations (vacation_id, user_id, from_date, to_date, state) VALUES
            (1, 1, '1990-05-15', '1990-05-17', 0),
            (2, 1, '1990-05-01', '1990-05-03', 0),
            (3, 1, '2025-11-01', '2025-11-02', 1),
            (4, 2, '2025-05-10', '2025-05-11', 0),
            (5, 1, '2025-08-05', '2025-08-06', 1),
            (6, 1, '2025-03-10', '2025-03-11', 0),
            (7, 2, '2025-07-01', '2025-07-02', 2),
            (8, 2, '2025-09-20', '2025-09-21', 2),
            (9, 1, '2025-08-07', '2025-08-08', 1),
            (10, 2, '2025-08-26', '2025-08-27', 1),
            (11, 31, '2025-06-27', '2025-06-28', 0),
            (12, 32, '2025-12-26', '2025-12-30', 0);

INSERT INTO teams (team_id, team_name, team_description, enterprise_id)
VALUES
    (1, 'Team Alpha', 'Focused on product development', 1),
    (2, 'Team Omega', 'Handles internal operations', 1),
    (3, 'Team Beta', 'Handles marketing strategy', 2);

INSERT INTO team_participants (id, user_id, team_id)
VALUES
    (1, 1, 1), (2, 2, 1), (3,3, 1),
    (4, 4, 2), (5, 5, 2), (6, 6, 2),
    (7, 7, 3), (8, 8, 3), (9, 9, 3);

INSERT INTO self_evaluations (evaluation_id, user_id, performance, focus, communication, initiative, learning, climate, created_at)
VALUES
    (1,1, 3, 4, 5, 2, 4, 7, CURRENT_DATE),
    (3,1, 2, 5, 3, 4, 3, 9, CURRENT_DATE),
    (4,2, 1, 4, 5, 5, 2, 8, CURRENT_DATE),
    (5,8, 6, 5, 4, 3, 4, 7, CURRENT_DATE),
    (6,10, 10, 4, 3, 4, 5, 6, CURRENT_DATE),
    (7,12, 12, 3, 5, 4, 4, 9, CURRENT_DATE),
    (8,13, 13, 5, 4, 3, 5, 8, CURRENT_DATE),
    (9,16, 16, 3, 4, 5, 4, 7, CURRENT_DATE),
    (10,18, 18, 4, 5, 2, 3, 6, CURRENT_DATE),
    (11,2, 20, 5, 3, 4, 5, 9, CURRENT_DATE),
    (12,8, 21, 3, 5, 4, 3, 8, CURRENT_DATE),
    (13,10, 23, 4, 4, 5, 2, 7, CURRENT_DATE),
    (14,12, 25, 5, 3, 4, 4, 6, CURRENT_DATE),
    (15,13, 26, 4, 5, 3, 5, 9, CURRENT_DATE),
    (16,16, 29, 3, 4, 5, 4, 8, CURRENT_DATE);

INSERT INTO announcements (announcement_id, enterprise_id, photo_id, title, description, date) VALUES
    (next value for announcement_id_seq, 1, 32, 'New Product Launch', 'We are excited to announce the launch of our latest product. Stay tuned!', CURRENT_DATE),
    (next value for announcement_id_seq, 1, 32, 'Hiring Alert', 'Looking for talented individuals to join our team. Apply now!', CURRENT_DATE),
    (next value for announcement_id_seq, 2, 32, 'Company Milestone', 'Celebrating 10 years of success! Thank you for being part of our journey.', CURRENT_DATE),
    (next value for announcement_id_seq, 4, 32, 'Special Promotion', 'Exclusive discount available for our loyal customers. Don’t miss out!', CURRENT_DATE),
    (next value for announcement_id_seq, 6, 32, 'Upcoming Event', 'Join us for an exciting networking event. RSVP now!', CURRENT_DATE),
    (next value for announcement_id_seq, 1, 32, 'New Building', 'Join us on the of our new building!', CURRENT_DATE),
    (next value for announcement_id_seq, 1, 32, 'Gifts', 'Find your free gift at our entry table', CURRENT_DATE);
