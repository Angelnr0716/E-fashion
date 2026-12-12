-- E-Fashion · Datos iniciales y registros de prueba realistas (PostgreSQL 16)
-- Nota: la contraseña de prueba para los usuarios semilla es "EFashion2026*" (hash BCrypt).
-- Cambiar las contraseñas de prueba al desplegar en producción (Paso 13 de la guía).

insert into usuarios (nombre, correo, password, rol, activo) values
    ('Administrador E-Fashion', 'admin@efashion.co', '$2a$10$/sLET5VhDddHcsOeSayOFee085./SJpiaobF0AJ3Xg9qwzscrUg/O', 'ADMIN', true),
    ('Laura Martínez', 'laura.martinez@correo.com', '$2a$10$/sLET5VhDddHcsOeSayOFee085./SJpiaobF0AJ3Xg9qwzscrUg/O', 'CLIENTE', true),
    ('Carlos Gómez', 'carlos.gomez@correo.com', '$2a$10$/sLET5VhDddHcsOeSayOFee085./SJpiaobF0AJ3Xg9qwzscrUg/O', 'CLIENTE', true);

insert into productos (codigo, nombre, descripcion, genero, tipo, talla, precio, existencias, imagen_url, activo) values
    ('EF-CAM-001', 'Camisa Oxford Slim Blanca', 'Camisa manga larga en algodón peinado corte slim fit.', 'M', 'CAMISA', 'M', 89900.00, 18, '/images/camisa-oxford-blanca.jpg', true),
    ('EF-CAM-002', 'Camisa Lino Casual Azul', 'Camisa fresca de lino ideal para clima cálido.', 'M', 'CAMISA', 'L', 105000.00, 12, '/images/camisa-lino-azul.jpg', true),
    ('EF-PAN-001', 'Pantalón Chino Beige', 'Pantalón chino en dril elástico de tiro medio.', 'M', 'PANTALON', '32', 129900.00, 15, '/images/pantalon-chino-beige.jpg', true),
    ('EF-PAN-002', 'Jean Wide Leg Tiro Alto', 'Jean clásico en denim azul medio corte amplio.', 'F', 'PANTALON', '28', 139900.00, 20, '/images/jean-wide-leg.jpg', true),
    ('EF-BLU-001', 'Blusa Satinada Champagne', 'Blusa manga corta en tela satinada fluida.', 'F', 'BLUSA', 'S', 79900.00, 14, '/images/blusa-satinada.jpg', true),
    ('EF-BLU-002', 'Blusa Camisera Popelina', 'Blusa ligera con botones frontales y cuello clásico.', 'F', 'BLUSA', 'M', 84900.00, 10, '/images/blusa-popelina.jpg', true),
    ('EF-FAL-001', 'Falda Midi Plisada Negra', 'Falda midi elegante con cintura elástica.', 'F', 'FALDA', 'S', 94900.00, 11, '/images/falda-midi-negra.jpg', true),
    ('EF-FAL-002', 'Falda Denim A-Line', 'Falda corta en denim azul oscuro con bolsillos.', 'F', 'FALDA', 'M', 89000.00, 9, '/images/falda-denim.jpg', true);

-- Carrito de ejemplo para Carlos Gómez
insert into carritos (id_usuario)
select id_usuario from usuarios where correo = 'carlos.gomez@correo.com';

insert into detalle_carrito (id_carrito, id_producto, cantidad)
select c.id_carrito, p.id_producto, 1
from carritos c
join usuarios u on u.id_usuario = c.id_usuario
join productos p on p.codigo = 'EF-CAM-001'
where u.correo = 'carlos.gomez@correo.com';

-- Dirección de envío y compra completada de ejemplo para Laura Martínez
insert into envios (id_usuario, ciudad, barrio, direccion, codigo_postal, telefono, activo)
select id_usuario, 'Cartagena', 'Bocagrande', 'Cra 2 # 8-45 Apto 402', '130001', '3001234567', true
from usuarios where correo = 'laura.martinez@correo.com';

insert into ventas (id_usuario, id_envio, fecha, total, estado)
select u.id_usuario, e.id_envio, timestamp '2026-12-08 15:30:00', 219800.00, 'PAGADA'
from usuarios u
join envios e on e.id_usuario = u.id_usuario
where u.correo = 'laura.martinez@correo.com';

insert into detalle_venta (id_venta, id_producto, cantidad, precio_unitario)
select v.id_venta, p.id_producto, 1, p.precio
from ventas v
join usuarios u on u.id_usuario = v.id_usuario
join productos p on p.codigo in ('EF-PAN-002', 'EF-BLU-001')
where u.correo = 'laura.martinez@correo.com';

insert into pagos (id_venta, metodo_pago, monto, estado, fecha)
select v.id_venta, 'PSE', 219800.00, 'APROBADO', timestamp '2026-12-08 15:31:00'
from ventas v
join usuarios u on u.id_usuario = v.id_usuario
where u.correo = 'laura.martinez@correo.com';

insert into facturas (id_venta, numero_factura, fecha_emision, total, estado)
select v.id_venta, 'FAC-2026-0001', timestamp '2026-12-08 15:31:05', 219800.00, 'EMITIDA'
from ventas v
join usuarios u on u.id_usuario = v.id_usuario
where u.correo = 'laura.martinez@correo.com';
