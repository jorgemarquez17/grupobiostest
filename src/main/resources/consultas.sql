--consulta orden mas nueva del paciente mas viejo
SELECT o.*
FROM orden o
WHERE o.paciente_id = (
    SELECT paciente_id
    FROM orden
    GROUP BY paciente_id
    ORDER BY MIN(fecha_orden) ASC
    LIMIT 1
)
ORDER BY o.fecha_orden DESC
LIMIT 1;

--numero de ordenenes

SELECT count(*) FROM orden o;