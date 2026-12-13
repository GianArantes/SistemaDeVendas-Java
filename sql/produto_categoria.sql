INSERT INTO public.produto_categoria (nome) VALUES
	 ('THINNER'),
	 ('QUEROSENE'),
	 ('AGUARRÁS'),
	 ('DESENGRAXANTE')
	 ON CONFLICT (nome) DO NOTHING;
