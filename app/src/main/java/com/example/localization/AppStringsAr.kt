package com.example.localization

import com.example.ui.components.AppReleaseNote
import com.example.ui.components.CURRENT_RELEASE_VERSION

val AR_STRINGS: AppText = object : AppText {
    override val navFeed = "الأخبار"
    override val navSaved = "المحفوظات"
    override val navSettings = "الإعدادات"
    override val navSavedCountFmt = "المحفوظات (%d)"
    override val feedHeaderNothing = "NewsThing // البث المباشر"
    override val feedHeaderMaterial = "أخبار NewsThing"
    override val updatingWirePrefix = "جارٍ التحديث"
    override val updatingStories = "جارٍ تحديث الأخبار..."
    override val liveFullNothingFmt = "مباشر %s • قراءة كاملة"
    override val liveFullMaterial = "بث مباشر • المقالات الكاملة بالداخل"
    override val outletsSyncInFmt = "مزامنة المصادر // خلال %s"
    override val outletsCheckInFmt = "فحص المصادر خلال %s"
    override val syncNowNothing = "[مزامنة الآن]"
    override val syncNowMaterial = "مزامنة الآن"
    override val tutorialButtonDesc = "الدليل التفاعلي والإعداد"
    override val searchFeedsDesc = "البحث في الأخبار"
    override val savedArchiveDesc = "الأرشيف المحفوظ دون إنترنت"
    override val appSettingsDesc = "إعدادات التطبيق وتبديل النظام البصري"
    override val searchWiresNothing = "ابحث في الأخبار، المصادر، الوسوم..."
    override val searchWiresMaterial = "ابحث عن القصص أو القنوات أو الحقائق..."
    override val clearSearchDesc = "مسح البحث"
    override val closeDesc = "إغلاق"
    override val backDesc = "رجوع"

    override val globalOutletsNothing = "القنوات العالمية (أ-ي) • انقر للتثبيت أو التصفية"
    override val globalOutletsMaterial = "القنوات العالمية (انقر للتصفية • نجمة للتثبيت)"
    override val viewAzNothing = "[عرض أ-ي]"
    override val viewAzMaterial = "عرض الكل أ-ي"
    override val allChannelsLabel = "جميع القنوات"
    override val allBadgeShort = "الكل"
    override val azDirNothing = "دليل القنوات العالمية (أ-ي)"
    override val azDirMaterial = "أكثر من 100 قناة عالمية (أ-ي)"
    override val verifiedChannelsFmt = "%d قناة عالمية موثقة"
    override val searchChannelsNothing = "ابحث عن قناة (CNN، BBC، الجزيرة، DW...)"
    override val searchChannelsMaterial = "ابحث عن القنوات أو الدول..."
    override val combinedGlobalNothing = "البث العالمي الموحد (كل القنوات)"
    override val combinedGlobalMaterial = "البث العالمي الموحد (جميع القنوات)"
    override val combinedGlobalDesc = "يشمل رويترز، أسوشيتد برس، CNN، BBC، الجزيرة، NHK وDW"
    override val activeTag = "نشط"
    override val selectedTag = "محدد"

    override val categoriesBtnNothingFmt = "التصنيفات (%d)"
    override val categoriesBtnMaterialFmt = "تصنيفاتي (%d)"
    override val chooseCategoriesDesc = "اختر تصنيفات الأخبار لقسم أخباري"
    override val myFeedLensNothingFmt = "أخباري // %1\$s • %2\$s%3\$s"
    override val myFeedLensMaterialFmt = "أخباري • %1\$s • %2\$s%3\$s"
    override val myFeedSubFmt = "%d تصنيفات نشطة • ترتيب ذكي بالأولوية"
    override val worldWireNothing = "الأخبار العالمية // كل القنوات وتدقيق الحقائق"
    override val worldWireMaterial = "العالم • البث الدولي الشامل"
    override val worldWireDesc = "كافة التقارير الدولية الموثقة عبر جميع الوكالات ووجهات النظر"
    override val editNothing = "[تعديل]"
    override val editMaterial = "تخصيص"
    override val palestineTitleNothing = "تغطية إنسانية // فلسطين وغزة"
    override val palestineTitleMaterial = "فلسطين وغزة • تقارير ميدانية موثقة"
    override val palestineDesc = "تقارير إنسانية وطبية وبنية تحتية مدققة من 3 مصادر (أوتشا، الصحة العالمية، الصليب الأحمر)."
    override val filteredNothingFmt = "تصفية // %s"
    override val filteredMaterialFmt = "التصفية: %s"
    override val outletTagPrefix = "القناة:"
    override val resetNothing = "[إعادة ضبط]"
    override val resetMaterial = "إعادة ضبط"
    override val dispatchesCountNothingFmt = "مدقق بـ 3 مصادر // %d تقارير"
    override val dispatchesCountMaterialFmt = "%d تقارير موثقة"
    override val recheckNothing = "[إعادة فحص]"
    override val reverifyMaterial = "إعادة تحقق"
    override val refreshDesc = "تحديث الأخبار"
    override val noReportsNothing = "لا توجد تقارير مطابقة للتصفية"
    override val noReportsMaterial = "لا توجد تقارير موثقة مطابقة"
    override val noReportsHint = "جرّب إعادة ضبط القناة أو التصنيف، أو انتقل إلى تبويب العالم."
    override val resetAllNothing = "[إعادة ضبط كل الفلاتر]"
    override val selectDispatchNothing = "اختر تقريراً موثقاً من اليمين لتدقيق المصادر"
    override val selectDispatchMaterial = "اختر مقالاً موثقاً لعرض المصادر والحقائق"

    override val contestedBadgeNothing = "مختلف عليه"
    override val contestedBadgeMaterial = "ادعاء متنازع عليه"
    override val fullInApp = "كامل داخل التطبيق"
    override val inAppReady = "جاهز داخل التطبيق"
    override val fullStoryReady = "القصة الكاملة جاهزة بالداخل"
    override val inAppReader = "قارئ داخل التطبيق"
    override val updatingStory = "جارٍ تحديث القصة الكاملة..."
    override val loadingFullStory = "جارٍ تحميل النص الكامل..."
    override val updatedViaSync = "تم التحديث عبر مزامنة الأخبار"
    override val updatedJustNow = "تم التحديث للتو"
    override val checkedAtFmt = "فُحص %s"
    override val liveWireCurrentFmt = "محدّث %s"
    override val updatedAtFmt = "حُدّث %s"
    override val cachedInApp = "النص الكامل محفوظ داخل التطبيق"
    override val fullReportCaptionFmt = "%s // تقرير موثق كامل"
    override val readMinutesNothingFmt = "%d د قراءة"
    override val readMinutesShortFmt = "%d د"
    override val readProgressPrefix = "القراءة"
    override val readingProgressLabel = "تقدم القراءة"
    override val savedReadingProgressPrefix = "تقدم القراءة المحفوظ"
    override val factPercentFmt = "دقة %d%%"
    override val sourcesCountFmt = "%d مصادر"
    override val zeroBiasTag = "0% تحيز"
    override val wirePhotoNothing = "صورة خبرية // موثقة بـ 3 مصادر"
    override val wirePhotoMaterial = "صورة موثقة"
    override val readingPaneNothing = "وضع القراءة // %s"
    override val verifiedWireMaterial = "خبر موثق"
    override val readerTextSizeDescFmt = "حجم نص القارئ: %s"
    override val scaleCompactLabel = "مدمج"
    override val scaleStandardLabel = "قياسي"
    override val scaleLargeLabel = "كبير"
    override val scaleMediumLabel = "متوسط"
    override val scaleExtraLargeLabel = "كبير جداً"
    override val shareTitle = "مشاركة التقرير الموثق"
    override val shareFooter = "مدقق عبر بروتوكول المصادر الثلاثة في NewsThing."
    override val savedDesc = "محفوظ"
    override val saveOfflineDesc = "حفظ للقراءة دون إنترنت"
    override val chronologicalNothing = "ملخص الحقائق الموثقة:"
    override val chronologicalMaterial = "الحقائق الموثقة الرئيسية:"
    override val sourceAuditNothing = "سجل التدقيق المستقل عبر 3 مصادر"
    override val sourceAuditMaterial = "سجل التحقق من 3 مصادر"
    override val sourceAuditDesc = "يُقارن كل خبر مع 3 وكالات رئيسية مستقلة على الأقل دون أي تحيز تحريري."
    override val verifiedSourceDesc = "مصدر موثق"
    override val verifiedTimeFmt = "موثق // %s"
    override val discrepancyNothing = "[تباين مرصود // تدقيق الحقائق]"
    override val discrepancyMaterial = "تباين مرصود في الادعاء"
    override val varianceNothing = "تفاصيل التباين:"
    override val varianceMaterial = "تباين المصادر:"
    override val consensusNothing = "الحقيقة المؤكدة بالإجماع:"
    override val consensusMaterial = "الحقيقة المؤكدة:"

    override val savedTitleNothing = "الأرشيف المحلي // الأخبار المحفوظة"
    override val savedTitleMaterial = "المكتبة المحفوظة"
    override val savedCountNothingFmt = "%d تقارير محفوظة محلياً"
    override val savedCountMaterialFmt = "%d مقالات متاحة دون إنترنت"
    override val clearAllNothing = "[مسح الكل]"
    override val clearAllMaterial = "مسح الكل"
    override val offlineActiveNothing = "الحفظ دون إنترنت نشط"
    override val offlineActiveMaterial = "القراءة دون إنترنت مفعّلة"
    override val offlineActiveDesc = "تبقى المقالات والنصوص الكاملة والصور وتدقيق المصادر متاحة دون اتصال بالإنترنت."
    override val savedSearchNothing = "ابحث في المحفوظات والمصادر..."
    override val savedSearchMaterial = "ابحث في المكتبة المحفوظة..."
    override val offlineEmptyNothing = "الأرشيف المحلي فارغ"
    override val offlineEmptyMaterial = "لا توجد قصص محفوظة بعد"
    override val offlineEmptyHint = "اضغط على أيقونة الحفظ في أي خبر بالواجهة لحفظه لقراءته دون إنترنت."
    override val browseWiresNothing = "تصفح الأخبار المباشرة"
    override val browseWiresMaterial = "تصفح الأخبار العالمية"
    override val noSavedMatchNothing = "لا توجد مقالات محفوظة مطابقة"
    override val noSavedMatchMaterial = "لا توجد قصص محفوظة مطابقة"
    override val clearSearchNothing = "[مسح البحث]"
    override val clearSearchMaterial = "مسح البحث"
    override val clearDialogNothing = "مسح الأرشيف المحلي بالكامل؟"
    override val clearDialogMaterial = "مسح جميع المقالات المحفوظة؟"
    override val clearDialogBodyFmt = "سيؤدي هذا إلى إزالة جميع التقارير المحفوظة (%d) من جهازك. لا يمكن التراجع عن هذا الإجراء."
    override val clearConfirmNothing = "مسح الكل"
    override val cancelNothing = "إلغاء"
    override val cancelMaterial = "إلغاء"
    override val removeOfflineDesc = "إزالة من التخزين المحلي"

    override val ptrChecking = "جارٍ فحص الأخبار المباشرة..."
    override val ptrPull = "اسحب للتحقق من الأخبار"

    override val settingsTitleNothing = "إعدادات النظام"
    override val settingsTitleMaterial = "الإعدادات"
    override val languageSectionNothing = "اللغة // تلقائي أو يدوي"
    override val languageSectionMaterial = "لغة التطبيق"
    override val languageAutoTitleNothing = "لغة الجهاز الافتراضية (تلقائي)"
    override val languageAutoTitleMaterial = "لغة الجهاز الافتراضية (تلقائي)"
    override val languageAutoDescFmt = "تم التطابق مع لغة الجهاز: %s"
    override val languageManualNote = "يترجم فوراً جميع الشاشات ونصائح مارين والتنبيهات والقصص المدمجة."
    override val designSystemNothing = "محرك التصميم البصري"
    override val designSystemMaterial = "نظام التصميم"
    override val nothingOsTitle = "Nothing OS (أحادي اللون)"
    override val nothingOsDesc = "تباين صناعي حاد، خطوط نقطية أحادية، حدود 1 بكسل، ولمسات الأحمر الإشاري."
    override val materialYouTitle = "Material You (تعبيري M3)"
    override val materialYouDesc = "ألوان الخلفية التكيفية، أشكال عضوية حية، فيزياء تفاعلية، وتنسيق تحريري أنيق."
    override val activeDesc = "نشط"
    override val darkThemeNothing = "الوضع الداكن OLED"
    override val darkThemeMaterial = "الوضع الداكن"
    override val darkNothingDesc = "أسود OLED نقي (#0D0D0D) لتوفير الطاقة."
    override val lightNothingDesc = "سطح ورقي فاتح (#F4F4F4) بتباين عالٍ."
    override val darkMaterialDesc = "ألوان ليلية داكنة مريحة للعين."
    override val lightMaterialDesc = "أسطح نهارية مشرقة ومتكيفة."
    override val hapticsNothing = "الاهتزاز اللمسي // التفاعل"
    override val hapticsMaterial = "الاهتزاز اللمسي التفاعلي"
    override val hapticsNothingOn = "نقرات ميكانيكية دقيقة للأزرار والأشكال وتموجات النقاط."
    override val hapticsMaterialOn = "نقرات مرنة لطيفة على المفاتيح والبطاقات والأشكال العائمة."
    override val hapticsMuted = "تم كتم الاهتزازات اللمسية في جميع أنحاء التطبيق."
    override val myFeedCardNothing = "تخصيص أخباري // تبويب التاج"
    override val myFeedCardMaterial = "تخصيص موجز أخباري"
    override val wizardNothing = "[المعالج]"
    override val wizardMaterial = "معالج الإعداد"
    override val notifCardNothing = "إشعارات الدفع // التفضيلات"
    override val notifCardMaterial = "تنبيهات الأخبار العاجلة"
    override val notifCardDesc = "تنبيهات دون أي تتبع تُصفّى محلياً بالكامل على جهازك:"
    override val notifNaturalTitle = "الكوارث الطبيعية في الخارج"
    override val notifNaturalDesc = "زلازل +7.0، موجات تسونامي وأعاصير"
    override val notifHumanitarianTitle = "أخبار أزمة فلسطين وغزة"
    override val notifHumanitarianDesc = "تقارير موثقة من أوتشا والأونروا والصليب الأحمر"
    override val notifHealthTitle = "تنبيهات الصحة العالمية WHO"
    override val notifHealthDesc = "بيانات الأوبئة والطوارئ الصحية الموثقة"
    override val notifScienceTitle = "بيانات العلوم والمناخ العالمية"
    override val notifScienceDesc = "بيانات الفيزياء والمناخ والبيئة الموثقة"
    override val notifEconomyTitle = "الاقتصاد العالمي والبنوك المركزية"
    override val notifEconomyDesc = "التسويات النقدية وتقارير الأسواق الموثقة"
    override val bgEngineNothing = "محرك الخلفية والأذونات"
    override val bgEngineMaterial = "التحديثات في الخلفية والمزامنة"
    override val factProtocolNothing = "بروتوكول التدقيق من 3 مصادر"
    override val factProtocolMaterial = "بروتوكول التحقق الثلاثي"
    override val factProtocolBody = "1. إلزامية المصادر الثلاثة: لا يُنشر أي تقرير دون تأكيد مستقل من ثلاث مؤسسات موثقة على الأقل (مثل UN OCHA، WHO، ICRC، AP، Reuters، ESA، BIS).\n\n2. رصد التباينات: عند تضارب الأرقام أو الشائعات، تُبرز الادعاءات باللون الأحمر الإشاري مع توضيح الإجماع المؤكد.\n\n3. شفافية سجل المصادر: يعرض كل مقال مقتطفات مباشرة ومستوى الموثوقية وتوقيت النشر.\n\n4. حياد لغوي تام: إزالة الصفات التحريرية تلقائياً لضمان تغطية واقعية 100%."
    override val tutorialCardNothing = "الدليل التفاعلي المتحرك"
    override val tutorialCardMaterial = "دليل التطبيق والرسوم المتحركة"
    override val tutorialCardDesc = "استعرض منتقي اللغات، بروتوكول المصادر الثلاثة، تنبيهات التباين، ولغة تصميم Nothing OS."
    override val replayNothing = "[إعادة التشغيل]"
    override val playMaterial = "تشغيل"
    override val latestBadgeFmt = "الأحدث %s"
    override val currentBadge = "الحالي"
    override val whatsOldNothing = "ما كان قديماً // حقبة Nothing News"
    override val whatsOldMaterial = "ما كان قديماً (حقبة Nothing News)"
    override val whatsNewNothing = "الجديد كلياً // تطور NewsThing"
    override val whatsNewMaterial = "ما أُضيف حديثاً (تطور NewsThing)"
    override val marinUpdateWatchNothing = "مارين // مراقبة التحديثات"
    override val marinUpdateWatchMaterial = "مراقبة مارين للتحديثات"
    override val marinUpdateWatchNote = "\"يا إلهي، أحب هذه التحديثات الجديدة للغاية لأنني رغم أنني يابانية، أستطيع الآن التحدث عن أي لغة أريدها حرفياً—مدهش جداً، أليس كذلك؟! ✨ همسة… معلومة طريفة: كان لـ NewsThing اسم رمزي سري لأنمي أثناء تطويره—جرّب النقر على عنوان التطبيق بالأعلى إذا أردت معرفة سبب وجودي هنا~\""
    override val kernelVersionNothingFmt = "NewsThing // النواة %s"
    override val kernelVersionMaterialFmt = "NewsThing %s"
    override val buildLine = "إصدار 2026.11 // محرك المصادر الثلاثة نشط"
    override val madeByDemonBadge = "MADE BY DEMON"
    override val madeByDemonFooter = "Made By Demon"
    override val noBrowserToastFmt = "لم يتم العثور على متصفح لفتح %s"

    override val yourCountryNothingFmt = "بلدك // %s"
    override val yourCountryMaterialFmt = "البلد والمنطقة (%s)"
    override val politicalLensNothing = "وضع العدسة السياسية"
    override val politicalLensMaterial = "الطيف السياسي ومطابقة الأحزاب"
    override val modePartiesNothing = "الأحزاب"
    override val modePartiesMaterial = "الأحزاب"
    override val modeSpectrumNothing = "الطيف"
    override val modeSpectrumMaterial = "الطيف"
    override val modeNonPartisanNothing = "محايد"
    override val modeNonPartisanMaterial = "غير حزبي"
    override val countryPartiesPromptFmt = "اختر تيارات %s للمتابعة (مع الحفاظ على توازن الحقائق):"
    override val nonPartisanInfo = "إعطاء الأولوية للوكالات المستقلة المحايدة (الأمم المتحدة، رويترز، AP، الصحة العالمية، NOAA، ESRF)."
    override val allSidesNothing = "وجهات النظر المقابلة"
    override val allSidesMaterial = "إظهار جميع وجهات النظر"
    override val allSidesDesc = "يعرض وجهات نظر موثقة متقابلة لتبقى مطلعاً عبر كل الأطياف."
    override val newsCategoriesNothingFmt = "تصنيفات الأخبار (%d نشط)"
    override val newsCategoriesMaterialFmt = "تصنيفات أخبارك (%d محدد)"
    override val selectAllNothing = "[تحديد الكل]"
    override val selectAllMaterial = "تحديد الكل"
    override val clearNothing = "[مسح]"
    override val clearMaterial = "مسح"
    override val chooseGenresNothing = "[اختر أنواع الأخبار]"
    override val chooseGenresMaterial = "اختر التصنيفات"
    override val genresActiveFmt = "%d تصنيفات نشطة (الرياضة، التقنية، السيارات، الذكاء الاصطناعي، المناخ والمزيد)."
    override val genresInfoNote = "يشمل الرياضة، التقنية، السيارات، الذكاء الاصطناعي، الألعاب، السياسة العالمية، الصحة والمناخ."
    override val pickerTitleNothing = "اختر تصنيفات الأخبار"
    override val pickerTitleMaterial = "اختر تصنيفات الأخبار"
    override val pickerSubtitleFmt = "%d محدد • يحدّث قسم أخباري وشريط الفلاتر فوراً"
    override val applyCategoriesNothing = "تطبيق التصنيفات"
    override val doneMaterial = "تم"
    override val textSizeNothing = "حجم نص التطبيق // سهولة القراءة"
    override val textSizeMaterial = "حجم نص التطبيق (100% – 150%)"
    override val textSizeDesc = "اضبط كل عنوان وزر وقائمة عبر التطبيق حتى 150%."
    override val scale100 = "100% (افتراضي)"
    override val scale125 = "125% (كبير)"
    override val scale150 = "150% (أقصى حد)"
    override val scalePreviewNothingFmt = "معاينة بنسبة %d%%"
    override val scalePreviewMaterialFmt = "معاينة حية (%d%%)"
    override val scalePreviewTitle = "معاينة العنوان الموثق"
    override val scalePreviewBody = "اقرأ العناوين واستشهادات المصادر وأزرار التنقل بوضوح تام دون إجهاد."
    override val resetButtonNothing = "[إعادة ضبط]"
    override val resetButtonMaterial = "إعادة ضبط"
    override val bgAllowedNothing = "العمل في الخلفية // مسموح"
    override val bgAllowedMaterial = "المزامنة غير المقيدة في الخلفية مفعّلة"
    override val bgAllowNothing = "السماح بالعمل في الخلفية"
    override val bgAllowMaterial = "السماح بالتحديث في الخلفية (موصى به)"
    override val bgAllowedDesc = "تم استثناء التطبيق من توفير البطارية لوصول الأخبار العاجلة في وقتها."
    override val bgAllowDesc = "يمنع وضع السكون في أندرويد من إيقاف فحص الأخبار العاجلة."
    override val okBadge = "موافق"
    override val allowBgNothing = "سماح"
    override val allowMaterial = "سماح"
    override val notifGrantedSync = "تم منح إذن تنبيهات الإشعارات"
    override val notifAllowSync = "فعّل الإشعارات لتنبيهات الخلفية"
    override val notifSyncDesc = "مطلوب في أندرويد 13+ للمزامنة المباشرة المستمرة والتنبيهات العاجلة."
    override val allowCapsNothing = "سماح"
    override val workmgrNothing = "مزامنة تلقائية WorkManager (15 د)"
    override val workmgrMaterial = "مزامنة دورية كل 15 دقيقة"
    override val workmgrDesc = "تحقق تلقائي موفر للبطارية في الخلفية كل 15 دقيقة."
    override val liveSvcNothing = "خدمة المراقبة المباشرة (فورية)"
    override val liveSvcMaterial = "إشعار خدمة المراقبة المباشرة"
    override val liveSvcDesc = "يشغّل مراقباً منخفض الطاقة في الواجهة لأسرع وصول للتنبيهات العاجلة."

    override val zeroTelemetryNothing = "مارين // صفر جمع بيانات"
    override val zeroTelemetryMaterial = "وعد انعدام جمع البيانات"
    override val privacyQuote = "\"كل شيء يبقى على هاتفك أنت — بلا حسابات، بلا متتبعات، بلا تحليلات، وبلا أي تطفل!\""
    override val privacyBody = "يجلب NewsThing الأخبار الموثقة مباشرة من الوكالات العامة وخلاصات RSS. مفضلاتك وبلدك ومحفوظاتك لا تغادر جهازك أبداً."
    override val deviceAlertsGrantedNothing = "إشعارات الجهاز // مفعّلة"
    override val deviceAlertsGrantedMaterial = "إشعارات الجهاز نشطة"
    override val deviceAlertsAllowNothing = "السماح بإشعارات الجهاز"
    override val deviceAlertsAllowMaterial = "تفعيل تنبيهات الأخبار العاجلة"
    override val deviceAlertsGrantedDesc = "قنوات إشعارات أندرويد الحقيقية نشطة لاختياراتك."
    override val deviceAlertsAllowDesc = "مطلوب في أندرويد 13+ لوصول التنبيهات العاجلة إلى شاشة القفل."
    override val testNothing = "[اختبار]"
    override val testMaterial = "إرسال تجربة"
    override val notifOverlayNothing = "إذن تنبيهات النظام"
    override val notifOverlayMaterial = "ابقَ مطلعاً بأمان"
    override val marinAlertsNothing = "مارين // تنبيهات عاجلة مباشرة"
    override val marinAlertsMaterial = "تفعيل تنبيهات الحقائق الفورية"
    override val marinAlertsPitch = "اسمح بإشعارات الجهاز الحقيقية ليُنبّهك NewsThing فوراً عند حدوث زلازل بقوة +7.0 أو تقارير غزة الإنسانية أو تنبيهات الصحة العالمية — دون أي تتبع!"
    override val notNowNothing = "[ليس الآن]"
    override val notNowMaterial = "ليس الآن"
    override val allowNotifsNothing = "السماح بالإشعارات"
    override val allowNotifsMaterial = "السماح بالتنبيهات"
    override val hallOfFameNothing = "مساهمو NewsThing // لوحة الشرف"
    override val hallOfFameMaterial = "مساهمو NewsThing"
    override val marinShoutoutNothing = "مارين // تحية خاصة"
    override val marinShoutoutMaterial = "تحية مارين الخاصة"
    override val marinShoutoutSub = "أطلق الاسم الرسمي \"NewsThing\" على التطبيق في Reddit."
    override val profileNothing = "[الملف]"
    override val redditLinkMaterial = "فتح Reddit"

    override val setupStepNothingFmt = "الإعداد // الخطوة %1\$d من %2\$d"
    override val setupStepMaterialFmt = "إعداد NewsThing • الخطوة %1\$d من %2\$d"
    override val skipNothing = "[تخطي]"
    override val skipMaterial = "تخطي"
    override val upgradeSyncNothing = "مزامنة الترقية // تم حفظ إعداداتك القديمة وأخبارك المحفوظة"
    override val marinGuideNothing = "مارين كيتاغاوا // الدليل"
    override val marinGuideMaterial = "مارين كيتاغاوا • الدليل"
    override val marinNameNothing = "مارين"
    override val marinNameMaterial = "مارين"
    override val backCapsNothing = "<- رجوع"
    override val backMaterial = "رجوع"
    override val nextButtonsNothing = listOf(
        "التالي: التصميم ->",
        "التالي: القنوات ->",
        "التالي: التنبيهات ->",
        "التالي: الخصوصية ->",
        "التالي: تدقيق الحقائق ->",
        "التالي: أخباري ->",
        "التالي: التصنيفات ->",
        "التالي: الخلفية ->",
        "مراجعة الملخص ->",
        "تشغيل // إطلاق البث"
    )
    override val nextButtonsMaterial = listOf(
        "التالي: محرك التصميم ->",
        "التالي: القنوات ->",
        "التالي: موضوعات التنبيه ->",
        "التالي: الخصوصية التامة ->",
        "التالي: تدقيق الحقائق ->",
        "التالي: أخباري ->",
        "التالي: تصنيفات الأخبار ->",
        "التالي: الخلفية ->",
        "المراجعة والإطلاق ->",
        "إطلاق البث المباشر"
    )
    override val tutorialDialogues = listOf(
        "هلووو~! أهلاً بك في NewsThing!! 💕 شوف شوف، أنا رافعة بطاقة اللغة مخصوص عشانك~! أول حاجة مهمة: التطبيق طابق لغة جهازك الافتراضية لوحده تلقائياً! ماجي مريح، صح؟! ✨\n\nبس لو حابب تقرأ كل حاجة بالعربية، أو الصينية المبسطة أو التقليدية، أو الإنجليزية، أو الفرنسية، أو الروسية، أو الإسبانية بدالها؟ عندك خيارات كثيرة تجنن! بس اضغط على اللغة اللي تفضلها هنا في البطاقة، وبوم — التطبيق كله، كل نصائحي، التنبيهات، والقصص المدمجة تتحول فوراً! سحر حقيقي! 🪄\n\nاختر اللي يناسبك ويلا نبدأ! 🏃‍♀️💨",
        "خلاص ثبّتنا اللغة — يلا نختار شكل الأخبار اللي يعجبك! نمط Nothing OS يعطيك فخامة أحادية اللون مع شاشات OLED وخطوط نقطية حادة، إحساس عصري وبسيط رهيب! أما Material You فكيوت جداً بأشكاله العضوية وألوان جوجل الديناميكية — كأنك تختار باليت ألوان مثالي لكوسبلاي جديد! جرّب اضغط على أي بطاقة تحت وشوف التحول الفوري قدامك!",
        "وبص كمان، الموضوع مو بس شكل — المحتوى ضخم جداً! بنفهرس أكثر من 100 قناة دولية موثقة من CNN وBBC والجزيرة وDW ورويترز وNHK — كأن العالم كله في جيبك! وأحلى ميزة: اضغط النجمة على أي قناة تحبها وبوم — قنواتك المفضلة تبقى دايماً في مقدمة الشريط! معاملة VIP حقيقية!",
        "وعشان ما يفوتك أي حدث مهم عالمياً، تقدر تفعل تنبيهات الكوارث الطبيعية في الخارج مثل الزلازل وتسونامي! وكمان تقدر تتابع تقارير الأزمة الإنسانية في غزة وفلسطين الموثقة... يا قلبي عليهم أتمنى أقدر أساعدهم، الموضوع يوجع القلب والله! وتقدر كمان تفعل تنبيهات الصحة العالمية WHO! شبكة أمان حقيقية تخليك دايماً بالصورة بأمان وموثوقية.",
        "كلام جدي ثانية وحدة — الخصوصية هنا حقيقية 100%! يعني صفر حسابات، صفر ملفات تتبع، صفر تحليلات، وصفر خوادم تتجسس على قراءاتك! كل شيء من قنواتك المثبتة وقصصك المحفوظة لإعداداتك يبقى محلي بالكامل على جهازك. نظيف تماماً وبدون أي وجع رأس!",
        "وبصراحة أكثر حاجة تقهر هي العناوين المتناقضة، صح؟ الواحد يحتار يصدق مين! عشان كذا NewsThing يشترط على الأقل 3 مصادر عالمية مستقلة لكل خبر — كأن عندك فريق كامل من الأصدقاء الموثوقين يراجعون الحقيقة معاك! وإذا اختلفت الأرقام أو الادعاءات، يبرزون الفارق في صندوق أحمر إشاري واضح عشان تشوف التناقض فوراً! مطمئن جداً، صح؟!",
        "واااو شوف هذه الميزة الخطيرة! عندك قسم أخباري الخاص بك تحت أيقونة التاج اللطيفة تحت! بس اختار بلدك والأحزاب أو التيارات السياسية اللي تهمك — أو الطيف الواسع أو حتى الوضع المحايد بالكامل! والأروع إنك تقدر تترك وضع كل الآراء شغال عشان تشوف وجهات النظر المقابلة بموضوعية. الخطوة الجاية نختار تصنيفاتك المفضلة!",
        "فرووووم! شوف ستايل ملكة السباقات! دحين وصلنا لأمتع جزء — اختيار أنواع الأخبار اللي تعشقها! تحب السيارات السريعة والفورمولا 1 والسيارات الكهربائية مثلي؟! أو تبغى آخر تطورات الذكاء الاصطناعي والروبوتات والألعاب؟! عندنا كمان الرياضة العالمية والمناخ والفضاء والاقتصاد! اختار التصنيفات اللي تحبها أو اضغط تحديد الكل لو تبغى كل الحماس! جاهزين؟ انطلاااق!",
        "اسمع اسمع! ترى NewsThing يقدر يتابع يجيب لك الأخبار الموثقة والتنبيهات العاجلة حتى وأنت ما تفتح التطبيق! يشتغل في الخلفية كمان! بس اضغط 'سماح' تحت لاستثناء البطارية والإشعارات — سهل مرة! وتقدر تتحكم في المزامنة التلقائية عبر WorkManager أو خدمة المراقبة المباشرة بأي وقت. تحكم 100% على جهازك وبلا أي تطفل!",
        "وكذا كل شيء جاهز ومضبوط! بس اسمع — المطور المستقل اللي صنع التطبيق طلب مني أوصلك هذه الرسالة: 'تمت برمجة هذا التطبيق بواسطة شخص واحد فقط، وأعدكم إني رح أستمر في تحديثه، فبس قولوا لي إيش المشكلة وأنا أصلحها!' بجد شخص واحد بس؟! كل الاحترام للتعب هذا! وأكيد أنا بكون هناك في سجل التحديثات أراقب معكم! ولا تنسوا تشيكوا التحديثات على مستودع GitHub! يلا اضغط تشغيل عشان نبدأ!"
    )
    override val chooseLanguageNothing = "اختر اللغة من البطاقة // تلقائي أو يدوي"
    override val chooseLanguageMaterial = "اختر لغتك المفضلة"
    override val languageDetectedChipFmt = "تلقائي (%s)"
    override val chooseEngineHeader = "اختر المحرك البصري:"
    override val nothingCardTutorialDesc = "أسود OLED نقي، خط Space Mono النقطي، حدود 1 بكسل، ولمسات الأحمر الإشاري."
    override val materialCardTutorialDesc = "ألوان الخلفية التكيفية، منحنيات عضوية، وعناوين تحريرية حيوية."
    override val activeCheckCaps = "نشط ✓"
    override val selectCaps = "اختيار"
    override val globalBroadcastersHeader = "انقر لتمييز القنوات العالمية بالنجمة:"
    override val pinnedCountFmt = "%d مثبتة"
    override val breakingChannelsHeader = "فعّل قنوات التنبيهات العاجلة:"
    override val privacyStepHeaderNothing = "صفر تتبع // خزنة محلية"
    override val privacyStepHeaderMaterial = "خصوصية 100% على جهازك"
    override val privacyStepBullets = "• صفر حسابات أو تسجيل دخول أو ملفات سحابية\n• صفر إعلانات أو حزم تحليلات أو تتبع\n• القصص المحفوظة وتفضيلاتك تبقى محلياً على جهازك فقط"
    override val triSourceHeader = "كل تقرير يتطلب 3 مصادر أو أكثر"
    override val triSourceConsensus = "98.6% إجماع"
    override val triSourceBullets = "• تدقيق الوثائق الرسمية (UN، WHO، ICRC، ESA، BIS) مباشرة\n• إزالة الصفات التحريرية لضمان حياد 0% تحيز\n• عزل التضاربات والأرقام الخلافية داخل صناديق الأحمر الإشاري"
    override val summaryLanguageLabel = "اللغة"
    override val summaryEngineLabel = "المحرك"
    override val summaryCountryLensLabel = "البلد والعدسة"
    override val summaryTopicsPinnedLabel = "التصنيفات والمثبتة"
    override val summaryTextSizeLabel = "حجم النص"
    override val summaryBgAlertsLabel = "تحديثات الخلفية"
    override val summaryTopicsFmt = "%1\$d تصنيفات • %2\$d قنوات"
    override val summaryOutletsFmt = "%d قنوات مثبتة"
    override val summaryAlertsFmt = "%1\$d تصنيفات • %2\$s"
    override val summaryBgLive = "الخدمة المباشرة مفعّلة"
    override val summaryBgWorkmgr = "مزامنة تلقائية مفعّلة"
    override val summaryBgManual = "تحديث يدوي"
    override val summaryGithubNothing = "تحديثات GitHub ومستودع الكود"
    override val summaryGithubMaterial = "تحديثات GitHub وسجل التغييرات"

    override val allPartiesBadge = "كل الأحزاب"
    override val partiesCountFmt = "%d أحزاب"
    override val allSidesBadge = "كل الآراء"
    override val nonPartisanBadge = "محايد"
    override val partyMatchBadge = "تطابق حزبي"
    override val pinnedBadge = "مثبت"
    override val globalWireBadge = "خبر عالمي"
    override val deskBadgeFmt = "مكتب %s"

    override val channelDisastersName = "الكوارث الطبيعية في الخارج"
    override val channelDisastersDesc = "الزلازل وموجات تسونامي والبراكين والأعاصير."
    override val channelHumanitarianName = "الأزمات الإنسانية وغزة"
    override val channelHumanitarianDesc = "تقارير أوتشا والأونروا والصليب الأحمر الموثقة."
    override val channelHealthName = "طوارئ الصحة العالمية WHO"
    override val channelHealthDesc = "تفشي الأمراض وتنبيهات منظمة الصحة العالمية."
    override val channelWireName = "تنبيهات الأخبار العالمية الموثقة"
    override val channelWireDesc = "تقارير العلوم والمناخ والاقتصاد المدققة بـ 3 مصادر."
    override val liveAlertsActiveTitle = "NewsThing // التنبيهات المباشرة نشطة"
    override val liveAlertsActiveText = "تنبيهات الأخبار الموثقة من 3 مصادر مفعّلة دون أي تتبع."
    override val liveAlertsActiveBig = "إشعارات الجهاز مفعّلة للزلازل وتسونامي والتقارير الإنسانية وتنبيهات WHO. تبقى كافة التفضيلات على جهازك 100%."
    override val contestedClaimNotifTag = " [مرصود تباين في الادعاء]"
    override val notifConsensusFmt = " (%1\$d%% إجماع عبر %2\$d مصادر موثقة)"
    override val notifSubFmt = "%1\$d%% دقة • %2\$d مصادر"
    override val liveSyncChannelName = "مراقب الأخبار المباشر في الخلفية"
    override val liveSyncChannelDesc = "خدمة منخفضة الطاقة اختيارية للوصول السريع للأخبار العاجلة الموثقة."
    override val liveSyncTitle = "مراقب NewsThing المباشر نشط"
    override val liveSyncStatus = "جارٍ تدقيق القنوات الدولية الموثقة وتقارير الكوارث."
    override val repoSyncLiveStatus = "تزامن مباشر // تم تدقيق القنوات العالمية"
    override val repoSyncBaselineStatus = "متزامن // تم التحقق من البث الأساسي"
    override val repoSyncOfflineStatus = "ذاكرة دون إنترنت // البث موثق"
    override val repoJustNow = "الآن"

    override val briefingTitle = "الموجز اليومي الموثق"
    override val dailyBriefingBtn = "الموجز"
    override val summaryHeaderLocal = "ملخص محلي على الجهاز"
    override val sourcesLabelShort = "مصادر"
    override val qaGroundedPrefix = "مستند إلى المقال وتدقيق المصادر:"
    override val briefingOnDeviceBadge = "100% على الجهاز • بدون تتبع"
    override val briefingCloudBadge = "Gemini Cloud AI • اختياري"
    override val briefingTopVerified = "أبرز العناوين الموثقة"
    override val briefingKeyNumbers = "أرقام وبيانات رئيسية"
    override val briefingContestedRadar = "رادار التباين والادعاءات"
    override val briefingListenBtn = "الاستماع للموجز"
    override val aiSummaryBtn = "ملخص القصة والأسئلة"
    override val aiAskStoryBtn = "اسأل"
    override val aiAskPlaceholder = "اسأل عن الأرقام أو المصادر أو التسلسل..."
    override val aiAskSend = "إرسال السؤال"
    override val aiPrivacyLocalNote = "يعمل محلياً 100% بدون إنترنت وبدون أي تتبع."
    override val aiPrivacyCloudNote = "بث اختياري عبر Gemini Cloud AI (يمكن تغييره من الإعدادات)."
    override val aiQuickPrompts = listOf("ما الأرقام الرئيسية؟", "من أكد الخبر؟", "هل هناك تباينات؟")

    override val listenModeLabel = "وضع الاستماع"
    override val listenToFeed = "استماع"
    override val listenPlay = "تشغيل"
    override val listenPause = "إيقاف مؤقت"
    override val listenNext = "التالي"
    override val listenPrevious = "السابق"
    override val listenStop = "إيقاف"
    override val listenParagraphFmt = "فقرة %1\$d/%2\$d"
    override val listenQueueFmt = "خبر %1\$d/%2\$d"
    override val listenNotifChannelName = "وضع الاستماع الصوتي"
    override val ttsSpeedSettingsTitle = "سرعة القراءة الصوتية"
    override val ttsSpeedSettingsDesc = "اضبط سرعة تحويل النص إلى كلام للمقالات والموجز اليومي."

    override val manageSourcesBtn = "المصادر"
    override val customRssTitle = "خلاصات RSS المخصصة والمصادر المكتومة"
    override val customRssNameHint = "اسم القناة (مثل: أخبار العلوم)"
    override val customRssUrlHint = "رابط RSS أو Atom (https://...)"
    override val customRssAddBtn = "فحص وإضافة الخلاصة"
    override val customRssTesting = "جارٍ التحقق من RSS..."
    override val customRssAddedFmt = "تم التحقق والإضافة: %s"
    override val customRssInvalidError = "رابط RSS/Atom غير صالح أو تعذر الوصول إليه."
    override val mutedSourcesTitle = "كتم قنوات محددة"
    override val muteSourceLabel = "كتم المصدر"
    override val unmuteSourceLabel = "إلغاء كتم المصدر"

    override val cloudAiSettingsTitle = "Gemini Cloud AI اختياري"
    override val cloudAiSettingsDesc = "التحليل المحلي دون اتصال مفعّل دائماً افتراضياً. فعّل Gemini Cloud AI للبث السحابي والإجابات التفاعلية."
    override val cloudAiToggleLabel = "استخدام Gemini Cloud AI (اختياري)"

    override val readingStatsTitle = "إحصائيات القراءة اليومية"
    override val statsStreakDaysFmt = "سلسلة %d ي"
    override val statsArticlesReadFmt = "%d مقروءة"
    override val statsMinutesFmt = "%d د"
    override val statsListenedFmt = "%d مسموعة"

    override val folderAll = "الكل"
    override val folderGeneral = "عام"
    override val folderSaveTo = "المجلد"
    override val folderNewHint = "اسم مجلد جديد..."
    override val savedTabStories = "المقالات"
    override val savedTabQuotes = "الاقتباسات"
    override val saveQuoteBtn = "اقتباس"
    override val quoteSavedMsg = "تم حفظ الاقتباس!"
    override val quoteNoteHint = "ملاحظة اختيارية..."
    override val noQuotesYet = "لا توجد اقتباسات محفوظة بعد. افتح أي خبر واضغط على اقتباس لحفظ فقرة."

    override val widgetTopStoryTag = "الأكثر توثيقاً"
    override val widgetBriefingShortcut = "الموجز"
    override val widgetListenShortcut = "استماع"
    override val widgetNoSavedHint = "اضغط لفتح الأخبار الموثقة"

    override val marinMoodTitle = "مارين // الحالة والأسرار"
    override val marinMoodSwitchHint = "اضغط على مارين لتغيير حالتها"
    override val marinMoodLabels = mapOf(
        "BRIEFING" to ("مذيعة الموجز" to "أهلاً! اضغط على الموجز اليومي في أي وقت لأوضح ملخص في 30 ثانية."),
        "STREAK" to ("سلسلة القراءة" to "سلسلة قراءتك رائعة اليوم — واصل متابعة الحقائق الموثقة!"),
        "LISTEN" to ("الاستماع الصوتي" to "ضع سماعاتك ودع وضع الاستماع يقرأ لك الأخبار تلقائياً!"),
        "DETECTIVE" to ("محققة الحقائق" to "عندما تختلف الأرقام بين مصدرين، أُظهر التباين فوراً على البطاقة!"),
        "NIGHT_OWL" to ("المناوبة الليلية" to "صفر تتبع، صفر ملفات تعريف، صفر حسابات — أخبارك تبقى 100% لك وحدك.")
    )
    override val marinTriviaBtn = "افتح السر #2: أسرار المحرك والاستوديو"
    override val marinTriviaTitle = "الاسم الحركي مارين • السر #2"
    override val marinTriviaSubtitle = "المحرك المزدوج والخصوصية الكاملة"
    override val marinTriviaBody = "\"تم فتح السر #2! يعمل NewsThing بدون أي حسابات ويجهز موجزك اليومي محلياً على هاتفك افتراضياً، مع التبديل الفوري بين نقاط Nothing OS وأشكال Material You.\""
    override val marinTriviaBullets = listOf(
        "مبدّل التصميم: محركان يتشاركان حالة واحدة — موجات السونار في Nothing OS مقابل جزيئات Material You.",
        "الخصوصية أولاً: كل شيء يبقى محلياً ما لم تفعّل Gemini Cloud AI اختيارياً من الإعدادات.",
        "الصوت والتجميع: خلاصات RSS بلغتك وتجميع تلقائي للعناوين المتطابقة عبر المصادر."
    )
    override val marinTriviaClose = "إغلاق"

    override val categoryNames = mapOf(
        "ALL WIRES" to "الكل",
        "SPORTS" to "الرياضة",
        "TECH" to "التقنية",
        "CARS" to "السيارات",
        "AI" to "الذكاء الاصطناعي",
        "ECONOMY" to "الاقتصاد",
        "ENTERTAINMENT" to "الترفيه",
        "HEALTH" to "الصحة",
        "CLIMATE" to "المناخ",
        "PALESTINE & GAZA" to "فلسطين وغزة",
        "GLOBAL" to "عالمي",
        "TECH & SCIENCE" to "التقنية والعلوم",
        "NATURAL DISASTERS" to "كوارث طبيعية"
    )
    override val topicLabels = mapOf(
        "SPORTS" to ("الرياضة" to "الرياضة"),
        "TECH_SCIENCE" to ("التقنية والأجهزة" to "التقنية"),
        "CARS_MOBILITY" to ("السيارات والكهربائية" to "السيارات"),
        "AI_ROBOTICS" to ("الذكاء الاصطناعي والروبوتات" to "الذكاء الاصطناعي"),
        "ECONOMY_FINANCE" to ("الاقتصاد والأسواق" to "الاقتصاد"),
        "ECONOMY_MARKETS" to ("الاقتصاد والأسواق" to "الاقتصاد"),
        "GAMING_MEDIA" to ("الألعاب والترفيه" to "الترفيه"),
        "CULTURE_SPACE" to ("الفضاء والعلوم" to "الفضاء"),
        "HEALTH_MEDICINE" to ("الصحة والطب" to "الصحة"),
        "CLIMATE_DISASTERS" to ("المناخ والكوارث" to "المناخ"),
        "WORLD_POLITICS" to ("السياسة العالمية" to "سياسة"),
        "NATIONAL_POLICY" to ("السياسة المحلية" to "محلي"),
        "HUMANITARIAN" to ("الأزمة الإنسانية" to "إنساني")
    )
    override val countryNames = mapOf(
        "US" to "الولايات المتحدة",
        "UK" to "المملكة المتحدة",
        "CA" to "كندا",
        "DE" to "ألمانيا",
        "FR" to "فرنسا",
        "IN" to "الهند",
        "JP" to "اليابان",
        "AU" to "أستراليا",
        "PS" to "فلسطين",
        "BR" to "البرازيل",
        "KR" to "كوريا الجنوبية",
        "GLOBAL" to "عالمي / أي دولة",
        "United States" to "الولايات المتحدة",
        "Australia" to "أستراليا",
        "Pan-African" to "عموم أفريقيا",
        "India" to "الهند",
        "Qatar" to "قطر",
        "UAE/Saudi" to "الإمارات / السعودية",
        "UAE" to "الإمارات",
        "South Korea" to "كوريا الجنوبية",
        "Franco-German" to "فرنسي ألماني",
        "United Kingdom" to "المملكة المتحدة",
        "Brazil" to "البرازيل",
        "Poland/Belarus" to "بولندا / بيلاروسيا",
        "Canada" to "كندا",
        "China" to "الصين",
        "Singapore" to "سنغافورة",
        "Germany" to "ألمانيا",
        "European Union" to "الاتحاد الأوروبي",
        "South Africa" to "جنوب أفريقيا",
        "France" to "فرنسا",
        "Israel" to "إسرائيل",
        "Japan" to "اليابان",
        "Iran" to "إيران",
        "United Kingdom / Global" to "المملكة المتحدة / عالمي",
        "Russia" to "روسيا",
        "Taiwan" to "تايوان",
        "Pan-Latin" to "أمريكا اللاتينية",
        "Spain" to "إسبانيا",
        "Turkey" to "تركيا",
        "United Nations" to "الأمم المتحدة"
    )
    override val regionNames = mapOf(
        "ALL OUTLETS" to "كل القنوات",
        "GLOBAL" to "عالمي",
        "AMERICAS" to "الأمريكتان",
        "EUROPE" to "أوروبا",
        "MIDDLE EAST" to "الشرق الأوسط",
        "ASIA-PACIFIC" to "آسيا والمحيط الهادئ",
        "SOUTH ASIA" to "جنوب آسيا",
        "AFRICA" to "أفريقيا",
        "NA" to "أمريكا ش",
        "EU" to "أوروبا",
        "AS" to "آسيا",
        "OC" to "أوقيانوسيا",
        "ME" to "ش.أ",
        "SA" to "أمريكا ج",
        "ALL" to "الكل"
    )
    override val spectrumLabels = mapOf(
        "Left" to ("يسار" to "يسار"),
        "Center-Left" to ("يسار الوسط" to "يسار وسط"),
        "Center" to ("الوسط" to "وسط"),
        "Center-Right" to ("يمين الوسط" to "يمين وسط"),
        "Right" to ("يمين" to "يمين")
    )
    override val partyNames = mapOf(
        "Democratic Party" to "الحزب الديمقراطي",
        "Republican Party" to "الحزب الجمهوري",
        "Libertarian Party" to "الحزب الليبرتاري",
        "Green Party" to "حزب الخضر",
        "Independent" to "مستقل",
        "Labour Party" to "حزب العمال",
        "Conservative Party" to "حزب المحافظين",
        "Liberal Democrats" to "الديمقراطيون الليبراليون",
        "Reform UK" to "إصلاح المملكة المتحدة",
        "SNP" to "الحزب الوطني الأسكتلندي",
        "Liberal Party" to "الحزب الليبرالي",
        "NDP" to "الحزب الديمقراطي الجديد",
        "Bloc Québécois" to "كتلة كيبيك",
        "SPD" to "الاشتراكي الديمقراطي (SPD)",
        "CDU/CSU" to "الاتحاد الديمقراطي المسيحي",
        "Bündnis 90/Die Grünen" to "الخضر الألماني",
        "FDP" to "الحزب الديمقراطي الحر",
        "Die Linke" to "حزب اليسار",
        "Renaissance" to "حزب النهضة",
        "Nouveau Front Populaire" to "الجبهة الشعبية الجديدة",
        "Les Républicains" to "الجمهوريون",
        "EELV Greens" to "الخضر الفرنسي",
        "BJP" to "حزب بهاراتيا جاناتا",
        "Indian National Congress" to "المؤتمر الوطني الهندي",
        "AAP" to "حزب عام آدمي",
        "Regional Alliances" to "تحالفات إقليمية",
        "LDP" to "الحزب الليبرالي الديمقراطي",
        "Constitutional Democratic Party" to "الدستوري الديمقراطي",
        "Komeito" to "كوميتو",
        "Nippon Ishin" to "نيبون إيشين",
        "Australian Labor" to "حزب العمال الأسترالي",
        "Liberal-National Coalition" to "الائتلاف الليبرالي الوطني",
        "Australian Greens" to "الخضر الأسترالي",
        "Teal Independents" to "المستقلون البيئيون",
        "Fatah" to "فتح",
        "PLO Civic Coalition" to "الائتلاف المدني",
        "Independent Civic Voices" to "أصوات مدنية مستقلة",
        "Humanitarian Desk" to "المكتب الإنساني",
        "Workers' Party (PT)" to "حزب العمال (PT)",
        "Liberal Party (PL)" to "الحزب الليبرالي (PL)",
        "MDB" to "حركة الديمقراطية (MDB)",
        "PSOL" to "الاشتراكية والحرية (PSOL)",
        "People Power Party" to "حزب قوة الشعب",
        "Rebuilding Korea" to "حزب إعادة بناء كوريا",
        "Progressive / Labour" to "تقدمي / عمالي",
        "Moderate / Centrist" to "معتدل / وسطي",
        "Conservative / Market" to "محافظ / سوق حر",
        "Green & Climate" to "الخضر والمناخ",
        "Civic Independent" to "مدني مستقل"
    )
    override val broadcasterLangNames = mapOf(
        "English" to "الإنجليزية",
        "French" to "الفرنسية",
        "Hindi" to "الهندية",
        "Arabic" to "العربية",
        "French/German" to "الفرنسية / الألمانية",
        "Portuguese" to "البرتغالية",
        "Belarusian" to "البيلاروسية",
        "Korean/English" to "الكورية / الإنجليزية",
        "Spanish" to "الإسبانية",
        "German" to "الألمانية",
        "Korean" to "الكورية"
    )
    override val imageTypeLabels = mapOf(
        "DESALINATION" to "منشأة تحلية وتنقية المياه",
        "MEDICAL" to "ممر الإخلاء الطبي للأطفال",
        "BAKERY" to "مخبز إغاثي تابع للأونروا",
        "INFRASTRUCTURE" to "شبكة نقل كهرباء جهد عالٍ 22 كيلوفولت",
        "MARITIME" to "محكمة العدل الدولية - الملف البحري",
        "CLIMATE" to "مصفوفة عوامات رصد المحيط الهادئ",
        "ENERGY" to "تصوير مقطعي بالأشعة السينية 34 keV",
        "FINANCE" to "تسوية الأصول المؤسسية لبنك التسويات",
        "SPORTS" to "مكتب القياس الرياضي الدولي",
        "CARS" to "تدقيق هندسة السيارات والبطاريات",
        "AI" to "اختبارات الذكاء الاصطناعي على الجهاز",
        "MEDIA" to "أرشيف حفظ الألعاب والرسوم المتحركة",
        "DEFAULT" to "تقرير إخباري موثق بالحقائق"
    )
    override val releaseLog = listOf(
        AppReleaseNote(
            version = CURRENT_RELEASE_VERSION,
            title = "شعار القلب المطوي، 6 لغات، تجميع الأخبار، وضع الاستماع، الموجز اليومي، المجلدات والودجت",
            summary = "شعار الورق المطوي بالقلب الأسود والوردي، دعم كامل لـ 7 صيغ لغوية وترجمة تلقائية، خلاصات RSS بلغتك مع تجميع المصادر وإضافة/كتم القنوات، القصص الكاملة داخل التطبيق مع حفظ التقدم، وضع الاستماع TTS، الموجز اليومي والأسئلة محلياً 100% (+ Gemini اختياري)، المجلدات والاقتباسات والإحصائيات، ودجت الشاشة المزدوج، فيزياء السونار وتكبير النص 150% وحالات مارين.",
            isCurrent = true,
            oldHighlights = listOf(
                "البداية (Nothing News v1.0.0): انطلق كقارئ أخبار أبيض وأسود مستوحى من Nothing OS مع تدقيق ثلاثي ومكتبة محفوظات.",
                "ما تم تحسينه (v1.0.0 -> v2.1.0): كان التطبيق بالإنجليزية فقط بدون تجميع للأخبار أو صوت أو ودجت أو مجلدات أو تكبير للنص، وكانت المقالات تفتح خارجياً وتختفي بعض النصوص في الوضع الفاتح."
            ),
            newHighlights = listOf(
                "6 لغات كاملة (7 خيارات) + العربية RTL: تطابق تلقائي للغة الجهاز وعكس كامل للواجهة في العربية دون أي نصوص إنجليزية متبقية.",
                "خلاصات RSS بلغتك وتجميع متعدد المصادر: تجميع العناوين المتطابقة من عدة وكالات لتدقيق حقيقي، إضافة روابط RSS المخصصة، كتم المصادر، واستخراج JSON-LD.",
                "وضع الاستماع الصوتي (Android TTS): قراءة المقال فقرة بفقرة أو قائمة متواصلة أو الموجز اليومي مع سرعات 0.85x–1.5x وشريط تحكم وإشعارات.",
                "الموجز اليومي وأسئلة القصة محلياً 100% (+ Gemini اختياري): ملخصات فورية بدون تتبع افتراضياً مع خيار تفعيل Gemini Cloud AI في الإعدادات.",
                "المجلدات، الاقتباسات، الإحصائيات وودجت الشاشة الرئيسية: نظّم المحفوظات بمجلدات، احفظ الاقتباسات، تابع سلسلة القراءة وثبّت ودجت Nothing OS / Material You.",
                "بطاقة مارين للغة (الخطوة 1)، فيزياء السونار وحالات مارين: موجات سونار في النقاط، تنافر ناعم للأشكال، حالات مارين + السر #2 وصورة تشيبي في السجل وبطاقات بدون تمرير.",
                "شعار القلب المطوي الجديد: أيقونة وشعار التطبيق بالورق المطوي والقلب الأسود والوردي.",
                "قصص كاملة وتحديثات داخل التطبيق: جلب النص الكامل والصور والحقائق الرئيسية مباشرة داخل القارئ مع زر تحديث القصة وحفظ تقدم القراءة بأمان.",
                "شارات الحالة وأشكال Material You العائمة: نقطة حمراء نابضة في Nothing OS و9 أشكال عضوية متحولة تستجيب للمس والارتداد.",
                "وضوح الوضع الفاتح وتكبير النص حتى 150%: إصلاح ألوان أزرار Nothing OS في الوضع الفاتح مع شريط حجم النص وأشرطة تقدم متموجة ونقطية واهتزاز لمسي."
            )
        ),
        AppReleaseNote(
            version = "v2.1.0",
            title = "التحول الكامل: من Nothing News إلى NewsThing",
            summary = "إضافة مساهمي NewsThing، وإشعارات أندرويد الحقيقية، ووعد مارين بانعدام جمع البيانات.",
            isCurrent = false
        ),
        AppReleaseNote(
            version = "v2.0.0",
            title = "هوية NewsThing، دليل مارين وتحديثات GitHub",
            summary = "إطلاق هوية NewsThing مع دليل مارين التفاعلي وسجل التحديثات وروابط GitHub."
        ),
        AppReleaseNote(
            version = "v1.0.0",
            title = "الإطلاق الأولي (Nothing News)",
            summary = "بروتوكول التدقيق الثلاثي ورادار التباين بالأحمر الإشاري والمكتبة المحلية."
        )
    )
}
