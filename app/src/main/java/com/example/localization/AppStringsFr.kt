package com.example.localization

import com.example.ui.components.AppReleaseNote
import com.example.ui.components.CURRENT_RELEASE_VERSION

val FR_STRINGS: AppText = object : AppText {
    override val navFeed = "Actualités"
    override val navSaved = "Enregistrés"
    override val navSettings = "Paramètres"
    override val navSavedCountFmt = "Enregistrés (%d)"
    override val feedHeaderNothing = "NewsThing // FLUX DIRECT"
    override val feedHeaderMaterial = "Fil NewsThing"
    override val updatingWirePrefix = "ACTUALISATION"
    override val updatingStories = "Mise à jour des articles..."
    override val liveFullNothingFmt = "DIRECT %s • COMPLET IN-APP"
    override val liveFullMaterial = "Flux direct • Articles complets intégrés"
    override val outletsSyncInFmt = "SYNCHRO MÉDIAS // DANS %s"
    override val outletsCheckInFmt = "Vérification des sources dans %s"
    override val syncNowNothing = "[SYNCHRONISER]"
    override val syncNowMaterial = "Synchroniser"
    override val tutorialButtonDesc = "Tutoriel animé et configuration"
    override val searchFeedsDesc = "Rechercher dans les flux"
    override val savedArchiveDesc = "Archives hors ligne"
    override val appSettingsDesc = "Paramètres et choix du thème"
    override val searchWiresNothing = "RECHERCHER DÉPÊCHES, SOURCES, TAGS..."
    override val searchWiresMaterial = "Rechercher articles, chaînes, faits..."
    override val clearSearchDesc = "Effacer la recherche"
    override val closeDesc = "Fermer"
    override val backDesc = "Retour"

    override val globalOutletsNothing = "MÉDIAS MONDIAUX (A-Z) • ÉPINGLER OU FILTRER"
    override val globalOutletsMaterial = "Chaînes mondiales (Filtrer • Étoile pour épingler)"
    override val viewAzNothing = "[VOIR A-Z]"
    override val viewAzMaterial = "Tout A-Z"
    override val allChannelsLabel = "Toutes les chaînes"
    override val allBadgeShort = "TOUS"
    override val azDirNothing = "ANNUAIRE MONDIAL DES MÉDIAS (A-Z)"
    override val azDirMaterial = "Plus de 100 médias mondiaux (A-Z)"
    override val verifiedChannelsFmt = "%d CHAÎNES MONDIALES VÉRIFIÉES"
    override val searchChannelsNothing = "RECHERCHER CHAÎNES (CNN, BBC, AL JAZEERA, DW...)"
    override val searchChannelsMaterial = "Rechercher un média ou un pays..."
    override val combinedGlobalNothing = "FLUX MONDIAL COMBINÉ (TOUTES CHAÎNES)"
    override val combinedGlobalMaterial = "Flux mondial combiné (Toutes les chaînes)"
    override val combinedGlobalDesc = "Inclut Reuters, AP, CNN, BBC, Al Jazeera, NHK et DW"
    override val activeTag = "ACTIF"
    override val selectedTag = "SÉLECTIONNÉ"

    override val categoriesBtnNothingFmt = "CATÉGORIES (%d)"
    override val categoriesBtnMaterialFmt = "Mes catégories (%d)"
    override val chooseCategoriesDesc = "Choisir les catégories pour Mon Fil"
    override val myFeedLensNothingFmt = "MON FIL // %1\$s • %2\$s%3\$s"
    override val myFeedLensMaterialFmt = "Mon Fil • %1\$s • %2\$s%3\$s"
    override val myFeedSubFmt = "%d catégories actives • Classement prioritaire"
    override val worldWireNothing = "FIL MONDIAL // TOUTES CHAÎNES ET AUDIT"
    override val worldWireMaterial = "Monde • Bureau international sans filtre"
    override val worldWireDesc = "Toutes les dépêches internationales vérifiées de toutes sources et opinions"
    override val editNothing = "[MODIFIER]"
    override val editMaterial = "Personnaliser"
    override val palestineTitleNothing = "DÉPÊCHES HUMANITAIRES // PALESTINE & GAZA"
    override val palestineTitleMaterial = "Palestine & Gaza • Rapports de terrain vérifiés"
    override val palestineDesc = "Dépêches humanitaires, médicales et d'infrastructure vérifiées par 3 sources (UN OCHA, OMS, CICR)."
    override val filteredNothingFmt = "FILTRÉ // %s"
    override val filteredMaterialFmt = "Filtré : %s"
    override val outletTagPrefix = "MÉDIA :"
    override val resetNothing = "[RÉINITIALISER]"
    override val resetMaterial = "Réinitialiser"
    override val dispatchesCountNothingFmt = "AUDIT 3 SOURCES // %d DÉPÊCHES"
    override val dispatchesCountMaterialFmt = "%d rapports vérifiés"
    override val recheckNothing = "[REVÉRIFIER]"
    override val reverifyMaterial = "Revérifier"
    override val refreshDesc = "Actualiser le flux"
    override val noReportsNothing = "AUCUN RAPPORT POUR CE FILTRE"
    override val noReportsMaterial = "Aucun rapport vérifié correspondant"
    override val noReportsHint = "Réinitialisez le filtre média ou catégorie, ou passez à l'onglet Monde."
    override val resetAllNothing = "[RÉINITIALISER TOUS LES FILTRES]"
    override val selectDispatchNothing = "SÉLECTIONNEZ UNE DÉPÊCHE À GAUCHE POUR AUDITER LES SOURCES"
    override val selectDispatchMaterial = "Sélectionnez un article vérifié à gauche pour inspecter les sources"

    override val contestedBadgeNothing = "CONTESTÉ"
    override val contestedBadgeMaterial = "Affirmation contestée"
    override val fullInApp = "COMPLET IN-APP"
    override val inAppReady = "Prêt in-app"
    override val fullStoryReady = "Article complet disponible"
    override val inAppReader = "Lecteur intégré"
    override val updatingStory = "Actualisation de l'article complet..."
    override val loadingFullStory = "Chargement de l'article complet..."
    override val updatedViaSync = "Mis à jour via la synchro"
    override val updatedJustNow = "Mis à jour à l'instant"
    override val checkedAtFmt = "Vérifié à %s"
    override val liveWireCurrentFmt = "Flux en direct à %s"
    override val updatedAtFmt = "Mis à jour à %s"
    override val cachedInApp = "Article complet en cache local"
    override val fullReportCaptionFmt = "%s // Rapport complet vérifié"
    override val readMinutesNothingFmt = "%d MIN LECTURE"
    override val readMinutesShortFmt = "%d MIN"
    override val readProgressPrefix = "LU"
    override val readingProgressLabel = "Progression de lecture"
    override val savedReadingProgressPrefix = "PROGRESSION ENREGISTRÉE"
    override val factPercentFmt = "FAITS %d%%"
    override val sourcesCountFmt = "%d SOURCES"
    override val zeroBiasTag = "0% BIAIS"
    override val wirePhotoNothing = "PHOTO PRESSE // VÉRIFIÉE 3 SOURCES"
    override val wirePhotoMaterial = "Photo vérifiée"
    override val readingPaneNothing = "VOLET LECTURE // %s"
    override val verifiedWireMaterial = "Dépêche vérifiée"
    override val readerTextSizeDescFmt = "Taille du texte : %s"
    override val scaleCompactLabel = "COMPACT"
    override val scaleStandardLabel = "STANDARD"
    override val scaleLargeLabel = "GRAND"
    override val scaleMediumLabel = "Moyen"
    override val scaleExtraLargeLabel = "Très grand"
    override val shareTitle = "Partager le rapport vérifié"
    override val shareFooter = "Vérifié par l'audit 3 sources via NewsThing."
    override val savedDesc = "Enregistré"
    override val saveOfflineDesc = "Sauvegarder hors ligne"
    override val chronologicalNothing = "RÉSUMÉ DES FAITS VÉRIFIÉS :"
    override val chronologicalMaterial = "Faits vérifiés clés :"
    override val sourceAuditNothing = "REGISTRE DE VÉRIFICATION CROISÉE (3 SOURCES)"
    override val sourceAuditMaterial = "Registre de vérification à 3 sources"
    override val sourceAuditDesc = "Chaque information est recoupée avec au moins 3 organismes primaires indépendants sans biais éditorial."
    override val verifiedSourceDesc = "Source vérifiée"
    override val verifiedTimeFmt = "VÉRIFIÉ // %s"
    override val discrepancyNothing = "[DIVERGENCE SIGNALÉE // VÉRIFICATION]"
    override val discrepancyMaterial = "Divergence d'affirmation signalée"
    override val varianceNothing = "AUDIT DE VARIANCE :"
    override val varianceMaterial = "Divergence entre sources :"
    override val consensusNothing = "FAIT CONSENSUEL ÉTABLI :"
    override val consensusMaterial = "Fait consensuel vérifié :"

    override val savedTitleNothing = "ARCHIVES HORS LIGNE // DÉPÊCHES"
    override val savedTitleMaterial = "Bibliothèque enregistrée"
    override val savedCountNothingFmt = "%d DÉPÊCHES EN CACHE LOCAL"
    override val savedCountMaterialFmt = "%d articles disponibles hors ligne"
    override val clearAllNothing = "[TOUT EFFACER]"
    override val clearAllMaterial = "Tout effacer"
    override val offlineActiveNothing = "MODE HORS LIGNE ACTIF"
    override val offlineActiveMaterial = "Lecture hors ligne activée"
    override val offlineActiveDesc = "Les articles enregistrés, textes complets, images et audits 3 sources restent accessibles sans Internet."
    override val savedSearchNothing = "RECHERCHER ARTICLES, SOURCES..."
    override val savedSearchMaterial = "Rechercher dans la bibliothèque..."
    override val offlineEmptyNothing = "ARCHIVE HORS LIGNE VIDE"
    override val offlineEmptyMaterial = "Aucun article enregistré"
    override val offlineEmptyHint = "Touchez l'icône signet sur n'importe quel article pour le lire hors ligne."
    override val browseWiresNothing = "PARCOURIR LE FLUX"
    override val browseWiresMaterial = "Parcourir les actualités"
    override val noSavedMatchNothing = "AUCUN ARTICLE ENREGISTRÉ CORRESPONDANT"
    override val noSavedMatchMaterial = "Aucun résultat enregistré"
    override val clearSearchNothing = "[EFFACER]"
    override val clearSearchMaterial = "Effacer la recherche"
    override val clearDialogNothing = "VIDER L'ARCHIVE HORS LIGNE ?"
    override val clearDialogMaterial = "Effacer tous les articles enregistrés ?"
    override val clearDialogBodyFmt = "Ceci supprime définitivement les %d articles enregistrés de votre appareil. Action irréversible."
    override val clearConfirmNothing = "TOUT EFFACER"
    override val cancelNothing = "ANNULER"
    override val cancelMaterial = "Annuler"
    override val removeOfflineDesc = "Supprimer du stockage hors ligne"

    override val ptrChecking = "VÉRIFICATION DES FLUX EN DIRECT..."
    override val ptrPull = "TIRER POUR VÉRIFIER L'ACTUALITÉ"

    override val settingsTitleNothing = "CONFIGURATION SYSTÈME"
    override val settingsTitleMaterial = "Paramètres"
    override val languageSectionNothing = "LANGUE // AUTO OU MANUEL"
    override val languageSectionMaterial = "Langue de l'application"
    override val languageAutoTitleNothing = "LANGUE DE L'APPAREIL (AUTO)"
    override val languageAutoTitleMaterial = "Langue de l'appareil (Auto)"
    override val languageAutoDescFmt = "Détectée depuis l'appareil : %s"
    override val languageManualNote = "Traduit instantanément tous les écrans, les astuces de Marin, les alertes et les articles intégrés."
    override val designSystemNothing = "MOTEUR VISUEL"
    override val designSystemMaterial = "Système de design"
    override val nothingOsTitle = "NOTHING OS (MONOCHROME)"
    override val nothingOsDesc = "Contraste industriel fort, typographie Space Mono, bordures 1px et Rouge Signal."
    override val materialYouTitle = "Material You (M3 Expressif)"
    override val materialYouDesc = "Couleurs adaptatives du fond d'écran, formes organiques, physique tactile et titres Playfair."
    override val activeDesc = "Actif"
    override val darkThemeNothing = "THÈME SOMBRE OLED"
    override val darkThemeMaterial = "Mode sombre"
    override val darkNothingDesc = "Noir pur OLED #0D0D0D économisant les pixels."
    override val lightNothingDesc = "Contraste papier clair industriel #F4F4F4."
    override val darkMaterialDesc = "Palette nocturne douce et expressive."
    override val lightMaterialDesc = "Surfaces claires adaptatives pour la journée."
    override val hapticsNothing = "RETOUR HAPTIQUE // TACTILE"
    override val hapticsMaterial = "Retour haptique tactile"
    override val hapticsNothingOn = "Clics mécaniques nets sur boutons, formes et ondes de points."
    override val hapticsMaterialOn = "Ressorts tactiles subtils sur interrupteurs, cartes et formes flottantes."
    override val hapticsMuted = "Les vibrations tactiles sont désactivées dans toute l'application."
    override val myFeedCardNothing = "PERSONNALISATION MON FIL // COURONNE"
    override val myFeedCardMaterial = "Personnalisation de Mon Fil"
    override val wizardNothing = "[ASSISTANT]"
    override val wizardMaterial = "Assistant de config."
    override val notifCardNothing = "NOTIFICATIONS // PRÉFÉRENCES"
    override val notifCardMaterial = "Alertes d'actualités urgentes"
    override val notifCardDesc = "Alertes strictes sans suivi filtrées directement sur votre appareil :"
    override val notifNaturalTitle = "Catastrophes naturelles à l'étranger"
    override val notifNaturalDesc = "Séismes 7.0+, tsunamis et typhons"
    override val notifHumanitarianTitle = "Dépêches crise Palestine & Gaza"
    override val notifHumanitarianDesc = "Rapports vérifiés UN OCHA, UNRWA et CICR"
    override val notifHealthTitle = "Alertes santé mondiale OMS"
    override val notifHealthDesc = "Bulletins épidémiques et santé publique vérifiés"
    override val notifScienceTitle = "Télémétrie science & climat"
    override val notifScienceDesc = "Données synchrotron, climat et environnement"
    override val notifEconomyTitle = "Économie mondiale & banques centrales"
    override val notifEconomyDesc = "Règlements monétaires et marchés"
    override val bgEngineNothing = "MOTEUR ARRIÈRE-PLAN & PERMISSIONS"
    override val bgEngineMaterial = "Mises à jour en arrière-plan"
    override val factProtocolNothing = "PROTOCOLE D'AUDIT 3 SOURCES"
    override val factProtocolMaterial = "Protocole de vérification à 3 sources"
    override val factProtocolBody = "1. Règle des 3 sources : Aucun article n'est publié sans confirmation indépendante d'au moins trois institutions vérifiées (UN OCHA, OMS, CICR, AP, Reuters, ESA, BRI).\n\n2. Audit des divergences : Si des chiffres ou rumeurs divergent, les écarts sont isolés en Rouge Signal avec le consensus établi.\n\n3. Registre transparent : Chaque article affiche extraits directs, indices de fiabilité et horodatages.\n\n4. Zéro adjectif éditorial : Filtrage automatique garantissant une information 100% factuelle."
    override val tutorialCardNothing = "TUTORIEL ANIMÉ INTERACTIF"
    override val tutorialCardMaterial = "Tutoriel et animations"
    override val tutorialCardDesc = "Parcourez le sélecteur de langue, le protocole 3 sources, les alertes et les thèmes dual-OS."
    override val replayNothing = "[REJOUER]"
    override val playMaterial = "Lancer"
    override val latestBadgeFmt = "DERNIÈRE %s"
    override val currentBadge = "ACTUELLE"
    override val whatsOldNothing = "ANCIENNE ÈRE // NOTHING NEWS"
    override val whatsOldMaterial = "Ce qui a changé (Ère Nothing News)"
    override val whatsNewNothing = "NOUVEAUTÉS // ÉVOLUTION NEWSTHING"
    override val whatsNewMaterial = "Nouveautés (Évolution NewsThing)"
    override val marinUpdateWatchNothing = "MARIN // VEILLE DES MISES À JOUR"
    override val marinUpdateWatchMaterial = "Veille des mises à jour de Marin"
    override val marinUpdateWatchNote = "\"Oh là là, j'adore littéralement ces nouvelles mises à jour parce que même si je suis japonaise, je peux maintenant parler de n'importe quelle langue—maji incroyable, non ?! ✨ Chut… anecdote amusante : NewsThing avait un nom de code anime secret pendant son développement—touche le titre tout en haut si tu veux savoir pourquoi je suis ici~\""
    override val kernelVersionNothingFmt = "NEWSTHING // NOYAU %s"
    override val kernelVersionMaterialFmt = "NewsThing %s"
    override val buildLine = "BUILD 2026.11 // MOTEUR 3 SOURCES ACTIF"
    override val madeByDemonBadge = "MADE BY DEMON"
    override val madeByDemonFooter = "Made By Demon"
    override val noBrowserToastFmt = "Aucun navigateur trouvé pour ouvrir %s"

    override val yourCountryNothingFmt = "VOTRE PAYS // %s"
    override val yourCountryMaterialFmt = "Pays et région (%s)"
    override val politicalLensNothing = "MODE PRISME POLITIQUE"
    override val politicalLensMaterial = "Spectre politique et partis"
    override val modePartiesNothing = "PARTIS"
    override val modePartiesMaterial = "Partis"
    override val modeSpectrumNothing = "SPECTRE"
    override val modeSpectrumMaterial = "Spectre"
    override val modeNonPartisanNothing = "NEUTRE"
    override val modeNonPartisanMaterial = "Non partisan"
    override val countryPartiesPromptFmt = "Choisissez les partis (%s) à suivre (faits équilibrés conservés) :"
    override val nonPartisanInfo = "Priorité aux agences non partisanes (ONU, Reuters, AP, OMS, NOAA, ESRF)."
    override val allSidesNothing = "CONTREPOINTS TOUS BORDS"
    override val allSidesMaterial = "Afficher tous les points de vue"
    override val allSidesDesc = "Inclut des perspectives vérifiées contrastées pour rester informé au-delà d'un seul camp."
    override val newsCategoriesNothingFmt = "CATÉGORIES D'ACTUS (%d ACTIVES)"
    override val newsCategoriesMaterialFmt = "Vos catégories (%d sélectionnées)"
    override val selectAllNothing = "[TOUT COCHER]"
    override val selectAllMaterial = "Tout sélectionner"
    override val clearNothing = "[VIDER]"
    override val clearMaterial = "Effacer"
    override val chooseGenresNothing = "[CHOISIR LES THÈMES]"
    override val chooseGenresMaterial = "Choisir les catégories"
    override val genresActiveFmt = "%d thèmes actifs (Sport, Tech, Auto, IA, Climat, etc.)."
    override val genresInfoNote = "Inclut Sport, Tech, Auto, IA, Jeux vidéo, Politique mondiale, Santé et Climat."
    override val pickerTitleNothing = "CHOISIR LES CATÉGORIES"
    override val pickerTitleMaterial = "Choisir les catégories"
    override val pickerSubtitleFmt = "%d sélectionnées • Met à jour Mon Fil immédiatement"
    override val applyCategoriesNothing = "APPLIQUER"
    override val doneMaterial = "Terminé"
    override val textSizeNothing = "TAILLE DU TEXTE // ACCESSIBILITÉ"
    override val textSizeMaterial = "Taille du texte (100% – 150%)"
    override val textSizeDesc = "Agrandissez titres, textes, boutons et menus jusqu'à 150% dans toute l'application."
    override val scale100 = "100% (Défaut)"
    override val scale125 = "125% (Grand)"
    override val scale150 = "150% (Max)"
    override val scalePreviewNothingFmt = "APERÇU À %d%%"
    override val scalePreviewMaterialFmt = "Aperçu en direct (%d%%)"
    override val scalePreviewTitle = "Aperçu d'un titre vérifié"
    override val scalePreviewBody = "Lisez titres, sources et menus confortablement sans plisser les yeux."
    override val resetButtonNothing = "[RÀZ]"
    override val resetButtonMaterial = "Réinitialiser"
    override val bgAllowedNothing = "ARRIÈRE-PLAN // AUTORISÉ"
    override val bgAllowedMaterial = "Synchro arrière-plan illimitée activée"
    override val bgAllowNothing = "AUTORISER L'ARRIÈRE-PLAN"
    override val bgAllowMaterial = "Autoriser l'actualisation en arrière-plan (Recommandé)"
    override val bgAllowedDesc = "Exemption batterie active pour les dépêches urgentes en temps réel."
    override val bgAllowDesc = "Empêche le mode Doze d'Android de bloquer la veille d'actualités."
    override val okBadge = "OK"
    override val allowBgNothing = "AUTORISER"
    override val allowMaterial = "Autoriser"
    override val notifGrantedSync = "Permission de notification accordée"
    override val notifAllowSync = "Activer les notifications pour l'arrière-plan"
    override val notifSyncDesc = "Requis sous Android 13+ pour la synchro persistante et les alertes."
    override val allowCapsNothing = "AUTORISER"
    override val workmgrNothing = "SYNCHRO AUTO WORKMANAGER (15M)"
    override val workmgrMaterial = "Synchro périodique WorkManager (15 min)"
    override val workmgrDesc = "Vérification automatique économe en batterie toutes les 15 minutes."
    override val liveSvcNothing = "SERVICE EN DIRECT (INSTANTANÉ)"
    override val liveSvcMaterial = "Notification de suivi en direct"
    override val liveSvcDesc = "Exécute un moniteur léger au premier plan pour les dépêches urgentes."

    override val zeroTelemetryNothing = "MARIN // ZÉRO COLLECTE DE DONNÉES"
    override val zeroTelemetryMaterial = "Promesse zéro donnée"
    override val privacyQuote = "« Tout reste sur TON téléphone — zéro compte, zéro traceur, zéro analyse, aucune intrusion ! »"
    override val privacyBody = "NewsThing récupère les faits directement auprès d'agences publiques et de flux RSS ouverts. Vos favoris, pays et articles ne quittent jamais votre appareil."
    override val deviceAlertsGrantedNothing = "NOTIFICATIONS // ACCORDÉES"
    override val deviceAlertsGrantedMaterial = "Notifications actives"
    override val deviceAlertsAllowNothing = "AUTORISER LES NOTIFICATIONS"
    override val deviceAlertsAllowMaterial = "Activer les alertes urgentes"
    override val deviceAlertsGrantedDesc = "Les canaux de notification Android sont actifs selon vos choix."
    override val deviceAlertsAllowDesc = "Requis sous Android 13+ pour afficher les alertes sur l'écran verrouillé."
    override val testNothing = "[TESTER]"
    override val testMaterial = "Tester"
    override val notifOverlayNothing = "AUTORISATION D'ALERTE SYSTÈME"
    override val notifOverlayMaterial = "Restez informé sereinement"
    override val marinAlertsNothing = "MARIN // ALERTES EN TEMPS RÉEL"
    override val marinAlertsMaterial = "Activer les alertes factuelles en direct"
    override val marinAlertsPitch = "Autorisez les notifications afin que NewsThing vous prévienne aussitôt lors de séismes 7.0+, bulletins Gaza ou alertes OMS — sans aucun suivi !"
    override val notNowNothing = "[PAS MAINTENANT]"
    override val notNowMaterial = "Plus tard"
    override val allowNotifsNothing = "AUTORISER LES NOTIFICATIONS"
    override val allowNotifsMaterial = "Autoriser les alertes"
    override val hallOfFameNothing = "CONTRIBUTEURS NEWSTHING // PANTHÉON"
    override val hallOfFameMaterial = "Contributeurs de NewsThing"
    override val marinShoutoutNothing = "MARIN // DÉDICACE"
    override val marinShoutoutMaterial = "Mention spéciale de Marin"
    override val marinShoutoutSub = "A officiellement baptisé l'application « NewsThing » sur Reddit."
    override val profileNothing = "[PROFIL]"
    override val redditLinkMaterial = "Ouvrir Reddit"

    override val setupStepNothingFmt = "CONFIG // ÉTAPE %1\$d SUR %2\$d"
    override val setupStepMaterialFmt = "Configuration NewsThing • Étape %1\$d sur %2\$d"
    override val skipNothing = "[PASSER]"
    override val skipMaterial = "Passer"
    override val upgradeSyncNothing = "MISE À NIVEAU // ANCIENS RÉGLAGES ET ARTICLES SAUVEGARDÉS CONSERVÉS"
    override val marinGuideNothing = "MARIN KITAGAWA // GUIDE"
    override val marinGuideMaterial = "Marin Kitagawa • Guide"
    override val marinNameNothing = "MARIN"
    override val marinNameMaterial = "Marin"
    override val backCapsNothing = "<- RETOUR"
    override val backMaterial = "Retour"
    override val nextButtonsNothing = listOf(
        "SUIVANT : DESIGN ->",
        "SUIVANT : CHAÎNES ->",
        "SUIVANT : ALERTES ->",
        "SUIVANT : PRIVÉ ->",
        "SUIVANT : AUDIT ->",
        "SUIVANT : MON FIL ->",
        "SUIVANT : THÈMES ->",
        "SUIVANT : SYNCHRO ->",
        "VOIR LE RÉSUMÉ ->",
        "LANCER LE FLUX DIRECT"
    )
    override val nextButtonsMaterial = listOf(
        "Suivant : Moteur visuel ->",
        "Suivant : Médias ->",
        "Suivant : Alertes ->",
        "Suivant : Confidentialité ->",
        "Suivant : Vérification ->",
        "Suivant : Mon Fil ->",
        "Suivant : Catégories ->",
        "Suivant : Arrière-plan ->",
        "Vérifier & lancer ->",
        "Lancer le fil d'actualités"
    )
    override val tutorialDialogues = listOf(
        "Coucouuu~! Bienvenue sur NewsThing !! 💕 Regarde un peu, je tiens la carte des langues juste pour toi~! Alors tout d'abord : NewsThing s'est déjà calé tout seul sur la langue par défaut de ton téléphone ! Maji pratique, pas vrai ?! ✨\n\nMais attends, tu préfères tout lire en arabe, chinois simplifié ou traditionnel, anglais, français, russe ou espagnol ? Tellement de choix ! Tappe juste la langue de ton choix sur la carte ici, et boum — toute l'app, mes conseils, les alertes et les articles intégrés basculent instantanément ! De la pure magie ! 🪄\n\nChoisis ce qui te va le mieux et c'est partiii ! 🏃‍♀️💨",
        "Parfait, langue validée ! Maintenant, choisis le look de tes actus ! Nothing OS donne un style OLED monochrome super épuré avec la police pointillée Space Mono — hyper classe et minimaliste ! Et Material You est trop kawaii avec ses formes organiques et ses couleurs dynamiques Google — comme choisir la palette parfaite pour un cosplay ! Tappe une carte ci-dessous pour voir l'aperçu en direct !",
        "Et ce n'est pas qu'une question de style — le contenu est énorme aussi ! On indexe plus de 100 chaînes internationales vérifiées, de CNN et BBC à Al Jazeera, DW, Reuters et NHK — un tour du monde dans ta poche ! Le top : étoile tes chaînes préférées et boum — elles restent tout devant ton fil, traitement VIP garanti !",
        "Et tu ne rateras jamais l'essentiel dans le monde ! Active les alertes pour les catastrophes naturelles à l'étranger — séismes et tsunamis — c'est super important ! Tu peux aussi suivre les dépêches humanitaires sur Gaza et la Palestine… les pauvres, ça brise le cœur. Et les alertes santé de l'OMS ! Un vrai filet de sécurité fiable sur ton téléphone.",
        "Instant sérieux deux secondes : ici la vie privée est 100% réelle ! Zéro compte, zéro cookie traceur, zéro analytique et zéro serveur louche qui surveille ce que tu lis ! Tes chaînes épinglées, tes articles enregistrés et tes réglages restent strictement sur ton téléphone. Propre, net, zéro souci !",
        "Et franchement, le pire ce sont les gros titres contradictoires, non ? On ne sait plus qui croire ! C'est pour ça que NewsThing exige au moins 3 sources mondiales indépendantes pour chaque dépêche — comme une équipe d'amis ultra fiables qui vérifient les faits pour toi ! Et si des chiffres divergent, ils l'affichent en Rouge Signal bien visible. Trop rassurant, non ?!",
        "Ooh, regarde ça ! Tu as ton propre fil VIP juste sous cette jolie icône couronne en bas ! Tu choisis ton pays, tes partis politiques préférés — ou tout un spectre, ou même le mode Non Partisan ! Et en laissant le mode Tous Bords activé, tu gardes aussi les points de vue opposés. Ensuite, choisissons tes catégories favorites !",
        "Vrooooom ! Admire le style pilote de course ! Maintenant place à la MEILLEURE partie : choisir tes thèmes d'actualité favoris ! Tu kiffes les voitures rapides, la F1 et les supercars électriques comme moi ?! Ou les percées IA, la robotique et le gaming ?! On a aussi le sport mondial, le climat, l'espace et la finance ! Coche tes envies ou sélectionne tout ! Prêt ? PARTIII !",
        "Écoute bien ! NewsThing peut continuer à récupérer les dépêches vérifiées et alertes urgentes même quand tu ne regardes pas l'écran ! Tappe simplement « Autoriser » juste en bas pour l'exemption batterie et les notifications — hyper facile ! Et tu contrôles la synchro WorkManager ou le suivi en direct à 100% en local. Trop cool !",
        "Et voilà, tout est verrouillé et prêt ! Petit message du développeur solo qui a créé l'app : « Ce projet a été codé par UNE seule personne, et je promets de toujours mettre l'app à jour — signalez-moi ce qui cloche et je le corrige ! » Sérieux, une seule personne ?! Trop de respect pour cette passion ! Moi aussi je veille dans le journal des mises à jour, et pense à jeter un œil au dépôt GitHub ! Tappe Lancer pour démarrer !"
    )
    override val chooseLanguageNothing = "CHOISISSEZ SUR LA CARTE // AUTO OU MANUEL"
    override val chooseLanguageMaterial = "Choisissez votre langue"
    override val languageDetectedChipFmt = "Auto appareil (%s)"
    override val chooseEngineHeader = "CHOISIR LE MOTEUR VISUEL :"
    override val nothingCardTutorialDesc = "Noir OLED pur, police Space Mono, bordures 1px et impulsions Rouge Signal."
    override val materialCardTutorialDesc = "Couleurs dynamiques du fond d'écran, courbes festonnées et titres Playfair."
    override val activeCheckCaps = "ACTIF ✓"
    override val selectCaps = "CHOISIR"
    override val globalBroadcastersHeader = "TOUCHEZ POUR ÉTOILER LES MÉDIAS :"
    override val pinnedCountFmt = "%d ÉPINGLÉES"
    override val breakingChannelsHeader = "ACTIVER LES CANAUX D'ALERTE :"
    override val privacyStepHeaderNothing = "ZÉRO SUIVI // COFFRE LOCAL"
    override val privacyStepHeaderMaterial = "Confidentialité 100% locale"
    override val privacyStepBullets = "• Zéro compte utilisateur, connexion ou profil cloud\n• Zéro SDK publicitaire, analytique ou télémétrie\n• Articles, pays/politique et alertes stockés uniquement sur l'appareil"
    override val triSourceHeader = "CHAQUE DÉPÊCHE EXIGE ≥ 3 SOURCES"
    override val triSourceConsensus = "98,6% CONSENSUS"
    override val triSourceBullets = "• Documents primaires (ONU, OMS, CICR, ESA, BRI) audités en direct\n• Adjectifs éditoriaux retirés pour maintenir 0% de biais\n• Chiffres divergents isolés dans des encadrés Rouge Signal"
    override val summaryLanguageLabel = "Langue"
    override val summaryEngineLabel = "Moteur"
    override val summaryCountryLensLabel = "Pays & prisme"
    override val summaryTopicsPinnedLabel = "Thèmes & épingles"
    override val summaryTextSizeLabel = "Taille du texte"
    override val summaryBgAlertsLabel = "Alertes arrière-plan"
    override val summaryTopicsFmt = "%1\$d thèmes • %2\$d médias"
    override val summaryOutletsFmt = "%d médias épinglés"
    override val summaryAlertsFmt = "%1\$d catégories • %2\$s"
    override val summaryBgLive = "Service direct ON"
    override val summaryBgWorkmgr = "Synchro auto ON"
    override val summaryBgManual = "Actu. manuelle"
    override val summaryGithubNothing = "MISES À JOUR GITHUB & CODE SOURCE"
    override val summaryGithubMaterial = "Mises à jour GitHub & journal"

    override val allPartiesBadge = "TOUS PARTIS"
    override val partiesCountFmt = "%d PARTIS"
    override val allSidesBadge = "TOUS BORDS"
    override val nonPartisanBadge = "NON PARTISAN"
    override val partyMatchBadge = "PARTI SUIVI"
    override val pinnedBadge = "ÉPINGLÉ"
    override val globalWireBadge = "MONDE"
    override val deskBadgeFmt = "BUREAU %s"

    override val channelDisastersName = "Catastrophes naturelles à l'étranger"
    override val channelDisastersDesc = "Séismes, tsunamis, éruptions volcaniques et cyclones."
    override val channelHumanitarianName = "Crises humanitaires & Gaza"
    override val channelHumanitarianDesc = "Dépêches humanitaires UN OCHA, UNRWA et CICR."
    override val channelHealthName = "Urgences sanitaires OMS"
    override val channelHealthDesc = "Alertes épidémiques et santé publique de l'OMS."
    override val channelWireName = "Alertes mondiales vérifiées"
    override val channelWireDesc = "Dépêches science, climat et économie auditées par 3 sources."
    override val liveAlertsActiveTitle = "NewsThing // Alertes en direct actives"
    override val liveAlertsActiveText = "Dépêches vérifiées 3 sources activées. Zéro suivi de données."
    override val liveAlertsActiveBig = "Notifications actives pour séismes, tsunamis, dépêches humanitaires et alertes OMS. 100% local."
    override val contestedClaimNotifTag = " [Affirmation contestée signalée]"
    override val notifConsensusFmt = " (%1\$d%% consensus sur %2\$d sources vérifiées)"
    override val notifSubFmt = "%1\$d%% FAITS • %2\$d SOURCES"
    override val liveSyncChannelName = "Moniteur de flux en arrière-plan"
    override val liveSyncChannelDesc = "Service léger optionnel pour recevoir plus vite les alertes vérifiées."
    override val liveSyncTitle = "Moniteur en direct NewsThing actif"
    override val liveSyncStatus = "Audit des médias internationaux vérifiés et alertes catastrophes."
    override val repoSyncLiveStatus = "SYNCHRO DIRECT // MÉDIAS MONDIAUX AUDITÉS"
    override val repoSyncBaselineStatus = "SYNCHRONISÉ // BASE VÉRIFIÉE"
    override val repoSyncOfflineStatus = "CACHE HORS LIGNE // VÉRIFIÉ"
    override val repoJustNow = "À L'INSTANT"

    override val briefingTitle = "Briefing Quotidien Vérifié"
    override val dailyBriefingBtn = "Briefing"
    override val summaryHeaderLocal = "Résumé Sur Appareil"
    override val sourcesLabelShort = "sources"
    override val qaGroundedPrefix = "Basé sur l'article et l'audit :"
    override val briefingOnDeviceBadge = "100% Local • Zéro Suivi"
    override val briefingCloudBadge = "Gemini Cloud IA • Optionnel"
    override val briefingTopVerified = "Faits Majeurs Vérifiés"
    override val briefingKeyNumbers = "Chiffres Clés"
    override val briefingContestedRadar = "Radar des Écarts"
    override val briefingListenBtn = "Écouter le Briefing"
    override val aiSummaryBtn = "Résumé & Questions"
    override val aiAskStoryBtn = "Question IA"
    override val aiAskPlaceholder = "Posez une question sur les chiffres ou sources..."
    override val aiAskSend = "Envoyer"
    override val aiPrivacyLocalNote = "Exécution 100% hors ligne sur votre appareil, sans aucun suivi."
    override val aiPrivacyCloudNote = "Diffusion via Gemini Cloud IA optionnel (modifiable dans Réglages)."
    override val aiQuickPrompts = listOf("Chiffres clés ?", "Qui a confirmé ?", "Des divergences ?")

    override val listenModeLabel = "Mode Écoute"
    override val listenToFeed = "Écouter"
    override val listenPlay = "Lire"
    override val listenPause = "Pause"
    override val listenNext = "Suivant"
    override val listenPrevious = "Précédent"
    override val listenStop = "Arrêter"
    override val listenParagraphFmt = "Parag. %1\$d/%2\$d"
    override val listenQueueFmt = "Article %1\$d/%2\$d"
    override val listenNotifChannelName = "Mode Écoute Mains Libres"
    override val ttsSpeedSettingsTitle = "Vitesse du Mode Écoute"
    override val ttsSpeedSettingsDesc = "Réglez la vitesse par défaut de la synthèse vocale pour les articles et briefings."

    override val manageSourcesBtn = "Sources"
    override val customRssTitle = "Flux RSS Perso & Médias Masqués"
    override val customRssNameHint = "Nom du média (ex. Sciences)"
    override val customRssUrlHint = "URL RSS ou Atom (https://...)"
    override val customRssAddBtn = "Tester & Ajouter"
    override val customRssTesting = "Validation RSS..."
    override val customRssAddedFmt = "Vérifié & ajouté : %s"
    override val customRssInvalidError = "URL RSS/Atom invalide ou inaccessible."
    override val mutedSourcesTitle = "Masquer Certains Médias"
    override val muteSourceLabel = "Masquer la source"
    override val unmuteSourceLabel = "Réactiver la source"

    override val cloudAiSettingsTitle = "Gemini Cloud IA Optionnel"
    override val cloudAiSettingsDesc = "L'analyse hors ligne sur l'appareil est active par défaut. Activez Gemini Cloud IA pour le streaming et les questions-réponses avancées."
    override val cloudAiToggleLabel = "Utiliser Gemini Cloud IA (Opt-in)"

    override val readingStatsTitle = "Statistiques de Lecture"
    override val statsStreakDaysFmt = "Série de %d j"
    override val statsArticlesReadFmt = "%d lus"
    override val statsMinutesFmt = "%d min"
    override val statsListenedFmt = "%d écoutés"

    override val folderAll = "Tout"
    override val folderGeneral = "Général"
    override val folderSaveTo = "Dossier"
    override val folderNewHint = "Nom du dossier..."
    override val savedTabStories = "Articles"
    override val savedTabQuotes = "Citations"
    override val saveQuoteBtn = "Citer"
    override val quoteSavedMsg = "Citation enregistrée !"
    override val quoteNoteHint = "Note facultative..."
    override val noQuotesYet = "Aucune citation enregistrée. Ouvrez un article et touchez Citer pour conserver un extrait."

    override val widgetTopStoryTag = "PLUS VÉRIFIÉE"
    override val widgetBriefingShortcut = "Briefing"
    override val widgetListenShortcut = "Écouter"
    override val widgetNoSavedHint = "Touchez pour ouvrir l'actualité vérifiée"

    override val marinMoodTitle = "MARIN // HUMEUR & SECRETS"
    override val marinMoodSwitchHint = "Touchez Marin pour changer d'humeur"
    override val marinMoodLabels = mapOf(
        "BRIEFING" to ("Présentatrice" to "À jour ! Touchez Briefing à tout moment pour un résumé net en 30 secondes."),
        "STREAK" to ("Série Active" to "Votre série de lecture est superbe aujourd'hui — continuez à empiler les faits vérifiés !"),
        "LISTEN" to ("Audio Mains Libres" to "Mettez vos écouteurs et laissez le Mode Écoute lire le fil pendant que vous vous détendez."),
        "DETECTIVE" to ("Détective des Faits" to "Dès que deux médias donnent des chiffres différents, je le signale sur la carte !"),
        "NIGHT_OWL" to ("Veille Nocturne" to "Zéro traqueur, zéro cookie, zéro compte — même tard le soir, vos infos restent 100% à vous.")
    )
    override val marinTriviaBtn = "Débloquer Secret #2 : Coulisses du Moteur"
    override val marinTriviaTitle = "Nom de code Marin • Secret #2"
    override val marinTriviaSubtitle = "Double Moteur & Zéro Suivi"
    override val marinTriviaBody = "\"Secret #2 débloqué ! NewsThing n'exige aucun compte et prépare votre Briefing Quotidien sur votre téléphone par défaut, tout en basculant en direct entre Nothing OS et Material You !\""
    override val marinTriviaBullets = listOf(
        "Double Moteur : Un seul état fluide — ondes sonar Nothing OS contre particules organiques Material You.",
        "Confidentialité par Défaut : Tout reste local sauf si vous activez Gemini Cloud IA en option dans Réglages.",
        "Audio & Regroupement : Flux RSS natifs dans votre langue et regroupement automatique entre rédactions."
    )
    override val marinTriviaClose = "Fermer"

    override val categoryNames = mapOf(
        "ALL WIRES" to "Tous les flux",
        "SPORTS" to "Sport",
        "TECH" to "Tech",
        "CARS" to "Auto",
        "AI" to "IA",
        "ECONOMY" to "Économie",
        "ENTERTAINMENT" to "Culture",
        "HEALTH" to "Santé",
        "CLIMATE" to "Climat",
        "PALESTINE & GAZA" to "Palestine & Gaza",
        "GLOBAL" to "Monde",
        "TECH & SCIENCE" to "Tech & Science",
        "NATURAL DISASTERS" to "Catastrophes"
    )
    override val topicLabels = mapOf(
        "SPORTS" to ("Sport" to "SPORT"),
        "TECH_SCIENCE" to ("Tech & Gadgets" to "TECH"),
        "CARS_MOBILITY" to ("Auto & Électrique" to "AUTO"),
        "AI_ROBOTICS" to ("IA & Robotique" to "IA"),
        "ECONOMY_FINANCE" to ("Économie & Marchés" to "ÉCONOMIE"),
        "ECONOMY_MARKETS" to ("Économie & Marchés" to "ÉCONOMIE"),
        "GAMING_MEDIA" to ("Jeux & Divertissement" to "MÉDIA"),
        "CULTURE_SPACE" to ("Espace & Sciences" to "ESPACE"),
        "HEALTH_MEDICINE" to ("Santé & Médecine" to "SANTÉ"),
        "CLIMATE_DISASTERS" to ("Climat & Catastrophes" to "CLIMAT"),
        "WORLD_POLITICS" to ("Politique mondiale" to "MONDE"),
        "NATIONAL_POLICY" to ("Politique nationale" to "POLITIQUE"),
        "HUMANITARIAN" to ("Crise humanitaire" to "HUMANITAIRE")
    )
    override val countryNames = mapOf(
        "US" to "États-Unis",
        "UK" to "Royaume-Uni",
        "CA" to "Canada",
        "DE" to "Allemagne",
        "FR" to "France",
        "IN" to "Inde",
        "JP" to "Japon",
        "AU" to "Australie",
        "PS" to "Palestine",
        "BR" to "Brésil",
        "KR" to "Corée du Sud",
        "GLOBAL" to "Monde / Tous pays",
        "United States" to "États-Unis",
        "Australia" to "Australie",
        "Pan-African" to "Panafricain",
        "India" to "Inde",
        "Qatar" to "Qatar",
        "UAE/Saudi" to "ÉAU / Arabie saoudite",
        "UAE" to "Émirats arabes unis",
        "South Korea" to "Corée du Sud",
        "Franco-German" to "Franco-allemand",
        "United Kingdom" to "Royaume-Uni",
        "Brazil" to "Brésil",
        "Poland/Belarus" to "Pologne / Biélorussie",
        "Canada" to "Canada",
        "China" to "Chine",
        "Singapore" to "Singapour",
        "Germany" to "Allemagne",
        "European Union" to "Union européenne",
        "South Africa" to "Afrique du Sud",
        "France" to "France",
        "Israel" to "Israël",
        "Japan" to "Japon",
        "Iran" to "Iran",
        "United Kingdom / Global" to "Royaume-Uni / Monde",
        "Russia" to "Russie",
        "Taiwan" to "Taïwan",
        "Pan-Latin" to "Amérique latine",
        "Spain" to "Espagne",
        "Turkey" to "Turquie",
        "United Nations" to "Nations unies"
    )
    override val regionNames = mapOf(
        "ALL OUTLETS" to "Tous les médias",
        "GLOBAL" to "Monde",
        "AMERICAS" to "Amériques",
        "EUROPE" to "Europe",
        "MIDDLE EAST" to "Moyen-Orient",
        "ASIA-PACIFIC" to "Asie-Pacifique",
        "SOUTH ASIA" to "Asie du Sud",
        "AFRICA" to "Afrique",
        "NA" to "AN",
        "EU" to "UE",
        "AS" to "AS",
        "OC" to "OC",
        "ME" to "MO",
        "SA" to "ASud",
        "ALL" to "TOUS"
    )
    override val spectrumLabels = mapOf(
        "Left" to ("Gauche" to "GAUCHE"),
        "Center-Left" to ("Centre-Gauche" to "C-GAUCHE"),
        "Center" to ("Centre" to "CENTRE"),
        "Center-Right" to ("Centre-Droit" to "C-DROIT"),
        "Right" to ("Droite" to "DROITE")
    )
    override val partyNames = mapOf(
        "Democratic Party" to "Parti démocrate",
        "Republican Party" to "Parti républicain",
        "Libertarian Party" to "Parti libertarien",
        "Green Party" to "Parti vert",
        "Independent" to "Indépendant",
        "Labour Party" to "Parti travailliste",
        "Conservative Party" to "Parti conservateur",
        "Liberal Democrats" to "Libéraux-démocrates",
        "Reform UK" to "Reform UK",
        "SNP" to "SNP",
        "Liberal Party" to "Parti libéral",
        "NDP" to "NPD",
        "Bloc Québécois" to "Bloc Québécois",
        "SPD" to "SPD",
        "CDU/CSU" to "CDU/CSU",
        "Bündnis 90/Die Grünen" to "Les Verts (Allemagne)",
        "FDP" to "FDP",
        "Die Linke" to "Die Linke",
        "Renaissance" to "Renaissance",
        "Nouveau Front Populaire" to "Nouveau Front Populaire",
        "Les Républicains" to "Les Républicains",
        "EELV Greens" to "Les Écologistes",
        "BJP" to "BJP",
        "Indian National Congress" to "Congrès national indien",
        "AAP" to "AAP",
        "Regional Alliances" to "Alliances régionales",
        "LDP" to "PLD",
        "Constitutional Democratic Party" to "Parti démocrate constitutionnel",
        "Komeito" to "Kōmeitō",
        "Nippon Ishin" to "Nippon Ishin",
        "Australian Labor" to "Parti travailliste australien",
        "Liberal-National Coalition" to "Coalition libérale-nationale",
        "Australian Greens" to "Verts australiens",
        "Teal Independents" to "Indépendants Teal",
        "Fatah" to "Fatah",
        "PLO Civic Coalition" to "Coalition civique",
        "Independent Civic Voices" to "Voix civiques indépendantes",
        "Humanitarian Desk" to "Bureau humanitaire",
        "Workers' Party (PT)" to "Parti des travailleurs (PT)",
        "Liberal Party (PL)" to "Parti libéral (PL)",
        "MDB" to "MDB",
        "PSOL" to "PSOL",
        "People Power Party" to "Pouvoir au peuple",
        "Rebuilding Korea" to "Reconstruire la Corée",
        "Progressive / Labour" to "Progressiste / Travailliste",
        "Moderate / Centrist" to "Modéré / Centriste",
        "Conservative / Market" to "Conservateur / Libéral",
        "Green & Climate" to "Verts & Climat",
        "Civic Independent" to "Indépendant civique"
    )
    override val broadcasterLangNames = mapOf(
        "English" to "Anglais",
        "French" to "Français",
        "Hindi" to "Hindi",
        "Arabic" to "Arabe",
        "French/German" to "Français / Allemand",
        "Portuguese" to "Portugais",
        "Belarusian" to "Biélorusse",
        "Korean/English" to "Coréen / Anglais",
        "Spanish" to "Espagnol",
        "German" to "Allemand",
        "Korean" to "Coréen"
    )
    override val imageTypeLabels = mapOf(
        "DESALINATION" to "USINE DE DESSALEMENT ET EAU POTABLE",
        "MEDICAL" to "COULOIR D'ÉVACUATION MÉDICALE PÉDIATRIQUE",
        "BAKERY" to "BOULANGERIE HUMANITAIRE UNRWA",
        "INFRASTRUCTURE" to "LIGNE ÉLECTRIQUE HAUTE TENSION 22KV",
        "MARITIME" to "COUR INTERNATIONALE DE JUSTICE — DOSSIER MARITIME",
        "CLIMATE" to "RÉSEAU DE BOUÉES OCÉANIQUES DU PACIFIQUE",
        "ENERGY" to "TOMOGRAPHIE SYNCHROTRON 34 keV",
        "FINANCE" to "RÈGLEMENT INTERBANCAIRE BRI PROJET AGORÁ",
        "SPORTS" to "TÉLÉMÉTRIE SPORTIVE INTERNATIONALE",
        "CARS" to "AUDIT AUTOMOBILE ET BATTERIES SOLIDES",
        "AI" to "BENCHMARK IA EMBARQUÉE SUR APPAREIL",
        "MEDIA" to "CONSERVATION ANIMATION & JEUX VIDÉO",
        "DEFAULT" to "DÉPÊCHE FACTUELLE VÉRIFIÉE"
    )
    override val releaseLog = listOf(
        AppReleaseNote(
            version = CURRENT_RELEASE_VERSION,
            title = "Logo cœur plié, 6 langues, flux regroupés, Mode Écoute, Briefing, Dossiers & Widget",
            summary = "Nouveau logo papier plié cœur noir et rose, traduction auto en 7 variantes, flux RSS natifs par langue avec regroupement multi-sources et sources perso/masquées, articles complets in-app avec sauvegarde de progression, Mode Écoute TTS, Briefing & Q&R 100% locaux (+ Gemini Cloud en option), dossiers/citations/stats, Widget dual, physique sonar, zoom texte 150 % et Humeurs de Marin.",
            isCurrent = true,
            oldHighlights = listOf(
                "Origines (Nothing News v1.0.0) : Lecteur monochrome noir et blanc inspiré de Nothing OS avec audit 3 sources.",
                "Limites passées (v1.0.0 -> v2.1.0) : NewsThing ne parlait qu'anglais sans regroupement de flux, audio, widget ni dossiers ; ouverture externe des articles, texte parfois masqué en mode clair Nothing OS et aucun zoom global."
            ),
            newHighlights = listOf(
                "6 langues complètes (7 variantes) & détection auto : Arabe RTL, Chinois simplifié/traditionnel, Anglais, Français, Russe et Espagnol partout sans reste d'anglais.",
                "Flux RSS natifs, regroupement & sources perso : regroupe les dépêches concordantes entre médias pour de vrais audits, teste/ajoute vos flux RSS et masque des sources.",
                "Mode Écoute mains libres (Android TTS) : lecture paragraphe par paragraphe, file continue ou Briefing avec vitesses 0.85x–1.5x, mini-lecteur et contrôles en notification.",
                "Briefing Quotidien & Q&R 100% locaux (+ Gemini Cloud en option) : analyse hors ligne sans suivi par défaut et option Gemini IA activable dans Réglages.",
                "Dossiers, citations, stats & Widget dual : classez vos articles en dossiers, épinglez des citations avec notes, suivez vos séries et ajoutez le widget Nothing OS / Material You.",
                "Carte Langue de Marin (Étape 1), physique sonar & bulles sans scroll : ondes sonar, répulsion douce, Humeurs de Marin + Secret #2 et nouveau portrait chibi.",
                "Nouveau logo papier plié cœur noir et rose sur l'icône, l'en-tête et la documentation.",
                "Articles complets & mises à jour dans l'app : chargement multi-paragraphes, images et faits clés directement dans le lecteur tout en préservant la progression de lecture hors ligne.",
                "Badges dynamiques & formes flottantes Material You : point rouge Signal pulsant sur Nothing OS et 9 formes expressives réactives au toucher.",
                "Lisibilité mode clair & texte jusqu'à 150 % : contraste corrigé en mode clair, curseur 150 %, barres de progression ondulées/à points et vibrations haptiques avec interrupteur."
            )
        ),
        AppReleaseNote(
            version = "v2.1.0",
            title = "Passage complet de Nothing News à NewsThing",
            summary = "Panthéon des contributeurs, vraies notifications Android et promesse zéro collecte de Marin.",
            isCurrent = false
        ),
        AppReleaseNote(
            version = "v1.0.0",
            title = "Lancement initial Nothing News",
            summary = "Protocole 3 sources, radar Rouge Signal et bibliothèque hors ligne."
        )
    )
}
