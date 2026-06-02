-- insertar muestra
INSERT INTO MUESTRAS_FORENSES (ID, CODIGO_CASO, TIPO_MUESTRA, FECHA_RECOGIDA, ESTADO_CUSTODIA, FK_CENTRO_ID, AUTOR_EXAMEN) VALUES (?, ?, ?, ?, ?, ?, 'ROMAN_CHORNOBAI_DAM2')

-- listar muestras
SELECT m.id, m.codigo_caso, m.tipo_muestra, m.fecha_recogida, m.estado_custodia, " +
                "c.id AS cid, c.nombre AS cnombre, c.pais AS cpais, c.nivel_seguridad AS cnivel, " +
                "i.id AS iid, i.adn_positivo, i.nivel_riesgo, i.conclusion " +
                "FROM MUESTRAS_FORENSES m " +
                "LEFT JOIN CENTROS_FORENSES c ON m.fk_centro_id = c.id " +
                "LEFT JOIN INFORMES_FORENSES i ON m.id = i.fk_muestra_id

-- buscar muestra por ID
SELECT m.id, m.codigo_caso, m.tipo_muestra, m.fecha_recogida, m.estado_custodia, " +
                "c.id AS cid, c.nombre AS cnombre, c.pais AS cpais, c.nivel_seguridad AS cnivel, " +
                "i.id AS iid, i.adn_positivo, i.nivel_riesgo, i.conclusion " +
                "FROM MUESTRAS_FORENSES m " +
                "LEFT JOIN CENTROS_FORENSES c ON m.fk_centro_id = c.id " +
                "LEFT JOIN INFORMES_FORENSES i ON m.id = i.fk_muestra_id " +
                "WHERE m.id = ?


-- buscar Muestra Por Centro
SELECT m.id, m.codigo_caso, m.tipo_muestra, m.fecha_recogida, m.estado_custodia, " +
                "c.id AS cid, c.nombre AS cnombre, c.pais AS cpais, c.nivel_seguridad AS cnivel, " +
                "i.id AS iid, i.adn_positivo, i.nivel_riesgo, i.conclusion " +
                "FROM MUESTRAS_FORENSES m " +
                "LEFT JOIN CENTROS_FORENSES c ON m.fk_centro_id = c.id " +
                "LEFT JOIN INFORMES_FORENSES i ON m.id = i.fk_muestra_id " +
                "WHERE m.fk_centro_id = ?