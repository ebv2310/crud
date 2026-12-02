CREATE TABLE proyectos (
    id_proyecto NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre VARCHAR2(150) NOT NULL,
    presupuesto NUMBER(12,2) NOT NULL CHECK (presupuesto > 0),
    fecha_inicio DATE NOT NULL,
    id_departamento NUMBER NOT NULL,
    FOREIGN KEY (id_departamento)
        REFERENCES departamentos(id_departamento)
);
UPDATE funcionarios
SET salario = 900000
WHERE id_funcionario = 1;

COMMIT;
SELECT puesto, COUNT(*) AS cantidad
FROM funcionarios
GROUP BY puesto
HAVING COUNT(*) >= 2
ORDER BY cantidad DESC;


SELECT nombre, salario***
FROM funcionarios
WHERE salario > (
    SELECT AVG(salario)
    FROM funcionarios
)
ORDER BY salario DESC;

SELECT d.nombre,
       COUNT(f.id_funcionario) AS total
FROM departamentos d
LEFT JOIN funcionarios f
ON d.id_departamento = f.id_departamento
GROUP BY d.id_departamento, d.nombre
ORDER BY d.nombre ASC;

