INSERT INTO public.ncm (id, codigo, descricao) VALUES
	('29607857-fc00-4207-973a-1a761d93ac05'::uuid, '38140090', 'Thinner e Diluente PU'),
	('c33b390a-4676-41d9-b146-4d7c52d7629b'::uuid, '27101230', 'Aguarrás'),
	('8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid, '27101919', 'Querosene'),
	('238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid, '34029090', 'Desengraxante')
ON CONFLICT (codigo) DO NOTHING;
INSERT INTO public.ncm_aliquota_estado (id,aliquota,estado,ncm_id) VALUES
	 ('905a06d4-ca7b-4aa0-9400-42cf6fe2fa62'::uuid,23.29,'AL','238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid),
	 ('a3188fea-30a3-4d51-aa5b-56bfb7903bcc'::uuid,18.31,'AM','238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid),
	 ('ca08ac02-c7be-4387-a40a-1de8e1ce0ae2'::uuid,23.29,'DF','238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid),
	 ('bcef059f-b523-4b73-8232-e2995a20eee5'::uuid,19.83,'ES','238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid),
	 ('51021165-05d7-43e1-b37b-ae489a55179c'::uuid,22.89,'MS','238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid),
	 ('d4f34cb5-dd9e-4b72-a4dd-b1cc531f1854'::uuid,15.21,'MG','238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid),
	 ('3d769bb2-94f7-4d58-9f98-3215bee4b9cc'::uuid,23.49,'AC','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('3c4ed6c8-ef00-4db7-a218-32c622fb0b7d'::uuid,23.23,'AL','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('6fa67e97-3618-4db7-89f7-a693dd2ab24d'::uuid,19.54,'AM','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('ae3f1757-a91b-456c-99d6-1944c38afe7d'::uuid,26.52,'BA','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid)
	 ON CONFLICT (id) DO NOTHING;
INSERT INTO public.ncm_aliquota_estado (id,aliquota,estado,ncm_id) VALUES
	 ('7bf0a8ce-ca1f-4692-ba57-645e8d0492e2'::uuid,48.78,'CE','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('af9acc3a-f463-4aac-8811-da50d9a0f886'::uuid,25.50,'DF','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('e1840394-e68f-4715-bc7d-038693161774'::uuid,19.63,'ES','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('28e73af4-3541-481b-be77-04b9c5c7cd3b'::uuid,21.36,'GO','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('831ba9e3-8d75-41d7-a026-8f60c18d76fd'::uuid,27.10,'MA','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('b8173167-bce1-4bde-a686-22c5994eb0a5'::uuid,17.76,'MT','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('fb4ee6ef-c2a5-4909-aaab-346cc129e96c'::uuid,17.76,'MS','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('1fb4c40a-fb7e-4f73-ba25-30ab34ca0dde'::uuid,16.54,'MG','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('defdf6fc-46e5-433e-bed1-310dd924c23e'::uuid,21.36,'PA','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('549eb38f-c985-427f-9dd0-3a3000ab6859'::uuid,23.23,'PB','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid)
	 ON CONFLICT (id) DO NOTHING;
INSERT INTO public.ncm_aliquota_estado (id,aliquota,estado,ncm_id) VALUES
	 ('556c483f-3eec-4195-be80-46ca1489a13e'::uuid,15.71,'PR','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('b4925701-a2e6-4af3-b73a-bffc53d16237'::uuid,19.65,'PE','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('fbad446e-7df8-4970-8cbf-5085b80c7a03'::uuid,25.14,'PI','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('5a4bd60f-7b88-4747-b94f-80df6cc4fe3b'::uuid,23.75,'RJ','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('3b537cfb-80a9-4979-aed0-e56c625d22aa'::uuid,19.54,'RN','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('520d4290-0527-41b5-aaa5-05e757058859'::uuid,10.10,'RS','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('bfe0b3c0-4af2-4a97-8d16-713497e03379'::uuid,22.29,'RO','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('8358ccb3-542f-45d2-a7f9-b76275fa70dd'::uuid,25.50,'RR','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('2a2c80a8-97ab-4710-a6ca-243c06af7b91'::uuid,11.43,'SC','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('fbcae324-8391-4eb2-8839-12c936a526a6'::uuid,21.36,'SE','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid)
	 ON CONFLICT (id) DO NOTHING;
INSERT INTO public.ncm_aliquota_estado (id,aliquota,estado,ncm_id) VALUES
	 ('f29ddaf5-ee19-4c64-9dba-0066fbed3c0a'::uuid,7.50,'SP','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid),
	 ('70368c67-5c33-495b-9320-a46f3e51bf3c'::uuid,23.23,'TO','8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid)
	 ON CONFLICT (id) DO NOTHING;

-- Inativado esse Insert pois o usuário está sendo cadastrado via Data Initializer
--INSERT INTO public.usuarios (id,apelido,email,nome_completo,"role",senha,status,telefone,token_id) VALUES
--	 ('3dc3fb30-2317-4f75-932d-1a38a651267c'::uuid,'Gian','gian_arantes@hotmail.com','Gianpaolo Elias Arantes','ADMIN','ABC123','ATIVO','13991953399',NULL)
--	 ON CONFLICT (id) DO NOTHING;

--INSERT INTO public.pastas (id, ativa, descricao, nome, criador_id) VALUES
--	 (1, true, 'Indústria de Diluentes e Solventes', 'Itaquá', 'b3873547-2af7-45c3-9f8b-e4897e51a5fe'::uuid)
--ON CONFLICT (id) DO NOTHING;

INSERT INTO public.produto_categoria (nome) VALUES
	 ('THINNER'),
	 ('QUEROSENE'),
	 ('AGUARRÁS'),
	 ('DESENGRAXANTE')
ON CONFLICT (nome) DO NOTHING;

INSERT INTO public.produto_litragem (nome) VALUES
	 ('900ML'),
	 ('5L'),
	 ('18L'),
	 ('50L'),
	 ('200L')
ON CONFLICT (nome) DO NOTHING;

INSERT INTO public.produtos (ipi, nome, peso, qtd_por_embalagem, ref_nf, categoria_id, litragem_id, ncm_id, pasta_id) VALUES
	 (0.0, 'THINNER IT MULTIUSO 16 900ML CAIXA C/ 12 UNID.', 10.36, 12, '123', 1, 1, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT MULTIUSO 16 GALÃO 5L CAIXA C/ 4 UNID.', 18.81, 4, '124', 1, 2, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT MULTIUSO 16 LATA 18L', 15.58, 1, '131', 1, 3, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT MULTIUSO 16 BOMBA 50L', 43.7, 1, '104', 1, 4, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT MULTIUSO 16 TAMBOR', 180.0, 1, '125', 1, 5, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT FORTE 37 900ML CAIXA C/ 12 UNID.', 10.24, 12, '127', 1, 1, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT FORTE 37 GALÃO 5L CAIXA C/ 4 UNID.', 18.89, 4, '128', 1, 2, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT FORTE 37 LATA 18L', 15.65, 1, '129', 1, 3, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT FORTE 37 BOMBA 50L', 42.8, 1, '113', 1, 4, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'THINNER IT FORTE 37 TAMBOR', 177.5, 1, '130', 1, 5, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'AGUARRÁS 900ML CAIXA C/ 12 UNID.', 9.88, 12, '13', 3, 1, 'c33b390a-4676-41d9-b146-4d7c52d7629b'::uuid, 1),
	 (0.0, 'AGUARRÁS GALÃO 5L CAIXA C/ 4 UNID.', 16.63, 4, '126', 3, 2, 'c33b390a-4676-41d9-b146-4d7c52d7629b'::uuid, 1),
	 (0.0, 'AGUARRÁS LATA 18L', 14.94, 1, '15', 3, 3, 'c33b390a-4676-41d9-b146-4d7c52d7629b'::uuid, 1),
	 (0.0, 'AGUARRÁS BOMBA 50L', 40.85, 1, '19', 3, 4, 'c33b390a-4676-41d9-b146-4d7c52d7629b'::uuid, 1),
	 (0.0, 'AGUARRÁS TAMBOR', 169.5, 1, '136', 3, 5, 'c33b390a-4676-41d9-b146-4d7c52d7629b'::uuid, 1),
	 (0.0, 'QUEROSENE 900ML CAIXA C/ 12 UNID.', 10.12, 12, '77', 2, 1, '8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid, 1),
	 (0.0, 'QUEROSENE GALÃO 5L CAIXA C/ 4 UNID.', 16.81, 4, '132', 2, 2, '8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid, 1),
	 (0.0, 'QUEROSENE LATA 18L', 14.79, 1, '79', 2, 3, '8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid, 1),
	 (0.0, 'QUEROSENE BOMBA 50L', 40.35, 1, '83', 2, 4, '8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid, 1),
	 (0.0, 'QUEROSENE TAMBOR', 167.8, 1, '135', 2, 5, '8d28c4f5-e77a-45b8-b73b-366405262f76'::uuid, 1),
	 (0.0, 'DILUENTE PU 900ML CAIXA C/ 12 UNID.', 11.08, 12, '49', 1, 1, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'DILUENTE PU GALÃO 5L CAIXA C/ 4 UNID.', 19.7, 4, '133', 1, 2, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'DILUENTE PU LATA 18L', 16.27, 1, '50', 1, 3, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'DILUENTE PU BOMBA 50L', 44.5, 1, '53', 1, 4, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'DILUENTE PU TAMBOR', 185.0, 1, '54', 1, 5, '29607857-fc00-4207-973a-1a761d93ac05'::uuid, 1),
	 (0.0, 'DESENGRAXANTE 900ML CAIXA C/ 12 UNID.', 8.8, 12, '46', 4, 1, '238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid, 1),
	 (0.0, 'DESENGRAXANTE GALÃO 5L CAIXA C/ 4 UNID.', 15.17, 4, '134', 4, 2, '238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid, 1),
	 (0.0, 'DESENGRAXANTE LATA 18L', 15.17, 1, '10998', 4, 3, '238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid, 1),
	 (0.0, 'DESENGRAXANTE TAMBOR', 153.9, 1, '139', 4, 5, '238bc1c9-3789-488e-bf12-d7fb59d73bee'::uuid, 1);

INSERT INTO public.tabela_preco (data_criacao, nome_tabela, status, pasta_id) VALUES
	 ('2026-12-13', 'Dezembro26', 'ATIVO', 1);

INSERT INTO public.produto_tabela_preco (id, preco, produto_id, tabela_preco_id) VALUES
	 (1, 170.4, 1, 1),
	 (2, 291.6, 2, 1),
	 (3, 242.3, 3, 1),
	 (4, 712.8, 4, 1),
	 (5, 2547.6, 5, 1),
	 (6, 204.12, 6, 1),
	 (7, 358.4, 7, 1),
	 (8, 298.53, 8, 1),
	 (9, 844.25, 9, 1),
	 (10, 3172.4, 10, 1),
	 (11, 206.52, 11, 1),
	 (12, 358.4, 12, 1),
	 (13, 302.45, 13, 1),
	 (14, 855.11, 14, 1),
	 (15, 3215.85, 15, 1),
	 (16, 282.6, 16, 1),
	 (17, 500.04, 17, 1),
	 (18, 430.51, 18, 1),
	 (19, 1210.4, 19, 1),
	 (20, 4643.2, 20, 1),
	 (21, 288.48, 21, 1),
	 (22, 509.83, 22, 1),
	 (23, 441.34, 23, 1),
	 (24, 1228.55, 24, 1),
	 (25, 4829.59, 25, 1),
	 (26, 206.16, 26, 1),
	 (27, 358.6, 27, 1),
	 (28, 303.22, 28, 1),
	 (29, 3228.8, 29, 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO public.prazo_model (desconto,prazo,tipo_prazo,pasta_id) VALUES
	(3.00,'DEPÓSITO ANTECIPADO',0,1),
	(3.00,'BOLETO P/ 7 DIAS',0,1),
	(3.00,'BOLETO P/ 10 DIAS',0,1),
	(3.00,'BOLETO P/ 14 DIAS',0,1),
	(0.00,'OUTRO, INFORMAR PRAZO DIFERENTE NAS OBSERVAÇÕES',1,1),
	(0.00,'21/28/35',1,1),
	(0.00,'28',1,1),
	(0.00,'28/42',1,1),
	(0.00,'28/42/56',1,1),
	(0.00,'30',1,1),
	(0.00,'35',1,1),
	(0.00,'30/45',1,1),
	(0.00,'28/35/42',1,1),
	(0.00,'30/45/60',1,1),
	(0.00,'28/35/42/49/56',1,1),
	(0.00,'30/40/50/60',1,1),
	(0.00,'35/42/49/56',1,1),
	(0.00,'30/40/50/60',1,1),
	(0.00,'30/40/50/60/70',1,1),
	(0.00,'45 (REQUER AUTORIZAÇÃO PRÉVIA)',1,1),
	(0.00,'30/45/60/75 (REQUER AUTORIZAÇÃO PRÉVIA)',1,1),
	(0.00,'30/45/60/75/90 (REQUER AUTORIZAÇÃO PRÉVIA)',1,1),
	(0.00,'45/60 (REQUER AUTORIZAÇÃO PRÉVIA)',1,1);
