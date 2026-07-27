-- ============================================
-- ENTRENADORES
-- ============================================

INSERT INTO entrenadores (nombre)
SELECT 'Ash Ketchum'
WHERE NOT EXISTS (
    SELECT 1
    FROM entrenadores
    WHERE nombre = 'Ash Ketchum'
);

INSERT INTO entrenadores (nombre)
SELECT 'Misty'
WHERE NOT EXISTS (
    SELECT 1
    FROM entrenadores
    WHERE nombre = 'Misty'
);

INSERT INTO entrenadores (nombre)
SELECT 'Brock'
WHERE NOT EXISTS (
    SELECT 1
    FROM entrenadores
    WHERE nombre = 'Brock'
);

-- ============================================
-- POKÉMON DE ASH
-- ============================================

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Pikachu',
    'Eléctrico',
    25,
    '2026-01-10',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Ash Ketchum'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Pikachu'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Charizard',
    'Fuego',
    36,
    '2026-01-15',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Ash Ketchum'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Charizard'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Bulbasaur',
    'Planta',
    18,
    '2026-02-01',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Ash Ketchum'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Bulbasaur'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Squirtle',
    'Agua',
    17,
    '2026-02-05',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Ash Ketchum'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Squirtle'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Pidgeotto',
    'Volador',
    22,
    '2026-02-15',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Ash Ketchum'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Pidgeotto'
);

-- ============================================
-- POKÉMON DE MISTY
-- ============================================

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Staryu',
    'Agua',
    20,
    '2026-03-01',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Misty'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Staryu'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Starmie',
    'Agua',
    30,
    '2026-03-03',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Misty'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Starmie'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Psyduck',
    'Agua',
    15,
    '2026-03-10',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Misty'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Psyduck'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Goldeen',
    'Agua',
    16,
    '2026-03-15',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Misty'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Goldeen'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Horsea',
    'Agua',
    14,
    '2026-03-20',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Misty'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Horsea'
);

-- ============================================
-- POKÉMON DE BROCK
-- ============================================

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Onix',
    'Roca',
    28,
    '2026-04-01',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Brock'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Onix'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Geodude',
    'Roca',
    19,
    '2026-04-03',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Brock'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Geodude'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Zubat',
    'Veneno',
    17,
    '2026-04-10',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Brock'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Zubat'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Vulpix',
    'Fuego',
    21,
    '2026-04-15',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Brock'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Vulpix'
);

INSERT INTO pokemones (
    nombre,
    tipo,
    nivel,
    fecha_captura,
    entrenador_id
)
SELECT
    'Crobat',
    'Veneno',
    32,
    '2026-04-20',
    e.id
FROM entrenadores e
WHERE e.nombre = 'Brock'
AND NOT EXISTS (
    SELECT 1 FROM pokemones WHERE nombre = 'Crobat'
);