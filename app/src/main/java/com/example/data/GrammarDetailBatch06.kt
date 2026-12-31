package com.example.data

/**
 * Rich grammar formula details — Batch 06 (Formulas #41–#44, #46–#48):
 * Imperatiivi monikko & Te, Passiivi (present/past, negative, perfect/conditional),
 * Nesessiivirakenne täytyy, MA-infinitiivi, Olla + -massa/-mässä.
 * (Formula #45 'potentiaali' lives in GrammarDetailSample45.kt.)
 */
val grammarDetailBatch06: Map<String, GrammarFormulaDetail> = mapOf(
    "imperatiivi_monikko_teitittely" to GrammarFormulaDetail(
        formulaId = "imperatiivi_monikko_teitittely",
        meaningAndUsageVi = """
            **Imperatiivi số nhiều & lịch sự Te (*-kaa/-kää* · *älkää + -ko/-kö*):** dùng để **ra lệnh, mời mọc, hướng dẫn nhiều người (từ 2 người trở lên)** HOẶC **xưng hô kính trọng (Teitittely) với một người lớn tuổi, khách hàng, cấp trên**.

            **Khi nào dùng:**
            • Giáo viên nói với cả lớp, hướng dẫn trên biển báo/bài thi: ***Lukekaa** teksti ja **vastatkaa** kysymyksiin!* (Hãy đọc văn bản và trả lời các câu hỏi!).
            • Nhân viên phục vụ mời khách: ***Olkaa** hyvä!* (Xin mời / Không có gì!), ***Istukaa**, olkaa hyvä!* (Mời quý khách ngồi!).
            • Cấm đoán / cảnh báo cho nhiều người: ***Älkää unohtako** lippuja!* (Đừng quên vé nhé!), ***Älkää pysäköikö** tähän!* (Cấm đỗ xe ở đây!).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Cắt đuôi nguyên mẫu (giống hệt thân NUT-partisiippi — KHÔNG đổi bậc K-P-T!)",
                detailVi = "• **Nhóm 1:** bỏ *-a/-ä* cuối (giữ THÂN MẠNH!) → *puhua → puhu-*, *lukea → luke-*, *ottaa → otta-*, *antaa → anta-*.\n• **Nhóm 2:** bỏ *-da/-dä* → *syödä → syö-*, *juoda → juo-*, *tehdä → teh-*, *nähdä → näh-*.\n• **Nhóm 3:** bỏ 2 chữ cuối (*-la/-lä/-na/-nä/-ra/-rä/-ta/-tä*, giữ bậc YẾU nguyên mẫu!) → *tulla → tul-*, *mennä → men-*, *olla → ol-*, *opiskella → opiskel-*, *ajatella → ajatel-*, *nousta → nous-*, *pestä → pes-*.\n• **Nhóm 4, 5, 6:** bỏ *-a/-ä* cuối (giữ chữ **-t-** và bậc YẾU nguyên mẫu!) → *haluta → halut-*, *tavata → tavat-*, *avata → avat-*, *tykätä → tykät-*, *valita → valit-*, *lämmetä → lämmet-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Khẳng định: gắn -kaa / -kää (theo hòa âm nguyên âm)",
                detailVi = "• *puhukaa, lukekaa, ottakaa, antakaa*\n• *syökää, juokaa, tehkää, nähkää*\n• *tulkaa, menkää, olkaa, opiskelkaa, ajatelkaa, nouskaa, peskää*\n• *halutkaa, tavatkaa, avatkaa, tykätkää, valitkaa, lämmetkää*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Phủ định: ÄLKÄÄ + cùng thân đó + -ko / -kö",
                detailVi = "• *Älkää puhuko!*, *Älkää lukeko!*, *Älkää ottako!*\n• *Älkää syökö!*, *Älkää tehkö!*, *Älkää nähkö!*\n• *Älkää tulko!*, *Älkää menkö!*, *Älkää olko!*, *Älkää nousko!*\n• *Älkää tavatko!*, *Älkää avatko!*, *Älkää valitko!*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Imperatiivi ngôi 'te' cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Khẳng định (-kaa/-kää)", "Phủ định (älkää + -ko/-kö)"),
                rows = listOf(
                    listOf("VT1", "lukea / ottaa", "Lukekaa! / Ottakaa!", "Älkää lukeko! / Älkää ottako!"),
                    listOf("VT2", "syödä / tehdä", "Syökää! / Tehkää!", "Älkää syökö! / Älkää tehkö!"),
                    listOf("VT3", "tulla / olla / nousta", "Tulkaa! / Olkaa! / Nouskaa!", "Älkää tulko! / Älkää olko! / Älkää nousko!"),
                    listOf("VT3", "ajatella / kuunnella", "Ajatelkaa! / Kuunnelkaa!", "Älkää ajatelko! / Älkää kuunnelko!"),
                    listOf("VT4", "avata / tavata / tykätä", "Avatkaa! / Tavatkaa! / Tykätkää!", "Älkää avatko! / Älkää tavatko! / Älkää tykätkö!"),
                    listOf("VT5", "valita / häiritä", "Valitkaa! / Häiritkää!", "Älkää valitko! / Älkää häiritkö!"),
                    listOf("VT6", "lämmetä / paeta", "Lämmetkää! / Paetkaa!", "Älkää lämmetkö! / Älkää paetko!")
                ),
                footnoteVi = "Mẹo nhanh: Đề nghị 'Chúng ta hãy cùng...' (ngôi me): văn nói & văn hiện đại dùng bị động hiện tại (Mennään! Syödään! Älä/Ei mennä!); văn siêu trang trọng mới dùng -kaamme/-käämme (Menkäämme!)."
            )
        ),
        exceptionsVi = listOf(
            "**Tân ngữ toàn phần số ít** trong mệnh lệnh khẳng định ngôi *te* cũng dùng **Nominatiivi KHÔNG có -n**: *Avatkaa **kirja**!*, *Lukekaa **tämä artikkeli**!*. Còn khi phủ định (*Älkää...*) bắt buộc dùng **Partitiivi**: *Älkää avatko **kirjaa**!*",
            "Với **xưng hô lịch sự Te cho 1 người**, tính từ/danh từ bổ ngữ đi sau *Olkaa* để **số ít**: ***Olkaa** hyvä!* / ***Olkaa** varovainen!* (Hãy cẩn thận nhé, thưa ông/bà!). Khi nói với **nhiều người** thì bổ ngữ để **số nhiều**: ***Olkaa** hyvät!* / ***Olkaa** varovaisia!*"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tulkaa** sisään ja **istukaa**, **olkaa** hyvä!", "Mời mọi người vào và mời ngồi nhé!", "tulkaa, istukaa, olkaa (nhóm 3 & 1)."),
            GrammarRichExample("Dễ", "**Avatkaa** kirja sivulta kymmenen ja **kuunnelkaa** nauhoite.", "Hãy mở sách trang 10 và lắng nghe đoạn ghi âm.", "VT4 avatkaa (giữ t); VT3 kuunnelkaa; tân ngữ Nom. 'kirja', 'nauhoite'."),
            GrammarRichExample("Trung bình", "**Älkää unohtako** passia kotiin ja **älkää tulko** myöhässä!", "Đừng quên hộ chiếu ở nhà và đừng đến muộn nhé!", "älkää + -ko/-kö; tân ngữ Part. 'passia'."),
            GrammarRichExample("Trung bình", "**Tehkää** harjoitus loppuun ja **tarkistakaa** vastaukset parin kanssa.", "Hãy làm hết bài tập và kiểm tra đáp án cùng bạn cặp.", "tehdä → tehkää; tarkistaa → tarkistakaa."),
            GrammarRichExample("Khó", "**Älkää häiritkö** muita matkustajia ja **pitäkää** puhelimet äänettömällä.", "Xin đừng làm phiền hành khách khác và hãy để điện thoại ở chế độ im lặng.", "VT5 häiritä → älkää häiritkö; VT1 pitää → pitäkää (giữ t mạnh!)."),
            GrammarRichExample("Khó", "**Olkaa** rohkeita, **vastatkaa** kaikkiin kysymyksiin ja **älkää pelätkö** virheitä!", "Hãy mạnh dạn lên, trả lời mọi câu hỏi và đừng sợ mắc lỗi!", "VT4 vastata → vastatkaa, pelätä → älkää pelätkö (giữ l yếu!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Älkää menkää! / Älkää puhukaa!", "Älkää menkö! / Älkää puhuko!", "Sau 'älkää' PHẢI dùng đuôi -ko/-kö (KHÔNG dùng -kaa/-kää!)."),
            GrammarMistakeItem("Tapaakaa hänet! / Luettekaa teksti!", "Tavatkaa hänet! / Lukekaa teksti!", "VT4 lấy nguyên mẫu bỏ -a (tavata → tavatkaa, giữ v yếu + t!); VT1 lấy nguyên mẫu bỏ -a (lukea → lukekaa)."),
            GrammarMistakeItem("Älkää avatko kirja!", "Älkää avatko kirjaa!", "Mệnh lệnh phủ định bắt buộc tân ngữ ở Partitiivi (kirjaa).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Älä + thân minä (số ít) vs. Älkää + thân nguyên mẫu + -ko/-kö (số nhiều)",
                differenceVi = "Phủ định số ít lấy thân yếu VT1 / thân mạnh VT4 (*Älä lue! Älä avaa!*), còn phủ định số nhiều lấy thân nguyên mẫu + *-ko/-kö* (*Älkää lukeko! Älkää avatko!*).",
                exampleFi = "**Älä ota** sitä! (1 bạn) ≠ **Älkää ottako** sitä! (các bạn / quý khách).",
                exampleVi = "Chú ý K-P-T đảo chiều giữa số ít (ota) và số nhiều (ottako)!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, *-kaa/-kää* thường giữ nguyên rất rõ (*Tulkaa tänne! Ottakaa kakkua! Älkää menkö!*), chỉ có đại từ/từ đi kèm rút gọn (*Ottakaa täst!*). Ngoài ra, ở Phần Lan văn hóa xưng hô rất bình đẳng nên hầu như chỉ dùng *Teitittely* với người cao tuổi hoặc trong dịch vụ trang trọng.",
        registerPairs = listOf(
            "Tulkaa tänne, olkaa hyvä." to "Tulkaa tänne!",
            "Älkää unohtako avaimia!" to "Älkää unohtako avaimii!",
            "Katsokaa tätä kuvaa." to "Kattokaa tätä kuvaa."
        ),
        memoryTipDetailedVi = "**Mẹo 'Cặp đôi hoàn hảo -KAA ↔ ÄLKÄÄ -KO':** Khẳng định lấy nguyên mẫu cắt đuôi + **-kaa/-kää** (*lukekaa, tulkaa, tavatkaa*). Phủ định đổi sang **älkää ... -ko/-kö** (*älkää lukeko, älkää tulko, älkää tavatko*). Nhớ: **KHÔNG bao giờ đổi bậc K-P-T so với nguyên mẫu!**",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo mệnh lệnh số nhiều khẳng định & phủ định cho: lukea, tulla, vastata.", "Lukekaa / Älkää lukeko — Tulkaa / Älkää tulko — Vastatkaa / Älkää vastatko", "VT1 bỏ -a, VT3 bỏ -la, VT4 bỏ -a (giữ t)."),
            GrammarSelfCheckItem("2. Sửa lỗi câu: 'Älkää tehkää liikaa työtä!'", "Älkää tehkö liikaa työtä!", "Sau 'älkää' dùng đuôi -ko/-kö (tehkö), không dùng -kää."),
            GrammarSelfCheckItem("3. Dịch trang trọng (1 vị khách): 'Xin mời ngồi (istua) và đừng vội (kiirehtiä)!'", "Istukaa, olkaa hyvä, ja älkää kiirehtikö!", "istua → istukaa; kiirehtiä → älkää kiirehtikö (giữ ht mạnh!).")
        )
    ),

    "passiivi" to GrammarFormulaDetail(
        formulaId = "passiivi",
        meaningAndUsageVi = """
            **Thể bị động hiện tại & quá khứ (*Passiivi preesens & imperfekti*):** Trong tiếng Phần Lan, bị động thực chất là **"thể vô nhân xưng (người ta làm...)"** — luôn ngầm hiểu **chủ thể là CON NGƯỜI** (không rõ là ai hoặc không cần nêu tên), nên **KHÔNG có cụm "by someone"** như tiếng Anh!

            **Khi nào dùng:**
            • Khi nói "người ta làm gì / ở đây làm gì": *Suomessa **puhutaan** suomea ja ruotsia* (Ở Phần Lan người ta nói tiếng Phần và tiếng Thụy Điển), *Talo **rakennettiin** vuonna 1990* (Ngôi nhà được xây năm 1990).
            • **Đề nghị cùng làm gì ("Chúng ta hãy..."):** ***Mennään** kahville!* (Đi uống cà phê thôi!), ***Syödään** ensin!* (Ăn trước đi!).
            • **Trong puhekieli (khẩu ngữ):** thay thế hoàn toàn dạng chia ngôi **me**! (*Me **ostetaan** auto* = *Me ostamme auton*; *Me **mentiin** eilen leffaan* = *Me menimme eilen elokuviin*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Bị động HIỆN TẠI (Preesens passiivi) cho cả 6 nhóm động từ",
                detailVi = "• **Nhóm 1:** lấy thân ngôi **minä** (YẾU nếu K-P-T thuận!) + **-taan / -tään**.\n  - **QUY TẮC VÀNG VT1:** nếu thân kết thúc bằng **-a / -ä**, ĐỔI **-a/-ä → -e-** trước *-taan/-tään*!\n  - *puhun → **puhutaan***, *asun → **asutaan***, *luen → **luetaan***, *otan → **otetaan*** (-a→-e-!), *annan → **annetaan*** (-a→-e-!), *kirjoitan → **kirjoitetaan***, *tiedän → **tiedetään*** (-ä→-e-!), *lähden → **lähdetään***.\n• **Nhóm 2:** nguyên mẫu + **-an / -än** (tức bỏ *-da/-dä* + **-daan/-dään**): *syödään, juodaan, viedään, saadaan, käydään, tehdään, nähdään*.\n• **Nhóm 3:** nguyên mẫu (giữ bậc YẾU!) + đồng hóa phụ âm cuối + **-aan / -ään**:\n  - *-llaan/-llään*: *tullaan, ollaan, opiskellaan, ajatellaan*\n  - *-nnaan/-nnään*: *mennään, pannaan*\n  - *-rraan/-rrään*: *purraan, surraan*\n  - *-staan/-stään*: *noustaan, pestään, juostaan*\n• **Nhóm 4, 5, 6:** nguyên mẫu (giữ bậc YẾU!) + **-an / -än** (CHỈ 1 chữ **t**!): *haluta → **halutaan***, *tavata → **tavataan***, *pelata → **pelataan***, *tykätä → **tykätään***, *tarvita → **tarvitaan***, *valita → **valitaan***, *vanheta → **vanhetaan***, *lämmetä → **lämmetään***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Bị động QUÁ KHỨ (Imperfekti passiivi): Nhóm 1, 4, 5, 6 dùng -TTIIN; Nhóm 2, 3 dùng -TIIN!",
                detailVi = "• **Nhóm 1 (-ttiin, thân YẾU, -a/-ä → -e-):** *puhuttiin, asuttiin, luettiin, otettiin, annettiin, kirjoitettiin, tiedettiin, lähdettiin*.\n• **Nhóm 2 (-tiin, 1 chữ t):** *syötiin, juotiin, vietiin, saatiin, käytiin, tehtiin, nähtiin*.\n• **Nhóm 3 (-tiin, 1 chữ t sau l/n/r/s):** *tultiin, oltiin, opiskeltiin, ajateltiin, mentiin, purtiin, noustiin, pestiin, juostiin*.\n• **Nhóm 4, 5, 6 (-ttiin, 2 chữ t, thân YẾU):** *haluttiin, tavattiin, pelattiin, tykättiin, tarvittiin, valittiin, vanhettiin, lämmettiin*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Tân ngữ trong câu bị động khẳng định số ít KHÔNG có -n!",
                detailVi = "• *Kirja **luetaan**.* / *Ostetaan **uusi auto**.* / *Talo **maalattiin**.* (Nominatiivi số ít!).\n• Nhưng đại từ nhân xưng VẪN dùng **-t**: ***Hänet** valittiin presidentiksi* (Ông ấy được bầu làm tổng thống)!"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng bị động Hiện tại & Quá khứ cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Bị động Hiện tại", "Bị động Quá khứ"),
                rows = listOf(
                    listOf("VT1 (không -a/-ä)", "puhua / lukea", "puhutaan / luetaan", "puhuttiin / luettiin"),
                    listOf("VT1 (-a/-ä → -e-)", "ottaa / antaa / tietää", "otetaan / annetaan / tiedetään", "otettiin / annettiin / tiedettiin"),
                    listOf("VT2 (-daan / -tiin)", "syödä / tehdä / nähdä", "syödään / tehdään / nähdään", "syötiin / tehtiin / nähtiin"),
                    listOf("VT3 (-ll/-nn/-rr/-st)", "tulla / mennä / purra / pestä", "tullaan / mennään / purraan / pestään", "tultiin / mentiin / purtiin / pestiin"),
                    listOf("VT4 (1 t → 2 tt)", "haluta / tavata / tykätä", "halutaan / tavataan / tykätään", "haluttiin / tavattiin / tykättiin"),
                    listOf("VT5 (1 t → 2 tt)", "tarvita / valita", "tarvitaan / valitaan", "tarvittiin / valittiin"),
                    listOf("VT6 (1 t → 2 tt)", "vanheta / lämmetä", "vanhetaan / lämmetään", "vanhettiin / lämmettiin")
                ),
                footnoteVi = "Mẹo kiểm tra chữ t: VT1/4/5/6 luôn chuyển từ 1 chữ t (hiện tại -taan) → 2 chữ t (quá khứ -ttiin)!"
            )
        ),
        exceptionsVi = listOf(
            "Một vài động từ nhóm 1 có *-e-* gốc cũng không thay đổi gì đặc biệt (*lähden → lähdetään*, *luen → luetaan*), nhưng chú ý **tuntea → tunnetaan / tunnettiin** (nt→nn) và **nähdä → nähdään / nähtiin**, **tehdä → tehdään / tehtiin**.",
            "Vì bị động Phần Lan chỉ có 1 dạng duy nhất (không chia theo 6 ngôi), nên rất dễ học và cực kỳ hữu ích khi viết báo cáo, tin tức và giao tiếp hàng ngày!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Suomessa **juodaan** paljon kahvia ja **käydään** saunassa.", "Ở Phần Lan người ta uống rất nhiều cà phê và đi xông hơi.", "VT2: juodaan, käydään."),
            GrammarRichExample("Dễ", "**Mennään** yhdessä lounaalle ja **nähdään** taas huomenna!", "Chúng ta cùng đi ăn trưa nhé và hẹn gặp lại ngày mai!", "Bị động dùng để đề nghị 'Hãy cùng...'."),
            GrammarRichExample("Trung bình", "Tässä koulussa **opiskellaan** suomea ja **kirjoitetaan** paljon tekstejä.", "Ở trường này người ta học tiếng Phần Lan và viết nhiều bài văn.", "VT3 opiskellaan; VT1 kirjoittaa → kirjoitetaan (tt→t, -a→-e-)."),
            GrammarRichExample("Trung bình", "Tämä talo **rakennettiin** vuonna 1985 ja se **maalattiin** viime kesänä.", "Ngôi nhà này được xây vào năm 1985 và được sơn lại mùa hè năm ngoái.", "rakentaa (nt→nn, -a→-e-) → rakennettiin; maalata (VT4) → maalattiin."),
            GrammarRichExample("Khó", "Kokouksessa **päätettiin** uusi aikataulu ja **valittiin** tiimille vetäjä.", "Trong cuộc họp lịch trình mới đã được quyết định và người dẫn dắt nhóm đã được bầu chọn.", "päättää → päätettiin; valita → valittiin; tân ngữ Nom. 'uusi aikataulu'."),
            GrammarRichExample("Khó", "Kun ikkunat **pestiin** ja huone **siivottiin**, **kutsuttiin** vieraat sisään ja **hänet** **esiteltiin** kaikille.", "Khi các cửa sổ được lau và căn phòng được dọn sạch, khách được mời vào và anh ấy được giới thiệu với mọi người.", "pestä → pestiin; siivota → siivottiin; kutsua → kutsuttiin; đại từ 'hänet' (-t!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Suomessa puhuutaan / ottataan kahvia.", "Suomessa puhutaan / otetaan kahvia.", "Hiện tại bị động VT1 chỉ có 1 chữ t, hạ K-P-T thuận (ott→ot), và đổi -a/-ä → -e- (otetaan)!"),
            GrammarMistakeItem("Eilen me menttiin / syöttiin pizzaa.", "Eilen mentiin / syötiin pizzaa.", "Nhóm 2 và 3 ở quá khứ bị động chỉ có 1 chữ t (-tiin): syötiin, tehtiin, tultiin, mentiin, pestiin!"),
            GrammarMistakeItem("Tämä kirja kirjoitettiin Minna Canthilta.", "Tämän kirjan kirjoitti Minna Canth.", "Bị động tiếng Phần Lan KHÔNG có tác nhân 'by someone' — nếu muốn nêu rõ tác giả, hãy viết câu CHỦ ĐỘNG!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Kirjakieli (Me menemme) vs. Puhekieli (Me mennään)",
                differenceVi = "Trong văn viết chuẩn, ngôi *me* chia *-mme* (*Me menemme, Me ostimme*). Trong văn nói tự nhiên trên khắp Phần Lan, hầu như ai cũng dùng *me* + bị động (*Me mennään, Me ostettiin*).",
                exampleFi = "**Me menemme** kotiin (kirjakieli) ↔ **Me mennään** kotiin (puhekieli).",
                exampleVi = "Trong bài thi VIẾT YKI phải dùng 'Me menemme'; trong phần NÓI dùng 'Me mennään' rất tự nhiên!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, bị động hiện tại & quá khứ gần như giống hệt **kirjakieli** (*puhutaan, otetaan, mentiin, tehtiin*) và được dùng làm dạng mặc định cho ngôi **me** (*me mennään, me syödään, me käytiin, me tavattiin*)!",
        registerPairs = listOf(
            "Me menemme huomenna uimaan." to "Me mennään huomenna uimaan.",
            "Me ostimme uuden sohvan." to "Me ostettiin uus sohva.",
            "Me tapasimme eilen keskustassa." to "Me tavattiin eilen keskustas."
        ),
        memoryTipDetailedVi = "**Mẹo '1T hiện tại → 2TT quá khứ (nhóm 1, 4, 5, 6); nhóm 2–3 luôn 1T':**\n• VT1 nhớ đổi **-a/-ä → -e-** (*otetaan/otettiin, annetaan/annettiin*).\n• VT3 nhớ 4 đồng hóa **ll / nn / rr / st** (*tullaan, mennään, purraan, pestään*).\n• VT2 & VT3 quá khứ chỉ **1 chữ t** (*tehtiin, mentiin, noustiin*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia bị động Hiện tại & Quá khứ cho: antaa, tehdä, nousta.", "annetaan / annettiin — tehdään / tehtiin — noustaan / noustiin", "antaa (nt→nn, a→e, 1t→2tt); tehdä (-dään/-tiin); nousta (-staan/-stiin)."),
            GrammarSelfCheckItem("2. Chia bị động Hiện tại & Quá khứ cho: tavata, tarvita, purra.", "tavataan / tavattiin — tarvitaan / tarvittiin — purraan / purtiin", "VT4 & VT5: 1t → 2tt; VT3 purra: -rraan → -rtiin."),
            GrammarSelfCheckItem("3. Sửa lỗi câu: 'Tämä kakku leivottiin äidiltä.'", "Äiti leipoi tämän kakun.", "Bị động tiếng Phần Lan không gắn tác nhân con người ('by'); muốn nêu mẹ làm thì viết câu chủ động.")
        ),
        correctedRulePattern = "Hiện tại: VT1 thân yếu (-a/-ä→-e-) + -taan/-tään; VT2 -daan/-dään; VT3 -llaan/-nnaan/-rraan/-staan; VT4–6 -taan/-tään. Quá khứ: VT1/4/5/6 -ttiin; VT2/3 -tiin."
    ),

    "passiivi_kielteinen" to GrammarFormulaDetail(
        formulaId = "passiivi_kielteinen",
        meaningAndUsageVi = """
            **Bị động phủ định (Hiện tại & Quá khứ — *ei + bỏ -an/-än* · *ei + -ttu/-tty / -tu/-ty*):** diễn tả điều **"người ta không làm / đã không được làm"** và trong khẩu ngữ là dạng phủ định cho ngôi **me** (*Me ei mennä*, *Me ei menty*).

            **Khi nào dùng:**
            • Nội quy, biển báo cấm hoặc thông báo chung: *Täällä **ei polteta*** (Ở đây không hút thuốc), *Sitä **ei myydä** enää* (Cái đó không còn được bán nữa).
            • Kể chuyện bị động trong quá khứ: *Kirjaa **ei luettu*** (Cuốn sách đã không được đọc), *Virhettä **ei huomattu*** (Lỗi đã không được phát hiện).
            • Đề nghị phủ định ("Chúng ta đừng..."): ***Ei mennä** vielä!* (Đừng đi vội!).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Bị động phủ định HIỆN TẠI: đặt 'ei' + BỎ -AN / -ÄN ở cuối bị động khẳng định!",
                detailVi = "• **QUY TẮC 100% KHÔNG NGOẠI LỆ:** Cứ lấy bị động hiện tại rồi cắt bỏ đúng 2 chữ cuối **-an / -än**!\n  - *puhutaan → **ei puhuta***, *otetaan → **ei oteta***, *annetaan → **ei anneta***, *tiedetään → **ei tiedetä***\n  - *syödään → **ei syödä***, *tehdään → **ei tehdä***, *nähdään → **ei nähdä***\n  - *tullaan → **ei tulla***, *mennään → **ei mennä***, *purraan → **ei purra***, *noustaan → **ei nousta***, *pestään → **ei pestä***\n  - *halutaan → **ei haluta***, *tavataan → **ei tavata***, *tarvitaan → **ei tarvita***, *lämmetään → **ei lämmetä***\n  - *(Thú vị: ở VT2, 3, 4, 5, 6, dạng bị động phủ định hiện tại trông GIỐNG HỆT nguyên mẫu!)*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Bị động phủ định QUÁ KHỨ: đặt 'ei' + đổi -TIIN thành -TU / -TY!",
                detailVi = "• **QUY TẮC 100% KHÔNG NGOẠI LỆ:** Lấy bị động quá khứ rồi đổi **-tiin → -tu / -ty** (theo hòa âm nguyên âm — tạo ra TU-partisiippi!):\n  - VT1: *puhuttiin → **ei puhuttu***, *otettiin → **ei otettu***, *annettiin → **ei annettu***, *tiedettiin → **ei tiedetty***\n  - VT2: *syötiin → **ei syöty***, *tehtiin → **ei tehty***, *nähtiin → **ei nähty***\n  - VT3: *tultiin → **ei tultu***, *mentiin → **ei menty***, *opiskeltiin → **ei opiskeltu***, *noustiin → **ei noustu***, *pestiin → **ei pesty***\n  - VT4–6: *haluttiin → **ei haluttu***, *tavattiin → **ei tavattu***, *tykättiin → **ei tykätty***, *tarvittiin → **ei tarvittu***, *lämmettiin → **ei lämmetty***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Luôn đổi tân ngữ sang Partitiivi!",
                detailVi = "• *Kirja luettiin* → ***Kirjaa** ei luettu.*\n• *Uusi auto ostettiin* → ***Uutta autoa** ei ostettu.*\n• *Hänet kutsuttiin* → ***Häntä** ei kutsuttu.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Bị động Phủ định Hiện tại & Quá khứ (6 nhóm động từ)",
                headers = listOf("Nhóm", "Hiện tại KĐ → PĐ", "Quá khứ KĐ → PĐ"),
                rows = listOf(
                    listOf("VT1", "otetaan → ei oteta", "otettiin → ei otettu"),
                    listOf("VT1", "tiedetään → ei tiedetä", "tiedettiin → ei tiedetty"),
                    listOf("VT2", "tehdään → ei tehdä", "tehtiin → ei tehty"),
                    listOf("VT3", "mennään → ei mennä", "mentiin → ei menty"),
                    listOf("VT3", "pestään → ei pestä", "pestiin → ei pesty"),
                    listOf("VT4", "tavataan → ei tavata", "tavattiin → ei tavattu"),
                    listOf("VT5", "tarvitaan → ei tarvita", "tarvittiin → ei tarvittu"),
                    listOf("VT6", "lämmetään → ei lämmetä", "lämmettiin → ei lämmetty")
                ),
                footnoteVi = "Chú ý: 'ei' luôn cố định ở ngôi 3 số ít — không bao giờ chia 'eivät' cho bị động!"
            )
        ),
        exceptionsVi = listOf(
            "**Không có ngoại lệ hình thái nào!** Chỉ cần nhớ nguyên tắc hòa âm ở quá khứ: có a/o/u → **-tu/-ttu** (*puhuttu, tultu, tavattu*); chỉ có ä/ö/y/e/i → **-ty/-tty** (*tehty, menty, pesty, tiedetty, lämmetty*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tässä rakennuksessa **ei polteta**.", "Trong tòa nhà này không được hút thuốc.", "polttaa → poltetaan → ei polteta."),
            GrammarRichExample("Dễ", "**Ei mennä** vielä kotiin, jäädään hetkeksi!", "Đừng về nhà vội, ở lại thêm chút đi!", "Đề nghị phủ định: ei mennä."),
            GrammarRichExample("Trung bình", "Sitä vastausta **ei tiedetä** vielä, eikä siitä **puhuta** uutisissa.", "Câu trả lời đó vẫn chưa được biết, và người ta cũng không nói về nó trên tin tức.", "tiedetään → ei tiedetä; puhutaan → ei puhuta."),
            GrammarRichExample("Trung bình", "Kokousta **ei peruttu**, mutta uutta päätöstä **ei tehty**.", "Cuộc họp đã không bị hủy, nhưng quyết định mới cũng không được đưa ra.", "perua → ei peruttu; tehdä → ei tehty; tân ngữ đều ở Partitiivi!"),
            GrammarRichExample("Khó", "Häntä **ei kutsuttu** haastatteluun, koska hakemusta **ei lähetetty** ajoissa.", "Anh ấy đã không được mời phỏng vấn vì đơn đăng ký đã không được gửi đúng hạn.", "hän → häntä (Part.); kutsua → ei kutsuttu; lähettää → ei lähetetty."),
            GrammarRichExample("Khó", "Meitä **ei autettu** tarpeeksi, eikä uusia ohjeita **annettu** ajoissa.", "Chúng tôi đã không được giúp đỡ đầy đủ và các hướng dẫn mới cũng đã không được đưa ra kịp lúc.", "eikä (ngôi 3 số ít!) + annettu; tân ngữ Partitiivi 'uusia ohjeita'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Täällä ei puhutaan englantia.", "Täällä ei puhuta englantia.", "Sau 'ei' PHẢI cắt bỏ đuôi -an/-än của bị động hiện tại (puhutaan → ei puhuta)."),
            GrammarMistakeItem("Taloa ei rakennettiin / ei rakentanut.", "Taloa ei rakennettu.", "Bị động quá khứ phủ định dùng TU-partisiippi (-ttu/-tty / -tu/-ty), KHÔNG dùng -tiin hay -nut!"),
            GrammarMistakeItem("Kirja ei luettu.", "Kirjaa ei luettu.", "Tân ngữ của bị động phủ định bắt buộc chuyển sang Partitiivi (kirjaa).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "ei + bị động quá khứ (ei tehty) vs. ei ole + bị động hoàn thành (ei ole tehty)",
                differenceVi = "*Sitä **ei tehty** eilen* = Hôm qua việc đó đã không được làm (quá khứ đóng kín). *Sitä **ei ole tehty** vielä* = Tính đến bây giờ việc đó vẫn chưa được làm (Perfekti bị động).",
                exampleFi = "Työtä **ei aloitettu** eilen. ≠ Työtä **ei ole aloitettu** vielä.",
                exampleVi = "Chỉ thêm/bớt chữ 'ole' giống hệt câu chủ động!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, bị động phủ định được dùng hàng ngày cho ngôi **me**: **me ei mennä** (= *me emme mene*), **me ei menty** (= *me emme menneet*), **me ei ostettu** (= *me emme ostaneet*), **me ei tiedetä / tiietä** (= *me emme tiedä*)!",
        registerPairs = listOf(
            "Me emme mene sinne huomenna." to "Me ei mennä sinne huomenna.",
            "Me emme ostaneet uutta autoa." to "Me ei ostettu uutta autoo.",
            "Emme tiedä vielä." to "Me ei tiietä viel."
        ),
        memoryTipDetailedVi = "**Mẹo 'Cắt -an/-än (Hiện tại) · Đổi -tiin → -tu/-ty (Quá khứ)':** Chỉ cần nhớ đúng 2 thao tác cắt/đổi đó là làm được 100% bị động phủ định mọi nhóm động từ. Đừng bao giờ quên đổi tân ngữ sang **Partitiivi**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chuyển sang bị động phủ định: 'Ovi avataan kello kahdeksan.'", "Ovea ei avata kello kahdeksan.", "avataan → ei avata; ovi → ovea (Partitiivi)."),
            GrammarSelfCheckItem("2. Chuyển sang bị động phủ định: 'Talo maalattiin viime kesänä.'", "Taloa ei maalattu viime kesänä.", "maalattiin → ei maalattu; talo → taloa (Partitiivi)."),
            GrammarSelfCheckItem("3. Chuyển sang bị động phủ định: 'Hänet valittiin johtajaksi.'", "Häntä ei valittu johtajaksi.", "hänet → häntä (Partitiivi); valittiin → ei valittu.")
        )
    ),

    "passiivi_perfekti_konditionaali" to GrammarFormulaDetail(
        formulaId = "passiivi_perfekti_konditionaali",
        meaningAndUsageVi = """
            **Bị động Hoàn thành (*on/oli + -ttu/-tu*) và Bị động Điều kiện (*-taisiin/-ttaisiin*):** là hai dạng bị động trình độ B1–B2 xuất hiện dày đặc trên **báo Yle, thông báo công sở, email trang trọng và bài thi YKI**.

            **Khi nào dùng:**
            • **Bị động Perfekti (*on / ei ole + -ttu/-tu*):** việc đã được làm xong và kết quả còn đến hiện tại (*Päätös **on tehty*** = Quyết định đã được đưa ra; *Pöytä **on varattu*** = Bàn đã được đặt trước).
            • **Bị động Pluskvamperfekti (*oli / ei ollut + -ttu/-tu*):** việc đã được làm trước một mốc quá khứ (*Kun saavuimme, ruoka **oli** jo **katettu*** = Khi chúng tôi đến thì đồ ăn đã được dọn sẵn).
            • **Bị động Konditionaali hiện tại (*-ttaisiin / -taisiin*):** đề xuất lịch sự, mong muốn, điều kiện giả định (*Olisi hyvä, jos kouluja **tuettaisiin** enemmän* = Sẽ thật tốt nếu trường học được hỗ trợ nhiều hơn; *Mitä **tehtäisiin** tänään?* = Hôm nay ta nên làm gì nhỉ?).
            • **Bị động Konditionaali quá khứ (*olisi / ei olisi + -ttu/-tu*):** giả thiết quá khứ (*Jos virhe **olisi huomattu** ajoissa...* = Nếu lỗi đã được phát hiện kịp lúc...).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Bị động Perfekti & Pluskvamperfekti = on / oli (+ ei ole / ei ollut) + TU-partisiippi",
                detailVi = "• Dùng chính dạng **-ttu/-tty / -tu/-ty** (đổi *-tiin → -tu/-ty* từ bị động quá khứ!):\n  - **Perfekti KĐ / PĐ:** *on **tehty** / ei ole **tehty***; *on **päätetty** / ei ole **päätetty***; *on **sovittu** / ei ole **sovittu***.\n  - **Pluskvamperfekti KĐ / PĐ:** *oli **tehty** / ei ollut **tehty***; *oli **rakennettu** / ei ollut **rakennettu***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Bị động Konditionaali hiện tại = đổi -TIIN → -TAISIIN / -TÄISIIN!",
                detailVi = "• **QUY TẮC SIÊU NHANH:** Lấy bị động quá khứ (-ttiin / -tiin), thay **-tiin** bằng **-taisiin / -täisiin**:\n  - VT1/4/5/6 (2 chữ t): *puhuttiin → **puhuttaisiin***, *otettiin → **otettaisiin***, *päätettiin → **päätettäisiin***, *haluttiin → **haluttaisiin***, *tavattiin → **tavattaisiin***, *tarvittiin → **tarvittaisiin***.\n  - VT2/3 (1 chữ t): *syötiin → **syötäisiin***, *tehtiin → **tehtäisiin***, *tultiin → **tultaisiin***, *mentiin → **mentäisiin***, *noustiin → **noustaisiin***, *pestiin → **pestäisiin***.\n• **Phủ định:** đặt **ei** + **bỏ -in** cuối (*ei puhuttaisi, ei otettaisi, ei tehtäisi, ei tultaisi, ei tavattaisi*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Bị động Konditionaali quá khứ = olisi / ei olisi + TU-partisiippi",
                detailVi = "• *olisi **tehty** / ei olisi **tehty***; *olisi **valittu** / ei olisi **valittu***; *olisi **rakennettu** / ei olisi **rakennettu***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tổng hợp 4 dạng Bị động nâng cao (mẫu: tehdä, päättää, tavata)",
                headers = listOf("Thì / Thức", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("Perfekti", "on tehty / on päätetty / on tavattu", "ei ole tehty / ei ole päätetty / ei ole tavattu"),
                    listOf("Pluskvamperfekti", "oli tehty / oli päätetty / oli tavattu", "ei ollut tehty / ei ollut päätetty / ei ollut tavattu"),
                    listOf("Kond. Preesens", "tehtäisiin / päätettäisiin / tavattaisiin", "ei tehtäisi / ei päätettäisi / ei tavattaisi"),
                    listOf("Kond. Perfekti", "olisi tehty / olisi päätetty / olisi tavattu", "ei olisi tehty / ei olisi päätetty / ei olisi tavattu")
                ),
                footnoteVi = "Chú ý: Ở mọi dạng bị động trên, trợ động từ 'on / oli / olisi / ei' LUÔN ở ngôi 3 số ít dù danh từ đi kèm là số nhiều (Kaikki kirjat on luettu!)."
            )
        ),
        exceptionsVi = listOf(
            "**Tân ngữ số nhiều với *on + TU-partisiippi*:** khi nhấn mạnh trạng thái tĩnh như tính từ (*Ovet ovat **suljettuja*** hoặc *Ovet ovat **kiinni***), động từ *olla* chia *ovat*; nhưng khi là **thì Perfekti bị động** diễn tả hành động đã được thực hiện, động từ LUÔN là số ít **on** (*Kaikki ovet **on suljettu*** = Tất cả cửa đã được đóng lại; *Liput **on myyty** loppuun* = Vé đã được bán hết!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tämä pöytä **on varattu**, mutta tuo ikkunapöytä on vapaa.", "Cái bàn này đã được đặt trước rồi, nhưng bàn cạnh cửa sổ kia còn trống.", "varata → on varattu."),
            GrammarRichExample("Dễ", "Päätöstä **ei ole** vielä **tehty**.", "Quyết định vẫn chưa được đưa ra.", "Perfekti bị động phủ định + Partitiivi 'päätöstä'."),
            GrammarRichExample("Trung bình", "Mitä **tehtäisiin** viikonloppuna? **Mentäisiinkö** uimaan?", "Cuối tuần ta nên làm gì nhỉ? Đi bơi nhé?", "Konditionaali bị động dùng để gợi ý rất nhẹ nhàng."),
            GrammarRichExample("Trung bình", "Kun tulimme paikalle, kaikki liput **oli** jo **myyty** loppuun.", "Khi chúng tôi tới nơi thì tất cả vé đã được bán hết rồi.", "Pluskvamperfekti bị động: oli myyty (dù 'kaikki liput' số nhiều vẫn dùng 'oli'!)."),
            GrammarRichExample("Khó", "Toivon, että koulutukseen **panostettaisiin** enemmän eikä kirjastoja **suljettaisi**.", "Tôi hy vọng rằng người ta sẽ đầu tư nhiều hơn vào giáo dục và các thư viện sẽ không bị đóng cửa.", "panostaa → panostettaisiin; sulkea → ei suljettaisi (bỏ -in!)."),
            GrammarRichExample("Khó", "Jos uusi tie **olisi rakennettu** aikaisemmin, monelta onnettomuudelta **olisi vältytty**.", "Nếu con đường mới đã được xây sớm hơn thì nhiều vụ tai nạn đã được tránh khỏi.", "Konditionaali perfekti bị động ở cả 2 vế: olisi rakennettu / olisi vältytty.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Kaikki liput ovat myyty.", "Kaikki liput on myyty.", "Trong Perfekti bị động, trợ động từ LUÔN là 'on' (số ít), kể cả khi tân ngữ đứng đầu là số nhiều (kaikki liput)!"),
            GrammarMistakeItem("Toivon, että asiaa ei unohdettaisiin.", "Toivon, että asiaa ei unohdettaisi.", "Phủ định Konditionaali bị động PHẢI bỏ đuôi -in cuối (unohdettaisiin → ei unohdettaisi)!"),
            GrammarMistakeItem("Mitä tekisii / tehtäisii?", "Mitä tehtäisiin?", "Khẳng định Konditionaali bị động kết thúc bằng nguyên âm dài + n (-taisiin/-täisiin).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Ovet on suljettu (Hành động bị động) vs. Ovet ovat suljetut / kiinni (Trạng thái)",
                differenceVi = "*Ovet **on suljettu*** nhấn mạnh hành động ai đó vừa đóng các cánh cửa lại (Perfekti bị động — luôn dùng *on*). *Ovet **ovat** kiinni* miêu tả trạng thái của các cánh cửa (câu vị ngữ thông thường — chia *ovat*).",
                exampleFi = "Kirjeet **on lähetetty** aamulla. ≠ Ovet **ovat** auki klo 9–18.",
                exampleVi = "Nắm điểm này là xử lý gọn câu bẫy nổi tiếng nhất của B2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cả 4 dạng này đều dùng cho ngôi **me**: **me ollaan tehty** (= *olemme tehneet*), **me oltiin menty** (= *olimme menneet*), **me mentäis** (= *menisimme* — rụng *-in* cuối!), **me ois menty** (= *olisimme menneet*)!",
        registerPairs = listOf(
            "Me olemme jo syöneet." to "Me ollaan jo syöty.",
            "Me menisimme mielellämme mukaan." to "Me mentäis mielellään mukaan.",
            "Me emme olisi ehtineet." to "Me ei ois ehditty."
        ),
        memoryTipDetailedVi = "**Mẹo 'Tất cả đi từ Bị động Quá khứ -TIIN':**\n• Đổi **-tiin → -tu/-ty** → có ngay **Perfekti** (*on tehty*), **Pluskvamperfekti** (*oli tehty*), **Kond. Perfekti** (*olisi tehty*).\n• Đổi **-tiin → -taisiin/-täisiin** (phủ định bỏ **-in**) → có ngay **Kond. Preesens** (*tehtäisiin / ei tehtäisi*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chuyển sang Perfekti bị động (KĐ & PĐ): 'Päätös tehtiin.'", "Päätös on tehty. / Päätöstä ei ole tehty.", "on tehty (KĐ); ei ole tehty + Partitiivi 'päätöstä' (PĐ)."),
            GrammarSelfCheckItem("2. Chuyển sang Konditionaali bị động (KĐ & PĐ) của 'ottaa' và 'mennä'.", "otettaisiin / ei otettaisi — mentäisiin / ei mentäisi", "otettiin → otettaisiin (PĐ bỏ -in); mentiin → mentäisiin (PĐ bỏ -in)."),
            GrammarSelfCheckItem("3. Sửa 2 lỗi trong câu: 'Kaikki tehtävät ovat tarkistettu eilen.'", "Kaikki tehtävät on tarkistettu. (hoặc: Kaikki tehtävät tarkistettiin eilen.)", "1) Perfekti bị động dùng 'on', không dùng 'ovat'; 2) Có 'eilen' phải dùng quá khứ bị động 'tarkistettiin'.")
        )
    ),

    "nesessiivirakenne_taytyy" to GrammarFormulaDetail(
        formulaId = "nesessiivirakenne_taytyy",
        meaningAndUsageVi = """
            **Cấu trúc bắt buộc (*Nesessiivirakenne: täytyy, pitää, on pakko, kannattaa, täytyi, täytyisi*):** diễn tả nghĩa **"phải / cần phải / buộc phải / nên làm gì"**.

            **Đặc điểm cấu trúc cực kỳ quan trọng:**
            • Người thực hiện **KHÔNG ở Nominatiivi** mà chia ở **Genetiivi** (*Minun, Sinun, Hänen, Meidän, Teidän, Heidän, Mikan, opiskelijan*).
            • Động từ bắt buộc **LUÔN ở ngôi thứ 3 SỐ ÍT** (*täytyy, pitää, on pakko, kannattaa* — tuyệt đối KHÔNG chia *täydyn* hay *täytyvät*!).
            • Động từ hành động đi sau để ở **nguyên mẫu 1 (A-infinitiivi)**: ***Minun täytyy lähteä***.
            • Phủ định của "phải" ("không cần phải") dùng ***ei tarvitse*** (KHÔNG dùng *ei täytyy*!).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn động từ theo mức độ bắt buộc",
                detailVi = "• **täytyy** / **pitää** = phải, cần phải (trung tính, dùng nhiều nhất; *pitää* rất hay dùng ở dạng khuyên *pitäisi* = nên).\n• **on pakko** = bắt buộc phải, không còn cách nào khác (mạnh nhất).\n• **kannattaa** = đáng làm, nên làm (lời khuyên có lợi).\n• **tarvitsee** = cần (hầu như chỉ dùng trong **câu phủ định *ei tarvitse*** và **câu hỏi *Tarvitseeko?***)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia thì & thức trên động từ ngôi 3 số ít",
                detailVi = "• **Hiện tại:** *Minun täytyy / pitää / on pakko / kannattaa opiskella.*\n• **Quá khứ:** *Minun täytyi / piti / oli pakko / kannatti opiskella.*\n• **Perfekti:** *Minun on täytynyt / pitänyt / ollut pakko opiskella.*\n• **Điều kiện (lời khuyên):** *Sinun pitäisi / kannattaisi levätä.* (Bạn nên nghỉ ngơi.)\n• **Hối tiếc quá khứ:** *Minun olisi pitänyt lähteä aikaisemmin!* (Đáng lẽ tôi phải đi sớm hơn!)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Phủ định chuẩn xác (CỰC HAY BỊ BẪY!)",
                detailVi = "• **'Không cần phải...' (thiếu sự bắt buộc):** ***Minun ei tarvitse** maksaa.* (KHÔNG nói *ei täyty*!).\n• **'Không nên / không được...' (khuyên tránh / cấm):** ***Sinun ei pidä** valehdella.* / ***Sinun ei kannata** mennä sinne.* / ***Ei ole pakko** tulla.* (= không bắt buộc đến)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 6 ngôi của cấu trúc bắt buộc (Khẳng định & Phủ định)",
                headers = listOf("Ngôi (Genetiivi)", "Phải làm (KĐ)", "Không cần phải (PĐ)", "Nên làm (Kond.)"),
                rows = listOf(
                    listOf("minun", "Minun täytyy mennä.", "Minun ei tarvitse mennä.", "Minun pitäisi mennä."),
                    listOf("sinun", "Sinun pitää lukea.", "Sinun ei tarvitse lukea.", "Sinun kannattaisi lukea."),
                    listOf("hänen", "Hänen on pakko lähteä.", "Hänen ei tarvitse lähteä.", "Hänen pitäisi lähteä."),
                    listOf("meidän", "Meidän täytyy ostaa auto.", "Meidän ei tarvitse ostaa autoa.", "Meidän pitäisi ostaa auto."),
                    listOf("teidän", "Teidän pitää odottaa.", "Teidän ei tarvitse odottaa.", "Teidän kannattaisi odottaa."),
                    listOf("heidän", "Heidän täytyy tulla.", "Heidän ei tarvitse tulla.", "Heidän pitäisi tulla.")
                ),
                footnoteVi = "Lưu ý tân ngữ: Khẳng định số ít dùng Nominatiivi KHÔNG -n (ostaa auto); Phủ định dùng Partitiivi (ostaa autoa)!"
            )
        ),
        exceptionsVi = listOf(
            "**Tân ngữ toàn phần số ít:** dùng **Nominatiivi** (*Minun täytyy maksaa **vuokra*** — KHÔNG viết *vuokran*!), nhưng **đại từ nhân xưng** vẫn dùng **-t** (*Minun täytyy tavata **hänet***)!",
            "**Chủ ngữ có thể lược bỏ** khi nói quy tắc chung cho mọi người (Ngôi 0): *Täällä **täytyy** olla hiljaa* (Ở đây phải giữ im lặng), *Ennen koetta **kannattaa** nukkua hyvin* (Trước kỳ thi nên ngủ ngon)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Minun täytyy** nousta huomenna kello kuusi.", "Ngày mai tôi phải thức dậy lúc 6 giờ.", "Minun (Gen.) + täytyy + nguyên mẫu nousta."),
            GrammarRichExample("Dễ", "**Sinun ei tarvitse** maksaa tänään, voit maksaa huomenna.", "Bạn không cần phải trả tiền hôm nay, bạn có thể trả ngày mai.", "Phủ định của täytyy là ei tarvitse."),
            GrammarRichExample("Trung bình", "**Meidän pitää** ostaa uusi tietokone, koska vanha meni rikki.", "Chúng tôi phải mua máy tính mới vì cái cũ bị hỏng rồi.", "Tân ngữ số ít sau pitää dùng Nominatiivi 'uusi tietokone'."),
            GrammarRichExample("Trung bình", "**Hänen oli pakko** jäädä ylitöihin, mutta **hänen ei tarvinnut** tulla lauantaina.", "Anh ấy buộc phải ở lại làm thêm giờ, nhưng anh ấy đã không cần đến vào thứ Bảy.", "Quá khứ: oli pakko / ei tarvinnut."),
            GrammarRichExample("Khó", "Mielestäni **sinun kannattaisi** hakea tätä paikkaa, vaikka **sinun pitäisi** muuttaa toiseen kaupunkiin.", "Theo tôi bạn nên ứng tuyển vị trí này dù bạn sẽ phải chuyển sang thành phố khác.", "Lời khuyên lịch sự với kannattaisi / pitäisi."),
            GrammarRichExample("Khó", "**Opiskelijoiden täytyy** palauttaa essee perjantaihin mennessä, mutta **heidän ei tarvitse** tulostaa sitä.", "Các sinh viên phải nộp bài luận trước thứ Sáu, nhưng họ không cần phải in nó ra.", "Số nhiều Genetiivi 'opiskelijoiden' vẫn đi với 'täytyy' số ít; phủ định + Part. 'sitä'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minä täytyn mennä töihin.", "Minun täytyy mennä töihin.", "Chủ ngữ phải ở Genetiivi (minun) và 'täytyy' KHÔNG BAO GIỜ chia theo ngôi!"),
            GrammarMistakeItem("Minun ei täytyy tulla huomenna.", "Minun ei tarvitse tulla huomenna.", "Phủ định của 'phải' (không cần phải) là 'ei tarvitse', KHÔNG dùng 'ei täytyy'!"),
            GrammarMistakeItem("Minun täytyy lukea tämän kirjan.", "Minun täytyy lukea tämä kirja.", "Sau cấu trúc bắt buộc, tân ngữ toàn phần số ít dùng Nominatiivi (tämä kirja), không có đuôi -n.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Minun ei tarvitse (không cần phải) vs. Minun ei pidä / ei saa (không nên / không được)",
                differenceVi = "*Sinun **ei tarvitse** tulla* = Bạn **không cần** đến (muốn đến cũng được, không bắt buộc). *Sinun **ei saa** tulla* = Bạn **không được phép** đến (cấm!). *Sinun **ei pidä** tehdä niin* = Bạn **không nên** làm vậy.",
                exampleFi = "**Ei tarvitse** maksaa (miễn phí, không cần trả) ≠ **Ei saa** mennä sisään (cấm vào).",
                exampleVi = "Phân biệt cực kỳ quan trọng trong đời sống và biển báo!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đại từ Genetiivi rút gọn thành **mun, sun, sen, meidän, teidän, niiden** (*Mun täytyy / Mun pitää / Mun on pakko*), và **ei tarvitse** rút ngắn thành **ei tarvii / ei tartte** (*Sun ei tarvii tulla*)!",
        registerPairs = listOf(
            "Minun täytyy lähteä nyt." to "Mun täytyy / pitää lähtee nyt.",
            "Sinun ei tarvitse auttaa." to "Sun ei tarvii auttaa.",
            "Meidän olisi pitänyt soittaa." to "Meidän ois pitäny soittaa."
        ),
        memoryTipDetailedVi = "**Mẹo 'Bộ 3 nhớ nằm lòng của Täytyy':** (1) Chủ ngữ **Genetiivi** (*Minun, Mikan*); (2) Khẳng định **täytyy / pitää** ↔ Phủ định **ei tarvitse**; (3) Tân ngữ số ít khẳng định **bỏ -n** (*täytyy ostaa uusi auto*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chuyển sang phủ định ('không cần phải'): 'Hänen täytyy ostaa uusi lippu.'", "Hänen ei tarvitse ostaa uutta lippua.", "täytyy → ei tarvitse; tân ngữ chuyển sang Partitiivi 'uutta lippua'."),
            GrammarSelfCheckItem("2. Sửa 2 lỗi trong câu: 'Me täydymme lukea tämän kirjan.'", "Meidän täytyy lukea tämä kirja.", "1) Me → Meidän + täytyy (ngôi 3 số ít); 2) tämän kirjan → tämä kirja (Nom.)."),
            GrammarSelfCheckItem("3. Dịch: 'Bạn nên đi ngủ sớm hôm nay.'", "Sinun pitäisi / kannattaisi mennä aikaisin nukkumaan tänään.", "Dùng Konditionaali của pitää (pitäisi) hoặc kannattaa (kannattaisi).")
        )
    ),

    "ma_infinitiivi" to GrammarFormulaDetail(
        formulaId = "ma_infinitiivi",
        meaningAndUsageVi = """
            **MA-infinitiivi (Động từ nguyên mẫu thứ 3 — đặc biệt là Illatiivi *-maan/-mään*):** là dạng nguyên mẫu đứng sau các **động từ chuyển động, bắt đầu, học hỏi, khuyên bảo/yêu cầu và nhóm động từ Rektio Illatiivi**.

            **Khi nào dùng *-maan / -mään*:**
            • **Sau động từ chuyển động (đi/đến/ở lại ĐỂ làm gì):** *Menen **nukkumaan*** (Tôi đi ngủ), *Tulen **auttamaan*** (Tôi đến giúp), *Jään **opiskelemaan*** (Tôi ở lại học), *Lähden **uimaan*** (Tôi đi bơi).
            • **Sau động từ năng lực / bắt đầu / thói quen:** *ruveta, ryhtyä* (bắt đầu), *oppia* (học được cách), *pystyä* (có khả năng), *päästä* (được/có cơ hội), *joutua* (bị rơi vào tình cảnh phải), *tottua* (quen với), *suostua* (đồng ý), *ehtiä* (kịp), *unohtua*.
            • **Sau động từ tác động lên người khác (nhờ/mời/dạy/khuyên ai làm gì — người ở Partitiivi/Accusative + *-maan/-mään*):** *Pyydän sinua **auttamaan*** (Tôi nhờ bạn giúp), *Opetan häntä **ajamaan*** (Tôi dạy anh ấy lái xe), *Kutsun teidät **syömään*** (Tôi mời các bạn đến ăn).
            • Ngoài ra, MA-infinitiivi còn chia ở các cách khác: **-massa/-mässä** (đang làm — #48), **-masta/-mästä** (vừa làm xong/ngừng — #49), **-malla/-mällä** (bằng cách — #92), **-matta/-mättä** (mà không — #93).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân ngôi 'he' (bỏ -vat/-vät) — LUÔN LÀ THÂN MẠNH!",
                detailVi = "• **QUY TẮC 100% CHO CẢ 6 NHÓM ĐỘNG TỪ:** Chia ngôi **he** ở hiện tại, cắt *-vat/-vät* đi là ra đúng thân **MẠNH** cho MA-infinitiivi!\n  - VT1: *puhuvat → puhu-*, *lukevat → luke-*, *ottavat → otta-*, *nukkuvat → nukku-*, *lähtevät → lähte-*\n  - VT2: *syövät → syö-*, *juovat → juo-*, *käyvät → käy-*, *tekevät → teke-*, *näkevät → näke-*\n  - VT3: *tulevat → tule-*, *menevät → mene-*, *opiskelevat → opiskele-*, *ajattelevat → ajattele-*\n  - VT4: *tapaavat → tapaa-*, *pelaavat → pelaa-*, *siivoavat → siivoa-*, *heräävät → herää-*\n  - VT5: *valitsevat → valitse-*, *tarvitsevat → tarvitse-*\n  - VT6: *lämpenevät → lämpene-*, *vanhenevat → vanhene-*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn -maan / -mään theo hòa âm nguyên âm",
                detailVi = "• Nguyên âm sau (a, o, u) → **-maan**: *nukkumaan, ottamaan, lukemaan, juomaan, tulemaan, pelaamaan, siivoamaan, tapaamaan*.\n• Nguyên âm trước (ä, ö, y) hoặc chỉ e, i → **-mään**: *syömään, tekemään, näkemään, menemään, lähtemään, opiskelemaan, heräämään, valitsemaan*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Ghép với các động từ Rektio đòi -maan/-mään",
                detailVi = "• Động từ chính chia bình thường theo ngôi và thì; động từ theo sau giữ nguyên dạng **-maan/-mään** (không đổi theo ngôi!): *Minä menen **nukkumaan***, *He menivät **nukkumaan***, *Emme pysty **tulemaan***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo MA-infinitiivi (-maan/-mään) cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Ngôi he (bỏ -vat)", "-maan / -mään"),
                rows = listOf(
                    listOf("VT1", "nukkua / lukea", "nukku- / luke-", "nukkumaan / lukemaan"),
                    listOf("VT1", "lähteä / ottaa", "lähte- / otta-", "lähtemään / ottamaan"),
                    listOf("VT2", "syödä / tehdä / nähdä", "syö- / teke- / näke-", "syömään / tekemään / näkemään"),
                    listOf("VT3", "tulla / mennä / opiskella", "tule- / mene- / opiskele-", "tulemaan / menemään / opiskelemaan"),
                    listOf("VT4", "tavata / siivota / herätä", "tapaa- / siivoa- / herää-", "tapaamaan / siivoamaan / heräämään"),
                    listOf("VT5", "valita / häiritä", "valitse- / häiritse-", "valitsemaan / häiritsemään"),
                    listOf("VT6", "lämmetä / paeta", "lämpene- / pakene-", "lämpenemään / pakenemaan")
                ),
                footnoteVi = "Thay -maan/-mään bằng -massa/-mässä (đang làm), -masta/-mästä (rời khỏi/ngừng), -malla/-mällä (bằng cách), -matta/-mättä (mà không)."
            )
        ),
        exceptionsVi = listOf(
            "**tehdä → tekemään** và **nähdä → näkemään** (vì ngôi *he* là *tekevät, näkevät* — tuyệt đối KHÔNG viết *tehmään* hay *nähmään*!).",
            "**juosta → juoksemaan** (vì ngôi *he* là *juoksevat*!).",
            "**alkaa** dùng A-infinitiivi (*alan lukea* — tiêu chuẩn cổ điển, dù Kotus từ 2014 đã chấp nhận cả *alan lukemaan*!), còn **ruveta** và **ryhtyä** LUÔN bắt buộc **-maan/-mään** (*rupean lukemaan*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Menen aikaisin **nukkumaan** ja tulen huomenna **auttamaan**.", "Tôi đi ngủ sớm và ngày mai sẽ đến giúp.", "mennä / tulla + -maan."),
            GrammarRichExample("Dễ", "Lähdemme yhdessä **syömään** ja sitten **uimaan**.", "Chúng tôi cùng nhau đi ăn rồi đi bơi.", "syödä → syömään; uida → uimaan."),
            GrammarRichExample("Trung bình", "Olen oppinut **puhumaan** suomea ja pystyn jo **lukemaan** uutisia.", "Tôi đã học được cách nói tiếng Phần Lan và đã có khả năng đọc tin tức.", "oppia / pystyä đòi -maan/-mään."),
            GrammarRichExample("Trung bình", "Pyysin ystävääni **tulemaan** asemalle ja **hakemaan** minut.", "Tôi đã nhờ bạn tôi ra ga đón tôi.", "pyytää + người (Part.) + -maan/-mään."),
            GrammarRichExample("Khó", "Valitettavasti en ehtinyt **tekemään** tehtävää loppuun, joten jouduin **jäämään** ylitöihin.", "Tiếc là tôi không kịp làm hết bài nên tôi đành phải ở lại làm thêm giờ.", "ehtiä (+ inf.1 hoặc -maan); joutua + -maan; tehdä → tekemään."),
            GrammarRichExample("Khó", "Hän on tottunut **heräämään** aikaisin ja suostui **opettamaan** meitä **ajamaan** autoa.", "Anh ấy đã quen dậy sớm và đồng ý dạy chúng tôi lái xe ô tô.", "tottua, suostua, opettaa đều đòi -maan/-mään.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Menen nukkua / Lähden syödä.", "Menen nukkumaan / Lähden syömään.", "Sau động từ chuyển động (mennä, tulla, lähteä, jäädä) BẮT BUỘC dùng MA-infinitiivi (-maan/-mään), không dùng nguyên mẫu 1!"),
            GrammarMistakeItem("Tulen tehmään ruokaa / Menen lukeaan.", "Tulen tekemään ruokaa / Menen lukemaan.", "Phải lấy từ thân ngôi 'he' (tekevät → tekemään, lukevat → lukemaan)!"),
            GrammarMistakeItem("Haluan menemään kotiin.", "Haluan mennä kotiin.", "Động từ haluta, voida, osata, aikoa, yrittää, päättää đi với A-infinitiivi (mennä), KHÔNG dùng -maan!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Động từ + A-infinitiivi (haluta/voida + mennä) vs. Động từ + MA-infinitiivi (mennä/oppia/pystyä + tekemään)",
                differenceVi = "Nhóm ý muốn/năng lực cơ bản (*haluta, voida, osata, saada, aikoa, yrittää, päättää, täytyy*) đi với **A-infinitiivi** (nguyên mẫu từ điển). Nhóm chuyển động, học hỏi, thích nghi, tác động lên người khác (*mennä, tulla, lähteä, jäädä, oppia, pystyä, päästä, joutua, tottua, pyytää, opettaa, auttaa*) đi với **-maan/-mään**.",
                exampleFi = "**Voin** auttaa sinua. ≠ **Pystyn** auttamaan sinua.",
                exampleVi = "Hai từ nghĩa rất gần nhau ('có thể') nhưng Rektio khác hẳn: voida + inf.1 vs. pystyä + -maan!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-maan/-mään** rất hay giữ nguyên hoặc rút nhẹ *-n* cuối ở vùng Helsinki/miền Tây (*Meen nukkuu(n), tuun auttaa(n), lähetään syömään / syömää*), đôi khi thay *-maan* bằng dạng kéo dài nguyên âm gốc (*Meen nukkuu = Menen nukkumaan*, *Lähden hakee = Lähden hakemaan*)!",
        registerPairs = listOf(
            "Menen nyt nukkumaan." to "Mä meen nyt nukkuu / nukkumaan.",
            "Tulen auttamaan sinua." to "Mä tuun auttaa sua.",
            "Lähdemme yhdessä syömään." to "Me lähetään yhessä syömään."
        ),
        memoryTipDetailedVi = "**Mẹo 'Thân HE + -MAAN/-MÄÄN':** Muốn không bao giờ sai *tekemään, näkemään, lukemaan, tapaamaan*, cứ nhẩm ngôi **he** (*he tekevät → tekemään*)! Nhớ bộ đôi bẫy kinh điển: **voida + tehdä** nhưng **pystyä + tekemään**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo dạng -maan/-mään cho: tehdä, nukkua, tavata, valita.", "tekemään / nukkumaan / tapaamaan / valitsemaan", "Từ thân ngôi he (bỏ -vat/-vät): teke-, nukku-, tapaa-, valitse-."),
            GrammarSelfCheckItem("2. Điền đúng dạng động từ: 'Pystyn ____ (auttaa) sinua, mutta haluan ensin ____ (syödä).'", "auttamaan / syödä", "pystyä đòi -maan (auttamaan); haluta đòi A-infinitiivi (syödä)."),
            GrammarSelfCheckItem("3. Dịch: 'Tôi đã mời bạn tôi đến ăn tối.'", "Kutsuin ystäväni syömään illallista.", "kutsua + người + -maan/-mään (syömään).")
        )
    ),

    "olla_massa" to GrammarFormulaDetail(
        formulaId = "olla_massa",
        meaningAndUsageVi = """
            **Cấu trúc *olla + -massa/-mässä* (MA-infinitiivi Inessiivi):** diễn tả hành động **đang diễn ra ngay tại thời điểm nói**, thường gắn với việc **đang ở một nơi nào đó để làm việc đó** (tương tự thì tiếp diễn *be doing* nhưng cụ thể và có tính trực quan hơn).

            **Khi nào dùng:**
            • Khi ai đó gọi điện hỏi "Bạn đang ở đâu / đang làm gì thế?": *Olen **syömässä** ravintolassa* (Tôi đang đi ăn ở nhà hàng), *Olen **käymässä** kaupassa* (Tôi đang ghé siêu thị), *Olen **uimaan → uimassa*** (Tôi đang đi bơi).
            • Nhấn mạnh quá trình đang diễn ra ngay lúc này hoặc tại một mốc quá khứ: *Hän on juuri **nukkumassa*** (Bé đang ngủ), *Olin juuri **lähdössä / lähtemässä**, kun puhelin soi* (Tôi đang định rời đi thì điện thoại reo).
            • **Lưu ý tinh tế:** Khác tiếng Anh, **KHÔNG dùng *olla + -massa*** cho động từ trạng thái/cảm xúc/tĩnh (*asua, tietää, rakastaa, omistaa, ymmärtää, haluta* — cấm nói *Olen asumassa* hay *Olen tietämässä*!).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia động từ 'olla' theo đúng ngôi và thì (khẳng định & phủ định)",
                detailVi = "• Hiện tại: *olen, olet, on, olemme, olette, ovat* (phủ định: *en ole, et ole, ei ole...*).\n• Quá khứ: *olin, olit, oli, olimme, olitte, olivat* (phủ định: *en ollut...*).\n• Hoàn thành: *olen ollut...*; Điều kiện: *olisin...*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Lấy thân ngôi 'he' (MẠNH) + -massa / -mässä",
                detailVi = "• Giống hệt bước tạo *-maan/-mään* (#47), chỉ thay đuôi bằng **-massa / -mässä**!\n  - *syödä → **syömässä***, *nukkua → **nukkumassa***, *lukea → **lukemassa***, *tehdä → **tekemässä***, *tulla → **tulemassa***, *katsoa → **katsomassa***, *odottaa → **odottamassa***, *siivota → **siivoamassa***, *pelata → **pelaamassa***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia cấu trúc 'olla + -massa/-mässä' đủ 6 ngôi (mẫu: syödä = ăn)",
                headers = listOf("Ngôi", "Khẳng định (đang ăn)", "Phủ định (không đang ăn)"),
                rows = listOf(
                    listOf("minä", "olen syömässä", "en ole syömässä"),
                    listOf("sinä", "olet syömässä", "et ole syömässä"),
                    listOf("hän", "on syömässä", "ei ole syömässä"),
                    listOf("me", "olemme syömässä", "emme ole syömässä"),
                    listOf("te", "olette syömässä", "ette ole syömässä"),
                    listOf("he", "ovat syömässä", "eivät ole syömässä")
                ),
                footnoteVi = "Bộ 3 MA-infinitiivi địa điểm đi thành bộ hoàn chỉnh: Menen syömään (đi ăn) → Olen syömässä (đang ăn) → Tulen syömästä (ăn xong về)!"
            )
        ),
        exceptionsVi = listOf(
            "Một số động từ chuyển động có danh từ/trạng từ riêng tự nhiên hơn hoặc đi song song: *Olen **menossa** töihin* (Tôi đang trên đường đi làm — tự nhiên hơn *olen menemässä*), *Olen **tulossa*** (Tôi đang tới đây — tự nhiên hơn *olen tulemassa*), *Olen **lähdössä*** (Tôi sắp rời đi — song song với *olen lähtemässä*).",
            "**KHÔNG dùng *olla + -massa*** với động từ tĩnh/nhận thức (*tietää, tuntea, ymmärtää, muistaa, haluta, rakastaa, tarvita, olla*) — với các động từ này chỉ dùng Preesens thường (*Tiedän, Asun, Rakastan*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "En voi vastata nyt, **olen syömässä** ravintolassa.", "Bây giờ tôi không nghe máy được, tôi đang ăn ở nhà hàng.", "syödä → olen syömässä."),
            GrammarRichExample("Dễ", "Lapset **ovat nukkumassa** ja koira **on juoksemassa** pihalla.", "Lũ trẻ đang ngủ và con chó đang chạy ngoài sân.", "nukkua → nukkumassa; juosta → juoksemassa (thân he: juoksevat!)."),
            GrammarRichExample("Trung bình", "**Olimme katsomassa** elokuvaa, kun puhelimesi soi.", "Chúng tôi đang đi xem phim khi điện thoại của bạn reo.", "Quá khứ tiếp diễn: olimme katsomassa."),
            GrammarRichExample("Trung bình", "Mitä **olet tekemässä**? — **Olen siivoamassa** keittiötä.", "Bạn đang làm gì thế? — Tôi đang dọn dẹp nhà bếp.", "tehdä → tekemässä; siivota → siivoamassa."),
            GrammarRichExample("Khó", "Siskoni **on opiskelemassa** vaihtovuodella Saksassa, mutta hän **on tulossa** kotiin jouluksi.", "Em gái tôi đang đi học trao đổi một năm ở Đức, nhưng em ấy sắp về nhà dịp Giáng sinh.", "opiskella → on opiskelemassa; on tulossa = sắp/đang trên đường về."),
            GrammarRichExample("Khó", "Juuri kun **olin lähtemässä** ovesta ulos, huomasin, että naapuri **oli hakemassa** postia.", "Ngay khi tôi đang bước ra khỏi cửa thì tôi thấy hàng xóm đang đi lấy thư.", "lähteä → olin lähtemässä; hakea → oli hakemassa.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Olen asumassa Helsingissä jo 5 vuotta.", "Asun Helsingissä / Olen asunut Helsingissä jo 5 vuotta.", "asua là động từ trạng thái — không dùng 'olla asumassa' cho nơi ở lâu dài!"),
            GrammarMistakeItem("Olen tehmässä ruokaa / Olen juostamassa.", "Olen tekemässä ruokaa / Olen juoksemassa.", "Phải lấy từ thân ngôi 'he' (tekevät → tekemässä, juoksevat → juoksemassa)."),
            GrammarMistakeItem("Olen syömässä omena.", "Olen syömässä omenaa.", "Hành động đang diễn ra (chưa ăn xong) luôn đi với tân ngữ Partitiivi (omenaa)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Syön (Preesens) vs. Olen syömässä (MA-Inessiivi)",
                differenceVi = "*Syön aamupalaa* = Tôi ăn sáng / đang ăn sáng (trung tính, dùng cho cả thói quen). *Olen syömässä* = Tôi đang (ở ngoài/trong bếp) ăn ngay lúc này (nhấn mạnh đang bận việc đó tại một địa điểm).",
                exampleFi = "**Uin** joka aamu (thói quen) ≠ **Olen uimassa** hallissa (ngay bây giờ đang ở hồ bơi).",
                exampleVi = "Thói quen lặp lại luôn dùng Preesens, không dùng olla + -massa!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-massa/-mässä** rụng âm cuối thành **-mas/-mäs** (và *olla* rút thành *oon, oot, on, ollaan*): *Mä oon syömäs, Se on nukkumas, Me ollaan kattomas leffaa, Oon menos kotiin*.",
        registerPairs = listOf(
            "Olen nyt syömässä." to "Mä oon nyt syömäs.",
            "Hän on pelaamassa jalkapalloa." to "Se on pelaamas futist.",
            "Olemme katsomassa elokuvaa." to "Me ollaan kattomas leffaa."
        ),
        memoryTipDetailedVi = "**Mẹo 'Bộ 3 địa điểm của MA-infinitiivi':** Hãy ghép cùng 3 cách trong *-an / -ssa / -sta*:\n• **Menen syömään** (đi ăn — vào)\n• **Olen syömässä** (đang ăn — ở trong)\n• **Tulen syömästä** (ăn xong về — đi ra)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Hoàn thành: 'Älä soita nyt, ____ (minä + tehdä) ruokaa.'", "olen tekemässä", "thân he 'tekevät' → tekemässä + olen."),
            GrammarSelfCheckItem("2. Hoàn thành: 'Eilen kello viisi lapset ____ (pelata) puistossa.'", "olivat pelaamassa", "Quá khứ số nhiều: olivat + pelaamassa."),
            GrammarSelfCheckItem("3. Câu nào SAI: (A) Olen lukemassa kirjastossa, (B) Olen ymmärtämässä sinua, (C) Olen uimassa?", "(B) Olen ymmärtämässä sinua", "ymmärtää là động từ nhận thức — chỉ nói 'Ymmärrän sinua', không dùng 'olen ymmärtämässä'!")
        )
    )
)
