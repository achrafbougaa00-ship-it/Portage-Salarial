-- Ajout des contraintes et valeurs par défaut pour l'inscription consultant

-- Contrainte d'unicité sur l'email
ALTER TABLE users
    ADD CONSTRAINT uq_users_email UNIQUE (email);

-- Valeur par défaut pour le rôle CONSULTANT
ALTER TABLE users
    ALTER COLUMN role SET DEFAULT 'CONSULTANT';

-- Valeur par défaut pour actif = false
ALTER TABLE users
    ALTER COLUMN actif SET DEFAULT false;
