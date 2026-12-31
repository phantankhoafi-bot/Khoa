package com.example.data

/**
 * Rich grammar formula details — Batch 05 (Formulas #33–#40):
 * Preesens & tương lai, Imperfekti (khẳng định & phủ định), Perfekti,
 * Pluskvamperfekti, Konditionaali (preesens & perfekti), Imperatiivi yksikkö.
 */
val grammarDetailBatch05: Map<String, GrammarFormulaDetail> = mapOf(
    "preesens_tulevaisuus" to GrammarFormulaDetail(
        formulaId = "preesens_tulevaisuus",
        meaningAndUsageVi = """
            **Thì hiện tại (*Preesens*) và cách diễn đạt tương lai:** Tiếng Phần Lan **KHÔNG có thì tương lai riêng** (không có trợ động từ kiểu "will" trong tiếng Anh). Thì **Preesens** đảm nhiệm cả **hiện tại đang diễn ra, thói quen lặp lại, sự thật hiển nhiên VÀ tương lai**!

            **4 cách để người nghe biết bạn đang nói về TƯƠNG LAI:**
            1. **Trạng từ chỉ thời gian tương lai + Preesens:** *Huomenna **matkustan** Ouluun* (Ngày mai tôi sẽ đi Oulu), *Ensi vuonna **valmistun*** (Năm sau tôi sẽ tốt nghiệp).
            2. **Dùng Tân ngữ toàn phần (-n / -t) với Preesens:** *Luen **kirjan*** = Tôi **sẽ** đọc hết cuốn sách (đối lập với *Luen **kirjaa*** = Tôi đang đọc sách).
            3. **Động từ ý định *aikoa* + nguyên mẫu 1:** ***Aion** opiskella suomea* (Tôi dự định sẽ học tiếng Phần Lan).
            4. **Cấu trúc *tulla* + *-maan/-mään* (dự báo / cam kết trang trọng):** *Sää **tulee olemaan** lämmin* (Thời tiết sẽ ấm áp), *Me **tulemme muistamaan** tämän päivän* (Chúng tôi sẽ mãi nhớ ngày này).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia động từ ở thì Preesens theo 6 nhóm động từ (#4–#9)",
                detailVi = "• Gắn 6 đuôi ngôi vào thân hiện tại: **-n, -t, -(kéo dài nguyên âm cuối), -mme, -tte, -vat/-vät**.\n• Phủ định: **en, et, ei, emme, ette, eivät** + thân *minä* bỏ *-n* (*en puhu, ei syö, emme tule, eivät halua*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chọn phương tiện đánh dấu tương lai tự nhiên nhất",
                detailVi = "• Kế hoạch chắc chắn / lịch trình: **Preesens + mốc thời gian** (*Tapaamme kello viisi*, *Lähden huomenna*).\n• Dự định cá nhân ('sẽ / định'): **aikoa + nguyên mẫu** (*Aion ostaa uuden auton*).\n• Diễn tả chắc chắn hoàn tất trong tương lai: **Preesens + Totaaliobjekti** (*Ostan sen huomenna*, *Siivoan keittiön*).\n• Dự báo dài hạn / văn viết trang trọng: **tulla + -maan/-mään** (*Tämä tulee muuttamaan kaiken*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia Preesens khẳng định & phủ định (mẫu: lähteä = rời đi)",
                headers = listOf("Ngôi", "Khẳng định (Preesens)", "Phủ định (Preesens)"),
                rows = listOf(
                    listOf("minä", "lähden (ht→hd)", "en lähde"),
                    listOf("sinä", "lähdet", "et lähde"),
                    listOf("hän", "lähtee (MẠNH)", "ei lähde"),
                    listOf("me", "lähdemme", "emme lähde"),
                    listOf("te", "lähdette", "ette lähde"),
                    listOf("he", "lähtevät (MẠNH)", "eivät lähde")
                ),
                footnoteVi = "Thêm 'huomenna' (ngày mai) trước bất kỳ dạng nào trên đây là thành câu tương lai hoàn chỉnh!"
            ),
            GrammarInflectionTable(
                titleVi = "Bảng so sánh 4 cách nói tương lai trong tiếng Phần Lan",
                headers = listOf("Cách diễn đạt", "Ví dụ tiếng Phần Lan", "Sắc thái nghĩa"),
                rows = listOf(
                    listOf("Preesens + thời gian", "Matkustan huomenna Turkuun.", "Tự nhiên nhất, lịch trình chắc chắn"),
                    listOf("Preesens + Totaaliobjekti", "Luen tämän kirjan loppuun.", "Cam kết làm xong trong tương lai"),
                    listOf("aikoa + A-infinitiivi", "Aion hakea uutta työtä.", "Dự định, kế hoạch cá nhân"),
                    listOf("tulla + -maan/-mään", "Hinta tulee nousemaan.", "Dự báo khách quan, văn viết/báo chí")
                )
            )
        ),
        exceptionsVi = listOf(
            "Không lạm dụng **tulla + -maan** như chữ 'will' trong tiếng Anh! Trong lời nói hàng ngày, *Huomenna menen töihin* tự nhiên hơn rất nhiều so với *Huomenna tulen menemään töihin* (nghe nặng nề, kiểu dịch từ tiếng Anh).",
            "Với **olla** khi nói dự báo tương lai ở văn trang trọng có thể dùng *tulee olemaan* (*Kesästä **tulee olemaan** lämmin* hoặc ngắn gọn hơn: *Kesästä **tulee** lämmin*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Huomenna **menen** kouluun ja illalla **soitan** äidille.", "Ngày mai tôi sẽ đi học và buổi tối tôi sẽ gọi cho mẹ.", "Preesens + trạng từ thời gian = tương lai tự nhiên nhất."),
            GrammarRichExample("Dễ", "**En tule** tänään juhliin, koska **olen** kipeä.", "Hôm nay tôi sẽ không đến tiệc vì tôi bị ốm.", "Phủ định Preesens dùng cho cả tương lai gần."),
            GrammarRichExample("Trung bình", "**Ostan** uuden takin heti, kun **saan** palkkaa.", "Tôi sẽ mua chiếc áo khoác mới ngay khi nhận lương.", "Tân ngữ toàn phần 'uuden takin' làm Preesens mang nghĩa tương lai."),
            GrammarRichExample("Trung bình", "**Aion** opiskella tänä vuonna paljon ja **aion** osallistua YKI-testiin.", "Năm nay tôi dự định học thật nhiều và sẽ thi YKI.", "aikoa (k→∅: aion, aiot, aikoo) + A-infinitiivi."),
            GrammarRichExample("Khó", "Luen nyt tätä artikkelia, mutta huomenna **luen** koko raportin loppuun.", "Bây giờ tôi đang đọc bài báo này, nhưng ngày mai tôi sẽ đọc hết cả bản báo cáo.", "Đối lập Partitiivi (đang đọc) vs. Totaaliobjekti (sẽ đọc xong)."),
            GrammarRichExample("Khó", "Asiantuntijat arvioivat, että etätyö **tulee pysymään** yleisenä myös tulevaisuudessa.", "Các chuyên gia đánh giá rằng làm việc từ xa sẽ tiếp tục phổ biến cả trong tương lai.", "tulla + -maan/-mään trong ngữ cảnh dự báo báo chí.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Huomenna tulen mennä kauppaan.", "Huomenna menen kauppaan.", "1) tulla đòi -maan/-mään chứ không phải nguyên mẫu 1; 2) kế hoạch đơn giản chỉ cần Preesens (menen)!"),
            GrammarMistakeItem("Aion opiskelemaan suomea.", "Aion opiskella suomea.", "Động từ 'aikoa' đi với A-infinitiivi (opiskella), không dùng -maan."),
            GrammarMistakeItem("Minä olen menossa huomenna? (thường nhầm khi muốn nói 'tôi sẽ đi' như 'I am going to').", "Menen huomenna / Aion mennä huomenna.", "'olla menossa' nghĩa là ĐANG trên đường đi ngay lúc này, không phải 'going to' chỉ tương lai xa.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Luen kirjaa (hiện tại tiếp diễn) vs. Luen kirjan (tương lai hoàn tất)",
                differenceVi = "Chỉ cần đổi tân ngữ từ Partitiivi sang Totaaliobjekti (-n), câu Preesens tự động chuyển từ 'đang làm' sang 'sẽ làm xong'!",
                exampleFi = "Kirjoitan **viestiä** (Tôi đang viết tin nhắn) ≠ Kirjoitan **viestin** (Tôi sẽ viết xong tin nhắn).",
                exampleVi = "Cách diễn tả tương lai cực kỳ đặc trưng của tiếng Phần Lan."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, người Phần Lan gần như 100% dùng **Preesens** + từ chỉ thời gian (*Huomen mä meen*, *Ens viikol me nähdään*) hoặc **meinata** (= *aikoa*: *Mä meinaan ostaa sen*).",
        registerPairs = listOf(
            "Aion lähteä huomenna." to "Mä meinaan lähtee huomenna.",
            "Tapaamme ensi viikolla." to "Me nähdään ens viikol.",
            "En tiedä, tuleeko hän." to "Mä en tiiä, tuleeks se."
        ),
        memoryTipDetailedVi = "**Mẹo 'Không có will — cứ Preesens mà nói!':** Muốn nói tương lai trong tiếng Phần Lan, ưu tiên theo thứ tự: (1) **Preesens + mốc thời gian** (*Huomenna menen*); (2) **aikoa + nguyên mẫu** khi nhấn mạnh ý định (*Aion mennä*); (3) chỉ dùng **tulla + -maan** khi dự báo trang trọng.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Dịch tự nhiên nhất: 'Ngày mai tôi sẽ mua một chiếc xe đạp mới.'", "Huomenna ostan uuden pyörän.", "Dùng Preesens + huomenna + Totaaliobjekti (uuden pyörän)."),
            GrammarSelfCheckItem("2. Chia 'aikoa' ở ngôi minä, hän và phủ định minä.", "aion / aikoo / en aio", "aikoa là nhóm 1 có K-P-T thuận k→∅: aion, aiot, aikoo, aiomme, aiotte, aikovat; en aio."),
            GrammarSelfCheckItem("3. Câu 'Siivoan keittiön' mang nghĩa đang dọn hay sẽ dọn xong?", "Sẽ dọn xong toàn bộ nhà bếp (tương lai hoàn tất).", "Tân ngữ toàn phần 'keittiön' (-n) + Preesens luôn chỉ hành động hoàn tất trong tương lai.")
        )
    ),

    "imperfekti_myonteinen" to GrammarFormulaDetail(
        formulaId = "imperfekti_myonteinen",
        meaningAndUsageVi = """
            **Imperfekti khẳng định (Thì quá khứ đơn — dấu hiệu *-i-* / *-si-*):** dùng để kể về **hành động, sự kiện đã xảy ra và kết thúc tại một thời điểm xác định trong quá khứ** (*eilen* = hôm qua, *viime viikolla* = tuần trước, *vuonna 2020*, *kaksi päivää sitten* = 2 ngày trước).

            **Khi nào dùng:**
            • Kể lại sự kiện đã chấm dứt hoàn toàn: *Eilen **kävin** kirjastossa ja **luin** kaksi tuntia.*
            • Chuỗi hành động nối tiếp trong quá khứ: ***Heräsin** seitsemältä, **join** kahvia ja **lähdin** töihin.*
            • Lưu ý: Nếu hành động vẫn còn kéo dài đến hiện tại hoặc nói "đã từng" không nêu mốc thời gian → dùng **Perfekti** (#36), không dùng Imperfekti!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Nhóm 1: Gắn -i- vào thân hiện tại (biến đổi nguyên âm cuối + K-P-T như hiện tại!)",
                detailVi = "• **-o, -ö, -u, -y**: giữ nguyên + **-i-** (*puhua → puhuin*, *sanoa → sanoin*, *kysyä → kysyin*, *istua → istuin*).\n• **-e, -i, -ä**: **RỤNG** nguyên âm cuối + **-i-** (*lukea → luin*, *lähteä → lähdin*, *oppia → opin*, *etsiä → etsin*, *pitää → pidin*, *elää → elin*).\n• **-a (từ 2 âm tiết):**\n  - Âm tiết đầu chứa **a** (*antaa, maksaa, ajaa, laulaa, auttaa, sataa, kaataa*): đổi **-a → -oi-** (*annoin, maksoin, ajoin, lauloin, autoin, satoi, kaadoin*).\n  - Âm tiết đầu chứa **o / u** (*ostaa, ottaa, muistaa, soittaa, nostaa, hoitaa*): **RỤNG -a** + **-i-** (*ostin, otin, muistin, soitin, nostin, hoidin*).\n• **-a (từ ≥ 3 âm tiết):** **LUÔN RỤNG -a** + **-i-** (*kirjoittaa → kirjoitin*, *odottaa → odotin*, *rakastaa → rakastin*, *matkustaa → matkustin*).\n• **Nhóm -si- (không hạ K-P-T!):** nhiều động từ đuôi *-taa/-tää* sau nguyên âm đôi/dài hoặc *l, n, r* đổi thành **-si-**: *tietää → tiesin*, *pyytää → pyysin*, *löytää → löysin*, *huutaa → huusin*, *lentää → lensin*, *kääntää → käänsin*, *rakentaa → rakensin*, *ymmärtää → ymmärsin*, *tuntea → tunsin*, *piirtää → piirsin*, *kieltää → kielsin*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Nhóm 2 & Nhóm 3: Biến nguyên âm đôi (VT2) / bỏ -e- (VT3) + -i-",
                detailVi = "• **Nhóm 2:** bỏ nguyên âm đầu của nguyên âm đôi hoặc rút gọn nguyên âm dài + **-i-**: *syödä → söin*, *juoda → join*, *viedä → vein*, *tuoda → toin*, *saada → sain*, *jäädä → jäin*, *voida → voin*, *uida → uin*; **bất quy tắc:** *käydä → kävin*, *tehdä → tein*, *nähdä → näin*.\n• **Nhóm 3:** bỏ **-e-** của thân hiện tại (MẠNH nếu K-P-T ngược!) + **-i-**: *tulla → tulin*, *mennä → menin*, *olla → olin*, *opiskella → opiskelin*, *nousta → nousin*, *pestä → pesin*, *ajatella → ajattelin*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Nhóm 4 (-si-), Nhóm 5 (-tsi-), Nhóm 6 (-ni-)",
                detailVi = "• **Nhóm 4:** thân MẠNH (K-P-T ngược!) + **-si-** (*haluta → halusin*, *tavata → tapasin*, *pelata → pelasin*, *herätä → heräsin*, *tykätä → tykkäsin*, *vastata → vastasin*, *osata → osasin*).\n• **Nhóm 5:** thân + **-tsi-** (*tarvita → tarvitsin*, *valita → valitsin*, *häiritä → häiritsin*).\n• **Nhóm 6:** thân MẠNH + **-ni-** (*vanheta → vanhenin*, *lämmetä → lämpenin*, *paeta → pakenin*).\n• **Lưu ý ngôi thứ 3 số ít (hän):** KHÔNG kéo dài chữ *i* (*hän puhui, hän osti, hän söi, hän tuli, hän halusi*)!"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia Imperfekti đủ 6 ngôi cho 6 nhóm động từ",
                headers = listOf("Ngôi", "VT1 (antaa / ostaa)", "VT2 (syödä / käydä)", "VT3 (tulla)", "VT4 (tavata)"),
                rows = listOf(
                    listOf("minä", "annoin / ostin", "söin / kävin", "tulin", "tapasin"),
                    listOf("sinä", "annoit / ostit", "söit / kävit", "tulit", "tapasit"),
                    listOf("hän", "antoi / osti", "söi / kävi", "tuli", "tapasi"),
                    listOf("me", "annoimme / ostimme", "söimme / kävimme", "tulimme", "tapasimme"),
                    listOf("te", "annoitte / ostitte", "söitte / kävitte", "tulitte", "tapasitte"),
                    listOf("he", "antoivat / ostivat", "söivät / kävivät", "tulivat", "tapasivat")
                ),
                footnoteVi = "VT5 (tarvita): tarvitsin, tarvitsit, tarvitsi, tarvitsimme, tarvitsitte, tarvitsivat. VT6 (lämmetä): lämpenin, lämpenit, lämpeni, lämpenimme, lämpenitte, lämpenivät."
            )
        ),
        exceptionsVi = listOf(
            "**käydä → kävin** (không phải *käin*!); **tehdä → tein**; **nähdä → näin**; **juosta → juoksin**.",
            "Một số động từ nhóm 1 ngắn có **Preesens và Imperfekti trùng nhau** ở tất cả hoặc hầu hết các ngôi (nhờ ngữ cảnh phân biệt): *etsiä → etsin* (tôi đang tìm / tôi đã tìm), *voida → voin* (tôi có thể / tôi đã có thể), *uida → uin*, *sallia → sallin*, *tanssia → tanssin* (ngôi *hän* khác nhau: *tanssii* vs. *tanssi*!).",
            "Lưu ý **pitää** (giữ/thích) → **pidin, pidit, piti** (K-P-T thuận t→d), khác với **tietää → tiesin** (biến sang -si-!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Eilen **ostin** uuden kirjan ja **luin** sitä illalla.", "Hôm qua tôi đã mua một cuốn sách mới và đọc nó vào buổi tối.", "ostaa (đầu o → rụng a) → ostin; lukea (k→∅) → luin."),
            GrammarRichExample("Dễ", "**Söimme** lounasta ravintolassa ja **kävimme** sitten museossa.", "Chúng tôi đã ăn trưa ở nhà hàng rồi ghé bảo tàng.", "syödä → söimme; käydä → kävimme."),
            GrammarRichExample("Trung bình", "**Annoin** hänelle lahjan ja hän **tuli** todella iloiseksi.", "Tôi đã tặng anh ấy món quà và anh ấy trở nên rất vui.", "antaa (đầu a → -oi-, nt→nn) → annoin; tulla → tuli."),
            GrammarRichExample("Trung bình", "**Tapasin** vanhan ystävän asemalla, ja **puhuimme** pitkään.", "Tôi đã gặp người bạn cũ ở ga, và chúng tôi nói chuyện rất lâu.", "tavata (VT4, K-P-T ngược v→p) → tapasin."),
            GrammarRichExample("Khó", "Hän **tiesi** vastauksen heti ja **käänsi** koko tekstin suomeksi.", "Cô ấy biết câu trả lời ngay lập tức và đã dịch toàn bộ văn bản sang tiếng Phần Lan.", "Nhóm -si-: tietää → tiesi; kääntää → käänsi."),
            GrammarRichExample("Khó", "**Tarvitsin** apua muutossa, joten **soitin** veljelleni, joka **auttoi** minua koko päivän.", "Tôi cần giúp đỡ khi chuyển nhà nên tôi gọi cho anh trai, người đã giúp tôi suốt cả ngày.", "tarvita → tarvitsin (VT5); soittaa → soitin (đầu o); auttaa → auttoi (đầu a → -oi-).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Eilen ostoin maitoa / antin lahjan.", "Eilen ostin maitoa / annoin lahjan.", "2 âm tiết đuôi -aa: âm tiết đầu o/u thì RỤNG a (ostin); âm tiết đầu a thì đổi sang -oi- (annoin)!"),
            GrammarMistakeItem("Hän puhuii / Hän halusi-i.", "Hän puhui / Hän halusi.", "Ngôi 'hän' ở Imperfekti KHÔNG nhân đôi chữ -i cuối (khác với Preesens 'puhuu')."),
            GrammarMistakeItem("Eilen käin kaupassa / tekin ruokaa.", "Eilen kävin kaupassa / tein ruokaa.", "Bất quy tắc bắt buộc thuộc: käydä → kävin; tehdä → tein; nähdä → näin.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Imperfekti (ostin) vs. Perfekti (olen ostanut)",
                differenceVi = "Imperfekti dùng khi có **mốc thời gian quá khứ đã đóng kín** (*eilen, viime vuonna, kaksi tuntia sitten*). Perfekti dùng khi nhấn mạnh **kết quả ở hiện tại** hoặc **kinh nghiệm không nêu thời điểm cụ thể** (*Olen käynyt Lapissa*).",
                exampleFi = "**Kävin** Lapissa viime talvena. ≠ **Olen käynyt** Lapissa kahdesti.",
                exampleVi = "Thấy 'eilen / viime viikolla' → bắt buộc dùng Imperfekti!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, ngôi **hän (se)** thường rụng **-i** cuối ở Imperfekti nếu thân kết thúc bằng *-si* hoặc *-ti* (*se sano = hän sanoi, se halu(s) = hän halusi, se tapas = hän tapasi, se kysy = hän kysyi*), còn **me** dùng bị động quá khứ (**me mentiin, me ostettiin, me tavattiin**)!",
        registerPairs = listOf(
            "Me menimme eilen elokuviin." to "Me mentiin eilen leffaan.",
            "Hän sanoi, että hän tapasi sinut." to "Se sano, et se tapas sut.",
            "He tulivat myöhässä." to "Ne tuli myöhäs."
        ),
        memoryTipDetailedVi = "**Mẹo 'Quy tắc vàng VT1 đuôi -aa':** 2 âm tiết có nguyên âm đầu **A** → **-OI-** (*antaa→annoin, maksaa→maksoin, ajaa→ajoin, laulaa→lauloin, auttaa→autoin*); đầu **O/U** hoặc **≥ 3 âm tiết** → **RỤNG A + -I-** (*ostaa→ostin, ottaa→otin, muistaa→muistin, kirjoittaa→kirjoitin*). VT4 luôn **-si-** (*halusin, tapasin*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Imperfekti ngôi 'minä' cho: maksaa, ottaa, kirjoittaa.", "maksoin / otin / kirjoitin", "maksaa (đầu a → -oi-); ottaa (đầu o → rụng a, tt→t); kirjoittaa (3 âm tiết → rụng a, tt→t)."),
            GrammarSelfCheckItem("2. Chia Imperfekti ngôi 'hän' cho: tietää, tavata, käydä.", "tiesi / tapasi / kävi", "tietää dùng -si- (tiesi); tavata là VT4 K-P-T ngược (tapasi); käydä bất quy tắc (kävi)."),
            GrammarSelfCheckItem("3. Chia Imperfekti ngôi 'he' cho: ymmärtää, tarvita, lämmetä.", "ymmärsivät / tarvitsivat / lämpenivät", "ymmärtää (-si-); tarvita (VT5 -tsi-); lämmetä (VT6 -ni-, mm→mp).")
        ),
        correctedMemoryTipVi = "Động từ VT1 2 âm tiết đuôi -aa: âm tiết đầu có A → -oi- (antaa→annoin, maksaa→maksoin, auttaa→autoin); âm tiết đầu có O/U hoặc từ ≥ 3 âm tiết → bỏ -a + -i- (ostaa→ostin, ottaa→otin, kirjoittaa→kirjoitin)."
    ),

    "imperfekti_kielteinen" to GrammarFormulaDetail(
        formulaId = "imperfekti_kielteinen",
        meaningAndUsageVi = """
            **Imperfekti phủ định (Quá khứ đơn phủ định — *en/et/ei + -nut/-nyt*, *emme/ette/eivät + -neet*):** diễn tả điều **đã KHÔNG xảy ra** tại một thời điểm trong quá khứ.

            **Điểm khác biệt cốt lõi so với tiếng Anh/Việt:**
            • Tiếng Phần Lan **KHÔNG** lấy dạng quá khứ khẳng định (*ostin, tuli*) để phủ định (CẤM nói *en ostin* hay *ei tuli*!).
            • Thay vào đó, ta dùng **động từ phủ định *en/et/ei/emme/ette/eivät*** + **phân từ quá khứ NUT-partisiippi** (**-nut/-nyt** cho số ít; **-neet** cho số nhiều)!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn trợ động từ phủ định theo 6 ngôi (chia theo số ít / số nhiều)",
                detailVi = "• **Số ít:** *minä **en**, sinä **et**, hän **ei*** + phân từ số ít (**-nut/-nyt / -lut/-lyt / -rut/-ryt / -sut/-syt**).\n• **Số nhiều:** *me **emme**, te **ette**, he **eivät*** + phân từ số nhiều (**-neet / -leet / -reet / -seet**)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Tạo NUT-partisiippi từ DẠNG NGUYÊN MẪU (Perusmuoto) cho 6 nhóm động từ",
                detailVi = "• **Nhóm 1:** bỏ *-a/-ä* cuối (giữ THÂN MẠNH!) + **-nut/-nyt / -neet** (*puhua → puhunut/puhuneet*, *ostaa → ostanut*, *lukea → lukenut*, *ottaa → ottanut*, *tietää → tietänyt*, *lähteä → lähtenyt*).\n• **Nhóm 2:** bỏ *-da/-dä* + **-nut/-nyt / -neet** (*syödä → syönyt/syöneet*, *juoda → juonut*, *käydä → käynyt*, *tehdä → tehnyt*, *nähdä → nähnyt*).\n• **Nhóm 3 (ĐỒNG HÓA ÂM!):** bỏ 2 chữ cuối (*-la/-na/-ra/-ta*) rồi nhân đôi phụ âm cuối thân + **-ut/-yt / -eet** (giữ nguyên bậc K-P-T YẾU của nguyên mẫu!):\n  - *tulla → **tullut / tulleet***, *olla → **ollut / olleet***, *ajatella → **ajatellut / ajatelleet***\n  - *mennä → **mennyt / menneet***, *panna → **pannut / panneet***\n  - *purra → **purrut / purreet***, *surra → **surrut / surreet***\n  - *nousta → **noussut / nousseet***, *pestä → **pessyt / pesseet***, *juosta → **juossut / juosseet***\n• **Nhóm 4, 5, 6:** bỏ *-ta/-tä* cuối (giữ nguyên bậc K-P-T YẾU của nguyên mẫu!) + **-nnut/-nnyt / -nneet** (*haluta → halunnut*, *tavata → tavannut*, *tykätä → tykännyt*, *pelätä → pelännyt*, *tarvita → tarvinnut*, *valita → valinnut*, *vanheta → vanhennut*, *lämmetä → lämmennyt*, *paeta → paennut*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đừng quên chuyển tân ngữ sang Partitiivi!",
                detailVi = "• Vì là câu phủ định, tân ngữ phải chia **Partitiivi**: *Ostin **auton*** → *En ostanut **autoa***; *Luin **kirjan*** → *En lukenut **kirjaa***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Imperfekti phủ định đủ 6 ngôi (mẫu: ostaa, tulla, tavata)",
                headers = listOf("Ngôi", "VT1 (ostaa)", "VT3 (tulla)", "VT4 (tavata)"),
                rows = listOf(
                    listOf("minä", "en ostanut", "en tullut", "en tavannut"),
                    listOf("sinä", "et ostanut", "et tullut", "et tavannut"),
                    listOf("hän", "ei ostanut", "ei tullut", "ei tavannut"),
                    listOf("me", "emme ostaneet", "emme tulleet", "emme tavanneet"),
                    listOf("te", "ette ostaneet", "ette tulleet", "ette tavanneet"),
                    listOf("he", "eivät ostaneet", "eivät tulleet", "eivät tavanneet")
                ),
                footnoteVi = "Chú ý: Khi xưng hô lịch sự 'Te' với 1 NGƯỜI DUY NHẤT, phân từ để SỐ ÍT: 'Ette ostanut, herra Virtanen?' Còn với nhiều người dùng số nhiều: 'Ette ostaneet'."
            )
        ),
        exceptionsVi = listOf(
            "**nähdä → nähnyt / nähneet** và **tehdä → tehnyt / tehneet** (chỉ bỏ *-dä* rồi cộng *-nyt*, rất đều theo nhóm 2!).",
            "**juosta → juossut / juosseet** (đồng hóa *s + n → ss*, không có chữ *k* của *juoksen*!).",
            "**Lưu ý K-P-T cực quan trọng:** NUT-partisiippi lấy trực tiếp từ nguyên mẫu nên **KHÔNG có đổi bậc K-P-T nào cả** so với nguyên mẫu: *ottaa → ottanut* (giữ tt), *ajatella → ajatellut* (giữ t yếu), *tavata → tavannut* (giữ v yếu), *tykätä → tykännyt* (giữ k yếu), *lämmetä → lämmennyt* (giữ mm yếu)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**En ostanut** eilen mitään, koska kauppa oli kiinni.", "Hôm qua tôi đã không mua gì cả vì cửa hàng đóng cửa.", "ostaa → en ostanut."),
            GrammarRichExample("Dễ", "Hän **ei tullut** kouluun eikä **soittanut** opettajalle.", "Anh ấy đã không đến trường và cũng không gọi cho giáo viên.", "tulla → ei tullut (đồng hóa ll); soittaa → soittanut."),
            GrammarRichExample("Trung bình", "**Emme tavanneet** häntä asemalla, emmekä **nähneet** bussia.", "Chúng tôi đã không gặp anh ấy ở ga và cũng không thấy xe buýt.", "Số nhiều me → -neet: tavanneet, nähneet."),
            GrammarRichExample("Trung bình", "Lapset **eivät syöneet** keittoa eivätkä **pesseet** käsiään.", "Lũ trẻ đã không ăn súp và cũng không rửa tay.", "syödä → syöneet; pestä → pesseet (đồng hóa ss)."),
            GrammarRichExample("Khó", "Anteeksi, **en ymmärtänyt** kysymystäsi enkä **ajatellut** asiaa tarkemmin.", "Xin lỗi, tôi đã không hiểu câu hỏi của bạn và cũng chưa nghĩ kỹ về chuyện đó.", "ymmärtää → ymmärtänyt; ajatella → ajatellut (giữ t yếu!)."),
            GrammarRichExample("Khó", "Sää **ei lämmennyt** koko viikkoon, joten **emme päässeet** uimaan emmekä **tarvinneet** uimapukua.", "Thời tiết không ấm lên suốt cả tuần, nên chúng tôi đã không được đi bơi và cũng không cần đồ bơi.", "lämmetä → lämmennyt; päästä → päässeet; tarvita → tarvinneet.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("En ostin / Ei tuli / Emme menimme.", "En ostanut / Ei tullut / Emme menneet.", "Quá khứ phủ định BẮT BUỘC dùng phân từ -nut/-nyt (số ít) và -neet (số nhiều), KHÔNG dùng dạng quá khứ khẳng định!"),
            GrammarMistakeItem("Me emme tullut eilen.", "Me emme tulleet eilen.", "Chủ ngữ số nhiều (me, te, he) bắt buộc đổi -nut → -neet (tulleet, ostaneet, menneet) trong kirjakieli!"),
            GrammarMistakeItem("En tapannut häntä / En tykkännyt siitä.", "En tavannut häntä / En tykännyt siitä.", "NUT-partisiippi của VT4–6 giữ nguyên bậc YẾU của nguyên mẫu: tavata → tavannut, tykätä → tykännyt.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Imperfekti phủ định (en ostanut) vs. Perfekti phủ định (en ole ostanut)",
                differenceVi = "Chỉ khác nhau đúng một chữ **ole**! *En ostanut* = hôm qua/lúc đó tôi đã không mua (sự việc đã xong). *En ole ostanut* = tính đến bây giờ tôi vẫn chưa mua (có thể lát nữa sẽ mua).",
                exampleFi = "**En lukenut** kirjaa eilen. ≠ **En ole lukenut** tätä kirjaa vielä.",
                exampleVi = "Thấy 'vielä' (chưa) hoặc 'koskaan' (chưa bao giờ) → luôn chọn Perfekti phủ định (en ole + -nut)!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, chữ **-t** cuối của *-nut/-nyt* rụng đi thành **-nu/-ny** (*en ostanu, ei tullu, ei menny, ei nähny, ei tehny*), và với ngôi **ne** dùng luôn dạng số ít (*ne ei tullu*), còn ngôi **me** dùng bị động quá khứ phủ định (*me ei menty, me ei ostettu*)!",
        registerPairs = listOf(
            "En nähnyt häntä eilen." to "Mä en nähny sitä eilen.",
            "He eivät tulleet juhliin." to "Ne ei tullu juhliin.",
            "Emme ostaneet sitä autoa." to "Me ei ostettu sitä autoo."
        ),
        memoryTipDetailedVi = "**Mẹo 'Phủ định quá khứ = Nguyên mẫu + -nut/-neet (không đụng K-P-T!)':** Chỉ cần nhớ đồng hóa nhóm 3 (**l→ll, n→nn, r→rr, s→ss**) và nhân đôi **n** ở nhóm 4–6 (**halunnut, tavannut, tarvinnut**). Số nhiều luôn đổi thành **-neet / -leet / -reet / -seet**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chuyển sang quá khứ phủ định: 'Minä luin kirjan.'", "Minä en lukenut kirjaa.", "lukea → lukenut (thân mạnh k!); tân ngữ chuyển sang Partitiivi 'kirjaa'."),
            GrammarSelfCheckItem("2. Chuyển sang quá khứ phủ định: 'He tulivat ajoissa ja tapasivat opettajan.'", "He eivät tulleet ajoissa eivätkä tavanneet opettajaa.", "số nhiều: tulleet, tavanneet (giữ v yếu!); opettajan → opettajaa."),
            GrammarSelfCheckItem("3. Chia NUT-partisiippi số ít cho: pestä, tykätä, nähdä.", "pessyt / tykännyt / nähnyt", "pestä (s→ss + -yt); tykätä (giữ k yếu + -nnyt); nähdä (bỏ -dä + -nyt).")
        )
    ),

    "perfekti" to GrammarFormulaDetail(
        formulaId = "perfekti",
        meaningAndUsageVi = """
            **Perfekti (Thì hiện tại hoàn thành — *olla* ở hiện tại + *-nut/-nyt / -neet*):** nối liền **quá khứ với hiện tại**. Tương đương rất sát với Present Perfect (*have/has done*) trong tiếng Anh.

            **3 ngữ cảnh vàng dùng Perfekti:**
            1. **Kinh nghiệm sống ("đã từng / chưa bao giờ") — không nêu mốc thời gian cụ thể:** ***Olen käynyt** Lapissa* (Tôi đã từng đến Lapland), ***En ole koskaan nähnyt** karhua* (Tôi chưa bao giờ thấy gấu).
            2. **Hành động bắt đầu trong quá khứ và VẪN TIẾP TỤC đến hiện tại:** ***Olen asunut** Suomessa kolme vuotta* (Tôi đã sống ở Phần Lan được 3 năm — và bây giờ vẫn đang sống!).
            3. **Hành động đã xong (hoặc chưa xong) và kết quả còn tác động ngay hiện tại:** ***Olen kadottanut** avaimeni* (Tôi làm mất chìa khóa rồi — giờ không mở cửa được!), ***En ole vielä syönyt*** (Tôi vẫn chưa ăn).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia trợ động từ 'olla' ở thì hiện tại (khẳng định & phủ định)",
                detailVi = "• **Khẳng định:** *olen, olet, on, olemme, olette, ovat*.\n• **Phủ định:** *en ole, et ole, ei ole, emme ole, ette ole, eivät ole*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Ghép với NUT-partisiippi (-nut/-nyt ở số ít; -neet ở số nhiều)",
                detailVi = "• Số ít (*minä, sinä, hän*): *olen **asunut**, et ole **tullut**, hän on **tehnyt***.\n• Số nhiều (*me, te, he*): *olemme **asuneet**, ette ole **tulleet**, he ovat **tehneet***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đặt câu hỏi bằng -ko/-kö gắn vào 'olla' (KHÔNG gắn vào phân từ!)",
                detailVi = "• ***Oletko** käynyt Suomessa?* (Bạn đã từng đến Phần Lan chưa?)\n• ***Onko** hän jo syönyt?* (Anh ấy ăn chưa?)\n• ***Etkö** ole vielä lukenut tätä kirjaa?* (Bạn vẫn chưa đọc cuốn sách này à?)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia Perfekti đủ 6 ngôi (Khẳng định & Phủ định — mẫu: asua, mennä)",
                headers = listOf("Ngôi", "Khẳng định (asua / mennä)", "Phủ định (asua / mennä)"),
                rows = listOf(
                    listOf("minä", "olen asunut / mennyt", "en ole asunut / mennyt"),
                    listOf("sinä", "olet asunut / mennyt", "et ole asunut / mennyt"),
                    listOf("hän", "on asunut / mennyt", "ei ole asunut / mennyt"),
                    listOf("me", "olemme asuneet / menneet", "emme ole asuneet / menneet"),
                    listOf("te", "olette asuneet / menneet", "ette ole asuneet / menneet"),
                    listOf("he", "ovat asuneet / menneet", "eivät ole asuneet / menneet")
                ),
                footnoteVi = "Từ dấu hiệu hay đi với Perfekti: jo (rồi), vielä (vẫn chưa), aina (luôn luôn), koskaan (từng/chưa bao giờ), kauan (lâu rồi), koko päivän (suốt cả ngày nay)."
            )
        ),
        exceptionsVi = listOf(
            "Khi hỏi bằng câu hỏi **Oletko käynyt...?**, câu trả lời ngắn khẳng định là **Olen.** (có/rồi), phủ định là **En ole.** (chưa) — lặp lại trợ động từ *olla* chứ không lặp phân từ!",
            "Động từ **olla** tự chia Perfekti với chính nó: ***Olen ollut** täällä tunnin* (Tôi đã ở đây 1 tiếng rồi); phủ định: ***En ole ollut** siellä*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Olen asunut** Helsingissä kaksi vuotta.", "Tôi đã sống ở Helsinki được hai năm (và hiện vẫn đang sống).", "Hành động kéo dài từ quá khứ tới hiện tại."),
            GrammarRichExample("Dễ", "**Oletko** koskaan **käynyt** Rovaniemellä?", "Bạn đã bao giờ đến Rovaniemi chưa?", "Hỏi kinh nghiệm sống: Oletko + käynyt."),
            GrammarRichExample("Trung bình", "Hän **on** jo **tehnyt** kotitehtävät, mutta minä **en ole** vielä **aloittanut**.", "Cô ấy đã làm xong bài tập về nhà rồi, nhưng tôi vẫn chưa bắt đầu.", "jo / vielä + Perfekti."),
            GrammarRichExample("Trung bình", "**Olemme opiskelleet** suomea yhdessä syksystä asti.", "Chúng tôi đã cùng nhau học tiếng Phần Lan từ mùa thu tới nay.", "Số nhiều me → olemme + opiskelleet (đồng hóa ll)."),
            GrammarRichExample("Khó", "He **eivät ole** vielä **saaneet** vastausta, vaikka he **ovat lähettäneet** hakemuksen ajoissa.", "Họ vẫn chưa nhận được câu trả lời dù họ đã gửi đơn đúng hạn.", "Số nhiều he → eivät ole saaneet / ovat lähettäneet."),
            GrammarRichExample("Khó", "Viime aikoina sää **on ollut** poikkeuksellisen lämmin, emmekä **ole tarvinneet** talvitakkia.", "Gần đây thời tiết ấm bất thường, và chúng tôi chưa hề cần đến áo khoác mùa đông.", "olla → on ollut; tarvita → emme ole tarvinneet.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Olen käynyt Turussa eilen.", "Kävin Turussa eilen.", "Khi có mốc thời gian quá khứ đã kết thúc (eilen, viime viikolla, vuonna 2022), BẮT BUỘC dùng Imperfekti, không dùng Perfekti!"),
            GrammarMistakeItem("Asun Suomessa jo kolme vuotta (dùng Preesens như tiếng Việt).", "Olen asunut Suomessa jo kolme vuotta.", "Hành động đã diễn ra 'được bao lâu tới nay' trong tiếng Phần Lan BẮT BUỘC dùng Perfekti!"),
            GrammarMistakeItem("He ovat lukenut tämän kirjan.", "He ovat lukeneet tämän kirjan.", "Với chủ ngữ số nhiều (me, te, he), phân từ phải đổi thành -neet (lukeneet).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Perfekti (olen asunut) vs. Imperfekti (asuin)",
                differenceVi = "*Olen asunut Turussa kolme vuotta* = Tôi đã sống ở Turku 3 năm và **bây giờ vẫn đang ở Turku**. *Asuin Turussa kolme vuotta* = Trước kia tôi từng sống ở Turku 3 năm nhưng **bây giờ đã chuyển đi chỗ khác rồi**!",
                exampleFi = "**Olen asunut** täällä 5 vuotta (vẫn ở đây) ≠ **Asuin** täällä 5 vuotta (đã dọn đi).",
                exampleVi = "Phân biệt cực kỳ quan trọng về mặt ý nghĩa thực tế!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, *olla* rút ngắn thành **oon, oot, on, ollaan, ootte, on** và phân từ rụng *-t* thành **-nu/-ny** (*Mä oon käyny, Ooks sä syöny?, Ne ei oo tullu*, và *me* dùng **me ollaan tehty / me ei olla tehty**!).",
        registerPairs = listOf(
            "Oletko jo syönyt?" to "Ooks sä jo syöny?",
            "En ole vielä käynyt siellä." to "Mä en oo viel käyny siel.",
            "Olemme asuneet täällä kauan." to "Me ollaan asuttu tääl kauan."
        ),
        memoryTipDetailedVi = "**Mẹo 'Perfekti = CẦU NỐI QUÁ KHỨ → HIỆN TẠI':** Thấy 4 từ khóa **jo** (rồi), **vielä** (chưa), **koskaan** (từng/chưa bao giờ), **đã ... được X năm nay** → lập tức chọn **olla + -nut/-neet**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Dịch: 'Tôi đã học tiếng Phần Lan được một năm rồi (và vẫn đang học).'", "Olen opiskellut suomea vuoden.", "Hành động kéo dài đến hiện tại dùng Perfekti: olen opiskellut."),
            GrammarSelfCheckItem("2. Đặt câu hỏi: 'Các bạn (te) đã xem bộ phim đó chưa?'", "Oletteko nähneet sen elokuvan?", "Oletteko + nähneet (số nhiều) + sen elokuvan."),
            GrammarSelfCheckItem("3. Chọn Imperfekti hay Perfekti: 'En ____ (nähdä) häntä eilen, mutta ____ (soittaa) hänelle jo tänään.'", "nähnyt / olen soittanut", "Vế 1 có 'eilen' → Imperfekti phủ định (en nähnyt); vế 2 có 'jo tänään' (ngày hôm nay chưa hết) → Perfekti (olen soittanut).")
        )
    ),

    "pluskvamperfekti" to GrammarFormulaDetail(
        formulaId = "pluskvamperfekti",
        meaningAndUsageVi = """
            **Pluskvamperfekti (Thì quá khứ hoàn thành — *olin/olit/oli...* + *-nut/-nyt / -neet*):** diễn tả một hành động **đã xảy ra và hoàn tất TRƯỚC một mốc hoặc một hành động khác trong quá khứ** ("trước khi chuyện B xảy ra thì chuyện A đã xảy ra rồi").

            **Khi nào dùng:**
            • Xác lập thứ tự trước – sau giữa 2 sự việc quá khứ: *Kun saavuin asemalle, juna **oli** jo **lähtenyt*** (Khi tôi đến ga thì tàu đã chạy mất rồi).
            • Giải thích nguyên nhân/nền tảng cho một trạng thái quá khứ: *Hän oli väsynyt, koska hän **oli valvonut** koko yön* (Anh ấy mệt vì đã thức trắng cả đêm).
            • Trong câu tường thuật gián tiếp ở quá khứ: *Hän kertoi, että hän **oli asunut** ennen Oulussa* (Anh ấy kể rằng trước đó anh ấy đã sống ở Oulu).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Khẳng định: chia 'olla' ở Imperfekti + NUT-partisiippi (-nut/-nyt / -neet)",
                detailVi = "• Số ít: *olin, olit, oli* + **-nut/-nyt** (*olin syönyt, olit tullut, oli lähtenyt*).\n• Số nhiều: *olimme, olitte, olivat* + **-neet** (*olimme syöneet, olitte tulleet, olivat lähteneet*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Phủ định: CHÚ Ý CẢ HAI PHÂN TỪ ĐỀU CHIA SỐ ÍT / SỐ NHIỀU!",
                detailVi = "• **Số ít:** *en / et / ei **ollut*** + **-nut/-nyt** (*en ollut syönyt, ei ollut tullut*).\n• **Số nhiều:** *emme / ette / eivät **olleet*** + **-neet** (*emme olleet syöneet, eivät olleet tulleet* — CẢ **olleet** lẫn động từ chính đều là số nhiều **-neet**!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia Pluskvamperfekti đủ 6 ngôi (Khẳng định & Phủ định — mẫu: lähteä)",
                headers = listOf("Ngôi", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("minä", "olin lähtenyt", "en ollut lähtenyt"),
                    listOf("sinä", "olit lähtenyt", "et ollut lähtenyt"),
                    listOf("hän", "oli lähtenyt", "ei ollut lähtenyt"),
                    listOf("me", "olimme lähteneet", "emme olleet lähteneet"),
                    listOf("te", "olitte lähteneet", "ette olleet lähteneet"),
                    listOf("he", "olivat lähteneet", "eivät olleet lähteneet")
                ),
                footnoteVi = "Cấu trúc tường thuật thường đi cùng: kun (khi), ennen kuin (trước khi), koska (bởi vì), että (rằng)."
            )
        ),
        exceptionsVi = listOf(
            "Với động từ **olla**, hai chữ *ollut* đứng liền nhau trong phủ định là hoàn toàn chuẩn ngữ pháp: *En **ollut ollut** siellä koskaan ennen* (Trước đó tôi chưa từng ở đó bao giờ); khẳng định: *Olin **ollut** sairaana viikon*.",
            "Cẩn thận đừng nhầm Pluskvamperfekti phủ định (*en **ollut** syönyt*) với Perfekti phủ định (*en **ole** syönyt*)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Kun tulin kotiin, äiti **oli** jo **tehnyt** ruokaa.", "Khi tôi về đến nhà thì mẹ đã nấu đồ ăn xong rồi.", "Hành động nấu ăn xảy ra trước lúc về nhà → oli tehnyt."),
            GrammarRichExample("Dễ", "**En ollut lukenut** kirjaa ennen koetta, joten koe oli vaikea.", "Tôi đã chưa đọc sách trước kỳ thi nên bài thi rất khó.", "Phủ định số ít: en ollut lukenut."),
            GrammarRichExample("Trung bình", "Juna **oli** juuri **lähtenyt**, kun saavuimme asemalle.", "Tàu vừa mới chạy mất khi chúng tôi tới ga.", "oli lähtenyt (trước) ↔ saavuimme (sau)."),
            GrammarRichExample("Trung bình", "He kertoivat, että he **olivat asuneet** Tampereella ennen muuttoa.", "Họ kể rằng họ đã từng sống ở Tampere trước khi chuyển đi.", "Số nhiều khẳng định: olivat asuneet."),
            GrammarRichExample("Khó", "**Emme olleet tavanneet** koskaan aiemmin, vaikka **olimme jutelleet** puhelimessa monta kertaa.", "Chúng tôi chưa từng gặp nhau trước đó, dù chúng tôi đã nói chuyện điện thoại nhiều lần.", "Số nhiều phủ định: emme olleet tavanneet (cả 2 phân từ số nhiều!)."),
            GrammarRichExample("Khó", "Huomasin vasta kotona, että **olin unohtanut** lompakkoni ravintolaan enkä **ollut ottanut** kuittia.", "Về đến nhà tôi mới nhận ra là mình đã quên ví ở nhà hàng và đã không lấy hóa đơn.", "olin unohtanut + enkä ollut ottanut.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Me emme ollut syöneet.", "Me emme olleet syöneet.", "Ở số nhiều phủ định Pluskvamperfekti, trợ động từ 'ollut' cũng phải đổi thành 'olleet'!"),
            GrammarMistakeItem("Kun tulin kotiin, hän oli lähti.", "Kun tulin kotiin, hän oli lähtenyt.", "Sau 'oli' phải dùng NUT-partisiippi (lähtenyt), không dùng Imperfekti (lähti)."),
            GrammarMistakeItem("En ole käynyt siellä ennen kuin muutin Suomeen.", "En ollut käynyt siellä ennen kuin muutin Suomeen.", "Mốc so sánh nằm trong quá khứ (muutin) nên phải lùi về Pluskvamperfekti (en ollut käynyt).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Perfekti (olen tehnyt) vs. Pluskvamperfekti (olin tehnyt)",
                differenceVi = "Perfekti so với **HIỆN TẠI** (*Bây giờ tôi đã làm xong rồi: Olen tehnyt*). Pluskvamperfekti so với **MỘT MỐC QUÁ KHỨ** (*Hôm qua lúc 5 giờ tôi đã làm xong rồi: Olin tehnyt*).",
                exampleFi = "**Olen** jo **syönyt** (nên bây giờ tôi no) ≠ **Olin** jo **syönyt** (nên lúc đó tôi no).",
                exampleVi = "Đổi 'olen → olin' là lùi toàn bộ bức tranh về trước mốc quá khứ."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, *ollut* rút thành **ollu**, động từ chính rút thành **-nu/-ny** (*Mä en ollu nähny sitä*), và ngôi **me** dùng bị động **me oltiin menty / me ei oltu menty**!",
        registerPairs = listOf(
            "Juna oli jo lähtenyt." to "Juna oli jo lähteny.",
            "Emme olleet kuulleet siitä." to "Me ei oltu kuultu siit.",
            "He olivat unohtaneet avaimet." to "Ne oli unohtanu avaimet."
        ),
        memoryTipDetailedVi = "**Mẹo 'Pluskvamperfekti = Quá khứ của Quá khứ':** Cấu trúc giống hệt Perfekti, chỉ đổi **olen → olin** (và phủ định **en ole → en ollut**, số nhiều **emme ole → emme olleet**). Cứ thấy *kun + quá khứ*, hãy kiểm tra xem hành động kia có xảy ra TRƯỚC ĐÓ không!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền Pluskvamperfekti: 'Kun soitin hänelle, hän ____ jo ____ (nukkua) tunnin.'", "oli / nukkunut", "oli + nukkunut (hành động xảy ra trước 'soitin')."),
            GrammarSelfCheckItem("2. Chuyển sang phủ định: 'He olivat opiskelleet suomea ennen kurssia.'", "He eivät olleet opiskelleet suomea ennen kurssia.", "Số nhiều phủ định: eivät olleet + opiskelleet."),
            GrammarSelfCheckItem("3. Sửa lỗi sai: 'Emme ollut käyneet siellä aiemmin.'", "Emme olleet käyneet siellä aiemmin.", "Chủ ngữ 'me' → phải dùng 'olleet', không dùng 'ollut'.")
        )
    ),

    "konditionaali_preesens" to GrammarFormulaDetail(
        formulaId = "konditionaali_preesens",
        meaningAndUsageVi = """
            **Konditionaali hiện tại (Thức điều kiện — dấu hiệu *-isi-*):** diễn tả **lời nói lịch sự, mong muốn, ước mơ, giả thiết không có thật ở hiện tại/tương lai, và lời khuyên**.

            **Khi nào dùng:**
            • **Giao tiếp lịch sự cực quan trọng ở Phần Lan:** ***Haluaisin** kahvin* (Tôi muốn gọi một ly cà phê — lịch sự hơn *Haluan* rất nhiều!), ***Voisitko** auttaa minua?* (Bạn có thể giúp tôi được không?), ***Saisinko** laskun?* (Cho tôi xin hóa đơn nhé?).
            • **Câu điều kiện giả định (*Jos...*):** *Jos minulla **olisi** rahaa, **ostaisin** kesämökin* (Nếu tôi có tiền, tôi sẽ mua nhà nghỉ mùa hè).
            • **Mong muốn, ước mơ (*Toivoisin, että...* / *Olisi kiva...*):** ***Olisi** mukavaa tavata!* (Sẽ thật vui nếu được gặp!).
            • **Lời khuyên nhẹ nhàng:** *Sinun **kannattaisi** levätä* (Bạn nên nghỉ ngơi đấy), *Sinun **pitäisi** käydä lääkärissä* (Bạn nên đi khám bác sĩ).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · LUÔN LẤY THÂN MẠNH (cả 6 ngôi khẳng định lẫn phủ định KHÔNG hạ K-P-T!)",
                detailVi = "• Lấy thân ngôi **he** (bỏ *-vat/-vät*) — thân này luôn ở bậc **MẠNH** cho tất cả 6 nhóm động từ!\n• Ví dụ: *lukea → luke-*, *ottaa → otta-*, *antaa → anta-*, *tulla → tule-*, *tavata → tapaa-*, *tarvita → tarvitse-*, *lämmetä → lämpene-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Biến đổi nguyên âm cuối thân trước khi gắn -isi-",
                detailVi = "• **-a, -ä, -o, -ö, -u, -y (1 nguyên âm): GIỮ NGUYÊN + -isi-!**\n  - *antaa → **antaisin*** (giữ a & nt mạnh!), *ottaa → **ottaisin*** (giữ a & tt!), *tietää → **tietäisin*** (giữ ä & t!), *puhua → **puhuisin***, *sanoa → **sanoisin***.\n• **-e, -i: RỤNG + -isi-!**\n  - *lukea → **lukisin*** (giữ k mạnh!), *lähteä → **lähtisin*** (giữ ht mạnh!), *oppia → **oppisin*** (giữ pp mạnh!), *tulla → **tulisin***, *mennä → **menisin***, *olla → **olisin***, *tarvita → **tarvitsisin***, *lämmetä → **lämpenisin***.\n• **Nhóm 4 (đuôi -aa/-ää dài ở thân he): RÚT NGẮN 1 nguyên âm + -isi-** (đuôi *-ua/-oa* giữ nguyên):\n  - *tavata → tapaa- → **tapaisin***, *pelata → pelaa- → **pelaisin***, *tykätä → tykkää- → **tykkäisin***, *herätä → herää- → **heräisin***, *haluta → halua- → **haluaisin***, *siivota → siivoa- → **siivoaisin***.\n• **Nhóm 2 (nguyên âm đôi/dài): giống Imperfekti + -isi-:**\n  - *syödä → **söisin***, *juoda → **joisin***, *viedä → **veisin***, *saada → **saisin***, *jäädä → **jäisin***, *voida → **voisin***, *käydä → **kävisin***, *tehdä → **tekisin***, *nähdä → **näkisin***!"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Gắn 6 đuôi ngôi & tạo dạng phủ định (không đổi theo ngôi!)",
                detailVi = "• **Khẳng định:** *-isin, -isit, **-isi** (ngôi hän KHÔNG kéo dài!), -isimme, -isitte, -isivat/-isivät*.\n• **Phủ định:** *en / et / ei / emme / ette / eivät* + **thân-isi** (*en haluaisi, et tulisi, ei ottaisi, emme tekisi, eivät olisi*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia Konditionaali đủ 6 ngôi (Khẳng định & Phủ định — mẫu: ottaa, olla, haluta)",
                headers = listOf("Ngôi", "ottaa (lấy — VT1)", "olla (là — VT3)", "haluta (muốn — VT4)", "Phủ định (haluta)"),
                rows = listOf(
                    listOf("minä", "ottaisin", "olisin", "haluaisin", "en haluaisi"),
                    listOf("sinä", "ottaisit", "olisit", "haluaisit", "et haluaisi"),
                    listOf("hän", "ottaisi", "olisi", "haluaisi", "ei haluaisi"),
                    listOf("me", "ottaisimme", "olisimme", "haluaisimme", "emme haluaisi"),
                    listOf("te", "ottaisitte", "olisitte", "haluaisitte", "ette haluaisi"),
                    listOf("he", "ottaisivat", "olisivat", "haluaisivat", "eivät haluaisi")
                ),
                footnoteVi = "Bất quy tắc đặc biệt cần nhớ thuộc lòng: tehdä → tekisin, nähdä → näkisin, käydä → kävisin, juosta → juoksisin."
            )
        ),
        exceptionsVi = listOf(
            "**tehdä → tekisin** (giữ chữ *k* từ thân *teke-*!) và **nähdä → näkisin** (giữ chữ *k* từ thân *näke-*!) — KHÔNG nói *teisin* hay *näisin*!",
            "**käydä → kävisin** (giống *kävin* ở Imperfekti).",
            "Trong câu điều kiện **Jos...**, tiếng Phần Lan dùng **Konditionaali ở CẢ HAI VẾ** (*Jos minulla **olisi** aikaa, **matkustaisin** Japaniin* — khác tiếng Anh dùng quá khứ ở vế *If*!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Haluaisin** yhden kahvin ja korvapuustin, kiitos.", "Cho tôi xin một ly cà phê và một bánh quế nhé, cảm ơn.", "Lịch sự khi gọi đồ ăn/uống."),
            GrammarRichExample("Dễ", "**Voisitko** toistaa tuon hitaammin?", "Bạn có thể nhắc lại câu đó chậm hơn được không?", "Voisitko = yêu cầu lịch sự."),
            GrammarRichExample("Trung bình", "**Olisi** ihanaa, jos **tulisit** käymään viikonloppuna!", "Sẽ thật tuyệt nếu cuối tuần bạn ghé chơi!", "Cả hai vế đều chia Konditionaali (olisi + tulisit)."),
            GrammarRichExample("Trung bình", "Jos **voittaisin** lotossa, **ostaisin** talon järven rannalta enkä **tekisi** ylitöitä.", "Nếu tôi trúng xổ số, tôi sẽ mua nhà bên bờ hồ và sẽ không làm thêm giờ nữa.", "voittaa → voittaisin (giữ tt!); tehdä → enkä tekisi."),
            GrammarRichExample("Khó", "Mielestäni sinun **kannattaisi** levätä nyt, ettei flunssa **pahenisi**.", "Theo tôi bạn nên nghỉ ngơi ngay bây giờ để bệnh cảm không nặng thêm.", "kannattaa → kannattaisi; paheta (VT6) → pahenisi."),
            GrammarRichExample("Khó", "Vaikka **tietäisin** vastauksen, **en kertoisi** sitä vielä, jotta **oppisitte** ratkaisemaan sen itse.", "Dù tôi có biết câu trả lời đi nữa tôi cũng sẽ chưa nói ngay để các bạn tự học cách giải.", "tietää → tietäisin (giữ ä!); kertoa → kertoisi (giữ rt mạnh!); oppia → oppisitte (giữ pp mạnh!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Otaisin kahvin / En teisi / Luisin.", "Ottaisin kahvin / En tekisi / Lukisin.", "Konditionaali LUÔN dùng THÂN MẠNH (ottaisin, lukisin, antaisin, kertoisin) và tehdä → tekisin, nähdä → näkisin!"),
            GrammarMistakeItem("Jos minulla oli rahaa, ostaisin auton.", "Jos minulla olisi rahaa, ostaisin auton.", "Trong câu giả thiết Jos..., CẢ HAI vế đều phải dùng Konditionaali (-isi-), không dùng Imperfekti như tiếng Anh!"),
            GrammarMistakeItem("Tietisin vastauksen / Antisin apua.", "Tietäisin vastauksen / Antaisin apua.", "Nguyên âm -a và -ä KHÔNG rụng trước -isi- (chỉ -e và -i mới rụng)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Imperfekti (-i-) vs. Konditionaali (-isi-)",
                differenceVi = "1) Imperfekti hạ K-P-T thuận ở *minä/sinä/me/te* (*luin, otin, annoin*), còn Konditionaali LUÔN MẠNH (*lukisin, ottaisin, antaisin*). 2) Trước *-i-* của Imperfekti thì *-ä* rụng (*tietää→tiesin, pitää→pidin*), còn trước *-isi-* thì *-a/-ä* GIỮ NGUYÊN (*tietäisin, pitäisin*)!",
                exampleFi = "**Otin** kahvia (đã lấy) ≠ **Ottaisin** kahvia (tôi muốn lấy).",
                exampleVi = "Phát âm rõ chữ -isi- và bậc mạnh để người nghe phân biệt ngay!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-isi** ở ngôi *hän (se)* và câu phủ định thường rụng **-i** cuối thành **-is**: *se olis (= hän olisi), en haluis (= en haluaisi), ois kiva (= olisi kiva), voiks sä (= voisitko)*; riêng *olisi* rút siêu gọn thành **ois** (*Mä oisin / Ois kiva*)!",
        registerPairs = listOf(
            "Olisi mukavaa tavata!" to "Ois kiva nähä!",
            "En haluaisi lähteä vielä." to "Mä en haluis lähtee viel.",
            "Voisitko auttaa minua?" to "Voisiks sä auttaa mua?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Konditionaali = THÂN MẠNH + CHỈ RỤNG E, I':** Nhớ kỹ 3 điều: (1) Không bao giờ hạ K-P-T (*ottaisin, lukisin, antaisin*); (2) **-a/-ä** giữ nguyên (*antaisin, tietäisin*), chỉ **-e/-i** rụng (*lukisin, tulisin, oppisin*); (3) Câu *Jos...* giả thiết dùng **-isi- ở cả 2 vế**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Konditionaali ngôi 'minä' cho: antaa, lukea, tehdä.", "antaisin / lukisin / tekisin", "antaa giữ a + nt mạnh; lukea bỏ e + k mạnh; tehdä bất quy tắc tekisin."),
            GrammarSelfCheckItem("2. Dịch lịch sự: 'Nếu tôi có thời gian, tôi sẽ đi cùng bạn.'", "Jos minulla olisi aikaa, lähtisin kanssasi.", "Cả hai vế đều chia Konditionaali: olisi + lähtisin."),
            GrammarSelfCheckItem("3. Chia phủ định Konditionaali ngôi 'he' cho: tulla, tavata, tietää.", "eivät tulisi / eivät tapaisi / eivät tietäisi", "Phủ định Konditionaali không có đuôi ngôi, luôn giữ thân mạnh -isi.")
        )
    ),

    "konditionaali_perfekti" to GrammarFormulaDetail(
        formulaId = "konditionaali_perfekti",
        meaningAndUsageVi = """
            **Konditionaali perfekti (Thức điều kiện quá khứ — *olisin/olisit/olisi...* + *-nut/-nyt / -neet*):** diễn tả **giả thiết trái ngược hoàn toàn với thực tế ĐÃ XẢY RA trong quá khứ** ("đáng lẽ đã...", "giá mà hồi đó đã... thì đã...").

            **Khi nào dùng:**
            • **Hối tiếc / trách nhẹ chuyện đã qua:** *Minun **olisi pitänyt** lähteä aikaisemmin!* (Đáng lẽ tôi phải đi sớm hơn mới đúng!), ***Olisin halunnut** tulla, mutta olin sairaana* (Tôi đã rất muốn đến, nhưng tôi bị ốm).
            • **Câu điều kiện không có thật trong quá khứ (loại 3):** *Jos **olisin tiennyt**, **olisin kertonut** sinulle* (Nếu hồi đó tôi biết thì tôi đã nói với bạn rồi).
            • **Đoán chuyện đã có thể xảy ra:** *Ilman apuasi **emme olisi onnistuneet*** (Không có sự giúp đỡ của bạn thì chúng tôi đã không thành công nổi).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Khẳng định: chia 'olla' ở Konditionaali + NUT-partisiippi",
                detailVi = "• **Số ít:** *olisin, olisit, olisi* + **-nut/-nyt** (*olisin tullut, olisit nähnyt, olisi ostanut*).\n• **Số nhiều:** *olisimme, olisitte, olisivat* + **-neet** (*olisimme tulleet, olisitte nähneet, olisivat ostaneet*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Phủ định: động từ phủ định + 'olisi' (KHÔNG đổi ngôi!) + NUT-partisiippi",
                detailVi = "• **Số ít:** *en / et / ei **olisi*** + **-nut/-nyt** (*en olisi tiennyt, ei olisi mennyt*).\n• **Số nhiều:** *emme / ette / eivät **olisi*** + **-neet** (*emme olisi tienneet, eivät olisi menneet* — nhớ **olisi** giữ nguyên, chỉ phân từ chính đổi sang **-neet**!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia Konditionaali perfekti đủ 6 ngôi (mẫu: tietää = biết)",
                headers = listOf("Ngôi", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("minä", "olisin tiennyt", "en olisi tiennyt"),
                    listOf("sinä", "olisit tiennyt", "et olisi tiennyt"),
                    listOf("hän", "olisi tiennyt", "ei olisi tiennyt"),
                    listOf("me", "olisimme tienneet", "emme olisi tienneet"),
                    listOf("te", "olisitte tienneet", "ette olisi tienneet"),
                    listOf("he", "olisivat tienneet", "eivät olisi tienneet")
                ),
                footnoteVi = "Chú ý bất quy tắc rất hay dùng: tietää có hai dạng NUT-partisiippi đều đúng — 'tietänyt' (đều) và 'tiennyt' (rất phổ biến trong văn chuẩn hiện đại!)."
            )
        ),
        exceptionsVi = listOf(
            "**tietää** có cả **tiennyt / tienneet** lẫn **tietänyt / tietäneet** (dạng *tiennyt* ngắn gọn và phổ biến hơn rất nhiều trong giao tiếp lẫn báo chí!). Tương tự: *taitaa → tainnut*.",
            "Cấu trúc hối tiếc cực hay cho thi YKI B2: ***Minun olisi pitänyt + A-infinitiivi*** (Đáng lẽ tôi phải...) và phủ định ***Minun ei olisi pitänyt + A-infinitiivi*** (Đáng lẽ tôi không nên...)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Olisin halunnut** tulla juhliin, mutta minulla oli kuumetta.", "Tôi đã rất muốn đến tiệc, nhưng tôi bị sốt.", "olisin + halunnut."),
            GrammarRichExample("Dễ", "Minun **olisi pitänyt** ottaa sateenvarjo mukaan!", "Đáng lẽ tôi nên mang theo ô mới phải!", "Cấu trúc hối tiếc kinh điển: Genetiivi + olisi pitänyt + inf."),
            GrammarRichExample("Trung bình", "Jos **olisit soittanut** aikaisemmin, **olisin ehtinyt** asemalle.", "Nếu bạn đã gọi sớm hơn thì tôi đã kịp ra ga rồi.", "Cả hai vế điều kiện quá khứ đều dùng Konditionaali perfekti."),
            GrammarRichExample("Trung bình", "**En olisi uskonut**, että koe oli niin helppo!", "Tôi đã chẳng bao giờ tin rằng bài thi lại dễ đến thế!", "Phủ định số ít: en olisi uskonut."),
            GrammarRichExample("Khó", "Ilman teidän apuanne **emme olisi selvinneet** muutosta yhdessä päivässä.", "Không có sự giúp đỡ của các bạn thì chúng tôi đã không thể xoay xở xong việc chuyển nhà trong một ngày.", "Phủ định số nhiều: emme olisi selvinneet."),
            GrammarRichExample("Khó", "Jos he **eivät olisi unohtaneet** passejaan kotiin, he **olisivat päässeet** lennolle ajoissa.", "Nếu họ không quên hộ chiếu ở nhà thì họ đã lên chuyến bay kịp giờ rồi.", "Số nhiều: eivät olisi unohtaneet / olisivat päässeet.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Jos olin tiennyt, olisin auttanut.", "Jos olisin tiennyt, olisin auttanut.", "Giả thiết trái thực tế quá khứ dùng Konditionaali perfekti (olisin + -nut) ở CẢ HAI VẾ!"),
            GrammarMistakeItem("Me emme olisimme menneet.", "Me emme olisi menneet.", "Trong câu phủ định Konditionaali, 'olisi' KHÔNG mang đuôi ngôi (-mme/-tte/-vat)!"),
            GrammarMistakeItem("Minun pitäisi opiskella eilen.", "Minun olisi pitänyt opiskella eilen.", "Hối tiếc chuyện đã qua ('đáng lẽ hôm qua phải...') phải dùng 'olisi pitänyt' + nguyên mẫu.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Konditionaali preesens (ostaisin) vs. Konditionaali perfekti (olisin ostanut)",
                differenceVi = "Preesens (*Jos minulla olisi rahaa, ostaisin sen*) nói về **hiện tại/tương lai** (vẫn có thể tưởng tượng ngay lúc này). Perfekti (*Jos minulla olisi ollut rahaa, olisin ostanut sen*) nói về **quá khứ đã khép lại** (cơ hội đã qua mất rồi).",
                exampleFi = "**Haluaisin** mennä sinne (bây giờ tôi muốn đi) ≠ **Olisin halunnut** mennä sinne (hồi đó tôi đã muốn đi nhưng không đi được).",
                exampleVi = "Rất hữu ích khi kể lại kỷ niệm và bày tỏ tiếc nuối trong phần Nói/Viết YKI B2."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, *olisi* rút gọn thành **ois** (*oisin, oisit, ois*), và phân từ rụng *-t* thành **-nu/-ny**: *Mä oisin halunnu tulla*, *Mun ois pitäny lähtee*, *Me ei ois ehditty*.",
        registerPairs = listOf(
            "Jos olisin tiennyt, olisin tullut." to "Jos mä oisin tienny, mä oisin tullu.",
            "Minun olisi pitänyt nukkua enemmän." to "Mun ois pitäny nukkuu enemmän.",
            "Emme olisi onnistuneet ilman sinua." to "Me ei ois onnistuttu ilman sua."
        ),
        memoryTipDetailedVi = "**Mẹo 'Công thức hối tiếc = OISIN + -NUT':** Chỉ cần nhớ 2 mẫu đắt giá nhất: **Jos olisin [làm], olisin [đạt]** và **Minun olisi pitänyt [làm]** (Đáng lẽ tôi đã phải...). Phủ định nhớ giữ cứng **olisi** (không thêm *-mme/-vat*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Dịch: 'Đáng lẽ tôi không nên ăn nhiều bánh thế!'", "Minun ei olisi pitänyt syödä niin paljon kakkua!", "Phủ định của 'olisi pitänyt' là 'ei olisi pitänyt' + nguyên mẫu."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Jos he ____ (lähteä) aikaisemmin, he ____ (ehtiä) junaan.'", "olisivat lähteneet / olisivat ehtineet", "Số nhiều he → olisivat + -neet ở cả hai vế."),
            GrammarSelfCheckItem("3. Chuyển sang phủ định: 'Me olisimme ostaneet sen asunnon.'", "Me emme olisi ostaneet sitä asuntoa.", "emme olisi + ostaneet; tân ngữ đổi sang Partitiivi 'sitä asuntoa'.")
        )
    ),

    "imperatiivi_yksikko" to GrammarFormulaDetail(
        formulaId = "imperatiivi_yksikko",
        meaningAndUsageVi = """
            **Imperatiivi số ít (Câu mệnh lệnh cho ngôi *sinä* — khẳng định & *älä* phủ định):** dùng để **ra lệnh, hướng dẫn, mời mọc, khuyên nhủ hoặc chúc** một người ngang hàng/thân thiết (ngôi *sinä*).

            **Khi nào dùng:**
            • Mời mọc, hướng dẫn thân thiện: ***Tule** sisään!* (Mời vào!), ***Istu** alas!* (Ngồi xuống đi!), ***Ota** kahvia!* (Lấy cà phê đi!).
            • Chỉ đường, công thức nấu ăn: ***Käänny** vasemmalle!* (Rẽ trái!), ***Lisää** suolaa!* (Thêm muối vào!).
            • Cảnh báo, cấm đoán: ***Älä unohda** avaimia!* (Đừng quên chìa khóa!), ***Älä huoli**!* (Đừng lo!).
            • Lưu ý lịch sự: Khi nói với người lạ hoặc muốn nhẹ nhàng hơn, thêm ***ole hyvä*** (làm ơn) hoặc đổi sang Konditionaali (***Voisitko** avata oven?*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Mệnh lệnh khẳng định = Dạng ngôi 'minä' ở Preesens BỎ CHỮ -N!",
                detailVi = "• **QUY TẮC SIÊU DỄ — ĐÚNG CHO CẢ 6 NHÓM ĐỘNG TỪ (không ngoại lệ ở K-P-T!):**\n  - Nhóm 1 (YẾU nếu K-P-T thuận): *puhun → **puhu!***, *luen → **lue!***, *otan → **ota!***, *annan → **anna!***, *lähden → **lähde!***, *käännyn → **käänny!***.\n  - Nhóm 2: *syön → **syö!***, *juon → **juo!***, *käyn → **käy!***, *teen → **tee!***, *näen → **näe!***.\n  - Nhóm 3 (MẠNH nếu K-P-T ngược): *tulen → **tule!***, *menen → **mene!***, *olen → **ole!***, *opiskelen → **opiskele!***, *kuuntelen → **kuuntele!***, *ajattelen → **ajattele!***.\n  - Nhóm 4 (MẠNH nếu K-P-T ngược): *avaan → **avaa!***, *tapaan → **tapaa!***, *herään → **herää!***, *siivoan → **siivoa!***.\n  - Nhóm 5 & 6: *valitsen → **valitse!***, *häiritsen → **häiritse!***, *lämpenen → **lämpene!***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Mệnh lệnh phủ định = ÄLÄ + CÙNG DẠNG ĐÓ!",
                detailVi = "• Chỉ cần đặt **älä** đứng trước dạng mệnh lệnh khẳng định!\n• *Älä **puhu**!*, *Älä **ota**!*, *Älä **mene**!*, *Älä **tee** sitä!*, *Älä **avaa** ovea!*, *Älä **unohda**!*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đừng quên quy tắc TÂN NGỮ trong câu mệnh lệnh!",
                detailVi = "• **Khẳng định (toàn phần số ít):** dùng **Nominatiivi KHÔNG có -n!** (*Avaa **ovi**!*, *Osta **uusi puhelin**!*, *Lue **tämä kirja**!*).\n• **Phủ định (*älä*):** BẮT BUỘC dùng **Partitiivi!** (*Älä avaa **ovea**!*, *Älä osta **uutta puhelinta**!*).\n• **Đại từ nhân xưng:** vẫn dùng dạng **-t** khi khẳng định (*Vie **minut** kotiin!*, *Auta **minua**!* [Part. vì auttaa là động từ Part.])."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Imperatiivi ngôi 'sinä' cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "minä (Preesens)", "Khẳng định (!)", "Phủ định (älä...)"),
                rows = listOf(
                    listOf("VT1", "ottaa / lukea", "otan / luen", "Ota! / Lue!", "Älä ota! / Älä lue!"),
                    listOf("VT1", "antaa / lähteä", "annan / lähden", "Anna! / Lähde!", "Älä anna! / Älä lähde!"),
                    listOf("VT2", "syödä / tehdä", "syön / teen", "Syö! / Tee!", "Älä syö! / Älä tee!"),
                    listOf("VT3", "tulla / olla", "tulen / olen", "Tule! / Ole!", "Älä tule! / Älä ole!"),
                    listOf("VT3", "kuunnella", "kuuntelen", "Kuuntele!", "Älä kuuntele!"),
                    listOf("VT4", "avata / herätä", "avaan / herään", "Avaa! / Herää!", "Älä avaa! / Älä herää!"),
                    listOf("VT5", "valita", "valitsen", "Valitse!", "Älä valitse!"),
                    listOf("VT6", "vaieta (im lặng)", "vaikenen", "Vaikene!", "Älä vaikene!")
                ),
                footnoteVi = "Cụm lịch sự kinh điển: Ole hyvä! (Làm ơn / Xin mời / Không có chi!)."
            )
        ),
        exceptionsVi = listOf(
            "**KHÔNG có ngoại lệ nào** cho quy tắc 'lấy *minä* bỏ *-n*' ở Imperatiivi số ít! Ngay cả *olla → olen → **ole***, *tehdä → teen → **tee***, *nähdä → näen → **näe***, *juosta → juoksen → **juokse*** đều tuân theo 100%!",
            "Chú ý về **tân ngữ số ít**: chỉ mệnh lệnh ngôi 1/2 (*Osta auto!*, *Ostakaa auto!*, *Ostetaan auto!*) bỏ *-n*. Mệnh lệnh phủ định (*Älä osta autoa!*) dùng Partitiivi."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tule** sisään ja **istu** alas, **ole** hyvä!", "Mời vào và mời ngồi xuống nhé!", "tulen → tule; istun → istu; olen → ole."),
            GrammarRichExample("Dễ", "**Älä unohda** sateenvarjoa, ulkona sataa!", "Đừng quên ô đấy, ngoài trời đang mưa!", "unohdan → älä unohda; phủ định + Partitiivi."),
            GrammarRichExample("Trung bình", "**Avaa** ikkuna, mutta **älä avaa** ovea!", "Hãy mở cửa sổ đi, nhưng đừng mở cửa chính!", "Đối chiếu tân ngữ: khẳng định 'ikkuna' (Nom.) vs. phủ định 'ovea' (Part.)."),
            GrammarRichExample("Trung bình", "**Käänny** oikealle, **kävele** suoraan ja **katso** karttaa.", "Rẽ phải, đi thẳng rồi nhìn bản đồ.", "käännyn → käänny; kävelen → kävele; katson → katso."),
            GrammarRichExample("Khó", "**Kuuntele** tarkasti, **kirjoita** tärkeimmät sanat muistiin ja **valitse** oikea vastaus.", "Hãy lắng nghe cẩn thận, ghi lại các từ quan trọng nhất và chọn đáp án đúng.", "VT3 kuuntele, VT1 kirjoita, VT5 valitse; tân ngữ Nom. 'oikea vastaus'."),
            GrammarRichExample("Khó", "**Älä ole** huolissasi — **tee** parhaasi ja **nuku** hyvin ennen koetta!", "Đừng lo lắng — hãy làm hết sức mình và ngủ ngon trước kỳ thi nhé!", "älä ole; teen → tee; nukun → nuku (kk→k!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Otta kahvia! / Lukee tämä kirja!", "Ota kahvia! / Lue tämä kirja!", "Phải lấy dạng ngôi 'minä' bỏ -n (otan → ota, luen → lue), KHÔNG dùng nguyên mẫu hay ngôi 'hän'!"),
            GrammarMistakeItem("Sulje oven! / Osta uuden auton!", "Sulje ovi! / Osta uusi auto!", "Trong câu mệnh lệnh khẳng định, tân ngữ toàn phần số ít KHÔNG có đuôi -n (dùng Nominatiivi)."),
            GrammarMistakeItem("Ei mene sinne! / Älä menet!", "Älä mene sinne!", "Mệnh lệnh phủ định dùng 'älä' (KHÔNG dùng 'ei') và động từ KHÔNG có đuôi -t!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Mệnh lệnh ngôi sinä (Tule!) vs. Mệnh lệnh số nhiều / lịch sự Te (Tulkaa!)",
                differenceVi = "Ngôi *sinä* dùng cho 1 người thân quen (thân *minä* bỏ *-n*: *tule, ota, avaa*). Ngôi *te* dùng cho từ 2 người trở lên hoặc xưng hô kính trọng với 1 người lớn tuổi/lạ (đuôi *-kaa/-kää*: *tulkaa, ottakaa, avatkaa*).",
                exampleFi = "**Ole** hyvä! (1 người thân) ≠ **Olkaa** hyvä! (nhiều người hoặc lịch sự với 1 người).",
                exampleVi = "Trong nhà hàng/cửa hàng, nhân viên hay nói 'Olkaa hyvä!' (hoặc thân mật 'Ole hyvä!')."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, các động từ hay dùng rút ngắn ở mệnh lệnh: **tule → tuu!**, **mene → mee!**, **pane → paa!**, **ole → oo!**, **katso → kato!**, **odota → oota!**, **älä → elä / älä** (*Älä oo tollanen!*).",
        registerPairs = listOf(
            "Tule tänne ja katso tätä!" to "Tuu tänne ja kato tätä!",
            "Älä ole myöhässä!" to "Älä oo myöhäs!",
            "Odota hetki!" to "Oota hetki!"
        ),
        memoryTipDetailedVi = "**Mẹo '1 giây tạo mệnh lệnh sinä':** Chia ngôi **minä** rồi **xóa chữ -n** (*otan → ota, luen → lue, teen → tee, avaan → avaa*). Phủ định chỉ việc thêm **älä** phía trước! Và nhớ: **Khẳng định = bỏ -n tân ngữ** (*Avaa ovi!*), **Phủ định = Partitiivi** (*Älä avaa ovea!*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo mệnh lệnh khẳng định và phủ định ngôi 'sinä' cho: nukkua (ngủ), avata (mở), tehdä (làm).", "Nuku! / Älä nuku! — Avaa! / Älä avaa! — Tee! / Älä tee!", "Lấy dạng minä bỏ -n: nukun→nuku, avaan→avaa, teen→tee."),
            GrammarSelfCheckItem("2. Sửa lỗi câu: 'Osta tämän kirjan ja älä osta lehti!'", "Osta tämä kirja ja älä osta lehteä!", "Khẳng định mệnh lệnh dùng Nom. (tämä kirja); phủ định 'älä' dùng Partitiivi (lehteä)."),
            GrammarSelfCheckItem("3. Dịch: 'Đừng lo (huolehtia), hãy nghỉ ngơi (levätä) đi!'", "Älä huolehdi, lepää!", "huolehdin → älä huolehdi (ht→hd); lepään → lepää (VT4 K-P-T ngược p).")
        )
    )
)
