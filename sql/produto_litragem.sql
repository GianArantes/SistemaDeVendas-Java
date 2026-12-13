INSERT INTO public.produto_litragem (nome) VALUES
	 ('900ML'),
	 ('5L'),
	 ('18L'),
	 ('50L'),
	 ('200L')
	 ON CONFLICT (nome) DO NOTHING;
