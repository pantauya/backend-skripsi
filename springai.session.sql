SELECT id, metadata
FROM vector_store
WHERE id IN (
  'c5d754f5-992c-4d6d-a3e8-3700d1300f1f'::uuid,
  'bd49da90-b64f-492f-beb7-791e3ca3f470'::uuid,
  '41950860-b221-4f4d-a18f-3707df5e68b9'::uuid,
  '8a177c00-9799-41ac-bb46-a206a3c7958d'::uuid,
  '8148dd6e-d6e3-4f82-a5b9-0c5af8a97c77'::uuid,
  'd9963b48-d0d7-4b3c-ac55-51907ba0cac0'::uuid,
  '5ccb4aa9-8e20-4f2e-98e6-1539c7ed3d2b'::uuid
);