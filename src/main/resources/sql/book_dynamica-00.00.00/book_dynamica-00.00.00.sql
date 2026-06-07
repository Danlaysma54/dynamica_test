CREATE  SCHEMA IF NOT EXISTS book_dynamica;


CREATE TABLE book_dynamica.book (
                      isbn VARCHAR(13) PRIMARY KEY,
                      name TEXT NOT NULL,
                      author TEXT NOT NULL,
                      wtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                      utime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE book_dynamica.client (
                        id BIGSERIAL PRIMARY KEY,
                        name TEXT NOT NULL,
                        surname TEXT NOT NULL,
                        patronymic TEXT NOT NULL,
                        date_of_birth DATE NOT NULL,
                        wtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        utime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE book_dynamica.taken_book (
                            book_id varchar(13) NOT NULL,
                            client_id BIGINT NOT NULL,
                            wtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                            CONSTRAINT pk_taken_book PRIMARY KEY (book_id, client_id),

                            CONSTRAINT fk_taken_book_book FOREIGN KEY (book_id)
                                REFERENCES book_dynamica.book (isbn) ON DELETE CASCADE,
                            CONSTRAINT fk_taken_book_client FOREIGN KEY (client_id)
                                REFERENCES book_dynamica.client (id) ON DELETE CASCADE
);


CREATE OR REPLACE FUNCTION book_dynamica.update_utime_column()
RETURNS TRIGGER AS
'BEGIN
    NEW.utime = CURRENT_TIMESTAMP;
    RETURN NEW;
END'
LANGUAGE plpgsql;


CREATE TRIGGER trigger_update_book_utime
    BEFORE UPDATE ON book_dynamica.book
    FOR EACH ROW
    EXECUTE FUNCTION book_dynamica.update_utime_column();


CREATE TRIGGER trigger_update_client_utime
    BEFORE UPDATE ON book_dynamica.client
    FOR EACH ROW
    EXECUTE FUNCTION book_dynamica.update_utime_column();

CREATE INDEX IF NOT EXISTS idx_book_name ON book_dynamica.book(name);

CREATE INDEX IF NOT EXISTS idx_book_author ON book_dynamica.book(author);

CREATE INDEX IF NOT EXISTS idx_client_surname ON book_dynamica.client(surname);
