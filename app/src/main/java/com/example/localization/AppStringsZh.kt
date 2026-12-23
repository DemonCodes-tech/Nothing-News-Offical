package com.example.localization

import com.example.ui.components.AppReleaseNote
import com.example.ui.components.CURRENT_RELEASE_VERSION

val ZH_CN_STRINGS: AppText = object : AppText {
    override val navFeed = "资讯"
    override val navSaved = "已保存"
    override val navSettings = "设置"
    override val navSavedCountFmt = "已保存 (%d)"
    override val feedHeaderNothing = "NewsThing // 实时专线"
    override val feedHeaderMaterial = "NewsThing 动态"
    override val updatingWirePrefix = "正在更新"
    override val updatingStories = "正在更新全文..."
    override val liveFullNothingFmt = "实时 %s • 应用内全文"
    override val liveFullMaterial = "实时专线 • 应用内畅读全文"
    override val outletsSyncInFmt = "信源同步 // 剩余 %s"
    override val outletsCheckInFmt = "%s 后检查信源"
    override val syncNowNothing = "[立即同步]"
    override val syncNowMaterial = "立即同步"
    override val tutorialButtonDesc = "交互式引导与设置"
    override val searchFeedsDesc = "搜索新闻专线"
    override val savedArchiveDesc = "离线保存归档"
    override val appSettingsDesc = "应用设置与双系统切换"
    override val searchWiresNothing = "搜索专线、信源、标签..."
    override val searchWiresMaterial = "搜索报道、媒体或核查事实..."
    override val clearSearchDesc = "清除搜索"
    override val closeDesc = "关闭"
    override val backDesc = "返回"

    override val globalOutletsNothing = "全球媒体 (A-Z) • 点击筛选或收藏"
    override val globalOutletsMaterial = "全球媒体 (点击筛选 • 星标置顶)"
    override val viewAzNothing = "[A-Z 目录]"
    override val viewAzMaterial = "全部 A-Z"
    override val allChannelsLabel = "全部频道"
    override val allBadgeShort = "全部"
    override val azDirNothing = "全球媒体名录 (A-Z)"
    override val azDirMaterial = "100+ 全球认证媒体 (A-Z)"
    override val verifiedChannelsFmt = "%d 个认证全球频道"
    override val searchChannelsNothing = "搜索频道 (CNN、BBC、半岛电视台、DW...)"
    override val searchChannelsMaterial = "搜索媒体或国家..."
    override val combinedGlobalNothing = "综合全球专线 (全部频道)"
    override val combinedGlobalMaterial = "综合全球新闻流 (全部频道)"
    override val combinedGlobalDesc = "汇聚路透社、美联社、CNN、BBC、半岛电视台、NHK 与 DW"
    override val activeTag = "启用"
    override val selectedTag = "已选"

    override val categoriesBtnNothingFmt = "分类 (%d)"
    override val categoriesBtnMaterialFmt = "我的分类 (%d)"
    override val chooseCategoriesDesc = "选择“我的动态”关注的新闻分类"
    override val myFeedLensNothingFmt = "我的动态 // %1\$s • %2\$s%3\$s"
    override val myFeedLensMaterialFmt = "我的动态 • %1\$s • %2\$s%3\$s"
    override val myFeedSubFmt = "%d 个启用分类 • 皇冠专属智能排序"
    override val worldWireNothing = "全球视野 // 全频道与三源核查"
    override val worldWireMaterial = "全球新闻 • 无过滤国际专线"
    override val worldWireDesc = "汇集所有国际主流媒体与多元视角的认证报道"
    override val editNothing = "[编辑]"
    override val editMaterial = "自定义"
    override val palestineTitleNothing = "人道主义专报 // 巴勒斯坦与加沙"
    override val palestineTitleMaterial = "巴勒斯坦与加沙 • 实地核查报道"
    override val palestineDesc = "经 3 个独立信源交叉验证的人道、医疗与基础设施通报（UN OCHA、WHO、ICRC）。"
    override val filteredNothingFmt = "已筛选 // %s"
    override val filteredMaterialFmt = "已筛选: %s"
    override val outletTagPrefix = "媒体:"
    override val resetNothing = "[重置]"
    override val resetMaterial = "重置"
    override val dispatchesCountNothingFmt = "三源交叉核查 // %d 篇报道"
    override val dispatchesCountMaterialFmt = "%d 篇认证报道"
    override val recheckNothing = "[重新核查]"
    override val reverifyMaterial = "重新验证"
    override val refreshDesc = "刷新新闻"
    override val noReportsNothing = "暂无符合当前筛选的报道"
    override val noReportsMaterial = "没有匹配的认证报道"
    override val noReportsHint = "请尝试重置媒体或分类筛选，或切换到“全球”标签页。"
    override val resetAllNothing = "[重置全部筛选]"
    override val selectDispatchNothing = "请在左侧选择一篇报道查看三源核查详情"
    override val selectDispatchMaterial = "选择左侧任意认证报道查看信源与事实详情"

    override val contestedBadgeNothing = "存在争议"
    override val contestedBadgeMaterial = "数据存在分歧"
    override val fullInApp = "应用内全文"
    override val inAppReady = "应用内已就绪"
    override val fullStoryReady = "全文已在应用内加载"
    override val inAppReader = "应用内阅读器"
    override val updatingStory = "正在拉取最新全文..."
    override val loadingFullStory = "正在加载应用内完整报道..."
    override val updatedViaSync = "已通过后台同步更新"
    override val updatedJustNow = "刚刚已更新"
    override val checkedAtFmt = "%s 已核查"
    override val liveWireCurrentFmt = "实时专线更新于 %s"
    override val updatedAtFmt = "更新于 %s"
    override val cachedInApp = "全文已缓存至本地"
    override val fullReportCaptionFmt = "%s // 完整核查报告"
    override val readMinutesNothingFmt = "约 %d 分钟"
    override val readMinutesShortFmt = "%d 分钟"
    override val readProgressPrefix = "阅读"
    override val readingProgressLabel = "阅读进度"
    override val savedReadingProgressPrefix = "已保存阅读进度"
    override val factPercentFmt = "可信度 %d%%"
    override val sourcesCountFmt = "%d 个信源"
    override val zeroBiasTag = "0% 偏见"
    override val wirePhotoNothing = "专线图片 // 三源核验"
    override val wirePhotoMaterial = "认证新闻配图"
    override val readingPaneNothing = "阅读视图 // %s"
    override val verifiedWireMaterial = "认证专线"
    override val readerTextSizeDescFmt = "正文大小: %s"
    override val scaleCompactLabel = "紧凑"
    override val scaleStandardLabel = "标准"
    override val scaleLargeLabel = "较大"
    override val scaleMediumLabel = "适中"
    override val scaleExtraLargeLabel = "特大"
    override val shareTitle = "分享核查报道"
    override val shareFooter = "经 NewsThing 三重独立信源事实核查。"
    override val savedDesc = "已保存"
    override val saveOfflineDesc = "离线保存"
    override val chronologicalNothing = "核查事实摘要:"
    override val chronologicalMaterial = "核心核查事实:"
    override val sourceAuditNothing = "三大独立信源交叉核查档案"
    override val sourceAuditMaterial = "三源交叉验证档案"
    override val sourceAuditDesc = "每项陈述均经过至少 3 家独立权威机构交叉核验，剔除主观情绪词。"
    override val verifiedSourceDesc = "认证信源"
    override val verifiedTimeFmt = "核验时间 // %s"
    override val discrepancyNothing = "[发现数据分歧 // 事实核查]"
    override val discrepancyMaterial = "已标记的声明分歧"
    override val varianceNothing = "分歧比对:"
    override val varianceMaterial = "跨信源差异:"
    override val consensusNothing = "已确认的共识事实:"
    override val consensusMaterial = "多方确认的共识事实:"

    override val savedTitleNothing = "离线归档 // 已存新闻"
    override val savedTitleMaterial = "离线收藏库"
    override val savedCountNothingFmt = "本地已缓存 %d 篇报道"
    override val savedCountMaterialFmt = "离线可阅读 %d 篇文章"
    override val clearAllNothing = "[全部清空]"
    override val clearAllMaterial = "清空全部"
    override val offlineActiveNothing = "离线持久化已就绪"
    override val offlineActiveMaterial = "离线阅读模式已启用"
    override val offlineActiveDesc = "即使没有网络连接，已保存报道的完整正文、图片与三源核查仍可随时查看。"
    override val savedSearchNothing = "搜索已保存报道与信源..."
    override val savedSearchMaterial = "搜索离线收藏库..."
    override val offlineEmptyNothing = "离线归档为空"
    override val offlineEmptyMaterial = "暂无离线保存的报道"
    override val offlineEmptyHint = "点击任意新闻卡片上的书签图标，即可将其保存至本地离线阅读。"
    override val browseWiresNothing = "浏览实时专线"
    override val browseWiresMaterial = "浏览全球新闻"
    override val noSavedMatchNothing = "未找到匹配的已保存报道"
    override val noSavedMatchMaterial = "没有匹配的收藏报道"
    override val clearSearchNothing = "[清除搜索]"
    override val clearSearchMaterial = "清除搜索"
    override val clearDialogNothing = "清空本地离线归档？"
    override val clearDialogMaterial = "确定清空所有已保存报道？"
    override val clearDialogBodyFmt = "此操作将从设备本地存储中永久移除全部 %d 篇已保存报道，无法撤销。"
    override val clearConfirmNothing = "确认清空"
    override val cancelNothing = "取消"
    override val cancelMaterial = "取消"
    override val removeOfflineDesc = "从离线存储中移除"

    override val ptrChecking = "正在核查实时专线..."
    override val ptrPull = "下拉刷新新闻"

    override val settingsTitleNothing = "系统配置"
    override val settingsTitleMaterial = "设置"
    override val languageSectionNothing = "语言 // 自动匹配或手动切换"
    override val languageSectionMaterial = "应用语言"
    override val languageAutoTitleNothing = "跟随系统默认 (自动)"
    override val languageAutoTitleMaterial = "跟随系统默认 (自动)"
    override val languageAutoDescFmt = "已匹配设备默认语言: %s"
    override val languageManualNote = "即时切换全应用界面、Marin 语音、系统通知与全部内置新闻。"
    override val designSystemNothing = "视觉设计引擎"
    override val designSystemMaterial = "设计风格系统"
    override val nothingOsTitle = "NOTHING OS (极简黑白)"
    override val nothingOsDesc = "高对比工业黑白、Space Mono 点阵字体、1px 边框与信号红点缀。"
    override val materialYouTitle = "Material You (灵动 M3)"
    override val materialYouDesc = "动态壁纸取色、几何变换图形、灵动触觉反馈与优雅编辑排版。"
    override val activeDesc = "当前使用"
    override val darkThemeNothing = "OLED 纯黑深色模式"
    override val darkThemeMaterial = "深色模式"
    override val darkNothingDesc = "OLED 纯黑 (#0D0D0D) 像素级省电护眼。"
    override val lightNothingDesc = "高对比纸感浅色 (#F4F4F4) 明亮界面。"
    override val darkMaterialDesc = "深邃夜间柔和质感表面配色。"
    override val lightMaterialDesc = "通透自适应日间浅色表面。"
    override val hapticsNothing = "触觉反馈 // 机械微震"
    override val hapticsMaterial = "灵动触觉反馈"
    override val hapticsNothingOn = "按钮、图形与红点涟漪均提供清脆微震反馈。"
    override val hapticsMaterialOn = "开关、卡片与悬浮图形均支持弹性触感震动。"
    override val hapticsMuted = "全应用触觉震动已静音。"
    override val myFeedCardNothing = "我的动态定制 // 皇冠专区"
    override val myFeedCardMaterial = "我的动态个性化"
    override val wizardNothing = "[向导]"
    override val wizardMaterial = "设置向导"
    override val notifCardNothing = "系统推送 // 预警偏好"
    override val notifCardMaterial = "突发新闻预警"
    override val notifCardDesc = "零追踪的本地严格过滤通知，仅在符合条件时触发:"
    override val notifNaturalTitle = "海外重大自然灾害"
    override val notifNaturalDesc = "7.0 级以上地震、海啸与强台风"
    override val notifHumanitarianTitle = "巴勒斯坦与加沙人道专线"
    override val notifHumanitarianDesc = "UN OCHA、UNRWA 与红十字会认证快讯"
    override val notifHealthTitle = "WHO 全球公共卫生警报"
    override val notifHealthDesc = "世卫组织官方疫情与卫生应急通报"
    override val notifScienceTitle = "全球科学与气候遥测"
    override val notifScienceDesc = "同步辐射物理、气候与环境观测数据"
    override val notifEconomyTitle = "全球经济与央行动态"
    override val notifEconomyDesc = "国际清算结算与宏观市场通报"
    override val bgEngineNothing = "后台同步引擎与权限"
    override val bgEngineMaterial = "后台更新与同步"
    override val factProtocolNothing = "三源事实核查准则"
    override val factProtocolMaterial = "三重信源核验准则"
    override val factProtocolBody = "1. 三源强制标准：每篇报道必须获得至少 3 家独立权威机构（如 UN OCHA、WHO、ICRC、AP、Reuters、ESA、BIS）验证方可发布。\n\n2. 分歧审计标记：当出现数字冲突或传闻时，系统会用醒目的信号红框列出各方差异与已确认共识。\n\n3. 透明信源档案：每篇报道均附上原文摘录、信源等级及发布时间戳。\n\n4. 零偏见去情绪化：自动过滤煽动性形容词，保持 100% 客观事实陈述。"
    override val tutorialCardNothing = "交互式动画指南"
    override val tutorialCardMaterial = "应用指南与动画演示"
    override val tutorialCardDesc = "重温语言选择器、三源核查协议、争议红标警报与双主题切换体验。"
    override val replayNothing = "[重播]"
    override val playMaterial = "播放"
    override val latestBadgeFmt = "最新 %s"
    override val currentBadge = "当前版本"
    override val whatsOldNothing = "旧版回顾 // NOTHING NEWS 时期"
    override val whatsOldMaterial = "过往阶段（Nothing News 时期）"
    override val whatsNewNothing = "全新进化 // NEWSTHING 亮点"
    override val whatsNewMaterial = "全新进化（NewsThing 跃迁）"
    override val marinUpdateWatchNothing = "MARIN // 更新守望"
    override val marinUpdateWatchMaterial = "Marin 的更新守望"
    override val marinUpdateWatchNote = "\"天呐，我真的超喜欢这些新更新！因为哪怕我是日本人，现在也能用任何一种语言聊新闻啦——真是太厉害了吧？！✨ 悄悄告诉你……小彩蛋：NewsThing 在开发期间其实有一个超秘密的动漫代号哦，点击最上面的应用标题就能知道我为什么会在这里~\""
    override val kernelVersionNothingFmt = "NEWSTHING // 内核 %s"
    override val kernelVersionMaterialFmt = "NewsThing %s"
    override val buildLine = "构建 2026.11 // 三源核查引擎运行中"
    override val madeByDemonBadge = "MADE BY DEMON"
    override val madeByDemonFooter = "Made By Demon"
    override val noBrowserToastFmt = "未找到可打开 %s 的浏览器应用"

    override val yourCountryNothingFmt = "您的国家或地区 // %s"
    override val yourCountryMaterialFmt = "国家与地区 (%s)"
    override val politicalLensNothing = "政治视角匹配模式"
    override val politicalLensMaterial = "政党与政治光谱匹配"
    override val modePartiesNothing = "政党"
    override val modePartiesMaterial = "政党"
    override val modeSpectrumNothing = "光谱"
    override val modeSpectrumMaterial = "光谱"
    override val modeNonPartisanNothing = "无党派"
    override val modeNonPartisanMaterial = "无党派"
    override val countryPartiesPromptFmt = "选择关注 %s 的党派立场（依然保持多方事实平衡）:"
    override val nonPartisanInfo = "优先推送中立非党派机构（UN、路透社、美联社、WHO、NOAA、ESRF）。"
    override val allSidesNothing = "多方对照视角"
    override val allSidesMaterial = "展示各方对照视角"
    override val allSidesDesc = "保留经核查的对照观点，让您全面了解不同立场的事实依据。"
    override val newsCategoriesNothingFmt = "新闻分类 (%d 个已启用)"
    override val newsCategoriesMaterialFmt = "我的新闻分类 (%d 个已选)"
    override val selectAllNothing = "[全选]"
    override val selectAllMaterial = "全选"
    override val clearNothing = "[清空]"
    override val clearMaterial = "清空"
    override val chooseGenresNothing = "[选择新闻领域]"
    override val chooseGenresMaterial = "选择感兴趣分类"
    override val genresActiveFmt = "已启用 %d 个分类（体育、科技、汽车、AI、气候等）。"
    override val genresInfoNote = "涵盖体育、科技、汽车、AI、游戏娱乐、国际政治、健康与气候。"
    override val pickerTitleNothing = "选择新闻分类"
    override val pickerTitleMaterial = "选择新闻分类"
    override val pickerSubtitleFmt = "已选 %d 个 • 实时同步“我的动态”与顶部筛选栏"
    override val applyCategoriesNothing = "应用分类"
    override val doneMaterial = "完成"
    override val textSizeNothing = "全局字体大小 // 无障碍调节"
    override val textSizeMaterial = "全局字体缩放 (100% – 150%)"
    override val textSizeDesc = "将全应用标题、正文、按钮与菜单放大至最多 150%。"
    override val scale100 = "100% (默认)"
    override val scale125 = "125% (大号)"
    override val scale150 = "150% (最大)"
    override val scalePreviewNothingFmt = "当前 %d%% 缩放预览"
    override val scalePreviewMaterialFmt = "实时预览 (%d%%)"
    override val scalePreviewTitle = "认证头条效果预览"
    override val scalePreviewBody = "无论标题、信源引文还是导航标签，都能舒适清晰地阅读。"
    override val resetButtonNothing = "[重置]"
    override val resetButtonMaterial = "重置"
    override val bgAllowedNothing = "后台运行 // 已允许"
    override val bgAllowedMaterial = "已开启无限制后台同步"
    override val bgAllowNothing = "允许后台不受限运行"
    override val bgAllowMaterial = "允许后台刷新（推荐）"
    override val bgAllowedDesc = "已豁免电池优化，确保突发新闻实时送达。"
    override val bgAllowDesc = "防止安卓休眠模式暂停后台新闻核查任务。"
    override val okBadge = "已就绪"
    override val allowBgNothing = "允许"
    override val allowMaterial = "允许"
    override val notifGrantedSync = "通知预警权限已授予"
    override val notifAllowSync = "开启后台预警通知"
    override val notifSyncDesc = "Android 13+ 实时后台同步与紧急警报所需权限。"
    override val allowCapsNothing = "允许"
    override val workmgrNothing = "WORKMANAGER 自动同步 (15分钟)"
    override val workmgrMaterial = "WorkManager 定时同步 (每15分钟)"
    override val workmgrDesc = "省电模式每 15 分钟自动完成一轮后台事实核查。"
    override val liveSvcNothing = "实时后台守卫服务 (即时)"
    override val liveSvcMaterial = "实时后台监听通知"
    override val liveSvcDesc = "保持低功耗前台监控服务，第一时间推送重大快讯。"

    override val zeroTelemetryNothing = "MARIN // 零数据收集承诺"
    override val zeroTelemetryMaterial = "零数据隐私承诺"
    override val privacyQuote = "“所有数据只留在你的手机里——没有账号、没有追踪器、没有统计埋点，干干净净！”"
    override val privacyBody = "NewsThing 直接从权威公共机构和公开 RSS 抓取事实信息。你的收藏、国家偏好和离线文章绝不会上传到任何服务器。"
    override val deviceAlertsGrantedNothing = "系统通知 // 已开启"
    override val deviceAlertsGrantedMaterial = "设备通知已激活"
    override val deviceAlertsAllowNothing = "开启系统通知权限"
    override val deviceAlertsAllowMaterial = "启用突发新闻警报"
    override val deviceAlertsGrantedDesc = "已为您的订阅频道创建真实 Android 通知渠道。"
    override val deviceAlertsAllowDesc = "Android 13+ 需要此权限以在锁屏送达紧急快讯。"
    override val testNothing = "[测试]"
    override val testMaterial = "发送测试"
    override val notifOverlayNothing = "系统通知权限提示"
    override val notifOverlayMaterial = "安全获取实时资讯"
    override val marinAlertsNothing = "MARIN // 实时突发警报"
    override val marinAlertsMaterial = "开启实时事实警报"
    override val marinAlertsPitch = "授予系统通知权限后，当发生 7.0+ 强震、加沙人道救援通报或 WHO 健康警报时，NewsThing 可第一时间提醒您——全程零追踪！"
    override val notNowNothing = "[暂不]"
    override val notNowMaterial = "暂不开启"
    override val allowNotifsNothing = "允许通知"
    override val allowNotifsMaterial = "允许警报"
    override val hallOfFameNothing = "NEWSTHING 贡献者 // 荣誉殿堂"
    override val hallOfFameMaterial = "NewsThing 贡献者殿堂"
    override val marinShoutoutNothing = "MARIN // 特别鸣谢"
    override val marinShoutoutMaterial = "Marin 的特别致谢"
    override val marinShoutoutSub = "在 Reddit 上正式为本应用赐名“NewsThing”。"
    override val profileNothing = "[主页]"
    override val redditLinkMaterial = "打开 Reddit"

    override val setupStepNothingFmt = "引导配置 // 第 %1\$d 步 / 共 %2\$d 步"
    override val setupStepMaterialFmt = "NewsThing 初始化 • 第 %1\$d 步 / 共 %2\$d 步"
    override val skipNothing = "[跳过]"
    override val skipMaterial = "跳过"
    override val upgradeSyncNothing = "版本升级同步 // 已完整保留您的旧版设置与收藏报道"
    override val marinGuideNothing = "喜多川海梦 // 专属向导"
    override val marinGuideMaterial = "喜多川海梦 • 向导"
    override val marinNameNothing = "MARIN"
    override val marinNameMaterial = "Marin"
    override val backCapsNothing = "<- 上一步"
    override val backMaterial = "上一步"
    override val nextButtonsNothing = listOf(
        "下一步: 视觉主题 ->",
        "下一步: 全球媒体 ->",
        "下一步: 突发预警 ->",
        "下一步: 隐私保护 ->",
        "下一步: 三源核查 ->",
        "下一步: 我的动态 ->",
        "下一步: 新闻分类 ->",
        "下一步: 后台同步 ->",
        "查看总览 ->",
        "初始化 // 开启资讯流"
    )
    override val nextButtonsMaterial = listOf(
        "下一步: 设计引擎 ->",
        "下一步: 全球媒体 ->",
        "下一步: 预警主题 ->",
        "下一步: 零追踪隐私 ->",
        "下一步: 事实核查 ->",
        "下一步: 我的动态 ->",
        "下一步: 新闻分类 ->",
        "下一步: 后台同步 ->",
        "预览并启动 ->",
        "开启实时资讯流"
    )
    override val tutorialDialogues = listOf(
        "嗨嗨~! 欢迎来到 NewsThing!! 💕 看这里看这里，我专门为你举起了语言选择卡哦~! 首先要说的是，NewsThing 已经自动帮你匹配好了手机系统的默认语言啦！是不是超级方便?! ✨\n\n不过呢，如果你想换成阿拉伯语、简体中文、繁体中文、英语、法语、俄语或西班牙语来阅读全部内容，选择超多的！只要直接点击这张卡片上的任意语言，一瞬间——整个应用、我的所有提示、通知提醒还有全部内置新闻都会立刻切换过去！简直像魔法一样! 🪄\n\n选好最顺手的语言，我们就出发吧! 🏃‍♀️💨",
        "太棒啦，语言搞定，接下来选选新闻的颜值风格吧！Nothing OS 是那种超酷的纯黑 OLED 极简风配上 Space Mono 点阵字体，超级有科技质感！而 Material You 则是软萌又高级的灵动几何图形加上 Google 动态取色——就像给新 Cosplay 挑最完美的彩妆盘一样开心！快点下面的任意卡片实时预览一下，挑出最对味的风格吧！",
        "而且不止颜值能打，内容也超级豪华哦！我们收录了 100 多家认证国际媒体，从 CNN、BBC 到半岛电视台、德国之声、路透社和 NHK——简直把环球视野装进屏幕里！最赞的是，点一下星星就能置顶最爱频道，以后你的专属最爱永远排在最前面，妥妥的 VIP 待遇！",
        "另外一定要关注全球真正重要的突发消息！你可以开启海外重大自然灾害警报——比如强震和海啸，真的超重要！还可以订阅加沙和巴勒斯坦人道主义救援专线……那些孩子真的太让人心疼了。还有世卫组织 WHO 健康警报！就像给手机装了一张可靠的安全网，随时掌握关键真相。",
        "认真说一句——这里的隐私保护可是 100% 动真格的！真的零账号登录、零追踪 Cookie、零统计埋点，也没有偷窥阅读记录的服务器！从置顶频道、离线新闻到你的偏好设置，全都只保存在你自己的手机里，干净清爽零负担！",
        "说起来，看新闻最讨厌的就是标题互相打架对吧？根本不知道该信谁！正因为这样，NewsThing 规定每条新闻必须有至少 3 家独立国际信源互相印证——就像一群靠谱挚友帮你一起核对事实！万一伤亡人数或说法出现冲突，系统会立刻用超显眼的信号红高亮标出差异，让人一眼看清重点，超安心对吧?!",
        "哇哦快看这里！底部那个可爱的小皇冠图标点进去就是你的 VIP 专属“我的动态”！选好所在国家，再挑关注的党派立场、宽泛光谱或者直接选无党派模式！最棒的是还能开启“多方对照模式”，照样看到各立场的平衡事实！接下来我们就来挑最爱的新闻分类！",
        "嗡嗡嗡——快看这身赛车女郎穿搭！接下来是超燃的环节：挑选你最上头的新闻品类！你像我一样喜欢超跑、F1 赛车和电动跑车吗？！还是超想追前沿 AI 突破、机器人和热门游戏资讯？！世界体育、气候科学、太空探索和全球财经也都配齐了！挑好你的专属列表，或者直接全选做全能资讯狂人！准备好了吗？GOOO！",
        "听好听好！就算你没盯着屏幕，NewsThing 也能在后台默默帮你拉取核验后的国际快讯和突发警报哦！只要点一下下面的“允许”开启电池白名单和通知权限就行，超简单！而且 WorkManager 定时同步或者实时前台监听开关全由你自己掌控，百分之百本地自由控制，超酷的吧！",
        "好耶！所有设置都完美锁定了！对了，做这个 App 的独立开发者专门托我跟你说一句：‘这个应用真的就只有我一个人写代码，但我保证一定会持续更新维护，有问题尽管告诉我，我一定修！’ 哇，真的只有一个人吗？！这种热爱太让人敬佩了！放心吧，我也会一直蹲在更新日志里帮大家盯着进度，记得常去 GitHub 仓库看看新版本哦！现在点击初始化，开启你的实时资讯之旅吧！"
    )
    override val chooseLanguageNothing = "点击卡片切换语言 // 自动或手动"
    override val chooseLanguageMaterial = "选择您的偏好语言"
    override val languageDetectedChipFmt = "跟随手机 (%s)"
    override val chooseEngineHeader = "选择视觉引擎:"
    override val nothingCardTutorialDesc = "纯黑 OLED，Space Mono 点阵字体，1px 锐利边框，信号红脉动光点。"
    override val materialCardTutorialDesc = "动态壁纸取色、有机波浪几何轮廓与优雅衬线排版。"
    override val activeCheckCaps = "已启用 ✓"
    override val selectCaps = "选择"
    override val globalBroadcastersHeader = "点击星标收藏全球媒体:"
    override val pinnedCountFmt = "已置顶 %d 个"
    override val breakingChannelsHeader = "开关突发新闻预警频道:"
    override val privacyStepHeaderNothing = "零追踪 // 本地保险库"
    override val privacyStepHeaderMaterial = "100% 本地设备隐私"
    override val privacyStepBullets = "• 无需注册账号、无需登录、不建云端档案\n• 无广告 SDK、无统计埋点、无行为追踪\n• 离线报道、国家与政治偏好及预警设置仅存于本机"
    override val triSourceHeader = "每篇报道须经 ≥ 3 个独立信源交叉核查"
    override val triSourceConsensus = "98.6% 事实共识"
    override val triSourceBullets = "• 实时比对官方一手文献 (UN、WHO、ICRC、ESA、BIS)\n• 剥离主观修辞，维持 0% 情绪偏见\n• 对冲突或存疑数字使用信号红警告框明确标出"
    override val summaryLanguageLabel = "当前语言"
    override val summaryEngineLabel = "视觉引擎"
    override val summaryCountryLensLabel = "国家与视角"
    override val summaryTopicsPinnedLabel = "分类与置顶"
    override val summaryTextSizeLabel = "全局字号"
    override val summaryBgAlertsLabel = "后台更新"
    override val summaryTopicsFmt = "%1\$d 个分类 • %2\$d 家媒体"
    override val summaryOutletsFmt = "已置顶 %d 家媒体"
    override val summaryAlertsFmt = "%1\$d 类预警 • %2\$s"
    override val summaryBgLive = "实时监听服务已开启"
    override val summaryBgWorkmgr = "定时自动同步已开启"
    override val summaryBgManual = "手动刷新"
    override val summaryGithubNothing = "GITHUB 更新与开源仓库"
    override val summaryGithubMaterial = "GitHub 更新与版本日志"

    override val allPartiesBadge = "全部党派"
    override val partiesCountFmt = "%d 个党派"
    override val allSidesBadge = "多方对照"
    override val nonPartisanBadge = "无党派"
    override val partyMatchBadge = "立场匹配"
    override val pinnedBadge = "已置顶"
    override val globalWireBadge = "全球专线"
    override val deskBadgeFmt = "%s 专台"

    override val channelDisastersName = "海外自然灾害"
    override val channelDisastersDesc = "地震、海啸、火山喷发及强热带气旋。"
    override val channelHumanitarianName = "人道主义与加沙专线"
    override val channelHumanitarianDesc = "UN OCHA、UNRWA 与红十字会人道救援简报。"
    override val channelHealthName = "WHO 全球健康警报"
    override val channelHealthDesc = "世界卫生组织传染病与突发公共卫生通知。"
    override val channelWireName = "认证全球综合快讯"
    override val channelWireDesc = "经 3 个信源核验的科技、气候与经济要闻。"
    override val liveAlertsActiveTitle = "NewsThing // 实时警报已激活"
    override val liveAlertsActiveText = "三源核查全球预警推送已开启，全程零数据追踪。"
    override val liveAlertsActiveBig = "已为您启用地震、海啸、人道救援专线与 WHO 警报通知。所有偏好严格保存在本机。"
    override val contestedClaimNotifTag = " [已标记存疑分歧]"
    override val notifConsensusFmt = " (%1\$d%% 共识 • 来自 %2\$d 个认证信源)"
    override val notifSubFmt = "%1\$d%% 可信度 • %2\$d 信源"
    override val liveSyncChannelName = "后台实时专线监听"
    override val liveSyncChannelDesc = "可选的低功耗前台监听服务，加速获取认证突发快讯。"
    override val liveSyncTitle = "NewsThing 实时监听运行中"
    override val liveSyncStatus = "正在核验国际权威媒体与灾害专线。"
    override val repoSyncLiveStatus = "实时同步完成 // 已核查全球媒体"
    override val repoSyncBaselineStatus = "同步完成 // 基线专线已核验"
    override val repoSyncOfflineStatus = "离线缓存 // 已核验报道可用"
    override val repoJustNow = "刚刚"

    override val briefingTitle = "每日核查简报"
    override val dailyBriefingBtn = "每日简报"
    override val summaryHeaderLocal = "端侧离线摘要"
    override val sourcesLabelShort = "个信源"
    override val qaGroundedPrefix = "基于正文与信源审计结果："
    override val briefingOnDeviceBadge = "100% 端侧离线 • 零追踪"
    override val briefingCloudBadge = "云端 Gemini AI • 可选"
    override val briefingTopVerified = "高可信重点要闻"
    override val briefingKeyNumbers = "核心数字与指标"
    override val briefingContestedRadar = "分歧声明雷达"
    override val briefingListenBtn = "收听每日简报"
    override val aiSummaryBtn = "要点摘要与问答"
    override val aiAskStoryBtn = "AI 问答"
    override val aiAskPlaceholder = "追问数字、信源或时间线..."
    override val aiAskSend = "发送问题"
    override val aiPrivacyLocalNote = "100% 在本地设备上离线运行，零数据收集。"
    override val aiPrivacyCloudNote = "正通过可选的云端 Gemini AI 流式生成（随时可在设置关闭）。"
    override val aiQuickPrompts = listOf("关键数据？", "谁确认了消息？", "有分歧吗？")

    override val listenModeLabel = "语音收听"
    override val listenToFeed = "收听"
    override val listenPlay = "播放"
    override val listenPause = "暂停"
    override val listenNext = "下一条"
    override val listenPrevious = "上一条"
    override val listenStop = "停止"
    override val listenParagraphFmt = "第 %1\$d/%2\$d 段"
    override val listenQueueFmt = "第 %1\$d/%2\$d 篇"
    override val listenNotifChannelName = "免提语音播报"
    override val ttsSpeedSettingsTitle = "语音播报语速"
    override val ttsSpeedSettingsDesc = "调整文章与每日简报默认的文字转语音播报速度。"

    override val manageSourcesBtn = "信源管理"
    override val customRssTitle = "自定义 RSS 源与屏蔽媒体"
    override val customRssNameHint = "媒体名称（如：科学日报）"
    override val customRssUrlHint = "RSS 或 Atom 地址 (https://...)"
    override val customRssAddBtn = "验证并添加"
    override val customRssTesting = "正在验证 RSS..."
    override val customRssAddedFmt = "已验证并添加：%s"
    override val customRssInvalidError = "无效的 RSS/Atom 链接或无法访问。"
    override val mutedSourcesTitle = "屏蔽特定媒体"
    override val muteSourceLabel = "屏蔽信源"
    override val unmuteSourceLabel = "取消屏蔽"

    override val cloudAiSettingsTitle = "可选云端 Gemini AI"
    override val cloudAiSettingsDesc = "端侧离线分析默认始终开启。启用云端 Gemini AI 可体验流式简报与多轮报道问答。"
    override val cloudAiToggleLabel = "启用云端 Gemini AI（自愿开启）"

    override val readingStatsTitle = "每日阅读统计"
    override val statsStreakDaysFmt = "连续 %d 天"
    override val statsArticlesReadFmt = "已读 %d 篇"
    override val statsMinutesFmt = "%d 分钟"
    override val statsListenedFmt = "收听 %d 篇"

    override val folderAll = "全部"
    override val folderGeneral = "默认"
    override val folderSaveTo = "文件夹"
    override val folderNewHint = "新建文件夹名称..."
    override val savedTabStories = "文章"
    override val savedTabQuotes = "摘录"
    override val saveQuoteBtn = "摘录"
    override val quoteSavedMsg = "金句摘录已保存！"
    override val quoteNoteHint = "可选笔记..."
    override val noQuotesYet = "暂无保存的摘录。打开任意报道并点击“摘录”即可收藏段落。"

    override val widgetTopStoryTag = "高可信推荐"
    override val widgetBriefingShortcut = "简报"
    override val widgetListenShortcut = "收听"
    override val widgetNoSavedHint = "点击打开实时核查新闻"

    override val marinMoodTitle = "MARIN // 心情与彩蛋"
    override val marinMoodSwitchHint = "点击海梦切换心情状态"
    override val marinMoodLabels = mapOf(
        "BRIEFING" to ("简报主播" to "都准备好啦！随时点击每日简报，30 秒掌握跨媒体核心真相。"),
        "STREAK" to ("连读达人" to "今天的阅读打卡超厉害——继续积累核查事实吧！"),
        "LISTEN" to ("免提听新闻" to "戴上耳机，让语音收听模式带你轻松听完整个新闻流！"),
        "DETECTIVE" to ("事实侦探" to "只要两家媒体给出不同数字，我马上会在卡片上高亮标出来！"),
        "NIGHT_OWL" to ("深夜专线" to "零追踪器、零 Cookie、零账号——深夜刷新闻也完全属于你自己。")
    )
    override val marinTriviaBtn = "解锁秘密 #2：双引擎与制作秘闻"
    override val marinTriviaTitle = "代号海梦 • 秘密 #2"
    override val marinTriviaSubtitle = "双主题引擎与零追踪档案"
    override val marinTriviaBody = "\"秘密 #2 已解锁！NewsThing 无需任何账号，默认直接在你的手机本地生成每日简报，同时能在 OLED Nothing 点阵和灵动 Material You 几何之间实时切换！\""
    override val marinTriviaBullets = listOf(
        "双视觉引擎：同一套状态实时切换——Nothing OS 声纳波纹对比 Material You 动态粒子。",
        "默认零追踪：新闻与分析均保留在本地，除非你在设置里主动开启云端 Gemini AI。",
        "语音与聚合：匹配当前语言的原生 RSS 专线，自动把多家媒体的同题报道聚合成真实三源审计。"
    )
    override val marinTriviaClose = "关闭"

    override val categoryNames = mapOf(
        "ALL WIRES" to "全部专线",
        "SPORTS" to "体育",
        "TECH" to "科技",
        "CARS" to "汽车",
        "AI" to "人工智能",
        "ECONOMY" to "经济",
        "ENTERTAINMENT" to "娱乐",
        "HEALTH" to "健康",
        "CLIMATE" to "气候",
        "PALESTINE & GAZA" to "巴勒斯坦与加沙",
        "GLOBAL" to "全球",
        "TECH & SCIENCE" to "科技与科学",
        "NATURAL DISASTERS" to "自然灾害"
    )
    override val topicLabels = mapOf(
        "SPORTS" to ("体育赛事" to "体育"),
        "TECH_SCIENCE" to ("科技与数码" to "科技"),
        "CARS_MOBILITY" to ("汽车与新能源" to "汽车"),
        "AI_ROBOTICS" to ("AI 与机器人" to "AI"),
        "ECONOMY_FINANCE" to ("经济与金融市场" to "经济"),
        "ECONOMY_MARKETS" to ("经济与金融市场" to "经济"),
        "GAMING_MEDIA" to ("游戏与文化娱乐" to "文娱"),
        "CULTURE_SPACE" to ("太空与科学探索" to "太空"),
        "HEALTH_MEDICINE" to ("医疗与健康" to "健康"),
        "CLIMATE_DISASTERS" to ("气候与灾害监测" to "气候"),
        "WORLD_POLITICS" to ("国际政治" to "国际"),
        "NATIONAL_POLICY" to ("国内政策" to "政策"),
        "HUMANITARIAN" to ("人道主义援助" to "人道")
    )
    override val countryNames = mapOf(
        "US" to "美国",
        "UK" to "英国",
        "CA" to "加拿大",
        "DE" to "德国",
        "FR" to "法国",
        "IN" to "印度",
        "JP" to "日本",
        "AU" to "澳大利亚",
        "PS" to "巴勒斯坦",
        "BR" to "巴西",
        "KR" to "韩国",
        "GLOBAL" to "全球 / 不限国家",
        "United States" to "美国",
        "Australia" to "澳大利亚",
        "Pan-African" to "泛非洲",
        "India" to "印度",
        "Qatar" to "卡塔尔",
        "UAE/Saudi" to "阿联酋 / 沙特",
        "UAE" to "阿联酋",
        "South Korea" to "韩国",
        "Franco-German" to "法德联合",
        "United Kingdom" to "英国",
        "Brazil" to "巴西",
        "Poland/Belarus" to "波兰 / 白俄罗斯",
        "Canada" to "加拿大",
        "China" to "中国",
        "Singapore" to "新加坡",
        "Germany" to "德国",
        "European Union" to "欧盟",
        "South Africa" to "南非",
        "France" to "法国",
        "Israel" to "以色列",
        "Japan" to "日本",
        "Iran" to "伊朗",
        "United Kingdom / Global" to "英国 / 全球",
        "Russia" to "俄罗斯",
        "Taiwan" to "中国台湾",
        "Pan-Latin" to "拉丁美洲",
        "Spain" to "西班牙",
        "Turkey" to "土耳其",
        "United Nations" to "联合国"
    )
    override val regionNames = mapOf(
        "ALL OUTLETS" to "全部媒体",
        "GLOBAL" to "全球",
        "AMERICAS" to "美洲",
        "EUROPE" to "欧洲",
        "MIDDLE EAST" to "中东",
        "ASIA-PACIFIC" to "亚太",
        "SOUTH ASIA" to "南亚",
        "AFRICA" to "非洲",
        "NA" to "北美",
        "EU" to "欧洲",
        "AS" to "亚洲",
        "OC" to "大洋洲",
        "ME" to "中东",
        "SA" to "南美",
        "ALL" to "全球"
    )
    override val spectrumLabels = mapOf(
        "Left" to ("左翼" to "左翼"),
        "Center-Left" to ("中左翼" to "中左"),
        "Center" to ("中间派" to "中间"),
        "Center-Right" to ("中右翼" to "中右"),
        "Right" to ("右翼" to "右翼")
    )
    override val partyNames = mapOf(
        "Democratic Party" to "民主党",
        "Republican Party" to "共和党",
        "Libertarian Party" to "自由意志党",
        "Green Party" to "绿党",
        "Independent" to "独立派",
        "Labour Party" to "工党",
        "Conservative Party" to "保守党",
        "Liberal Democrats" to "自由民主党",
        "Reform UK" to "英国改革党",
        "SNP" to "苏格兰民族党",
        "Liberal Party" to "自由党",
        "NDP" to "新民主党",
        "Bloc Québécois" to "魁人政团",
        "SPD" to "社民党 (SPD)",
        "CDU/CSU" to "基民盟/基社盟",
        "Bündnis 90/Die Grünen" to "德国绿党",
        "FDP" to "自民党 (FDP)",
        "Die Linke" to "左翼党",
        "Renaissance" to "复兴党",
        "Nouveau Front Populaire" to "新人民阵线",
        "Les Républicains" to "共和党人",
        "EELV Greens" to "欧洲生态绿党",
        "BJP" to "印度人民党",
        "Indian National Congress" to "印度国大党",
        "AAP" to "平民党 (AAP)",
        "Regional Alliances" to "地方联盟",
        "LDP" to "自民党",
        "Constitutional Democratic Party" to "立宪民主党",
        "Komeito" to "公明党",
        "Nippon Ishin" to "日本维新会",
        "Australian Labor" to "澳大利亚工党",
        "Liberal-National Coalition" to "自由国家联盟",
        "Australian Greens" to "澳大利亚绿党",
        "Teal Independents" to "青绿独立派",
        "Fatah" to "法塔赫",
        "PLO Civic Coalition" to "公民联盟",
        "Independent Civic Voices" to "独立公民之声",
        "Humanitarian Desk" to "人道事务专席",
        "Workers' Party (PT)" to "劳工党 (PT)",
        "Liberal Party (PL)" to "自由党 (PL)",
        "MDB" to "巴西民主运动党",
        "PSOL" to "社会主义与自由党",
        "People Power Party" to "国民力量党",
        "Rebuilding Korea" to "祖国革新党",
        "Progressive / Labour" to "进步 / 劳工派",
        "Moderate / Centrist" to "温和 / 中间派",
        "Conservative / Market" to "保守 / 自由市场",
        "Green & Climate" to "绿党与气候",
        "Civic Independent" to "公民独立派"
    )
    override val broadcasterLangNames = mapOf(
        "English" to "英语",
        "French" to "法语",
        "Hindi" to "印地语",
        "Arabic" to "阿拉伯语",
        "French/German" to "法语 / 德语",
        "Portuguese" to "葡萄牙语",
        "Belarusian" to "白俄罗斯语",
        "Korean/English" to "韩语 / 英语",
        "Spanish" to "西班牙语",
        "German" to "德语",
        "Korean" to "韩语"
    )
    override val imageTypeLabels = mapOf(
        "DESALINATION" to "海水淡化与净水设施",
        "MEDICAL" to "儿童医疗后送走廊",
        "BAKERY" to "UNRWA 救援面包生产站",
        "INFRASTRUCTURE" to "22kV 高压输电电网修复",
        "MARITIME" to "国际法院海洋划界档案",
        "CLIMATE" to "太平洋深海监测浮标阵列",
        "ENERGY" to "34 keV 同步辐射层析光束线",
        "FINANCE" to "国际清算银行机构级结算网络",
        "SPORTS" to "国际体育光学追踪系统",
        "CARS" to "固态电池汽车实测认证",
        "AI" to "端侧神经网络算力基准",
        "MEDIA" to "动画与电子游戏数字保存库",
        "DEFAULT" to "客观三源事实核查新闻专线"
    )
    override val releaseLog = listOf(
        AppReleaseNote(
            version = CURRENT_RELEASE_VERSION,
            title = "折纸爱心图标、6 大语言、跨源聚合、听新闻、每日简报、文件夹与桌面小组件",
            summary = "全新折纸粉黑爱心图标、7 种语言变体与自动翻译、按语言匹配的本地 RSS 专线、跨媒体聚合核查与自定义/屏蔽信源、应用内直接拉取全文并保留进度、免提听新闻朗读、100% 本地零追踪每日简报与报道问答（及可选云端 Gemini AI）、文件夹/金句摘录/阅读统计、双风格桌面小组件、声呐与脉冲/九态交互物理、150% 缩放、Marin 心情与零滚动卡片。",
            isCurrent = true,
            oldHighlights = listOf(
                "初心起点 (Nothing News v1.0.0)：以极简黑白极客新闻阅读器起步，主打三源交叉核验。",
                "旧版局限 (v1.0.0 -> v2.1.0)：此前仅支持英文与固定 RSS、无音频朗读/小组件/文件夹统计或每日简报，全文需跳转浏览器、Nothing 浅色模式按钮易隐字且不支持字号缩放。"
            ),
            newHighlights = listOf(
                "6 大语言（7 种变体）与系统自动匹配：全面适配阿拉伯语 RTL 镜像排版、简/繁体中文、英语、法语、俄语和西班牙语，一键切换无残留英文。",
                "实时新闻与正文自动翻译：按当前语言加载本地新闻专线，任何新 RSS 报道与全文都会自动译为所选语言并本地高速缓存。",
                "跨媒体自动聚合、自定义 RSS 与屏蔽信源：自动将多家独立媒体报道归并核查，增强 JSON-LD 全文与配图过滤，支持新增验证自定义 RSS 并屏蔽干扰信源。",
                "免提听新闻（Android TTS 朗读）：支持单篇分段朗读、信息流连续队列或每日简报语音播报，具备 0.85x–1.5x 倍速、常驻迷你播放条与通知栏控制。",
                "100% 本地每日简报与报道问答（+ 可选云端 Gemini AI）：开箱即用的离线零追踪简报、要点总结与有据问答，并可在设置中按需开启 Firebase AI Logic Gemini 流式增强。",
                "阅读文件夹、金句摘录、阅读统计与双主题小组件：按自定义文件夹整理收藏、保存金句笔记、记录连读天数与分钟数，并在桌面添加 Nothing OS / Material You 小组件。",
                "第 1 步 Marin 语言卡、声呐粒子与零滚动卡片：新增声呐波纹点阵与柔和粒子排斥物理、Marin 心情切换 + 秘密彩蛋 #2、更新日志 Q 版新插画与零滚动完整卡片。",
                "全新折纸粉黑爱心图标：桌面图标、应用内顶栏徽标与 README 全面焕新。",
                "应用内完整报道与手动更新：点开新闻直接获取多段落全文、配图与核查要点，并保留已收藏文章的阅读进度。",
                "双主题状态徽章与交互物理：Nothing OS 脉冲红点矩阵与点击涟漪，Material You 9 种有机变形浮形及轻触弹跳。",
                "浅色模式对比度修复与 150% 缩放：修复浅色按钮文字隐身问题，新增全局 150% 字号调节、波浪/点阵进度条及触感振动开关。"
            )
        ),
        AppReleaseNote(
            version = "v2.1.0",
            title = "品牌升级：从 Nothing News 到 NewsThing",
            summary = "加入贡献者致谢殿堂、Android 实时系统预警与 Marin 零数据隐私承诺。",
            isCurrent = false
        ),
        AppReleaseNote(
            version = "v1.0.0",
            title = "Nothing News 首次发布",
            summary = "确立三源事实核查协议、信号红争议警示与本地离线收藏。"
        )
    )
}

val ZH_TW_STRINGS: AppText = object : AppText {
    override val navFeed = "新聞"
    override val navSaved = "已儲存"
    override val navSettings = "設定"
    override val navSavedCountFmt = "已儲存 (%d)"
    override val feedHeaderNothing = "NewsThing // 即時專線"
    override val feedHeaderMaterial = "NewsThing 動態"
    override val updatingWirePrefix = "更新中"
    override val updatingStories = "正在更新全文..."
    override val liveFullNothingFmt = "即時 %s • App 內全文"
    override val liveFullMaterial = "即時專線 • App 內完整閱讀"
    override val outletsSyncInFmt = "信源同步 // 倒數 %s"
    override val outletsCheckInFmt = "%s 後檢查信源"
    override val syncNowNothing = "[立即同步]"
    override val syncNowMaterial = "立即同步"
    override val tutorialButtonDesc = "互動引導與設定"
    override val searchFeedsDesc = "搜尋新聞專線"
    override val savedArchiveDesc = "離線儲存歸檔"
    override val appSettingsDesc = "應用程式設定與雙主題切換"
    override val searchWiresNothing = "搜尋專線、信源、標籤..."
    override val searchWiresMaterial = "搜尋報導、媒體或核查事實..."
    override val clearSearchDesc = "清除搜尋"
    override val closeDesc = "關閉"
    override val backDesc = "返回"

    override val globalOutletsNothing = "全球媒體 (A-Z) • 點擊篩選或釘選"
    override val globalOutletsMaterial = "全球媒體 (點擊篩選 • 星號釘選)"
    override val viewAzNothing = "[A-Z 目錄]"
    override val viewAzMaterial = "全部 A-Z"
    override val allChannelsLabel = "全部頻道"
    override val allBadgeShort = "全部"
    override val azDirNothing = "全球媒體名錄 (A-Z)"
    override val azDirMaterial = "100+ 全球認證媒體 (A-Z)"
    override val verifiedChannelsFmt = "%d 個認證全球頻道"
    override val searchChannelsNothing = "搜尋頻道 (CNN、BBC、半島電視台、DW...)"
    override val searchChannelsMaterial = "搜尋媒體或國家..."
    override val combinedGlobalNothing = "綜合全球專線 (全部頻道)"
    override val combinedGlobalMaterial = "綜合全球新聞流 (全部頻道)"
    override val combinedGlobalDesc = "匯集路透社、美聯社、CNN、BBC、半島電視台、NHK 與 DW"
    override val activeTag = "啟用"
    override val selectedTag = "已選"

    override val categoriesBtnNothingFmt = "分類 (%d)"
    override val categoriesBtnMaterialFmt = "我的分類 (%d)"
    override val chooseCategoriesDesc = "選擇「我的動態」關注的新聞分類"
    override val myFeedLensNothingFmt = "我的動態 // %1\$s • %2\$s%3\$s"
    override val myFeedLensMaterialFmt = "我的動態 • %1\$s • %2\$s%3\$s"
    override val myFeedSubFmt = "%d 個啟用分類 • 皇冠專屬智慧排序"
    override val worldWireNothing = "全球視野 // 全頻道與三源核查"
    override val worldWireMaterial = "全球新聞 • 無過濾國際專線"
    override val worldWireDesc = "匯集所有國際主流媒體與多元視角的認證報導"
    override val editNothing = "[編輯]"
    override val editMaterial = "自訂"
    override val palestineTitleNothing = "人道主義專報 // 巴勒斯坦與加薩"
    override val palestineTitleMaterial = "巴勒斯坦與加薩 • 實地核查報導"
    override val palestineDesc = "經 3 個獨立信源交叉驗證的人道、醫療與基礎設施通報（UN OCHA、WHO、ICRC）。"
    override val filteredNothingFmt = "已篩選 // %s"
    override val filteredMaterialFmt = "已篩選: %s"
    override val outletTagPrefix = "媒體:"
    override val resetNothing = "[重設]"
    override val resetMaterial = "重設"
    override val dispatchesCountNothingFmt = "三源交叉核查 // %d 篇報導"
    override val dispatchesCountMaterialFmt = "%d 篇認證報導"
    override val recheckNothing = "[重新核查]"
    override val reverifyMaterial = "重新驗證"
    override val refreshDesc = "重新整理新聞"
    override val noReportsNothing = "暫無符合目前篩選的報導"
    override val noReportsMaterial = "沒有相符的認證報導"
    override val noReportsHint = "請嘗試重設媒體或分類篩選，或切換到「全球」分頁。"
    override val resetAllNothing = "[重設全部篩選]"
    override val selectDispatchNothing = "請在左側選擇一篇報導查看三源核查詳情"
    override val selectDispatchMaterial = "選擇左側任意認證報導查看信源與事實詳情"

    override val contestedBadgeNothing = "存在爭議"
    override val contestedBadgeMaterial = "數據存在分歧"
    override val fullInApp = "App 內全文"
    override val inAppReady = "App 內已就緒"
    override val fullStoryReady = "全文已在 App 內載入"
    override val inAppReader = "App 內閱讀器"
    override val updatingStory = "正在擷取最新全文..."
    override val loadingFullStory = "正在載入 App 內完整報導..."
    override val updatedViaSync = "已透過背景同步更新"
    override val updatedJustNow = "剛剛已更新"
    override val checkedAtFmt = "%s 已核查"
    override val liveWireCurrentFmt = "即時專線更新於 %s"
    override val updatedAtFmt = "更新於 %s"
    override val cachedInApp = "全文已快取至本機"
    override val fullReportCaptionFmt = "%s // 完整核查報告"
    override val readMinutesNothingFmt = "約 %d 分鐘"
    override val readMinutesShortFmt = "%d 分鐘"
    override val readProgressPrefix = "閱讀"
    override val readingProgressLabel = "閱讀進度"
    override val savedReadingProgressPrefix = "已儲存閱讀進度"
    override val factPercentFmt = "可信度 %d%%"
    override val sourcesCountFmt = "%d 個信源"
    override val zeroBiasTag = "0% 偏見"
    override val wirePhotoNothing = "專線圖片 // 三源核驗"
    override val wirePhotoMaterial = "認證新聞配圖"
    override val readingPaneNothing = "閱讀檢視 // %s"
    override val verifiedWireMaterial = "認證專線"
    override val readerTextSizeDescFmt = "內文字體大小: %s"
    override val scaleCompactLabel = "精簡"
    override val scaleStandardLabel = "標準"
    override val scaleLargeLabel = "較大"
    override val scaleMediumLabel = "適中"
    override val scaleExtraLargeLabel = "特大"
    override val shareTitle = "分享核查報導"
    override val shareFooter = "經 NewsThing 三重獨立信源事實核查。"
    override val savedDesc = "已儲存"
    override val saveOfflineDesc = "離線儲存"
    override val chronologicalNothing = "核查事實摘要:"
    override val chronologicalMaterial = "核心核查事實:"
    override val sourceAuditNothing = "三大獨立信源交叉核查檔案"
    override val sourceAuditMaterial = "三源交叉驗證檔案"
    override val sourceAuditDesc = "每項陳述均經過至少 3 家獨立權威機構交叉核驗，剔除主觀情緒詞彙。"
    override val verifiedSourceDesc = "認證信源"
    override val verifiedTimeFmt = "核驗時間 // %s"
    override val discrepancyNothing = "[發現數據分歧 // 事實核查]"
    override val discrepancyMaterial = "已標記的聲明分歧"
    override val varianceNothing = "分歧比對:"
    override val varianceMaterial = "跨信源差異:"
    override val consensusNothing = "已確認的共識事實:"
    override val consensusMaterial = "多方確認的共識事實:"

    override val savedTitleNothing = "離線歸檔 // 已存新聞"
    override val savedTitleMaterial = "離線收藏庫"
    override val savedCountNothingFmt = "本機已快取 %d 篇報導"
    override val savedCountMaterialFmt = "離線可閱讀 %d 篇文章"
    override val clearAllNothing = "[全部清空]"
    override val clearAllMaterial = "清空全部"
    override val offlineActiveNothing = "離線持久化已就緒"
    override val offlineActiveMaterial = "離線閱讀模式已啟用"
    override val offlineActiveDesc = "即使沒有網路連線，已儲存報導的完整內文、圖片與三源核查仍可隨時瀏覽。"
    override val savedSearchNothing = "搜尋已儲存報導與信源..."
    override val savedSearchMaterial = "搜尋離線收藏庫..."
    override val offlineEmptyNothing = "離線歸檔為空"
    override val offlineEmptyMaterial = "暫無離線儲存的報導"
    override val offlineEmptyHint = "點擊任意新聞卡片上的書籤圖示，即可將其儲存至本機離線閱讀。"
    override val browseWiresNothing = "瀏覽即時專線"
    override val browseWiresMaterial = "瀏覽全球新聞"
    override val noSavedMatchNothing = "找不到相符的已儲存報導"
    override val noSavedMatchMaterial = "沒有相符的收藏報導"
    override val clearSearchNothing = "[清除搜尋]"
    override val clearSearchMaterial = "清除搜尋"
    override val clearDialogNothing = "清空本機離線歸檔？"
    override val clearDialogMaterial = "確定清空所有已儲存報導？"
    override val clearDialogBodyFmt = "此操作將從裝置本機儲存空間永久移除全部 %d 篇已儲存報導，無法復原。"
    override val clearConfirmNothing = "確認清空"
    override val cancelNothing = "取消"
    override val cancelMaterial = "取消"
    override val removeOfflineDesc = "從離線儲存中移除"

    override val ptrChecking = "正在核查即時專線..."
    override val ptrPull = "下拉重新整理新聞"

    override val settingsTitleNothing = "系統設定"
    override val settingsTitleMaterial = "設定"
    override val languageSectionNothing = "語言 // 自動匹配或手動切換"
    override val languageSectionMaterial = "應用程式語言"
    override val languageAutoTitleNothing = "跟隨裝置預設 (自動)"
    override val languageAutoTitleMaterial = "跟隨裝置預設 (自動)"
    override val languageAutoDescFmt = "已匹配裝置預設語言: %s"
    override val languageManualNote = "即時切換全 App 介面、Marin 語音、系統通知與全部內建新聞。"
    override val designSystemNothing = "視覺設計引擎"
    override val designSystemMaterial = "設計風格系統"
    override val nothingOsTitle = "NOTHING OS (極簡黑白)"
    override val nothingOsDesc = "高對比工業黑白、Space Mono 點陣字體、1px 邊框與訊號紅點綴。"
    override val materialYouTitle = "Material You (靈動 M3)"
    override val materialYouDesc = "動態桌布取色、幾何變換圖形、靈動觸覺回饋與優雅編輯排版。"
    override val activeDesc = "使用中"
    override val darkThemeNothing = "OLED 純黑深色模式"
    override val darkThemeMaterial = "深色模式"
    override val darkNothingDesc = "OLED 純黑 (#0D0D0D) 像素級省電護眼。"
    override val lightNothingDesc = "高對比紙感淺色 (#F4F4F4) 明亮介面。"
    override val darkMaterialDesc = "深邃夜間柔和質感表面配色。"
    override val lightMaterialDesc = "通透自適應日間淺色表面。"
    override val hapticsNothing = "觸覺回饋 // 機械微震"
    override val hapticsMaterial = "靈動觸覺回饋"
    override val hapticsNothingOn = "按鈕、圖形與紅點漣漪均提供清脆微震回饋。"
    override val hapticsMaterialOn = "開關、卡片與懸浮圖形均支援彈性觸感震動。"
    override val hapticsMuted = "全應用程式觸覺震動已靜音。"
    override val myFeedCardNothing = "我的動態客製 // 皇冠專區"
    override val myFeedCardMaterial = "我的動態個人化"
    override val wizardNothing = "[精靈]"
    override val wizardMaterial = "設定精靈"
    override val notifCardNothing = "系統推播 // 預警偏好"
    override val notifCardMaterial = "突發新聞預警"
    override val notifCardDesc = "零追蹤的本機嚴格過濾通知，僅於符合條件時觸發:"
    override val notifNaturalTitle = "海外重大自然災害"
    override val notifNaturalDesc = "規模 7.0+ 地震、海嘯與強颱"
    override val notifHumanitarianTitle = "巴勒斯坦與加薩人道專線"
    override val notifHumanitarianDesc = "UN OCHA、UNRWA 與紅十字會認證快訊"
    override val notifHealthTitle = "WHO 全球公共衛生警報"
    override val notifHealthDesc = "世衛組織官方疫情與衛生應急通報"
    override val notifScienceTitle = "全球科學與氣候遙測"
    override val notifScienceDesc = "同步輻射物理、氣候與環境觀測數據"
    override val notifEconomyTitle = "全球經濟與央行動態"
    override val notifEconomyDesc = "國際清算結算與宏觀市場通報"
    override val bgEngineNothing = "背景同步引擎與權限"
    override val bgEngineMaterial = "背景更新與同步"
    override val factProtocolNothing = "三源事實核查準則"
    override val factProtocolMaterial = "三重信源核驗準則"
    override val factProtocolBody = "1. 三源強制標準：每篇報導必須獲得至少 3 家獨立權威機構（如 UN OCHA、WHO、ICRC、AP、Reuters、ESA、BIS）驗證方可發布。\n\n2. 分歧審計標記：當出現數字衝突或傳聞時，系統會以醒目的訊號紅框列出各方差異與已確認共識。\n\n3. 透明信源檔案：每篇報導均附上原文摘錄、信源等級及發布時間戳記。\n\n4. 零偏見去情緒化：自動過濾煽動性形容詞，維持 100% 客觀事實陳述。"
    override val tutorialCardNothing = "互動式動畫指南"
    override val tutorialCardMaterial = "應用指南與動畫展示"
    override val tutorialCardDesc = "重溫語言選擇器、三源核查協議、爭議紅標警報與雙主題切換體驗。"
    override val replayNothing = "[重播]"
    override val playMaterial = "播放"
    override val latestBadgeFmt = "最新 %s"
    override val currentBadge = "目前版本"
    override val whatsOldNothing = "舊版回顧 // NOTHING NEWS 時期"
    override val whatsOldMaterial = "過往階段（Nothing News 時期）"
    override val whatsNewNothing = "全新進化 // NEWSTHING 亮點"
    override val whatsNewMaterial = "全新進化（NewsThing 躍遷）"
    override val marinUpdateWatchNothing = "MARIN // 更新守望"
    override val marinUpdateWatchMaterial = "Marin 的更新守望"
    override val marinUpdateWatchNote = "\"天啊，我真的超喜歡這些新更新！因為就算我是日本人，現在也能用任何一種語言聊新聞囉——真的超神對吧？！✨ 悄悄跟你說……小知識：NewsThing 在開發期間其實有個超機密的動漫代號喔，試著點擊最上面的應用程式標題就知道我為什麼會在這裡~\""
    override val kernelVersionNothingFmt = "NEWSTHING // 核心 %s"
    override val kernelVersionMaterialFmt = "NewsThing %s"
    override val buildLine = "建置 2026.11 // 三源核查引擎運作中"
    override val madeByDemonBadge = "MADE BY DEMON"
    override val madeByDemonFooter = "Made By Demon"
    override val noBrowserToastFmt = "找不到可開啟 %s 的瀏覽器應用程式"

    override val yourCountryNothingFmt = "您的國家或地區 // %s"
    override val yourCountryMaterialFmt = "國家與地區 (%s)"
    override val politicalLensNothing = "政治視角匹配模式"
    override val politicalLensMaterial = "政黨與政治光譜匹配"
    override val modePartiesNothing = "政黨"
    override val modePartiesMaterial = "政黨"
    override val modeSpectrumNothing = "光譜"
    override val modeSpectrumMaterial = "光譜"
    override val modeNonPartisanNothing = "無黨派"
    override val modeNonPartisanMaterial = "無黨派"
    override val countryPartiesPromptFmt = "選擇關注 %s 的黨派立場（依然保持多方事實平衡）:"
    override val nonPartisanInfo = "優先推播中立非黨派機構（UN、路透社、美聯社、WHO、NOAA、ESRF）。"
    override val allSidesNothing = "多方對照視角"
    override val allSidesMaterial = "顯示各方對照視角"
    override val allSidesDesc = "保留經核查的對照觀點，讓您全面掌握不同立場的事實依據。"
    override val newsCategoriesNothingFmt = "新聞分類 (%d 個已啟用)"
    override val newsCategoriesMaterialFmt = "我的新聞分類 (%d 個已選)"
    override val selectAllNothing = "[全選]"
    override val selectAllMaterial = "全選"
    override val clearNothing = "[清空]"
    override val clearMaterial = "清空"
    override val chooseGenresNothing = "[選擇新聞領域]"
    override val chooseGenresMaterial = "選擇感興趣分類"
    override val genresActiveFmt = "已啟用 %d 個分類（體育、科技、汽車、AI、氣候等）。"
    override val genresInfoNote = "涵蓋體育、科技、汽車、AI、遊戲娛樂、國際政治、健康與氣候。"
    override val pickerTitleNothing = "選擇新聞分類"
    override val pickerTitleMaterial = "選擇新聞分類"
    override val pickerSubtitleFmt = "已選 %d 個 • 即時同步「我的動態」與頂部篩選列"
    override val applyCategoriesNothing = "套用分類"
    override val doneMaterial = "完成"
    override val textSizeNothing = "全域字體大小 // 無障礙調整"
    override val textSizeMaterial = "全域字體縮放 (100% – 150%)"
    override val textSizeDesc = "將全 App 標題、內文、按鈕與選單放大至最高 150%。"
    override val scale100 = "100% (預設)"
    override val scale125 = "125% (大字)"
    override val scale150 = "150% (最大)"
    override val scalePreviewNothingFmt = "目前 %d%% 縮放預覽"
    override val scalePreviewMaterialFmt = "即時預覽 (%d%%)"
    override val scalePreviewTitle = "認證頭條效果預覽"
    override val scalePreviewBody = "無論標題、信源引文還是導覽標籤，都能舒適清晰地閱讀。"
    override val resetButtonNothing = "[重設]"
    override val resetButtonMaterial = "重設"
    override val bgAllowedNothing = "背景運作 // 已允許"
    override val bgAllowedMaterial = "已開啟無限制背景同步"
    override val bgAllowNothing = "允許背景不受限運作"
    override val bgAllowMaterial = "允許背景重新整理（建議）"
    override val bgAllowedDesc = "已豁免電池最佳化，確保突發新聞即時送達。"
    override val bgAllowDesc = "防止 Android 休眠模式暫停背景新聞核查任務。"
    override val okBadge = "已就緒"
    override val allowBgNothing = "允許"
    override val allowMaterial = "允許"
    override val notifGrantedSync = "通知預警權限已授予"
    override val notifAllowSync = "開啟背景預警通知"
    override val notifSyncDesc = "Android 13+ 即時背景同步與緊急警報所需權限。"
    override val allowCapsNothing = "允許"
    override val workmgrNothing = "WORKMANAGER 自動同步 (15分鐘)"
    override val workmgrMaterial = "WorkManager 定時同步 (每15分鐘)"
    override val workmgrDesc = "省電模式每 15 分鐘自動完成一輪背景事實核查。"
    override val liveSvcNothing = "即時背景守衛服務 (即時)"
    override val liveSvcMaterial = "即時背景監聽通知"
    override val liveSvcDesc = "維持低功耗前景監控服務，第一時間推播重大快訊。"

    override val zeroTelemetryNothing = "MARIN // 零數據收集承諾"
    override val zeroTelemetryMaterial = "零數據隱私承諾"
    override val privacyQuote = "「所有資料都只留在你的手機裡——沒有帳號、沒有追蹤器、沒有統計埋點，乾乾淨淨！」"
    override val privacyBody = "NewsThing 直接從權威公共機構和公開 RSS 擷取事實資訊。你的收藏、國家偏好與離線文章絕不會上傳到任何伺服器。"
    override val deviceAlertsGrantedNothing = "系統通知 // 已開啟"
    override val deviceAlertsGrantedMaterial = "裝置通知已啟用"
    override val deviceAlertsAllowNothing = "開啟系統通知權限"
    override val deviceAlertsAllowMaterial = "啟用突發新聞警報"
    override val deviceAlertsGrantedDesc = "已為您的訂閱頻道建立真實 Android 通知頻道。"
    override val deviceAlertsAllowDesc = "Android 13+ 需要此權限以在鎖定畫面送達緊急快訊。"
    override val testNothing = "[測試]"
    override val testMaterial = "發送測試"
    override val notifOverlayNothing = "系統通知權限提示"
    override val notifOverlayMaterial = "安全獲取即時資訊"
    override val marinAlertsNothing = "MARIN // 即時突發警報"
    override val marinAlertsMaterial = "開啟即時事實警報"
    override val marinAlertsPitch = "授予系統通知權限後，當發生 7.0+ 強震、加薩人道救援通報或 WHO 健康警報時，NewsThing 可第一時間提醒您——全程零追蹤！"
    override val notNowNothing = "[暫不]"
    override val notNowMaterial = "暫不開啟"
    override val allowNotifsNothing = "允許通知"
    override val allowNotifsMaterial = "允許警報"
    override val hallOfFameNothing = "NEWSTHING 貢獻者 // 榮譽殿堂"
    override val hallOfFameMaterial = "NewsThing 貢獻者殿堂"
    override val marinShoutoutNothing = "MARIN // 特別鳴謝"
    override val marinShoutoutMaterial = "Marin 的特別致謝"
    override val marinShoutoutSub = "在 Reddit 上正式為本應用程式賜名「NewsThing」。"
    override val profileNothing = "[個人頁]"
    override val redditLinkMaterial = "開啟 Reddit"

    override val setupStepNothingFmt = "引導設定 // 第 %1\$d 步 / 共 %2\$d 步"
    override val setupStepMaterialFmt = "NewsThing 初始化 • 第 %1\$d 步 / 共 %2\$d 步"
    override val skipNothing = "[跳過]"
    override val skipMaterial = "跳過"
    override val upgradeSyncNothing = "版本升級同步 // 已完整保留您的舊版設定與收藏報導"
    override val marinGuideNothing = "喜多川海夢 // 專屬嚮導"
    override val marinGuideMaterial = "喜多川海夢 • 嚮導"
    override val marinNameNothing = "MARIN"
    override val marinNameMaterial = "Marin"
    override val backCapsNothing = "<- 上一步"
    override val backMaterial = "上一步"
    override val nextButtonsNothing = listOf(
        "下一步: 視覺主題 ->",
        "下一步: 全球媒體 ->",
        "下一步: 突發預警 ->",
        "下一步: 隱私保護 ->",
        "下一步: 三源核查 ->",
        "下一步: 我的動態 ->",
        "下一步: 新聞分類 ->",
        "下一步: 背景同步 ->",
        "查看總覽 ->",
        "初始化 // 開啟資訊流"
    )
    override val nextButtonsMaterial = listOf(
        "下一步: 設計引擎 ->",
        "下一步: 全球媒體 ->",
        "下一步: 預警主題 ->",
        "下一步: 零追蹤隱私 ->",
        "下一步: 事實核查 ->",
        "下一步: 我的動態 ->",
        "下一步: 新聞分類 ->",
        "下一步: 背景同步 ->",
        "預覽並啟動 ->",
        "開啟即時資訊流"
    )
    override val tutorialDialogues = listOf(
        "嗨嗨~! 歡迎來到 NewsThing!! 💕 看這裡看這裡，我專門為你舉起了語言選擇卡喔~! 首先要說的是，NewsThing 已經自動幫你配對好手機系統的預設語言啦！是不是超級方便?! ✨\n\n不過呢，如果你想換成阿拉伯語、簡體中文、繁體中文、英語、法語、俄語或西班牙語來閱讀全部內容，選擇超多的！只要直接點擊這張卡片上的任意語言，一瞬間——整個 App、我的所有提示、通知提醒還有全部內建新聞都會立刻切換過去！簡直像魔法一樣! 🪄\n\n選好最順手的語言，我們就出發吧! 🏃‍♀️💨",
        "太棒啦，語言搞定，接下來選選新聞的顏值風格吧！Nothing OS 是那種超酷的純黑 OLED 極簡風配上 Space Mono 點陣字體，超級有科技質感！而 Material You 則是軟萌又高級的靈動幾何圖形加上 Google 動態取色——就像給新 Cosplay 挑最完美的彩妝盤一樣開心！快點下面的任意卡片即時預覽一下，挑出最對味的風格吧！",
        "而且不只顏值能打，內容也超級豪華喔！我們收錄了 100 多家認證國際媒體，從 CNN、BBC 到半島電視台、德國之聲、路透社和 NHK——簡直把環球視野裝進螢幕裡！最讚的是，點一下星星就能釘選最愛頻道，以後你的專屬最愛永遠排在最前面，妥妥的 VIP 待遇！",
        "另外一定要關注全球真正重要的突發消息！你可以開啟海外重大自然災害警報——比如強震和海嘯，真的超重要！還可以訂閱加薩和巴勒斯坦人道主義救援專線……那些孩子真的太讓人心疼了。還有世衛組織 WHO 健康警報！就像給手機裝了一張可靠的安全網，隨時掌握關鍵真相。",
        "認真說一句——這裡的隱私保護可是 100% 動真格的！真的零帳號登入、零追蹤 Cookie、零統計埋點，也沒有偷窺閱讀記錄的伺服器！從釘選頻道、離線新聞到你的偏好設定，全都只儲存在你自己的手機裡，乾淨清爽零負擔！",
        "說起來，看新聞最討厭的就是標題互相打架對吧？根本不知道該信誰！正因為這樣，NewsThing 規定每則新聞必須有至少 3 家獨立國際信源互相印證——就像一群靠譜摯友幫你一起核對事實！萬一傷亡人數或說法出現衝突，系統會立刻用超顯眼的訊號紅高亮標出差異，讓人一眼看清重點，超安心對吧?!",
        "哇哦快看這裡！底部那個可愛的小皇冠圖示點進去就是你的 VIP 專屬「我的動態」！選好所在國家，再挑關注的黨派立場、寬泛光譜或者直接選無黨派模式！最棒的是還能開啟「多方對照模式」，照樣看到各立場的平衡事實！接下來我們就來挑最愛的新聞分類！",
        "嗡嗡嗡——快看這身賽車女郎穿搭！接下來是超燃的環節：挑選你最上頭的新聞品類！你像我一樣喜歡超跑、F1 賽車和電動跑車嗎？！還是超想追前沿 AI 突破、機器人和熱門遊戲資訊？！世界體育、氣候科學、太空探索和全球財經也都配齊了！挑好你的專屬清單，或者直接全選做全能資訊狂人！準備好了嗎？GOOO！",
        "聽好聽好！就算你沒盯著螢幕，NewsThing 也能在背景默默幫你擷取核驗後的國際快訊和突發警報喔！只要點一下下面的「允許」開啟電池白名單和通知權限就行，超簡單！而且 WorkManager 定時同步或者即時前景監聽開關全由你自己掌控，百分之百本機自由控制，超酷的吧！",
        "好耶！所有設定都完美鎖定了！對了，做這個 App 的獨立開發者專門託我跟你說一句：『這個應用程式真的就只有我一個人寫程式碼，但我保證一定會持續更新維護，有問題儘管告訴我，我一定修！』哇，真的只有一個人嗎？！這種熱愛太讓人敬佩了！放心吧，我也會一直蹲在更新日誌裡幫大家盯著進度，記得常去 GitHub 倉庫看看新版本喔！現在點擊初始化，開啟你的即時資訊之旅吧！"
    )
    override val chooseLanguageNothing = "點擊卡片切換語言 // 自動或手動"
    override val chooseLanguageMaterial = "選擇您的偏好語言"
    override val languageDetectedChipFmt = "跟隨手機 (%s)"
    override val chooseEngineHeader = "選擇視覺引擎:"
    override val nothingCardTutorialDesc = "純黑 OLED，Space Mono 點陣字體，1px 銳利邊框，訊號紅脈動光點。"
    override val materialCardTutorialDesc = "動態桌布取色、有機波浪幾何輪廓與優雅襯線排版。"
    override val activeCheckCaps = "已啟用 ✓"
    override val selectCaps = "選擇"
    override val globalBroadcastersHeader = "點擊星標收藏全球媒體:"
    override val pinnedCountFmt = "已釘選 %d 個"
    override val breakingChannelsHeader = "開關突發新聞預警頻道:"
    override val privacyStepHeaderNothing = "零追蹤 // 本機保險庫"
    override val privacyStepHeaderMaterial = "100% 本機裝置隱私"
    override val privacyStepBullets = "• 無需註冊帳號、無需登入、不建雲端檔案\n• 無廣告 SDK、無統計埋點、無行為追蹤\n• 離線報導、國家與政治偏好及預警設定僅存於本機"
    override val triSourceHeader = "每篇報導須經 ≥ 3 個獨立信源交叉核查"
    override val triSourceConsensus = "98.6% 事實共識"
    override val triSourceBullets = "• 即時比對官方一手文獻 (UN、WHO、ICRC、ESA、BIS)\n• 剝離主觀修辭，維持 0% 情緒偏見\n• 對衝突或存疑數字使用訊號紅警告框明確標出"
    override val summaryLanguageLabel = "目前語言"
    override val summaryEngineLabel = "視覺引擎"
    override val summaryCountryLensLabel = "國家與視角"
    override val summaryTopicsPinnedLabel = "分類與釘選"
    override val summaryTextSizeLabel = "全域字號"
    override val summaryBgAlertsLabel = "背景更新"
    override val summaryTopicsFmt = "%1\$d 個分類 • %2\$d 家媒體"
    override val summaryOutletsFmt = "已釘選 %d 家媒體"
    override val summaryAlertsFmt = "%1\$d 類預警 • %2\$s"
    override val summaryBgLive = "即時監聽服務已開啟"
    override val summaryBgWorkmgr = "定時自動同步已開啟"
    override val summaryBgManual = "手動重新整理"
    override val summaryGithubNothing = "GITHUB 更新與開源倉庫"
    override val summaryGithubMaterial = "GitHub 更新與版本日誌"

    override val allPartiesBadge = "全部黨派"
    override val partiesCountFmt = "%d 個黨派"
    override val allSidesBadge = "多方對照"
    override val nonPartisanBadge = "無黨派"
    override val partyMatchBadge = "立場匹配"
    override val pinnedBadge = "已釘選"
    override val globalWireBadge = "全球專線"
    override val deskBadgeFmt = "%s 專台"

    override val channelDisastersName = "海外自然災害"
    override val channelDisastersDesc = "地震、海嘯、火山噴發及強熱帶氣旋。"
    override val channelHumanitarianName = "人道主義與加薩專線"
    override val channelHumanitarianDesc = "UN OCHA、UNRWA 與紅十字會人道救援簡報。"
    override val channelHealthName = "WHO 全球健康警報"
    override val channelHealthDesc = "世界衛生組織傳染病與突發公共衛生通知。"
    override val channelWireName = "認證全球綜合快訊"
    override val channelWireDesc = "經 3 個信源核驗的科技、氣候與經濟要聞。"
    override val liveAlertsActiveTitle = "NewsThing // 即時警報已啟用"
    override val liveAlertsActiveText = "三源核查全球預警推播已開啟，全程零數據追蹤。"
    override val liveAlertsActiveBig = "已為您啟用地震、海嘯、人道救援專線與 WHO 警報通知。所有偏好嚴格儲存在本機。"
    override val contestedClaimNotifTag = " [已標記存疑分歧]"
    override val notifConsensusFmt = " (%1\$d%% 共識 • 來自 %2\$d 個認證信源)"
    override val notifSubFmt = "%1\$d%% 可信度 • %2\$d 信源"
    override val liveSyncChannelName = "背景即時專線監聽"
    override val liveSyncChannelDesc = "可選的低功耗前景監聽服務，加速獲取認證突發快訊。"
    override val liveSyncTitle = "NewsThing 即時監聽運作中"
    override val liveSyncStatus = "正在核驗國際權威媒體與災害專線。"
    override val repoSyncLiveStatus = "即時同步完成 // 已核查全球媒體"
    override val repoSyncBaselineStatus = "同步完成 // 基線專線已核驗"
    override val repoSyncOfflineStatus = "離線快取 // 已核驗報導可用"
    override val repoJustNow = "剛剛"

    override val briefingTitle = "每日核查簡報"
    override val dailyBriefingBtn = "每日簡報"
    override val summaryHeaderLocal = "裝置端離線摘要"
    override val sourcesLabelShort = "個信源"
    override val qaGroundedPrefix = "基於內文與信源審計結果："
    override val briefingOnDeviceBadge = "100% 本機離線 • 零追蹤"
    override val briefingCloudBadge = "雲端 Gemini AI • 選用"
    override val briefingTopVerified = "高可信重點要聞"
    override val briefingKeyNumbers = "關鍵數字與指標"
    override val briefingContestedRadar = "分歧聲明雷達"
    override val briefingListenBtn = "收聽每日簡報"
    override val aiSummaryBtn = "重點摘要與問答"
    override val aiAskStoryBtn = "AI 問答"
    override val aiAskPlaceholder = "追問數字、信源或時間軸..."
    override val aiAskSend = "傳送問題"
    override val aiPrivacyLocalNote = "100% 在本機裝置離線運行，零數據追蹤。"
    override val aiPrivacyCloudNote = "正透過選用的雲端 Gemini AI 串流生成（隨時可在設定關閉）。"
    override val aiQuickPrompts = listOf("關鍵數據？", "誰確認了消息？", "有分歧嗎？")

    override val listenModeLabel = "語音收聽"
    override val listenToFeed = "收聽"
    override val listenPlay = "播放"
    override val listenPause = "暫停"
    override val listenNext = "下一則"
    override val listenPrevious = "上一則"
    override val listenStop = "停止"
    override val listenParagraphFmt = "第 %1\$d/%2\$d 段"
    override val listenQueueFmt = "第 %1\$d/%2\$d 篇"
    override val listenNotifChannelName = "免持語音播報"
    override val ttsSpeedSettingsTitle = "語音播報語速"
    override val ttsSpeedSettingsDesc = "調整報導與每日簡報預設的文字轉語音播報速度。"

    override val manageSourcesBtn = "信源管理"
    override val customRssTitle = "自訂 RSS 來源與封鎖媒體"
    override val customRssNameHint = "媒體名稱（如：科學日報）"
    override val customRssUrlHint = "RSS 或 Atom 網址 (https://...)"
    override val customRssAddBtn = "驗證並新增"
    override val customRssTesting = "正在驗證 RSS..."
    override val customRssAddedFmt = "已驗證並新增：%s"
    override val customRssInvalidError = "無效的 RSS/Atom 網址或無法連線。"
    override val mutedSourcesTitle = "封鎖特定媒體"
    override val muteSourceLabel = "封鎖信源"
    override val unmuteSourceLabel = "取消封鎖"

    override val cloudAiSettingsTitle = "選用雲端 Gemini AI"
    override val cloudAiSettingsDesc = "本機離線分析預設始終開啟。啟用雲端 Gemini AI 可體驗串流簡報與多輪報導問答。"
    override val cloudAiToggleLabel = "啟用雲端 Gemini AI（自願開啟）"

    override val readingStatsTitle = "每日閱讀統計"
    override val statsStreakDaysFmt = "連續 %d 天"
    override val statsArticlesReadFmt = "已讀 %d 篇"
    override val statsMinutesFmt = "%d 分鐘"
    override val statsListenedFmt = "收聽 %d 篇"

    override val folderAll = "全部"
    override val folderGeneral = "預設"
    override val folderSaveTo = "資料夾"
    override val folderNewHint = "新資料夾名稱..."
    override val savedTabStories = "文章"
    override val savedTabQuotes = "摘錄"
    override val saveQuoteBtn = "摘錄"
    override val quoteSavedMsg = "佳句摘錄已儲存！"
    override val quoteNoteHint = "選填筆記..."
    override val noQuotesYet = "尚無已儲存的摘錄。開啟任意報導並點擊「摘錄」即可收藏段落。"

    override val widgetTopStoryTag = "高可信推薦"
    override val widgetBriefingShortcut = "簡報"
    override val widgetListenShortcut = "收聽"
    override val widgetNoSavedHint = "點擊開啟即時核查新聞"

    override val marinMoodTitle = "MARIN // 心情與彩蛋"
    override val marinMoodSwitchHint = "點擊海夢切換心情狀態"
    override val marinMoodLabels = mapOf(
        "BRIEFING" to ("簡報主播" to "都準備好囉！隨時點擊每日簡報，30 秒掌握跨媒體核心真相。"),
        "STREAK" to ("連讀達人" to "今天的閱讀打卡超棒——繼續累積核查事實吧！"),
        "LISTEN" to ("免持聽新聞" to "戴上耳機，讓語音收聽模式帶你輕鬆聽完整個新聞流！"),
        "DETECTIVE" to ("事實偵探" to "只要兩家媒體給出不同數字，我馬上會在卡片上高亮標出！"),
        "NIGHT_OWL" to ("深夜專線" to "零追蹤器、零 Cookie、零帳號——深夜看新聞也完全屬於你自己。")
    )
    override val marinTriviaBtn = "解鎖秘密 #2：雙引擎與製作秘聞"
    override val marinTriviaTitle = "代號海夢 • 秘密 #2"
    override val marinTriviaSubtitle = "雙主題引擎與零追蹤檔案"
    override val marinTriviaBody = "\"秘密 #2 已解鎖！NewsThing 無需任何帳號，預設直接於你的手機本機產生每日簡報，同時能在 OLED Nothing 點陣與靈動 Material You 幾何之間即時切換！\""
    override val marinTriviaBullets = listOf(
        "雙視覺引擎：同一套狀態即時切換——Nothing OS 聲納波紋對比 Material You 動態粒子。",
        "預設零追蹤：新聞與分析均保留於本機，除非你在設定中主動開啟雲端 Gemini AI。",
        "語音與聚合：匹配目前語言的母語 RSS 專線，自動將多家媒體同題報導聚合成真實三源審計。"
    )
    override val marinTriviaClose = "關閉"

    override val categoryNames = mapOf(
        "ALL WIRES" to "全部專線",
        "SPORTS" to "體育",
        "TECH" to "科技",
        "CARS" to "汽車",
        "AI" to "人工智慧",
        "ECONOMY" to "經濟",
        "ENTERTAINMENT" to "娛樂",
        "HEALTH" to "健康",
        "CLIMATE" to "氣候",
        "PALESTINE & GAZA" to "巴勒斯坦與加薩",
        "GLOBAL" to "全球",
        "TECH & SCIENCE" to "科技與科學",
        "NATURAL DISASTERS" to "自然災害"
    )
    override val topicLabels = mapOf(
        "SPORTS" to ("體育賽事" to "體育"),
        "TECH_SCIENCE" to ("科技與數位" to "科技"),
        "CARS_MOBILITY" to ("汽車與電動車" to "汽車"),
        "AI_ROBOTICS" to ("AI 與機器人" to "AI"),
        "ECONOMY_FINANCE" to ("經濟與金融市場" to "經濟"),
        "ECONOMY_MARKETS" to ("經濟與金融市場" to "經濟"),
        "GAMING_MEDIA" to ("遊戲與文化娛樂" to "文娛"),
        "CULTURE_SPACE" to ("太空與科學探索" to "太空"),
        "HEALTH_MEDICINE" to ("醫療與健康" to "健康"),
        "CLIMATE_DISASTERS" to ("氣候與災害監測" to "氣候"),
        "WORLD_POLITICS" to ("國際政治" to "國際"),
        "NATIONAL_POLICY" to ("國內政策" to "政策"),
        "HUMANITARIAN" to ("人道主義援助" to "人道")
    )
    override val countryNames = mapOf(
        "US" to "美國",
        "UK" to "英國",
        "CA" to "加拿大",
        "DE" to "德國",
        "FR" to "法國",
        "IN" to "印度",
        "JP" to "日本",
        "AU" to "澳洲",
        "PS" to "巴勒斯坦",
        "BR" to "巴西",
        "KR" to "韓國",
        "GLOBAL" to "全球 / 不限國家",
        "United States" to "美國",
        "Australia" to "澳洲",
        "Pan-African" to "泛非洲",
        "India" to "印度",
        "Qatar" to "卡達",
        "UAE/Saudi" to "阿聯酋 / 沙烏地",
        "UAE" to "阿聯酋",
        "South Korea" to "韓國",
        "Franco-German" to "法德聯合",
        "United Kingdom" to "英國",
        "Brazil" to "巴西",
        "Poland/Belarus" to "波蘭 / 白俄羅斯",
        "Canada" to "加拿大",
        "China" to "中國",
        "Singapore" to "新加坡",
        "Germany" to "德國",
        "European Union" to "歐盟",
        "South Africa" to "南非",
        "France" to "法國",
        "Israel" to "以色列",
        "Japan" to "日本",
        "Iran" to "伊朗",
        "United Kingdom / Global" to "英國 / 全球",
        "Russia" to "俄羅斯",
        "Taiwan" to "台灣",
        "Pan-Latin" to "拉丁美洲",
        "Spain" to "西班牙",
        "Turkey" to "土耳其",
        "United Nations" to "聯合國"
    )
    override val regionNames = mapOf(
        "ALL OUTLETS" to "全部媒體",
        "GLOBAL" to "全球",
        "AMERICAS" to "美洲",
        "EUROPE" to "歐洲",
        "MIDDLE EAST" to "中東",
        "ASIA-PACIFIC" to "亞太",
        "SOUTH ASIA" to "南亞",
        "AFRICA" to "非洲",
        "NA" to "北美",
        "EU" to "歐洲",
        "AS" to "亞洲",
        "OC" to "大洋洲",
        "ME" to "中東",
        "SA" to "南美",
        "ALL" to "全球"
    )
    override val spectrumLabels = mapOf(
        "Left" to ("左翼" to "左翼"),
        "Center-Left" to ("中左翼" to "中左"),
        "Center" to ("中間派" to "中間"),
        "Center-Right" to ("中右翼" to "中右"),
        "Right" to ("右翼" to "右翼")
    )
    override val partyNames = mapOf(
        "Democratic Party" to "民主黨",
        "Republican Party" to "共和黨",
        "Libertarian Party" to "自由意志黨",
        "Green Party" to "綠黨",
        "Independent" to "獨立派",
        "Labour Party" to "工黨",
        "Conservative Party" to "保守黨",
        "Liberal Democrats" to "自由民主黨",
        "Reform UK" to "英國改革黨",
        "SNP" to "蘇格蘭民族黨",
        "Liberal Party" to "自由黨",
        "NDP" to "新民主黨",
        "Bloc Québécois" to "魁人政團",
        "SPD" to "社民黨 (SPD)",
        "CDU/CSU" to "基民盟/基社盟",
        "Bündnis 90/Die Grünen" to "德國綠黨",
        "FDP" to "自民黨 (FDP)",
        "Die Linke" to "左翼黨",
        "Renaissance" to "復興黨",
        "Nouveau Front Populaire" to "新人民陣線",
        "Les Républicains" to "共和黨人",
        "EELV Greens" to "歐洲生態綠黨",
        "BJP" to "印度人民黨",
        "Indian National Congress" to "印度國大黨",
        "AAP" to "平民黨 (AAP)",
        "Regional Alliances" to "地方聯盟",
        "LDP" to "自民黨",
        "Constitutional Democratic Party" to "立憲民主黨",
        "Komeito" to "公明黨",
        "Nippon Ishin" to "日本維新會",
        "Australian Labor" to "澳洲工黨",
        "Liberal-National Coalition" to "自由國家聯盟",
        "Australian Greens" to "澳洲綠黨",
        "Teal Independents" to "青綠獨立派",
        "Fatah" to "法塔赫",
        "PLO Civic Coalition" to "公民聯盟",
        "Independent Civic Voices" to "獨立公民之聲",
        "Humanitarian Desk" to "人道事務專席",
        "Workers' Party (PT)" to "勞工黨 (PT)",
        "Liberal Party (PL)" to "自由黨 (PL)",
        "MDB" to "巴西民主運動黨",
        "PSOL" to "社會主義與自由黨",
        "People Power Party" to "國民力量黨",
        "Rebuilding Korea" to "祖國革新黨",
        "Progressive / Labour" to "進步 / 勞工派",
        "Moderate / Centrist" to "溫和 / 中間派",
        "Conservative / Market" to "保守 / 自由市場",
        "Green & Climate" to "綠黨與氣候",
        "Civic Independent" to "公民獨立派"
    )
    override val broadcasterLangNames = mapOf(
        "English" to "英語",
        "French" to "法語",
        "Hindi" to "印地語",
        "Arabic" to "阿拉伯語",
        "French/German" to "法語 / 德語",
        "Portuguese" to "葡萄牙語",
        "Belarusian" to "白俄羅斯語",
        "Korean/English" to "韓語 / 英語",
        "Spanish" to "西班牙語",
        "German" to "德語",
        "Korean" to "韓語"
    )
    override val imageTypeLabels = mapOf(
        "DESALINATION" to "海水淡化與淨水設施",
        "MEDICAL" to "兒童醫療後送走廊",
        "BAKERY" to "UNRWA 救援麵包生產站",
        "INFRASTRUCTURE" to "22kV 高壓輸電電網修復",
        "MARITIME" to "國際法院海洋劃界檔案",
        "CLIMATE" to "太平洋深海監測浮標陣列",
        "ENERGY" to "34 keV 同步輻射層析光束線",
        "FINANCE" to "國際清算銀行機構級結算網路",
        "SPORTS" to "國際體育光學追蹤系統",
        "CARS" to "固態電池汽車實測認證",
        "AI" to "裝置端神經網路算力基準",
        "MEDIA" to "動畫與電子遊戲數位保存庫",
        "DEFAULT" to "客觀三源事實核查新聞專線"
    )
    override val releaseLog = listOf(
        AppReleaseNote(
            version = CURRENT_RELEASE_VERSION,
            title = "摺紙愛心標誌、7 語種、多源聚合、語音聽新聞、每日簡報、資料夾與桌面小工具",
            summary = "全新摺紙粉黑愛心標誌、7 種語言變體與自動整篇翻譯、母語 RSS 聚合與自訂/封鎖信源、App 內直接擷取全文並保留進度、TTS 語音收聽、100% 本機每日簡報與問答（+ 選用雲端 Gemini）、資料夾/摘錄/統計、雙風格桌面小工具、聲納與九態互動物理、150% 縮放與海夢心情模式。",
            isCurrent = true,
            oldHighlights = listOf(
                "初心起點 (Nothing News v1.0.0)：以極簡黑白新聞閱讀器起步，主打三源交叉核驗。",
                "舊版限制 (v1.0.0 -> v2.1.0)：此前僅有英文介面與固定英文 RSS，沒有跨媒體聚合、語音播報、小工具與資料夾統計；原文需跳轉瀏覽器、Nothing 淺色模式按鈕易隱字且不支援全域縮放。"
            ),
            newHighlights = listOf(
                "6 大語言（7 種變體）與系統自動匹配：全面適配阿拉伯語 RTL、簡/繁體中文、英法俄西語，一鍵切換無殘留英文。",
                "母語 RSS、跨媒體聚合與自訂/封鎖：依所選語言抓取母語 RSS，自動聚攏多家媒體報導做真實核查，支援驗證新增自訂 RSS 與封鎖媒體。",
                "免持語音收聽 (Android TTS)：支援單篇逐段、連續佇列或每日簡報朗讀，配 0.85x–1.5x 倍速、迷你播放條與通知控制。",
                "100% 本機每日簡報與問答（+ 選用雲端 Gemini AI）：預設離線零追蹤產生簡報與事實問答，可在設定按需開啟雲端 Gemini。",
                "資料夾、佳句摘錄、閱讀統計與雙風格小工具：自訂資料夾整理文章與摘錄筆記，記錄連讀天數與時長，並新增 Nothing OS / Material You 桌面小工具。",
                "第 1 步海夢語言卡、聲納物理與零滾動卡片：聲納點陣波紋、輕柔碰撞排斥、海夢心情 + 秘密 #2 彩蛋及新版 Q 版更新日誌。",
                "全新摺紙粉黑愛心標誌：桌面圖示、App 內頂欄徽標與 README 全面煥新。",
                "App 內完整報導與手動更新：點開新聞直接取得多段落全文、配圖與核查要點，並安全保留已收藏文章的閱讀進度。",
                "雙主題狀態徽章與互動物理：Nothing OS 脈衝紅點矩陣與點擊漣漪，Material You 9 種有機變形浮形及輕觸彈跳。",
                "淺色模式對比修復與 150% 縮放：修正淺色按鈕文字隱形問題，新增全域 150% 字號調整、波浪線/點陣進度條及觸感振動開關。"
            )
        ),
        AppReleaseNote(
            version = "v2.1.0",
            title = "品牌升級：從 Nothing News 到 NewsThing",
            summary = "加入貢獻者致謝殿堂、Android 即時系統預警與 Marin 零數據隱私承諾。",
            isCurrent = false
        ),
        AppReleaseNote(
            version = "v1.0.0",
            title = "Nothing News 首次發布",
            summary = "確立三源事實核查協議、訊號紅爭議警示與本機離線收藏。"
        )
    )
}
