package com.example.localization

val STORIES_ES: Map<String, StoryPatch> = mapOf(
    "wire-pg-001" to StoryPatch(
        title = "UN OCHA publica informe verificado de ayuda humanitaria y desalinización de agua en Gaza central",
        summary = "La Oficina de la ONU registra la entrega de 480.000 litros de agua potable y 34.200 litros de diésel en Deir al-Balah.",
        content = """
            DEIR AL-BALAH, FRANJA DE GAZA — UN OCHA publicó su balance diario confirmando la entrada de 480.000 litros de agua potable tratada para 165.000 desplazados en cuatro sectores municipales.

            Logística verificada:
            • Combustible: 34.200 litros de diésel bajo escolta de la ONU para los generadores de ósmosis inversa.
            • Hospitales: El Hospital Al-Aqsa recibió 12.000 litros de reserva para incubadoras neonatales y UCI.
            • Corredor vial: Ingenieros despejaron la vía Salah al-Din facilitando el paso de tres convoyes.
        """.trimIndent(),
        source = "Despacho de campo UN OCHA",
        timestampString = "HACE 14 M",
        imageCaption = "Planta de filtración por ósmosis inversa en Deir al-Balah // Auditoría UN OCHA",
        keyFacts = listOf(
            "480.000 litros de agua potable entregados en centros municipales",
            "34.200 litros de diésel transferidos a generadores de desalinización",
            "Energía de respaldo neonatal asegurada en el Hospital Al-Aqsa",
            "Tránsito verificado en el corredor Salah al-Din por la ONU"
        ),
        crossCheckSources = listOf("Flash diario UN OCHA #389", "Registro logístico UNICEF", "Bitácora Media Luna Roja PRCS", "Boletín de Agua OMS"),
        sources = listOf(
            SourcePatch("Flash diario UN OCHA #389", "hace 14 m", "«34.200 litros de diésel entregados; producción restablecida en 480.000 L diarios.»", "Nivel 1 — Supervisión internacional"),
            SourcePatch("Registro logístico UNICEF", "hace 22 m", "«Suministro de agua potable confirmado para 165.000 personas en Deir al-Balah.»", "Nivel 1 — Agencia de campo"),
            SourcePatch("Operaciones Media Luna Roja", "hace 35 m", "«El convoy escoltado completó el tránsito por Salah al-Din a las 14:15 sin incidentes.»", "Nivel 1 — Primeros auxilios")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Mensajes en redes aseguraban que se habían perdido 500.000 L por rotura de tuberías.",
                "Rumor desmentido por los medidores de UN OCHA: presión estable a 4,2 bares sin roturas.",
                "Consenso verificado: 480.000 L almacenados íntegramente en los depósitos."
            )
        )
    ),
    "wire-pg-002" to StoryPatch(
        title = "La OMS coordina la evacuación médica de 38 pacientes pediátricos por el corredor de Rafah",
        summary = "La Organización Mundial de la Salud documenta el traslado de 38 menores oncológicos y traumatológicos a hospitales especializados.",
        content = """
            GINEBRA / EL CAIRO — La OMS confirmó el traslado de 38 pacientes infantiles (19 oncológicos, 14 de traumatología compleja y 5 cardíacos) acompañados por 44 familiares hacia hospitales en Egipto, Jordania y EAU.
        """.trimIndent(),
        source = "Mesa Al Jazeera English",
        timestampString = "HACE 1 H",
        imageCaption = "Fila de ambulancias médicas en el punto de enlace // Al Jazeera y CICR",
        keyFacts = listOf(
            "38 pacientes pediátricos trasladados con 44 acompañantes",
            "Prioridad para 19 casos oncológicos y 14 cirugías ortopédicas",
            "Derivación directa a hospitales universitarios especializados",
            "Más de 9.200 pacientes registrados en lista de espera médica"
        ),
        crossCheckSources = listOf("Informe Clúster Salud OMS", "Registro Media Luna Roja Egipcia", "Manifiesto CICR"),
        sources = listOf(
            SourcePatch("Informe Clúster Salud OMS", "hace 1 h", "«38 menores y 44 tutores procesados de forma segura en el corredor sur.»", "Nivel 1 — Agencia especializada"),
            SourcePatch("Media Luna Roja Egipcia", "hace 1 h 15 m", "«Los 38 niños fueron estabilizados en triaje y derivados a hospitales.»", "Nivel 1 — Logística médica"),
            SourcePatch("Manifiesto de traslado CICR", "hace 1 h 30 m", "«Facilitación humanitaria neutral de 38 casos con verificación biométrica.»", "Nivel 1 — Observador neutral")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Primeros despachos mencionaban 50 pacientes pediátricos en el convoy.",
                "La diferencia se debe a 12 pacientes adultos procesados simultáneamente en otra lista paralela.",
                "Consenso establecido: 38 pacientes pediátricos y 12 adultos (50 traslados totales)."
            )
        )
    ),
    "wire-pg-004" to StoryPatch(
        title = "Telemetría satelital documenta la reparación de la línea eléctrica de 22 kV Rafah–Jan Yunis",
        summary = "Imágenes Sentinel-2 de la ESA e ingenieros del CICR validan el restablecimiento de 14 km de tendido eléctrico.",
        content = """
            GINEBRA — La auditoría técnica confirmó el reemplazo de 28 postes de hormigón y pruebas a 22 kV para reconectar dos plantas depuradoras y cinco pozos profundos de agua al este de Jan Yunis.
        """.trimIndent(),
        source = "France 24 Internacional",
        timestampString = "HACE 3 H",
        imageCaption = "Aisladores de alta tensión de 22 kV tras su reparación // France 24 y ESA",
        keyFacts = listOf(
            "Línea eléctrica de media tensión de 14 km restablecida",
            "28 postes y transformadores de 22 kV validados por el CICR",
            "Pozos de agua subterránea y depuradoras reconectados",
            "Imágenes multiespectrales confirman la continuidad de la línea"
        ),
        crossCheckSources = listOf("Informe de Ingeniería CICR", "Bitácora GEDCO", "Archivo Sentinel-2 ESA"),
        sources = listOf(
            SourcePatch("Informe Agua y Hábitat CICR", "hace 3 h", "«28 postes validados; prueba energizada a 22 kV con 100% de equilibrio.»", "Nivel 1 — Misión técnica"),
            SourcePatch("Registro eléctrico GEDCO", "hace 3 h 15 m", "«Corriente restablecida en cinco estaciones de bombeo a las 11:30 UTC.»", "Nivel 2 — Operador eléctrico"),
            SourcePatch("Archivo Sentinel-2 ESA", "hace 3 h 40 m", "«La reflectancia en banda 8 confirma continuidad a lo largo de 14 km.»", "Nivel 1 — Telemetría científica")
        )
    ),
    "wire-cnn-001" to StoryPatch(
        title = "CNN: La red de alerta de tsunamis del Pacífico valida 45 boyas submarinas DART-4",
        summary = "La NOAA confirma telemetría acústica en tiempo real a 4.000 metros de profundidad con latencia de 1,9 segundos.",
        content = """
            WASHINGTON / TOKIO — CNN informa que las 45 estaciones DART-4 del Cinturón de Fuego del Pacífico reportan disponibilidad del 100% con precisión milimétrica de presión y enlace satelital en 1,9 segundos.
        """.trimIndent(),
        source = "CNN Internacional",
        timestampString = "HACE 28 M",
        imageCaption = "Boya de telemetría acústica en aguas del Pacífico ecuatorial // CNN y NOAA",
        keyFacts = listOf(
            "45 sensores de presión oceánica profunda operativos",
            "Latencia acústica-satelital de solo 1,9 segundos",
            "Detección milimétrica del desplazamiento superficial del mar"
        ),
        crossCheckSources = listOf("Boletín PTWC #142", "Unidad Oceanográfica JMA", "Oficina Meteorológica de Australia"),
        sources = listOf(
            SourcePatch("Centro de Alertas NOAA", "hace 28 m", "«Las 45 estaciones DART-4 envían datos óptimos sin pérdida de paquetes.»", "Nivel 1 — Observatorio primario"),
            SourcePatch("Unidad Oceanográfica JMA", "hace 35 m", "«Enlaces acústicos sincronizados en la fosa del Pacífico noroeste.»", "Nivel 1 — Agencia nacional"),
            SourcePatch("Oficina Meteorológica BoM", "hace 45 m", "«Integridad regional validada bajo la carta de alerta temprana del Pacífico.»", "Nivel 1 — Oficina regional")
        )
    ),
    "wire-bbc-001" to StoryPatch(
        title = "BBC: Nuevo protocolo internacional para corredores marítimos científicos en el Ártico",
        summary = "La OMI e institutos polares fijan rutas de 20 millas náuticas con monitoreo ambiental y cero vertidos.",
        content = """
            LONDRES — El comité de seguridad de la Organización Marítima Internacional aprobó corredores de 20 millas náuticas para buques científicos civiles con prohibición total de descargas a menos de 50 millas de zonas de mamíferos marinos.
        """.trimIndent(),
        source = "BBC News Mundo",
        timestampString = "HACE 45 M",
        imageCaption = "Rompehielos científico civil realizando telemetría acústica // BBC y OMI",
        keyFacts = listOf(
            "Corredores científicos estandarizados de 20 millas náuticas",
            "Transmisión automática en tiempo real al World Data System",
            "Márgenes estrictos de preservación de 50 millas ratificados"
        ),
        crossCheckSources = listOf("Boletín Código Polar OMI", "British Antarctic Survey", "Instituto Polar Noruego"),
        sources = listOf(
            SourcePatch("Registro Código Polar OMI", "hace 45 m", "«Aprobación unánime del Anexo VI para buques científicos árticos.»", "Nivel 1 — Autoridad marítima"),
            SourcePatch("British Antarctic Survey", "hace 55 m", "«Coordenadas cotejadas con el mapeo acústico del fondo marino.»", "Nivel 1 — Instituto científico"),
            SourcePatch("Instituto Polar Noruego", "hace 1 h", "«Estudios batimétricos coinciden con zonas de calado seguro.»", "Nivel 1 — Autoridad científica")
        )
    ),
    "wire-sky-001" to StoryPatch(
        title = "Sky News: Las redes europeas equilibran un récord de 68 GW eólicos marinos con condensadores síncronos",
        summary = "ENTSO-E registra estabilidad estricta a 50,00 Hz en el mar del Norte bajo vientos de 55 nudos.",
        content = """
            LONDRES — ENTSO-E documentó la integración de 68 gigavatios de energía eólica marina sin recortes, manteniendo la frecuencia entre 49,98 y 50,02 Hz entre Reino Unido, Noruega y Alemania.
        """.trimIndent(),
        source = "Sky News",
        timestampString = "HACE 1 H",
        imageCaption = "Parque eólico marino y estación convertidora HVDC en el mar del Norte // Sky y ENTSO-E",
        keyFacts = listOf(
            "68 GW de energía eólica marina integrados sin desperdicio",
            "Frecuencia estable dentro de ±0,02 Hz sobre 50,00 Hz",
            "Interconectores HVDC transfronterizos al 99,8% de disponibilidad"
        ),
        crossCheckSources = listOf("Plataforma ENTSO-E", "National Grid ESO", "TenneT TSO"),
        sources = listOf(
            SourcePatch("Centro de Operaciones ENTSO-E", "hace 1 h", "«La frecuencia permaneció en 50,00 Hz pese a picos de 68 GW.»", "Nivel 1 — Autoridad de red"),
            SourcePatch("National Grid ESO", "hace 1 h 10 m", "«Cero sobrecargas térmicas en los enlaces del mar del Norte.»", "Nivel 1 — Operador eléctrico"),
            SourcePatch("Registro TenneT TSO", "hace 1 h 20 m", "«Los condensadores síncronos aportaron 12.000 MVAr de inercia.»", "Nivel 1 — Operador de sistema")
        )
    ),
    "wire-dw-001" to StoryPatch(
        title = "DW: El sincrotrón europeo ESRF cartografía a nivel sub-50 nm baterías de litio-azufre",
        summary = "La tomografía de rayos X a 34 keV explica la degradación del cátodo con un 99,4% de eficiencia en 40 ciclos.",
        content = """
            BERLÍN / GRENOBLE — Investigadores del ESRF publicaron en Nature Energy holotomografías 3D bajo 50 nanómetros que validan estructuras de nanofibra de carbono con 99,4% de retención en baterías sólidas.
        """.trimIndent(),
        source = "DW (Deutsche Welle)",
        timestampString = "HACE 2 H",
        imageCaption = "Cámara del haz de sincrotrón a 34 keV de fase coherente // DW y ESRF",
        keyFacts = listOf(
            "Tomografía 3D bajo 50 nm de cátodos activos lograda",
            "12 celdas monitoreadas en 40 ciclos electroquímicos continuos",
            "Localizado con precisión el mecanismo de degradación por polisulfuros"
        ),
        crossCheckSources = listOf("Línea ESRF ID16A", "Revista Nature Energy", "Instituto Max Planck"),
        sources = listOf(
            SourcePatch("Registro técnico ESRF", "hace 2 h", "«Holotomografía sub-50nm reconstruyó la distribución sólida de Li2S.»", "Nivel 1 — Laboratorio primario"),
            SourcePatch("Editorial Nature Energy", "hace 2 h 15 m", "«Datos revisados confirman retención del 99,4% en 40 ciclos.»", "Nivel 1 — Revista científica"),
            SourcePatch("Nota Instituto Max Planck", "hace 2 h 35 m", "«Estabilidad cristalina confirmada vía microscopía TEM.»", "Nivel 1 — Centro de investigación")
        )
    ),
    "wire-nhk-001" to StoryPatch(
        title = "NHK: Japón integra 1.200 km de fibra óptica submarina para alerta sísmica en tiempo real",
        summary = "La tecnología DAS convierte cables de telecomunicaciones en la fosa de Nankai en sismógrafos cada 10 metros.",
        content = """
            TOKIO — La Agencia Meteorológica de Japón activa 1.200 km de fibra óptica submarina con detección acústica distribuida, obteniendo 8,4 segundos adicionales de alerta temprana ante ondas sísmicas P.
        """.trimIndent(),
        source = "NHK World-Japan",
        timestampString = "HACE 3 H",
        imageCaption = "Buque cablero desplegando fibra óptica sísmica submarina // NHK y JMA",
        keyFacts = listOf(
            "1.200 km de cable submarino convertidos en sensores sísmicos",
            "Sismómetro virtual cada 10 metros a lo largo de la fosa marina",
            "Ventaja de 8,4 segundos en la alerta temprana validada"
        ),
        crossCheckSources = listOf("Nota técnica JMA", "Observatorio JAMSTEC", "Instituto Sísmico de Tokio"),
        sources = listOf(
            SourcePatch("Comunicado técnico JMA", "hace 3 h", "«Interrogadores láser DAS activos en 1.200 km de líneas de Nankai.»", "Nivel 1 — Agencia nacional"),
            SourcePatch("Bitácora marina JAMSTEC", "hace 3 h 20 m", "«Llegadas de onda P cotejadas con la red submarina DONET.»", "Nivel 1 — Organismo marino"),
            SourcePatch("Univ. Tokio ERI", "hace 3 h 40 m", "«Mediciones de deformación verificadas con precisión de 0,05 µε.»", "Nivel 1 — Instituto académico")
        )
    ),
    "wire-bloom-001" to StoryPatch(
        title = "Bloomberg: El BPI completa ensayo de liquidación mayorista instantánea entre siete bancos centrales",
        summary = "El proyecto Agorá procesó 125.000 operaciones transfronterizas simuladas en solo 3,8 segundos.",
        content = """
            NUEVA YORK / BASILEA — El Banco de Pagos Internacionales (BIS) y siete bancos centrales validaron liquidaciones interbancarias atómicas en 3,8 segundos frente al plazo tradicional T+2, sin afectar cuentas minoristas.
        """.trimIndent(),
        source = "Bloomberg Television",
        timestampString = "HACE 4 H",
        imageCaption = "Terminales financieras y centro de compensación internacional // Bloomberg y BIS",
        keyFacts = listOf(
            "125.000 liquidaciones mayoristas probadas en 5 pares de divisas",
            "Latencia reducida de 48 horas a 3,8 segundos",
            "Participación de 7 bancos centrales y 40 bancos comerciales"
        ),
        crossCheckSources = listOf("BIS Innovation Hub", "Reserva Federal de Nueva York", "Banco de Inglaterra"),
        sources = listOf(
            SourcePatch("Informe BIS Innovation Hub #41", "hace 4 h", "«Agorá demostró liquidación atómica de depósitos en 3,8 segundos.»", "Nivel 1 — Ente monetario"),
            SourcePatch("Investigación Fed Nueva York", "hace 4 h 20 m", "«Liquidación sincronizada PvP verificada entre participantes.»", "Nivel 1 — Banco central"),
            SourcePatch("Auditoría Banco de Inglaterra", "hace 4 h 40 m", "«Cero acceso o afectación a cuentas bancarias de ciudadanos.»", "Nivel 1 — Banco central")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Publicaciones afirmaban que los ahorros ciudadanos se convertirían a monedas digitales obligatorias.",
                "El BPI y bancos centrales aclararon que Agorá es estrictamente para compensación mayorista entre bancos.",
                "Consenso verificado: 100% ámbito mayorista interbancario; sin cuentas personales."
            )
        )
    ),
    "wire-reu-001" to StoryPatch(
        title = "Reuters: La Corte Internacional de Justicia fija calendario por delimitación de plataforma continental",
        summary = "La Haya registra 1.420 páginas de evidencia cartográfica y fija las audiencias para el 14 de octubre de 2026.",
        content = """
            LA HAYA — La Corte Internacional de Justicia fijó el 14 de octubre de 2026 para el inicio de los alegatos orales públicos ante un pleno de 15 magistrados bajo la Convención sobre el Derecho del Mar.
        """.trimIndent(),
        source = "Reuters Fact Desk",
        timestampString = "HACE 5 H",
        imageCaption = "Gran Sala de Justicia del Palacio de la Paz en La Haya // Reuters y CIJ",
        keyFacts = listOf(
            "Audiencias orales públicas fijadas para el 14 de octubre de 2026",
            "1.420 páginas de evidencia batimétrica y mapas depositadas",
            "Tribunal de 15 jueces reunido bajo normas de la CONVEMAR"
        ),
        crossCheckSources = listOf("Comunicado CIJ #2026/18", "Registro ONU DOALOS", "Corte Permanente de Arbitraje"),
        sources = listOf(
            SourcePatch("Comunicado oficial CIJ #2026/18", "hace 5 h", "«La Corte ha fijado el 14 de octubre de 2026 para abrir vistas orales.»", "Nivel 1 — Registro judicial"),
            SourcePatch("División Océanos ONU DOALOS", "hace 5 h 25 m", "«Reclamaciones verificadas según criterios de la CONVEMAR.»", "Nivel 1 — Secretaría ONU"),
            SourcePatch("Corte Permanente de Arbitraje", "hace 5 h 45 m", "«Agenda judicial internacional sincronizada en La Haya.»", "Nivel 1 — Registro mundial")
        )
    ),
    "wire-us-policy-001" to StoryPatch(
        title = "AP & NPR: Comité del Senado de EE. UU. avanza ley bipartidista de modernización eléctrica",
        summary = "La ley S.4112 fija un límite de 24 meses para permisos interestatales con impacto fiscal neutral según la CBO.",
        content = """
            WASHINGTON — Con votación de 15 a 4, el Comité de Energía del Senado aprobó la ley bipartidista S.4112 que agiliza permisos de líneas eléctricas a 24 meses e impulsa créditos manufactureros rurales.
        """.trimIndent(),
        source = "Mesa del Congreso NPR y AP",
        timestampString = "HACE 1 H",
        imageCaption = "Cúpula del Capitolio durante la sesión bipartidista // AP y Congress.gov",
        keyFacts = listOf(
            "Tope de 24 meses para revisión ambiental de redes interestatales",
            "Aprobado en comité con voto bipartidista de 15 a 4",
            "Dictamen de neutralidad fiscal a 10 años por la CBO"
        ),
        crossCheckSources = listOf("Congress.gov S.4112", "Informe CBO", "Associated Press"),
        sources = listOf(
            SourcePatch("Registro Legislativo Congress.gov", "hace 1 h", "«El comité votó 15-4 para avanzar el texto S.4112.»", "Nivel 1 — Fuente legislativa"),
            SourcePatch("Oficina Presupuestaria CBO", "hace 1 h 15 m", "«Estimación neutral de ingresos a 10 años verificada.»", "Nivel 1 — Ente no partidista"),
            SourcePatch("Associated Press Washington", "hace 1 h 30 m", "«Ambos partidos confirmaron debate en el pleno la próxima semana.»", "Nivel 1 — Agencia neutral")
        )
    ),
    "wire-us-right-001" to StoryPatch(
        title = "Reuters & WSJ: Cámara debate exención fiscal a equipos de pymes y topes de gasto 2027",
        summary = "Legisladores evalúan mantener la deducción inmediata al 100% en maquinaria junto con límites de gasto.",
        content = """
            WASHINGTON — La Comisión de Medios y Arbitrios debatió extender la deducción del 100% en inversión de equipos para pequeñas empresas frente a metas de control del gasto federal.
        """.trimIndent(),
        source = "Reuters Congreso",
        timestampString = "HACE 2 H",
        imageCaption = "Sala de comité en el Capitolio antes de votación fiscal // Reuters",
        keyFacts = listOf(
            "Preserva el 100% de deducción inmediata de equipos para pymes",
            "Combina metas de tope al gasto con medidas desregulatorias",
            "Divergencia entre modelos fiscales dinámicos y estáticos señalada"
        ),
        crossCheckSources = listOf("Comisión Ways & Means", "Comité Conjunto Tributario", "Reuters"),
        sources = listOf(
            SourcePatch("Acta Ways & Means", "hace 2 h", "«El borrador mantiene la deducción inmediata del 100%.»", "Nivel 1 — Registro legislativo"),
            SourcePatch("Comité Conjunto de Impuestos", "hace 2 h 20 m", "«Publicada la modelización preliminar de ingresos.»", "Nivel 1 — Comité técnico"),
            SourcePatch("Reuters Política", "hace 2 h 30 m", "«Enmiendas bipartidistas programadas para la audiencia del jueves.»", "Nivel 1 — Agencia neutral")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Defensores y críticos citan efectos dispares en el déficit a 5 años.",
                "Los modelos de crecimiento dinámico difieren en 180.000 millones frente al cálculo estático de la CBO.",
                "Texto aprobado en comité inicial; pendiente la evaluación final de la CBO."
            )
        )
    ),
    "wire-uk-parl-001" to StoryPatch(
        title = "BBC & Guardian: El Parlamento británico audita el triaje digital del NHS y transición ferroviaria",
        summary = "Comités de Westminster registran mejoras diagnósticas en 18 hospitales del NHS y proyecciones de la OBR.",
        content = """
            LONDRES — Comités parlamentarios revisaron datos trimestrales que confirman menor demora ambulatoria en 18 fideicomisos del NHS y los plazos presupuestados para la gestión ferroviaria pública.
        """.trimIndent(),
        source = "BBC News Westminster",
        timestampString = "HACE 2 H",
        imageCaption = "Sesión de comité parlamentario en el Palacio de Westminster // BBC News",
        keyFacts = listOf(
            "18 hospitales del NHS mejoraron el flujo de triaje digital",
            "Revisión multipartidista de las previsiones fiscales de la OBR",
            "Publicados los hitos de traspaso de concesiones ferroviarias"
        ),
        crossCheckSources = listOf("Archivo Hansard del Parlamento", "OBR Reino Unido", "BBC News"),
        sources = listOf(
            SourcePatch("Registro Hansard del Parlamento", "hace 2 h", "«Mejoras de lista de espera registradas en 18 fideicomisos.»", "Nivel 1 — Archivo parlamentario"),
            SourcePatch("Office for Budget Responsibility", "hace 2 h 15 m", "«Auditoría fiscal de la transición ferroviaria completada.»", "Nivel 1 — Auditoría independiente"),
            SourcePatch("Mesa BBC Westminster", "hace 2 h 30 m", "«Enmiendas presentadas por diputados conservadores y liberales.»", "Nivel 1 — Radiodifusor público")
        )
    ),
    "wire-ca-de-in-001" to StoryPatch(
        title = "DW, CBC & Reuters: El G7 e India firman pacto de seguridad en IA y cómputo soberano",
        summary = "Ministerios de ciencia ratifican pruebas abiertas compartidas entre supercomputadoras públicas.",
        content = """
            OTTAWA / BERLÍN / NUEVA DELHI — El G7, India y Australia coordinarán centros públicos de supercomputación para auditar modelos de IA de pesos abiertos sin dependencia comercial propietaria.
        """.trimIndent(),
        source = "CBC News y DW Internacional",
        timestampString = "HACE 3 H",
        imageCaption = "Cumbre internacional de cómputo científico soberano // CBC y DW",
        keyFacts = listOf(
            "Estándares abiertos de seguridad firmados por G7 e India",
            "Supercomputadoras públicas coordinadas entre países",
            "El tratado prohíbe el bloqueo por proveedores propietarios"
        ),
        crossCheckSources = listOf("Secretaría Proceso IA Hiroshima G7", "Ministerio BMBF Alemania", "CBC News"),
        sources = listOf(
            SourcePatch("Secretaría Proceso IA G7", "hace 3 h", "«Suite abierta de evaluación adoptada por 12 institutos.»", "Nivel 1 — Ente multilateral"),
            SourcePatch("Ministerio Federal BMBF", "hace 3 h 20 m", "«Armonizados los estándares de cómputo UE y G7.»", "Nivel 1 — Ministerio"),
            SourcePatch("Oficina de Ciencia CBC", "hace 3 h 30 m", "«Laboratorios de Canadá e India inician pruebas conjuntas.»", "Nivel 1 — Emisora pública")
        )
    ),
    "wire-sports-001" to StoryPatch(
        title = "BBC Sport & FIFA: El fuera de juego semiautomático reduce la revisión VAR a 4,2 segundos",
        summary = "12 cámaras a 50 Hz y sensor de balón a 500 Hz reciben aprobación para eliminatorias continentales.",
        content = """
            ZÚRICH / LONDRES — La FIFA y la IFAB certificaron cámaras ópticas a 50 Hz que siguen 29 puntos del jugador junto al sensor de impacto de 500 Hz en el balón, bajando la demora media de 34 s a 4,2 s.
        """.trimIndent(),
        source = "BBC Sport",
        timestampString = "HACE 35 M",
        imageCaption = "Estadio internacional durante calibración óptica // BBC Sport e IFAB",
        keyFacts = listOf(
            "Sensor IMU de 500 Hz en balón con rastreo óptico de 29 puntos",
            "Latencia media del fuera de juego reducida a 4,2 segundos",
            "Aprobado para fases clasificatorias continentales"
        ),
        crossCheckSources = listOf("Circular Técnica IFAB #29", "BBC Sport Data", "Reuters Sports"),
        sources = listOf(
            SourcePatch("Circular de Reglas IFAB #29", "hace 35 m", "«Calibración 50 Hz superada en los 18 estadios inspeccionados.»", "Nivel 1 — Organismo rector"),
            SourcePatch("Mesa de Datos BBC Sport", "hace 42 m", "«Latencia mediana en directo de 4,2 s desde el golpeo del balón.»", "Nivel 1 — Emisora"),
            SourcePatch("Archivo Reuters Sports", "hace 50 m", "«Delegados federativos ratificaron especificaciones homogéneas.»", "Nivel 1 — Agencia")
        )
    ),
    "wire-cars-001" to StoryPatch(
        title = "DW: Vehículos eléctricos de estado sólido superan 1.050 km WLTP en pruebas invernales",
        summary = "Auditorías alemanas TÜV y japonesas JNCAP a -10 °C confirman 1.054 km y carga 10-80% en 11,4 min.",
        content = """
            MÚNICH / NAGOYA — Ensayos conjuntos en banco frío de TÜV SÜD y JNCAP validaron 1.054 km WLTP, carga rápida 400 kW del 10% al 80% en 11,4 minutos, 91,2% de retención a -10 °C y cero fuga térmica en perforación.
        """.trimIndent(),
        source = "DW Automoción y Movilidad",
        timestampString = "HACE 48 M",
        imageCaption = "Prototipo eléctrico en certificación de carga de 800 V // DW y TÜV",
        keyFacts = listOf(
            "1.054 km de autonomía WLTP en paquete sólido de 800 V",
            "Carga rápida DC del 10% al 80% en 11,4 minutos",
            "91,2% de autonomía conservada en pruebas a -10 °C"
        ),
        crossCheckSources = listOf("Certificación TÜV SÜD", "Registro JNCAP", "DW Movilidad"),
        sources = listOf(
            SourcePatch("Registro TÜV SÜD", "hace 48 m", "«Ciclo en cámara fría validó 1.054 km WLTP y 11,4 min 10-80%.»", "Nivel 1 — Ente certificador"),
            SourcePatch("Registro de Seguridad JNCAP", "hace 1 h", "«Temperatura máxima bajo 62 °C en prueba de punción mecánica.»", "Nivel 1 — Laboratorio nacional"),
            SourcePatch("Mesa de Movilidad DW", "hace 1 h 15 m", "«Cargadores europeos mantuvieron curva pico de 392 kW.»", "Nivel 1 — Emisora")
        )
    ),
    "wire-ai-001" to StoryPatch(
        title = "NPR & BBC Tech: Aceleradores neuronales en móviles reducen 58% el gasto energético de IA local",
        summary = "Pruebas IEEE y MLPerf confirman modelos 7B de 4 bits ejecutándose 100% offline a 46 tokens/segundo.",
        content = """
            SAN FRANCISCO / CAMBRIDGE — Pruebas independientes de IEEE Hot Chips y MLPerf Mobile v4.1 muestran un ahorro del 58% en vatios por token y 46 tok/s en NPUs cifradas locales sin enviar paquetes a la nube.
        """.trimIndent(),
        source = "Tecnología NPR y BBC",
        timestampString = "HACE 1 H",
        imageCaption = "Oblea de silicio neuronal bajo inspección óptica // NPR e IEEE",
        keyFacts = listOf(
            "58% menos consumo energético por token en NPUs móviles",
            "46 tokens/s sostenidos offline sin telemetría en la nube",
            "Evaluado bajo suites estandarizadas MLPerf Mobile v4.1"
        ),
        crossCheckSources = listOf("Registro MLPerf Mobile v4.1", "Auditoría IEEE Micro", "BBC Tecnología"),
        sources = listOf(
            SourcePatch("Registro MLPerf Mobile v4.1", "hace 1 h", "«Ejecución INT4 registró 46 tok/s con 58% menos energía.»", "Nivel 1 — Benchmark abierto"),
            SourcePatch("Auditoría IEEE Micro", "hace 1 h 15 m", "«Memoria LPDDR5X unificada eliminó cuellos de banda DRAM.»", "Nivel 1 — Sociedad de ingeniería"),
            SourcePatch("Corresponsalía BBC Tech", "hace 1 h 30 m", "«Cero paquetes celulares o Wi-Fi emitidos en modo avión.»", "Nivel 1 — Emisora")
        )
    ),
    "wire-sports-f1-001" to StoryPatch(
        title = "Sky Sports & FIA: Motores 2026 de aerodinámica activa completan 5.000 km con e-combustible 100% sostenible",
        summary = "Bancos de la FIA validan unidad híbrida de 350 kW con cero hidrocarburos fósiles y 32% menos resistencia.",
        content = """
            SILVERSTONE / MARANELLO — La FIA homologó unidades 2026 con reparto 50/50 térmico-eléctrico (350 kW MGU-K), 8,5 MJ recuperables por vuelta y combustible sintético puro tras 5.000 km de ensayo.
        """.trimIndent(),
        source = "Sky News y FIA Técnica",
        timestampString = "HACE 2 H",
        imageCaption = "Chasis monoplaza en pruebas dentro de túnel de viento calibrado // Sky y FIA",
        keyFacts = listOf(
            "E-combustible 100% no fósil verificado en pruebas de 5.000 km",
            "Sistema eléctrico MGU-K de 350 kW equilibrado al 50/50",
            "Aerodinámica activa reduce la resistencia en recta un 32%"
        ),
        crossCheckSources = listOf("Boletín Técnico FIA", "Sky News", "Reuters"),
        sources = listOf(
            SourcePatch("Boletín Técnico FIA", "hace 2 h", "«Resistencia de 5.000 km completada con combustible sintético puro.»", "Nivel 1 — Ente automovilístico"),
            SourcePatch("Ingeniería Sky News", "hace 2 h 15 m", "«Modo X de baja carga midió reducción del 32% de resistencia.»", "Nivel 1 — Emisora"),
            SourcePatch("Reuters Motor", "hace 2 h 30 m", "«Los cuatro fabricantes oficiales superaron la auditoría química.»", "Nivel 1 — Agencia neutral")
        )
    ),
    "wire-media-001" to StoryPatch(
        title = "NHK & BBC Cultura: Alianza internacional preserva 14.000 acetatos de animación y compilaciones de videojuegos",
        summary = "Museos de Tokio, Londres y Rochester completan archivo sin pérdidas y sin DRM de piezas históricas.",
        content = """
            KIOTO / LONDRES — Fundaciones culturales de Japón, Reino Unido y EE. UU. abrieron un catálogo académico gratuito con 14.000 acetatos originales de anime, ROMs históricos y código fuente verificados por suma de comprobación.
        """.trimIndent(),
        source = "NHK Cultura y BBC Artes",
        timestampString = "HACE 3 H",
        imageCaption = "Bóveda de preservación de animación y medios interactivos // NHK y BFI",
        keyFacts = listOf(
            "14.000 compilaciones históricas de juegos y cels preservados",
            "Sumas de comprobación verificadas entre Tokio, Londres y Rochester",
            "Índice académico público lanzado sin muros de pago"
        ),
        crossCheckSources = listOf("Archivo Nacional de Cine Japón", "Archivo Nacional BFI", "NHK Artes"),
        sources = listOf(
            SourcePatch("Archivo Nacional de Cine de Japón", "hace 3 h", "«14.000 piezas catalogadas bajo normas digitales UNESCO.»", "Nivel 1 — Archivo cultural"),
            SourcePatch("Nota curatorial BFI", "hace 3 h 20 m", "«Paridad de sumas de control verificada entre Londres y Kioto.»", "Nivel 1 — Archivo nacional"),
            SourcePatch("Oficina de Artes NHK", "hace 3 h 35 m", "«Catálogo académico público abierto sin suscripciones comerciales.»", "Nivel 1 — Emisora")
        )
    )
)
