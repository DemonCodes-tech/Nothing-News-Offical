package com.example.localization

val STORIES_FR: Map<String, StoryPatch> = mapOf(
    "wire-pg-001" to StoryPatch(
        title = "UN OCHA publie un rapport vérifié sur l'aide humanitaire et le dessalement d'eau à Gaza centre",
        summary = "Le Bureau de coordination humanitaire de l'ONU enregistre la livraison de 480 000 litres d'eau potable et de carburant aux usines de Deir al-Balah.",
        content = """
            DEIR AL-BALAH, BANDE DE GAZA — L'UN OCHA a publié son bulletin quotidien documentant l'acheminement vérifié de 480 000 litres d'eau potable traitée vers les réservoirs du centre de Gaza.

            Logistique opérationnelle vérifiée :
            • Carburant : 34 200 litres de diesel livrés sous escorte de l'ONU pour alimenter les générateurs de la principale station de dessalement par osmose inverse à Deir al-Balah.
            • Couverture : Distribution vérifiée auprès d'environ 165 000 personnes déplacées sur quatre secteurs municipaux.
            • Hôpitaux : L'hôpital Al-Aqsa a reçu 12 000 litres de carburant d'urgence assurant les couveuses néonatales et soins intensifs.
            • Routes : Dégagement du corridor Salah al-Din permettant le passage sans incident de trois convois.
        """.trimIndent(),
        source = "Bureau de terrain UN OCHA",
        timestampString = "IL Y A 14 MIN",
        imageCaption = "Station de filtration par osmose inverse à Deir al-Balah // Audit photo UN OCHA",
        keyFacts = listOf(
            "480 000 litres d'eau potable livrés aux centres de distribution",
            "34 200 litres de diesel transférés aux générateurs de dessalement",
            "Réserve électrique continue maintenue à l'hôpital Al-Aqsa",
            "Corridor Salah al-Din dégagé et vérifié par les ingénieurs de l'ONU"
        ),
        crossCheckSources = listOf("Flash quotidien UN OCHA #389", "Registre logistique UNICEF", "Journal Croissant-Rouge palestinien", "Bulletin Eau OMS"),
        sources = listOf(
            SourcePatch("Flash quotidien UN OCHA #389", "il y a 14 min", "« 34 200 litres de carburant livrés ; production rétablie à 480 000 L/jour. »", "Niveau 1 — Supervision internationale"),
            SourcePatch("Registre logistique UNICEF", "il y a 22 min", "« Distribution d'eau potable confirmée pour 165 000 bénéficiaires à Deir al-Balah. »", "Niveau 1 — Agence de terrain"),
            SourcePatch("Journal Croissant-Rouge (PRCS)", "il y a 35 min", "« Convoi escorté arrivé sans incident à 14h15 heure locale via Salah al-Din. »", "Niveau 1 — Premiers secours")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Des publications affirmaient que 500 000 L d'eau avaient été perdus par rupture de canalisation.",
                "Rumeur contredite par les compteurs de l'UN OCHA : pression stable à 4,2 bars sans aucune rupture.",
                "Consensus vérifié : 480 000 L livrés intégralement dans les réservoirs."
            )
        )
    ),
    "wire-pg-002" to StoryPatch(
        title = "L'OMS coordonne l'évacuation médicale de 38 enfants via le corridor de Rafah",
        summary = "L'Organisation mondiale de la santé et ses partenaires documentent le transfert de 38 jeunes patients vers des hôpitaux spécialisés.",
        content = """
            GENÈVE / LE CAIRE — L'OMS confirme le transfert coordonné de 38 patients pédiatriques nécessitant chirurgie, oncologie (19 cas), orthopédie (14 cas) et cardiologie (5 cas), accompagnés de 44 proches vers des hôpitaux en Égypte, Jordanie et aux Émirats.
        """.trimIndent(),
        source = "Bureau Al Jazeera English",
        timestampString = "IL Y A 1 H",
        imageCaption = "File d'ambulances médicalisées au point de transfert // Al Jazeera & CICR",
        keyFacts = listOf(
            "38 patients pédiatriques transférés avec 44 accompagnants",
            "Priorité à 19 cas d'oncologie et 14 traumatismes complexes",
            "Transfert direct vers des hôpitaux universitaires spécialisés",
            "Plus de 9 200 patients enregistrés sur la liste d'attente"
        ),
        crossCheckSources = listOf("Rapport Cluster Santé OMS", "Registre Croissant-Rouge égyptien", "Manifeste CICR"),
        sources = listOf(
            SourcePatch("Rapport Cluster Santé OMS", "il y a 1 h", "« 38 enfants et 44 accompagnants enregistrés sans incident au corridor sud. »", "Niveau 1 — Agence spécialisée"),
            SourcePatch("Registre Croissant-Rouge égyptien", "il y a 1 h 15", "« 38 enfants stabilisés au triage et dirigés vers les CHU. »", "Niveau 1 — Logistique médicale"),
            SourcePatch("Manifeste de transfert CICR", "il y a 1 h 30", "« Facilitation neutre pour 38 cas cliniques avec identification biométrique. »", "Niveau 1 — Observateur neutre")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Des dépêches initiales mentionnaient 50 patients pédiatriques.",
                "Écart dû à l'inclusion simultanée de 12 adultes sur un manifeste parallèle distinct.",
                "Consensus établi : 38 enfants et 12 adultes (50 transferts au total)."
            )
        )
    ),
    "wire-pg-004" to StoryPatch(
        title = "La télémétrie satellite confirme la réparation de la ligne électrique Rafah–Khan Younès",
        summary = "Sentinel-2 de l'ESA et les ingénieurs du CICR valident la remise en service de 14 km de ligne 22 kV.",
        content = """
            GENÈVE — Une vérification indépendante confirme le remplacement de 28 pylônes et le test à 22 kV de la ligne alimentant deux stations d'épuration et cinq puits profonds à l'est de Khan Younès.
        """.trimIndent(),
        source = "France 24 International",
        timestampString = "IL Y A 3 H",
        imageCaption = "Chaînes d'isolateurs haute tension 22 kV vérifiées // France 24 & ESA",
        keyFacts = listOf(
            "Ligne électrique moyenne tension de 14 km restaurée",
            "28 pylônes et transformateurs 22 kV validés par le CICR",
            "Puits d'eau souterraine et stations d'épuration réalimentés",
            "Imagerie satellite multispectrale confirmant la continuité"
        ),
        crossCheckSources = listOf("Rapport Ingénierie CICR", "Journal GEDCO", "Archive Sentinel-2 ESA"),
        sources = listOf(
            SourcePatch("Rapport Eau & Habitat CICR", "il y a 3 h", "« 28 pylônes validés ; test 22 kV équilibré sans anomalie thermique. »", "Niveau 1 — Mission technique"),
            SourcePatch("Journal de distribution GEDCO", "il y a 3 h 15", "« Courant rétabli vers cinq stations de pompage à 11h30 UTC. »", "Niveau 2 — Opérateur réseau"),
            SourcePatch("Archive Sentinel-2 ESA", "il y a 3 h 40", "« Réflectance bande 8 confirmant la continuité sur 14 km. »", "Niveau 1 — Télémétrie scientifique")
        )
    ),
    "wire-cnn-001" to StoryPatch(
        title = "CNN : Le réseau d'alerte tsunami du Pacifique valide 45 bouées sous-marines DART-4",
        summary = "La NOAA et ses partenaires confirment une télémétrie acoustique en temps réel à 4 000 m de profondeur.",
        content = """
            WASHINGTON / TOKYO — Le Centre d'alerte aux tsunamis du Pacifique confirme 100% de disponibilité des 45 stations DART-4 avec détection millimétrique et latence satellite de 1,9 seconde.
        """.trimIndent(),
        source = "CNN International",
        timestampString = "IL Y A 28 MIN",
        imageCaption = "Bouée de télémétrie acoustique dans le Pacifique équatorial // CNN & NOAA",
        keyFacts = listOf(
            "45 capteurs de pression océanique profonde vérifiés",
            "Latence acoustique-satellite de 1,9 seconde confirmée",
            "Détection millimétrique des variations du niveau marin"
        ),
        crossCheckSources = listOf("Bulletin PTWC #142", "Unité océanographique JMA", "Bureau australien BoM"),
        sources = listOf(
            SourcePatch("Centre d'alerte tsunami NOAA", "il y a 28 min", "« Les 45 stations DART-4 transmettent sans perte de paquets. »", "Niveau 1 — Observation primaire"),
            SourcePatch("Unité océanographique JMA", "il y a 35 min", "« Liaisons acoustiques synchronisées sur la fosse nord-ouest. »", "Niveau 1 — Agence nationale"),
            SourcePatch("Bureau australien BoM", "il y a 45 min", "« Intégrité des données validée sous la charte du Pacifique. »", "Niveau 1 — Bureau régional")
        )
    ),
    "wire-bbc-001" to StoryPatch(
        title = "BBC : Protocole international établi pour les corridors maritimes de recherche arctique",
        summary = "L'OMI et les instituts polaires instaurent des couloirs de 20 milles marins et des zones zéro rejet.",
        content = """
            LONDRES — Le comité de sécurité maritime de l'OMI adopte des couloirs scientifiques de 20 milles marins dotés de transpondeurs environnementaux et interdit tout rejet à moins de 50 milles des mammifères marins.
        """.trimIndent(),
        source = "BBC News Monde",
        timestampString = "IL Y A 45 MIN",
        imageCaption = "Brise-glace scientifique civil en mission acoustique // BBC & OMI",
        keyFacts = listOf(
            "Corridors scientifiques normalisés de 20 milles marins",
            "Diffusion automatique en temps réel vers le World Data System",
            "Zones tampons strictes de préservation marine ratifiées"
        ),
        crossCheckSources = listOf("Bulletin Code Polaire OMI", "British Antarctic Survey", "Institut polaire norvégien"),
        sources = listOf(
            SourcePatch("Registre Code Polaire OMI", "il y a 45 min", "« Adoption unanime des paramètres Annexe VI pour navires civils. »", "Niveau 1 — Autorité maritime"),
            SourcePatch("Mémo British Antarctic Survey", "il y a 55 min", "« Coordonnées recoupées avec la cartographie acoustique. »", "Niveau 1 — Institut de recherche"),
            SourcePatch("Audit Institut polaire norvégien", "il y a 1 h", "« Relevés bathymétriques conformes aux zones de tirant d'eau sûres. »", "Niveau 1 — Autorité scientifique")
        )
    ),
    "wire-sky-001" to StoryPatch(
        title = "Sky News : Record d'équilibrage de 68 GW d'éolien en mer sur le réseau européen",
        summary = "ENTSO-E enregistre une fréquence stable autour de 50,00 Hz en mer du Nord sous des vents de 55 nœuds.",
        content = """
            LONDRES — ENTSO-E rapporte l'intégration de 68 GW d'éolien offshore sans bridage avec une fréquence maintenue entre 49,98 Hz et 50,02 Hz grâce aux compensateurs synchrones.
        """.trimIndent(),
        source = "Sky News",
        timestampString = "IL Y A 1 H",
        imageCaption = "Parc éolien offshore et station de conversion HVDC en mer du Nord // Sky News",
        keyFacts = listOf(
            "68 GW d'éolien en mer intégrés sans écrêtement",
            "Fréquence maintenue à ±0,02 Hz de la cible 50,00 Hz",
            "Interconnexions HVDC exploitées à 99,8%"
        ),
        crossCheckSources = listOf("Plateforme ENTSO-E", "National Grid ESO", "TenneT TSO"),
        sources = listOf(
            SourcePatch("Centre d'opérations ENTSO-E", "il y a 1 h", "« Fréquence stable autour de 50,00 Hz malgré 68 GW éoliens. »", "Niveau 1 — Autorité réseau"),
            SourcePatch("National Grid ESO", "il y a 1 h 10", "« Aucune surcharge thermique sur les terminaux North Sea Link. »", "Niveau 1 — Opérateur réseau"),
            SourcePatch("Registre TenneT TSO", "il y a 1 h 20", "« 12 000 MVAr d'inertie réactive fournis par condenseurs synchrones. »", "Niveau 1 — Opérateur système")
        )
    ),
    "wire-dw-001" to StoryPatch(
        title = "DW : Le synchrotron européen cartographie à l'échelle nanométrique des batteries solides",
        summary = "La tomographie X à 34 keV révèle la dissolution du soufre sous 50 nm avec 99,4% de rendement sur 40 cycles.",
        content = """
            BERLIN / GRENOBLE — Des chercheurs de l'ESRF ont capturé par holotomographie 3D sous 50 nanomètres la structure interne de batteries lithium-soufre solides maintenant 99,4% d'efficacité coulombique.
        """.trimIndent(),
        source = "DW (Deutsche Welle)",
        timestampString = "IL Y A 2 H",
        imageCaption = "Ligne de lumière synchrotron 34 keV à rayons X cohérents // DW & ESRF",
        keyFacts = listOf(
            "Tomographie 3D sous 50 nm de cathodes en fonctionnement",
            "12 cellules suivies sur 40 cycles électrochimiques continus",
            "Mécanisme de dégradation aux polysulfures localisé avec précision"
        ),
        crossCheckSources = listOf("Ligne ESRF ID16A", "Nature Energy", "Institut Max-Planck"),
        sources = listOf(
            SourcePatch("Registre technique ESRF", "il y a 2 h", "« Reconstruction 3D sous 50 nm de la distribution des cristaux Li2S. »", "Niveau 1 — Laboratoire primaire"),
            SourcePatch("Rédaction Nature Energy", "il y a 2 h 15", "« Données validées confirmant 99,4% de rétention sur 40 cycles. »", "Niveau 1 — Revue scientifique"),
            SourcePatch("Mémo Institut Max-Planck", "il y a 2 h 35", "« Stabilité cristalline confirmée par microscopie électronique TEM. »", "Niveau 1 — Institut de recherche")
        )
    ),
    "wire-nhk-001" to StoryPatch(
        title = "NHK : Le Japon déploie 1 200 km de câbles optiques sous-marins pour l'alerte sismique",
        summary = "La technologie DAS transforme les câbles de la fosse de Nankai en capteurs tous les 10 mètres.",
        content = """
            TOKYO — L'Agence météorologique du Japon convertit 1 200 km de fibres sous-marines en sismographes virtuels espacés de 10 m, accélérant de 8,4 secondes la détection des ondes P.
        """.trimIndent(),
        source = "NHK World-Japan",
        timestampString = "IL Y A 3 H",
        imageCaption = "Navire poseur de câble sismique à fibre optique // NHK & JMA",
        keyFacts = listOf(
            "1 200 km de câbles sous-marins transformés en capteurs sismiques",
            "Résolution d'un sismomètre virtuel tous les 10 mètres",
            "Gain de 8,4 secondes sur l'alerte précoce validé"
        ),
        crossCheckSources = listOf("Note technique JMA", "Observatoire JAMSTEC", "Institut sismique de Tokyo"),
        sources = listOf(
            SourcePatch("Communiqué technique JMA", "il y a 3 h", "« Interrogateurs laser DAS actifs sur 1 200 km en mer de Nankai. »", "Niveau 1 — Agence nationale"),
            SourcePatch("Journal marin JAMSTEC", "il y a 3 h 20", "« Arrivées des ondes P corrélées avec le réseau DONET. »", "Niveau 1 — Organisme marin"),
            SourcePatch("Institut sismique Univ. Tokyo", "il y a 3 h 40", "« Mesures de déformation vérifiées à 0,05 microdéformation près. »", "Niveau 1 — Institut académique")
        )
    ),
    "wire-bloom-001" to StoryPatch(
        title = "Bloomberg : La BRI boucle un essai de règlement atomique interbancaire entre 7 banques centrales",
        summary = "Le projet Agorá a simulé 125 000 transactions interbancaires multidevises en 3,8 secondes.",
        content = """
            NEW YORK / BÂLE — La Banque des règlements internationaux et 7 banques centrales confirment des règlements interbancaires atomiques de gros en 3,8 secondes au lieu de 48 heures, sans aucun compte citoyen impliqué.
        """.trimIndent(),
        source = "Bloomberg Television",
        timestampString = "IL Y A 4 H",
        imageCaption = "Terminaux de marchés et tour de compensation monétaire // Bloomberg & BRI",
        keyFacts = listOf(
            "125 000 règlements de gros testés sur 5 paires de devises",
            "Délai ramené de 48 heures à 3,8 secondes",
            "7 banques centrales et 40 institutions commerciales participantes"
        ),
        crossCheckSources = listOf("BIS Innovation Hub", "Fed de New York", "Banque d'Angleterre"),
        sources = listOf(
            SourcePatch("Rapport BRI Innovation Hub #41", "il y a 4 h", "« Le projet Agorá a démontré un règlement atomique en 3,8 secondes. »", "Niveau 1 — Institution monétaire"),
            SourcePatch("Recherche Fed de New York", "il y a 4 h 20", "« Règlement synchronisé PvP validé entre participants institutionnels. »", "Niveau 1 — Banque centrale"),
            SourcePatch("Audit Banque d'Angleterre", "il y a 4 h 40", "« Conformité vérifiée sans accès aux comptes bancaires de détail. »", "Niveau 1 — Banque centrale")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Des messages viraux prétendaient que l'épargne des citoyens serait convertie en MNBC obligatoire.",
                "La BRI confirme qu'Agorá concerne uniquement la compensation interbancaire de gros.",
                "Consensus vérifié : 100% interbancaire de gros, aucun compte particulier concerné."
            )
        )
    ),
    "wire-reu-001" to StoryPatch(
        title = "Reuters : La Cour internationale de justice fixe l'audience sur le plateau continental maritime",
        summary = "Le greffe de La Haye enregistre 1 420 pages de preuves cartographiques pour l'ouverture du 14 octobre 2026.",
        content = """
            LA HAYE — La Cour internationale de justice fixe au 14 octobre 2026 les plaidoiries orales publiques devant 15 juges permanents selon les principes de la CNUDM.
        """.trimIndent(),
        source = "Reuters Fact Desk",
        timestampString = "IL Y A 5 H",
        imageCaption = "Grande salle de justice du Palais de la Paix // Reuters & CIJ",
        keyFacts = listOf(
            "Audiences orales publiques fixées au 14 octobre 2026",
            "1 420 pages de preuves bathymétriques et cartes déposées",
            "Collège de 15 juges réuni selon les règles de la CNUDM"
        ),
        crossCheckSources = listOf("Communiqué CIJ 2026/18", "Registre ONU DOALOS", "Cour permanente d'arbitrage"),
        sources = listOf(
            SourcePatch("Communiqué officiel CIJ #2026/18", "il y a 5 h", "« La Cour fixe au 14 octobre 2026 l'ouverture des audiences orales. »", "Niveau 1 — Source judiciaire"),
            SourcePatch("Division Océans ONU DOALOS", "il y a 5 h 25", "« Demandes de plateau continental vérifiées selon la CNUDM. »", "Niveau 1 — Secrétariat ONU"),
            SourcePatch("Cour permanente d'arbitrage", "il y a 5 h 45", "« Calendrier judiciaire international synchronisé à La Haye. »", "Niveau 1 — Registre international")
        )
    ),
    "wire-us-policy-001" to StoryPatch(
        title = "AP & NPR : Le Sénat américain approuve en commission la loi de modernisation du réseau électrique",
        summary = "Le projet S.4112 plafonne les permis fédéraux de transport à 24 mois avec neutralité budgétaire CBO.",
        content = """
            WASHINGTON — La commission sénatoriale de l'énergie a voté à 15 contre 4 l'avancement du texte bipartisan S.4112 accélérant les autorisations de lignes électriques inter-États.
        """.trimIndent(),
        source = "Bureau Congrès NPR & AP",
        timestampString = "IL Y A 1 H",
        imageCaption = "Dôme du Capitole lors de la session de commission // AP & Congress.gov",
        keyFacts = listOf(
            "Plafond d'examen environnemental de 24 mois pour les lignes",
            "Adopté en commission par 15 voix contre 4 des deux partis",
            "Impact neutre sur le déficit sur 10 ans selon le CBO"
        ),
        crossCheckSources = listOf("Congress.gov S.4112", "Score CBO", "Associated Press"),
        sources = listOf(
            SourcePatch("Registre législatif Congress.gov", "il y a 1 h", "« Vote de commission 15-4 favorable au texte S.4112. »", "Niveau 1 — Source législative"),
            SourcePatch("Congressional Budget Office (CBO)", "il y a 1 h 15", "« Estimation de neutralité budgétaire sur 10 ans vérifiée. »", "Niveau 1 — Office non partisan"),
            SourcePatch("Associated Press Washington", "il y a 1 h 30", "« Débat en séance plénière confirmé pour la semaine prochaine. »", "Niveau 1 — Agence neutre")
        )
    ),
    "wire-us-right-001" to StoryPatch(
        title = "Reuters & WSJ : La Chambre débat de la déduction fiscale d'équipement industriel et des plafonds 2027",
        summary = "Les élus examinent l'amortissement immédiat à 100% des PME face aux limites de dépenses fédérales.",
        content = """
            WASHINGTON — La commission des voies et moyens examine le maintien de la déduction immédiate à 100% pour les équipements des PME, sur fond de divergences entre modèles budgétaires dynamiques et statiques.
        """.trimIndent(),
        source = "Reuters Congrès",
        timestampString = "IL Y A 2 H",
        imageCaption = "Salle de commission du Capitole avant examen budgétaire // Reuters",
        keyFacts = listOf(
            "Maintien de l'amortissement immédiat à 100% pour les PME",
            "Association de plafonds de dépenses et d'allègements réglementaires",
            "Écart entre modèles dynamiques et statiques clairement signalé"
        ),
        crossCheckSources = listOf("Commission Ways & Means", "Comité mixte fiscalité JCT", "Reuters"),
        sources = listOf(
            SourcePatch("Compte rendu Ways & Means", "il y a 2 h", "« Le projet préserve la déduction immédiate à 100%. »", "Niveau 1 — Acte législatif"),
            SourcePatch("Comité mixte sur la fiscalité", "il y a 2 h 20", "« Modélisation préliminaire des recettes publiée. »", "Niveau 1 — Comité non partisan"),
            SourcePatch("Reuters Politique", "il y a 2 h 30", "« Amendements transpartisans inscrits pour l'audition de jeudi. »", "Niveau 1 — Agence neutre")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "Partisans et critiques citent des effets divergents sur le déficit à 5 ans.",
                "Les modèles dynamiques s'écartent des bases statiques du CBO de 180 milliards de dollars sur 5 ans.",
                "Texte validé en pré-examen de commission ; score final du CBO attendu."
            )
        )
    ),
    "wire-uk-parl-001" to StoryPatch(
        title = "BBC & Guardian : Le Parlement britannique audite le triage numérique du NHS et le rail public",
        summary = "Westminster publie l'amélioration des délais dans 18 hôpitaux et les prévisions budgétaires OBR.",
        content = """
            LONDRES — Les commissions parlementaires ont constaté une baisse des retards de diagnostic dans 18 trusts du NHS grâce à la réservation numérique ainsi que les jalons de transition ferroviaire.
        """.trimIndent(),
        source = "BBC News Westminster",
        timestampString = "IL Y A 2 H",
        imageCaption = "Session de commission parlementaire au Palais de Westminster // BBC News",
        keyFacts = listOf(
            "18 trusts du NHS signalent un meilleur débit du triage numérique",
            "Examen transpartisan des prévisions de coûts OBR",
            "Calendrier détaillé des transferts de franchises ferroviaires"
        ),
        crossCheckSources = listOf("Archives Hansard du Parlement", "OBR Royaume-Uni", "BBC News"),
        sources = listOf(
            SourcePatch("Registre Hansard du Parlement", "il y a 2 h", "« Amélioration des délais consignée dans 18 trusts. »", "Niveau 1 — Archive parlementaire"),
            SourcePatch("Office for Budget Responsibility", "il y a 2 h 15", "« Audit financier de la transition ferroviaire réalisé. »", "Niveau 1 — Audit indépendant"),
            SourcePatch("Bureau BBC Westminster", "il y a 2 h 30", "« Amendements déposés par les députés conservateurs et Lib Dem. »", "Niveau 1 — Audiovisuel public")
        )
    ),
    "wire-ca-de-in-001" to StoryPatch(
        title = "DW, CBC & Reuters : Pacte de sûreté IA et calcul souverain signé entre le G7 et l'Inde",
        summary = "Les ministères de la Recherche ratifient des benchmarks ouverts partagés entre supercalculateurs publics.",
        content = """
            OTTAWA / BERLIN / NEW DELHI — Le G7, l'Inde et l'Australie harmonisent leurs centres publics de supercalcul pour auditer de manière ouverte et sans verrou propriétaire la sûreté des grands modèles d'IA.
        """.trimIndent(),
        source = "CBC News & DW International",
        timestampString = "IL Y A 3 H",
        imageCaption = "Sommet international sur le calcul scientifique souverain // CBC & DW",
        keyFacts = listOf(
            "Normes ouvertes d'évaluation de sûreté signées par G7 + Inde",
            "Coordination des supercalculateurs publics nationaux",
            "Interdiction de tout verrouillage propriétaire par le traité"
        ),
        crossCheckSources = listOf("Secrétariat Processus IA Hiroshima G7", "Ministère BMBF Allemagne", "CBC News"),
        sources = listOf(
            SourcePatch("Secrétariat Processus IA G7", "il y a 3 h", "« Suite d'évaluation ouverte adoptée par 12 instituts partenaires. »", "Niveau 1 — Organisme multilatéral"),
            SourcePatch("Ministère fédéral BMBF", "il y a 3 h 20", "« Normes des clusters UE et G7 harmonisées. »", "Niveau 1 — Ministère"),
            SourcePatch("Bureau scientifique CBC", "il y a 3 h 30", "« Début des essais conjoints entre laboratoires canadiens et indiens. »", "Niveau 1 — Média public")
        )
    ),
    "wire-sports-001" to StoryPatch(
        title = "BBC Sport & FIFA : Le suivi optique semi-automatique du hors-jeu validé à 4,2 secondes",
        summary = "Douze caméras à 50 Hz réduisent le temps d'arbitrage vidéo du hors-jeu sous les 4,2 secondes.",
        content = """
            ZURICH / LONDRES — La FIFA et l'IFAB certifient les systèmes à 50 Hz suivant 29 points squelettiques synchronisés avec le capteur IMU à 500 Hz du ballon, abaissant le délai moyen de 34 s à 4,2 s.
        """.trimIndent(),
        source = "BBC Sport",
        timestampString = "IL Y A 35 MIN",
        imageCaption = "Stade international lors de la calibration optique // BBC Sport & IFAB",
        keyFacts = listOf(
            "Capteur ballon 500 Hz associé au suivi optique 29 points",
            "Délai médian du hors-jeu réduit à 4,2 secondes",
            "Homologué pour les qualifications continentales"
        ),
        crossCheckSources = listOf("Circulaire technique IFAB #29", "BBC Sport", "Reuters Sports"),
        sources = listOf(
            SourcePatch("Circulaire IFAB #29", "il y a 35 min", "« Calibration optique 50 Hz réussie dans les 18 stades inspectés. »", "Niveau 1 — Instance dirigeante"),
            SourcePatch("Données BBC Sport", "il y a 42 min", "« Latence médiane mesurée en direct à 4,2 s depuis la frappe. »", "Niveau 1 — Diffuseur"),
            SourcePatch("Archives Reuters Sports", "il y a 50 min", "« Délégués fédéraux unanimes sur les spécifications stades. »", "Niveau 1 — Agence de presse")
        )
    ),
    "wire-cars-001" to StoryPatch(
        title = "DW : Les batteries solides EV dépassent 1 050 km WLTP en hiver selon TÜV et JNCAP",
        summary = "Les essais à -10 °C confirment 1 054 km d'autonomie, 91,2% de rétention et une charge 10–80% en 11,4 minutes.",
        content = """
            MUNICH / NAGOYA — Les bancs d'essai hivernaux audités par TÜV SÜD et JNCAP valident 1 054 km WLTP, une charge rapide 400 kW en 11,4 minutes et aucun emballement thermique lors des tests de perforation.
        """.trimIndent(),
        source = "DW Automobile & Mobilité",
        timestampString = "IL Y A 48 MIN",
        imageCaption = "Prototype électrique en certification de charge rapide 800 V // DW & TÜV",
        keyFacts = listOf(
            "1 054 km d'autonomie homologuée WLTP sur architecture 800 V",
            "Recharge rapide 10% à 80% effectuée en 11,4 minutes",
            "91,2% d'autonomie conservée à -10 °C en test hivernal"
        ),
        crossCheckSources = listOf("Certification TÜV SÜD", "Registre sécurité JNCAP", "DW Mobilité"),
        sources = listOf(
            SourcePatch("Journal certification TÜV SÜD", "il y a 48 min", "« Cycle chambre froide : 1 054 km WLTP et 11,4 min 10-80%. »", "Niveau 1 — Organisme de test"),
            SourcePatch("Registre JNCAP Japon", "il y a 1 h", "« Test de perforation : température maximale sous 62 °C. »", "Niveau 1 — Laboratoire national"),
            SourcePatch("Bureau Mobilité DW", "il y a 1 h 15", "« Courbe soutenue à 392 kW validée sur bornes autoroutières. »", "Niveau 1 — Diffuseur")
        )
    ),
    "wire-ai-001" to StoryPatch(
        title = "NPR & BBC Tech : Les NPU embarqués réduisent de 58% la consommation IA des smartphones",
        summary = "Les tests IEEE et MLPerf valident l'exécution locale 4-bit à 46 jetons/seconde sans cloud.",
        content = """
            SAN FRANCISCO / CAMBRIDGE — Les mesures IEEE Hot Chips montrent une baisse de 58% des watts par jeton à 46 tok/s sur modèles 7B multimodaux 4-bit entièrement chiffrés en mémoire locale.
        """.trimIndent(),
        source = "NPR & BBC Technologie",
        timestampString = "IL Y A 1 H",
        imageCaption = "Plaquette de processeur neuronal sous inspection optique // NPR & IEEE",
        keyFacts = listOf(
            "58% de consommation énergétique en moins par jeton sur NPU mobile",
            "46 jetons/seconde maintenus 100% hors ligne sans télémétrie cloud",
            "Évalué selon les suites standardisées MLPerf Mobile v4.1"
        ),
        crossCheckSources = listOf("Registre MLPerf Mobile v4.1", "Audit IEEE Micro", "BBC Technologie"),
        sources = listOf(
            SourcePatch("Registre MLPerf Mobile v4.1", "il y a 1 h", "« Exécution INT4 mesurée à 46 tok/s avec -58% d'énergie. »", "Niveau 1 — Benchmark ouvert"),
            SourcePatch("Audit matériel IEEE Micro", "il y a 1 h 15", "« Bande passante LPDDR5X unifiée éliminant les goulots DRAM. »", "Niveau 1 — Société d'ingénierie"),
            SourcePatch("Journal BBC Technologie", "il y a 1 h 30", "« Zéro paquet réseau émis en mode avion lors des tests. »", "Niveau 1 — Diffuseur")
        )
    ),
    "wire-sports-f1-001" to StoryPatch(
        title = "Sky Sports & FIA : Les groupes propulseurs 2026 réussissent 5 000 km au carburant 100% synthétique",
        summary = "L'architecture hybride 350 kW à aérodynamique active réduit la traînée de 32% sans hydrocarbure fossile.",
        content = """
            SILVERSTONE / MARANELLO — La FIA publie les essais d'homologation 2026 : 5 000 km sur banc avec carburant synthétique décarboné, récupération 8,5 MJ/tour et réduction de traînée de 32%.
        """.trimIndent(),
        source = "Sky News & FIA Technique",
        timestampString = "IL Y A 2 H",
        imageCaption = "Châssis monoplace d'essai en soufflerie calibrée // Sky & FIA",
        keyFacts = listOf(
            "Carburant synthétique 100% non fossile validé sur 5 000 km",
            "MGU-K 350 kW à partage électrique/thermique 50/50",
            "Aérodynamique active réduisant de 32% la traînée en ligne droite"
        ),
        crossCheckSources = listOf("Bulletin technique FIA", "Sky News", "Reuters"),
        sources = listOf(
            SourcePatch("Bulletin technique FIA", "il y a 2 h", "« Endurance 5 000 km achevée avec e-carburant 100% synthétique. »", "Niveau 1 — Instance sport auto"),
            SourcePatch("Ingénierie Sky News", "il y a 2 h 15", "« Mode X faible traînée mesuré à -32% en soufflerie. »", "Niveau 1 — Diffuseur"),
            SourcePatch("Reuters Motorsport", "il y a 2 h 30", "« Les quatre motoristes officiels ont validé l'audit chimie carburant. »", "Niveau 1 — Agence neutre")
        )
    ),
    "wire-media-001" to StoryPatch(
        title = "NHK & BBC Culture : L'Alliance internationale archive 14 000 cellulos d'anime et builds de jeux",
        summary = "Les musées de Tokyo, Londres et Rochester achèvent la conservation sans perte et sans DRM.",
        content = """
            KYOTO / LONDRES — Des institutions culturelles au Japon, au Royaume-Uni et aux États-Unis ouvrent un catalogue académique gratuit regroupant 14 000 cellulos d'animation, ROMs et codes sources préservés par somme de contrôle.
        """.trimIndent(),
        source = "NHK Culture & BBC Arts",
        timestampString = "IL Y A 3 H",
        imageCaption = "Chambre d'archivage de cellulos d'animation et jeux interactifs // NHK & BFI",
        keyFacts = listOf(
            "14 000 builds historiques de jeux et cellulos préservés",
            "Parité de somme de contrôle entre Tokyo, Londres et Rochester",
            "Index académique ouvert sans péage numérique dans le monde entier"
        ),
        crossCheckSources = listOf("Archives nationales du film Tokyo", "BFI National Archive", "NHK Arts"),
        sources = listOf(
            SourcePatch("National Film Archive of Japan", "il y a 3 h", "« 14 000 pièces indexées selon les règles numériques UNESCO. »", "Niveau 1 — Archive culturelle"),
            SourcePatch("Note curatoriale BFI", "il y a 3 h 20", "« Parité des sommes de contrôle vérifiée entre Londres et Kyoto. »", "Niveau 1 — Archive nationale"),
            SourcePatch("Bureau Arts NHK", "il y a 3 h 35", "« Catalogue public ouvert sans aucun mur payant commercial. »", "Niveau 1 — Diffuseur")
        )
    )
)
