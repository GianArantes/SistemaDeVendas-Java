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
