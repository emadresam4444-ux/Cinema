CREATE TABLE movies (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title VARCHAR(255),
    minutes INTEGER NOT NULL,
    rating VARCHAR(10)
);

CREATE TABLE halls (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(30),
    seats INTEGER NOT NULL
);

CREATE TABLE showtimes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    movie_id UUID NOT NULL REFERENCES movies(id),
    hall_id UUID NOT NULL REFERENCES halls(id),
    starts_at TIMESTAMP,
    price INTEGER NOT NULL
);

CREATE TABLE tickets (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    showtime_id UUID NOT NULL REFERENCES showtimes(id),
    seat VARCHAR(5),
    customer_name VARCHAR(255),
    booked_at TIMESTAMP
);

INSERT INTO movies (id, title, minutes, rating) VALUES
    ('8a6cc27c-4c11-4cf3-9e77-4a8759879a12', 'The Grand Adventure', 125, 'PG-13'),
    ('f6a8125d-e34f-44d0-9383-1d895b105df2', 'The Quiet Planet', 115, 'PG');

INSERT INTO halls (id, name, seats) VALUES
    ('c8d55404-e3c0-469f-90ef-21a4fe087195', 'Hall 1', 120),
    ('0376cbe8-2e6c-4b6c-9252-ff0de6114832', 'Hall 2', 80);

INSERT INTO showtimes (id, movie_id, hall_id, starts_at, price) VALUES
    ('29b73d04-1e1f-42c8-884a-5e86de1fa61f', '8a6cc27c-4c11-4cf3-9e77-4a8759879a12',
     'c8d55404-e3c0-469f-90ef-21a4fe087195', CURRENT_TIMESTAMP + INTERVAL '30 days', 150),
    ('da78a3f4-d720-41b8-ae41-aeeaf7b427aa', 'f6a8125d-e34f-44d0-9383-1d895b105df2',
     '0376cbe8-2e6c-4b6c-9252-ff0de6114832', CURRENT_TIMESTAMP + INTERVAL '31 days', 130);

INSERT INTO tickets (id, showtime_id, seat, customer_name, booked_at) VALUES
    ('3210a9ce-9698-4893-9aa4-a1f68eed8c81', '29b73d04-1e1f-42c8-884a-5e86de1fa61f',
     'C7', 'Sample Customer 1', CURRENT_TIMESTAMP),
    ('6a7b2c4f-1130-4d86-b0d3-68e9be49a725', '29b73d04-1e1f-42c8-884a-5e86de1fa61f',
     'C8', 'Sample Customer 2', CURRENT_TIMESTAMP);
