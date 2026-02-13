CREATE TABLE todos
(
    id        INTEGER NOT NULL,
    userId    INTEGER,
    title     VARCHAR(255),
    completed BOOLEAN,
    CONSTRAINT pk_todos PRIMARY KEY (id)
);
-- Más TODOs (puedes generar estos datos desde JSONPlaceholder)
INSERT INTO todos (id, userId, title, completed) VALUES
                                                     (1, 4, 'suscipit qui totam', true),
                                                     (2, 4, 'voluptates eum voluptas et et', false),
                                                     (3, 5, 'consectetur id enim', false),
                                                     (4, 5, 'quia atque occaecati', true),
                                                     (5, 6, 'illo ratione beatae vitae numquam', false);