package com.example.localization

import com.example.ui.components.AppReleaseNote
import com.example.ui.components.CURRENT_RELEASE_VERSION

val ES_STRINGS: AppText = object : AppText {
    override val navFeed = "Noticias"
    override val navSaved = "Guardados"
    override val navSettings = "Ajustes"
    override val navSavedCountFmt = "Guardados (%d)"
    override val feedHeaderNothing = "NewsThing // EN VIVO"
    override val feedHeaderMaterial = "Noticias NewsThing"
    override val updatingWirePrefix = "ACTUALIZANDO"
    override val updatingStories = "Actualizando artículos..."
    override val liveFullNothingFmt = "VIVO %s • COMPLETO IN-APP"
    override val liveFullMaterial = "En vivo • Artículos completos dentro"
    override val outletsSyncInFmt = "SINCRONÍA MEDIOS // EN %s"
    override val outletsCheckInFmt = "Revisión de medios en %s"
    override val syncNowNothing = "[SINCRONIZAR]"
    override val syncNowMaterial = "Sincronizar"
    override val tutorialButtonDesc = "Tutorial animado y configuración"
    override val searchFeedsDesc = "Buscar noticias"
    override val savedArchiveDesc = "Archivo guardado sin conexión"
    override val appSettingsDesc = "Ajustes y cambio visual"
    override val searchWiresNothing = "BUSCAR CABLES, FUENTES, ETIQUETAS..."
    override val searchWiresMaterial = "Buscar noticias, medios, hechos..."
    override val clearSearchDesc = "Borrar búsqueda"
    override val closeDesc = "Cerrar"
    override val backDesc = "Atrás"

    override val globalOutletsNothing = "MEDIOS GLOBALES (A-Z) • TOCA PARA FILTRAR O FIJAR"
    override val globalOutletsMaterial = "Medios globales (Toca para filtrar • Estrella para fijar)"
    override val viewAzNothing = "[VER A-Z]"
    override val viewAzMaterial = "Todos A-Z"
    override val allChannelsLabel = "Todos los canales"
    override val allBadgeShort = "TODOS"
    override val azDirNothing = "DIRECTORIO GLOBAL DE MEDIOS (A-Z)"
    override val azDirMaterial = "Más de 100 medios globales (A-Z)"
    override val verifiedChannelsFmt = "%d CANALES GLOBALES VERIFICADOS"
    override val searchChannelsNothing = "BUSCAR CANALES (CNN, BBC, AL JAZEERA, DW...)"
    override val searchChannelsMaterial = "Buscar medios o países..."
    override val combinedGlobalNothing = "FLUJO GLOBAL COMBINADO (TODOS LOS CANALES)"
    override val combinedGlobalMaterial = "Flujo global combinado (Todos los canales)"
    override val combinedGlobalDesc = "Incluye Reuters, AP, CNN, BBC, Al Jazeera, NHK y DW"
    override val activeTag = "ACTIVO"
    override val selectedTag = "SELECCIONADO"

    override val categoriesBtnNothingFmt = "CATEGORÍAS (%d)"
    override val categoriesBtnMaterialFmt = "Mis categorías (%d)"
    override val chooseCategoriesDesc = "Elegir categorías para Mi Feed"
    override val myFeedLensNothingFmt = "MI FEED // %1\$s • %2\$s%3\$s"
    override val myFeedLensMaterialFmt = "Mi Feed • %1\$s • %2\$s%3\$s"
    override val myFeedSubFmt = "%d categorías activas • Prioridad personalizada"
    override val worldWireNothing = "MUNDO // TODOS LOS CANALES Y AUDITORÍA"
    override val worldWireMaterial = "Mundo • Mesa internacional sin filtros"
    override val worldWireDesc = "Cada despacho internacional verificado de todos los medios y perspectivas"
    override val editNothing = "[EDITAR]"
    override val editMaterial = "Personalizar"
    override val palestineTitleNothing = "DESPACHOS HUMANITARIOS // PALESTINA Y GAZA"
    override val palestineTitleMaterial = "Palestina y Gaza • Reportes verificados"
    override val palestineDesc = "Despachos humanitarios, médicos y de infraestructura auditados por 3 fuentes (UN OCHA, OMS, CICR)."
    override val filteredNothingFmt = "FILTRADO // %s"
    override val filteredMaterialFmt = "Filtrado: %s"
    override val outletTagPrefix = "MEDIO:"
    override val resetNothing = "[RESTABLECER]"
    override val resetMaterial = "Restablecer"
    override val dispatchesCountNothingFmt = "AUDITORÍA 3 FUENTES // %d REPORTES"
    override val dispatchesCountMaterialFmt = "%d reportes verificados"
    override val recheckNothing = "[REVERIFICAR]"
    override val reverifyMaterial = "Reverificar"
    override val refreshDesc = "Actualizar noticias"
    override val noReportsNothing = "SIN REPORTES CON ESTE FILTRO"
    override val noReportsMaterial = "No hay reportes verificados que coincidan"
    override val noReportsHint = "Prueba a restablecer tu filtro de medio o categoría, o cambia a la pestaña Mundo."
    override val resetAllNothing = "[RESTABLECER TODOS LOS FILTROS]"
    override val selectDispatchNothing = "SELECCIONA UN DESPACHO A LA IZQUIERDA PARA AUDITAR FUENTES"
    override val selectDispatchMaterial = "Selecciona un artículo verificado a la izquierda para ver fuentes y hechos"

    override val contestedBadgeNothing = "CONTESTADO"
    override val contestedBadgeMaterial = "Dato en disputa"
    override val fullInApp = "COMPLETO IN-APP"
    override val inAppReady = "Listo en la app"
    override val fullStoryReady = "Artículo completo listo aquí"
    override val inAppReader = "Lector integrado"
    override val updatingStory = "Actualizando artículo completo..."
    override val loadingFullStory = "Cargando artículo completo..."
    override val updatedViaSync = "Actualizado al sincronizar"
    override val updatedJustNow = "Actualizado ahora mismo"
    override val checkedAtFmt = "Revisado %s"
    override val liveWireCurrentFmt = "Actualizado en vivo %s"
    override val updatedAtFmt = "Actualizado %s"
    override val cachedInApp = "Artículo completo guardado en la app"
    override val fullReportCaptionFmt = "%s // Reporte completo verificado"
    override val readMinutesNothingFmt = "%d MIN LECTURA"
    override val readMinutesShortFmt = "%d MIN"
    override val readProgressPrefix = "LEÍDO"
    override val readingProgressLabel = "Progreso de lectura"
    override val savedReadingProgressPrefix = "PROGRESO GUARDADO"
    override val factPercentFmt = "HECHOS %d%%"
    override val sourcesCountFmt = "%d FUENTES"
    override val zeroBiasTag = "0% SESGO"
    override val wirePhotoNothing = "FOTO DE PRENSA // 3 FUENTES"
    override val wirePhotoMaterial = "Foto verificada"
    override val readingPaneNothing = "PANEL DE LECTURA // %s"
    override val verifiedWireMaterial = "Cable verificado"
    override val readerTextSizeDescFmt = "Tamaño de texto: %s"
    override val scaleCompactLabel = "COMPACTO"
    override val scaleStandardLabel = "ESTÁNDAR"
    override val scaleLargeLabel = "GRANDE"
    override val scaleMediumLabel = "Mediano"
    override val scaleExtraLargeLabel = "Extra grande"
    override val shareTitle = "Compartir reporte verificado"
    override val shareFooter = "Verificado mediante auditoría de 3 fuentes con NewsThing."
    override val savedDesc = "Guardado"
    override val saveOfflineDesc = "Guardar sin conexión"
    override val chronologicalNothing = "RESUMEN DE HECHOS VERIFICADOS:"
    override val chronologicalMaterial = "Hechos verificados clave:"
    override val sourceAuditNothing = "REGISTRO DE VERIFICACIÓN CRUZADA (3 FUENTES)"
    override val sourceAuditMaterial = "Registro de verificación con 3 fuentes"
    override val sourceAuditDesc = "Cada afirmación se contrasta con al menos 3 organismos primarios independientes sin sesgo editorial."
    override val verifiedSourceDesc = "Fuente verificada"
    override val verifiedTimeFmt = "VERIFICADO // %s"
    override val discrepancyNothing = "[DISCREPANCIA DETECTADA // VERIFICACIÓN]"
    override val discrepancyMaterial = "Discrepancia señalada"
    override val varianceNothing = "AUDITORÍA DE VARIANZA:"
    override val varianceMaterial = "Diferencia entre fuentes:"
    override val consensusNothing = "HECHO CONSENSUADO VERIFICADO:"
    override val consensusMaterial = "Consenso verificado:"

    override val savedTitleNothing = "ARCHIVO OFFLINE // GUARDADOS"
    override val savedTitleMaterial = "Biblioteca guardada"
    override val savedCountNothingFmt = "%d ARTÍCULOS EN CACHÉ LOCAL"
    override val savedCountMaterialFmt = "%d artículos disponibles sin conexión"
    override val clearAllNothing = "[BORRAR TODO]"
    override val clearAllMaterial = "Borrar todo"
    override val offlineActiveNothing = "PERSISTENCIA OFFLINE ACTIVA"
    override val offlineActiveMaterial = "Lectura sin conexión activa"
    override val offlineActiveDesc = "Los artículos guardados, cuerpos completos, imágenes y auditorías siguen disponibles sin Internet."
    override val savedSearchNothing = "BUSCAR GUARDADOS, FUENTES..."
    override val savedSearchMaterial = "Buscar en guardados..."
    override val offlineEmptyNothing = "ARCHIVO OFFLINE VACÍO"
    override val offlineEmptyMaterial = "Sin artículos guardados"
    override val offlineEmptyHint = "Toca el ícono de marcador en cualquier noticia para guardarla y leerla sin conexión."
    override val browseWiresNothing = "EXPLORAR NOTICIAS"
    override val browseWiresMaterial = "Explorar noticias globales"
    override val noSavedMatchNothing = "SIN COINCIDENCIAS GUARDADAS"
    override val noSavedMatchMaterial = "No hay resultados guardados"
    override val clearSearchNothing = "[BORRAR BÚSQUEDA]"
    override val clearSearchMaterial = "Borrar búsqueda"
    override val clearDialogNothing = "¿VACIAR ARCHIVO OFFLINE?"
    override val clearDialogMaterial = "¿Borrar todos los artículos guardados?"
    override val clearDialogBodyFmt = "Esto eliminará permanentemente los %d artículos guardados de tu dispositivo. No se puede deshacer."
    override val clearConfirmNothing = "BORRAR TODO"
    override val cancelNothing = "CANCELAR"
    override val cancelMaterial = "Cancelar"
    override val removeOfflineDesc = "Quitar del almacenamiento local"

    override val ptrChecking = "VERIFICANDO CABLES EN VIVO..."
    override val ptrPull = "DESLIZA PARA VERIFICAR NOTICIAS"

    override val settingsTitleNothing = "CONFIGURACIÓN DEL SISTEMA"
    override val settingsTitleMaterial = "Ajustes"
    override val languageSectionNothing = "IDIOMA // AUTO O MANUAL"
    override val languageSectionMaterial = "Idioma de la app"
    override val languageAutoTitleNothing = "PREDETERMINADO DEL DISPOSITIVO (AUTO)"
    override val languageAutoTitleMaterial = "Idioma del dispositivo (Auto)"
    override val languageAutoDescFmt = "Detectado del dispositivo: %s"
    override val languageManualNote = "Traduce al instante todas las pantallas, consejos de Marin, alertas e historias integradas."
    override val designSystemNothing = "MOTOR DE DISEÑO VISUAL"
    override val designSystemMaterial = "Sistema de diseño"
    override val nothingOsTitle = "NOTHING OS (MONOCROMO)"
    override val nothingOsDesc = "Contraste industrial neto, tipografía Space Mono, bordes de 1px y acentos Signal Red."
    override val materialYouTitle = "Material You (M3 Expresivo)"
    override val materialYouDesc = "Colores adaptativos de tu fondo, formas orgánicas, física táctil y títulos Playfair."
    override val activeDesc = "Activo"
    override val darkThemeNothing = "TEMA OSCURO OLED"
    override val darkThemeMaterial = "Modo oscuro"
    override val darkNothingDesc = "Negro OLED puro #0D0D0D para ahorrar batería."
    override val lightNothingDesc = "Contraste claro industrial #F4F4F4."
    override val darkMaterialDesc = "Paleta nocturna profunda y expresiva."
    override val lightMaterialDesc = "Superficies diurnas claras y adaptativas."
    override val hapticsNothing = "HÁPTICA // RESPUESTA TÁCTIL"
    override val hapticsMaterial = "Respuesta háptica táctil"
    override val hapticsNothingOn = "Pulsaciones mecánicas nítidas en botones, formas y ondas de puntos."
    override val hapticsMaterialOn = "Pulsos elásticos suaves en interruptores, tarjetas y formas flotantes."
    override val hapticsMuted = "La vibración táctil está silenciada en toda la aplicación."
    override val myFeedCardNothing = "PERSONALIZAR MI FEED // PESTAÑA CORONA"
    override val myFeedCardMaterial = "Personalización de Mi Feed"
    override val wizardNothing = "[ASISTENTE]"
    override val wizardMaterial = "Asistente"
    override val notifCardNothing = "NOTIFICACIONES // PREFERENCIAS"
    override val notifCardMaterial = "Alertas de última hora"
    override val notifCardDesc = "Alertas sin rastreo filtradas directamente en tu dispositivo:"
    override val notifNaturalTitle = "Desastres naturales en el exterior"
    override val notifNaturalDesc = "Terremotos 7.0+, tsunamis y tifones"
    override val notifHumanitarianTitle = "Crisis en Palestina y Gaza"
    override val notifHumanitarianDesc = "Reportes verificados de UN OCHA, UNRWA y CICR"
    override val notifHealthTitle = "Alertas sanitarias de la OMS"
    override val notifHealthDesc = "Avisos oficiales de salud pública y brotes"
    override val notifScienceTitle = "Telemetría de ciencia y clima"
    override val notifScienceDesc = "Datos de sincrotrón, clima y medio ambiente"
    override val notifEconomyTitle = "Economía global y bancos centrales"
    override val notifEconomyDesc = "Liquidaciones monetarias y mercados"
    override val bgEngineNothing = "MOTOR EN SEGUNDO PLANO Y PERMISOS"
    override val bgEngineMaterial = "Actualizaciones en segundo plano"
    override val factProtocolNothing = "PROTOCOLO DE AUDITORÍA DE 3 FUENTES"
    override val factProtocolMaterial = "Protocolo de verificación triple"
    override val factProtocolBody = "1. Regla de 3 fuentes: Ningún reporte se publica sin confirmación independiente de al menos tres instituciones verificadas (UN OCHA, OMS, CICR, AP, Reuters, ESA, BIS).\n\n2. Auditoría de discrepancias: Si hay cifras conflictivas o rumores, se destacan en Rojo Signal detallando la diferencia y el consenso.\n\n3. Registro transparente: Cada noticia incluye citas textuales, nivel de credibilidad y hora.\n\n4. Cero adjetivos editoriales: Eliminación automática de sesgos para informar con 100% de hechos."
    override val tutorialCardNothing = "TUTORIAL ANIMADO INTERACTIVO"
    override val tutorialCardMaterial = "Tutorial y animaciones"
    override val tutorialCardDesc = "Repasa el selector de idioma, protocolo de 3 fuentes, alertas y ambos diseños."
    override val replayNothing = "[REPETIR]"
    override val playMaterial = "Iniciar"
    override val latestBadgeFmt = "ÚLTIMA %s"
    override val currentBadge = "ACTUAL"
    override val whatsOldNothing = "QUÉ HABÍA ANTES // ERA NOTHING NEWS"
    override val whatsOldMaterial = "Lo anterior (Era Nothing News)"
    override val whatsNewNothing = "LO NUEVO // EVOLUCIÓN NEWSTHING"
    override val whatsNewMaterial = "Lo nuevo (Evolución NewsThing)"
    override val marinUpdateWatchNothing = "MARIN // VIGILANCIA DE VERSIONES"
    override val marinUpdateWatchMaterial = "Vigilancia de actualizaciones de Marin"
    override val marinUpdateWatchNote = "\"¡Madre mía, literalmente amo estas nuevas actualizaciones porque aunque soy japonesa, ahora puedo hablar en cualquier idioma que quiera—maji increíble, ¿verdad?! ✨ Pss… dato curioso: NewsThing tenía un nombre en clave secreto de anime mientras se desarrollaba—toca el título arriba si quieres saber por qué estoy aquí~\""
    override val kernelVersionNothingFmt = "NEWSTHING // NÚCLEO %s"
    override val kernelVersionMaterialFmt = "NewsThing %s"
    override val buildLine = "COMPILACIÓN 2026.11 // MOTOR DE 3 FUENTES ACTIVO"
    override val madeByDemonBadge = "MADE BY DEMON"
    override val madeByDemonFooter = "Made By Demon"
    override val noBrowserToastFmt = "No se encontró navegador para abrir %s"

    override val yourCountryNothingFmt = "TU PAÍS // %s"
    override val yourCountryMaterialFmt = "Tu país y región (%s)"
    override val politicalLensNothing = "MODO DE LENTE POLÍTICA"
    override val politicalLensMaterial = "Espectro político y partidos"
    override val modePartiesNothing = "PARTIDOS"
    override val modePartiesMaterial = "Partidos"
    override val modeSpectrumNothing = "ESPECTRO"
    override val modeSpectrumMaterial = "Espectro"
    override val modeNonPartisanNothing = "SIN PARTIDO"
    override val modeNonPartisanMaterial = "No partidista"
    override val countryPartiesPromptFmt = "Toca partidos de %s para seguir (manteniendo equilibrio factual):"
    override val nonPartisanInfo = "Prioriza agencias no partidistas (ONU, Reuters, AP, OMS, NOAA, ESRF)."
    override val allSidesNothing = "CONTRAPUNTOS DE TODOS LOS LADOS"
    override val allSidesMaterial = "Mostrar todos los puntos de vista"
    override val allSidesDesc = "Muestra perspectivas verificadas opuestas para mantenerte informado de forma plural."
    override val newsCategoriesNothingFmt = "CATEGORÍAS DE NOTICIAS (%d ACTIVAS)"
    override val newsCategoriesMaterialFmt = "Tus categorías (%d seleccionadas)"
    override val selectAllNothing = "[SELECCIONAR TODO]"
    override val selectAllMaterial = "Seleccionar todo"
    override val clearNothing = "[LIMPIAR]"
    override val clearMaterial = "Limpiar"
    override val chooseGenresNothing = "[ELEGIR TEMAS]"
    override val chooseGenresMaterial = "Elegir categorías"
    override val genresActiveFmt = "%d temas activos (Deportes, Tech, Autos, IA, Clima y más)."
    override val genresInfoNote = "Incluye Deportes, Tecnología, Autos, IA, Videojuegos, Política mundial, Salud y Clima."
    override val pickerTitleNothing = "ELIGE CATEGORÍAS DE NOTICIAS"
    override val pickerTitleMaterial = "Elige categorías de noticias"
    override val pickerSubtitleFmt = "%d seleccionadas • Actualiza Mi Feed al instante"
    override val applyCategoriesNothing = "APLICAR CATEGORÍAS"
    override val doneMaterial = "Listo"
    override val textSizeNothing = "TAMAÑO DEL TEXTO // ACCESIBILIDAD"
    override val textSizeMaterial = "Tamaño del texto (100% – 150%)"
    override val textSizeDesc = "Amplía títulos, botones, textos y menús hasta un 150% en toda la app."
    override val scale100 = "100% (Predeterminado)"
    override val scale125 = "125% (Grande)"
    override val scale150 = "150% (Máx)"
    override val scalePreviewNothingFmt = "VISTA PREVIA AL %d%%"
    override val scalePreviewMaterialFmt = "Vista previa (%d%%)"
    override val scalePreviewTitle = "Vista previa de titular verificado"
    override val scalePreviewBody = "Lee titulares, citas de fuentes y menús cómodamente sin forzar la vista."
    override val resetButtonNothing = "[RESTABLECER]"
    override val resetButtonMaterial = "Restablecer"
    override val bgAllowedNothing = "SEGUNDO PLANO // PERMITIDO"
    override val bgAllowedMaterial = "Sincronización en segundo plano sin límites"
    override val bgAllowNothing = "PERMITIR SEGUNDO PLANO"
    override val bgAllowMaterial = "Permitir actualización en segundo plano (Recomendado)"
    override val bgAllowedDesc = "Exención de batería activa para recibir alertas urgentes a tiempo."
    override val bgAllowDesc = "Evita que el modo Doze de Android pause las comprobaciones en vivo."
    override val okBadge = "OK"
    override val allowBgNothing = "PERMITIR"
    override val allowMaterial = "Permitir"
    override val notifGrantedSync = "Permiso de notificaciones concedido"
    override val notifAllowSync = "Activar notificaciones para segundo plano"
    override val notifSyncDesc = "Requerido en Android 13+ para sincronía persistente y alertas urgentes."
    override val allowCapsNothing = "PERMITIR"
    override val workmgrNothing = "SINCRONÍA AUTO WORKMANAGER (15M)"
    override val workmgrMaterial = "Sincronía periódica WorkManager (15 min)"
    override val workmgrDesc = "Verificación automática eficiente cada 15 minutos."
    override val liveSvcNothing = "SERVICIO EN VIVO (INSTANTÁNEO)"
    override val liveSvcMaterial = "Notificación de monitoreo en vivo"
    override val liveSvcDesc = "Ejecuta un monitor ligero en primer plano para avisos urgentes más rápidos."

    override val zeroTelemetryNothing = "MARIN // CERO RECOLECCIÓN DE DATOS"
    override val zeroTelemetryMaterial = "Promesa de cero datos"
    override val privacyQuote = "«¡Todo se queda en TU teléfono: sin cuentas, sin rastreadores, sin analíticas, cero cosas raras!»"
    override val privacyBody = "NewsThing obtiene cables verificados directamente de agencias públicas y fuentes RSS abiertas. Tus favoritos, país y guardados nunca salen del teléfono."
    override val deviceAlertsGrantedNothing = "NOTIFICACIONES // CONCEDIDAS"
    override val deviceAlertsGrantedMaterial = "Notificaciones del dispositivo activas"
    override val deviceAlertsAllowNothing = "PERMITIR NOTIFICACIONES"
    override val deviceAlertsAllowMaterial = "Activar alertas urgentes"
    override val deviceAlertsGrantedDesc = "Canales de notificación reales de Android activos para tus alertas."
    override val deviceAlertsAllowDesc = "Necesario en Android 13+ para que las alertas lleguen a tu pantalla."
    override val testNothing = "[PROBAR]"
    override val testMaterial = "Probar"
    override val notifOverlayNothing = "PERMISO DE ALERTAS DEL SISTEMA"
    override val notifOverlayMaterial = "Infórmate con seguridad"
    override val marinAlertsNothing = "MARIN // ALERTAS EN TIEMPO REAL"
    override val marinAlertsMaterial = "Activar alertas verificadas al instante"
    override val marinAlertsPitch = "Permite las notificaciones del sistema para que NewsThing te avise al instante sobre sismos 7.0+, boletines de Gaza y alertas de la OMS — ¡sin rastreo!"
    override val notNowNothing = "[AHORA NO]"
    override val notNowMaterial = "Ahora no"
    override val allowNotifsNothing = "PERMITIR NOTIFICACIONES"
    override val allowNotifsMaterial = "Permitir alertas"
    override val hallOfFameNothing = "COLABORADORES DE NEWSTHING // SALÓN DE LA FAMA"
    override val hallOfFameMaterial = "Colaboradores de NewsThing"
    override val marinShoutoutNothing = "MARIN // MENCIÓN ESPECIAL"
    override val marinShoutoutMaterial = "Saludo especial de Marin"
    override val marinShoutoutSub = "Bautizó oficialmente la aplicación como «NewsThing» en Reddit."
    override val profileNothing = "[PERFIL]"
    override val redditLinkMaterial = "Abrir Reddit"

    override val setupStepNothingFmt = "CONFIG // PASO %1\$d DE %2\$d"
    override val setupStepMaterialFmt = "Configuración NewsThing • Paso %1\$d de %2\$d"
    override val skipNothing = "[OMITIR]"
    override val skipMaterial = "Omitir"
    override val upgradeSyncNothing = "ACTUALIZACIÓN // AJUSTES PREVIOS Y ARTÍCULOS GUARDADOS CONSERVADOS"
    override val marinGuideNothing = "MARIN KITAGAWA // GUÍA"
    override val marinGuideMaterial = "Marin Kitagawa • Guía"
    override val marinNameNothing = "MARIN"
    override val marinNameMaterial = "Marin"
    override val backCapsNothing = "<- ATRÁS"
    override val backMaterial = "Atrás"
    override val nextButtonsNothing = listOf(
        "SIGUIENTE: DISEÑO ->",
        "SIGUIENTE: CANALES ->",
        "SIGUIENTE: ALERTAS ->",
        "SIGUIENTE: PRIVACIDAD ->",
        "SIGUIENTE: AUDITORÍA ->",
        "SIGUIENTE: MI FEED ->",
        "SIGUIENTE: CATEGORÍAS ->",
        "SIGUIENTE: SEGUNDO PLANO ->",
        "REVISAR RESUMEN ->",
        "INICIAR // ABRIR FEED"
    )
    override val nextButtonsMaterial = listOf(
        "Siguiente: Motor visual ->",
        "Siguiente: Medios ->",
        "Siguiente: Alertas ->",
        "Siguiente: Privacidad ->",
        "Siguiente: Verificación ->",
        "Siguiente: Mi Feed ->",
        "Siguiente: Categorías ->",
        "Siguiente: Segundo plano ->",
        "Revisar y lanzar ->",
        "Abrir noticias en vivo"
    )
    override val tutorialDialogues = listOf(
        "¡Holaaa~! ¡¡Bienvenido a NewsThing!! 💕 ¡Mira, mira, estoy sosteniendo la tarjeta de idiomas solo para ti~! Lo primero es lo primero: ¡NewsThing ya se ajustó solito al idioma predeterminado de tu teléfono! ¡Maji práctico, verdad?! ✨\n\nPero espera, ¿prefieres leerlo todo en árabe, chino simplificado o tradicional, inglés, francés, ruso o español? ¡Hay muchísimas opciones! Solo toca el idioma que quieras aquí en la tarjeta y ¡bum! toda la app, mis consejos, las alertas y las historias integradas cambian al instante. ¡Pura magia! 🪄\n\n¡Elige el que más te guste y vamooos! 🏃‍♀️💨",
        "¡Genial, idioma listo! Ahora elige cómo se ven tus noticias. Nothing OS tiene un estilo OLED monocromático súper neto con fuente de puntos Space Mono: ¡minimalismo total! Y Material You es súper kawaii con sus formas orgánicas y colores dinámicos de Google, ¡como elegir la paleta perfecta para un cosplay! Toca cualquiera abajo para ver el cambio en vivo.",
        "¡Y no es solo fachada, el contenido también viene cargadísimo! Indexamos más de 100 canales internacionales verificados, desde CNN y BBC hasta Al Jazeera, DW, Reuters y NHK: ¡un tour mundial en tu pantalla! Lo mejor: toca la estrella en cualquier canal y ¡bum!, tus favoritos quedan fijados al principio. ¡Trato VIP total!",
        "¡Y nunca te perderás lo que de verdad importa en el mundo! Puedes activar alertas de desastres naturales en el extranjero —terremotos y tsunamis—, súper importante. También despachos humanitarios de Gaza y Palestina… pobrecitos, ojalá pudiera ayudarlos. ¡Y alertas sanitarias de la OMS! Una red de seguridad en tu teléfono.",
        "Hablando en serio un segundito: ¡la privacidad aquí es 100% real! Cero cuentas, cero cookies rastreadoras, cero analíticas y cero servidores raros espiando lo que lees. Todo, desde tus canales fijados hasta tus artículos guardados, se queda local en tu dispositivo. ¡Súper limpio y cero dramas!",
        "Y uff, lo peor son los titulares contradictorios, ¿no? ¡Ni sabes a quién creerle! Por eso NewsThing exige al menos 3 fuentes mundiales independientes por cada noticia, como un escuadrón de mejores amigos verificando los hechos. Y si las cifras chocan, lo resaltan en Rojo Signal para verlo al instante. ¡Súper tranquilizador!",
        "¡Ooh, mira esto! Tienes tu propio feed VIP justo bajo este lindo ícono de corona abajo. Eliges tu país, tus partidos políticos favoritos —o todo el espectro, o el modo No Partidista— y tus temas favoritos. Y dejando activo Todos los Lados sigues viendo posturas opuestas. ¡Ahora elijamos tus categorías favoritas!",
        "¡Vruuum! ¡Mira el look de reina de las carreras! Llegó la MEJOR parte: elegir tus temas favoritos. ¿Te flipan los autos rápidos, la Fórmula 1 y los superdeportivos eléctricos como a mí? ¿O prefieres IA, robótica y videojuegos? También tenemos deportes, clima, espacio y finanzas. ¡Elige tus favoritos o tócalo todo! ¿Listos? ¡YAAA!",
        "¡Oye, escucha! NewsThing puede seguir bajando noticias verificadas y alertas urgentes incluso cuando no estás mirando la app. ¡Funciona en segundo plano también! Solo toca «Permitir» abajo para darle excepción de batería y notificaciones, facilísimo. Y tú controlas al 100% el WorkManager o el monitor en vivo en tu dispositivo.",
        "¡Listo, todo configurado y asegurado! Y oye, el desarrollador independiente me pidió contarte esto: «¡Esta app la programó literalmente UNA sola persona, y prometo seguir actualizándola, así que avísenme qué falla y lo arreglo!» ¿En serio una sola persona? ¡Maji respeto total! Yo estaré vigilando todo en el registro de cambios, ¡y pásate por el repo de GitHub! ¡Toca Iniciar para lanzar tu feed en vivo!"
    )
    override val chooseLanguageNothing = "TOCA TU IDIOMA EN LA TARJETA // AUTO O MANUAL"
    override val chooseLanguageMaterial = "Elige tu idioma"
    override val languageDetectedChipFmt = "Auto (%s)"
    override val chooseEngineHeader = "ELIGE EL MOTOR VISUAL:"
    override val nothingCardTutorialDesc = "Negro OLED puro, fuente Space Mono, bordes 1px y pulsos Signal Red."
    override val materialCardTutorialDesc = "Colores dinámicos de fondo, curvas orgánicas y titulares Playfair."
    override val activeCheckCaps = "ACTIVO ✓"
    override val selectCaps = "ELEGIR"
    override val globalBroadcastersHeader = "TOCA PARA DESTACAR MEDIOS GLOBALES:"
    override val pinnedCountFmt = "%d FIJADOS"
    override val breakingChannelsHeader = "ACTIVA LOS CANALES DE ALERTA:"
    override val privacyStepHeaderNothing = "CERO RASTREO // BÓVEDA LOCAL"
    override val privacyStepHeaderMaterial = "Privacidad 100% en tu dispositivo"
    override val privacyStepBullets = "• Cero cuentas, inicios de sesión ni perfiles en la nube\n• Cero SDKs publicitarios, analíticas ni telemetría\n• Guardados, país/política y alertas almacenados solo en tu móvil"
    override val triSourceHeader = "CADA NOTICIA EXIGE ≥ 3 FUENTES"
    override val triSourceConsensus = "98.6% CONSENSO"
    override val triSourceBullets = "• Documentos primarios (ONU, OMS, CICR, ESA, BIS) auditados en vivo\n• Eliminación de adjetivos editoriales para garantizar 0% sesgo\n• Cifras conflictivas aisladas en recuadros Rojo Signal"
    override val summaryLanguageLabel = "Idioma"
    override val summaryEngineLabel = "Motor"
    override val summaryCountryLensLabel = "País y lente"
    override val summaryTopicsPinnedLabel = "Temas y fijados"
    override val summaryTextSizeLabel = "Tamaño texto"
    override val summaryBgAlertsLabel = "Alertas segundo plano"
    override val summaryTopicsFmt = "%1\$d temas • %2\$d medios"
    override val summaryOutletsFmt = "%d medios fijados"
    override val summaryAlertsFmt = "%1\$d categorías • %2\$s"
    override val summaryBgLive = "Servicio en vivo ON"
    override val summaryBgWorkmgr = "Auto-sincronía ON"
    override val summaryBgManual = "Manual"
    override val summaryGithubNothing = "ACTUALIZACIONES EN GITHUB Y CÓDIGO"
    override val summaryGithubMaterial = "Actualizaciones de GitHub y cambios"

    override val allPartiesBadge = "TODOS PARTIDOS"
    override val partiesCountFmt = "%d PARTIDOS"
    override val allSidesBadge = "TODOS LOS LADOS"
    override val nonPartisanBadge = "NO PARTIDISTA"
    override val partyMatchBadge = "AFÍN AL PARTIDO"
    override val pinnedBadge = "FIJADO"
    override val globalWireBadge = "CABLE GLOBAL"
    override val deskBadgeFmt = "MESA %s"

    override val channelDisastersName = "Desastres naturales en el exterior"
    override val channelDisastersDesc = "Terremotos, tsunamis, erupciones volcánicas y ciclones."
    override val channelHumanitarianName = "Crisis humanitarias y Gaza"
    override val channelHumanitarianDesc = "Despachos de UN OCHA, UNRWA y CICR."
    override val channelHealthName = "Emergencias sanitarias OMS"
    override val channelHealthDesc = "Brotes y alertas de la Organización Mundial de la Salud."
    override val channelWireName = "Alertas globales verificadas"
    override val channelWireDesc = "Despachos de ciencia, clima y economía auditados por 3 fuentes."
    override val liveAlertsActiveTitle = "NewsThing // Alertas en vivo activas"
    override val liveAlertsActiveText = "Despachos verificados por 3 fuentes activados. Cero rastreo."
    override val liveAlertsActiveBig = "Notificaciones activas para sismos, tsunamis, despachos humanitarios y alertas OMS. 100% en tu dispositivo."
    override val contestedClaimNotifTag = " [Discrepancia señalada]"
    override val notifConsensusFmt = " (%1\$d%% consenso entre %2\$d fuentes verificadas)"
    override val notifSubFmt = "%1\$d%% HECHOS • %2\$d FUENTES"
    override val liveSyncChannelName = "Monitor en segundo plano"
    override val liveSyncChannelDesc = "Servicio ligero opcional para recibir más rápido alertas verificadas."
    override val liveSyncTitle = "Monitor en vivo de NewsThing activo"
    override val liveSyncStatus = "Auditando medios internacionales verificados y alertas de desastres."
    override val repoSyncLiveStatus = "SINCRONIZADO VIVO // MEDIOS AUDITADOS"
    override val repoSyncBaselineStatus = "SINCRONIZADO // BASE VERIFICADA"
    override val repoSyncOfflineStatus = "CACHÉ OFFLINE // VERIFICADO"
    override val repoJustNow = "AHORA MISMO"

    override val briefingTitle = "Resumen Diario Verificado"
    override val dailyBriefingBtn = "Resumen"
    override val summaryHeaderLocal = "Resumen Local en el Dispositivo"
    override val sourcesLabelShort = "fuentes"
    override val qaGroundedPrefix = "Basado en el artículo y auditoría:"
    override val briefingOnDeviceBadge = "100% Local • Cero Rastreo"
    override val briefingCloudBadge = "Gemini Cloud IA • Opcional"
    override val briefingTopVerified = "Titulares Más Verificados"
    override val briefingKeyNumbers = "Cifras y Datos Clave"
    override val briefingContestedRadar = "Radar de Discrepancias"
    override val briefingListenBtn = "Escuchar Resumen"
    override val aiSummaryBtn = "Resumen y Preguntas"
    override val aiAskStoryBtn = "Preguntar"
    override val aiAskPlaceholder = "Pregunta sobre cifras, fuentes o fechas..."
    override val aiAskSend = "Enviar pregunta"
    override val aiPrivacyLocalNote = "Ejecutándose 100% sin conexión en tu dispositivo, sin rastreo."
    override val aiPrivacyCloudNote = "En vivo con Gemini Cloud IA opcional (cambiable en Ajustes)."
    override val aiQuickPrompts = listOf("¿Cifras clave?", "¿Quién lo confirmó?", "¿Hay discrepancias?")

    override val listenModeLabel = "Modo Escucha"
    override val listenToFeed = "Escuchar"
    override val listenPlay = "Reproducir"
    override val listenPause = "Pausar"
    override val listenNext = "Siguiente"
    override val listenPrevious = "Anterior"
    override val listenStop = "Detener"
    override val listenParagraphFmt = "Párr. %1\$d/%2\$d"
    override val listenQueueFmt = "Noticia %1\$d/%2\$d"
    override val listenNotifChannelName = "Modo Escucha Manos Libres"
    override val ttsSpeedSettingsTitle = "Velocidad de Lectura por Voz"
    override val ttsSpeedSettingsDesc = "Ajusta la velocidad predeterminada de texto a voz para historias y resúmenes."

    override val manageSourcesBtn = "Fuentes"
    override val customRssTitle = "Fuentes RSS Propias y Silenciadas"
    override val customRssNameHint = "Nombre del medio (ej. Ciencia Hoy)"
    override val customRssUrlHint = "URL de RSS o Atom (https://...)"
    override val customRssAddBtn = "Validar y Añadir"
    override val customRssTesting = "Validando RSS..."
    override val customRssAddedFmt = "Verificado y añadido: %s"
    override val customRssInvalidError = "URL RSS/Atom no válida o inaccesible."
    override val mutedSourcesTitle = "Silenciar Medios Específicos"
    override val muteSourceLabel = "Silenciar fuente"
    override val unmuteSourceLabel = "Activar fuente"

    override val cloudAiSettingsTitle = "Gemini Cloud IA Opcional"
    override val cloudAiSettingsDesc = "El análisis offline local está activo por defecto. Activa Gemini Cloud IA para resúmenes y respuestas en tiempo real."
    override val cloudAiToggleLabel = "Usar Gemini Cloud IA (Opcional)"

    override val readingStatsTitle = "Estadísticas de Lectura"
    override val statsStreakDaysFmt = "Racha de %d d"
    override val statsArticlesReadFmt = "%d leídos"
    override val statsMinutesFmt = "%d min"
    override val statsListenedFmt = "%d escuchados"

    override val folderAll = "Todo"
    override val folderGeneral = "General"
    override val folderSaveTo = "Carpeta"
    override val folderNewHint = "Nombre de nueva carpeta..."
    override val savedTabStories = "Historias"
    override val savedTabQuotes = "Citas"
    override val saveQuoteBtn = "Citar"
    override val quoteSavedMsg = "¡Cita destacada guardada!"
    override val quoteNoteHint = "Nota opcional..."
    override val noQuotesYet = "Aún no hay citas guardadas. Abre cualquier noticia y pulsa Citar para guardar un fragmento."

    override val widgetTopStoryTag = "MÁS VERIFICADA"
    override val widgetBriefingShortcut = "Resumen"
    override val widgetListenShortcut = "Escuchar"
    override val widgetNoSavedHint = "Toca para abrir noticias verificadas"

    override val marinMoodTitle = "MARIN // ESTADO Y CURIOSIDADES"
    override val marinMoodSwitchHint = "Toca a Marin para cambiar su humor"
    override val marinMoodLabels = mapOf(
        "BRIEFING" to ("Presentadora" to "¡Todo al día! Abre Resumen cuando quieras la síntesis más limpia en 30 segundos."),
        "STREAK" to ("Racha Lectora" to "Tu racha de lectura va genial hoy: ¡sigue acumulando hechos verificados!"),
        "LISTEN" to ("Audio Manos Libres" to "Ponte los auriculares y deja que Modo Escucha lea las noticias por ti."),
        "DETECTIVE" to ("Detective de Datos" to "Si dos medios dan cifras distintas, ¡lo marco al instante en la tarjeta!"),
        "NIGHT_OWL" to ("Turno Nocturno" to "Cero rastreadores, cero cookies, cero cuentas: hasta de noche tus noticias son 100% tuyas.")
    )
    override val marinTriviaBtn = "Desbloquear Secreto #2: Curiosidades del Motor"
    override val marinTriviaTitle = "Nombre Clave Marin • Secreto #2"
    override val marinTriviaSubtitle = "Motor Dual y Cero Rastreo"
    override val marinTriviaBody = "\"¡Secreto #2 desbloqueado! NewsThing no usa cuentas y genera tu Resumen Diario en tu teléfono por defecto, mientras alterna en vivo entre puntos Nothing OS y formas Material You.\""
    override val marinTriviaBullets = listOf(
        "Selector de Motor: Ambos estilos comparten un estado limpio: ondas sonar Nothing OS frente a partículas Material You.",
        "Privacidad por Defecto: Todo permanece local salvo que actives Gemini Cloud IA opcional en Ajustes.",
        "Audio y Agrupación: Canales RSS nativos en tu idioma y agrupación automática de titulares coincidentes."
    )
    override val marinTriviaClose = "Cerrar"

    override val categoryNames = mapOf(
        "ALL WIRES" to "Todo",
        "SPORTS" to "Deportes",
        "TECH" to "Tecnología",
        "CARS" to "Autos",
        "AI" to "IA",
        "ECONOMY" to "Economía",
        "ENTERTAINMENT" to "Entretenimiento",
        "HEALTH" to "Salud",
        "CLIMATE" to "Clima",
        "PALESTINE & GAZA" to "Palestina y Gaza",
        "GLOBAL" to "Global",
        "TECH & SCIENCE" to "Tech y Ciencia",
        "NATURAL DISASTERS" to "Desastres"
    )
    override val topicLabels = mapOf(
        "SPORTS" to ("Deportes" to "DEPORTES"),
        "TECH_SCIENCE" to ("Tech y Gadgets" to "TECH"),
        "CARS_MOBILITY" to ("Autos y EVs" to "AUTOS"),
        "AI_ROBOTICS" to ("IA y Robótica" to "IA"),
        "ECONOMY_FINANCE" to ("Economía y Mercados" to "ECONOMÍA"),
        "ECONOMY_MARKETS" to ("Economía y Mercados" to "ECONOMÍA"),
        "GAMING_MEDIA" to ("Juegos y Entretenimiento" to "MEDIOS"),
        "CULTURE_SPACE" to ("Espacio y Ciencia" to "ESPACIO"),
        "HEALTH_MEDICINE" to ("Salud y Medicina" to "SALUD"),
        "CLIMATE_DISASTERS" to ("Clima y Desastres" to "CLIMA"),
        "WORLD_POLITICS" to ("Política Mundial" to "MUNDO"),
        "NATIONAL_POLICY" to ("Política Nacional" to "POLÍTICA"),
        "HUMANITARIAN" to ("Crisis Humanitaria" to "AYUDA")
    )
    override val countryNames = mapOf(
        "US" to "Estados Unidos",
        "UK" to "Reino Unido",
        "CA" to "Canadá",
        "DE" to "Alemania",
        "FR" to "Francia",
        "IN" to "India",
        "JP" to "Japón",
        "AU" to "Australia",
        "PS" to "Palestina",
        "BR" to "Brasil",
        "KR" to "Corea del Sur",
        "GLOBAL" to "Global / Cualquier país",
        "United States" to "Estados Unidos",
        "Australia" to "Australia",
        "Pan-African" to "Panafricano",
        "India" to "India",
        "Qatar" to "Catar",
        "UAE/Saudi" to "EAU / Arabia Saudita",
        "UAE" to "Emiratos Árabes Unidos",
        "South Korea" to "Corea del Sur",
        "Franco-German" to "Franco-alemán",
        "United Kingdom" to "Reino Unido",
        "Brazil" to "Brasil",
        "Poland/Belarus" to "Polonia / Bielorrusia",
        "Canada" to "Canadá",
        "China" to "China",
        "Singapore" to "Singapur",
        "Germany" to "Alemania",
        "European Union" to "Unión Europea",
        "South Africa" to "Sudáfrica",
        "France" to "Francia",
        "Israel" to "Israel",
        "Japan" to "Japón",
        "Iran" to "Irán",
        "United Kingdom / Global" to "Reino Unido / Global",
        "Russia" to "Rusia",
        "Taiwan" to "Taiwán",
        "Pan-Latin" to "América Latina",
        "Spain" to "España",
        "Turkey" to "Turquía",
        "United Nations" to "Naciones Unidas"
    )
    override val regionNames = mapOf(
        "ALL OUTLETS" to "Todos",
        "GLOBAL" to "Global",
        "AMERICAS" to "Américas",
        "EUROPE" to "Europa",
        "MIDDLE EAST" to "Oriente Medio",
        "ASIA-PACIFIC" to "Asia-Pacífico",
        "SOUTH ASIA" to "Asia del Sur",
        "AFRICA" to "África",
        "NA" to "NA",
        "EU" to "UE",
        "AS" to "AS",
        "OC" to "OC",
        "ME" to "OM",
        "SA" to "SA",
        "ALL" to "TODO"
    )
    override val spectrumLabels = mapOf(
        "Left" to ("Izquierda" to "IZQ"),
        "Center-Left" to ("Centro-Izquierda" to "C-IZQ"),
        "Center" to ("Centro" to "CENTRO"),
        "Center-Right" to ("Centro-Derecha" to "C-DER"),
        "Right" to ("Derecha" to "DER")
    )
    override val partyNames = mapOf(
        "Democratic Party" to "Partido Demócrata",
        "Republican Party" to "Partido Republicano",
        "Libertarian Party" to "Partido Libertario",
        "Green Party" to "Partido Verde",
        "Independent" to "Independiente",
        "Labour Party" to "Partido Laborista",
        "Conservative Party" to "Partido Conservador",
        "Liberal Democrats" to "Demócratas Liberales",
        "Reform UK" to "Reform UK",
        "SNP" to "SNP",
        "Liberal Party" to "Partido Liberal",
        "NDP" to "NDP",
        "Bloc Québécois" to "Bloque Quebequés",
        "SPD" to "SPD",
        "CDU/CSU" to "CDU/CSU",
        "Bündnis 90/Die Grünen" to "Los Verdes (Alemania)",
        "FDP" to "FDP",
        "Die Linke" to "Die Linke",
        "Renaissance" to "Renaissance",
        "Nouveau Front Populaire" to "Nuevo Frente Popular",
        "Les Républicains" to "Los Republicanos",
        "EELV Greens" to "Verdes (Francia)",
        "BJP" to "BJP",
        "Indian National Congress" to "Congreso Nacional Indio",
        "AAP" to "AAP",
        "Regional Alliances" to "Alianzas regionales",
        "LDP" to "PLD",
        "Constitutional Democratic Party" to "Partido Demócrata Constitucional",
        "Komeito" to "Komeito",
        "Nippon Ishin" to "Nippon Ishin",
        "Australian Labor" to "Partido Laborista Australiano",
        "Liberal-National Coalition" to "Coalición Liberal-Nacional",
        "Australian Greens" to "Verdes Australianos",
        "Teal Independents" to "Independientes Teal",
        "Fatah" to "Fatah",
        "PLO Civic Coalition" to "Coalición Cívica",
        "Independent Civic Voices" to "Voces Cívicas Independientes",
        "Humanitarian Desk" to "Mesa Humanitaria",
        "Workers' Party (PT)" to "Partido de los Trabajadores (PT)",
        "Liberal Party (PL)" to "Partido Liberal (PL)",
        "MDB" to "MDB",
        "PSOL" to "PSOL",
        "People Power Party" to "Poder del Pueblo",
        "Rebuilding Korea" to "Reconstruir Corea",
        "Progressive / Labour" to "Progresista / Laborista",
        "Moderate / Centrist" to "Moderado / Centrista",
        "Conservative / Market" to "Conservador / Mercado",
        "Green & Climate" to "Verdes y Clima",
        "Civic Independent" to "Independiente cívico"
    )
    override val broadcasterLangNames = mapOf(
        "English" to "Inglés",
        "French" to "Francés",
        "Hindi" to "Hindi",
        "Arabic" to "Árabe",
        "French/German" to "Francés / Alemán",
        "Portuguese" to "Portugués",
        "Belarusian" to "Bielorruso",
        "Korean/English" to "Coreano / Inglés",
        "Spanish" to "Español",
        "German" to "Alemán",
        "Korean" to "Coreano"
    )
    override val imageTypeLabels = mapOf(
        "DESALINATION" to "PLANTA DE DESALINIZACIÓN Y AGUA POTABLE",
        "MEDICAL" to "CORREDOR DE EVACUACIÓN MÉDICA PEDIÁTRICA",
        "BAKERY" to "PANADERÍA HUMANITARIA UNRWA",
        "INFRASTRUCTURE" to "LÍNEA ELÉCTRICA DE ALTA TENSIÓN 22KV",
        "MARITIME" to "CORTE INTERNACIONAL DE JUSTICIA — EXPEDIENTE MARÍTIMO",
        "CLIMATE" to "RED DE BOYAS OCEÁNICAS DEL PACÍFICO",
        "ENERGY" to "TOMOGRAFÍA SINCROTRÓN DE 34 keV",
        "FINANCE" to "LIQUIDACIÓN INTERBANCARIA BIS PROYECTO AGORÁ",
        "SPORTS" to "TELEMETRÍA DEPORTIVA INTERNACIONAL",
        "CARS" to "AUDITORÍA DE AUTOS Y BATERÍAS SÓLIDAS",
        "AI" to "BENCHMARK DE IA EN EL DISPOSITIVO",
        "MEDIA" to "ARCHIVO DE ANIMACIÓN Y VIDEOJUEGOS",
        "DEFAULT" to "CABLE INFORMATIVO VERIFICADO"
    )
    override val releaseLog = listOf(
        AppReleaseNote(
            version = CURRENT_RELEASE_VERSION,
            title = "Logo de corazón doblado, 6 idiomas, agrupación RSS, Modo Escucha, Resumen, Carpetas y Widget",
            summary = "Nuevo logo de papel doblado con corazón negro y rosa, traducción automática en 7 variantes, canales RSS nativos con agrupación de titulares y fuentes personalizadas/silenciables, lectura completa in-app conservando el progreso, Modo Escucha TTS, Resumen Diario y Preguntas 100% locales (+ Gemini Cloud opcional), carpetas/citas/estadísticas, Widget dual, física sonar, escala al 150% y Estados de Marin.",
            isCurrent = true,
            oldHighlights = listOf(
                "Orígenes (Nothing News v1.0.0): Lector monocromático inspirado en Nothing OS con auditoría de 3 fuentes.",
                "Antes (v1.0.0 -> v2.1.0): NewsThing solo estaba en inglés sin agrupación de fuentes, audio, widget ni carpetas; enlaces externos para leer completo, texto oculto en botones claros de Nothing OS y sin escala global."
            ),
            newHighlights = listOf(
                "6 idiomas completos (7 variantes) + idioma automático: Árabe RTL, Chino simplificado/tradicional, Inglés, Francés, Ruso y Español en toda la app y alertas.",
                "Fuentes RSS nativas, agrupación multi-medio y fuentes propias: agrupa titulares coincidentes entre medios para auditorías reales, añade/prueba RSS propios, silencia medios y extrae JSON-LD limpio.",
                "Modo Escucha manos libres (Android TTS): reproduce un artículo por párrafos, cola continua o Resumen Diario con velocidades 0.85x–1.5x, reproductor mini y controles en notificación.",
                "Resumen Diario y Preguntas 100% locales (+ Gemini Cloud opcional): análisis offline sin telemetría por defecto y opción de activar Gemini IA en Ajustes.",
                "Carpetas, citas, estadísticas y Widget dual: organiza lecturas por carpetas, guarda citas con notas, sigue tu racha diaria y añade el widget en Nothing OS o Material You.",
                "Tarjeta de idioma de Marin (Paso 1), física sonar y tarjetas sin scroll: ondas sonar y repulsión suave, Estados de Marin + Secreto #2 e ilustración chibi en el registro.",
                "Nuevo logo de papel doblado con corazón negro y rosa en el icono de la app, cabecera y documentación.",
                "Historias completas y actualizaciones dentro de la app: texto multi-párrafo, imágenes y hechos clave dentro del lector manteniendo intacto tu progreso de lectura offline.",
                "Insignias dinámicas y formas flotantes Material You: punto Rojo Señal pulsante en Nothing OS y 9 formas expresivas que rebotan al tocarlas.",
                "Claridad en modo claro y texto al 150%: contraste corregido en botones claros, control global al 150%, barras de progreso onduladas/de puntos e interruptor de vibración háptica."
            )
        ),
        AppReleaseNote(
            version = "v2.1.0",
            title = "Evolución completa: De Nothing News a NewsThing",
            summary = "Salón de colaboradores, notificaciones reales de Android y promesa de cero datos.",
            isCurrent = false
        ),
        AppReleaseNote(
            version = "v1.0.0",
            title = "Lanzamiento original Nothing News",
            summary = "Protocolo de 3 fuentes, radar Signal Red y biblioteca offline."
        )
    )
}
