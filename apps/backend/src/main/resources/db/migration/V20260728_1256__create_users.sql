CREATE TABLE users (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    email text NOT NULL UNIQUE,
    email_verified boolean NOT NULL DEFAULT false,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT chk_users_email_normalized
                   CHECK ( email = lower(trim(email)) )
);

CREATE TABLE user_identities (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id bigint NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    provider text NOT NULL,
    provider_uid text,
    password_hash text,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT chk_user_identities_provider CHECK ( provider in ('LOCAL', 'GOOGLE')),

    CONSTRAINT chk_user_identities_credential
         CHECK (
             ( provider = 'LOCAL' AND password_hash IS NOT NULL AND provider_uid IS NULL )
             OR
             ( provider <> 'LOCAL' AND provider_uid IS NOT NULL AND password_hash IS NULL )
             ),

    CONSTRAINT uq_user_identities_provider UNIQUE (provider, provider_uid),

    CONSTRAINT uq_user_identities_user_provider UNIQUE (user_id, provider)
);
