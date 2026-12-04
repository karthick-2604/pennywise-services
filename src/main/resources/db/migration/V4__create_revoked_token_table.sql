CREATE TABLE revoked_token(
	token_id VARCHAR(36) NOT NULL,
    expires_at TIMESTAMP(6) NOT NULL,
    revoked_at TIMESTAMP(6) NOT NULL,

    CONSTRAINT pk_revoked_token PRIMARY KEY (token_id),
    INDEX idx_revoked_token_expires_at (expires_at)
)