-- liquibase formatted sql

-- changeset yar:2
CREATE TABLE public.users (
  id BIGINT NOT NULL,
  email VARCHAR(255) NOT NULL,
  password VARCHAR(255) NOT NULL,
  first_name VARCHAR(255) NOT NULL,
  last_name VARCHAR(255) NOT NULL,
  phone VARCHAR(255),
  role VARCHAR(255) NOT NULL,
  image VARCHAR(255),
  CONSTRAINT users_email_key UNIQUE(email)
)
WITH (oids = false);

COMMENT ON COLUMN public.users.id
IS 'идентификатор';

COMMENT ON COLUMN public.users.email
IS 'логин пользователя';

COMMENT ON COLUMN public.users.password
IS 'пароль пользователя';

COMMENT ON COLUMN public.users.first_name
IS 'имя пользователя';

COMMENT ON COLUMN public.users.last_name
IS 'фамилия пользователя';

COMMENT ON COLUMN public.users.phone
IS 'телефон пользователя';

COMMENT ON COLUMN public.users.role
IS 'роль пользователя';

COMMENT ON COLUMN public.users.image
IS 'аватар пользователя';

CREATE TABLE public.ads (
  id BIGINT NOT NULL,
  title VARCHAR(255) NOT NULL,
  price INTEGER NOT NULL,
  description VARCHAR(1000),
  image VARCHAR(255),
  author_id BIGINT NOT NULL
)
WITH (oids = false);

COMMENT ON COLUMN public.ads.id
IS 'идентификатор';

COMMENT ON COLUMN public.ads.title
IS 'заголовок';

COMMENT ON COLUMN public.ads.price
IS 'цена';

COMMENT ON COLUMN public.ads.description
IS 'объявление';

COMMENT ON COLUMN public.ads.image
IS 'картинка';

COMMENT ON COLUMN public.ads.author_id
IS 'id автора объявления';

CREATE TABLE public.comments (
  id BIGINT NOT NULL,
  text VARCHAR(1000) NOT NULL,
  created_at BIGINT NOT NULL,
  ad_id BIGINT NOT NULL,
  author_id BIGINT NOT NULL
)
WITH (oids = false);

COMMENT ON COLUMN public.comments.id
IS 'идентификатор';

COMMENT ON COLUMN public.comments.text
IS 'комментарий';

COMMENT ON COLUMN public.comments.created_at
IS 'дата и время создания';

COMMENT ON COLUMN public.comments.ad_id
IS 'id автора комментария';

COMMENT ON COLUMN public.comments.author_id
IS 'id автора комментария';

ALTER TABLE ads ADD CONSTRAINT fk_ads_author FOREIGN KEY (author_id) REFERENCES users(id);
ALTER TABLE comments ADD CONSTRAINT fk_comments_ad FOREIGN KEY (ad_id) REFERENCES ads(id);
ALTER TABLE comments ADD CONSTRAINT fk_comments_author FOREIGN KEY (author_id) REFERENCES users(id);


