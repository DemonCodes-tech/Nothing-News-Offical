package com.example.localization

val STORIES_ZH_CN: Map<String, StoryPatch> = mapOf(
    "wire-pg-001" to StoryPatch(
        title = "UN OCHA 发布加沙中部人道主义援助与海水淡化核查报告",
        summary = "联合国人道事务协调厅记录向代尔拜拉赫海水淡化厂交付 48 万升饮用水及发电柴油。",
        content = """
            加沙地带代尔拜拉赫 — 联合国人道主义事务协调厅（OCHA）公布每日情况通报，记录加沙中部储水库接收 48 万升经过处理的饮用水。

            经核查的物流细节：
            • 燃料交付：在联合国护送下交付 34,200 升柴油，维持代尔拜拉赫反渗透淡化厂主发电机运行。
            • 覆盖范围：市政供水网络向四个片区约 16.5 万名流离失所居民供水。
            • 医疗供电：阿克萨烈士医院确认收到 1.2 万升应急燃油，保障新生儿保温箱与重症监护持续供电。
            • 道路畅通：沿萨拉赫丁走廊清理路障，三支人道车队顺利抵达。
        """.trimIndent(),
        source = "UN OCHA 现场专报",
        timestampString = "14分钟前",
        imageCaption = "代尔拜拉赫反渗透海水淡化过滤机组 // UN OCHA 现场核查照片",
        keyFacts = listOf(
            "48 万升饮用水顺利送达中部市政分水中心",
            "34,200 升柴油交付淡化厂发电机组",
            "阿克萨医院新生儿急救备用电力持续稳定",
            "联合国工程队确认萨拉赫丁运输走廊畅通"
        ),
        crossCheckSources = listOf("UN OCHA 每日快讯 #389", "UNICEF 物流登记处", "巴勒斯坦红新月会行动日志", "WHO 卫生与供水公报"),
        sources = listOf(
            SourcePatch("UN OCHA 每日快讯 #389", "14分钟前", "“34,200 升燃料成功运抵中央淡化设施，日产水量恢复至 48 万升。”", "一级国际监督机构"),
            SourcePatch("UNICEF 物流登记处", "22分钟前", "“确认饮用水惠及代尔拜拉赫四个市政分发点的 16.5 万名民众。”", "一级现场机构"),
            SourcePatch("巴勒斯坦红新月会日志", "35分钟前", "“护送车队于当地时间 14:15 沿萨拉赫丁路线平安完成转运。”", "一级一线救援")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "社交媒体传言称因管道爆裂损失了 50 万升饮用水。",
                "未经证实的网络传言与 OCHA 流量计读数相悖，传感器显示水压稳定在 4.2 巴且无破裂。",
                "已确认共识：48 万升饮用水全部安全进入蓄水池。"
            )
        )
    ),
    "wire-pg-002" to StoryPatch(
        title = "WHO 完成 38 名儿科患者经拉法走廊的协调医疗撤离",
        summary = "世卫组织及国际医疗伙伴记录 38 名儿童肿瘤与创伤患者转运至专科医院。",
        content = """
            日内瓦 / 开罗 — 世界卫生组织确认有序完成 38 名需接受三级外科及肿瘤治疗的儿童患者转运工作，并有 44 名认证家属陪同，分别转往埃及、约旦和阿联酋专科医院。
        """.trimIndent(),
        source = "半岛电视台英文台专线",
        timestampString = "1小时前",
        imageCaption = "医疗转运集结点的专用救护车队 // 半岛电视台与红十字国际委员会核查",
        keyFacts = listOf(
            "38 名儿科患者在 44 名监护人陪同下顺利转运",
            "优先转送 19 例儿童肿瘤与 14 例复杂骨科病例",
            "由多国大学教学医院直接接收治疗",
            "国际名录登记的待转运患者逾 9,200 人"
        ),
        crossCheckSources = listOf("WHO 卫生集群事件报告", "埃及红新月会医疗名册", "红十字国际委员会 ICRC 转运清单"),
        sources = listOf(
            SourcePatch("WHO 卫生集群报告", "1小时前", "“38 名儿童及 44 名家属已通过南部协调清单安全办理转运。”", "一级专门机构"),
            SourcePatch("埃及红新月会名册", "1小时15分前", "“38 名儿童已在分诊站完成交接并稳定转入专科医院。”", "一级医疗物流"),
            SourcePatch("红十字国际委员会清单", "1小时30分前", "“为 38 例临床病例提供中立人道协助与身份核验。”", "一级中立观察方")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "早期快讯曾报道首批车队撤离 50 名儿童。",
                "统计误差源于另有 12 名成年患者在同一时段按另一份并行清单同步转运。",
                "已确认共识：共转运 38 名儿童与 12 名成人（合计 50 人）。"
            )
        )
    ),
    "wire-pg-004" to StoryPatch(
        title = "卫星遥感证实拉法-汗尤尼斯 14 公里高压供电干线完成修复",
        summary = "欧空局 Sentinel-2 影像与红十字会工程师共同验证 22kV 输电修复工程完工。",
        content = """
            日内瓦 — 独立技术核查证实，汗尤尼斯以东 14 公里中高压供电干线更换了 28 根混凝土电杆并重新架线，恢复了 2 座污水处理站和 5 口深水井电力。
        """.trimIndent(),
        source = "法兰西 24 国际频道",
        timestampString = "3小时前",
        imageCaption = "修复验收后的 22kV 高压绝缘子串 // 法兰西 24 与欧空局 Sentinel-2",
        keyFacts = listOf(
            "14 公里中高压供电干线成功恢复供电",
            "红十字会工程师验收 28 座电杆及 22kV 变压器",
            "5 口地下水井与污水处理泵站恢复供电",
            "多光谱卫星图像确认线路全线贯通"
        ),
        crossCheckSources = listOf("ICRC 水与栖息地工程报告", "加沙配电公司调度日志", "ESA Sentinel-2 存档影像"),
        sources = listOf(
            SourcePatch("ICRC 工程技术报告", "3小时前", "“28 座电杆结构验收合格，22kV 带电测试三相完全平衡。”", "一级技术现场团"),
            SourcePatch("GEDCO 电力调度日志", "3小时15分前", "“11:30 UTC 恢复 5 座关键地下水泵变电站供电。”", "二级电网运营商"),
            SourcePatch("ESA Sentinel-2 档案", "3小时40分前", "“近红外波段确认 14 公里线路走廊物理连接完好。”", "一级科学遥感")
        )
    ),
    "wire-cnn-001" to StoryPatch(
        title = "CNN：太平洋海啸预警网完成 45 座深海 DART-4 浮标传感器校验",
        summary = "NOAA 与多国气象机构确认 4,000 米深海声学压力传感器 100% 在线。",
        content = """
            华盛顿 / 东京 — CNN 国际频道援引太平洋海啸预警中心数据，环太平洋火环带 45 座 DART-4 深海浮标实现毫米级海压监测，卫星回传延迟仅 1.9 秒。
        """.trimIndent(),
        source = "CNN 国际频道",
        timestampString = "28分钟前",
        imageCaption = "赤道太平洋深海声学遥测浮标 // CNN 与 NOAA",
        keyFacts = listOf(
            "45 座深海海底压力传感器全部在线",
            "实现 1.9 秒声学至卫星超低延迟传输",
            "具备毫米级海面隆起探测能力"
        ),
        crossCheckSources = listOf("PTWC 公告 #142", "日本气象厅海洋部", "澳大利亚气象局"),
        sources = listOf(
            SourcePatch("NOAA 太平洋海啸中心", "28分钟前", "“全部 45 座 DART-4 站点数据零丢包稳定回传。”", "一级首要观测"),
            SourcePatch("日本气象厅海洋部门", "35分钟前", "“西北太平洋海沟传感器上行链路同步正常。”", "一级国家机构"),
            SourcePatch("澳大利亚气象局", "45分钟前", "“区域观测数据完整性通过太平洋早期预警宪章审计。”", "一级区域气象局")
        )
    ),
    "wire-bbc-001" to StoryPatch(
        title = "BBC：国际海事组织确立北极高海况科研航道划界规范",
        summary = "IMO 与极地科研院所划定 20 海里标准化科研航道并实施零排放生态缓冲区。",
        content = """
            伦敦 — BBC 新闻报道国际海事组织通过极地规则第六修正案，为民用科考船设立 20 海里声学监测航道，并严格禁止在海洋哺乳动物觅食区 50 海里内排放废水。
        """.trimIndent(),
        source = "BBC 国际新闻部",
        timestampString = "45分钟前",
        imageCaption = "执行声学测绘的民用极地科考破冰船 // BBC 与 IMO",
        keyFacts = listOf(
            "划定 20 海里标准化极地科考走廊",
            "航行遥测数据实时上传世界数据系统",
            "批准 50 海里海洋生态零排放缓冲区"
        ),
        crossCheckSources = listOf("IMO 极地规则公报", "英国南极调查局", "挪威极地研究所"),
        sources = listOf(
            SourcePatch("IMO 极地规则登记册", "45分钟前", "“全票通过民用北极科考船第六附件航行规范。”", "一级国际海事机构"),
            SourcePatch("英国南极调查局备忘录", "55分钟前", "“航道坐标已与海底声学测绘图比对校准。”", "一级科研院所"),
            SourcePatch("挪威极地研究所审计", "1小时前", "“水深测绘符合 IMO 安全吃水区域标准。”", "一级科学权威")
        )
    ),
    "wire-sky-001" to StoryPatch(
        title = "Sky News：欧洲电网借助同步调相机消纳创纪录 68GW 海上风电",
        summary = "ENTSO-E 证实北海跨国直流联网在 55 节暴风下仍将频率稳定在 50.00 Hz。",
        content = """
            伦敦 — 欧洲输电系统运营商网络 ENTSO-E 实测显示，在北海强风期间实现 68 吉瓦风电零弃风全额并网，频率严控在 49.98 至 50.02 赫兹之间。
        """.trimIndent(),
        source = "天空新闻 Sky News",
        timestampString = "1小时前",
        imageCaption = "北海海上风电阵列与 HVDC 换流站 // Sky News 与 ENTSO-E",
        keyFacts = listOf(
            "68 吉瓦海上风电零弃风平稳并网",
            "电网频率严格控制在 50.00±0.02 赫兹以内",
            "跨国高压直流线利用率达 99.8%"
        ),
        crossCheckSources = listOf("ENTSO-E 透明数据平台", "英国国家电网 ESO", "TenneT 输电运营商"),
        sources = listOf(
            SourcePatch("ENTSO-E 电网调度中心", "1小时前", "“面对 68GW 风电接入，系统频率始终稳定于 50.00 Hz。”", "一级输电权威"),
            SourcePatch("英国国家电网 ESO", "1小时10分前", "“北海跨海直流终端未出现任何热过载。”", "一级电网运营方"),
            SourcePatch("TenneT TSO 账本", "1小时20分前", "“同步调相机提供了 12,000 MVAr 无功惯量支撑。”", "一级系统运营方")
        )
    ),
    "wire-dw-001" to StoryPatch(
        title = "DW：欧洲同步辐射光源实现高密度电池微观结构 50 纳米级成像",
        summary = "34 keV X 射线相衬层析揭示固态锂硫电池硫晶体衰减路径，循环效率保持 99.4%。",
        content = """
            柏林 / 格勒诺布尔 — 德国之声报道欧洲同步辐射装置（ESRF）在《自然·能源》发表成果，利用 34 keV 光束线实现亚 50 纳米三维成像，验证碳纳米纤维支架可在 40 次循环中保持 99.4% 库仑效率。
        """.trimIndent(),
        source = "DW 德国之声",
        timestampString = "2小时前",
        imageCaption = "34 keV 相干 X 射线同步辐射实验线站 // DW 与 ESRF",
        keyFacts = listOf(
            "实现工作态电池阴极亚 50 纳米三维层析成像",
            "连续监测 12 块软包电池完成 40 轮电化学循环",
            "精准定位多硫化物穿梭退化机制"
        ),
        crossCheckSources = listOf("ESRF ID16A 束线档案", "Nature Energy 期刊", "马克斯·普朗克研究所"),
        sources = listOf(
            SourcePatch("ESRF 束线技术台账", "2小时前", "“亚 50nm 全息层析重建了固态 Li2S 析出分布。”", "一级国家实验室"),
            SourcePatch("Nature Energy 编辑部", "2小时15分前", "“同行评审数据确认 40 轮循环保持 99.4% 效率。”", "一级学术期刊"),
            SourcePatch("马普研究所备忘录", "2小时35分前", "“透射电镜 TEM 独立验证晶相稳定性。”", "一级研究机构")
        )
    ),
    "wire-nhk-001" to StoryPatch(
        title = "NHK：日本气象厅启用 1,200 公里海底光纤实时地震预警网络",
        summary = "南海海槽海底通信光缆经 DAS 技术改造后每 10 米即有一处虚拟地震仪。",
        content = """
            东京 — 日本气象厅启用沿南海海槽布设的 1,200 公里分布式声学传感（DAS）海底光缆，利用瑞利散射激光每 10 米实现应变测量，使 P 波检测提前 8.4 秒。
        """.trimIndent(),
        source = "NHK 日本国际广播电台",
        timestampString = "3小时前",
        imageCaption = "海底光纤地震监测敷设作业船 // NHK 与 JMA",
        keyFacts = listOf(
            "1,200 公里海底通信光缆升级为地震传感器",
            "海沟沿线每 10 米提供高精度虚拟测震点",
            "地震早期预警争取到额外 8.4 秒黄金时间"
        ),
        crossCheckSources = listOf("JMA 技术公报", "JAMSTEC 海洋地球观测所", "东京大学地震研究所"),
        sources = listOf(
            SourcePatch("JMA 技术发布", "3小时前", "“1,200 公里南海海槽光缆激光解调系统已全面投运。”", "一级国家机构"),
            SourcePatch("JAMSTEC 海洋科学日志", "3小时20分前", "“P 波到达时间已与 DONET 海底观测网交叉校准。”", "一级海洋研究机构"),
            SourcePatch("东京大学地震研究所", "3小时40分前", "“瑞利散射应变测量精度控制在 0.05 微应变内。”", "一级高校研究所")
        )
    ),
    "wire-bloom-001" to StoryPatch(
        title = "Bloomberg：国际清算银行联合七大央行完成代币化批发存款原子结算试点",
        summary = "Agorá 项目完成 12.5 万笔跨境模拟交易，结算耗时从 T+2 缩短至 3.8 秒。",
        content = """
            纽约 / 巴塞尔 — 国际清算银行 BIS 联合美英日法韩瑞墨七国央行及 40 家商业银行验证，通过智能合约同步交割实现 3.8 秒原子结算且零零售账户接入。
        """.trimIndent(),
        source = "彭博电视 Bloomberg",
        timestampString = "4小时前",
        imageCaption = "国际金融交易终端与央行清算中心 // 彭博与 BIS",
        keyFacts = listOf(
            "跨 5 种主流货币完成 12.5 万笔批发结算测试",
            "结算延迟从 48 小时降至 3.8 秒",
            "7 家央行与 40 家商业金融机构共同参与"
        ),
        crossCheckSources = listOf("BIS 创新中心", "纽约联邦储备银行", "英格兰银行"),
        sources = listOf(
            SourcePatch("BIS 创新中心第 41 号报告", "4小时前", "“Agorá 证实批发代币化存款可在 3.8 秒完成原子结算。”", "一级多边货币机构"),
            SourcePatch("纽约联储研究部", "4小时20分前", "“机构间同步 PvP 清算流程经多轮压测无故障。”", "一级中央银行"),
            SourcePatch("英格兰银行系统审计", "4小时40分前", "“合规审核确认系统与零售银行账户完全隔离。”", "一级中央银行")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "网络帖子称普通居民存款将被强制转为零售央行数字货币。",
                "BIS 与相关央行明确表示 Agorá 仅面向银行间大额批发清算，不涉及任何个人消费账户。",
                "已确认共识：100% 机构批发清算试点，与个人储蓄无关。"
            )
        )
    ),
    "wire-reu-001" to StoryPatch(
        title = "Reuters：海牙国际法院排定大陆架海洋划界口头辩论日程",
        summary = "国际法院登记处公布 1,420 页测绘证据归档，定于 2026 年 10 月 14 日开庭。",
        content = """
            海牙 — 国际法院依据《联合国海洋法公约》第 76 条发布程序令，15 名常任法官将于 2026 年 10 月 14 日在和平宫召开公开口头听证。
        """.trimIndent(),
        source = "路透社事实核查台",
        timestampString = "5小时前",
        imageCaption = "海牙和平宫大法庭司法档案 // 路透社与 ICJ",
        keyFacts = listOf(
            "公开口头听证确认定于 2026 年 10 月 14 日",
            "登记处受理 1,420 页核验制图与水深证据",
            "15 人大法官合议庭依 UNCLOS 规则审理"
        ),
        crossCheckSources = listOf("ICJ 官方公报 2026/18", "UN DOALOS 登记处", "常设仲裁法院"),
        sources = listOf(
            SourcePatch("ICJ 官方公报 2026/18", "5小时前", "“法院定于 2026 年 10 月 14 日开启口头程序。”", "一级司法主档"),
            SourcePatch("联合国海洋法司 DOALOS", "5小时25分前", "“大陆架主张文件均符合 UNCLOS 测绘标准。”", "一级联合国秘书处"),
            SourcePatch("常设仲裁法院档案", "5小时45分前", "“海牙国际司法排期已完成同步。”", "一级国际登记处")
        )
    ),
    "wire-us-policy-001" to StoryPatch(
        title = "AP & NPR：美国参议院跨党派委员会推进电网现代化与清洁许可法案",
        summary = "S.4112 法案将跨州输电审批上限缩至 24 个月，并获 CBO 十年收支中性评分。",
        content = """
            华盛顿 — 美国参议院能源委员会以 15 比 4 的两党票数推进 S.4112 电网现代化法案，平衡清洁能源许可提速与农村制造业税收抵免。
        """.trimIndent(),
        source = "NPR 与美联社国会专线",
        timestampString = "1小时前",
        imageCaption = "跨党派委员会会议期间的美国国会大厦 // AP 与 Congress.gov",
        keyFacts = listOf(
            "跨州高压输电环评审批压缩至 24 个月封顶",
            "参院委员会 15-4 跨党派投票通过",
            "经 CBO 审计未来 10 年财政收支保持中性"
        ),
        crossCheckSources = listOf("Congress.gov S.4112", "CBO 预算评分", "美联社"),
        sources = listOf(
            SourcePatch("Congress.gov 立法档案", "1小时前", "“委员会以 15-4 推进 S.4112 电网许可文本。”", "一级立法档案"),
            SourcePatch("国会预算办公室 CBO", "1小时15分前", "“确认十年周期内税收抵免实现预算中性。”", "一级无党派预算办"),
            SourcePatch("美联社华盛顿分社", "1小时30分前", "“两党党鞭确认下周进入全院辩论窗口。”", "一级中立通讯社")
        )
    ),
    "wire-us-right-001" to StoryPatch(
        title = "Reuters & WSJ：美众议院审议制造业设备全额抵扣延期与减支法案",
        summary = "议员权衡延续 100% 设备即时费用化政策及 2027 财年联邦自由裁量支出上限。",
        content = """
            华盛顿 — 众议院筹款委员会就延长中小企业设备 100% 费用化减税条款展开审议，围绕动态增长与静态预算测算模型展开跨党派讨论。
        """.trimIndent(),
        source = "路透社国会专讯",
        timestampString = "2小时前",
        imageCaption = "财税审议前夕的国会委员会厅 // 路透社",
        keyFacts = listOf(
            "保留 100% 中小企业生产设备即时费用抵扣",
            "将财政开支上限与放松管制基准相结合",
            "明确标注动态与静态收入估算差异"
        ),
        crossCheckSources = listOf("众议院筹款委员会", "税务联合委员会 JCT", "路透社"),
        sources = listOf(
            SourcePatch("众议院筹款委员会记录", "2小时前", "“草案保留 100% 设备即时抵扣规则。”", "一级立法记录"),
            SourcePatch("国会税务联合委员会", "2小时20分前", "“全院审议前已公开初步税收模型。”", "一级无党派委员会"),
            SourcePatch("路透社政策台", "2小时30分前", "“两党修正案定于周四听证会审议。”", "一级中立通讯社")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "支持者与反对者对五年期赤字影响给出不同数字。",
                "动态增长模型与 CBO 静态基准在五年期上相差约 1,800 亿美元。",
                "条款已通过委员会初审，最终 CBO 评分待定稿修正后公布。"
            )
        )
    ),
    "wire-uk-parl-001" to StoryPatch(
        title = "BBC & 卫报：英国议会评估 NHS 数字分诊提速与铁路公有化时间表",
        summary = "威斯敏斯特跨党派委员会公布 18 家医疗信托效率改善数据及 OBR 成本审计。",
        content = """
            伦敦 — 英国议会专门委员会审阅季度统计显示，NHS 数字化预约与分诊升级在 18 个信托辖区显著缩短了门诊候诊时长，同步核查客运铁路特许权过渡预算。
        """.trimIndent(),
        source = "BBC 威斯敏斯特新闻",
        timestampString = "2小时前",
        imageCaption = "威斯敏斯特宫议会委员会听证 // BBC News",
        keyFacts = listOf(
            "18 家 NHS 医疗信托报告数字分诊效率提升",
            "跨党派委员会核查 OBR 铁路转型财政预测",
            "公开披露客运铁路移交节点清单"
        ),
        crossCheckSources = listOf("议会 Hansard 会议记录", "英国预算责任办公室 OBR", "BBC News"),
        sources = listOf(
            SourcePatch("英国议会 Hansard 记录", "2小时前", "“专门委员会记录 18 个信托诊断积压减少。”", "一级议会档案"),
            SourcePatch("预算责任办公室 OBR", "2小时15分前", "“完成铁路运营移交财政预测审计。”", "一级独立审计"),
            SourcePatch("BBC 威斯敏斯特台", "2小时30分前", "“保守党与自民党议员提交了跨党派修正条款。”", "一级公共广播")
        )
    ),
    "wire-ca-de-in-001" to StoryPatch(
        title = "DW、CBC 与路透社：G7 联合印度签署主权算力与 AI 安全开源评估协议",
        summary = "加、德、法、印、日、英、美及澳科研部门联合批准公共超算透明模型审计基准。",
        content = """
            渥太华 / 柏林 / 新德里 — 各国科学部长签署协议，协同开放公共超算集群，对人工智能模型进行无商业绑定、透明统一的安全性基准测评。
        """.trimIndent(),
        source = "CBC 新闻与 DW 国际",
        timestampString = "3小时前",
        imageCaption = "国际主权科学计算峰会 // CBC 与 DW",
        keyFacts = listOf(
            "G7 与印度共同签署开放权重安全评估基准",
            "跨境协调国家级公共超算中心开展模型核查",
            "条约明确禁止专有商业平台锁定"
        ),
        crossCheckSources = listOf("G7 广岛 AI 进程秘书处", "德国联邦教研部 BMBF", "CBC News"),
        sources = listOf(
            SourcePatch("G7 AI 进程秘书处", "3小时前", "“12 家合作机构采纳统一开源基准评估套件。”", "一级多边机构"),
            SourcePatch("德国联邦教研部 BMBF", "3小时20分前", "“欧盟与 G7 超算测试标准实现协同。”", "一级政府部门"),
            SourcePatch("CBC 科学部", "3小时30分前", "“加拿大与印度高校实验室启动联合验证。”", "一级公共广播")
        )
    ),
    "wire-sports-001" to StoryPatch(
        title = "BBC 体育 & FIFA：半自动越位光学追踪获准用于洲际杯赛预选赛",
        summary = "12 机位 50Hz 骨骼追踪将 VAR 越位判定时间缩短至平均 4.2 秒。",
        content = """
            苏黎世 / 伦敦 — FIFA 与 IFAB 核准部署 50Hz 光学骨骼追踪系统（追踪 29 处肢体关键点），与足球内 500Hz IMU 踢球传感器同步，将 3D 越位复核从 34 秒降至 4.2 秒。
        """.trimIndent(),
        source = "BBC 体育专线",
        timestampString = "35分钟前",
        imageCaption = "国际大赛球场光学追踪系统校准 // BBC Sport 与 IFAB",
        keyFacts = listOf(
            "500Hz 球体 IMU 芯片配合 29 关键点光学追踪",
            "越位判罚平均耗时降至 4.2 秒",
            "获批用于各大洲世界杯预选赛"
        ),
        crossCheckSources = listOf("IFAB 技术通告 #29", "BBC 体育数据组", "路透社体育档案"),
        sources = listOf(
            SourcePatch("IFAB 技术法则通告 #29", "35分钟前", "“18 座受检体育场 50Hz 光学追踪全部达标。”", "一级管理机构"),
            SourcePatch("BBC 体育数据台", "42分钟前", "“比赛日从触球判定起平均延迟仅 4.2 秒。”", "一级广播公司"),
            SourcePatch("路透社体育档案", "50分钟前", "“各足协代表批准统一场馆校准规范。”", "一级通讯社")
        )
    ),
    "wire-cars-001" to StoryPatch(
        title = "DW：固态电池电动车通过 TÜV 与 JNCAP 1,050 公里严寒实测认证",
        summary = "在 -10°C 高寒测试中实现 1,054 公里 WLTP 续航，10%-80% 充电仅需 11.4 分钟。",
        content = """
            慕尼黑 / 名古屋 — 德国 TÜV 南德意志集团与日本 JNCAP 联合实测显示，试产硫化物固态电池包在 -10°C 下保留 91.2% 可用续航（1,054 公里 WLTP），400kW 快充 11.4 分钟可从 10% 充至 80%，针刺测试零热失控。
        """.trimIndent(),
        source = "DW 汽车与出行部",
        timestampString = "48分钟前",
        imageCaption = "正在接受 800V 直流认证的纯电溜背原型车 // DW 与 TÜV",
        keyFacts = listOf(
            "800V 固态电池包获 1,054 公里 WLTP 续航认证",
            "10% 至 80% 直流快充耗时仅 11.4 分钟",
            "-10°C 严寒环境下保留 91.2% 公路续航"
        ),
        crossCheckSources = listOf("TÜV SÜD 认证报告", "JNCAP 安全名录", "DW 出行台"),
        sources = listOf(
            SourcePatch("TÜV SÜD 汽车认证日志", "48分钟前", "“冷舱循环录得 1,054km 认证续航及 11.4 分钟快充。”", "一级认证机构"),
            SourcePatch("JNCAP 车辆安全登记处", "1小时前", "“机械穿刺测试电芯最高表温低于 62°C。”", "一级国家安全实验室"),
            SourcePatch("DW 出行台", "1小时15分前", "“欧洲高速超充桩测得持续 392kW 峰值功率。”", "一级广播公司")
        )
    ),
    "wire-ai-001" to StoryPatch(
        title = "NPR & BBC 科技：手机端侧多模态 NPU 将本地 AI 能耗大幅降低 58%",
        summary = "IEEE 与 MLPerf 基准验证 4-bit 量化模型可全离线每秒输出 46 tokens。",
        content = """
            旧金山 / 剑桥 — IEEE Hot Chips 公布的独立基准显示，新一代移动 NPU 运行 4-bit 7B 多模态模型每 Token 功耗下降 58%，保持每秒 46 Tokens 吞吐且全程本地加密隔离运行。
        """.trimIndent(),
        source = "NPR 与 BBC 科技部",
        timestampString = "1小时前",
        imageCaption = "光学检测中的神经计算处理器晶圆 // NPR 与 IEEE",
        keyFacts = listOf(
            "移动 NPU 每 Token 推理功耗降低 58%",
            "纯离线本地维持 46 tokens/秒，无任何云端回传",
            "通过标准 MLPerf Mobile v4.1 基准测试"
        ),
        crossCheckSources = listOf("MLPerf Mobile v4.1 台账", "IEEE Micro 审计", "BBC 科技频道"),
        sources = listOf(
            SourcePatch("MLPerf Mobile v4.1 台账", "1小时前", "“INT4 NPU 实测 46 tok/s 且单次推理节能 58%。”", "一级公开基准"),
            SourcePatch("IEEE Micro 硬件审计", "1小时15分前", "“统一 LPDDR5X 带宽消除了外部内存颠簸。”", "一级工程学会"),
            SourcePatch("BBC 科技记者记录", "1小时30分前", "“飞行模式下多模态测试零网络数据包发出。”", "一级广播公司")
        )
    ),
    "wire-sports-f1-001" to StoryPatch(
        title = "Sky 体育 & FIA：2026 年主动气动与 100% 合成环保燃料动力单元通过台架测试",
        summary = "350kW 电驱混动单元使用零化石合成燃料顺利完成 5,000 公里耐久测验。",
        content = """
            银石 / 马拉内罗 — 国际汽联发布 2026 规则动力单元认证数据：50/50 内燃机与 350kW MGU-K 混动系统采用空气捕集合成电子燃料完成 5,000 公里耐久测试，主动前后翼在风洞中降低 32% 直道风阻。
        """.trimIndent(),
        source = "天空体育与 FIA 技术组",
        timestampString = "2小时前",
        imageCaption = "风洞测试中的单座赛车主动气动底盘 // Sky 与 FIA",
        keyFacts = listOf(
            "100% 非化石合成电子燃料通过 5,000 公里实测",
            "350kW 电机与内燃机实现 50/50 动力配比",
            "主动空气动力学套件降低 32% 直道阻力"
        ),
        crossCheckSources = listOf("FIA 单座技术公报", "Sky News", "路透社"),
        sources = listOf(
            SourcePatch("FIA 单座技术公报", "2小时前", "“100% 合成环保赛用燃料完成 5,000 公里台架耐久测试。”", "一级赛车管理机构"),
            SourcePatch("Sky News 工程组", "2小时15分前", "“主动气动低阻 X 模式测得风阻降低 32%。”", "一级广播公司"),
            SourcePatch("路透社赛车专线", "2小时30分前", "“全部四家厂队引擎供应商通过燃料化学审计。”", "一级中立通讯社")
        )
    ),
    "wire-media-001" to StoryPatch(
        title = "NHK & BBC 文化：国际动画与游戏保护联盟编目 14,000 份历史源码与原画",
        summary = "东京、伦敦和罗切斯特博物馆完成历史主机 ROM、赛璐珞原画与着色器无损保存。",
        content = """
            京都 / 伦敦 — 日英美三国文化遗产机构联合上线开源博物馆索引，完成 14,000 份历史动画赛璐珞片及游戏早期开发版本的校验和冗余归档，向全球学者与粉丝无付费墙开放。
        """.trimIndent(),
        source = "NHK 文化与 BBC 艺术部",
        timestampString = "3小时前",
        imageCaption = "动画手稿与互动媒体恒温保存库 // NHK 与 BFI",
        keyFacts = listOf(
            "无损保存 14,000 份历史游戏版本与动画原画片",
            "东京、伦敦与罗切斯特档案馆校验码完全一致",
            "向全球学术研究者开放零 DRM 索引目录"
        ),
        crossCheckSources = listOf("日本国立电影档案馆", "英国电影协会 BFI 档案馆", "NHK 艺术部"),
        sources = listOf(
            SourcePatch("日本国立电影档案馆", "3小时前", "“依据联合国教科文组织数字规则编目 14,000 份原画与开发套件。”", "一级文化档案馆"),
            SourcePatch("BFI 国家档案馆策展笔记", "3小时20分前", "“伦敦与京都保存库实现跨洲校验和完全一致。”", "一级国家档案馆"),
            SourcePatch("NHK 艺术部", "3小时35分前", "“面向公众开放零付费墙学术检索索引。”", "一级广播公司")
        )
    )
)

val STORIES_ZH_TW: Map<String, StoryPatch> = mapOf(
    "wire-pg-001" to StoryPatch(
        title = "UN OCHA 發布加薩中部人道主義援助與海水淡化核查報告",
        summary = "聯合國人道事務協調廳記錄向代爾拜拉赫海水淡化廠交付 48 萬公升飲用水及發電柴油。",
        content = """
            加薩走廊代爾拜拉赫 — 聯合國人道主義事務協調廳（OCHA）公布每日情況通報，記錄加薩中部儲水庫接收 48 萬公升經過處理的飲用水。

            經核查的物流細節：
            • 燃料交付：在聯合國護送下交付 34,200 公升柴油，維持代爾拜拉赫逆滲透淡化廠主發電機運作。
            • 覆蓋範圍：市政供水網路向四個區域約 16.5 萬名流離失所居民供水。
            • 醫療供電：阿克薩烈士醫院確認收到 1.2 萬公升應急燃油，保障新生兒保溫箱與重症監護持續供電。
            • 道路暢通：沿薩拉赫丁走廊清理路障，三支人道車隊順利抵達。
        """.trimIndent(),
        source = "UN OCHA 現場專報",
        timestampString = "14分鐘前",
        imageCaption = "代爾拜拉赫逆滲透海水淡化過濾機組 // UN OCHA 現場核查照片",
        keyFacts = listOf(
            "48 萬公升飲用水順利送達中部市政分水中心",
            "34,200 公升柴油交付淡化廠發電機組",
            "阿克薩醫院新生兒急救備用電力持續穩定",
            "聯合國工程隊確認薩拉赫丁運輸走廊暢通"
        ),
        crossCheckSources = listOf("UN OCHA 每日快訊 #389", "UNICEF 物流登記處", "巴勒斯坦紅新月會行動日誌", "WHO 衛生與供水公報"),
        sources = listOf(
            SourcePatch("UN OCHA 每日快訊 #389", "14分鐘前", "「34,200 公升燃料成功運抵中央淡化設施，日產水量恢復至 48 萬公升。」", "一級國際監督機構"),
            SourcePatch("UNICEF 物流登記處", "22分鐘前", "「確認飲用水惠及代爾拜拉赫四個市政分發點的 16.5 萬名民眾。」", "一級現場機構"),
            SourcePatch("巴勒斯坦紅新月會日誌", "35分鐘前", "「護送車隊於當地時間 14:15 沿薩拉赫丁路線平安完成轉運。」", "一級一線救援")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "社群媒體傳言稱因管線爆裂損失了 50 萬公升飲用水。",
                "未經證實的網路傳言與 OCHA 流量計讀數相悖，感測器顯示水壓穩定在 4.2 巴且無破裂。",
                "已確認共識：48 萬公升飲用水全部安全進入蓄水池。"
            )
        )
    ),
    "wire-pg-002" to StoryPatch(
        title = "WHO 完成 38 名兒科患者經拉法走廊的協調醫療撤離",
        summary = "世衛組織及國際醫療夥伴記錄 38 名兒童腫瘤與創傷患者轉運至專科醫院。",
        content = """
            日內瓦 / 開羅 — 世界衛生組織確認有序完成 38 名需接受三級外科及腫瘤治療的兒童患者轉運工作，並有 44 名認證家屬陪同，分別轉往埃及、約旦和阿聯酋專科醫院。
        """.trimIndent(),
        source = "半島電視台英文台專線",
        timestampString = "1小時前",
        imageCaption = "醫療轉運集結點的專用救護車隊 // 半島電視台與紅十字國際委員會核查",
        keyFacts = listOf(
            "38 名兒科患者在 44 名監護人陪同下順利轉運",
            "優先轉送 19 例兒童腫瘤與 14 例複雜骨科病例",
            "由多國大學教學醫院直接接收治療",
            "國際名錄登記的待轉運患者逾 9,200 人"
        ),
        crossCheckSources = listOf("WHO 衛生集群事件報告", "埃及紅新月會醫療名冊", "紅十字國際委員會 ICRC 轉運清單"),
        sources = listOf(
            SourcePatch("WHO 衛生集群報告", "1小時前", "「38 名兒童及 44 名家屬已透過南部協調清單安全辦理轉運。」", "一級專門機構"),
            SourcePatch("埃及紅新月會名冊", "1小時15分前", "「38 名兒童已在分診站完成交接並穩定轉入專科醫院。」", "一級醫療物流"),
            SourcePatch("紅十字國際委員會清單", "1小時30分前", "「為 38 例臨床病例提供中立人道協助與身份核驗。」", "一級中立觀察方")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "早期快訊曾報導首批車隊撤離 50 名兒童。",
                "統計誤差源於另有 12 名成年患者在同一時段按另一份並行清單同步轉運。",
                "已確認共識：共轉運 38 名兒童與 12 名成人（合計 50 人）。"
            )
        )
    ),
    "wire-pg-004" to StoryPatch(
        title = "衛星遙測證實拉法-汗尤尼斯 14 公里高壓供電幹線完成修復",
        summary = "歐空局 Sentinel-2 影像與紅十字會工程師共同驗證 22kV 輸電修復工程完工。",
        content = """
            日內瓦 — 獨立技術核查證實，汗尤尼斯以東 14 公里中高壓供電幹線更換了 28 根混凝土電桿並重新架線，恢復了 2 座污水處理站和 5 口深水井電力。
        """.trimIndent(),
        source = "法蘭西 24 國際頻道",
        timestampString = "3小時前",
        imageCaption = "修復驗收後的 22kV 高壓絕緣子串 // 法蘭西 24 與歐空局 Sentinel-2",
        keyFacts = listOf(
            "14 公里中高壓供電幹線成功恢復供電",
            "紅十字會工程師驗收 28 座電桿及 22kV 變壓器",
            "5 口地下水井與污水處理泵站恢復供電",
            "多光譜衛星影像確認線路全線貫通"
        ),
        crossCheckSources = listOf("ICRC 水與棲息地工程報告", "加薩配電公司調度日誌", "ESA Sentinel-2 存檔影像"),
        sources = listOf(
            SourcePatch("ICRC 工程技術報告", "3小時前", "「28 座電桿結構驗收合格，22kV 帶電測試三相完全平衡。」", "一級技術現場團"),
            SourcePatch("GEDCO 電力調度日誌", "3小時15分前", "「11:30 UTC 恢復 5 座關鍵地下水泵變電站供電。」", "二級電網營運商"),
            SourcePatch("ESA Sentinel-2 檔案", "3小時40分前", "「近紅外波段確認 14 公里線路走廊物理連接完好。」", "一級科學遙測")
        )
    ),
    "wire-cnn-001" to StoryPatch(
        title = "CNN：太平洋海嘯預警網完成 45 座深海 DART-4 浮標感測器校驗",
        summary = "NOAA 與多國氣象機構確認 4,000 公尺深海聲學壓力感測器 100% 上線。",
        content = """
            華盛頓 / 東京 — CNN 國際頻道援引太平洋海嘯預警中心數據，環太平洋火環帶 45 座 DART-4 深海浮標實現毫米級海壓監測，衛星回傳延遲僅 1.9 秒。
        """.trimIndent(),
        source = "CNN 國際頻道",
        timestampString = "28分鐘前",
        imageCaption = "赤道太平洋深海聲學遙測浮標 // CNN 與 NOAA",
        keyFacts = listOf(
            "45 座深海海底壓力感測器全部上線",
            "實現 1.9 秒聲學至衛星超低延遲傳輸",
            "具備毫米級海面隆起探測能力"
        ),
        crossCheckSources = listOf("PTWC 公告 #142", "日本氣象廳海洋部", "澳洲氣象局"),
        sources = listOf(
            SourcePatch("NOAA 太平洋海嘯中心", "28分鐘前", "「全部 45 座 DART-4 站點數據零丟包穩定回傳。」", "一級首要觀測"),
            SourcePatch("日本氣象廳海洋部門", "35分鐘前", "「西北太平洋海溝感測器上行鏈路同步正常。」", "一級國家機構"),
            SourcePatch("澳洲氣象局", "45分鐘前", "「區域觀測數據完整性通過太平洋早期預警憲章審計。」", "一級區域氣象局")
        )
    ),
    "wire-bbc-001" to StoryPatch(
        title = "BBC：國際海事組織確立北極高海況科研航道劃界規範",
        summary = "IMO 與極地科研院所劃定 20 海里標準化科研航道並實施零排放生態緩衝區。",
        content = """
            倫敦 — BBC 新聞報導國際海事組織通過極地規則第六修正案，為民用科考船設立 20 海里聲學監測航道，並嚴格禁止在海洋哺乳動物覓食區 50 海里內排放廢水。
        """.trimIndent(),
        source = "BBC 國際新聞部",
        timestampString = "45分鐘前",
        imageCaption = "執行聲學測繪的民用極地科考破冰船 // BBC 與 IMO",
        keyFacts = listOf(
            "劃定 20 海里標準化極地科考走廊",
            "航行遙測數據即時上傳世界數據系統",
            "批准 50 海里海洋生態零排放緩衝區"
        ),
        crossCheckSources = listOf("IMO 極地規則公報", "英國南極調查局", "挪威極地研究所"),
        sources = listOf(
            SourcePatch("IMO 極地規則登記冊", "45分鐘前", "「全票通過民用北極科考船第六附件航行規範。」", "一級國際海事機構"),
            SourcePatch("英國南極調查局備忘錄", "55分鐘前", "「航道座標已與海底聲學測繪圖比對校準。」", "一級科研院所"),
            SourcePatch("挪威極地研究所審計", "1小時前", "「水深測繪符合 IMO 安全吃水區域標準。」", "一級科學權威")
        )
    ),
    "wire-sky-001" to StoryPatch(
        title = "Sky News：歐洲電網藉助同步調相機消納創紀錄 68GW 海上風電",
        summary = "ENTSO-E 證實北海跨國直流聯網在 55 節暴風下仍將頻率穩定在 50.00 Hz。",
        content = """
            倫敦 — 歐洲輸電系統營運商網路 ENTSO-E 實測顯示，在北海強風期間實現 68 吉瓦風電零棄風全額併網，頻率嚴控在 49.98 至 50.02 赫茲之間。
        """.trimIndent(),
        source = "天空新聞 Sky News",
        timestampString = "1小時前",
        imageCaption = "北海海上風電陣列與 HVDC 換流站 // Sky News 與 ENTSO-E",
        keyFacts = listOf(
            "68 吉瓦海上風電零棄風平穩併網",
            "電網頻率嚴格控制在 50.00±0.02 赫茲以內",
            "跨國高壓直流線利用率達 99.8%"
        ),
        crossCheckSources = listOf("ENTSO-E 透明數據平台", "英國國家電網 ESO", "TenneT 輸電營運商"),
        sources = listOf(
            SourcePatch("ENTSO-E 電網調度中心", "1小時前", "「面對 68GW 風電接入，系統頻率始終穩定於 50.00 Hz。」", "一級輸電權威"),
            SourcePatch("英國國家電網 ESO", "1小時10分前", "「北海跨海直流終端未出現任何熱過載。」", "一級電網營運方"),
            SourcePatch("TenneT TSO 帳本", "1小時20分前", "「同步調相機提供了 12,000 MVAr 無功慣量支撐。」", "一級系統營運方")
        )
    ),
    "wire-dw-001" to StoryPatch(
        title = "DW：歐洲同步輻射光源實現高密度電池微觀結構 50 奈米級成像",
        summary = "34 keV X 射線相襯層析揭示固態鋰硫電池硫晶體衰減路徑，循環效率維持 99.4%。",
        content = """
            柏林 / 格勒諾布爾 — 德國之聲報導歐洲同步輻射裝置（ESRF）於《自然·能源》發表成果，利用 34 keV 光束線實現亞 50 奈米立體成像，驗證碳奈米纖維支架可在 40 次循環中維持 99.4% 庫侖效率。
        """.trimIndent(),
        source = "DW 德國之聲",
        timestampString = "2小時前",
        imageCaption = "34 keV 相干 X 射線同步輻射實驗線站 // DW 與 ESRF",
        keyFacts = listOf(
            "實現工作態電池陰極亞 50 奈米立體層析成像",
            "連續監測 12 顆軟包電池完成 40 輪電化學循環",
            "精準定位多硫化物穿梭退化機制"
        ),
        crossCheckSources = listOf("ESRF ID16A 束線檔案", "Nature Energy 期刊", "馬克斯·普朗克研究所"),
        sources = listOf(
            SourcePatch("ESRF 束線技術台帳", "2小時前", "「亞 50nm 全像層析重建了固態 Li2S 析出分佈。」", "一級國家實驗室"),
            SourcePatch("Nature Energy 編輯部", "2小時15分前", "「同儕審查數據確認 40 輪循環保持 99.4% 效率。」", "一級學術期刊"),
            SourcePatch("馬普研究所備忘錄", "2小時35分前", "「穿透式電鏡 TEM 獨立驗證晶相穩定性。」", "一級研究機構")
        )
    ),
    "wire-nhk-001" to StoryPatch(
        title = "NHK：日本氣象廳啟用 1,200 公里海底光纖即時地震預警網路",
        summary = "南海海槽海底通訊光纜經 DAS 技術改造後每 10 公尺即設一處虛擬地震儀。",
        content = """
            東京 — 日本氣象廳啟用沿南海海槽佈設的 1,200 公里分散式聲學感測（DAS）海底光纜，利用瑞利散射雷射每 10 公尺測量應變，使 P 波偵測提早 8.4 秒。
        """.trimIndent(),
        source = "NHK 日本國際廣播電台",
        timestampString = "3小時前",
        imageCaption = "海底光纖地震監測敷設作業船 // NHK 與 JMA",
        keyFacts = listOf(
            "1,200 公里海底通訊光纜升級為地震感測器",
            "海溝沿線每 10 公尺提供高精度虛擬測震點",
            "地震早期預警爭取到額外 8.4 秒黃金時間"
        ),
        crossCheckSources = listOf("JMA 技術公報", "JAMSTEC 海洋地球觀測所", "東京大學地震研究所"),
        sources = listOf(
            SourcePatch("JMA 技術發布", "3小時前", "「1,200 公里南海海槽光纜雷射解調系統已全面投運。」", "一級國家機構"),
            SourcePatch("JAMSTEC 海洋科學日誌", "3小時20分前", "「P 波到達時間已與 DONET 海底觀測網交叉校準。」", "一級海洋研究機構"),
            SourcePatch("東京大學地震研究所", "3小時40分前", "「瑞利散射應變測量精度控制在 0.05 微應變內。」", "一級大學研究所")
        )
    ),
    "wire-bloom-001" to StoryPatch(
        title = "Bloomberg：國際清算銀行聯合七大央行完成代幣化批發存款原子結算試點",
        summary = "Agorá 專案完成 12.5 萬筆跨境模擬交易，結算耗時從 T+2 縮短至 3.8 秒。",
        content = """
            紐約 / 巴塞爾 — 國際清算銀行 BIS 聯合美英日法韓瑞墨七國央行及 40 家商業銀行驗證，透過智慧合約同步交割實現 3.8 秒原子結算且零零售帳戶接入。
        """.trimIndent(),
        source = "彭博電視 Bloomberg",
        timestampString = "4小時前",
        imageCaption = "國際金融交易終端與央行清算中心 // 彭博與 BIS",
        keyFacts = listOf(
            "跨 5 種主流貨幣完成 12.5 萬筆批發結算測試",
            "結算延遲從 48 小時降至 3.8 秒",
            "7 家央行與 40 家商業金融機構共同參與"
        ),
        crossCheckSources = listOf("BIS 創新中心", "紐約聯邦準備銀行", "英格蘭銀行"),
        sources = listOf(
            SourcePatch("BIS 創新中心第 41 號報告", "4小時前", "「Agorá 證實批發代幣化存款可在 3.8 秒完成原子結算。」", "一級多邊貨幣機構"),
            SourcePatch("紐約聯準研究部", "4小時20分前", "「機構間同步 PvP 清算流程經多輪壓測無故障。」", "一級中央銀行"),
            SourcePatch("英格蘭銀行系統審計", "4小時40分前", "「合規審核確認系統與零售銀行帳戶完全隔離。」", "一級中央銀行")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "網路貼文稱一般民眾存款將被強制轉為零售央行數位貨幣。",
                "BIS 與相關央行明確表示 Agorá 僅面向銀行間大額批發清算，不涉及任何個人消費帳戶。",
                "已確認共識：100% 機構批發清算試點，與個人儲蓄無關。"
            )
        )
    ),
    "wire-reu-001" to StoryPatch(
        title = "Reuters：海牙國際法院排定大陸棚海洋劃界言詞辯論日程",
        summary = "國際法院登記處公布 1,420 頁測繪證據歸檔，定於 2026 年 10 月 14 日開庭。",
        content = """
            海牙 — 國際法院依據《聯合國海洋法公約》第 76 條發布程序令，15 名常任法官將於 2026 年 10 月 14 日在和平宮召開公開言詞聽證。
        """.trimIndent(),
        source = "路透社事實核查台",
        timestampString = "5小時前",
        imageCaption = "海牙和平宮大法庭司法檔案 // 路透社與 ICJ",
        keyFacts = listOf(
            "公開言詞聽證確認定於 2026 年 10 月 14 日",
            "登記處受理 1,420 頁核驗製圖與水深證據",
            "15 人大法官合議庭依 UNCLOS 規則審理"
        ),
        crossCheckSources = listOf("ICJ 官方公報 2026/18", "UN DOALOS 登記處", "常設仲裁法院"),
        sources = listOf(
            SourcePatch("ICJ 官方公報 2026/18", "5小時前", "「法院定於 2026 年 10 月 14 日開啟言詞程序。」", "一級司法主檔"),
            SourcePatch("聯合國海洋法司 DOALOS", "5小時25分前", "「大陸棚主張文件均符合 UNCLOS 測繪標準。」", "一級聯合國秘書處"),
            SourcePatch("常設仲裁法院檔案", "5小時45分前", "「海牙國際司法排期已完成同步。」", "一級國際登記處")
        )
    ),
    "wire-us-policy-001" to StoryPatch(
        title = "AP & NPR：美國參議院跨黨派委員會推進電網現代化與清潔許可法案",
        summary = "S.4112 法案將跨州輸電審批上限縮至 24 個月，並獲 CBO 十年收支中性評分。",
        content = """
            華盛頓 — 美國參議院能源委員會以 15 比 4 的兩黨票數推進 S.4112 電網現代化法案，平衡清潔能源許可提速與農村製造業稅收抵免。
        """.trimIndent(),
        source = "NPR 與美聯社國會專線",
        timestampString = "1小時前",
        imageCaption = "跨黨派委員會會議期間的美國國會大廈 // AP 與 Congress.gov",
        keyFacts = listOf(
            "跨州高壓輸電環評審批壓縮至 24 個月封頂",
            "參院委員會 15-4 跨黨派投票通過",
            "經 CBO 審計未來 10 年財政收支保持中性"
        ),
        crossCheckSources = listOf("Congress.gov S.4112", "CBO 預算評分", "美聯社"),
        sources = listOf(
            SourcePatch("Congress.gov 立法檔案", "1小時前", "「委員會以 15-4 推進 S.4112 電網許可文本。」", "一級立法檔案"),
            SourcePatch("國會預算辦公室 CBO", "1小時15分前", "「確認十年週期內稅收抵免實現預算中性。」", "一級無黨派預算辦"),
            SourcePatch("美聯社華盛頓分社", "1小時30分前", "「兩黨黨鞭確認下週進入全院辯論窗口。」", "一級中立通訊社")
        )
    ),
    "wire-us-right-001" to StoryPatch(
        title = "Reuters & WSJ：美眾議院審議製造業設備全額抵扣延期與減支法案",
        summary = "議員權衡延續 100% 設備即時費用化政策及 2027 財年聯邦自由裁量支出上限。",
        content = """
            華盛頓 — 眾議院籌款委員會就延長中小企業設備 100% 費用化減稅條款展開審議，圍繞動態成長與靜態預算測算模型展開跨黨派討論。
        """.trimIndent(),
        source = "路透社國會專訊",
        timestampString = "2小時前",
        imageCaption = "財稅審議前夕的國會委員會廳 // 路透社",
        keyFacts = listOf(
            "保留 100% 中小企業生產設備即時費用抵扣",
            "將財政開支上限與放寬管制基準相結合",
            "明確標註動態與靜態收入估算差異"
        ),
        crossCheckSources = listOf("眾議院籌款委員會", "稅務聯合委員會 JCT", "路透社"),
        sources = listOf(
            SourcePatch("眾議院籌款委員會記錄", "2小時前", "「草案保留 100% 設備即時抵扣規則。」", "一級立法記錄"),
            SourcePatch("國會稅務聯合委員會", "2小時20分前", "「全院審議前已公開初步稅收模型。」", "一級無黨派委員會"),
            SourcePatch("路透社政策台", "2小時30分前", "「兩黨修正案定於週四聽證會審議。」", "一級中立通訊社")
        ),
        discrepancies = listOf(
            DiscrepancyPatch(
                "支持者與反對者對五年期赤字影響給出不同數字。",
                "動態成長模型與 CBO 靜態基準在五年期上相差約 1,800 億美元。",
                "條款已通過委員會初審，最終 CBO 評分待定稿修正後公布。"
            )
        )
    ),
    "wire-uk-parl-001" to StoryPatch(
        title = "BBC & 衛報：英國國會評估 NHS 數位分診提速與鐵路公有化時間表",
        summary = "西敏市跨黨派委員會公布 18 家醫療信託效率改善數據及 OBR 成本審計。",
        content = """
            倫敦 — 英國國會專門委員會審閱季度統計顯示，NHS 數位化預約與分診升級在 18 個信託轄區顯著縮短門診候診時長，同步核查客運鐵路特許權過渡預算。
        """.trimIndent(),
        source = "BBC 西敏市新聞",
        timestampString = "2小時前",
        imageCaption = "西敏宮國會委員會聽證 // BBC News",
        keyFacts = listOf(
            "18 家 NHS 醫療信託報告數位分診效率提升",
            "跨黨派委員會核查 OBR 鐵路轉型財政預測",
            "公開揭露客運鐵路移交節點清單"
        ),
        crossCheckSources = listOf("國會 Hansard 會議記錄", "英國預算責任辦公室 OBR", "BBC News"),
        sources = listOf(
            SourcePatch("英國國會 Hansard 記錄", "2小時前", "「專門委員會記錄 18 個信託診斷積壓減少。」", "一級國會檔案"),
            SourcePatch("預算責任辦公室 OBR", "2小時15分前", "「完成鐵路營運移交財政預測審計。」", "一級獨立審計"),
            SourcePatch("BBC 西敏市台", "2小時30分前", "「保守黨與自由民主黨議員提交跨黨派修正條款。」", "一級公共廣播")
        )
    ),
    "wire-ca-de-in-001" to StoryPatch(
        title = "DW、CBC 與路透社：G7 聯合印度簽署主權算力與 AI 安全開源評估協議",
        summary = "加、德、法、印、日、英、美及澳科研部門聯合批准公共超算透明模型審計基準。",
        content = """
            渥太華 / 柏林 / 新德里 — 各國科學部長簽署協議，協同開放公共超算叢集，對人工智慧模型進行無商業綁定、透明統一的安全性基準測評。
        """.trimIndent(),
        source = "CBC 新聞與 DW 國際",
        timestampString = "3小時前",
        imageCaption = "國際主權科學計算峰會 // CBC 與 DW",
        keyFacts = listOf(
            "G7 與印度共同簽署開放權重安全評估基準",
            "跨境協調國家級公共超算中心開展模型核查",
            "條約明確禁止專有商業平台鎖定"
        ),
        crossCheckSources = listOf("G7 廣島 AI 進程秘書處", "德國聯邦教研部 BMBF", "CBC News"),
        sources = listOf(
            SourcePatch("G7 AI 進程秘書處", "3小時前", "「12 家合作機構採納統一開源基準評估套件。」", "一級多邊機構"),
            SourcePatch("德國聯邦教研部 BMBF", "3小時20分前", "「歐盟與 G7 超算測試標準實現協同。」", "一級政府部門"),
            SourcePatch("CBC 科學部", "3小時30分前", "「加拿大與印度高校實驗室啟動聯合驗證。」", "一級公共廣播")
        )
    ),
    "wire-sports-001" to StoryPatch(
        title = "BBC 體育 & FIFA：半自動越位光學追蹤獲准用於洲際盃賽預選賽",
        summary = "12 機位 50Hz 骨骼追蹤將 VAR 越位判定時間縮短至平均 4.2 秒。",
        content = """
            蘇黎世 / 倫敦 — FIFA 與 IFAB 核准部署 50Hz 光學骨骼追蹤系統（追蹤 29 處肢體關鍵點），與足球內 500Hz IMU 踢球感測器同步，將 3D 越位複核從 34 秒降至 4.2 秒。
        """.trimIndent(),
        source = "BBC 體育專線",
        timestampString = "35分鐘前",
        imageCaption = "國際大賽球場光學追蹤系統校準 // BBC Sport 與 IFAB",
        keyFacts = listOf(
            "500Hz 球體 IMU 晶片配合 29 關鍵點光學追蹤",
            "越位判罰平均耗時降至 4.2 秒",
            "獲批用於各大洲世界盃預選賽"
        ),
        crossCheckSources = listOf("IFAB 技術通告 #29", "BBC 體育數據組", "路透社體育檔案"),
        sources = listOf(
            SourcePatch("IFAB 技術法則通告 #29", "35分鐘前", "「18 座受檢體育場 50Hz 光學追蹤全部達標。」", "一級管理機構"),
            SourcePatch("BBC 體育數據台", "42分鐘前", "「比賽日從觸球判定起平均延遲僅 4.2 秒。」", "一級廣播公司"),
            SourcePatch("路透社體育檔案", "50分鐘前", "「各足協代表批准統一場館校準規範。」", "一級通訊社")
        )
    ),
    "wire-cars-001" to StoryPatch(
        title = "DW：固態電池電動車通過 TÜV 與 JNCAP 1,050 公里嚴寒實測認證",
        summary = "在 -10°C 高寒測試中實現 1,054 公里 WLTP 續航，10%-80% 充電僅需 11.4 分鐘。",
        content = """
            慕尼黑 / 名古屋 — 德國 TÜV 南德意志集團與日本 JNCAP 聯合實測顯示，試產硫化物固態電池包在 -10°C 下保留 91.2% 可用續航（1,054 公里 WLTP），400kW 快充 11.4 分鐘可從 10% 充至 80%，針刺測試零熱失控。
        """.trimIndent(),
        source = "DW 汽車與出行部",
        timestampString = "48分鐘前",
        imageCaption = "正在接受 800V 直流認證的純電溜背原型車 // DW 與 TÜV",
        keyFacts = listOf(
            "800V 固態電池包獲 1,054 公里 WLTP 續航認證",
            "10% 至 80% 直流快充耗時僅 11.4 分鐘",
            "-10°C 嚴寒環境下保留 91.2% 公路續航"
        ),
        crossCheckSources = listOf("TÜV SÜD 認證報告", "JNCAP 安全名錄", "DW 出行台"),
        sources = listOf(
            SourcePatch("TÜV SÜD 汽車認證日誌", "48分鐘前", "「冷艙循環錄得 1,054km 認證續航及 11.4 分鐘快充。」", "一級認證機構"),
            SourcePatch("JNCAP 車輛安全登記處", "1小時前", "「機械穿刺測試電芯最高表溫低於 62°C。」", "一級國家安全實驗室"),
            SourcePatch("DW 出行台", "1小時15分前", "「歐洲高速超充樁測得持續 392kW 峰值功率。」", "一級廣播公司")
        )
    ),
    "wire-ai-001" to StoryPatch(
        title = "NPR & BBC 科技：手機裝置端多模態 NPU 將本地 AI 能耗大幅降低 58%",
        summary = "IEEE 與 MLPerf 基準驗證 4-bit 量化模型可全離線每秒輸出 46 tokens。",
        content = """
            舊金山 / 劍橋 — IEEE Hot Chips 公布的獨立基準顯示，新一代行動 NPU 運行 4-bit 7B 多模態模型每 Token 功耗下降 58%，維持每秒 46 Tokens 吞吐且全程本機加密隔離運行。
        """.trimIndent(),
        source = "NPR 與 BBC 科技部",
        timestampString = "1小時前",
        imageCaption = "光學檢測中的神經計算處理器晶圓 // NPR 與 IEEE",
        keyFacts = listOf(
            "行動 NPU 每 Token 推理功耗降低 58%",
            "純離線本機維持 46 tokens/秒，無任何雲端回傳",
            "通過標準 MLPerf Mobile v4.1 基準測試"
        ),
        crossCheckSources = listOf("MLPerf Mobile v4.1 台帳", "IEEE Micro 審計", "BBC 科技頻道"),
        sources = listOf(
            SourcePatch("MLPerf Mobile v4.1 台帳", "1小時前", "「INT4 NPU 實測 46 tok/s 且單次推理節能 58%。」", "一級公開基準"),
            SourcePatch("IEEE Micro 硬體審計", "1小時15分前", "「統一 LPDDR5X 頻寬消除了外部記憶體顛簸。」", "一級工程學會"),
            SourcePatch("BBC 科技記者記錄", "1小時30分前", "「飛航模式下多模態測試零網路封包發出。」", "一級廣播公司")
        )
    ),
    "wire-sports-f1-001" to StoryPatch(
        title = "Sky 體育 & FIA：2026 年主動氣動與 100% 合成環保燃料動力單元通過台架測試",
        summary = "350kW 電驅混動單元使用零化石合成燃料順利完成 5,000 公里耐久測驗。",
        content = """
            銀石 / 馬拉內羅 — 國際汽聯發布 2026 規則動力單元認證數據：50/50 內燃機與 350kW MGU-K 混動系統採用空氣捕集合成電子燃料完成 5,000 公里耐久測試，主動前後翼在風洞中降低 32% 直道風阻。
        """.trimIndent(),
        source = "天空體育與 FIA 技術組",
        timestampString = "2小時前",
        imageCaption = "風洞測試中的單座賽車主動氣動底盤 // Sky 與 FIA",
        keyFacts = listOf(
            "100% 非化石合成電子燃料通過 5,000 公里實測",
            "350kW 馬達與內燃機實現 50/50 動力配比",
            "主動空氣動力學套件降低 32% 直道阻力"
        ),
        crossCheckSources = listOf("FIA 單座技術公報", "Sky News", "路透社"),
        sources = listOf(
            SourcePatch("FIA 單座技術公報", "2小時前", "「100% 合成環保賽用燃料完成 5,000 公里台架耐久測試。」", "一級賽車管理機構"),
            SourcePatch("Sky News 工程組", "2小時15分前", "「主動氣動低阻 X 模式測得風阻降低 32%。」", "一級廣播公司"),
            SourcePatch("路透社賽車專線", "2小時30分前", "「全部四家廠隊引擎供應商通過燃料化學審計。」", "一級中立通訊社")
        )
    ),
    "wire-media-001" to StoryPatch(
        title = "NHK & BBC 文化：國際動畫與遊戲保護聯盟編目 14,000 份歷史原始碼與原畫",
        summary = "東京、倫敦和羅徹斯特博物館完成歷史主機 ROM、賽璐珞原畫與著色器無損保存。",
        content = """
            京都 / 倫敦 — 日英美三國文化遺產機構聯合上線開源博物館索引，完成 14,000 份歷史動畫賽璐珞片及遊戲早期開發版本的校驗和冗餘歸檔，向全球學者與粉絲無付費牆開放。
        """.trimIndent(),
        source = "NHK 文化與 BBC 藝術部",
        timestampString = "3小時前",
        imageCaption = "動畫手稿與互動媒體恆溫保存庫 // NHK 與 BFI",
        keyFacts = listOf(
            "無損保存 14,000 份歷史遊戲版本與動畫原畫片",
            "東京、倫敦與羅徹斯特檔案館校驗碼完全一致",
            "向全球學術研究者開放零 DRM 索引目錄"
        ),
        crossCheckSources = listOf("日本國立電影檔案館", "英國電影協會 BFI 檔案館", "NHK 藝術部"),
        sources = listOf(
            SourcePatch("日本國立電影檔案館", "3小時前", "「依據聯合國教科文組織數位規則編目 14,000 份原畫與開發套件。」", "一級文化檔案館"),
            SourcePatch("BFI 國家檔案館策展筆記", "3小時20分前", "「倫敦與京都保存庫實現跨洲校驗和完全一致。」", "一級國家檔案館"),
            SourcePatch("NHK 藝術部", "3小時35分前", "「面向公眾開放零付費牆學術檢索索引。」", "一級廣播公司")
        )
    )
)
