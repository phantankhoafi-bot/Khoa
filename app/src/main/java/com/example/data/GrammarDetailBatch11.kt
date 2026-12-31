package com.example.data

/**
 * Rich grammar formula details — Batch 11 (Formulas #81–#88):
 * VA-partisiippi aktiivi, NUT-partisiippi attribuutti, TAVA-partisiippi passiivi,
 * TU-partisiippi passiivi, Agenttipartisiippi -ma, -maton/-mätön partisiippi,
 * Genetiivi + on + TAVA-partisiippi, E-infinitiivi Inessiivi (-essa/-essä).
 */
val grammarDetailBatch11: Map<String, GrammarFormulaDetail> = mapOf(
    "va_partisiippi_aktiivi" to GrammarFormulaDetail(
        formulaId = "va_partisiippi_aktiivi",
        meaningAndUsageVi = """
            **VA-partisiippi chủ động (*Aktiivin 1. partisiippi: -va / -vä*):** biến một động từ thành **tính từ chủ động ở hiện tại / tương lai** ("đang làm...", "sẽ làm..."), giúp **rút gọn mệnh đề quan hệ *joka + Preesens*** thành cụm danh từ súc tích, rất phổ biến trong báo chí và bài viết B1–B2!

            **Khi nào dùng:**
            • Bổ nghĩa trực tiếp trước danh từ: ***nukkuva** lapsi* (= *lapsi, joka nukkuu* — đứa trẻ đang ngủ), ***itkevä** vauva* (em bé đang khóc), ***tuleva** viikko* (tuần tới).
            • Rút gọn cả cụm có tân ngữ / trạng ngữ đứng trước phân từ: *Helsingissä **asuva** ystäväni* (= *ystäväni, joka asuu Helsingissä*), *suomea **puhuvat** opiskelijat* (= *opiskelijat, jotka puhuvat suomea*).
            • Làm tính từ độc lập rất quen thuộc: *kiinnostava* (thú vị), *sopiva* (phù hợp), *vaativa* (đòi hỏi cao), *luotettava* (đáng tin — dạng bị động), *kestävä* (bền vững).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân ngôi 'he' (bỏ -vat/-vät) — LUÔN THÂN MẠNH!",
                detailVi = "• **QUY TẮC 100% CHO CẢ 6 NHÓM ĐỘNG TỪ:** Chia ngôi **he** hiện tại rồi **chỉ bỏ chữ -t cuối** là ra ngay **-va / -vä**!\n  - VT1: *puhuvat → **puhuva***, *lukevat → **lukeva***, *nukkuvat → **nukkuva***, *lähtevät → **lähtevä***\n  - VT2: *syövät → **syövä***, *tekevät → **tekevä***, *näkevät → **näkevä***, *käyvät → **käyvä***\n  - VT3: *tulevat → **tuleva***, *menevät → **menevä***, *opiskelevat → **opiskeleva***, *ajattelevat → **ajatteleva***\n  - VT4: *pelaavat → **pelaava***, *tapaavat → **tapaava***, *heräävät → **heräävä***\n  - VT5: *valitsevat → **valitseva***, *häiritsevät → **häiritsevä***\n  - VT6: *lämpenevät → **lämpenevä***, *vanhenevat → **vanheneva***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia đồng dạng (Kongruenssi) với danh từ đứng sau như tính từ bình thường!",
                detailVi = "• **Số ít:** *nukkuva lapsi* (Nom.), *nukkuvan lapsen* (Gen.), *nukkuvaa lasta* (Part.), *nukkuvassa huoneessa* (Iness.), *tulevaan viikkoon* (Ill.).\n• **Số nhiều:** *nukkuvat lapset* (Nom. pl.), *nukkuvien lasten* (Gen. pl.), *nukkuvia lapsia* (Part. pl. — rụng a trước -i-!), *nukkuvilla lapsilla* (Adess. pl.)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đưa toàn bộ tân ngữ & trạng ngữ đặt TRƯỚC VA-partisiippi khi rút gọn mệnh đề 'joka'",
                detailVi = "• *Mies, joka **lukee kirjaa puistossa*** → ***Puistossa kirjaa lukeva** mies.*\n• *Opiskelijat, jotka **puhuvat hyvin suomea*** → ***Hyvin suomea puhuvat** opiskelijat.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách VA-partisiippi (số ít & số nhiều — mẫu: puhuva, tekevä)",
                headers = listOf("Cách", "Số ít (puhuva / tekevä)", "Số nhiều (puhuvat / tekevät)"),
                rows = listOf(
                    listOf("Nominatiivi", "puhuva / tekevä", "puhuvat / tekevät"),
                    listOf("Genetiivi", "puhuvan / tekevän", "puhuvien / tekevien"),
                    listOf("Partitiivi", "puhuvaa / tekevää", "puhuvia / tekeviä"),
                    listOf("Inessiivi", "puhuvassa / tekevässä", "puhuvissa / tekevissä"),
                    listOf("Elatiivi", "puhuvasta / tekevästä", "puhuvista / tekevistä"),
                    listOf("Illatiivi", "puhuvaan / tekevään", "puhuviin / tekeviin"),
                    listOf("Allatiivi", "puhuvalle / tekevälle", "puhuville / tekeville")
                ),
                footnoteVi = "Lưu ý: VA-partisiippi KHÔNG có K-P-T ở đuôi -va/-vä, và nguyên âm -a/-ä luôn RỤNG ở số nhiều (puhuvia, tulevia, tekeviä)!"
            )
        ),
        exceptionsVi = listOf(
            "**Tất cả động từ 6 nhóm đều tuân theo đúng 1 quy tắc 'he bỏ -t'** — KHÔNG có bất kỳ ngoại lệ hình thái nào! (Kể cả *olla → ovat → **oleva*** là ngoại lệ duy nhất vì *olla* có ngôi *he* bất quy tắc *ovat*, nên VA-partisiippi lấy từ thân *ole-* → **oleva**!).",
            "Lưu ý **oleva** dùng cực kỳ nhiều để rút gọn cụm vị trí: *pöydällä **oleva** kirja* (= *kirja, joka on pöydällä* = cuốn sách đang ở trên bàn)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Nukkuva** kissa on suloinen, mutta **haukkuva** koira on kovaääninen.", "Con mèo đang ngủ thật dễ thương, nhưng con chó đang sủa rất ồn.", "nukkua → nukkuva; haukkua → haukkuva."),
            GrammarRichExample("Dễ", "Pöydällä **oleva** kirja kuuluu **tulevalle** opettajallemme.", "Cuốn sách đang nằm trên bàn thuộc về giáo viên tương lai của chúng tôi.", "olla → oleva (ngoại lệ!); tulla → tulevalle (Allatiivi)."),
            GrammarRichExample("Trung bình", "Etsimme suomea ja englantia **puhuvaa** työntekijää **kasvavaan** yritykseemme.", "Chúng tôi đang tìm một nhân viên biết nói tiếng Phần Lan và tiếng Anh cho công ty đang phát triển của chúng tôi.", "etsiä + Part. (puhuvaa); Ill. (kasvavaan)."),
            GrammarRichExample("Trung bình", "Tampereella **asuvat** ystäväni tulevat käymään **tulevana** viikonloppuna.", "Những người bạn sống ở Tampere của tôi sẽ ghé chơi vào cuối tuần tới.", "Số nhiều 'asuvat'; Essiivi 'tulevana'."),
            GrammarRichExample("Khó", "Keskustassa **sijaitsevista** asunnoista maksetaan enemmän kuin lähiöissä **olevista** kodeista.", "Người ta trả nhiều tiền hơn cho các căn hộ nằm ở trung tâm so với nhà ở vùng ngoại ô.", "sijaita (VT5) → sijaitsevista (Elat. pl.); olla → olevista."),
            GrammarRichExample("Khó", "Jatkuvasti **muuttuvassa** työelämässä tarvitaan uutta **oppivia** ja joustavasti **ajattelevia** ammattilaisia.", "Trong môi trường làm việc không ngừng thay đổi, cần có những chuyên gia biết học cái mới và tư duy linh hoạt.", "muuttua → muuttuvassa; oppia → oppivia; ajatella → ajattelevia.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Pöydällä ova kirja.", "Pöydällä oleva kirja.", "olla là động từ duy nhất không lấy từ 'ovat' mà lấy từ thân 'ole-' → 'oleva'!"),
            GrammarMistakeItem("Suomea puhuvia opiskelija / Nukkuvat lapsi.", "Suomea puhuva opiskelija / Nukkuva lapsi.", "VA-partisiippi phải đồng dạng số ít/số nhiều và cách với danh từ phía sau!"),
            GrammarMistakeItem("Mies lukeva kirjaa.", "Kirjaa lukeva mies.", "Trong tiếng Phần Lan, định ngữ phân từ LUÔN đứng TRƯỚC danh từ chính (giống tính từ), không đứng sau như tiếng Anh 'a man reading a book'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "VA-partisiippi (chủ động hiện tại) vs. NUT-partisiippi (chủ động quá khứ)",
                differenceVi = "VA (*saapuva juna*) = hành động **ĐANG / SẮP** xảy ra (chuyến tàu đang/sắp đến). NUT (*saapunut juna*) = hành động **ĐÃ** xảy ra xong (chuyến tàu đã đến nơi).",
                exampleFi = "**Lähtevä** bussi (xe sắp chạy) ≠ **Lähtenyt** bussi (xe đã chạy rồi).",
                exampleVi = "Phân biệt thì ngay trên hình thức phân từ!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cụm phân từ dài (*Helsingissä asuva ystäväni*) ít dùng — người nói thường tách ra thành mệnh đề quan hệ *joka* (*mun kaveri, joka asuu Helsingis*). Tuy nhiên các tính từ VA ngắn như *tuleva, kiinnostava, sopiva, nukkuva* vẫn dùng hằng ngày.",
        registerPairs = listOf(
            "Helsingissä asuva ystäväni soitti." to "Mun kaveri, joka asuu Helsingis, soitti.",
            "Pöydällä oleva kirja on minun." to "Se kirja, mikä on pöydäl, on mun.",
            "Ensi viikolla alkava kurssi on täynnä." to "Se kurssi, joka alkaa ens viikol, on täynnä."
        ),
        memoryTipDetailedVi = "**Mẹo 'Chia HE rồi xóa -T = VA-partisiippi':** *he puhuvat → **puhuva**, he tekevät → **tekevä**, he valitsevat → **valitseva*** (chỉ nhớ duy nhất **olla → oleva**!). Nhớ đặt toàn bộ cụm phân từ đứng **TRƯỚC** danh từ!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Rút gọn dùng VA-partisiippi: 'Lapsi, joka leikkii pihalla, on iloinen.'", "Pihalla leikkivä lapsi on iloinen.", "leikkivät → leikkivä; đặt toàn cụm trước danh từ 'lapsi'."),
            GrammarSelfCheckItem("2. Rút gọn dùng VA-partisiippi: 'Tunnen opiskelijoita, jotka asuvat Oulussa.'", "Tunnen Oulussa asuvia opiskelijoita.", "asuvat → asuva → Part. pl. đồng dạng với 'opiskelijoita': asuvia!"),
            GrammarSelfCheckItem("3. Tạo VA-partisiippi cho: tehdä, olla, tavata, sijaita.", "tekevä / oleva / tapaava / sijaitseva", "tekevät→tekevä, olla→oleva (ngoại lệ), tapaavat→tapaava, sijaitsevat→sijaitseva.")
        )
    ),

    "nut_partisiippi_attribuutti" to GrammarFormulaDetail(
        formulaId = "nut_partisiippi_attribuutti",
        meaningAndUsageVi = """
            **NUT-partisiippi làm định ngữ (*Aktiivin 2. partisiippi: -nut/-nyt → thân -nee-*):** Ngoài chức năng tạo thì quá khứ phủ định & Perfekti (#35–#36), NUT-partisiippi còn đóng vai trò **tính từ chủ động mang nghĩa quá khứ / kết quả** ("đã làm...", "bị/trở nên..."), rút gọn cho mệnh đề ***joka + Imperfekti / Perfekti***!

            **Khi nào dùng:**
            • Bổ nghĩa trước danh từ: ***väsynyt** mies* (người đàn ông mệt mỏi), ***kokenut** lääkäri* (bác sĩ dày dạn kinh nghiệm), ***vanhentunut** passi* (hộ chiếu đã hết hạn), ***sulaneet** lumet* (tuyết đã tan), ***myöhästynyt** juna* (chuyến tàu bị trễ).
            • Rút gọn mệnh đề quan hệ quá khứ: *Suomeen **muuttanut** perhe* (= *perhe, joka on muuttanut Suomeen*), *kokeessa **onnistuneet** opiskelijat* (= *opiskelijat, jotka onnistuivat kokeessa*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tạo dạng gốc Nominatiivi số ít (-nut/-nyt / -lut/-lyt / -rut/-ryt / -sut/-syt)",
                detailVi = "• Tạo y hệt như trong Perfekti (#35–#36):\n  - *väsyä → **väsynyt***, *kokea → **kokenut***, *myöhästyä → **myöhästynyt***, *kuolla → **kuollut***, *nousta → **noussut***, *haluta → **halunnut***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · CHÚ Ý ĐỔI THÂN KHI BIẾN CÁCH: -nut/-nyt → thân -NEE- (số ít) và -NEI- (số nhiều)!",
                detailVi = "• **QUY TẮC VÀNG:** Ngoại trừ Nominatiivi sg. và Partitiivi sg. (*-nutta/-nyttä*), **TẤT CẢ các cách khác** đều đổi **-nut/-nyt → -nee-** (số ít) và **-nei-** (số nhiều)!\n  - *väsynyt* → Gen.: ***väsyneen*** | Part. sg.: ***väsynyttä*** | Iness. sg.: ***väsyneessä*** | Ill. sg.: ***väsyneeseen*** (-seen!)\n  - Số nhiều: Nom. pl.: ***väsyneet*** | Gen. pl.: ***väsyneiden*** | Part. pl.: ***väsyneitä*** | Iness. pl.: ***väsyneissä*** | Ill. pl.: ***väsyneisiin***!\n• Nhóm đồng hóa (-lut, -rut, -sut) đổi thành **-lee-, -ree-, -see-**:\n  - *kuollut → **kuolleen, kuollutta, kuolleet, kuolleita***\n  - *noussut → **nousseen, noussutta, nousseet, nousseita***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách đầy đủ NUT-partisiippi định ngữ (mẫu: kokenut = có kinh nghiệm; kuollut = đã chết)",
                headers = listOf("Cách", "Số ít (kokenut / kuollut)", "Số nhiều (kokeneet / kuolleet)"),
                rows = listOf(
                    listOf("Nominatiivi", "kokenut / kuollut", "kokeneet / kuolleet"),
                    listOf("Genetiivi", "kokeneen / kuolleen", "kokeneiden / kuolleiden"),
                    listOf("Partitiivi", "kokenutta / kuollutta (!)", "kokeneita / kuolleita"),
                    listOf("Inessiivi", "kokeneessa / kuolleessa", "kokeneissa / kuolleissa"),
                    listOf("Elatiivi", "kokeneesta / kuolleesta", "kokeneista / kuolleista"),
                    listOf("Illatiivi", "kokeneeseen / kuolleeseen", "kokeneisiin / kuolleisiin"),
                    listOf("Allatiivi", "kokeneelle / kuolleelle", "kokeneille / kuolleille")
                ),
                footnoteVi = "Chú ý Partitiivi số ít giữ nguyên -t + -ta/-tä (kokenutta, väsynyttä, kuollutta, noussutta) và Illatiivi số ít dùng đuôi -seen (kokeneeseen)!"
            )
        ),
        exceptionsVi = listOf(
            "**Các tính từ rất hay dùng thực chất là NUT-partisiippi:** *väsynyt* (mệt), *kokenut* (giàu kinh nghiệm), *kiinnostunut* (quan tâm), *innostunut* (hào hứng), *pettynyt* (thất vọng), *tottunut* (quen), *kyllästynyt* (chán), *hermostunut* (lo lắng/căng thẳng), *onnistunut* (thành công), *vanhentunut* (hết hạn/lỗi thời) — **TẤT CẢ đều biến cách theo thân -nee- / -nei-!**"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Väsynyt** matkustaja nukahti heti junassa.", "Người hành khách mệt mỏi đã ngủ thiếp đi ngay trên tàu.", "Nominatiivi số ít: väsynyt."),
            GrammarRichExample("Dễ", "Etsimme **kokenutta** ja **innostunutta** kokkia ravintolaamme.", "Chúng tôi đang tìm một đầu bếp giàu kinh nghiệm và nhiệt huyết cho nhà hàng.", "Partitiivi số ít: kokenutta, innostunutta."),
            GrammarRichExample("Trung bình", "**Myöhästyneen** junan takia emme ehtineet kokoukseen.", "Vì chuyến tàu bị trễ nên chúng tôi đã không kịp cuộc họp.", "Genetiivi (-nee- + -n): myöhästyneen."),
            GrammarRichExample("Trung bình", "Lapset keräsivät maasta **pudonneita** lehtiä ja **kuolleita** oksia.", "Lũ trẻ nhặt những chiếc lá đã rụng và cành cây khô dưới đất.", "Partitiivi số nhiều: pudonneita (pudota → pudonnut), kuolleita."),
            GrammarRichExample("Khó", "Keskustelin **Suomeen muuttaneen** opiskelijan kanssa hänen **onnistuneesta** työnhaustaan.", "Tôi đã trò chuyện với một sinh viên mới chuyển đến Phần Lan về quá trình tìm việc thành công của bạn ấy.", "Gen. (muuttaneen); Elat. (onnistuneesta)."),
            GrammarRichExample("Khó", "**Vanhentuneella** passilla ei pääse lentokoneeseen, joten soitin **kiireestä hermostuneelle** ystävälleni.", "Với hộ chiếu đã hết hạn thì không lên máy bay được, nên tôi đã gọi cho người bạn đang căng thẳng vì vội.", "Adess. (vanhentuneella); All. (hermostuneelle).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Puhuin kokenutin opettajan kanssa.", "Puhuin kokeneen opettajan kanssa.", "NUT-partisiippi đổi thân sang -nee- ở Genetiivi (kokeneen), KHÔNG gắn -in vào -nut!"),
            GrammarMistakeItem("Näin väsynytiä ihmisiä.", "Näin väsyneitä ihmisiä.", "Partitiivi số nhiều đổi thành -neita/-neitä (väsyneitä, kiinnostuneita, kokeneita)!"),
            GrammarMistakeItem("vanhentuneen passiin", "vanhentuneeseen passiin", "Illatiivi số ít của thân -nee- có nguyên âm dài nên dùng đuôi -seen (vanhentuneeseen)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "NUT-partisiippi (chủ động: tự nó đã...) vs. TU-partisiippi (bị động: bị người ta...)",
                differenceVi = "*Sulanut lumi* = tuyết **tự tan** (chủ động → NUT). *Suljettu ovi* = cánh cửa **bị ai đó đóng lại** (bị động → TU). *Pudonnut lehti* = lá tự rơi (NUT) ≠ *Ostettu kirja* = sách được mua (TU).",
                exampleFi = "**Palannut** kirje (lá thư tự quay về) ≠ **Lähetetty** kirje (lá thư được gửi đi).",
                exampleVi = "Xác định xem danh từ tự thực hiện hành động hay chịu tác động!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, các tính từ NUT thông dụng như *väsynyt, kokenut, vanhentunut, myöhästynyt* dùng rất nhiều (*väsyny, vanhentunu*, khi chia cách vẫn giữ **-nee-**: *väsyneitä, kokeneita*). Còn cụm định ngữ dài nhiều từ (*Suomeen muuttaneen perheen*) chủ yếu thuộc **kirjakieli**.",
        registerPairs = listOf(
            "Olen todella väsynyt." to "Mä oon tosi väsyny.",
            "He ovat kokeneita työntekijöitä." to "Ne on kokeneit työntekijöit.",
            "Suomeen muuttanut ystäväni tuli käymään." to "Mun kaveri, joka muutti Suomeen, tuli käymään."
        ),
        memoryTipDetailedVi = "**Mẹo 'NUT mở khóa sang -NEE-':** Cứ gặp tính từ/phân từ đuôi **-nut/-nyt/-lut/-sut** (*väsynyt, kokenut, kiinnostunut, kuollut*) mà cần chia cách → nhớ ngay 3 mốc: **Part. sg. = -nutta**, **các cách số ít khác = -nee-** (*kokeneen, kokeneeseen*), **số nhiều = -neet / -neita / -neissa**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Genetiivi sg., Partitiivi sg. và Partitiivi pl. cho 'väsynyt'.", "väsyneen / väsynyttä / väsyneitä", "Thân -nee- ở Gen., giữ -t + -tä ở Part. sg., -neitä ở Part. pl."),
            GrammarSelfCheckItem("2. Rút gọn dùng NUT-partisiippi: 'Juna, joka myöhästyi, saapui viimein.'", "Myöhästynyt juna saapui viimein.", "myöhästyä → myöhästynyt đặt trước 'juna'."),
            GrammarSelfCheckItem("3. Điền dạng đúng: 'Ostin auton ____ (luotettava) ja ____ (kokenut) myyjältä.'", "luotettavalta / kokeneelta", "Ablatiivi (-lta/-ltä): kokenut → kokeneelta.")
        )
    ),

    "tava_partisiippi_passiivi" to GrammarFormulaDetail(
        formulaId = "tava_partisiippi_passiivi",
        meaningAndUsageVi = """
            **TAVA-partisiippi bị động (*Passiivin 1. partisiippi: -tava/-tävä · -ttava/-ttävä*):** là phân từ bị động mang 3 sắc thái nghĩa cực kỳ hữu ích ở trình độ B1–B2:
            1. **Đang được / sẽ được (bị động hiện tại/tương lai):** ***myytävä** asunto* (căn hộ đang được rao bán), *huomenna **julkaistava** raportti* (báo cáo sẽ công bố ngày mai).
            2. **Cần phải / đáng để làm:** ***tehtävä** työ* (công việc cần phải làm), ***luettava** kirja* (cuốn sách cần/đáng đọc), *Tämä elokuva on **nähtävä**!* (Phim này nhất định phải xem!).
            3. **Có thể được (khả năng):** ***juotava** vesi* (nước uống được), ***syötävä** sieni* (nấm ăn được), ***luotettava** ystävä* (người bạn đáng tin cậy).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · CÔNG THỨC 100% KHÔNG NGOẠI LỆ: Lấy Bị động Quá khứ (-tiin), đổi -IIN → -AVA / -ÄVÄ!",
                detailVi = "• **Nhóm 1 (2 chữ t: -ttava/-ttävä):**\n  - *luettiin → **luettava***, *otettiin → **otettava***, *ostettiin → **ostettava***, *kirjoitettiin → **kirjoitettava***, *puhuttiin → **puhuttava***.\n• **Nhóm 2 (1 chữ t: -tava/-tävä):**\n  - *syötiin → **syötävä***, *juotiin → **juotava***, *tehtiin → **tehtävä***, *nähtiin → **nähtävä***, *myytiin → **myytävä***.\n• **Nhóm 3 (1 chữ t: -tava/-tävä):**\n  - *mentiin → **mentävä***, *tultiin → **tultava***, *pestiin → **pestävä***, *opiskeltiin → **opiskeltava***, *julkaistiin → **julkaistava***.\n• **Nhóm 4, 5, 6 (2 chữ t: -ttava/-ttävä):**\n  - *avattiin → **avattava***, *tavattiin → **tavattava***, *haluttiin → **haluttava***, *tarvittiin → **tarvittava***, *valittiin → **valittava***, *lämmettiin → **lämmettävä***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia đồng dạng với danh từ phía sau như tính từ -a/-ä bình thường",
                detailVi = "• **Số ít:** *myytävä asunto, myytävän asunnon, myytävää asuntoa, myytävässä asunnossa, myytävään asuntoon*.\n• **Số nhiều:** *myytävät asunnot, myytävien asuntojen, myytäviä asuntoja, myytävissä asunnoissa* (nguyên âm cuối *-a/-ä* rụng trước *-i-*!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo TAVA-partisiippi từ Bị động Quá khứ cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Bị động QK (-tiin)", "TAVA-partisiippi (-tava/-ttava)"),
                rows = listOf(
                    listOf("VT1 (2 tt)", "lukea / ostaa", "luettiin / ostettiin", "luettava / ostettava"),
                    listOf("VT2 (1 t)", "syödä / tehdä / myydä", "syötiin / tehtiin / myytiin", "syötävä / tehtävä / myytävä"),
                    listOf("VT3 (1 t)", "mennä / pestä / julkaista", "mentiin / pestiin / julkaistiin", "mentävä / pestävä / julkaistava"),
                    listOf("VT4 (2 tt)", "avata / varata / korjata", "avattiin / varattiin / korjattiin", "avattava / varattava / korjattava"),
                    listOf("VT5 (2 tt)", "tarvita / valita", "tarvittiin / valittiin", "tarvittava / valittava"),
                    listOf("VT6 (2 tt)", "lämmetä / paeta", "lämmettiin / paettiin", "lämmettävä / paettava")
                ),
                footnoteVi = "Mẹo nhanh: VT2 & VT3 luôn 1 chữ t (-tava/-tävä); VT1, 4, 5, 6 luôn 2 chữ t (-ttava/-ttävä)!"
            )
        ),
        exceptionsVi = listOf(
            "Nhiều từ TAVA đã trở thành **danh từ / tính từ độc lập siêu quen thuộc**: **tehtävä** (bài tập / nhiệm vụ — từ *tehdä*!), **nähtävyys** (điểm tham quan — từ *nähtävä*!), **luotettava** (đáng tin cậy), **mahtava** (tuyệt vời), **kamala / kauhistuttava** (kinh khủng), **vuokrattavana** (đang cho thuê), **myytävänä** (đang rao bán)!",
            "Cụm biển báo ở Phần Lan: *Asunto on **myytävänä*** (Căn hộ đang được bán — Essiivi!), *Pyörä on **vuokrattavana*** (Xe đạp đang cho thuê)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Onko tämä sieni **syötävä** ja onko vesi **juotavaa**?", "Nấm này có ăn được không và nước có uống được không?", "syödä → syötävä; juoda → juotavaa (Partitiivi cho chất lỏng)."),
            GrammarRichExample("Dễ", "Minulla on tänään vielä monta **tehtävää** ja yksi **luettava** kirja.", "Hôm nay tôi còn nhiều bài tập và một cuốn sách cần đọc.", "tehtävä (danh từ hóa từ TAVA); luettava."),
            GrammarRichExample("Trung bình", "Keskustassa on uusi **myytävä** asunto, ja vanha auto on **korjattava** ennen katsastusta.", "Ở trung tâm có một căn hộ mới đang rao bán, và chiếc xe cũ cần được sửa trước kỳ đăng kiểm.", "myytävä (đang bán); on korjattava (phải được sửa)."),
            GrammarRichExample("Trung bình", "Hän on erittäin **luotettava** kollega, ja meillä on ensi viikolla **ratkaistavia** ongelmia.", "Anh ấy là một đồng nghiệp cực kỳ đáng tin cậy, và tuần tới chúng tôi có những vấn đề cần giải quyết.", "luottaa → luotettava; ratkaista → ratkaistavia (Part. pl.)."),
            GrammarRichExample("Khó", "Huomenna **julkaistava** tutkimus käsittelee **rakennettavia** kouluja ja **tarvittavaa** rahoitusta.", "Nghiên cứu sẽ được công bố ngày mai bàn về các trường học sắp được xây và nguồn tài trợ cần thiết.", "julkaista → julkaistava; rakentaa → rakennettavia; tarvita → tarvittavaa."),
            GrammarRichExample("Khó", "Tämä museo on ehdottomasti **nähtävä** paikka, ja liput ovat **ostettavissa** myös verkosta.", "Bảo tàng này chắc chắn là nơi phải ghé xem, và vé cũng có thể mua trực tuyến.", "on nähtävä (đáng/phải xem); on ostettavissa (Iness. pl. = có sẵn để mua!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("luetava kirja / ostetava auto.", "luettava kirja / ostettava auto.", "VT1 và VT4–6 có 2 chữ t (-ttava/-ttävä) giống hệt bị động quá khứ (luettiin → luettava, ostettiin → ostettava)!"),
            GrammarMistakeItem("tehttävä työ / syöttävä ruoka.", "tehtävä työ / syötävä ruoka.", "VT2 và VT3 chỉ có 1 chữ t (-tava/-tävä): tehtiin → tehtävä, syötiin → syötävä, pestiin → pestävä!"),
            GrammarMistakeItem("tehty työ (khi muốn nói 'việc cần/sẽ làm')", "tehtävä työ (việc CẦN/SẼ làm) vs. tehty työ (việc ĐÃ làm xong).", "Đừng nhầm TAVA (chưa xong / cần làm / đang bán) với TU (đã hoàn thành / đã bán)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "TAVA-partisiippi (chưa/đang/cần làm) vs. TU-partisiippi (đã làm xong)",
                differenceVi = "*Myytävä talo* = ngôi nhà **đang rao bán** (chưa bán xong). *Myyty talo* = ngôi nhà **đã bán rồi**. *Pestävät vaatteet* = quần áo cần giặt ≠ *Pestyt vaatteet* = quần áo đã giặt sạch.",
                exampleFi = "**Korjattava** pyörä (xe cần sửa) ≠ **Korjattu** pyörä (xe đã sửa xong).",
                exampleVi = "Phân biệt siêu rõ giữa chưa xong (-tava) và đã xong (-tu)!"
            )
        ),
        registerComparisonVi = "Các dạng quen thuộc như *tehtävä, myytävänä, vuokrattavana, syötävä, juotava, luotettava, nähtävä* được dùng hàng ngày trong cả **puhekieli** lẫn **kirjakieli**. Các cụm bị động dài kiểu báo chí (*huomenna julkaistava raportti*) thuộc **kirjakieli**.",
        registerPairs = listOf(
            "Asunto on myytävänä." to "Asunto on myynnis / myytävänä.",
            "Tämä työ on tehtävä tänään." to "Tää työ täytyy tehä tänään.",
            "Onko tämä vesi juotavaa?" to "Onks tää vesi juotavaa?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Đổi -IIN thành -AVA/-ÄVÄ là ra TAVA!':** Lấy ngay bị động quá khứ bạn đã thuộc (*luettiin, tehtiin, pestiin, avattiin*), thay **-iin** bằng **-ava/-ävä** → *luettava, tehtävä, pestävä, avattava*! Nhớ luôn 3 nghĩa: **đang được · cần được · có thể được**.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo TAVA-partisiippi cho: ostaa, tehdä, pestä, korjata, tarvita.", "ostettava / tehtävä / pestävä / korjattava / tarvittava", "Từ -tiin đổi sang -ava/-ävä: VT1/4/5 có 2 tt, VT2/3 có 1 t."),
            GrammarSelfCheckItem("2. Phân biệt: 'pestävät astiat' vs. 'pestyt astiat'.", "pestävät astiat = bát đĩa cần/chờ rửa; pestyt astiat = bát đĩa đã rửa sạch.", "TAVA = chưa xong/cần làm; TU = đã hoàn thành."),
            GrammarSelfCheckItem("3. Điền dạng đúng: 'Etsimme ____ (vuokrata) asuntoa ja ____ (luottaa) vuokranantajaa.'", "vuokrattavaa / luotettavaa", "etsiä đòi Partitiivi: vuokrattava → vuokrattavaa, luotettava → luotettavaa.")
        )
    ),

    "tu_partisiippi_passiivi" to GrammarFormulaDetail(
        formulaId = "tu_partisiippi_passiivi",
        meaningAndUsageVi = """
            **TU-partisiippi bị động làm định ngữ (*Passiivin 2. partisiippi: -tu/-ty · -ttu/-tty*):** biến động từ thành **tính từ bị động mang nghĩa đã hoàn thành** ("đã được làm...", "đã bị..."), rút gọn cho mệnh đề bị động quá khứ ***joka on/oli + -ttu/-tu***!

            **Khi nào dùng:**
            • Bổ nghĩa trước danh từ: ***rakennettu** talo* (ngôi nhà đã được xây), ***pesty** paita* (chiếc áo đã được giặt), ***paistettu** lohi* (cá hồi chiên/nướng), ***keitetty** peruna* (khoai tây luộc), ***tunnettu** kirjailija* (nhà văn nổi tiếng), ***varattu** pöytä* (bàn đã đặt trước).
            • Rút gọn cụm bị động có trạng ngữ đi kèm: *Suomessa **tehty** tuote* (= *tuote, joka on tehty Suomessa*), *eilen **ostetut** kengät* (= *kengät, jotka ostettiin eilen*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tạo dạng gốc Nominatiivi số ít = Bị động Quá khứ (-tiin) đổi thành -TU / -TY!",
                detailVi = "• **VT1, 4, 5, 6 (2 chữ t: -ttu/-tty):** *ostettiin → **ostettu***, *luettiin → **luettu***, *kirjoitettiin → **kirjoitettu***, *avattiin → **avattu***, *varattiin → **varattu***, *valittiin → **valittu***.\n• **VT2, 3 (1 chữ t: -tu/-ty):** *tehtiin → **tehty***, *syötiin → **syöty***, *myytiin → **myyty***, *pestiin → **pesty***, *kuultiin → **kuultu***, *pantiin → **pantu***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · CỰC QUAN TRỌNG: Khi chia cách, TU-partisiippi ÁP DỤNG K-P-T THUẬN!",
                detailVi = "• Giống hệt danh từ đuôi *-u/-y*, khi đuôi cách đóng âm tiết (*-n, -t, -ssa, -sta, -lla, -lta, -lle, -ksi*), bậc K-P-T ở đuôi **-ttu/-tu** sẽ HẠ YẾU:\n  - **tt → t:** *ostettu → **ostetun, ostetussa, ostetut*** (nhưng Part./Ill. MẠNH: *ostettua, ostettuun, ostettuja*!)\n  - **t → d (sau nguyên âm):** *myyty → **myydyn, myydyssä, myydyt***; *syöty → **syödyn***\n  - **ht → hd:** *tehty → **tehdyn, tehdyssä, tehdyt*** (nhưng Part.: *tehtyä, tehtyjä*!)\n  - **lt → ll:** *kuultu → **kuullun, kuullut***; **nt → nn:** *pantu → **pannun***; **rt → rr:** *purra → purtu → **purrun***\n  - **st → st (KHÔNG đổi!):** *pesty → **pestyn, pestyssä, pestyt***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách TU-partisiippi (chú ý K-P-T thuận ở số ít & số nhiều!)",
                headers = listOf("Nom. sg.", "Gen. sg. (YẾU)", "Part. sg. (MẠNH)", "Iness. sg. (YẾU)", "Nom. pl. (YẾU) / Part. pl. (MẠNH)"),
                rows = listOf(
                    listOf("ostettu (tt→t)", "ostetun", "ostettua", "ostetussa", "ostetut / ostettuja"),
                    listOf("tunnettu (tt→t)", "tunnetun", "tunnettua", "tunnetussa", "tunnetut / tunnettuja"),
                    listOf("tehty (ht→hd)", "tehdyn", "tehtyä", "tehdyssä", "tehdyt / tehtyjä"),
                    listOf("myyty (t→d)", "myydyn", "myytyä", "myydyssä", "myydyt / myytyjä"),
                    listOf("pesty (st→st)", "pestyn", "pestyä", "pestyssä", "pestyt / pestyjä"),
                    listOf("kuultu (lt→ll)", "kuullun", "kuultua", "kuullussa", "kuullut / kuultuja")
                ),
                footnoteVi = "Mẹo kiểm tra nhanh: Partitiivi (sg. & pl.) và Illatiivi luôn MẠNH (ostettua, ostettuun, tehtyä, tehtyyn); còn Gen., Nom. pl., -ssa/-sta/-lla/-lta/-lle luôn YẾU (ostetun, ostetut, tehdyssä)!"
            )
        ),
        exceptionsVi = listOf(
            "Nhiều từ TU-partisiippi dùng như tính từ hàng ngày trong thực đơn & giao tiếp: **paistettu** (chiên/rán), **keitetty** (luộc), **savustettu** (hun khói), **pakastettu** (đông lạnh), **suosittu** (được ưa chuộng), **tunnettu** (nổi tiếng), **haluttu** (được săn đón), **kielletty** (bị cấm — *Pysäköinti kielletty!*), **sallittu** (được phép)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Syön lounaaksi **paistettua** lohta ja **keitettyjä** perunoita.", "Bữa trưa tôi ăn cá hồi áp chảo và khoai tây luộc.", "paistettu → paistettua (Part. sg. mạnh); keitetty → keitettyjä (Part. pl. mạnh)."),
            GrammarRichExample("Dễ", "Tämä on hyvin **tunnettu** ja **suosittu** ravintola.", "Đây là một nhà hàng rất nổi tiếng và được ưa chuộng.", "tuntea → tunnettu; suosia → suosittu."),
            GrammarRichExample("Trung bình", "Eilen **ostetut** kengät ovat mukavat, ja **pestyt** vaatteet kuivuvat parvekkeella.", "Đôi giày mua hôm qua rất êm, và quần áo đã giặt đang phơi ngoài ban công.", "ostetut (tt→t yếu!); pestyt (st không đổi)."),
            GrammarRichExample("Trung bình", "Olen ylpeä **tehdystä** työstä ja Suomessa **suunnitelluista** tuotteista.", "Tôi tự hào về công việc đã làm và những sản phẩm được thiết kế tại Phần Lan.", "tehty → tehdystä (ht→hd!); suunniteltu → suunnitelluista (lt→ll!)."),
            GrammarRichExample("Khó", "Asumme viime vuonna **remontoidussa** asunnossa, joka sijaitsee hyvin **hoidetussa** taloyhtiössä.", "Chúng tôi sống trong căn hộ vừa được sửa sang năm ngoái, nằm trong khu chung cư được bảo trì tốt.", "remontoitu → remontoidussa (t→d!); hoidettu → hoidetussa (tt→t!)."),
            GrammarRichExample("Khó", "Keskustelimme **valitun** johtajan kanssa kaikista **hyväksytyistä** ehdotuksista ja **sovituista** aikatauluista.", "Chúng tôi đã thảo luận với giám đốc mới được chọn về mọi đề xuất đã được thông qua và các lịch trình đã chốt.", "valittu → valitun; hyväksytty → hyväksytyistä; sovittu → sovituista.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Asun viime vuonna rakennettussa talossa.", "Asun viime vuonna rakennetussa talossa.", "TU-partisiippi áp dụng K-P-T thuận ở -ssa/-sta/-n/-t: rakennettu → rakennetussa (tt→t)!"),
            GrammarMistakeItem("Kiitos tehdyttä työtä / tehdyä työtä.", "Kiitos tehdystä työstä / Arvostan tehtyä työtä.", "Elatiivi hạ yếu (tehdystä), còn Partitiivi giữ MẠNH (tehtyä)!"),
            GrammarMistakeItem("Eilen ostettut kirjat.", "Eilen ostetut kirjat.", "Nominatiivi số nhiều (-t) đóng âm tiết nên phải hạ bậc: ostettu → ostetut (1 chữ t)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Suomessa tehty (TU-partisiippi, không nêu người làm) vs. Äidin tekemä (Agenttipartisiippi, NÊU RÕ người làm)",
                differenceVi = "Nếu KHÔNG nêu tên người thực hiện → dùng **TU-partisiippi** (*hyvin **tehty** kakku*, *eilen **leivottu** leipä*). Nếu NÊU RÕ ai là người làm → KHÔNG dùng TU-partisiippi mà dùng **Agenttipartisiippi -ma/-mä** (#85: ***äidin leipoma** leipä*)!",
                exampleFi = "Eilen **leivottu** kakku ≠ **Äidin** eilen **leipoma** kakku.",
                exampleVi = "Quy tắc cực quan trọng giúp không dịch 'baked by mom' sai thành 'äidiltä leivottu'!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, TU-partisiippi dùng rộng rãi y hệt **kirjakieli** (*paistettu kala, tunnettu laulaja, käytetty auto = xe cũ đã qua sử dụng, tehty työ*). Cụm *käytetty auto / käytetyt vaatteet* (đồ second-hand) là từ dùng hằng ngày ở Phần Lan!",
        registerPairs = listOf(
            "Ostin käytetyn polkupyörän." to "Mä ostin käytetyn pyörän.",
            "Tämä pöytä on varattu." to "Tää pöytä on varattu.",
            "Nämä vaatteet on jo pesty." to "Nää vaatteet on jo pesty."
        ),
        memoryTipDetailedVi = "**Mẹo 'TU đổi từ -TIIN · Biến cách nhớ hạ K-P-T':** Cắt *-tiin* thành **-ttu/-tu** (*ostettu, tehty, myyty, kuultu*), và khi gắn *-n, -t, -ssa, -lla* thì **hạ bậc** (*ostetun, ostetut, tehdyssä, myydyt, kuullun*) — y như danh từ *hattu → hatun*!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Genetiivi sg. và Nominatiivi pl. cho: 'ostettu', 'tehty', 'myyty'.", "ostetun / ostetut — tehdyn / tehdyt — myydyn / myydyt", "K-P-T thuận: tt→t, ht→hd, t→d."),
            GrammarSelfCheckItem("2. Chia Inessiivi sg. cho cụm 'hyvin suunniteltu kurssi' (khóa học được thiết kế tốt).", "hyvin suunnitellussa kurssissa", "suunniteltu có K-P-T thuận lt → ll → suunnitellussa!"),
            GrammarSelfCheckItem("3. Rút gọn dùng TU-partisiippi: 'Asunto, joka remontoitiin keväällä, on valoisa.'", "Keväällä remontoitu asunto on valoisa.", "remontoitiin → remontoitu đặt trước 'asunto'.")
        )
    ),

    "agenttipartisiippi_ma" to GrammarFormulaDetail(
        formulaId = "agenttipartisiippi_ma",
        meaningAndUsageVi = """
            **Agenttipartisiippi (Phân từ tác nhân — *Genetiivi / Hậu tố sở hữu + -ma/-mä*):** là cách đặc trưng và cực kỳ thanh lịch của tiếng Phần Lan để nói **"cái gì mà [AI ĐÓ] đã làm / đang làm"** — thay thế cho mệnh đề quan hệ ***joka + [Chủ ngữ cụ thể] + động từ***!

            **Vì sao tiếng Phần Lan cần Agenttipartisiippi:**
            • Bị động tiếng Phần Lan không có "by someone", nên muốn nói *"chiếc bánh **do mẹ nướng**"* hay *"cuốn sách **tôi viết**"* bằng 1 cụm danh từ ngắn gọn, ta BẮT BUỘC dùng **Agenttipartisiippi**:
              - ***äidin leipoma** kakku* (= *kakku, jonka äiti leipoi*)
              - *(minun) **kirjoittamani** kirja* (= *kirja, jonka minä kirjoitin*)
              - *hänen **ostamansa** auto* (= *auto, jonka hän osti*)
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tạo thân -ma/-mä = Lấy thân ngôi 'he' (bỏ -vat/-vät, LUÔN THÂN MẠNH!) + -ma / -mä",
                detailVi = "• Giống hệt thân MA-infinitiivi (#47): *leipovat → **leipoma***, *ostavat → **ostama***, *tekevät → **tekemä***, *näkevät → **näkemä***, *kirjoittavat → **kirjoittama***, *suunnittelevat → **suunnittelema***, *valitsevat → **valitsema***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Đặt TÁC NHÂN (người làm) ở Genetiivi phía trước — HOẶC gắn hậu tố sở hữu nếu là ĐẠI TỪ!",
                detailVi = "• **Tác nhân là DANH TỪ / TÊN RIÊNG:** chỉ để ở Genetiivi phía trước, KHÔNG gắn hậu tố sở hữu vào *-ma/-mä*!\n  - ***äidin** leipoma kakku*, ***Mikan** ostama pyörä*, ***Alvar Aallon** suunnittelema rakennus*, ***opiskelijoiden** tekemä esitys*.\n• **Tác nhân là ĐẠI TỪ NHÂN XƯNG (minun, sinun, hänen, meidän, teidän, heidän):** **BẮT BUỘC gắn hậu tố sở hữu** vào cuối phân từ *-ma/-mä*! (Ngôi 1 & 2 có thể bỏ đại từ đứng trước):\n  - *(minun) **ostamani** auto*, *(sinun) **lähettämäsi** viesti*, ***hänen tekemänsä** ruoka*, *(meidän) **valitsemamme** hotelli*, *(teidän) **suosittelemanne** ravintola*, ***heidän rakentamansa** talo*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chia đồng dạng phân từ -ma/-mä với DANH TỪ ĐỨNG SAU (cách + số)!",
                detailVi = "• Khi có cách + hậu tố sở hữu, gắn **CÁCH TRƯỚC, HẬU TỐ SỞ HỮU SAU**:\n  - *Syön **äidin leipomaa** kakkua.* (Part. sg.)\n  - *Asun **(minun) ostamassani** talossa.* (Iness. sg. + -ni!)\n  - *Pidän **hänen kirjoittamistaan** kirjoista.* (Elat. pl. + -an!)\n  - *Kiitos **lähettämästäsi** viestistä!* (Elat. sg. + -si!)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Agenttipartisiippi với Đại từ (6 ngôi) & Danh từ (mẫu: tekemä = do ... làm)",
                headers = listOf("Tác nhân", "Nominatiivi sg.", "Partitiivi sg.", "Inessiivi sg. / Elatiivi pl."),
                rows = listOf(
                    listOf("äiti (danh từ)", "äidin tekemä", "äidin tekemää", "äidin tekemässä / tekemistä"),
                    listOf("minä", "(minun) tekemäni", "tekemääni", "tekemässäni / tekemistäni"),
                    listOf("sinä", "(sinun) tekemäsi", "tekemääsi", "tekemässäsi / tekemistäsi"),
                    listOf("hän / he", "hänen / heidän tekemänsä", "tekemäänsä", "tekemässään / tekemistään"),
                    listOf("me", "(meidän) tekemämme", "tekemäämme", "tekemässämme / tekemistämme"),
                    listOf("te", "(teidän) tekemänne", "tekemäänne", "tekemässänne / tekemistänne")
                ),
                footnoteVi = "Cẩn thận: Agenttipartisiippi CHỈ dùng được cho ngoại động từ (có tân ngữ trực tiếp: tehdä, ostaa, lukea, kirjoittaa, lähettää...), KHÔNG dùng cho nội động từ như 'tulla, mennä, nukkua'!"
            )
        ),
        exceptionsVi = listOf(
            "Một câu cực đẹp cho email YKI B1–B2: ***Kiitos lähettämästäsi viestistä!*** (Cảm ơn vì tin nhắn bạn đã gửi!) hoặc ***Kiitos antamastanne palautteesta!*** (Cảm ơn vì góp ý quý vị đã gửi!).",
            "Nhớ quy tắc hậu tố sở hữu (#27): ở Nominatiivi sg., Genetiivi sg. và Nominatiivi pl., *-n* và *-t* rụng trước hậu tố sở hữu nên *ostamani* dùng cho cả 3 dạng (*ostamani kirja, ostamani kirjan, ostamani kirjat*)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Äidin leipoma** pulla on aina parasta!", "Bánh ngọt do mẹ nướng lúc nào cũng ngon nhất!", "Danh từ tác nhân ở Genetiivi (äidin) + leipoma."),
            GrammarRichExample("Dễ", "Kiitos **lähettämästäsi** viestistä ja **antamastasi** avusta!", "Cảm ơn vì tin nhắn bạn đã gửi và sự giúp đỡ bạn đã dành cho!", "Elatiivi + -si: lähettämästäsi, antamastasi."),
            GrammarRichExample("Trung bình", "Tämä on Alvar Aallon **suunnittelema** rakennus ja hänen **piirtämänsä** tuoli.", "Đây là tòa nhà do Alvar Aalto thiết kế và chiếc ghế do ông ấy vẽ mẫu.", "Danh từ (Aallon suunnittelema) vs. đại từ (hänen piirtämänsä)."),
            GrammarRichExample("Trung bình", "Pidän todella paljon **suosittelemastasi** ravintolasta ja **ystäväni tekemästä** ruoasta.", "Tôi rất thích nhà hàng bạn đã gợi ý và đồ ăn do bạn tôi nấu.", "suositella → suosittelemastasi; tehdä → tekemästä."),
            GrammarRichExample("Khó", "Asumme **vanhempieni rakentamassa** talossa, ja luen juuri **hänen kirjoittamiaan** artikkeleita.", "Chúng tôi sống trong ngôi nhà do bố mẹ tôi xây, và tôi đang đọc những bài báo do anh ấy viết.", "Iness. sg. (rakentamassa); Part. pl. + ngôi 3 (kirjoittamiaan)."),
            GrammarRichExample("Khó", "Olemme tyytyväisiä **meidän valitsemaamme** ratkaisuun emmekä kadu **tekemiämme** päätöksiä.", "Chúng tôi hài lòng với giải pháp chúng tôi đã chọn và không hối hận về những quyết định chúng tôi đã đưa ra.", "Ill. sg. + -mme (valitsemaamme); Part. pl. + -mme (tekemiämme).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minun ostama auto on punainen.", "Minun ostamani auto on punainen.", "Khi tác nhân là ĐẠI TỪ NHÂN XƯNG (minun, sinun, hänen...), trong kirjakieli BẮT BUỘC phải gắn hậu tố sở hữu vào phân từ (ostamani)!"),
            GrammarMistakeItem("Äidin leipomansa kakku.", "Äidin leipoma kakku.", "Ngược lại, khi tác nhân là DANH TỪ / TÊN RIÊNG (äidin, Mikan), KHÔNG gắn hậu tố sở hữu -nsa vào phân từ!"),
            GrammarMistakeItem("Äidin tehmä ruoka / Hänen lukeman kirja.", "Äidin tekemä ruoka / Hänen lukemansa kirja.", "1) Lấy từ thân ngôi 'he' (tekevät → tekemä); 2) Đồng dạng Nom. sg. + hậu tố sở hữu (lukemansa, không thừa -n).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Agenttipartisiippi (äidin ostama kirja) vs. Mệnh đề joka (kirja, jonka äiti osti)",
                differenceVi = "Nghĩa hoàn toàn đồng nhất! Trong văn viết trang trọng, báo chí, học thuật và email YKI B2, Agenttipartisiippi gọn và mượt hơn hẳn mệnh đề *joka* dài dòng.",
                exampleFi = "Kirja, **jonka luin** eilen = Eilen **lukemani** kirja.",
                exampleVi = "Thử tập biến đổi qua lại giữa 2 dạng này sẽ nâng tầm viết B2 rất nhanh!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, người Phần Lan dùng Agenttipartisiippi khá thường xuyên ở dạng ngắn nhưng **bỏ hậu tố sở hữu** (*mun ostama auto, sun lähettämä viesti, sen tekemä ruoka*) — nhưng trong **kirjakieli / thi YKI** nhớ giữ đủ hậu tố sở hữu!",
        registerPairs = listOf(
            "Minun ostamani puhelin on rikki." to "Mun ostama puhelin on rikki.",
            "Kiitos lähettämästäsi viestistä!" to "Kiitti sun lähettämäst viestist!",
            "Hänen tekemänsä kakku oli hyvää." to "Sen tekemä kakku oli hyvää."
        ),
        memoryTipDetailedVi = "**Mẹo 'Tên người = Gen. + -ma | Đại từ = (Gen.) + -ma + SỞ HỮU':** ***äidin** leipoma* (không sở hữu) ↔ *(minun) leipoma**ni*** (có sở hữu!). Luôn lấy thân ngôi **he** (*tekevät → tekemä, ostavat → ostama*) rồi chia cách giống tính từ!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Rút gọn dùng Agenttipartisiippi: 'Kahvi, jonka isä keitti, on kuumaa.'", "Isän keittämä kahvi on kuumaa.", "isä → isän (Gen.) + keittävät → keittämä."),
            GrammarSelfCheckItem("2. Rút gọn dùng Agenttipartisiippi: 'Pidän kirjasta, jonka sinä suosittelit.'", "Pidän suosittelemastasi kirjasta. (hoặc: sinun suosittelemastasi kirjasta)", "suosittelevat → suosittelema + Elatiivi (-sta) + -si!"),
            GrammarSelfCheckItem("3. Sửa lỗi sai (kirjakieli): 'Hänen ostama talo on vanha.'", "Hänen ostamansa talo on vanha.", "Tác nhân là đại từ 'hänen' → bắt buộc gắn hậu tố sở hữu -nsa vào phân từ.")
        )
    ),

    "maton_partisiippi" to GrammarFormulaDetail(
        formulaId = "maton_partisiippi",
        meaningAndUsageVi = """
            **Phân từ phủ định (*Kieltopartisiippi: -maton / -mätön*):** biến một động từ thành **tính từ mang nghĩa phủ định** ("chưa được làm / không làm / không thể làm được") — vừa là dạng phủ định của VA-partisiippi, TAVA-partisiippi, TU-partisiippi lẫn Agenttipartisiippi!

            **3 sắc thái nghĩa phổ biến nhất:**
            1. **Chưa được làm:** ***maksamaton** lasku* (hóa đơn chưa thanh toán), ***tekemätön** työ* (công việc chưa làm), ***lukematon** viesti* (tin nhắn chưa đọc), ***pesemättömät** astiat* (bát đĩa chưa rửa).
            2. **Không thể ... được:** ***uskomaton** tarina* (câu chuyện khó tin / không thể tin nổi), ***unohtumaton** matka* (chuyến đi khó quên), ***mahdoton / korvaamaton** (không thể thay thế)*.
            3. **Không / lạ (đặc tính):** ***tuntematon** ihminen* (người lạ / vô danh), ***odottamaton** uutinen* (tin tức bất ngờ), ***näkymätön*** (vô hình), ***kuulumaton***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân ngôi 'he' (bỏ -vat/-vät, LUÔN THÂN MẠNH!) + -maton / -mätön",
                detailVi = "• Có a, o, u → **-maton**: *maksaa → **maksamaton***, *lukea → **lukematon***, *uskoa → **uskomaton***, *tuntea → **tuntematon***, *odottaa → **odottamaton***, *unohtua → **unohtumaton***, *siivota → **siivoamaton***.\n• Chỉ có ä, ö, y, e, i → **-mätön**: *tehdä → **tekemätön***, *nähdä → **näkemätön***, *pestä → **pesemätön***, *tietää → **tietämätön***, *kestää → **kestämätön***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · BIẾN CÁCH VỚI K-P-T NGƯỢC (t → tt): -maton → thân -MATTOMA- / -MÄTTÖMÄ-!",
                detailVi = "• **QUY TẮC QUAN TRỌNG:** Giống mọi tính từ đuôi *-ton/-tön* (*työtön → työttömän*), **-maton/-mätön** có K-P-T ngược **t → tt**!\n  - Số ít: *tekemätön* (Nom.), ***tekemättömän*** (Gen.), ***tekemätöntä*** (Part. sg. — giữ 1 t!), ***tekemättömässä*** (Iness.), ***tekemättömään*** (Ill.).\n  - Số nhiều: ***tekemättömät*** (Nom. pl.), ***tekemättömien*** (Gen. pl.), ***tekemättömiä*** (Part. pl. — 2 tt!), ***tekemättömissä*** (Iness. pl.)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách phân từ -maton / -mätön (mẫu: maksamaton, tekemätön)",
                headers = listOf("Cách", "Số ít (maksamaton / tekemätön)", "Số nhiều (maksamattomat / tekemättömät)"),
                rows = listOf(
                    listOf("Nominatiivi", "maksamaton / tekemätön", "maksamattomat / tekemättömät"),
                    listOf("Genetiivi", "maksamattoman / tekemättömän", "maksamattomien / tekemättömien"),
                    listOf("Partitiivi", "maksamatonta / tekemätöntä (!)", "maksamattomia / tekemättömiä"),
                    listOf("Inessiivi", "maksamattomassa / tekemättömässä", "maksamattomissa / tekemättömissä"),
                    listOf("Elatiivi", "maksamattomasta / tekemättömästä", "maksamattomista / tekemättömistä"),
                    listOf("Illatiivi", "maksamattomaan / tekemättömään", "maksamattomiin / tekemättömiin")
                ),
                footnoteVi = "Cũng có thể kết hợp tác nhân ở Genetiivi giống Agenttipartisiippi: 'minun lukematon kirjani' / 'kenenkään tietämätön salaisuus'."
            )
        ),
        exceptionsVi = listOf(
            "Một số tính từ -maton/-mätön thông dụng đã có trạng từ *-sti* đi kèm theo thân mạnh: *uskomattoman* (cực kỳ/không ngờ: *uskomattoman hyvä* = ngon không thể tin nổi!), *odottamattomasti* (bất ngờ), *väsymättömästi* (không biết mệt mỏi).",
            "Chú ý đừng nhầm **-maton** (tính từ đứng trước danh từ: ***maksamaton** lasku*) với **-matta** (trạng ngữ MA-infinitiivi Abessiivi #93: *Lasku jäi **maksamatta***)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Pöydällä on kaksi **maksamatonta** laskua ja paljon **lukemattomia** viestejä.", "Trên bàn có hai hóa đơn chưa trả và rất nhiều tin nhắn chưa đọc.", "Sau số 2 → Part. sg. (maksamatonta, 1 t); sau paljon → Part. pl. (lukemattomia, 2 tt!)."),
            GrammarRichExample("Dễ", "Lapin-matka oli aivan **unohtumaton** ja revontulet olivat **uskomattoman** kauniita!", "Chuyến đi Lapland thật khó quên và cực quang đẹp đến khó tin!", "unohtua → unohtumaton; uskomattoman (Gen. làm trạng từ mức độ)."),
            GrammarRichExample("Trung bình", "Keittiössä on vielä **pesemättömiä** astioita ja **tekemättömiä** kotitöitä.", "Trong bếp vẫn còn bát đĩa chưa rửa và việc nhà chưa làm.", "pestä → pesemättömiä; tehdä → tekemättömiä."),
            GrammarRichExample("Trung bình", "En yleensä vastaa **tuntemattomiin** puhelinnumeroihin.", "Tôi thường không nghe máy từ các số điện thoại lạ.", "tuntea → tuntematon → Ill. pl. 'tuntemattomiin'."),
            GrammarRichExample("Khó", "Saimme **odottamattoman** uutisen, ja tilanne tuntui aluksi täysin **kestämättömältä**.", "Chúng tôi nhận được một tin bất ngờ, và ban đầu tình hình có vẻ hoàn toàn không chịu nổi.", "odottamattoman (Gen.); kestämättömältä (Abl. sau tuntua)."),
            GrammarRichExample("Khó", "Hän työskentelee **väsymättömästi** eikä pelkää astua **tuntemattomaan** tulevaisuuteen.", "Cô ấy làm việc không biết mệt mỏi và không ngại bước vào tương lai chưa biết trước.", "väsymättömästi (-sti); tuntemattomaan (Ill. sg.).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minulla on paljon tekemätömiä töitä.", "Minulla on paljon tekemättömiä töitä.", "Khi biến cách, -maton/-mätön áp dụng K-P-T ngược t → tt: tekemättömiä (2 chữ t)!"),
            GrammarMistakeItem("Hän on tehmätön / nähmätön.", "tehtävä on tekemätön / näkymätön.", "Phải lấy từ thân ngôi 'he' (tekevät → tekemätön, näkyvät → näkymätön)!"),
            GrammarMistakeItem("maksamatta lasku", "maksamaton lasku / Lasku on maksamatta.", "Đứng TRƯỚC danh từ luôn dùng tính từ -maton/-mätön (maksamaton lasku); đứng SAU 'olla / jäädä' dùng -matta/-mättä (Lasku on maksamatta)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "maksamaton lasku (-maton: tính từ) vs. Lasku on maksamatta (-matta: trạng ngữ)",
                differenceVi = "Cùng gốc từ nhưng vai trò khác nhau: **-maton/-mätön** là tính từ (chia đầy đủ cách & số trước danh từ); **-matta/-mättä** là MA-infinitiivi Abessiivi bất biến đứng sau động từ (*jäädä/olla maksamatta*).",
                exampleFi = "Pöydällä on **maksamaton** lasku. = Lasku on vielä **maksamatta**.",
                exampleVi = "Hai cách nói cực tự nhiên và hay được hỏi song song ở B1–B2!"
            )
        ),
        registerComparisonVi = "Các tính từ **-maton/-mätön** rất phổ biến trong cả **puhekieli** lẫn **kirjakieli** (*uskomaton, unohtumaton, tuntematon, siivoamaton, pesemättömät astiat*), chỉ rút gọn nhẹ âm cuối khi nói nhanh (*uskomatont, tuntemattomii*).",
        registerPairs = listOf(
            "Tämä on aivan uskomatonta!" to "Tää on ihan uskomatont!",
            "En vastaa tuntemattomiin numeroihin." to "Mä en vastaa tuntemattomii numeroihin.",
            "Meillä on vielä tekemättömiä töitä." to "Meil on viel tekemättömii töit."
        ),
        memoryTipDetailedVi = "**Mẹo 'Thân HE + -MATON · Chia cách nhân đôi TT':** Lấy thân ngôi *he* (*tekevät → tekemätön, uskovat → uskomaton, tuntevat → tuntematon*), và nhớ mọi dạng chia cách (trừ Nom. sg. và Part. sg.) đều bung thành **-mattoma- / -mättömä-** với **2 chữ t**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo phân từ -maton/-mätön từ: lukea, tehdä, pestä, unohtua.", "lukematon / tekemätön / pesemätön / unohtumaton", "Từ thân ngôi he (bỏ -vat/-vät) + -maton/-mätön."),
            GrammarSelfCheckItem("2. Chia Genetiivi sg., Partitiivi sg. và Partitiivi pl. cho 'tuntematon' (xa lạ).", "tuntemattoman / tuntematonta / tuntemattomia", "K-P-T ngược t→tt ở Gen. và Part. pl.; giữ 1 t ở Part. sg."),
            GrammarSelfCheckItem("3. Chọn '-maton' hay '-matta': 'Keittiössä on ____ (pestä) astioita, koska ne jäivät eilen ____ (pestä).'", "pesemättömiä / pesemättä", "Định ngữ trước danh từ số nhiều → pesemättömiä; sau 'jäivät' → pesemättä.")
        )
    ),

    "olla_tava_taytyy_rakenne" to GrammarFormulaDetail(
        formulaId = "olla_tava_taytyy_rakenne",
        meaningAndUsageVi = """
            **Cấu trúc bắt buộc trang trọng *Genetiivi + on + TAVA-partisiippi*:** Là phiên bản **trang trọng, văn viết, báo chí và YKI B2** có nghĩa tương đương với ***täytyy / pitää + nguyên mẫu*** ("phải làm gì / cần phải làm gì").

            **So sánh nhanh:**
            • Văn thường (A2–B1): *Minun **täytyy lähteä** nyt.*
            • Văn trang trọng (B2): *Minun **on lähdettävä** nyt.*
            • Không có chủ ngữ (quy tắc chung / ngôi 0): *Asia **on selvitettävä** heti* (= *Asia täytyy selvittää heti* = Vấn đề cần được làm rõ ngay).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chủ thể chia ở Genetiivi + 'olla' LUÔN ở ngôi 3 SỐ ÍT (on / oli / olisi / on ollut)",
                detailVi = "• **Hiện tại:** *Minun / Sinun / Hänen / Meidän / Teidän / Heidän **on** + TAVA-partisiippi*.\n• **Quá khứ:** *Minun **oli** + TAVA-partisiippi* (= *Minun täytyi...*).\n• **Điều kiện (lời khuyên lịch sự):** *Meidän **olisi** + TAVA-partisiippi* (= *Meidän pitäisi...*).\n• **Perfekti:** *Minun **on ollut** + TAVA-partisiippi* (= *Minun on täytynyt...*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Động từ chính chia sang TAVA-partisiippi (đổi -tiin → -tava/-tävä, -ttava/-ttävä)",
                detailVi = "• *lähteä → lähdettiin → **lähdettävä*** (*Minun on lähdettävä*)\n• *mennä → mentiin → **mentävä*** (*Meidän on mentävä*)\n• *tehdä → tehtiin → **tehtävä*** (*Hänen on tehtävä päätös*)\n• *muistaa → muistettiin → **muistettava*** (*On muistettava, että...* = Phải nhớ rằng...)\n• *huomioida → huomioitiin → **huomioitava*** (*On huomioitava...* = Cần lưu ý rằng...)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chú ý tân ngữ & dạng phủ định!",
                detailVi = "• **Tân ngữ toàn phần số ít:** dùng **Nominatiivi KHÔNG -n** (*Minun on maksettava **lasku***, *Meidän on ostettava **uusi auto*** — giống hệt sau *täytyy*!). Đại từ nhân xưng dùng **-t** (*Minun on tavattava **hänet***).\n• **Phủ định:** Trong thực tế, nếu muốn nói *'không cần phải'*, người Phần Lan đổi sang ***ei tarvitse + A-infinitiivi*** (*Minun ei tarvitse lähteä*)! Cấu trúc *ei ole + TAVA* rất hiếm và mang nghĩa *'không thể / không nên / không phải'* (*Sitä ei ole unohdettava* = Không được quên điều đó)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu 6 ngôi: täytyy (B1) vs. on + TAVA-partisiippi (B2)",
                headers = listOf("Ngôi (Genetiivi)", "Cách nói thường (täytyy)", "Cách trang trọng (on + TAVA)"),
                rows = listOf(
                    listOf("minun", "Minun täytyy lähteä.", "Minun on lähdettävä."),
                    listOf("sinun", "Sinun pitää lukea kirja.", "Sinun on luettava kirja."),
                    listOf("hänen", "Hänen täytyi tehdä työ.", "Hänen oli tehtävä työ."),
                    listOf("meidän", "Meidän pitäisi päättää.", "Meidän olisi päätettävä."),
                    listOf("teidän", "Teidän täytyy odottaa.", "Teidän on odotettava."),
                    listOf("heidän", "Heidän täytyy muuttaa.", "Heidän on muutettava."),
                    listOf("(Ngôi 0 — chung)", "Täytyy muistaa, että...", "On muistettava, että...")
                ),
                footnoteVi = "Cụm vàng lập luận YKI B2: 'On muistettava, että...' (Cần nhớ rằng...), 'On kuitenkin huomattava, että...' (Tuy nhiên cần lưu ý rằng...)."
            )
        ),
        exceptionsVi = listOf(
            "**Với nội động từ (như *olla, tulla, mennä, lähteä*):** tuy không có thể bị động thực sự về nghĩa, chúng VẪN có TAVA-partisiippi (*oltava, tultava, mentävä, lähdettävä*) dùng cực nhiều trong cấu trúc này: ***Minun on oltava** ajoissa!* (Tôi phải có mặt đúng giờ!), ***Sinun on tultava** mukaan!* (Bạn phải đi cùng!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Anteeksi, **minun on lähdettävä** nyt kotiin.", "Xin lỗi, bây giờ tôi phải về nhà rồi.", "lähteä → lähdettävä (= minun täytyy lähteä)."),
            GrammarRichExample("Dễ", "**Meidän on tehtävä** tämä työ loppuun tänään.", "Hôm nay chúng tôi phải làm xong công việc này.", "tehdä → tehtävä; tân ngữ Nom. 'tämä työ'."),
            GrammarRichExample("Trung bình", "**On muistettava**, että kielitaito kehittyy vain harjoittelemalla.", "Cần phải nhớ rằng kỹ năng ngôn ngữ chỉ phát triển nhờ luyện tập.", "Ngôi 0 rất hay dùng trong bài luận B2!"),
            GrammarRichExample("Trung bình", "Eilen **hänen oli mentävä** lääkäriin, vaikka hänellä oli kiire.", "Hôm qua anh ấy đã phải đi khám bác sĩ dù anh ấy rất bận.", "Quá khứ: oli mentävä (= täytyi mennä)."),
            GrammarRichExample("Khó", "**On kuitenkin huomattava**, että **meidän olisi tehtävä** päätös ennen perjantaita.", "Tuy nhiên cần phải lưu ý rằng chúng ta nên đưa ra quyết định trước thứ Sáu.", "On huomattava + olisi tehtävä (Konditionaali)."),
            GrammarRichExample("Khó", "Jos haluat onnistua, **sinun on oltava** kärsivällinen ja **sinun on uskallettava** puhua suomea.", "Nếu bạn muốn thành công, bạn phải kiên nhẫn và phải dám nói tiếng Phần Lan.", "olla → on oltava; uskaltaa → on uskallettava.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minä olen lähdettävä nyt.", "Minun on lähdettävä nyt.", "Chủ ngữ PHẢI ở Genetiivi (minun) và 'olla' LUÔN ở ngôi 3 số ít 'on'!"),
            GrammarMistakeItem("Minun on maksettava laskun.", "Minun on maksettava lasku.", "Tân ngữ toàn phần số ít trong cấu trúc bắt buộc KHÔNG có đuôi -n (dùng Nominatiivi 'lasku')!"),
            GrammarMistakeItem("Minun ei ole mentävä (khi ý là 'Tôi không cần phải đi').", "Minun ei tarvitse mennä.", "Để diễn tả 'không cần phải', hãy luôn dùng 'ei tarvitse + nguyên mẫu'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Minun täytyy mennä vs. Minun on mentävä",
                differenceVi = "Nghĩa 100% giống nhau! *täytyy / pitää* dùng trong giao tiếp hàng ngày; *on + TAVA* mang sắc thái chín chắn, trang trọng, giúp tránh lặp chữ *täytyy* liên tục trong bài luận YKI B2.",
                exampleFi = "Meidän **täytyy** säästää energiaa. = Meidän **on säästettävä** energiaa.",
                exampleVi = "Xen kẽ cả hai cấu trúc sẽ giúp bài viết B2 của bạn cực kỳ ấn tượng!"
            )
        ),
        registerComparisonVi = "Cấu trúc **Genetiivi + on + TAVA** chủ yếu thuộc **kirjakieli** (tin tức, bài luận, văn bản hành chính), nhưng câu ngắn ***Mun on pakko / Mun on mentävä*** cũng rất hay được dùng cả trong **puhekieli** khi nói lời chào tạm biệt (*Mun on nyt mentävä, moi!*).",
        registerPairs = listOf(
            "Minun on nyt lähdettävä." to "Mun on nyt lähettävä / Mun täytyy nyt lähtee.",
            "Meidän olisi tehtävä päätös." to "Meidän pitäis tehä päätös.",
            "On muistettava, että aika on rajallinen." to "Pitää muistaa, et aikaa ei oo loputtomasti."
        ),
        memoryTipDetailedVi = "**Mẹo 'Cứ thấy TÄYTYY trong bài viết B2 → thử đổi 1–2 câu sang ON + TAVA!':** Chủ ngữ giữ nguyên **Genetiivi** (*Minun, Meidän*), đổi **täytyy → on** (hoặc *täytyi → oli*, *pitäisi → olisi*), và đổi động từ sang **TAVA-partisiippi** (*lähteä → lähdettävä, tehdä → tehtävä, olla → oltava*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Viết lại sang cấu trúc B2 (on + TAVA): 'Meidän täytyy ostaa uusi tietokone.'", "Meidän on ostettava uusi tietokone.", "täytyy → on; ostaa → ostettava; giữ nguyên tân ngữ Nom. 'uusi tietokone'."),
            GrammarSelfCheckItem("2. Viết lại sang cấu trúc B2 (olisi + TAVA): 'Sinun pitäisi nukkua enemmän.'", "Sinun olisi nukuttava enemmän.", "pitäisi → olisi; nukkua → nukuttiin → nukuttava."),
            GrammarSelfCheckItem("3. Dịch câu mở lập luận YKI B2: 'Cần phải nhớ rằng (muistaa) mọi người đều mắc lỗi.'", "On muistettava, että kaikki tekevät virheitä.", "Ngôi 0: On muistettava, että...")
        )
    ),

    "lauseenvastike_tessa" to GrammarFormulaDetail(
        formulaId = "lauseenvastike_tessa",
        meaningAndUsageVi = """
            **Mệnh đề rút gọn đồng thời — E-infinitiivi Inessiivi (*-essa / -essä*):** diễn tả hai hành động **xảy ra CÙNG MỘT LÚC ("trong khi / khi đang...")**, thay thế gọn gàng cho mệnh đề phụ ***kun + động từ*** trong văn viết chuẩn, báo chí và YKI B2!

            **2 kiểu chủ ngữ cực kỳ rõ ràng:**
            1. **CÙNG chủ ngữ** với mệnh đề chính → gắn **Hậu tố sở hữu** trực tiếp vào *-essa/-essä*:
               - ***Syödessäni** luen lehteä.* (= *Kun syön, luen lehteä.* — Trong lúc ăn tôi đọc báo.)
               - *Hän kuunteli musiikkia **ajaessaan**.* (= *...kun hän ajoi.* — Anh ấy nghe nhạc trong lúc lái xe.)
            2. **KHÁC chủ ngữ** với mệnh đề chính → đặt chủ ngữ đó ở **Genetiivi** phía trước (KHÔNG hậu tố sở hữu trừ khi là đại từ!):
               - ***Äidin tullessa** kotiin lapset nukkuivat.* (= *Kun äiti tuli kotiin...* — Khi mẹ về đến nhà thì lũ trẻ đang ngủ.)
               - ***Sään parantuessa** lähdemme retkelle.* (= *Kun sää paranee...* — Khi thời tiết tốt lên chúng ta sẽ đi dã ngoại.)
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tạo thân từ A-infinitiivi (bỏ -a/-ä) + -essa / -essä — CHÚ Ý ĐỔI -e- → -i- Ở VT1!",
                detailVi = "• **QUY TẮC DUY NHẤT CẦN NHỚ:** Cắt chữ **-a / -ä** cuối của dạng từ điển rồi gắn **-essa / -essä** (KHÔNG đổi bậc K-P-T so với dạng từ điển!):\n  - **VT1 (không -ea/-eä):** *puhua → **puhuessa***, *ottaa → **ottaessa***, *ajaa → **ajaessa***, *nukkua → **nukkuessa***, *kirjoittaa → **kirjoittaessa***.\n  - **VT1 đuôi -ea / -eä (ĐỔI e → i!):** *lukea → **lukiessa***, *lähteä → **lähtiessä***, *hakea → **hakiessa***, *tuntea → **tuntiessa***, *kulkea → **kulkiessa***, *sulkea → **sulkiessa***!\n  - **VT2 (giữ d):** *syödä → **syödessä***, *juoda → **juodessa***, *käydä → **käydessä***, *tehdä → **tehdessä***, *nähdä → **nähdessä***.\n  - **VT3 (giữ phụ âm l/n/r/s + t yếu):** *tulla → **tullessa***, *mennä → **mennessä***, *olla → **ollessa***, *opiskella → **opiskellessa***, *nousta → **noustessa***, *pestä → **pestessä***, *ajatella → **ajatellessa***.\n  - **VT4–6 (giữ t yếu):** *haluta → **halutessa***, *tavata → **tavatessa***, *pelata → **pelatessa***, *herätä → **herätessä***, *tarvita → **tarvitessa***, *valita → **valitessa***, *parantua → **parantuessa***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn Hậu tố sở hữu (nếu cùng chủ ngữ) HOẶC đặt Danh từ Genetiivi trước (nếu khác chủ ngữ)",
                detailVi = "• **Cùng chủ ngữ:** *minä → **-essani*** (*lukiessani*), *sinä → **-essasi*** (*lukiessasi*), *hän/he → **-essaan*** (*lukiessaan*), *me → **-essamme*** (*lukiessamme*), *te → **-essanne*** (*lukiessanne*).\n• **Khác chủ ngữ (danh từ):** *Genetiivi + -essa/-essä* (*Junan **saapuessa*** = Khi tàu đến; *Kesän **tullessa*** = Khi mùa hè đến).\n• **Khác chủ ngữ (đại từ):** *Genetiivi + -essa + sở hữu* (***Minun lähtiessäni** aurinko paistoi* = Lúc tôi rời đi thì trời nắng)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dạng Bị động (-taessa / -ttaessa) cho câu ngôi 0 tổng quát (B2!)",
                detailVi = "• Lấy bị động quá khứ (-tiin), đổi *-tiin → **-taessa / -täessa*** (tức thêm *-essa* vào thân bị động *t*):\n  - *opiskeltiin → **opiskeltaessa*** (*Suomea **opiskeltaessa** tarvitaan kärsivällisyyttä* = Khi học tiếng Phần Lan thì cần sự kiên nhẫn.)\n  - *tehtiin → **tehtäessä*** (*Päätöstä **tehtäessä** on kuultava kaikkia* = Khi đưa ra quyết định cần lắng nghe tất cả mọi người.)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo E-infinitiivi Inessiivi (-essa/-essä) cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Dạng chung (-essa/-essä)", "Cùng chủ ngữ (minä / hän)"),
                rows = listOf(
                    listOf("VT1 thường", "ajaa / puhua", "ajaessa / puhuessa", "ajaessani / ajaessaan"),
                    listOf("VT1 (-ea/-eä → i!)", "lukea / lähteä", "lukiessa / lähtiessä", "lukiessani / lähtiessään"),
                    listOf("VT2 (-dessa)", "syödä / tehdä", "syödessä / tehdessä", "syödessäni / tehdessään"),
                    listOf("VT3", "tulla / olla / nousta", "tullessa / ollessa / noustessa", "tullessani / ollessaan"),
                    listOf("VT4", "herätä / tavata", "herätessä / tavatessa", "herätessäni / tavatessaan"),
                    listOf("VT5 & VT6", "valita / lämmetä", "valitessa / lämmetessä", "valitessani / lämmetessään")
                ),
                footnoteVi = "Chú ý: KHÔNG có dấu phẩy giữa cụm -essa/-essä và phần còn lại của câu (Syödessäni luen lehteä — KHÔNG đặt dấu phẩy sau Syödessäni)!"
            )
        ),
        exceptionsVi = listOf(
            "**KHÔNG có dấu phẩy** sau cụm rút gọn *-essa/-essä* (khác hẳn mệnh đề *kun* bắt buộc có dấu phẩy!): ***Kun söin,** luin lehteä.* ↔ ***Syödessäni** luin lehteä.*",
            "**Hạn chót thời gian với *mennessä*:** cụm **Illatiivi + *mennessä*** (= 'trước hạn chót...') thực chất là dạng này của động từ *mennä*! (*perjantaihin **mennessä*** = trước thứ Sáu; *kello kuuteen **mennessä*** = trước 6 giờ!).",
            "**tarvittaessa** = khi cần thiết (dạng bị động cố định rất hay thấy trên hướng dẫn thuốc và văn bản hành chính!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Ajaessani** autoa kuuntelen aina radiota.", "Trong lúc lái xe ô tô tôi luôn nghe radio.", "Cùng chủ ngữ minä → ajaessani; KHÔNG đặt dấu phẩy!"),
            GrammarRichExample("Dễ", "Palauta lomake perjantaihin **mennessä**.", "Hãy nộp tờ đơn trước thứ Sáu.", "Cụm thời hạn cố định: Illatiivi + mennessä."),
            GrammarRichExample("Trung bình", "Hän hymyili **lukiessaan** ystävänsä lähettämää viestiä.", "Cô ấy mỉm cười trong lúc đọc tin nhắn do bạn mình gửi.", "lukea (-e→-i!) + -essa + -an → lukiessaan."),
            GrammarRichExample("Trung bình", "**Kevään tullessa** linnut palaavat pohjoiseen ja lumi sulaa.", "Khi mùa xuân đến, chim chóc trở về phương bắc và tuyết tan.", "Khác chủ ngữ → Genetiivi 'kevään' + tullessa."),
            GrammarRichExample("Khó", "**Minun lähtiessäni** töihin lapset vielä nukkuivat, mutta **äidin herätessä** kaikki nousivat ylös.", "Khi tôi rời nhà đi làm thì lũ trẻ vẫn đang ngủ, nhưng khi mẹ thức dậy thì tất cả đều ngồi dậy.", "lähteä → lähtiessäni (e→i!); herätä → herätessä."),
            GrammarRichExample("Khó", "**Uutta kieltä opiskeltaessa** on tärkeää kuunnella puhetta ja kysyä **tarvittaessa** apua.", "Khi học một ngôn ngữ mới, điều quan trọng là nghe lời nói và hỏi nhờ giúp đỡ khi cần thiết.", "Bị động ngôi 0: opiskeltaessa, tarvittaessa.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Lukeessani kirjaa / Lähteessään kotiin.", "Lukiessani kirjaa / Lähtiessään kotiin.", "Động từ VT1 đuôi -ea/-eä BẮT BUỘC đổi chữ -e- thành -i- trước -essa: lukiessa, lähtiessa → lähtiessä, hakiessa!"),
            GrammarMistakeItem("Syödessäni, katson televisiota.", "Syödessäni katson televisiota.", "KHÔNG đặt dấu phẩy sau cụm mệnh đề rút gọn (-essa/-essä)!"),
            GrammarMistakeItem("Ajaessa autoa kuuntelen musiikkia.", "Ajaessani autoa kuuntelen musiikkia.", "Khi cùng chủ ngữ cụ thể (minä, sinä, hän...), bắt buộc gắn hậu tố sở hữu vào -essa (-essani, -essasi, -essaan)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "-essa/-essä (đồng thời: ĐANG khi làm) vs. -tua/-tyä (kế tiếp: SAU KHI đã làm xong, #89)",
                differenceVi = "*Syödessäni* = **trong lúc đang ăn** (2 việc song song). *Syötyäni* = **sau khi đã ăn xong** (việc 1 xong hẳn mới tới việc 2).",
                exampleFi = "**Syödessäni** kuuntelen uutisia. ≠ **Syötyäni** pesen astiat.",
                exampleVi = "Hai dạng rút gọn thời gian cặp bài trùng của YKI B2!"
            )
        ),
        registerComparisonVi = "Cấu trúc *-essa/-essä* là đặc sản của **kirjakieli** (báo chí, văn học, bài luận). Trong **puhekieli**, người Phần Lan hầu như luôn nói bằng mệnh đề ***ku...*** (*Ku mä ajan autoo, mä kuuntelen radioo*), chỉ giữ vài cụm cố định như *perjantaihin mennessä* và *tarvittaessa*.",
        registerPairs = listOf(
            "Ajaessani kuuntelen radiota." to "Ku mä ajan, mä kuuntelen radioo.",
            "Kevään tullessa päivät pitenevät." to "Ku kevät tulee, päivät pitenee.",
            "Palauta se maanantaihin mennessä." to "Palauta se maanantaihin mennessä."
        ),
        memoryTipDetailedVi = "**Mẹo 'Cắt -a/-ä nguyên mẫu + -ESSA (+ e→i ở VT1)':** *syödä → syödessä, tulla → tullessa, lukea → **lukiessa**, lähteä → **lähtiessä***. Cùng chủ ngữ thì **gắn đuôi sở hữu** (*lukiessani*), khác chủ ngữ thì **đưa chủ ngữ về Genetiivi** (*kevään tullessa*), và nhớ **KHÔNG đặt dấu phẩy**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Rút gọn dùng -essa/-essä: 'Kun luen illalla kirjaa, juon teetä.'", "Lukiessani illalla kirjaa juon teetä.", "lukea (e→i!) + -essa + -ni (cùng chủ ngữ minä); bỏ dấu phẩy!"),
            GrammarSelfCheckItem("2. Rút gọn dùng -essa/-essä: 'Kun opettaja tuli luokkaan, kaikki hiljenivät.'", "Opettajan tullessa luokkaan kaikki hiljenivät.", "Khác chủ ngữ → opettaja → opettajan (Gen.) + tulla → tullessa."),
            GrammarSelfCheckItem("3. Tạo dạng -essa/-essä (ngôi hän) cho: lähteä, tehdä, herätä.", "lähtiessään / tehdessään / herätessään", "lähteä (e→i!); tehdä (-dessa); herätä (giữ t yếu).")
        )
    )
)
