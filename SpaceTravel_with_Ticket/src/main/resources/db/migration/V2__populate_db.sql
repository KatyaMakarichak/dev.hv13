
INSERT INTO client(name) VALUES ('Alice'),('Bob'),('Charlie'),('Diana'),('Eve'),
('Frank'),('Grace'),('Hank'),('Ivy'),('Jack');

INSERT INTO planet(id, name) VALUES ('MARS','Mars'),('VEN','Venus'),('EARTH','Earth'),('JUP','Jupiter'),('SAT','Saturn');

INSERT INTO ticket(created_at, client_id, from_planet_id, to_planet_id) VALUES
(NOW(),1,'EARTH','MARS'),
(NOW(),2,'MARS','VEN'),
(NOW(),3,'VEN','EARTH'),
(NOW(),4,'EARTH','JUP'),
(NOW(),5,'SAT','EARTH'),
(NOW(),6,'EARTH','SAT'),
(NOW(),7,'MARS','EARTH'),
(NOW(),8,'VEN','JUP'),
(NOW(),9,'JUP','VEN'),
(NOW(),10,'SAT','MARS');
