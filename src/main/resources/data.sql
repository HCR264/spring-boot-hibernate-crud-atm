INSERT INTO sucursales (nombre) VALUES
                                    ('Sucursal Centro'),
                                    ('Sucursal Norte'),
                                    ('Sucursal Norte');

INSERT INTO cajeros (numero, id_sucursal) VALUES
                                              ('ATM 001', 1),
                                              ('ATM 002', 1),
                                              ('ATM 003', 2),
                                              ('ATM 004', 3);

INSERT INTO efectivo (tipo, denominacion, cantidad, id_cajero) VALUES
                                                                   ('BILLETE', 1000.00, 2, 1),
                                                                   ('BILLETE', 500.00, 5, 1),
                                                                   ('BILLETE', 200.00, 10, 1),
                                                                   ('BILLETE', 100.00, 20, 1),
                                                                   ('BILLETE', 50.00, 30, 1),
                                                                   ('BILLETE', 20.00, 40, 1),
                                                                   ('MONEDA', 10.00, 50, 1),
                                                                   ('MONEDA', 5.00, 100, 1),
                                                                   ('MONEDA', 2.00, 200, 1),
                                                                   ('MONEDA', 1.00, 300, 1),
                                                                   ('MONEDA', 0.50, 100, 1);

INSERT INTO efectivo (tipo, denominacion, cantidad, id_cajero) VALUES
                                                                   ('BILLETE', 1000.00, 2, 2),
                                                                   ('BILLETE', 500.00, 5, 2),
                                                                   ('BILLETE', 200.00, 10, 2),
                                                                   ('BILLETE', 100.00, 20, 2),
                                                                   ('BILLETE', 50.00, 30, 2),
                                                                   ('BILLETE', 20.00, 40, 2),
                                                                   ('MONEDA', 10.00, 50, 2),
                                                                   ('MONEDA', 5.00, 100, 2),
                                                                   ('MONEDA', 2.00, 200, 2),
                                                                   ('MONEDA', 1.00, 300, 2),
                                                                   ('MONEDA', 0.50, 100, 2);

INSERT INTO efectivo (tipo, denominacion, cantidad, id_cajero) VALUES
                                                                   ('BILLETE', 1000.00, 2, 3),
                                                                   ('BILLETE', 500.00, 5, 3),
                                                                   ('BILLETE', 200.00, 10, 3),
                                                                   ('BILLETE', 100.00, 20, 3),
                                                                   ('BILLETE', 50.00, 30, 3),
                                                                   ('BILLETE', 20.00, 40, 3),
                                                                   ('MONEDA', 10.00, 50, 3),
                                                                   ('MONEDA', 5.00, 100, 3),
                                                                   ('MONEDA', 2.00, 200, 3),
                                                                   ('MONEDA', 1.00, 300, 3),
                                                                   ('MONEDA', 0.50, 100, 3);

INSERT INTO efectivo (tipo, denominacion, cantidad, id_cajero) VALUES
                                                                   ('BILLETE', 1000.00, 2, 4),
                                                                   ('BILLETE', 500.00, 5, 4),
                                                                   ('BILLETE', 200.00, 10, 4),
                                                                   ('BILLETE', 100.00, 20, 4),
                                                                   ('BILLETE', 50.00, 30, 4),
                                                                   ('BILLETE', 20.00, 40, 4),
                                                                   ('MONEDA', 10.00, 50, 4),
                                                                   ('MONEDA', 5.00, 100, 4),
                                                                   ('MONEDA', 2.00, 200, 4),
                                                                   ('MONEDA', 1.00, 300, 4),
                                                                   ('MONEDA', 0.50, 100, 4);