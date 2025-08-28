INSERT INTO roles (role_name)
VALUES ('ROLE_ADMIN');

INSERT INTO roles (role_name)
VALUES ('ROLE_USER');

INSERT INTO users (username, identifier, password, enabled, role_name)
VALUES ('user', 'e27e3047-d558-4486-a977-9279f3a4871a', '{noop}password', true, 'ROLE_USER');