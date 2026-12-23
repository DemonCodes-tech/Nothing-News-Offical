package com.example.localization

import com.example.ui.components.AppReleaseNote
import com.example.ui.components.CURRENT_RELEASE_VERSION

val RU_STRINGS: AppText = object : AppText {
    override val navFeed = "Лента"
    override val navSaved = "Сохранённые"
    override val navSettings = "Настройки"
    override val navSavedCountFmt = "Сохранённые (%d)"
    override val feedHeaderNothing = "NewsThing // ПРЯМАЯ ЛЕНТА"
    override val feedHeaderMaterial = "Лента NewsThing"
    override val updatingWirePrefix = "ОБНОВЛЕНИЕ"
    override val updatingStories = "Обновление новостей..."
    override val liveFullNothingFmt = "ОНЛАЙН %s • ПОЛНЫЙ ТЕКСТ"
    override val liveFullMaterial = "Прямой эфир • Полные статьи внутри"
    override val outletsSyncInFmt = "ПРОВЕРКА КАНАЛОВ // ЧЕРЕЗ %s"
    override val outletsCheckInFmt = "Проверка источников через %s"
    override val syncNowNothing = "[ОБНОВИТЬ]"
    override val syncNowMaterial = "Обновить сейчас"
    override val tutorialButtonDesc = "Интерактивный гид и настройка"
    override val searchFeedsDesc = "Поиск по новостям"
    override val savedArchiveDesc = "Сохранённый офлайн-архив"
    override val appSettingsDesc = "Настройки и выбор оформления"
    override val searchWiresNothing = "ПОИСК СВОДОК, ИСТОЧНИКОВ, ТЕГОВ..."
    override val searchWiresMaterial = "Поиск статей, агентств, фактов..."
    override val clearSearchDesc = "Очистить поиск"
    override val closeDesc = "Закрыть"
    override val backDesc = "Назад"

    override val globalOutletsNothing = "МИРОВЫЕ КАНАЛЫ (A-Z) • НАЖМИТЕ ДЛЯ ФИЛЬТРА ИЛИ ЗАКРЕПЛЕНИЯ"
    override val globalOutletsMaterial = "Мировые каналы (Нажмите • Звезда для закрепления)"
    override val viewAzNothing = "[СПИСОК A-Z]"
    override val viewAzMaterial = "Все A-Z"
    override val allChannelsLabel = "Все каналы"
    override val allBadgeShort = "ВСЕ"
    override val azDirNothing = "СПРАВОЧНИК МИРОВЫХ АГЕНТСТВ (A-Z)"
    override val azDirMaterial = "100+ мировых источников (A-Z)"
    override val verifiedChannelsFmt = "%d ПРОВЕРЕННЫХ МИРОВЫХ КАНАЛОВ"
    override val searchChannelsNothing = "ПОИСК КАНАЛОВ (CNN, BBC, AL JAZEERA, DW...)"
    override val searchChannelsMaterial = "Поиск агентств или стран..."
    override val combinedGlobalNothing = "ОБЩАЯ МИРОВАЯ ЛЕНТА (ВСЕ КАНАЛЫ)"
    override val combinedGlobalMaterial = "Общая мировая лента (Все каналы)"
    override val combinedGlobalDesc = "Включает Reuters, AP, CNN, BBC, Al Jazeera, NHK и DW"
    override val activeTag = "АКТИВНО"
    override val selectedTag = "ВЫБРАНО"

    override val categoriesBtnNothingFmt = "РУБРИКИ (%d)"
    override val categoriesBtnMaterialFmt = "Мои рубрики (%d)"
    override val chooseCategoriesDesc = "Выбрать рубрики для Моей ленты"
    override val myFeedLensNothingFmt = "МОЯ ЛЕНТА // %1\$s • %2\$s%3\$s"
    override val myFeedLensMaterialFmt = "Моя лента • %1\$s • %2\$s%3\$s"
    override val myFeedSubFmt = "Активно рубрик: %d • Персональный рейтинг приоритета"
    override val worldWireNothing = "МИРОВАЯ ЛЕНТА // ВСЕ КАНАЛЫ И АУДИТ"
    override val worldWireMaterial = "Мир • Все проверенные агентства"
    override val worldWireDesc = "Все проверенные международные сводки из любых источников и точек зрения"
    override val editNothing = "[ИЗМЕНИТЬ]"
    override val editMaterial = "Настроить"
    override val palestineTitleNothing = "ГУМАНИТАРНЫЕ СВОДКИ // ПАЛЕСТИНА И ГАЗА"
    override val palestineTitleMaterial = "Палестина и Газа • Проверенные отчёты"
    override val palestineDesc = "Проверенные по 3 источникам гуманитарные, медицинские и инфраструктурные сводки (UN OCHA, ВОЗ, МККК)."
    override val filteredNothingFmt = "ФИЛЬТР // %s"
    override val filteredMaterialFmt = "Фильтр: %s"
    override val outletTagPrefix = "КАНАЛ:"
    override val resetNothing = "[СБРОС]"
    override val resetMaterial = "Сбросить"
    override val dispatchesCountNothingFmt = "ПРОВЕРКА 3 ИСТОЧНИКОВ // %d СВОДОК"
    override val dispatchesCountMaterialFmt = "Проверено материалов: %d"
    override val recheckNothing = "[ПЕРЕПРОВЕРИТЬ]"
    override val reverifyMaterial = "Перепроверить"
    override val refreshDesc = "Обновить ленту"
    override val noReportsNothing = "НЕТ МАТЕРИАЛОВ ПО ФИЛЬТРУ"
    override val noReportsMaterial = "Нет подходящих проверенных материалов"
    override val noReportsHint = "Попробуйте сбросить фильтр агентства или рубрики либо переключитесь на вкладку «Мир»."
    override val resetAllNothing = "[СБРОСИТЬ ВСЕ ФИЛЬТРЫ]"
    override val selectDispatchNothing = "ВЫБЕРИТЕ СВОДКУ СЛЕВА ДЛЯ ПРОВЕРКИ ИСТОЧНИКОВ"
    override val selectDispatchMaterial = "Выберите проверенную статью слева для просмотра фактов и источников"

    override val contestedBadgeNothing = "ОСПАРИВАЕТСЯ"
    override val contestedBadgeMaterial = "Спорное утверждение"
    override val fullInApp = "ПОЛНОСТЬЮ В APP"
    override val inAppReady = "Готово внутри"
    override val fullStoryReady = "Полный текст загружен в приложение"
    override val inAppReader = "Встроенная читалка"
    override val updatingStory = "Обновление полного текста..."
    override val loadingFullStory = "Загрузка полного текста статьи..."
    override val updatedViaSync = "Обновлено через синхронизацию"
    override val updatedJustNow = "Обновлено только что"
    override val checkedAtFmt = "Проверено %s"
    override val liveWireCurrentFmt = "Сводка актуальна на %s"
    override val updatedAtFmt = "Обновлено %s"
    override val cachedInApp = "Полный текст сохранён в приложении"
    override val fullReportCaptionFmt = "%s // Полный проверенный отчёт"
    override val readMinutesNothingFmt = "%d МИН ЧТЕНИЯ"
    override val readMinutesShortFmt = "%d МИН"
    override val readProgressPrefix = "ПРОЧИТАНО"
    override val readingProgressLabel = "Прогресс чтения"
    override val savedReadingProgressPrefix = "СОХРАНЁННЫЙ ПРОГРЕСС"
    override val factPercentFmt = "ФАКТЫ %d%%"
    override val sourcesCountFmt = "ИСТОЧНИКОВ: %d"
    override val zeroBiasTag = "0% ПРЕДВЗЯТОСТИ"
    override val wirePhotoNothing = "ФОТО СВОДКИ // 3 ИСТОЧНИКА"
    override val wirePhotoMaterial = "Проверенное фото"
    override val readingPaneNothing = "ЧТЕНИЕ // %s"
    override val verifiedWireMaterial = "Проверенная сводка"
    override val readerTextSizeDescFmt = "Размер шрифта: %s"
    override val scaleCompactLabel = "КОМПАКТ"
    override val scaleStandardLabel = "СТАНДАРТ"
    override val scaleLargeLabel = "КРУПНЫЙ"
    override val scaleMediumLabel = "Средний"
    override val scaleExtraLargeLabel = "Очень крупный"
    override val shareTitle = "Поделиться проверенным отчётом"
    override val shareFooter = "Проверено по протоколу 3 источников в NewsThing."
    override val savedDesc = "Сохранено"
    override val saveOfflineDesc = "Сохранить офлайн"
    override val chronologicalNothing = "КЛЮЧЕВЫЕ ПРОВЕРЕННЫЕ ФАКТЫ:"
    override val chronologicalMaterial = "Подтверждённые факты:"
    override val sourceAuditNothing = "РЕЕСТР ПЕРЕКРЁСТНОЙ ПРОВЕРКИ (3 ИСТОЧНИКА)"
    override val sourceAuditMaterial = "Реестр проверки по 3 источникам"
    override val sourceAuditDesc = "Каждое утверждение сверяется минимум с 3 независимыми первоисточниками без редакционной окраски."
    override val verifiedSourceDesc = "Проверенный источник"
    override val verifiedTimeFmt = "ПРОВЕРЕНО // %s"
    override val discrepancyNothing = "[РАСХОЖДЕНИЕ ДАННЫХ // ФАКТЧЕК]"
    override val discrepancyMaterial = "Зафиксировано расхождение данных"
    override val varianceNothing = "АУДИТ РАСХОЖДЕНИЙ:"
    override val varianceMaterial = "Разница между источниками:"
    override val consensusNothing = "ПОДТВЕРЖДЁННЫЙ КОНСЕНСУС:"
    override val consensusMaterial = "Установленный факт:"

    override val savedTitleNothing = "ОФЛАЙН-АРХИВ // СОХРАНЁННОЕ"
    override val savedTitleMaterial = "Сохранённая библиотека"
    override val savedCountNothingFmt = "СОХРАНЕНО ЛОКАЛЬНО: %d"
    override val savedCountMaterialFmt = "Доступно офлайн статей: %d"
    override val clearAllNothing = "[ОЧИСТИТЬ ВСЁ]"
    override val clearAllMaterial = "Очистить всё"
    override val offlineActiveNothing = "ОФЛАЙН-ХРАНИЛИЩЕ АКТИВНО"
    override val offlineActiveMaterial = "Чтение без сети активно"
    override val offlineActiveDesc = "Сохранённые статьи, полные тексты, фото и аудит 3 источников всегда доступны без интернета."
    override val savedSearchNothing = "ПОИСК В СОХРАНЁННЫХ СТАТЬЯХ..."
    override val savedSearchMaterial = "Поиск по библиотеке..."
    override val offlineEmptyNothing = "ОФЛАЙН-АРХИВ ПУСТ"
    override val offlineEmptyMaterial = "Нет сохранённых статей"
    override val offlineEmptyHint = "Нажмите на значок закладки на любой новости, чтобы сохранить её для чтения без интернета."
    override val browseWiresNothing = "ОТКРЫТЬ ЛЕНТУ"
    override val browseWiresMaterial = "Перейти к новостям"
    override val noSavedMatchNothing = "НЕТ ПОДХОДЯЩИХ СТАТЕЙ"
    override val noSavedMatchMaterial = "Совпадений не найдено"
    override val clearSearchNothing = "[СБРОСИТЬ ПОИСК]"
    override val clearSearchMaterial = "Сбросить поиск"
    override val clearDialogNothing = "ОЧИСТИТЬ ОФЛАЙН-АРХИВ?"
    override val clearDialogMaterial = "Удалить все сохранённые статьи?"
    override val clearDialogBodyFmt = "Все %d сохранённых материалов будут удалены из памяти устройства. Это действие необратимо."
    override val clearConfirmNothing = "ОЧИСТИТЬ"
    override val cancelNothing = "ОТМЕНА"
    override val cancelMaterial = "Отмена"
    override val removeOfflineDesc = "Удалить из офлайн-хранилища"

    override val ptrChecking = "ПРОВЕРКА СВЕЖИХ СВОДОК..."
    override val ptrPull = "ПОТЯНИТЕ ДЛЯ ПРОВЕРКИ"

    override val settingsTitleNothing = "НАСТРОЙКИ СИСТЕМЫ"
    override val settingsTitleMaterial = "Настройки"
    override val languageSectionNothing = "ЯЗЫК // АВТО ИЛИ ВРУЧНУЮ"
    override val languageSectionMaterial = "Язык приложения"
    override val languageAutoTitleNothing = "ЯЗЫК УСТРОЙСТВА (АВТО)"
    override val languageAutoTitleMaterial = "Язык устройства (Авто)"
    override val languageAutoDescFmt = "Определён язык системы: %s"
    override val languageManualNote = "Мгновенно переводит весь интерфейс, реплики Марин, уведомления и все встроенные статьи."
    override val designSystemNothing = "ВИЗУАЛЬНЫЙ ДВИЖОК"
    override val designSystemMaterial = "Дизайн-система"
    override val nothingOsTitle = "NOTHING OS (МОНОХРОМ)"
    override val nothingOsDesc = "Чёткий индустриальный контраст, шрифт Space Mono, рамки 1px и акценты Signal Red."
    override val materialYouTitle = "Material You (Выразительный M3)"
    override val materialYouDesc = "Динамические цвета обоев, плавные геометрические формы, тактильная физика и типографика Playfair."
    override val activeDesc = "Активно"
    override val darkThemeNothing = "ТЁМНАЯ ТЕМА OLED"
    override val darkThemeMaterial = "Тёмная тема"
    override val darkNothingDesc = "Чистый чёрный OLED (#0D0D0D) для экономии заряда."
    override val lightNothingDesc = "Контрастная светлая бумага (#F4F4F4)."
    override val darkMaterialDesc = "Глубокая ночная палитра Material You."
    override val lightMaterialDesc = "Чистые светлые дневные поверхности."
    override val hapticsNothing = "ТАКТИЛЬНЫЙ ОТКЛИК // ВИБРАЦИЯ"
    override val hapticsMaterial = "Тактильный отклик"
    override val hapticsNothingOn = "Чёткие механические щелчки на кнопках, формах и волнах точек."
    override val hapticsMaterialOn = "Лёгкие пружинистые отклики при нажатиях на карточки и переключатели."
    override val hapticsMuted = "Тактильная вибрация отключена во всём приложении."
    override val myFeedCardNothing = "ПЕРСОНАЛИЗАЦИЯ ЛЕНТЫ // КОРОНА"
    override val myFeedCardMaterial = "Настройка «Моей ленты»"
    override val wizardNothing = "[МАСТЕР]"
    override val wizardMaterial = "Мастер настройки"
    override val notifCardNothing = "PUSH-УВЕДОМЛЕНИЯ // ФИЛЬТРЫ"
    override val notifCardMaterial = "Срочные оповещения"
    override val notifCardDesc = "Никакого отслеживания — фильтры работают локально на устройстве:"
    override val notifNaturalTitle = "Природные катастрофы в мире"
    override val notifNaturalDesc = "Землетрясения 7.0+, цунами и тайфуны"
    override val notifHumanitarianTitle = "Сводки: Палестина и Газа"
    override val notifHumanitarianDesc = "Проверенные отчёты UN OCHA, БАПОР и МККК"
    override val notifHealthTitle = "Тревоги здравоохранения ВОЗ"
    override val notifHealthDesc = "Официальные уведомления об эпидемиях"
    override val notifScienceTitle = "Наука и климат"
    override val notifScienceDesc = "Синхротрон, сейсмология и климат"
    override val notifEconomyTitle = "Мировая экономика и ЦБ"
    override val notifEconomyDesc = "Расчёты центробанков и рынки"
    override val bgEngineNothing = "ФОНОВЫЙ ДВИЖОК И РАЗРЕШЕНИЯ"
    override val bgEngineMaterial = "Фоновое обновление и синхронизация"
    override val factProtocolNothing = "ПРОТОКОЛ ФАКТЧЕКИНГА (3 ИСТОЧНИКА)"
    override val factProtocolMaterial = "Протокол тройной проверки"
    override val factProtocolBody = "1. Правило 3 источников: ни одна новость не публикуется без подтверждения минимум от 3 независимых организаций (UN OCHA, ВОЗ, МККК, AP, Reuters, ESA, BIS).\n\n2. Аудит расхождений: противоречивые цифры выделяются ярко-красным блоком с указанием установленного факта.\n\n3. Прозрачность источников: к каждой статье прилагаются прямые цитаты, рейтинг доверия и время публикации.\n\n4. Без эмоциональных оценок: автоматическая очистка от предвзятых эпитетов."
    override val tutorialCardNothing = "ИНТЕРАКТИВНЫЙ ГИД И АНИМАЦИИ"
    override val tutorialCardMaterial = "Обучение и анимации"
    override val tutorialCardDesc = "Повторно откройте выбор языка, знакомство с протоколом 3 источников и темами оформления."
    override val replayNothing = "[ПОВТОР]"
    override val playMaterial = "Открыть"
    override val latestBadgeFmt = "НОВАЯ %s"
    override val currentBadge = "ТЕКУЩАЯ"
    override val whatsOldNothing = "КАК БЫЛО РАНЬШЕ // ЭРА NOTHING NEWS"
    override val whatsOldMaterial = "Что было раньше (эпоха Nothing News)"
    override val whatsNewNothing = "ЧТО НОВОГО // ЭВОЛЮЦИЯ NEWSTHING"
    override val whatsNewMaterial = "Что появилось нового (эволюция NewsThing)"
    override val marinUpdateWatchNothing = "МАРИН // СЛЕЖУ ЗА ОБНОВЛЕНИЯМИ"
    override val marinUpdateWatchMaterial = "Марин следит за обновлениями"
    override val marinUpdateWatchNote = "\"Боже, я просто обожаю эти новые обновления, потому что хотя я и японка, теперь могу говорить буквально на любом языке — мадзи потрясающе, правда?! ✨ Псс… факт: у NewsThing было секретное аниме-кодовое имя во время разработки — нажми на название вверху, чтобы узнать, почему я здесь~\""
    override val kernelVersionNothingFmt = "NEWSTHING // ЯДРО %s"
    override val kernelVersionMaterialFmt = "NewsThing %s"
    override val buildLine = "СБОРКА 2026.11 // ДВИЖОК 3 ИСТОЧНИКОВ АКТИВЕН"
    override val madeByDemonBadge = "MADE BY DEMON"
    override val madeByDemonFooter = "Made By Demon"
    override val noBrowserToastFmt = "Не найден браузер для открытия %s"

    override val yourCountryNothingFmt = "ВАША СТРАНА // %s"
    override val yourCountryMaterialFmt = "Страна и регион (%s)"
    override val politicalLensNothing = "ПОЛИТИЧЕСКАЯ ОПТИКА"
    override val politicalLensMaterial = "Политический спектр и партии"
    override val modePartiesNothing = "ПАРТИИ"
    override val modePartiesMaterial = "Партии"
    override val modeSpectrumNothing = "СПЕКТР"
    override val modeSpectrumMaterial = "Спектр"
    override val modeNonPartisanNothing = "НЕЙТРАЛЬНО"
    override val modeNonPartisanMaterial = "Внепартийный"
    override val countryPartiesPromptFmt = "Выберите партии (%s), сохраняя баланс фактов:"
    override val nonPartisanInfo = "Приоритет нейтральным агентствам (ООН, Reuters, AP, ВОЗ, NOAA, ESRF)."
    override val allSidesNothing = "ВЗГЛЯД СО ВСЕХ СТОРОН"
    override val allSidesMaterial = "Показывать все стороны"
    override val allSidesDesc = "Показывает проверенные контраргументы разных позиций для объективной картины."
    override val newsCategoriesNothingFmt = "РУБРИКИ (%d АКТИВНО)"
    override val newsCategoriesMaterialFmt = "Ваши рубрики (выбрано: %d)"
    override val selectAllNothing = "[ВЫБРАТЬ ВСЕ]"
    override val selectAllMaterial = "Выбрать все"
    override val clearNothing = "[СБРОСИТЬ]"
    override val clearMaterial = "Очистить"
    override val chooseGenresNothing = "[ВЫБРАТЬ ТЕМЫ НОВОСТЕЙ]"
    override val chooseGenresMaterial = "Выбрать рубрики"
    override val genresActiveFmt = "Активно тем: %d (Спорт, Технологии, Авто, ИИ, Климат и др.)."
    override val genresInfoNote = "Включает Спорт, Технологии, Авто, ИИ, Игры и кино, Мировую политику, Здоровье и Климат."
    override val pickerTitleNothing = "ВЫБЕРИТЕ РУБРИКИ НОВОСТЕЙ"
    override val pickerTitleMaterial = "Выбор рубрик"
    override val pickerSubtitleFmt = "Выбрано: %d • Мгновенно обновляет Мою ленту и фильтры"
    override val applyCategoriesNothing = "ПРИМЕНИТЬ"
    override val doneMaterial = "Готово"
    override val textSizeNothing = "РАЗМЕР ШРИФТА // ДОСТУПНОСТЬ"
    override val textSizeMaterial = "Размер текста (100% – 150%)"
    override val textSizeDesc = "Увеличивает заголовки, кнопки, статьи и меню по всему приложению до 150%."
    override val scale100 = "100% (Обычный)"
    override val scale125 = "125% (Крупный)"
    override val scale150 = "150% (Макс)"
    override val scalePreviewNothingFmt = "ПРЕДПРОСМОТР %d%%"
    override val scalePreviewMaterialFmt = "Предпросмотр (%d%%)"
    override val scalePreviewTitle = "Пример проверенного заголовка"
    override val scalePreviewBody = "Комфортное чтение заголовков, цитат и навигации без напряжения глаз."
    override val resetButtonNothing = "[СБРОС]"
    override val resetButtonMaterial = "Сбросить"
    override val bgAllowedNothing = "ФОНОВАЯ РАБОТА // РАЗРЕШЕНА"
    override val bgAllowedMaterial = "Безлимитная фоновая синхронизация"
    override val bgAllowNothing = "РАЗРЕШИТЬ РАБОТУ В ФОНЕ"
    override val bgAllowMaterial = "Разрешить фоновое обновление (рекомендуется)"
    override val bgAllowedDesc = "Оптимизация батареи отключена для мгновенной доставки важных сводок."
    override val bgAllowDesc = "Не даёт режиму сна Android останавливать проверку срочных новостей."
    override val okBadge = "ОК"
    override val allowBgNothing = "РАЗРЕШИТЬ"
    override val allowMaterial = "Разрешить"
    override val notifGrantedSync = "Разрешение на уведомления выдано"
    override val notifAllowSync = "Включить уведомления для фоновой ленты"
    override val notifSyncDesc = "Необходимо на Android 13+ для фоновых срочных оповещений."
    override val allowCapsNothing = "РАЗРЕШИТЬ"
    override val workmgrNothing = "АВТОСИНХРОНИЗАЦИЯ WORKMANAGER (15М)"
    override val workmgrMaterial = "Фоновая синхронизация (раз в 15 мин)"
    override val workmgrDesc = "Экономичная автоматическая проверка фактов каждые 15 минут."
    override val liveSvcNothing = "ЖИВОЙ ФОНОВЫЙ МОНИТОР (МГНОВЕННО)"
    override val liveSvcMaterial = "Постоянное уведомление мониторинга"
    override val liveSvcDesc = "Держит лёгкий сервис для максимально быстрых экстренных сводок."

    override val zeroTelemetryNothing = "МАРИН // НОЛЬ СБОРА ДАННЫХ"
    override val zeroTelemetryMaterial = "Гарантия нулевого сбора данных"
    override val privacyQuote = "«Всё остаётся только на ТВОЁМ телефоне — без аккаунтов, трекеров, аналитики и слежки!»"
    override val privacyBody = "NewsThing напрямую загружает сводки из открытых агентств и RSS. Закладки, страна и настройки никогда не покидают устройство."
    override val deviceAlertsGrantedNothing = "УВЕДОМЛЕНИЯ // ВКЛЮЧЕНЫ"
    override val deviceAlertsGrantedMaterial = "Уведомления устройства активны"
    override val deviceAlertsAllowNothing = "РАЗРЕШИТЬ УВЕДОМЛЕНИЯ"
    override val deviceAlertsAllowMaterial = "Включить срочные оповещения"
    override val deviceAlertsGrantedDesc = "Системные каналы уведомлений Android настроены и активны."
    override val deviceAlertsAllowDesc = "Требуется на Android 13+ для доставки оповещений на экран блокировки."
    override val testNothing = "[ТЕСТ]"
    override val testMaterial = "Проверить"
    override val notifOverlayNothing = "РАЗРЕШЕНИЕ НА ОПОВЕЩЕНИЯ"
    override val notifOverlayMaterial = "Будьте в курсе безопасно"
    override val marinAlertsNothing = "МАРИН // СРОЧНЫЕ ОПОВЕЩЕНИЯ"
    override val marinAlertsMaterial = "Включить реальные оповещения о фактах"
    override val marinAlertsPitch = "Разрешите уведомления, чтобы NewsThing сразу предупреждал о землетрясениях 7.0+, сводках из Газы и тревогах ВОЗ — без всякой слежки!"
    override val notNowNothing = "[НЕ СЕЙЧАС]"
    override val notNowMaterial = "Не сейчас"
    override val allowNotifsNothing = "РАЗРЕШИТЬ УВЕДОМЛЕНИЯ"
    override val allowNotifsMaterial = "Разрешить"
    override val hallOfFameNothing = "УЧАСТНИКИ NEWSTHING // ЗАЛ СЛАВЫ"
    override val hallOfFameMaterial = "Участники NewsThing"
    override val marinShoutoutNothing = "МАРИН // ОСОБАЯ БЛАГОДАРНОСТЬ"
    override val marinShoutoutMaterial = "Особый привет от Марин"
    override val marinShoutoutSub = "Официально подарил приложению имя «NewsThing» на Reddit."
    override val profileNothing = "[ПРОФИЛЬ]"
    override val redditLinkMaterial = "Открыть Reddit"

    override val setupStepNothingFmt = "НАСТРОЙКА // ШАГ %1\$d ИЗ %2\$d"
    override val setupStepMaterialFmt = "Настройка NewsThing • Шаг %1\$d из %2\$d"
    override val skipNothing = "[ПРОПУСТИТЬ]"
    override val skipMaterial = "Пропустить"
    override val upgradeSyncNothing = "ОБНОВЛЕНИЕ // ПРЕЖНИЕ НАСТРОЙКИ И СОХРАНЁННЫЕ СТАТЬИ СОХРАНЕНЫ"
    override val marinGuideNothing = "МАРИН КИТАГАВА // ГИД"
    override val marinGuideMaterial = "Марин Китагава • Гид"
    override val marinNameNothing = "МАРИН"
    override val marinNameMaterial = "Марин"
    override val backCapsNothing = "<- НАЗАД"
    override val backMaterial = "Назад"
    override val nextButtonsNothing = listOf(
        "ДАЛЕЕ: ДИЗАЙН ->",
        "ДАЛЕЕ: КАНАЛЫ ->",
        "ДАЛЕЕ: ОПОВЕЩЕНИЯ ->",
        "ДАЛЕЕ: ПРИВАТНОСТЬ ->",
        "ДАЛЕЕ: ФАКТЧЕКИНГ ->",
        "ДАЛЕЕ: МОЯ ЛЕНТА ->",
        "ДАЛЕЕ: РУБРИКИ ->",
        "ДАЛЕЕ: ФОНОВАЯ РАБОТА ->",
        "ИТОГИ НАСТРОЙКИ ->",
        "ЗАПУСТИТЬ // ЛЕНТУ"
    )
    override val nextButtonsMaterial = listOf(
        "Далее: Оформление ->",
        "Далее: Источники ->",
        "Далее: Оповещения ->",
        "Далее: Приватность ->",
        "Далее: Проверка фактов ->",
        "Далее: Моя лента ->",
        "Далее: Рубрики ->",
        "Далее: Фон ->",
        "Проверить и запустить ->",
        "Запустить ленту новостей"
    )
    override val tutorialDialogues = listOf(
        "Привееет~! Добро пожаловать в NewsThing!! 💕 Смотри, я держу карточку языков специально для тебя~! Первым делом — NewsThing уже сам автоматически подстроился под язык твоего телефона по умолчанию! Маджи удобно, правда?! ✨\n\nНо вдруг хочется читать всё на арабском, упрощённом или традиционном китайском, английском, французском, русском или испанском? Выбора море! Просто нажми нужный язык прямо здесь на карточке, и бац — всё приложение, все мои подсказки, уведомления и встроенные статьи переключатся мгновенно! Настоящая магия! 🪄\n\nВыбирай как тебе удобнее и погналиии! 🏃‍♀️💨",
        "Отлично, язык выбран — теперь выбери внешний вид своих новостей! Nothing OS — это суперстильный OLED-монохром со шрифтом Space Mono: смелый, чёткий минимализм! А Material You такой милый, с живыми формами и динамичными цветами Google — словно идеальная палетка для нового косплея! Нажми на любую карточку ниже и посмотри преображение вживую!",
        "И дело не только во внешке — контента тут тоже тонна! Мы собрали более 100 проверенных международных каналов: от CNN и BBC до Al Jazeera, DW, Reuters и NHK — весь мир прямо на экране! И самое классное: нажми звёздочку на любимом канале, и он навсегда закрепится в самом начале ленты. VIP-режим!",
        "И главное — ты точно не пропустишь по-настоящему важные мировые события! Включи уведомления о крупных природных катастрофах — землетрясениях и цунами, это очень важно! Ещё можно получать проверенные гуманитарные сводки из Газы и Палестины… сердце сжимается за бедных малышей. И тревоги ВОЗ! Надёжная система безопасности всегда под рукой.",
        "Честно по секрету: приватность здесь на 100% настоящая! Никаких аккаунтов, никаких куки-трекеров, никакой аналитики и серверов, подглядывающих, что ты читаешь! Всё — от закреплённых каналов до сохранённых статей — остаётся только на твоём устройстве. Чисто и без лишней драмы!",
        "Знаешь, что раздражает больше всего? Противоречивые заголовки! Совсем непонятно, кому верить! Поэтому в NewsThing каждая сводка подтверждается минимум 3 независимыми мировыми источниками — прямо как команда верных друзей, перепроверяющих факты! А если цифры расходятся, отличия подсвечиваются ярким Signal Red! Супер спокойно, правда?!",
        "Ого, зацени эту фишку! Внизу под милой иконкой короны живёт твоя личная VIP-лента «Моя лента»! Выбирай свою страну, нужные политические партии — или целый спектр, или вообще беспартийный режим! А с включённой опцией «Все стороны» ты всегда увидишь проверенные контраргументы. Дальше выберем твои любимые рубрики!",
        "Вжууух! Зацени образ королевы гонок! Сейчас будет самое весёлое — выбор тем, от которых невозможно оторваться! Обожаешь быстрые тачки, Формулу-1 и электрокары как я?! Или хочешь новости про ИИ, робототехнику и игры?! А ещё мировой спорт, климат, космос и экономика! Выбирай любимые темы или жми «Выбрать все»! Поехали!",
        "Слушай внимательно! NewsThing умеет подгружать проверенные новости и срочные тревоги даже в фоне, пока ты не смотришь в экран! Просто нажми «Разрешить» внизу для исключения батареи и уведомлений — проще простого! А автосинхронизацией WorkManager и живым монитором ты управляешь сам на 100% локально.",
        "Готово, всё настроено идеально! И вот что просил передать разработчик-одиночка: «Это приложение написал ОДИН человек, и я обещаю постоянно его обновлять — просто напишите, что не так, и я всё исправлю!» Серьёзно, один человек?! Огромный респект за такой труд! Я буду приглядывать за всем в журнале обновлений, и заглядывайте на GitHub! Нажимай «Запустить» и вперёд!"
    )
    override val chooseLanguageNothing = "ВЫБЕРИТЕ ЯЗЫК НА КАРТОЧКЕ // АВТО ИЛИ ВРУЧНУЮ"
    override val chooseLanguageMaterial = "Выберите язык"
    override val languageDetectedChipFmt = "Авто (%s)"
    override val chooseEngineHeader = "ВЫБЕРИТЕ ВИЗУАЛЬНЫЙ ДВИЖОК:"
    override val nothingCardTutorialDesc = "Чистый чёрный OLED, точечный Space Mono, рамки 1px и импульсы Signal Red."
    override val materialCardTutorialDesc = "Цвета обоев системы, волнистые фигуры и выразительная типографика Playfair."
    override val activeCheckCaps = "АКТИВНО ✓"
    override val selectCaps = "ВЫБРАТЬ"
    override val globalBroadcastersHeader = "ОТМЕТЬТЕ ЗВЕЗДОЙ ЛЮБИМЫЕ КАНАЛЫ:"
    override val pinnedCountFmt = "ЗАКРЕПЛЕНО: %d"
    override val breakingChannelsHeader = "НАСТРОЙТЕ КАНАЛЫ СРОЧНЫХ ОПОВЕЩЕНИЙ:"
    override val privacyStepHeaderNothing = "НОЛЬ СЛЕЖКИ // ЛОКАЛЬНОЕ ХРАНИЛИЩЕ"
    override val privacyStepHeaderMaterial = "100% приватность на устройстве"
    override val privacyStepBullets = "• Без аккаунтов, входов и облачных профилей\n• Без рекламных SDK, аналитики и телеметрии\n• Сохранённые статьи, страна/политика и фильтры хранятся только локально"
    override val triSourceHeader = "КАЖДАЯ СВОДКА ТРЕБУЕТ ≥ 3 ИСТОЧНИКОВ"
    override val triSourceConsensus = "98.6% КОНСЕНСУС"
    override val triSourceBullets = "• Прямая сверка официальных отчётов (ООН, ВОЗ, МККК, ESA, BIS)\n• Удаление эмоциональных оценок ради 0% предвзятости\n• Спорные цифры изолируются в красных блоках Signal Red"
    override val summaryLanguageLabel = "Язык"
    override val summaryEngineLabel = "Движок"
    override val summaryCountryLensLabel = "Страна и оптика"
    override val summaryTopicsPinnedLabel = "Темы и каналы"
    override val summaryTextSizeLabel = "Размер текста"
    override val summaryBgAlertsLabel = "Фон и оповещения"
    override val summaryTopicsFmt = "Тем: %1\$d • Каналов: %2\$d"
    override val summaryOutletsFmt = "Закреплено каналов: %d"
    override val summaryAlertsFmt = "Категорий: %1\$d • %2\$s"
    override val summaryBgLive = "Живой сервис ВКЛ"
    override val summaryBgWorkmgr = "Автосинхр. ВКЛ"
    override val summaryBgManual = "Вручную"
    override val summaryGithubNothing = "ОБНОВЛЕНИЯ GITHUB И ИСХОДНЫЙ КОД"
    override val summaryGithubMaterial = "Обновления GitHub и список изменений"

    override val allPartiesBadge = "ВСЕ ПАРТИИ"
    override val partiesCountFmt = "ПАРТИЙ: %d"
    override val allSidesBadge = "ВСЕ СТОРОНЫ"
    override val nonPartisanBadge = "НЕЙТРАЛЬНО"
    override val partyMatchBadge = "СОВПАДЕНИЕ ПАРТИИ"
    override val pinnedBadge = "ЗАКРЕПЛЕНО"
    override val globalWireBadge = "МИРОВАЯ ЛЕНТА"
    override val deskBadgeFmt = "БЮРО %s"

    override val channelDisastersName = "Природные катастрофы за рубежом"
    override val channelDisastersDesc = "Землетрясения, цунами, извержения вулканов и циклоны."
    override val channelHumanitarianName = "Гуманитарные кризисы и Газа"
    override val channelHumanitarianDesc = "Сводки UN OCHA, БАПОР и МККК."
    override val channelHealthName = "Чрезвычайные ситуации ВОЗ"
    override val channelHealthDesc = "Оповещения Всемирной организации здравоохранения."
    override val channelWireName = "Проверенные мировые сводки"
    override val channelWireDesc = "Наука, климат и экономика с проверкой по 3 источникам."
    override val liveAlertsActiveTitle = "NewsThing // Срочные оповещения активны"
    override val liveAlertsActiveText = "Включены сводки по 3 источникам. Без отслеживания данных."
    override val liveAlertsActiveBig = "Уведомления о землетрясениях, цунами, гуманитарных отчётах и тревогах ВОЗ активны. Все настройки остаются на устройстве."
    override val contestedClaimNotifTag = " [Отмечено расхождение]"
    override val notifConsensusFmt = " (консенсус %1\$d%% по %2\$d проверенным источникам)"
    override val notifSubFmt = "ФАКТЫ %1\$d%% • %2\$d ИСТОЧН."
    override val liveSyncChannelName = "Фоновый монитор ленты"
    override val liveSyncChannelDesc = "Необязательный лёгкий сервис для быстрой доставки проверенных сводок."
    override val liveSyncTitle = "Монитор NewsThing активен"
    override val liveSyncStatus = "Проверка международных агентств и сводок о катастрофах."
    override val repoSyncLiveStatus = "ОНЛАЙН // МИРОВЫЕ КАНАЛЫ ПРОВЕРЕНЫ"
    override val repoSyncBaselineStatus = "СИНХРОНИЗИРОВАНО // БАЗОВАЯ ЛЕНТА ПРОВЕРЕНА"
    override val repoSyncOfflineStatus = "ОФЛАЙН-КЭШ // СВОДКИ ПРОВЕРЕНЫ"
    override val repoJustNow = "ТОЛЬКО ЧТО"

    override val briefingTitle = "Ежедневная сводка дня"
    override val dailyBriefingBtn = "Сводка"
    override val summaryHeaderLocal = "Локальный разбор на устройстве"
    override val sourcesLabelShort = "источн."
    override val qaGroundedPrefix = "По данным статьи и аудита:"
    override val briefingOnDeviceBadge = "100% локально • Без слежки"
    override val briefingCloudBadge = "Gemini Cloud ИИ • Опция"
    override val briefingTopVerified = "Главные проверенные факты"
    override val briefingKeyNumbers = "Ключевые цифры и метрики"
    override val briefingContestedRadar = "Радар спорных заявлений"
    override val briefingListenBtn = "Слушать сводку"
    override val aiSummaryBtn = "Суть статьи и вопросы"
    override val aiAskStoryBtn = "Спросить"
    override val aiAskPlaceholder = "Спросите про цифры, источники или хронологию..."
    override val aiAskSend = "Отправить"
    override val aiPrivacyLocalNote = "Работает полностью офлайн на вашем телефоне без трекинга."
    override val aiPrivacyCloudNote = "Стриминг через опциональный Gemini Cloud ИИ (можно отключить в Настройках)."
    override val aiQuickPrompts = listOf("Ключевые цифры?", "Кто подтвердил?", "Есть расхождения?")

    override val listenModeLabel = "Аудиорежим"
    override val listenToFeed = "Слушать"
    override val listenPlay = "Пуск"
    override val listenPause = "Пауза"
    override val listenNext = "Дальше"
    override val listenPrevious = "Назад"
    override val listenStop = "Стоп"
    override val listenParagraphFmt = "Абз. %1\$d/%2\$d"
    override val listenQueueFmt = "Новость %1\$d/%2\$d"
    override val listenNotifChannelName = "Озвучивание новостей (TTS)"
    override val ttsSpeedSettingsTitle = "Скорость аудиорежима"
    override val ttsSpeedSettingsDesc = "Настройте скорость синтеза речи по умолчанию для статей и сводок."

    override val manageSourcesBtn = "Источники"
    override val customRssTitle = "Свои RSS-ленты и скрытые СМИ"
    override val customRssNameHint = "Название СМИ (напр. Наука)"
    override val customRssUrlHint = "Ссылка RSS или Atom (https://...)"
    override val customRssAddBtn = "Проверить и добавить"
    override val customRssTesting = "Проверка RSS..."
    override val customRssAddedFmt = "Проверено и добавлено: %s"
    override val customRssInvalidError = "Некорректная или недоступная ссылка RSS/Atom."
    override val mutedSourcesTitle = "Скрыть отдельные агентства"
    override val muteSourceLabel = "Скрыть источник"
    override val unmuteSourceLabel = "Показать источник"

    override val cloudAiSettingsTitle = "Опциональный Gemini Cloud ИИ"
    override val cloudAiSettingsDesc = "Офлайн-анализ на устройстве включён всегда по умолчанию. Включите Gemini Cloud ИИ для потоковых сводок и ответов на вопросы."
    override val cloudAiToggleLabel = "Использовать Gemini Cloud ИИ"

    override val readingStatsTitle = "Статистика чтения"
    override val statsStreakDaysFmt = "Серия %d д."
    override val statsArticlesReadFmt = "%d прочит."
    override val statsMinutesFmt = "%d мин"
    override val statsListenedFmt = "%d просл."

    override val folderAll = "Все"
    override val folderGeneral = "Общее"
    override val folderSaveTo = "Папка"
    override val folderNewHint = "Имя новой папки..."
    override val savedTabStories = "Статьи"
    override val savedTabQuotes = "Цитаты"
    override val saveQuoteBtn = "Цитата"
    override val quoteSavedMsg = "Цитата сохранена!"
    override val quoteNoteHint = "Необязательная заметка..."
    override val noQuotesYet = "Сохранённых цитат пока нет. Откройте статью и нажмите «Цитата», чтобы сохранить фрагмент."

    override val widgetTopStoryTag = "ПРОВЕРЕНО"
    override val widgetBriefingShortcut = "Сводка"
    override val widgetListenShortcut = "Слушать"
    override val widgetNoSavedHint = "Нажмите для перехода к проверенным новостям"

    override val marinMoodTitle = "МАРИН // НАСТРОЙ И СЕКРЕТЫ"
    override val marinMoodSwitchHint = "Нажмите на Марин, чтобы сменить образ"
    override val marinMoodLabels = mapOf(
        "BRIEFING" to ("Ведущая сводки" to "Всё готово! Нажимайте «Сводка», когда нужен чистый пересказ дня за 30 секунд."),
        "STREAK" to ("Серия чтения" to "Ваша серия чтения сегодня на высоте — продолжайте собирать факты!"),
        "LISTEN" to ("Аудио в дороге" to "Надевайте наушники — аудиорежим сам прочитает ленту вслух!"),
        "DETECTIVE" to ("Детектив фактов" to "Если два агентства дают разные цифры, я сразу подсвечиваю это на карточке!"),
        "NIGHT_OWL" to ("Ночная смена" to "Ноль трекеров, ноль куки и аккаунтов — даже ночью ваши новости только ваши.")
    )
    override val marinTriviaBtn = "Открыть Секрет #2: Факты о движке"
    override val marinTriviaTitle = "Кодовое имя Марин • Секрет #2"
    override val marinTriviaSubtitle = "Двойной движок и ноль слежки"
    override val marinTriviaBody = "\"Секрет #2 открыт! NewsThing не просит аккаунт и готовит вашу Сводку дня прямо на телефоне по умолчанию, мгновенно переключаясь между точками Nothing OS и фигурами Material You!\""
    override val marinTriviaBullets = listOf(
        "Двойная тема: единое состояние — сонарные волны Nothing OS против частиц Material You.",
        "Приватность по умолчанию: всё остаётся на устройстве, пока вы сами не включите Gemini Cloud ИИ.",
        "Звук и кластеры: нативные RSS-каналы на вашем языке и автоматическое объединение совпадений."
    )
    override val marinTriviaClose = "Закрыть"

    override val categoryNames = mapOf(
        "ALL WIRES" to "Все сводки",
        "SPORTS" to "Спорт",
        "TECH" to "Технологии",
        "CARS" to "Авто",
        "AI" to "ИИ",
        "ECONOMY" to "Экономика",
        "ENTERTAINMENT" to "Развлечения",
        "HEALTH" to "Здоровье",
        "CLIMATE" to "Климат",
        "PALESTINE & GAZA" to "Палестина и Газа",
        "GLOBAL" to "Мир",
        "TECH & SCIENCE" to "Наука и техника",
        "NATURAL DISASTERS" to "Катастрофы"
    )
    override val topicLabels = mapOf(
        "SPORTS" to ("Спорт" to "СПОРТ"),
        "TECH_SCIENCE" to ("Технологии и гаджеты" to "ТЕХНО"),
        "CARS_MOBILITY" to ("Авто и электромобили" to "АВТО"),
        "AI_ROBOTICS" to ("ИИ и робототехника" to "ИИ"),
        "ECONOMY_FINANCE" to ("Экономика и рынки" to "ЭКОНОМИКА"),
        "ECONOMY_MARKETS" to ("Экономика и рынки" to "ЭКОНОМИКА"),
        "GAMING_MEDIA" to ("Игры и развлечения" to "МЕДИА"),
        "CULTURE_SPACE" to ("Космос и наука" to "КОСМОС"),
        "HEALTH_MEDICINE" to ("Медицина и здоровье" to "ЗДОРОВЬЕ"),
        "CLIMATE_DISASTERS" to ("Климат и катастрофы" to "КЛИМАТ"),
        "WORLD_POLITICS" to ("Мировая политика" to "ПОЛИТИКА"),
        "NATIONAL_POLICY" to ("Внутренняя политика" to "ЗАКОНЫ"),
        "HUMANITARIAN" to ("Гуманитарный кризис" to "ПОМОЩЬ")
    )
    override val countryNames = mapOf(
        "US" to "США",
        "UK" to "Великобритания",
        "CA" to "Канада",
        "DE" to "Германия",
        "FR" to "Франция",
        "IN" to "Индия",
        "JP" to "Япония",
        "AU" to "Австралия",
        "PS" to "Палестина",
        "BR" to "Бразилия",
        "KR" to "Южная Корея",
        "GLOBAL" to "Весь мир / Любая страна",
        "United States" to "США",
        "Australia" to "Австралия",
        "Pan-African" to "Панафриканский",
        "India" to "Индия",
        "Qatar" to "Катар",
        "UAE/Saudi" to "ОАЭ / Саудовская Аравия",
        "UAE" to "ОАЭ",
        "South Korea" to "Южная Корея",
        "Franco-German" to "Франция и Германия",
        "United Kingdom" to "Великобритания",
        "Brazil" to "Бразилия",
        "Poland/Belarus" to "Польша / Беларусь",
        "Canada" to "Канада",
        "China" to "Китай",
        "Singapore" to "Сингапур",
        "Germany" to "Германия",
        "European Union" to "Евросоюз",
        "South Africa" to "ЮАР",
        "France" to "Франция",
        "Israel" to "Израиль",
        "Japan" to "Япония",
        "Iran" to "Иран",
        "United Kingdom / Global" to "Великобритания / Мир",
        "Russia" to "Россия",
        "Taiwan" to "Тайвань",
        "Pan-Latin" to "Латинская Америка",
        "Spain" to "Испания",
        "Turkey" to "Турция",
        "United Nations" to "ООН"
    )
    override val regionNames = mapOf(
        "ALL OUTLETS" to "Все агентства",
        "GLOBAL" to "Весь мир",
        "AMERICAS" to "Америка",
        "EUROPE" to "Европа",
        "MIDDLE EAST" to "Ближний Восток",
        "ASIA-PACIFIC" to "Азия и Тихий океан",
        "SOUTH ASIA" to "Южная Азия",
        "AFRICA" to "Африка",
        "NA" to "С.Ам.",
        "EU" to "Евр.",
        "AS" to "Азия",
        "OC" to "Ок.",
        "ME" to "Б.Вост.",
        "SA" to "Ю.Ам.",
        "ALL" to "ВСЕ"
    )
    override val spectrumLabels = mapOf(
        "Left" to ("Левые" to "ЛЕВЫЕ"),
        "Center-Left" to ("Левоцентристы" to "ЛЕВО-Ц."),
        "Center" to ("Центр" to "ЦЕНТР"),
        "Center-Right" to ("Правоцентристы" to "ПРАВО-Ц."),
        "Right" to ("Правые" to "ПРАВЫЕ")
    )
    override val partyNames = mapOf(
        "Democratic Party" to "Демократическая партия",
        "Republican Party" to "Республиканская партия",
        "Libertarian Party" to "Либертарианская партия",
        "Green Party" to "Партия зелёных",
        "Independent" to "Независимые",
        "Labour Party" to "Лейбористская партия",
        "Conservative Party" to "Консервативная партия",
        "Liberal Democrats" to "Либерал-демократы",
        "Reform UK" to "Reform UK",
        "SNP" to "Шотландская нац. партия",
        "Liberal Party" to "Либеральная партия",
        "NDP" to "Новая демократическая партия",
        "Bloc Québécois" to "Квебекский блок",
        "SPD" to "СДПГ",
        "CDU/CSU" to "ХДС/ХСС",
        "Bündnis 90/Die Grünen" to "Союз 90 / Зелёные",
        "FDP" to "СвДП",
        "Die Linke" to "Левая партия",
        "Renaissance" to "Ренессанс",
        "Nouveau Front Populaire" to "Новый народный фронт",
        "Les Républicains" to "Республиканцы",
        "EELV Greens" to "Зелёные (Франция)",
        "BJP" to "БДП",
        "Indian National Congress" to "Индийский нац. конгресс",
        "AAP" to "Партия простого человека",
        "Regional Alliances" to "Региональные альянсы",
        "LDP" to "ЛДПЯ",
        "Constitutional Democratic Party" to "Конст.-демократическая партия",
        "Komeito" to "Комэйто",
        "Nippon Ishin" to "Ниппон Исин",
        "Australian Labor" to "Лейбористская партия Австралии",
        "Liberal-National Coalition" to "Либерально-нац. коалиция",
        "Australian Greens" to "Австралийские зелёные",
        "Teal Independents" to "Независимые «Teal»",
        "Fatah" to "ФАТХ",
        "PLO Civic Coalition" to "Гражданская коалиция",
        "Independent Civic Voices" to "Независимые гражданские голоса",
        "Humanitarian Desk" to "Гуманитарный стол",
        "Workers' Party (PT)" to "Партия трудящихся (PT)",
        "Liberal Party (PL)" to "Либеральная партия (PL)",
        "MDB" to "МДБ",
        "PSOL" to "Партия социализма и свободы",
        "People Power Party" to "Сила народа",
        "Rebuilding Korea" to "Обновление Кореи",
        "Progressive / Labour" to "Прогрессивные / Лейбористы",
        "Moderate / Centrist" to "Умеренные / Центристы",
        "Conservative / Market" to "Консерваторы / Рынок",
        "Green & Climate" to "Зелёные и климат",
        "Civic Independent" to "Независимые"
    )
    override val broadcasterLangNames = mapOf(
        "English" to "Английский",
        "French" to "Французский",
        "Hindi" to "Хинди",
        "Arabic" to "Арабский",
        "French/German" to "Франц. / Немецкий",
        "Portuguese" to "Португальский",
        "Belarusian" to "Белорусский",
        "Korean/English" to "Корейский / Англ.",
        "Spanish" to "Испанский",
        "German" to "Немецкий",
        "Korean" to "Корейский"
    )
    override val imageTypeLabels = mapOf(
        "DESALINATION" to "СТАНЦИЯ ОПРЕСНЕНИЯ И ОЧИСТКИ ВОДЫ",
        "MEDICAL" to "КОРИДОР МЕДИЦИНСКОЙ ЭВАКУАЦИИ ДЕТЕЙ",
        "BAKERY" to "ГУМАНИТАРНАЯ ПЕКАРНЯ БАПОР",
        "INFRASTRUCTURE" to "ВОССТАНОВЛЕННАЯ ЛЭП 22 КВ",
        "MARITIME" to "МЕЖДУНАРОДНЫЙ СУД ООН — МОРСКОЙ РЕЕСТР",
        "CLIMATE" to "ТИХООКЕАНСКИЕ ДАТЧИКИ ЦУНАМИ DART-4",
        "ENERGY" to "СИНХРОТРОННАЯ ТОМОГРАФИЯ 34 КЭВ",
        "FINANCE" to "РАСЧЁТНЫЙ УЗЕЛ BIS PROJECT AGORÁ",
        "SPORTS" to "МЕЖДУНАРОДНАЯ СПОРТИВНАЯ ТЕЛЕМЕТРИЯ",
        "CARS" to "ТЕСТЫ ТВЕРДОТЕЛЬНЫХ БАТАРЕЙ АВТО",
        "AI" to "БЕНЧМАРК ЛОКАЛЬНОГО ИИ НА УСТРОЙСТВЕ",
        "MEDIA" to "АРХИВ АНИМАЦИИ И ВИДЕОИГР",
        "DEFAULT" to "ПРОВЕРЕННАЯ ФАКТИЧЕСКАЯ СВОДКА"
    )
    override val releaseLog = listOf(
        AppReleaseNote(
            version = CURRENT_RELEASE_VERSION,
            title = "Логотип с сердцем, 6 языков, кластеры RSS, аудиорежим, сводка дня, папки и виджет",
            summary = "Логотип с чёрно-розовым сердцем, 7 языковых вариантов и автоперевод, нативные RSS-ленты с объединением сюжетов и своими/скрытыми источниками, полные статьи в приложении с сохранением прогресса, аудиорежим TTS, локальная сводка дня и вопросы по тексту (+ опция Gemini Cloud), папки/цитаты/статистика, двойной виджет, масштаб текста до 150% и настроения Марин.",
            isCurrent = true,
            oldHighlights = listOf(
                "Истоки (Nothing News v1.0.0): Чёрно-белая лента в стиле Nothing OS с тройной проверкой фактов.",
                "Прежние ограничения (v1.0.0 -> v2.1.0): NewsThing работал только на английском без кластеризации, озвучивания, виджета и папок; статьи открывались во внешнем браузере, текст в светлой теме Nothing OS мог скрываться, а шрифт не масштабировался."
            ),
            newHighlights = listOf(
                "6 языков (7 вариантов) + автоопределение по устройству: арабский RTL, китайский упр./трад., английский, французский, русский и испанский без остатков английского.",
                "Нативные RSS, объединение сюжетов и свои каналы: автоматический подбор совпадений между СМИ для честного аудита, добавление своих RSS, скрытие источников и разбор JSON-LD.",
                "Аудиорежим без рук (Android TTS): чтение по абзацам, непрерывная очередь или озвучка Сводки дня со скоростью 0.85x–1.5x, мини-плеером и уведомлением.",
                "Локальная Сводка дня и вопросы по статье (+ Gemini Cloud по желанию): 100% офлайн-анализ без слежки по умолчанию и тумблер Gemini ИИ в Настройках.",
                "Папки, цитаты, статистика и двойной виджет: раскладывайте статьи по папкам, сохраняйте цитаты с заметками, отслеживайте серии и добавляйте виджет Nothing OS / Material You.",
                "Карточка языка Марин (шаг 1), сонарная физика и без скролла: волны сонара, мягкое отталкивание фигур, Настроения Марин + Секрет #2 и тиби-арт в журнале.",
                "Логотип с чёрно-розовым сердцем: обновлённая иконка, значок в шапке и оформление репозитория.",
                "Полные статьи и обновления внутри приложения: абзацы, фото и проверенные факты открываются прямо в читалке с сохранением прогресса чтения.",
                "Живые индикаторы и интерактивный фон: пульсирующие красные точки в Nothing OS и 9 плавных фигур Material You с реакцией на нажатие.",
                "Чёткость светлой темы и текст до 150%: исправлена контрастность кнопок, добавлен ползунок 150%, волнистые/точечные шкалы чтения и переключатель вибрации."
            )
        ),
        AppReleaseNote(
            version = "v2.1.0",
            title = "Переход от Nothing News к NewsThing",
            summary = "Зал славы участников, реальные системные уведомления Android и гарантия приватности Марин.",
            isCurrent = false
        ),
        AppReleaseNote(
            version = "v1.0.0",
            title = "Первый выпуск Nothing News",
            summary = "Протокол 3 источников, радар расхождений Signal Red и офлайн-библиотека."
        )
    )
}
