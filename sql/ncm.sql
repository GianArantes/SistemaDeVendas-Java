INSERT INTO public.ncm (id, codigo, descricao) VALUES
	('29607857-fc00-4207-973a-1a761d93ac05'::uuid, '38140090', 'Thinner e Diluente PU'),
	('c33b390a-4676-41d9-b146-4d7c52d7629b'::uuid, '27101230', 'Aguarrás'),
	('8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid, '27101919', 'Querosene'),
	('238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid, '34029090', 'Desengraxante')
ON CONFLICT (codigo) DO NOTHING;