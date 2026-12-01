CREATE TABLE IF NOT EXISTS livres (
    id INTEGER PRIMARY KEY,
    titre TEXT NOT NULL CHECK (length(trim(titre)) > 0),
    auteur TEXT NOT NULL CHECK (length(trim(auteur)) > 0),
    lu INTEGER NOT NULL DEFAULT 0 CHECK (lu IN (0, 1))
) STRICT;
