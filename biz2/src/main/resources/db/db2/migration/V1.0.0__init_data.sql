DROP TABLE IF EXISTS "TEST"."DM_TABLE1";
CREATE TABLE "TEST"."DM_TABLE1" (
                                    "ID" INT IDENTITY(1,1) NOT NULL,
                                    "NAME" VARCHAR2(255)
)
;
ALTER TABLE "TEST"."DM_TABLE1" ADD PRIMARY KEY ("ID");