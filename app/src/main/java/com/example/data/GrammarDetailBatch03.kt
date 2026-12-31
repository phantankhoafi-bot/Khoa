package com.example.data

/**
 * Rich grammar formula details — Batch 03 (Formulas #17–#24):
 * Illatiivi, Adessiivi, Ablatiivi, Allatiivi, Essiivi, Translatiivi, Abessiivi, Komitatiivi.
 */
val grammarDetailBatch03: Map<String, GrammarFormulaDetail> = mapOf(
    "illatiivi_mihin" to GrammarFormulaDetail(
        formulaId = "illatiivi_mihin",
        meaningAndUsageVi = """
            **Illatiivi (Cách hướng vào trong — câu hỏi *Mihin?* / *Keneen?*):** diễn tả chuyển động **đi vào bên trong** một không gian kín, địa điểm, quốc gia/thành phố (loại trong), mốc thời gian hoặc đích tác động của nhiều động từ (*tutustua, osallistua, rakastua, vastata, uskoa, luottaa*).

            **Khi nào dùng:**
            • Đi vào bên trong vật/phòng/tòa nhà/thành phố: *Menen **kauppaan***, *Muutan **Suomeen***, *Astun **huoneeseen***.
            • Thời điểm đích / hạn chót: *kello **kuuteen** mennessä* (trước 6 giờ), *illasta **aamuun*** (từ tối đến sáng), ***kevään** alkuun*.
            • Mục đích / hoạt động: *Menen **töihin*** (đi làm), *Menen **kouluun*** (đi học), *Menen **nukkumaan*** (đi ngủ).
            • Động từ đòi Illatiivi (Rektio): *tutustua **suomalaiseen kulttuuriin***, *osallistua **kurssiin***, *vastata **kysymykseen***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Luôn dùng THÂN MẠNH (Illatiivi KHÔNG bao giờ hạ K-P-T thuận!)",
                detailVi = "• Danh từ K-P-T thuận: giữ bậc MẠNH (*kauppa → kaup**p**aan*, *pankki → pank**k**iin*, *Helsinki → Helsin**k**iin*, *Turku → Tur**k**uun*).\n• Danh từ K-P-T ngược (-e, -as, -in): nâng lên bậc MẠNH (*huone → huoneeseen*, *osoite → osoit**t**eeseen*, *vaate → vaat**t**eeseen*, *rikas → rik**k**aaseen*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chọn 1 trong 3 đuôi số ít (-Vn, -hVn, -seen)",
                detailVi = "• **Đuôi -Vn** (nhân đôi nguyên âm cuối thân + **n**): dùng cho từ kết thúc bằng **1 nguyên âm ngắn** (*talo → taloon*, *koulu → kouluun*, *Suomi → Suomeen*, *koti → kotiin*, *uusi → uuteen*, *nainen → naiseen*, *puhelin → puhelimeen*).\n• **Đuôi -hVn** (**h** + lặp lại nguyên âm cuối + **n**): dùng cho từ **1 âm tiết có 2 nguyên âm** (*maa → maahan*, *työ → työhön*, *tie → tiehen*, *suo → suohon*, *yö → yöhön*, *pää → päähän*, *kuu → kuuhun*).\n• **Đuôi -seen**: dùng cho từ **≥ 2 âm tiết có nguyên âm dài cuối thân** — gồm nhóm *-e* (*huone → huoneeseen*, *osoite → osoitteeseen*), nhóm *-as/-äs* (*asiakas → asiakkaaseen*, *rikas → rikkaaseen*), nhóm *-is* (*kaunis → kauniiseen*, *valmis → valmiiseen*), và *vapaa → vapaaseen*, *Espoo → Espooseen*, *Porvoo → Porvooseen*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Tạo Illatiivi số nhiều (-in, -hin, -siin)",
                detailVi = "• Thân số nhiều kết thúc bằng **1 phụ âm + i** (từ 2 âm tiết đuôi -a/-ä/-i cũ): cộng **-in** (*kukka → kukkiin*, *päivä → päiviin*, *ovi → oviin*, *lapsi → lapsiin*, *nainen → naisiin*, *uusi → uusiin*).\n• Thân số nhiều kết thúc bằng **nguyên âm đôi (-oi, -ei, -ui, -ai, -öi, -yi)**: cộng **-hin** (*talo → taloihin*, *kauppa → kauppoihin*, *pankki → pankkeihin*, *maa → maihin*, *työ → töihin*, *opiskelija → opiskelijoihin*).\n• Nếu số ít dùng **-seen**, số nhiều dùng **-siin** (hoặc đôi khi *-hin*): *huone → huoneisiin*, *osoite → osoitteisiin*, *asiakas → asiakkaisiin*, *kaunis → kauniisiin*, *vapaa → vapaisiin*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Illatiivi số ít & số nhiều theo 6 nhóm điển hình",
                headers = listOf("Nhóm từ", "Số ít (Mihin?)", "Số nhiều (Mihin?)"),
                rows = listOf(
                    listOf("1 nguyên âm ngắn (-Vn)", "taloon, kouluun, pankkiin", "taloihin, kouluihin, pankkeihin"),
                    listOf("-a (a/e/i → o; o/u → rụng)", "kauppaan, kukkaan", "kauppoihin, kukkiin"),
                    listOf("-i cũ / -si / -nen", "Suomeen, uuteen, naiseen", "oviin, uusiin, naisiin"),
                    listOf("1 âm tiết 2 nguyên âm (-hVn)", "maahan, työhön, tiehen, yöhön", "maihin, töihin, teihin, öihin"),
                    listOf("Đuôi -e / -as / -is (-seen)", "huoneeseen, osoitteeseen, kauniiseen", "huoneisiin, osoitteisiin, kauniisiin"),
                    listOf("Nguyên âm dài (Espoo, vapaa)", "Espooseen, vapaaseen", "vapaisiin, harmaisiin")
                ),
                footnoteVi = "Hầu hết tên thành phố Phần Lan dùng Illatiivi: Helsinkiin, Turkuun, Ouluun, Jyväskylään, Espooseen (nhưng Tampereelle, Vantaalle dùng Allatiivi)."
            )
        ),
        exceptionsVi = listOf(
            "**työ** (công việc) khi nói 'đi làm' thường dùng số nhiều **töihin** (*Menen töihin*); số ít **työhön** dùng khi nói một công việc cụ thể (*Uuteen työhön on helppo tottua*).",
            "Đại từ nhân xưng ở Illatiivi: **minuun, sinuun, häneen, meihin, teihin, heihin**; đại từ chỉ định: **tähän, tuohon, siihen** (số nhiều: **näihin, noihin, niihin**).",
            "Từ đuôi **-ea/-eä** (korkea, vaikea, vihreä) có thể dùng **-an/-än** (*korkeaan, vaikeaan*) hoặc cũ hơn *-seen* (*korkeeseen* ít dùng trong văn viết hiện đại; chuẩn kirjakieli dùng **korkeaan, vaikeaan, nopeaan**; số nhiều **korkeisiin / korkeihin**)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Menen aamulla **kouluun** ja illalla **kotiin**.", "Buổi sáng tôi đi học và buổi tối về nhà.", "koulu → kouluun; koti → kotiin (giữ t mạnh!)."),
            GrammarRichExample("Dễ", "Hän muutti viime vuonna **Helsinkiin** ja uuteen **asuntoon**.", "Năm ngoái anh ấy chuyển đến Helsinki và vào căn hộ mới.", "Helsinki → Helsinkiin (không đổi nk→ng); asunto → asuntoon."),
            GrammarRichExample("Trung bình", "Menen **töihin** joka päivä kahdeksasta **neljään**.", "Tôi đi làm mỗi ngày từ 8 giờ đến 4 giờ.", "työ → töihin (số nhiều); neljä → neljään."),
            GrammarRichExample("Trung bình", "Lähetin sähköpostin uuteen **osoitteeseen** ja vastasin **kysymykseen**.", "Tôi đã gửi email tới địa chỉ mới và trả lời câu hỏi.", "osoite → osoitteeseen (t→tt + -seen); kysymys → kysymykseen."),
            GrammarRichExample("Khó", "Haluan tutustua **suomalaisiin kaupunkeihin** ja **kauniisiin kansallispuistoihin**.", "Tôi muốn làm quen với các thành phố Phần Lan và những công viên quốc gia xinh đẹp.", "Illatiivi số nhiều: suomalaisiin, kaupunkeihin, kauniisiin, kansallispuistoihin."),
            GrammarRichExample("Khó", "Uskoin **häneen**, mutta hän ei osallistunut tärkeisiin **kokouksiin** eikä vastannut **viesteihin**.", "Tôi đã tin anh ấy, nhưng anh ấy không tham gia các cuộc họp quan trọng và cũng không trả lời tin nhắn.", "hän → häneen; kokous → kokouksiin; viesti → viesteihin.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Menen pankiin / Helsingiin.", "Menen pankkiin / Helsinkiin.", "Illatiivi luôn dùng THÂN MẠNH, tuyệt đối không hạ bậc K-P-T thuận."),
            GrammarMistakeItem("Menen huoneen / Espoon.", "Menen huoneeseen / Espooseen.", "Từ đuôi -e (huone) và từ có nguyên âm dài cuối ≥ 2 âm tiết (Espoo) phải dùng đuôi -seen; 'huoneen' là Genetiivi!"),
            GrammarMistakeItem("Menen maaan / työön.", "Menen maahan / työhön.", "Từ 1 âm tiết có nguyên âm dài/đôi không nhân đôi thêm thành 3 nguyên âm mà phải chèn -h-: maahan, työhön.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Illatiivi (-Vn/-hVn/-seen) vs. Allatiivi (-lle)",
                differenceVi = "Illatiivi là đi VÀO BÊN TRONG không gian kín/thành phố nhóm trong (*taloon, pankkiin, Helsinkiin, Suomeen*). Allatiivi là đi LÊN BỀ MẶT, tới khu vực mở, cho ai đó, hoặc thành phố nhóm ngoài (*pöydälle, asemalle, äidille, Tampereelle*).",
                exampleFi = "Laitan kirjan **laukkuun** (vào trong túi) ≠ Laitan kirjan **pöydälle** (lên trên bàn).",
                exampleVi = "Trong túi = Illatiivi; trên mặt bàn = Allatiivi."
            ),
            GrammarComparisonItem(
                otherStructureVi = "Illatiivi (-Vn) vs. Genetiivi (-n)",
                differenceVi = "Genetiivi chỉ thêm 1 chữ -n (nguyên âm ngắn); Illatiivi có NGUYÊN ÂM DÀI + n và dùng thân MẠNH.",
                exampleFi = "**pankin** ovi (cửa của ngân hàng) ≠ Menen **pankkiin** (Tôi đi vào ngân hàng).",
                exampleVi = "Chú ý độ dài nguyên âm khi phát âm và viết."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Illatiivi được giữ khá rõ nguyên âm dài, nhưng đuôi **-n** cuối đôi khi rụng rất nhẹ trong câu nói nhanh (*Mä meen kotii(n), meen kauppaa(n)*), và **mihin** hay được nói là **minne** hoặc **mihi**.",
        registerPairs = listOf(
            "Menen kotiin ja sitten töihin." to "Mä meen kotiin ja sit töihin.",
            "Hän meni suoraan huoneeseen." to "Se meni suoraan huoneeseen.",
            "Mihin sinä olet menossa?" to "Minne sä oot menos?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Illatiivi 3 tầng hỏa tiễn':** 1 nguyên âm → **kéo dài + n** (*talo → taloon*); 1 âm tiết 2 nguyên âm → **thêm h ở giữa** (*maa → maahan*); đuôi *-e / -as / -is / Espoo* → **-seen** (*huoneeseen*). Và luôn nhớ: **Illatiivi không bao giờ yếu (luôn thân MẠNH)!**",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Illatiivi số ít cho 'uusi huone' (căn phòng mới).", "uuteen huoneeseen", "uusi → uuteen (thân mạnh uute- + -en); huone → huoneeseen (đuôi -e dùng -seen)."),
            GrammarSelfCheckItem("2. Chia Illatiivi số ít cho 'kauppa' và 'yö'.", "kauppaan / yöhön", "kauppa giữ pp mạnh → kauppaan; yö là từ 1 âm tiết 2 nguyên âm → yöhön."),
            GrammarSelfCheckItem("3. Chia Illatiivi số nhiều cho 'pieni kaupunki'.", "pieniin kaupunkeihin", "pieni → pieniin; kaupunki → kaupunkeihin (thân mạnh -nk-, -i mới → -ei- + -hin).")
        )
    ),

    "adessiivi_milla" to GrammarFormulaDetail(
        formulaId = "adessiivi_milla",
        meaningAndUsageVi = """
            **Adessiivi (Cách trên bề mặt / sở hữu / công cụ — *-lla/-llä*, câu hỏi *Millä?* / *Kenellä?*):** là một trong những cách đa năng nhất tiếng Phần Lan, dùng cho vị trí bên ngoài, cấu trúc sở hữu *minulla on*, phương tiện, và thời gian.

            **Khi nào dùng:**
            • **Vị trí trên bề mặt / nơi công cộng mở:** *Kirja on **pöydällä***, *Olen **asemalla / torilla / kurssilla / lomalla / kadulla***.
            • **Một số địa danh đặc biệt (nhóm ngoài):** ***Tampereella**, **Vantaalla**, **Rovaniemellä**, **Venäjällä*** (Nga).
            • **Sở hữu (với người/chủ thể):** ***Minulla** on auto*, ***Suomella** on paljon metsiä*.
            • **Phương tiện giao thông & công cụ:** *Menen **bussilla / junalla / pyörällä***, *Syön **haarukalla***, *Maksan **kortilla***.
            • **Thời gian (buổi trong ngày, mùa, tuần):** ***aamulla**, **päivällä**, **illalla**, **yöllä**, **kesällä**, **talvella**, **tällä viikolla***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) và cộng -lla / -llä",
                detailVi = "• Vì *-lla/-llä* đóng âm tiết trước nó nên áp dụng K-P-T giống hệt Genetiivi:\n• K-P-T thuận → **YẾU**: *pöytä → pöydä- → pöydällä*, *katu → kadu- → kadulla*, *pankki → panki- → pankilla*, *kaupunki → kaupungi- → kaupungilla*.\n• K-P-T ngược → **MẠNH**: *osoite → osoittee- → osoitteella*, *Tampere → Tamperee- → Tampereella*, *rikas → rikkaa- → rikkaalla*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Áp dụng hòa âm nguyên âm (a/o/u → -lla; ä/ö/y/chỉ e,i → -llä)",
                detailVi = "• *bussi → bussilla* (có u → -lla), *juna → junalla*, *asema → asemalla*.\n• *pöytä → pöydällä* (có ö, ä → -llä), *yö → yöllä*, *kesä → kesällä*, *tie → tiellä* (chỉ e, i → -llä), *Tampere → Tampereella*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Adessiivi số nhiều = thân số nhiều (-i-) + -lla / -llä",
                detailVi = "• *katu → kaduilla*, *pöytä → pöydillä*, *bussi → busseilla*, *kurssi → kursseilla*, *kesä → kesillä*, *loma → lomilla*, *uusi vaate → uusilla vaatteilla*.\n• Nhớ hạ K-P-T thuận ở số nhiều (*pöytä → pöydillä*, *matto → matoilla*, *kauppa → kaupoilla*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Adessiivi số ít & số nhiều theo chức năng dùng",
                headers = listOf("Chức năng", "Số ít (-lla/-llä)", "Số nhiều (-illa/-illä)"),
                rows = listOf(
                    listOf("Trên bề mặt / nơi mở", "pöydällä, kadulla, asemalla", "pöydillä, kaduilla, asemilla"),
                    listOf("Phương tiện & công cụ", "bussilla, junalla, kortilla", "busseilla, junilla, korteilla"),
                    listOf("Sở hữu (đại từ)", "minulla, sinulla, hänellä", "meillä, teillä, heillä"),
                    listOf("Thời gian", "aamulla, kesällä, yöllä", "aamuilla, kesillä, öillä"),
                    listOf("Địa danh nhóm ngoài", "Tampereella, Vantaalla, Venäjällä", "—"),
                    listOf("Từ -e / -nen / -si", "Tampereella, naisella, uudella", "huoneilla, naisilla, uusilla")
                ),
                footnoteVi = "Đại từ chỉ định: tällä, tuolla, sillä (số nhiều: näillä, noilla, niillä)."
            )
        ),
        exceptionsVi = listOf(
            "**Địa danh Phần Lan:** Đại đa số dùng *-ssa* (*Helsingissä, Turussa, Oulussa, Espoossa*), nhưng một nhóm thành phố/vùng lớn dùng *-lla/-llä*: **Tampereella, Vantaalla, Rovaniemellä, Imatralla, Seinäjoella, Riihimäellä, Kemijärvellä, Raaseporissa (nhưng Raasepori dùng -ssa), Venäjällä** (nước Nga).",
            "Các cụm cố định không có nghĩa bề mặt vật lý: **olla hyvällä tuulella** (tâm trạng tốt), **olla lomalla** (đang nghỉ phép), **olla töissä** (đang đi làm — dùng Inessiivi!), **olla kurssilla / luennolla / matkalla / kahvilla**."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Puhelin on **pöydällä** ja takki on **tuolilla**.", "Điện thoại ở trên bàn và áo khoác ở trên ghế.", "pöytä → pöydällä (t→d); tuoli → tuolilla."),
            GrammarRichExample("Dễ", "Menen töihin **bussilla**, mutta **kesällä** ajan **pyörällä**.", "Tôi đi làm bằng xe buýt, nhưng mùa hè tôi đạp xe.", "Phương tiện và mùa đều dùng Adessiivi."),
            GrammarRichExample("Trung bình", "Asun **Tampereella** ja opiskelen **suomen kurssilla**.", "Tôi sống ở Tampere và học ở khóa tiếng Phần Lan.", "Tampere → Tampereella (K-P-T ngược / thân -ee-); kurssilla."),
            GrammarRichExample("Trung bình", "**Minulla** ei ole käteistä, joten maksan **kortilla**.", "Tôi không có tiền mặt nên tôi trả bằng thẻ.", "Sở hữu (minulla) + phương tiện thanh toán (kortilla)."),
            GrammarRichExample("Khó", "Keskustan **kaduilla** on **talvella** liukasta, joten kannattaa kävellä **hyvillä kengillä**.", "Trên các con phố trung tâm mùa đông rất trơn nên nên đi bằng giày tốt.", "Số nhiều: katu → kaduilla (t→d); kenkä → kengillä (nk→ng)."),
            GrammarRichExample("Khó", "Olimme viime **viikolla** **lomalla** **Rovaniemellä** ja näimme revontulia **yöllä**.", "Tuần trước chúng tôi đi nghỉ ở Rovaniemi và thấy cực quang vào ban đêm.", "viikko → viikolla (kk→k); Rovaniemi → Rovaniemellä; yö → yöllä.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Asun Tampereessa / Vantaassa.", "Asun Tampereella / Vantaalla.", "Tampere và Vantaa là các thành phố ngoại lệ bắt buộc dùng hệ cách bên ngoài (-lla/-lta/-lle)."),
            GrammarMistakeItem("Kirja on pöytällä / katulla.", "Kirja on pöydällä / kadulla.", "Adessiivi luôn hạ bậc K-P-T thuận: pöytä → pöydällä, katu → kadulla."),
            GrammarMistakeItem("Menen töihin kanssa bussi.", "Menen töihin bussilla.", "Phương tiện giao thông KHÔNG dùng 'kanssa' mà dùng Adessiivi (-lla/-llä).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Adessiivi (-lla/-llä) vs. Inessiivi (-ssa/-ssä)",
                differenceVi = "Inessiivi là ở BÊN TRONG không gian kín (*talossa, autossa, Suomessa*). Adessiivi là ở TRÊN BỀ MẶT, khu vực mở hoặc phương tiện (*pöydällä, kadulla, bussilla*).",
                exampleFi = "Olen **bussissa** (Tôi đang ngồi bên trong xe buýt) ≠ Menen **bussilla** (Tôi đi bằng xe buýt).",
                exampleVi = "Rất hay hỏi trong bài kiểm tra A1–A2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-lla/-llä** rút ngắn thành **-l** (rụng nguyên âm cuối và rút gọn 1 chữ l): *pöydäl, bussil, kadul*, còn đại từ sở hữu thành **mul, sul, sil, meil, teil, niil** (*Mul on kiire*).",
        registerPairs = listOf(
            "Minulla on kiire asemalla." to "Mul on kiire asemal.",
            "Tulen sinne bussilla." to "Mä tuun sinne bussil.",
            "Hän asuu Tampereella." to "Se asuu Tampereel."
        ),
        memoryTipDetailedVi = "**Mẹo '4 chữ C của Adessiivi -lla/-llä':** **C**hỗ bề mặt (*pöydällä*), **C**ủa tôi (*minulla on*), **C**ông cụ/xe cộ (*bussilla, kortilla*), **C**ác buổi & mùa (*aamulla, kesällä*). Cách tạo siêu dễ: lấy Genetiivi bỏ **-n** rồi gắn **-lla/-llä**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền Adessiivi: 'Ajan töihin ____ (uusi pyörä).'", "uudella pyörällä", "uusi → uudella (-si → -de-); pyörä → pyörällä (hòa âm trước)."),
            GrammarSelfCheckItem("2. Điền Adessiivi: 'Siskoni asuu ____ (Tampere) ja käy ____ (kurssi).'", "Tampereella / kurssilla", "Tampere dùng hệ cách ngoài (Tampereella); kurssi → kurssilla."),
            GrammarSelfCheckItem("3. Chia Adessiivi số nhiều cho 'pieni katu' (con phố nhỏ).", "pienillä kaduilla", "pieni → pienillä; katu → kaduilla (hạ t→d trước -i- + -lla).")
        )
    ),

    "ablatiivi_milta" to GrammarFormulaDetail(
        formulaId = "ablatiivi_milta",
        meaningAndUsageVi = """
            **Ablatiivi (Cách rời khỏi bề mặt / từ ai / cảm giác — *-lta/-ltä*, câu hỏi *Miltä?* / *Keneltä?*):** là chiều **đi ra / xuất phát** tương ứng với Adessiivi (*-lla/-llä*).

            **Khi nào dùng:**
            • **Rời khỏi bề mặt hoặc nơi công cộng mở:** *Otan kirjan **pöydältä***, *Tulen **asemalta / torilta / kurssilta / lomalta / Tampereelta***.
            • **Nhận / hỏi / mua / mượn TỪ AI ĐÓ (con người):** *Sain lahjan **äidiltä***, *Kysyn **opettajalta***, *Pyydän apua **ystävältä***.
            • **Động từ giác quan (cảm nhận bề ngoài):** *näyttää* (trông có vẻ), *maistua* (có vị), *tuoksua* (thơm mùi), *haista* (hôi mùi), *kuulostaa* (nghe có vẻ), *tuntua* (cảm thấy) + **-lta/-ltä** (*Ruoka maistuu **hyvältä***; *Idea kuulostaa **kivalta***).
            • **Thời điểm đúng mấy giờ (với *kello*):** *Kokous alkaa **kello yhdeksältä*** (lúc 9 giờ).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) + -lta / -ltä",
                detailVi = "• K-P-T thuận → **YẾU**: *pöytä → pöydältä*, *katu → kadulta*, *äiti → äidiltä*, *lääkäri → lääkäriltä*, *helppo → helpolta*.\n• K-P-T ngược → **MẠNH**: *Tampere → Tampereelta*, *kiire → kiireeltä*, *raitis → raittiilta*, *hidas → hitaalta*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Hòa âm nguyên âm",
                detailVi = "• Nguyên âm sau (a, o, u) → **-lta**: *asema → asemalta*, *loma → lomalta*, *kiva → kivalta*, *kuuma → kuumalta*.\n• Nguyên âm trước (ä, ö, y) hoặc chỉ e, i → **-ltä**: *hyvä → hyvältä*, *pöytä → pöydältä*, *äiti → äidiltä*, *Tampere → Tampereelta*, *kylmä → kylmältä*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Ablatiivi số nhiều = thân số nhiều (-i-) + -lta / -ltä",
                detailVi = "• *ystävä → ystäviltä*, *opettaja → opettajilta*, *vanhempi → vanhemmilta* (mp→mm!), *pöytä → pöydiltä*, *uusi asiakas → uusilta asiakkailta*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Ablatiivi số ít & số nhiều theo 5 ngữ cảnh chính",
                headers = listOf("Ngữ cảnh", "Số ít (-lta/-ltä)", "Số nhiều (-ilta/-iltä)"),
                rows = listOf(
                    listOf("Rời bề mặt / nơi mở", "pöydältä, asemalta, lomalta", "pöydiltä, asemilta, lomilta"),
                    listOf("Từ người nào đó", "äidiltä, opettajalta, lääkäriltä", "äideiltä, opettajilta, lääkäreiltä"),
                    listOf("Đại từ nhân xưng", "minulta, sinulta, häneltä", "meiltä, teiltä, heiltä"),
                    listOf("Tính từ giác quan", "hyvältä, pahalta, kivalta, vaikealta", "hyviltä, pahoilta, kivoilta, vaikeilta"),
                    listOf("Giờ giấc (kello...)", "yhdeltä, kahdelta, viideltä, kymmeneltä", "—")
                ),
                footnoteVi = "Giờ số ít: kello yhdeltä (1h), kahdelta (2h), kolmelta (3h), neljältä (4h), viideltä (5h), kuudelta (6h), seitsemältä (7h), kahdeksalta (8h), yhdeksältä (9h), kymmeneltä (10h), yhdeltätoista (11h), kahdeltatoista (12h)."
            )
        ),
        exceptionsVi = listOf(
            "Với nhóm động từ giác quan (*näyttää, tuntua, kuulostaa, maistua*), cả **-lta/-ltä** (Ablatiivi) và **-lle** (Allatiivi) đều có thể gặp trong khẩu ngữ (*tuntuu hyvältä / hyvälle*), nhưng chuẩn **kirjakieli** luôn ưu tiên **-lta/-ltä** (*tuntuu hyvältä*, *kuulostaa hyvältä*).",
            "Khi hỏi mua/lấy từ **người** → dùng **-lta/-ltä** (*Ostin auton **kaverilta***); khi mua/lấy từ **cửa hàng/nơi chốn bên trong** → dùng **-sta/-stä** (*Ostin maitoa **kaupasta***)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Otan avaimet **pöydältä** ja lähden kello **kahdeksalta**.", "Tôi lấy chìa khóa từ trên bàn và rời đi lúc 8 giờ.", "pöytä → pöydältä; kahdeksan → kahdeksalta."),
            GrammarRichExample("Dễ", "Tämä keitto maistuu todella **hyvältä** ja tuoksuu **tuoreelta**!", "Món súp này có vị rất ngon và thơm mùi tươi mới!", "Động từ giác quan maistua/tuoksua + -lta/-ltä."),
            GrammarRichExample("Trung bình", "Sain viestin **opettajalta** ja kysyin neuvoa **äidiltä**.", "Tôi nhận được tin nhắn từ giáo viên và đã hỏi lời khuyên từ mẹ.", "Nhận/hỏi từ người dùng Ablatiivi."),
            GrammarRichExample("Trung bình", "Juna saapuu **Tampereelta** Helsinkiin kello **viideltä**.", "Tàu hỏa đến từ Tampere tới Helsinki lúc 5 giờ.", "Tampere → Tampereelta; viisi → viideltä (-si → -de-)."),
            GrammarRichExample("Khó", "Suunnitelma kuulostaa **järjettömältä**, mutta käytännössä se tuntuu **toimivalta**.", "Kế hoạch nghe có vẻ vô lý, nhưng trên thực tế nó có vẻ khả thi.", "järjetön → järjettömältä (K-P-T ngược); toimiva → toimivalta."),
            GrammarRichExample("Khó", "Saimme paljon arvokasta palautetta **vanhemmilta** ja **kokeneilta kollegoilta**.", "Chúng tôi nhận được nhiều góp ý quý giá từ phụ huynh và các đồng nghiệp giàu kinh nghiệm.", "vanhempi → vanhemmilta (mp→mm); kokenut → kokeneilta; kollega → kollegoilta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Ruoka maistuu hyvä.", "Ruoka maistuu hyvältä.", "Động từ giác quan (maistua, näyttää, tuntua, kuulostaa) bắt buộc chia tính từ ở Ablatiivi (-lta/-ltä)."),
            GrammarMistakeItem("Kysyn opettajasta / opettajalle.", "Kysyn opettajalta.", "Động từ kysyä (hỏi ai) luôn mang nghĩa 'lấy câu trả lời TỪ ai' nên dùng Ablatiivi (-lta/-ltä)."),
            GrammarMistakeItem("Tapaamme kello viisi.", "Tapaamme kello viideltä (hoặc: kello 17).", "Khi nói 'vào lúc mấy giờ' bằng chữ, phải chia Ablatiivi: kello viideltä (lúc 5 giờ).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Ablatiivi (-lta/-ltä) vs. Elatiivi (-sta/-stä)",
                differenceVi = "Elatiivi = đi RA KHỎI BÊN TRONG (*kaupasta, Suomesta, talosta*) hoặc 'nói về chủ đề gì' (*puhua Suomesta*). Ablatiivi = rời KHỎI BỀ MẶT / TỪ CON NGƯỜI / GIÁC QUAN (*pöydältä, äidiltä, hyvältä*).",
                exampleFi = "Kysyn **ystävältä** (hỏi từ bạn) **uudesta työstä** (về công việc mới).",
                exampleVi = "Hai cách xuất hiện cùng một câu rất phổ biến!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-lta/-ltä** rút gọn thành **-lt** (*pöydält, äidilt, hyvält, viidelt*), đại từ thành **mult, sult, silt, meilt, teilt, niilt**.",
        registerPairs = listOf(
            "Kysyin sitä jo opettajalta." to "Mä kysyin sitä jo opettajalt.",
            "Tämä näyttää todella hyvältä." to "Tää näyttää tosi hyvält.",
            "Tulen kotiin kello kuudelta." to "Mä tuun kotiin kello kuudelt."
        ),
        memoryTipDetailedVi = "**Mẹo '3G của Ablatiivi -lta/-ltä':** **G**iác quan (*maistuu hyvältä*), **G**iờ giấc (*kello viideltä*), **G**iao nhận từ ai & rời bề mặt (*sain äidiltä, otin pöydältä*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền dạng đúng: 'Idea kuulostaa ____ (erinomainen).'", "erinomaiselta", "erinomainen → thân erinomaise- + -lta → erinomaiselta."),
            GrammarSelfCheckItem("2. Dịch: 'Tôi đã mượn cuốn sách từ bạn (ystävä) lúc 3 giờ.'", "Lainasin kirjan ystävältä kello kolmelta.", "lainata joltakulta (-lta/-ltä); kolme → kolmelta."),
            GrammarSelfCheckItem("3. Chia Ablatiivi số nhiều cho 'hyvä ystävä'.", "hyviltä ystäviltä", "hyvä → hyviltä; ystävä → ystäviltä.")
        )
    ),

    "allatiivi_mille" to GrammarFormulaDetail(
        formulaId = "allatiivi_mille",
        meaningAndUsageVi = """
            **Allatiivi (Cách hướng lên bề mặt / trao cho ai — *-lle*, câu hỏi *Mille?* / *Kenelle?*):** là chiều **đi tới / trao đến** tương ứng với Adessiivi (*-lla*) và Ablatiivi (*-lta*).

            **Khi nào dùng:**
            • **Đặt lên bề mặt / đi tới nơi công cộng mở / địa danh nhóm ngoài:** *Laitan kirjan **pöydälle***, *Menen **asemalle / torille / kurssille / lomalle / Tampereelle / Vantaalle***.
            • **Người nhận (cho ai, gửi ai, nói với ai, mua cho ai):** *Annan lahjan **äidille***, *Kerron uutisen **ystävälle***, *Soitan **lääkärille***, *Laitan viestin **sinulle***.
            • **Đi tới hoạt động/bữa ăn:** *Menen **kävelylle*** (đi dạo), *Menen **lounaalle*** (đi ăn trưa), *Menen **kahville*** (đi uống cà phê), *Menen **tauolle*** (ra giải lao).
            • **Rektio đặc trưng:** *sopia **minulle*** (hợp với tôi), *kuulua **minulle*** (thuộc về tôi / tình hình tôi ra sao), *nauraa **vitsille*** (cười với câu chuyện cười), *olla allerginen **pähkinöille*** (dị ứng với hạt).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) + -lle",
                detailVi = "• **Đuôi -lle KHÔNG đổi theo hòa âm nguyên âm** (vì *e* là nguyên âm trung tính)!\n• K-P-T thuận → **YẾU**: *pöytä → pöydälle*, *äiti → äidille*, *katu → kadulle*, *kaupunki → kaupungille*, *tyttö → tytölle*.\n• K-P-T ngược → **MẠNH**: *Tampere → Tampereelle*, *liike → liikkeelle*, *asiakas → asiakkaalle*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Allatiivi số nhiều = thân số nhiều (-i-) + -lle",
                detailVi = "• *ystävä → ystäville*, *lapsi → lapsille*, *opiskelija → opiskelijoille*, *asiakas → asiakkaille*, *vanhempi → vanhemmille*, *pähkinä → pähkinöille*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Allatiivi số ít & số nhiều (KHÔNG cần đổi hòa âm!)",
                headers = listOf("Chức năng", "Số ít (-lle)", "Số nhiều (-ille)"),
                rows = listOf(
                    listOf("Lên bề mặt / nơi mở", "pöydälle, kadulle, asemalle", "pöydille, kaduille, asemille"),
                    listOf("Trao cho ai / người nhận", "äidille, ystävälle, asiakkaalle", "äideille, ystäville, asiakkaille"),
                    listOf("Đại từ nhân xưng", "minulle, sinulle, hänelle", "meille, teille, heille"),
                    listOf("Hoạt động / bữa ăn", "kävelylle, lounaalle, lomalle", "kävelyille, lounaille, lomille"),
                    listOf("Địa danh nhóm ngoài", "Tampereelle, Vantaalle, Venäjälle", "—")
                ),
                footnoteVi = "Đại từ chỉ định: tälle, tuolle, sille (số nhiều: näille, noille, niille)."
            )
        ),
        exceptionsVi = listOf(
            "**soittaa** (gọi điện thoại) đi với **Allatiivi (-lle)** cho người nghe (*Soitan **äidille***), nhưng khi mang nghĩa 'chơi nhạc cụ' thì đi với **Partitiivi** (*Soitan **kitaraa***).",
            "Cụm chào hỏi quen thuộc: ***Mitä sinulle kuuluu?*** (Bạn khỏe không? — nghĩa đen: 'Điều gì thuộc về/đến với bạn?'). Trả lời: ***Minulle** kuuluu hyvää.*",
            "**kaikille** (cho tất cả mọi người) và **kelle / kenelle** (cho ai)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Annan kukan **äidille** ja laitan kirjan **pöydälle**.", "Tôi tặng bông hoa cho mẹ và đặt cuốn sách lên bàn.", "äiti → äidille; pöytä → pöydälle (đều hạ t→d)."),
            GrammarRichExample("Dễ", "Mennäänkö yhdessä **kahville** tai **kävelylle**?", "Chúng ta đi uống cà phê hoặc đi dạo cùng nhau nhé?", "Hoạt động/bữa ăn: kahville, kävelylle."),
            GrammarRichExample("Trung bình", "Soitan huomenna **lääkärille** ja matkustan viikonloppuna **Tampereelle**.", "Ngày mai tôi gọi cho bác sĩ và cuối tuần tôi đi Tampere.", "soittaa + -lle; Tampere → Tampereelle."),
            GrammarRichExample("Trung bình", "Tämä aika sopii **minulle** hyvin, mutta sopiiko se **sinulle**?", "Giờ này hợp với tôi, nhưng có hợp với bạn không?", "sopia + -lle."),
            GrammarRichExample("Khó", "Lähetimme kutsun kaikille **opiskelijoille** ja uusille **asiakkaille**.", "Chúng tôi đã gửi lời mời cho tất cả sinh viên và khách hàng mới.", "opiskelija → opiskelijoille; asiakas → asiakkaille (K-P-T ngược)."),
            GrammarRichExample("Khó", "Olen allerginen **pähkinöille**, joten ostan **lapsille** ja **vanhemmille** hedelmiä.", "Tôi bị dị ứng với các loại hạt nên tôi mua trái cây cho trẻ em và bố mẹ.", "pähkinä → pähkinöille; lapsi → lapsille; vanhempi → vanhemmille.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Annan lahja ystävään.", "Annan lahjan ystävälle.", "Trao cho NGƯỜI luôn dùng Allatiivi (-lle), không dùng Illatiivi (-Vn)."),
            GrammarMistakeItem("Soitan sinua illalla.", "Soitan sinulle illalla.", "soittaa (gọi điện cho ai) đòi Allatiivi (-lle), không dùng Partitiivi."),
            GrammarMistakeItem("Laitan ruoan pöytälle.", "Laitan ruoan pöydälle.", "Allatiivi hạ K-P-T thuận: pöytä → pöydälle.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Bộ 3 cách bên ngoài (-lla / -lta / -lle) vs. Bộ 3 bên trong (-ssa / -sta / -Vn)",
                differenceVi = "Bộ ngoài luôn đi thành cặp 3 nhất quán: Ở đâu (*Tampereella, pöydällä, asemalla*) ↔ Từ đâu (*Tampereelta, pöydältä, asemalta*) ↔ Tới đâu (*Tampereelle, pöydälle, asemalle*).",
                exampleFi = "Menen **asemalle** → Olen **asemalla** → Tulen **asemalta**.",
                exampleVi = "Học theo bộ 3 giúp nhớ không bao giờ lẫn!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **-lle** giữ nguyên đuôi (rất ít khi rụng e vì sẽ lẫn với -l của Adessiivi!), nhưng đại từ rút gọn thành **mulle, sulle, sille, meille, teille, niille**.",
        registerPairs = listOf(
            "Annatko sen minulle?" to "Annaks sä sen mulle?",
            "Mitä sinulle kuuluu?" to "Mitä sulle kuuluu?",
            "Soitan hänelle myöhemmin." to "Mä soitan sille myöhemmin."
        ),
        memoryTipDetailedVi = "**Mẹo 'Allatiivi -lle dễ tính nhất':** Không cần nghĩ hòa âm (luôn là **-lle**), cứ lấy Genetiivi bỏ **-n** rồi cộng **-lle**. Dùng cho 3 việc: **Lên bề mặt** (*pöydälle*), **Cho ai** (*äidille*), **Đi ăn/chơi/nghỉ** (*lounaalle, kävelylle, lomalle*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền Allatiivi: 'Kerron hyvän uutisen ____ (vanha ystävä).'", "vanhalle ystävälle", "vanha + -lle → vanhalle; ystävä + -lle → ystävälle."),
            GrammarSelfCheckItem("2. Điền Allatiivi: 'Opettaja antaa kotitehtävän ____ (opiskelijat).'", "opiskelijoille", "opiskelija → thân số nhiều opiskelijoi- + -lle → opiskelijoille."),
            GrammarSelfCheckItem("3. Dịch: 'Thứ Bảy tôi đi Tampere thăm bạn.'", "Lauantaina matkustan Tampereelle tapaamaan ystävää.", "Tampere → Tampereelle.")
        )
    ),

    "essiivi_mina" to GrammarFormulaDetail(
        formulaId = "essiivi_mina",
        meaningAndUsageVi = """
            **Essiivi (Cách trạng thái / vai trò / thời điểm — *-na/-nä*, câu hỏi *Minä?* / *Milloin?*):** diễn tả **vai trò, chức vụ, trạng thái tạm thời** ("với tư cách là...", "trong trạng thái là...") và **mốc thời gian cụ thể** (thứ trong tuần, ngày lễ, năm nay).

            **Khi nào dùng:**
            • **Nghề nghiệp, vai trò, chức vụ tạm thời:** *Työskentelen **opettajana*** (Tôi làm việc với tư cách giáo viên), *Olen täällä **vieraana*** (Tôi ở đây với tư cách khách).
            • **Giai đoạn cuộc đời / trạng thái:** ***Lapsena** asuin maalla* (Hồi nhỏ tôi sống ở quê), *Join kahvin **kylmänä*** (Tôi uống cà phê lúc nó nguội), *Sain asunnon **kalustettuna*** (có nội thất).
            • **Thời gian cụ thể (thứ, ngày lễ, *tänä vuonna / yönä / aamuna*):** ***maanantaina**, **jouluna**, **vappuna**, **kesänä**, **tänä vuonna**, **viime yönä**, **syntymäpäivänäni***.
            • **Vị trí cố định (di tích lịch sử):** ***kotona*** (ở nhà), ***ulkona*** (bên ngoài), ***kaukana*** (ở xa), ***läsnä*** (có mặt), ***täynnä*** (đầy ắp).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Luôn dùng THÂN MẠNH (KHÔNG hạ K-P-T thuận; CÓ nâng K-P-T ngược!)",
                detailVi = "• K-P-T thuận → **MẠNH**: *pankki → pank**k**ina*, *tyttö → tyt**t**önä*, *opettaja → opettajana*, *helppo → help**p**ona*, *lämmin → lämpi**m**änä*.\n• K-P-T ngược → **MẠNH**: *vaate → vaat**t**eena*, *asiakas → asiak**k**aana*, *rikas → rik**k**aana*, *työtön → työt**t**ömänä*.\n• Từ *-i cũ / -si / -nen*: *lapsi → lapsena*, *nuori → nuorena*, *uusi → uutena*, *vuosi → vuonna* (rút gọn của *vuotena*!), *nainen → naisena*, *iloinen → iloisena*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn đuôi -na / -nä theo hòa âm nguyên âm",
                detailVi = "• a, o, u → **-na**: *opettajana, maanantaina, kaukana, asiana, uutena (có u!)*.\n• ä, ö, y hoặc chỉ e, i → **-nä**: *lääkärinä, tyttönä, kylmänä, pienenä, iloisena* (chú ý *iloinen* có o nên dùng **iloisena**!)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Essiivi số nhiều = thân số nhiều MẠNH (-i-) + -na / -nä",
                detailVi = "• *lapsi → lapsina*, *nuori → nuorina*, *ystävä → ystävinä*, *tiistai → tiistaina* (số ít) vs. *tiistaisin* (mỗi thứ Ba), *pieni → pieninä*, *vaate → vaatteina*, *opiskelija → opiskelijoina*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Essiivi số ít & số nhiều theo nhóm thân từ",
                headers = listOf("Nhóm từ", "Số ít (-na/-nä)", "Số nhiều (-ina/-inä)"),
                rows = listOf(
                    listOf("Danh từ thường (MẠNH)", "opettajana, pankkina, tyttönä", "opettajina, pankkeina, tyttöinä"),
                    listOf("-i cũ / -si", "lapsena, nuorena, uutena", "lapsina, nuorina, uusina"),
                    listOf("-nen", "naisena, iloisena, suomalaisena", "naisina, iloisina, suomalaisina"),
                    listOf("-e / -as / -is (MẠNH)", "vaatteena, asiakkaana, kauniina", "vaatteina, asiakkaina, kauniina"),
                    listOf("Thời gian đặc trưng", "maanantaina, tänä vuonna, jouluna", "monina vuosina, kuumina kesinä")
                ),
                footnoteVi = "Lưu ý: vuosi có hai dạng Essiivi — 'vuonna' (trong cụm thời gian: tänä vuonna, vuonna 2026) và 'vuotena' (khi mang tính miêu tả: vaikeana vuotena)."
            )
        ),
        exceptionsVi = listOf(
            "**vuosi → vuonna** (khi chỉ năm cụ thể: *tänä vuonna*, *viime vuonna*, *vuonna 2025*), nhưng khi có tính từ đứng trước mang nghĩa miêu tả có thể dùng **vuotena** (*se oli vaikeana vuotena*).",
            "**tämä → tänä** (*tänä päivänä, tänä iltana, tänä vuonna*); **koti → kotona** (ở nhà, bất quy tắc *o* thay vì *i*!); **täysi → täynnä** (đầy ắp, đồng hóa *tn → nn*).",
            "Các động từ đi kèm Essiivi: **pitää jotakin jonakin** (coi cái gì là gì: *Pidän häntä **ystävänä***), **pysyä jonakin** (vẫn giữ trạng thái: *Pysy **terveenä**!*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Olen **kotona** **maanantaina** ja **tiistaina**.", "Thứ Hai và thứ Ba tôi ở nhà.", "kotona (bất quy tắc); các thứ trong tuần dùng -na/-nä."),
            GrammarRichExample("Dễ", "Työskentelen **lääkärinä** sairaalassa.", "Tôi làm việc với tư cách bác sĩ ở bệnh viện.", "Vai trò/nghề nghiệp: lääkäri → lääkärinä."),
            GrammarRichExample("Trung bình", "**Lapsena** asuin maalla, mutta **tänä vuonna** muutin Helsinkiin.", "Hồi nhỏ tôi sống ở quê, nhưng năm nay tôi chuyển đến Helsinki.", "lapsi → lapsena; tämä vuosi → tänä vuonna."),
            GrammarRichExample("Trung bình", "Pidän häntä luotettavana **ystävänä** ja hyvänä **kollegana**.", "Tôi coi anh ấy là một người bạn đáng tin cậy và một đồng nghiệp tốt.", "pitää + partitiivi + essiivi."),
            GrammarRichExample("Khó", "Bussi oli aamulla aivan **täynnä**, ja kahvi piti juoda **kylmänä**.", "Buổi sáng xe buýt hoàn toàn chật kín, và cà phê phải uống nguội.", "täysi → täynnä; kylmä → kylmänä (trạng thái của đối tượng)."),
            GrammarRichExample("Khó", "Pysykää **terveinä** ja muistakaa, että **uutena asiakkaana** saatte alennuksen!", "Hãy giữ gìn sức khỏe và nhớ rằng với tư cách khách hàng mới các bạn được giảm giá!", "số nhiều: terveinä; số ít thân mạnh: uutena asiakkaana.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Työskentelen opettaja / lääkäri.", "Työskentelen opettajana / lääkärinä.", "Với động từ työskennellä / toimia (làm nghề/đóng vai trò), bắt buộc chia Essiivi (-na/-nä)."),
            GrammarMistakeItem("Asun koti / kotina.", "Olen kotona.", "Ở nhà là dạng bất quy tắc 'kotona' (không dùng 'kotina' hay 'kodissa' khi nói chung ở nhà)."),
            GrammarMistakeItem("Tänä vuotena 2026 / uudenna.", "Vuonna 2026 / uutena.", "Chỉ năm dùng 'vuonna'; Essiivi dùng THÂN MẠNH (uute- + -na = uutena, không hạ t→d!).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Essiivi (-na/-nä) vs. Translatiivi (-ksi)",
                differenceVi = "Essiivi chỉ trạng thái TĨNH / HIỆN TẠI ('đang là...'). Translatiivi chỉ sự BIẾN ĐỔI / KẾT QUẢ ('trở thành...').",
                exampleFi = "Olen **opettajana** (Tôi đang làm giáo viên) ≠ Valmistun **opettajaksi** (Tôi tốt nghiệp thành giáo viên).",
                exampleVi = "Tĩnh = -na/-nä; Biến đổi = -ksi."
            ),
            GrammarComparisonItem(
                otherStructureVi = "Olen opettaja (Nom.) vs. Olen opettajana (Ess.)",
                differenceVi = "'Olen opettaja' nói nghề nghiệp lâu dài, định danh bản thân. 'Olen opettajana tällä kurssilla' nhấn mạnh vai trò tạm thời trong hoàn cảnh cụ thể.",
                exampleFi = "Hän on **sairaanhoitaja** (nghề của cô ấy) ≠ Hän on täällä **sairaanhoitajana** (đang đảm nhiệm vai trò ở đây).",
                exampleVi = "Cả hai đều đúng, khác nhau ở sắc thái tạm thời/vai trò."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Essiivi giữ nguyên đuôi *-na/-nä* rất rõ (*maanantaina, kotona, opettajana*), chỉ rút gọn ở các đại từ/cụm quen thuộc (*tänä vuonna → tänä vuonna / tänä vuon*, *ulkona → ulkon* ở một số phương ngữ).",
        registerPairs = listOf(
            "Olen täällä opettajana tänä vuonna." to "Mä oon tääl opettajana tänä vuonna.",
            "Lapsena olin aina ulkona." to "Lapsena mä olin aina ulkona.",
            "Oletko kotona perjantaina?" to "Ooks sä kotona perjantaina?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Essiivi = Đang đóng vai + Thứ/Ngày + Thân MẠNH':** Cứ thấy *thứ trong tuần (maanantaina)*, *hồi nhỏ (lapsena)*, *làm nghề gì (työskentelen -na)* → gắn **-na/-nä** vào THÂN MẠNH (*uutena, tyttönä, asiakkaana*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Essiivi số ít cho 'uusi työntekijä' (nhân viên mới).", "uutena työntekijänä", "uusi → thân mạnh uute- + -na (có u); työntekijä + -nä."),
            GrammarSelfCheckItem("2. Điền dạng đúng: 'Hän on ollut ____ (asiakas) jo monta vuotta.'", "asiakkaana", "asiakas có K-P-T ngược → thân mạnh asiakkaa- + -na."),
            GrammarSelfCheckItem("3. Dịch: 'Hôm nay tôi ở nhà, thứ Sáu tôi làm việc với tư cách hướng dẫn viên (opas).'", "Tänään olen kotona, perjantaina työskentelen oppaana.", "opas → oppaana (p→pp, K-P-T ngược lên mạnh).")
        )
    ),

    "translatiivi_miksi" to GrammarFormulaDetail(
        formulaId = "translatiivi_miksi",
        meaningAndUsageVi = """
            **Translatiivi (Cách biến đổi / ngôn ngữ / mục đích — *-ksi*, câu hỏi *Miksi?*):** diễn tả sự **thay đổi trạng thái** ("trở thành..."), **ngôn ngữ** ("bằng tiếng..."), **thời hạn dự kiến** ("cho đến / trong vòng...") và nhiều cụm chỉ mục đích, cảm xúc.

            **Khi nào dùng:**
            • **Biến đổi trạng thái (tulla, muuttua, kasvaa, valmistua, päästä, maalata):** *Ilma muuttuu **kylmäksi*** (Trời chuyển lạnh), *Opiskelen **lääkäriksi*** (Tôi học để làm bác sĩ), *Maalaan seinän **valkoiseksi*** (Tôi sơn tường thành màu trắng).
            • **Bằng ngôn ngữ nào:** *Puhutaan **suomeksi*** (Nói bằng tiếng Phần Lan), *Mitä tämä on **englanniksi**?* (Cái này tiếng Anh là gì?).
            • **Thời hạn đích / cho dịp nào:** *Tulen kotiin **jouluksi*** (Tôi về nhà kịp dịp Giáng sinh), *Tehtävä on valmis **perjantaiksi*** (xong trước thứ Sáu), *Vuokrasin auton **viikoksi*** (thuê xe cho 1 tuần).
            • **Thứ tự & cảm xúc cố định:** ***ensiksi*** (trước hết), ***toiseksi*** (thứ hai là), ***lopuksi*** (cuối cùng), ***onneksi*** (may mắn thay), ***valitettavasti / ikäväkseni*** (tiếc thay cho tôi).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) + -ksi",
                detailVi = "• **Đuôi -ksi KHÔNG đổi theo hòa âm nguyên âm** (vì *i* trung tính)!\n• K-P-T thuận → **YẾU**: *helppo → helpoksi*, *tarkka → tarkaksi*, *pitkä → pitkäksi*, *palkka → palkaksi*, *englanti → englanniksi*.\n• K-P-T ngược → **MẠNH**: *rikas → rikkaaksi*, *valmis → valmiiksi*, *terve → terveeksi*, *työtön → työttömäksi*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Lưu ý thân biến đổi -i cũ, -si, -nen",
                detailVi = "• *suomi → suomeksi*, *pieni → pieneksi*, *suuri → suureksi*.\n• *uusi → uudeksi*, *vuosi → vuodeksi*, *kuukausi → kuukaudeksi*.\n• *suomalainen → suomalaiseksi*, *iloinen → iloiseksi*, *valkoinen → valkoiseksi*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Translatiivi số nhiều (-iksi) và khi gắn hậu tố sở hữu (-kse-)",
                detailVi = "• Số nhiều: thân số nhiều YẾU (-i-) + **-ksi** (*iloisiksi, valmiiksi, pitkiksi, vanhoiksi, ystäviksi*).\n• Khi gắn hậu tố sở hữu (*-ni, -si, -nsa/-Vn, -mme, -nne*), đuôi **-ksi → -kse-**: *onnekseni* (may cho tôi), *mielikseni* (cho vừa lòng tôi), *hämmästyksekseni* (trước sự ngạc nhiên của tôi), *avukseen* (để giúp mình)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Translatiivi số ít & số nhiều theo 5 nhóm",
                headers = listOf("Nhóm từ", "Số ít (-ksi)", "Số nhiều (-iksi)"),
                rows = listOf(
                    listOf("K-P-T thuận (YẾU)", "helpoksi, pitkäksi, englanniksi", "helpoiksi, pitkiksi, —"),
                    listOf("K-P-T ngược (MẠNH)", "rikkaaksi, valmiiksi, terveeksi", "rikkaiksi, valmiiksi, terveiksi"),
                    listOf("-i cũ / -si", "suomeksi, pieneksi, uudeksi", "pieniksi, uusiksi"),
                    listOf("-nen", "valkoiseksi, iloiseksi, tutuksi", "valkoisiksi, iloisiksi, tutuiksi"),
                    listOf("Với hậu tố sở hữu (-kse-)", "onnekseni, iloksesi, hyödykseen", "—")
                ),
                footnoteVi = "Tên ngôn ngữ trong tiếng Phần Lan KHÔNG viết hoa chữ cái đầu: suomeksi, ruotsiksi, englanniksi, vietnamiksi."
            )
        ),
        exceptionsVi = listOf(
            "**tulla + Translatiivi** nghĩa là 'trở nên/trở thành': *Hänestä tuli **lääkäri*** (có thể dùng Nom. ở cấu trúc *jostakusta tulee joku*, nhưng với tính từ hoặc *muuttua/tulla + adj* dùng Translatiivi: *Hän tuli **iloiseksi***, *Tulen **hulluksi***!).",
            "**luulla + Partitiivi + Translatiivi** (nhầm tưởng ai/cái gì là gì): *Luulin häntä **suomalaiseksi*** (Tôi cứ tưởng anh ấy là người Phần Lan).",
            "**sanoa / kutsua + Partitiivi + Translatiivi** (gọi ai/cái gì là gì): *Häntä kutsutaan **Mikoksi*** (Anh ấy được gọi là Mikko)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Miten tämä sanotaan **suomeksi** ja **englanniksi**?", "Câu này nói thế nào bằng tiếng Phần Lan và tiếng Anh?", "suomi → suomeksi; englanti → englanniksi (nt→nn)."),
            GrammarRichExample("Dễ", "Opiskelen **sairaanhoitajaksi** ja valmistun ensi **vuodeksi**.", "Tôi học để làm điều dưỡng và tốt nghiệp kịp năm sau.", "vuosi → vuodeksi (-si → -de-)."),
            GrammarRichExample("Trung bình", "Sää muuttui äkkiä **kylmäksi**, mutta **onneksi** otin takin mukaan.", "Thời tiết bỗng chuyển lạnh, nhưng may thay tôi đã mang theo áo khoác.", "muuttua + -ksi; onni → onneksi."),
            GrammarRichExample("Trung bình", "Vuokrasimme mökin **viikoksi** ja maalasimme oven **siniseksi**.", "Chúng tôi thuê nhà gỗ cho 1 tuần và sơn cánh cửa màu xanh dương.", "viikko → viikoksi (kk→k); sininen → siniseksi."),
            GrammarRichExample("Khó", "Luulin harjoitusta **vaikeaksi**, mutta lopulta se osoittautui melko **helpoksi**.", "Tôi cứ tưởng bài tập khó, nhưng cuối cùng nó lại tỏ ra khá dễ.", "luulla / osoittautua + -ksi; helppo → helpoksi (pp→p)."),
            GrammarRichExample("Khó", "**Ensiksi** korjaamme virheet, ja **onnekseni** kaikki paperit saatiin **valmiiksi** **perjantaiksi**.", "Trước hết ta sửa lỗi, và may cho tôi là mọi giấy tờ đã xong kịp thứ Sáu.", "onnekseni (-ksi → -kse- + -ni); valmis → valmiiksi.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Kirjoitan suomessa / suomella.", "Kirjoitan suomeksi.", "Khi nói viết/dịch/giải thích BẰNG ngôn ngữ nào, luôn dùng Translatiivi (-ksi), KHÔNG dùng -ssa hay -lla."),
            GrammarMistakeItem("Hän tuli iloinen.", "Hän tuli iloiseksi.", "tulla + tính từ mang nghĩa 'trở nên...' bắt buộc dùng Translatiivi (iloiseksi)."),
            GrammarMistakeItem("Olen töissä viikoksi.", "Olen lomalla viikon / Lähden matkalle viikoksi.", "Translatiivi 'viikoksi' dùng cho kế hoạch/thời hạn đi tới đâu (lähden viikoksi, vuokraan viikoksi); thời lượng tĩnh dùng 'viikon'.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "suomea (Partitiivi) vs. suomeksi (Translatiivi)",
                differenceVi = "Dùng **suomea** sau động từ *puhua, opiskella, ymmärtää, osata* (tân ngữ trực tiếp của hành động). Dùng **suomeksi** để chỉ phương tiện ngôn ngữ ('bằng tiếng Phần Lan'): *kirjoittaa suomeksi, kääntää suomeksi, lukea suomeksi, mitä se on suomeksi?*",
                exampleFi = "Puhun **suomea** (Tôi biết nói tiếng Phần) ≠ Puhutaan **suomeksi**! (Ta hãy nói chuyện bằng tiếng Phần nhé!)",
                exampleVi = "Phân biệt cực kỳ quan trọng từ trình độ A1–B1."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-ksi** gần như luôn rụng **-i** thành **-ks**: *suomeks, englanniks, valmiiks, onneks, ensiks, viikoks, kylmäks*.",
        registerPairs = listOf(
            "Mitä tämä on suomeksi?" to "Mitä tää on suomeks?",
            "Onneksi pääsimme valmiiksi." to "Onneks me saatiin se valmiiks.",
            "Hän opiskelee lääkäriksi." to "Se opiskelee lääkäriks."
        ),
        memoryTipDetailedVi = "**Mẹo '3B của Translatiivi -ksi':** **B**iến thành (*muuttua kylmäksi, opiskella lääkäriksi*), **B**ằng ngôn ngữ (*suomeksi*), **B**ao lâu / hạn chót (*viikoksi, perjantaiksi*). Nhớ đổi **-ksi → -kse-** khi gắn đuôi sở hữu (*onnekseni*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền dạng đúng: 'Käänsin tekstin ____ (englanti) ____ (suomi).'", "englannista suomeksi", "Dịch TỪ tiếng nào (-sta) SANG tiếng nào (-ksi): englannista suomeksi."),
            GrammarSelfCheckItem("2. Điền dạng đúng: 'Tämä työ tuli lopulta ____ (valmis) ____ (torstai).'", "valmiiksi torstaiksi", "valmis → valmiiksi (K-P-T ngược/thân -ii-); torstai → torstaiksi."),
            GrammarSelfCheckItem("3. Gắn hậu tố sở hữu ngôi 'minä' vào 'onneksi' (may cho tôi).", "onnekseni", "Trước hậu tố sở hữu, -ksi luôn đổi thành -kse- + -ni → onnekseni.")
        )
    ),

    "abessiivi_ilman" to GrammarFormulaDetail(
        formulaId = "abessiivi_ilman",
        meaningAndUsageVi = """
            **Abessiivi (Cách thiếu vắng — *-tta/-ttä*, nghĩa là "không có..."):** diễn tả sự vắng mặt của một vật, điều kiện hay hành động.

            **Khi nào dùng:**
            • Với **danh từ**: trong tiếng Phần Lan hiện đại chủ yếu xuất hiện trong các **cụm cố định, văn phong trang trọng, báo chí, luật pháp, biển báo**: *maksutta* (miễn phí), *luvatta* (không phép), *syyttä* (vô cớ), *vaivatta* (không tốn công), *ongelmitta* (không trục trặc), *poikkeuksetta* (không ngoại lệ), *tauotta* (không ngừng nghỉ), *tuloksetta* (không kết quả).
            • Với **động từ (MA-infinitiivi Abessiivi *-matta/-mättä*)**: CỰC KỲ PHỔ BIẾN hàng ngày! (*Lähdin kotoa **syömättä*** = Tôi ra khỏi nhà mà không ăn — xem thêm công thức #93).
            • Trong giao tiếp thường ngày với danh từ thông thường, người Phần Lan chuộng **ilman + Partitiivi** (*ilman rahaa, ilman takkia, ilman sokeria*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) + -tta / -ttä",
                detailVi = "• K-P-T thuận → **YẾU**: *lupa → luvatta* (p→v), *tauko → tauotta* (k→∅), *pakko → pakotta* (kk→k), *tulos → tuloksetta*, *syy → syyttä*.\n• K-P-T ngược → **MẠNH**: *este → esteettä*, *kiire → kiireettä*, *puute → puutteetta*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Hòa âm nguyên âm",
                detailVi = "• a, o, u → **-tta**: *rahatta, luvatta, maksutta, vaivatta, tauotta, ongelmitta*.\n• ä, ö, y hoặc chỉ e, i → **-ttä**: *syyttä, esteettä, kiireettä, häiriöttä, nälättä*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Abessiivi số nhiều (-itta / -ittä)",
                detailVi = "• Lấy thân số nhiều yếu (-i-) + **-tta/-ttä**: *ongelma → ongelmitta* (không gặp vấn đề gì), *vaikeus → vaikeuksitta* (không gặp khó khăn gì), *häiriö → häiriöittä* (không bị gián đoạn), *raja → rajoitta* (không giới hạn)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng các dạng Abessiivi thường gặp nhất (số ít & số nhiều)",
                headers = listOf("Từ gốc", "Abessiivi", "Nghĩa tiếng Việt (tương đương ilman + Part.)"),
                rows = listOf(
                    listOf("maksu (phí)", "maksutta", "miễn phí (ilman maksua)"),
                    listOf("lupa (sự cho phép)", "luvatta", "không xin phép (ilman lupaa)"),
                    listOf("syy (lý do)", "syyttä", "vô cớ (ilman syytä)"),
                    listOf("vaiva (công sức)", "vaivatta", "dễ dàng, không tốn công (ilman vaivaa)"),
                    listOf("tauko (giải lao)", "tauotta", "liên tục, không nghỉ (ilman taukoa)"),
                    listOf("poikkeus (ngoại lệ)", "poikkeuksetta", "không ngoại lệ (ilman poikkeusta)"),
                    listOf("ongelma (vấn đề — pl.)", "ongelmitta", "suôn sẻ, không trục trặc (ilman ongelmia)"),
                    listOf("raja (giới hạn — pl.)", "rajoitta", "không giới hạn (ilman rajoja)")
                ),
                footnoteVi = "Tránh dùng Abessiivi cho danh từ vật lý cụ thể như 'autotta' hay 'sokeritta' trong lời nói tự nhiên — hãy dùng 'ilman autoa', 'ilman sokeria'."
            )
        ),
        exceptionsVi = listOf(
            "**ilman** đi với **Partitiivi**, KHÔNG BAO GIỜ gộp cả *ilman* lẫn *-tta* (cấm viết *ilman rahatta*!). Chỉ chọn 1 trong 2: hoặc **ilman rahaa**, hoặc **rahatta**.",
            "Tính từ đứng trước danh từ Abessiivi cũng đồng dạng ở Abessiivi trong văn trang trọng (*suuretta vaivatta* = không tốn nhiều công sức), nhưng cách viết hiện đại ưu tiên *ilman suurta vaivaa*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Lapset pääsevät museoon **maksutta**.", "Trẻ em được vào bảo tàng miễn phí.", "maksu → maksutta (rất hay thấy trên biển báo Phần Lan)."),
            GrammarRichExample("Dễ", "Matka sujui alusta loppuun **ongelmitta**.", "Chuyến đi diễn ra suôn sẻ từ đầu đến cuối không gặp trục trặc gì.", "ongelma → ongelmitta (số nhiều)."),
            GrammarRichExample("Trung bình", "Kukaan ei saa olla poissa töistä **luvatta**.", "Không ai được phép nghỉ làm không xin phép.", "lupa → luvatta (p→v)."),
            GrammarRichExample("Trung bình", "Satoi vettä **tauotta** kolme päivää, ja etsimme avaimia **tuloksetta**.", "Trời mưa không ngớt suốt ba ngày, và chúng tôi tìm chìa khóa không có kết quả.", "tauko → tauotta (k→∅); tulos → tuloksetta."),
            GrammarRichExample("Khó", "Kaikki hakijat kutsuttiin haastatteluun **poikkeuksetta** ja **kiireettä**.", "Mọi ứng viên đều được mời phỏng vấn không ngoại lệ và không vội vã.", "poikkeus → poikkeuksetta; kiire → kiireettä."),
            GrammarRichExample("Khó", "Hän selvisi vaikeasta kokeesta **vaivatta** ja **epäilyksettä** ansaitsee parhaan arvosanan.", "Anh ấy vượt qua kỳ thi khó không chút vất vả và chắc chắn xứng đáng điểm cao nhất.", "vaiva → vaivatta; epäilys → epäilyksettä.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Juon kahvia ilman sokeritta.", "Juon kahvia ilman sokeria.", "KHÔNG ghép 'ilman' với đuôi -tta/-ttä (bị lặp nghĩa 'không' 2 lần)."),
            GrammarMistakeItem("Olin poissa lupatta.", "Olin poissa luvatta.", "Abessiivi hạ bậc K-P-T thuận (lupa → luvatta, tauko → tauotta)."),
            GrammarMistakeItem("Tulin kouluun repputta.", "Tulin kouluun ilman reppua.", "Với đồ vật đời thường, văn tự nhiên luôn dùng 'ilman + Partitiivi' chứ không chia Abessiivi.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Abessiivi danh từ (-tta) vs. ilman + Partitiivi",
                differenceVi = "Nghĩa tương đương nhau, nhưng Abessiivi ngắn gọn, mang sắc thái trạng từ/hành chính/báo chí (*maksutta, luvatta, ongelmitta*), còn *ilman + Partitiivi* dùng cho mọi danh từ trong đời sống (*ilman rahaa, ilman sinua*).",
                exampleFi = "Pääsy **maksutta** (biển báo) ≈ Pääsy **ilman maksua** (nói thường).",
                exampleVi = "Nắm 10 từ Abessiivi thông dụng là đủ đọc hiểu YKI B2!"
            ),
            GrammarComparisonItem(
                otherStructureVi = "Abessiivi (-tta/-ttä) vs. Partitiivi từ đuôi -e (-tta/-ttä)",
                differenceVi = "Trùng hình thức đuôi *-tta/-ttä*! Nhưng Partitiivi của từ đuôi *-e* dùng thân gốc YẾU 1 chữ e (*huonetta, osoitetta*), còn Abessiivi của từ đuôi *-e* dùng thân MẠNH 2 chữ e (*huoneetta, esteettä, kiireettä*).",
                exampleFi = "Etsin **huonetta** (Partitiivi: tìm phòng) ≠ **esteettä** (Abessiivi: không trở ngại).",
                exampleVi = "Nhìn số chữ 'e' để phân biệt ngay lập tức!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Abessiivi danh từ hiếm khi dùng trừ vài từ quá quen như *ongelmitta, maksutta, luvatta*; người nói hầu như luôn dùng **ilman + Partitiivi** (*ilman rahaa, ilman taukoo, ilman ongelmii*). Riêng động từ *-matta/-mättä* lại rất phổ biến (*tekemättä, syömättä*).",
        registerPairs = listOf(
            "Hän lähti pois luvatta." to "Se lähti pois ilman lupaa.",
            "Satoi tauotta koko päivän." to "Sato koko päivän ilman taukoo.",
            "Sisäänpääsy on maksutta." to "Sisään pääsee ilmaseks."
        ),
        memoryTipDetailedVi = "**Mẹo 'Abessiivi = Ilman viết gọn':** Nhớ bộ 6 từ vàng hay gặp nhất trong YKI B1–B2 và đời sống ở Phần Lan: **maksutta** (miễn phí), **luvatta** (không phép), **syyttä** (vô cớ), **tauotta** (liên tục), **vaivatta** (dễ dàng), **ongelmitta** (suôn sẻ).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Viết lại bằng Abessiivi 1 từ: 'ilman taukoa' (không nghỉ).", "tauotta", "tauko → thân yếu tauo- (k→∅) + -tta → tauotta."),
            GrammarSelfCheckItem("2. Viết lại bằng Abessiivi 1 từ: 'ilman ongelmia' (không vấn đề gì).", "ongelmitta", "ongelma → thân số nhiều ongelmi- + -tta → ongelmitta."),
            GrammarSelfCheckItem("3. Câu nào SAI: (A) ilman rahaa, (B) rahatta, (C) ilman rahatta?", "(C) ilman rahatta", "Không được dùng đồng thời 'ilman' và đuôi Abessiivi '-tta'.")
        )
    ),

    "komitatiivi_kanssa" to GrammarFormulaDetail(
        formulaId = "komitatiivi_kanssa",
        meaningAndUsageVi = """
            **Komitatiivi (Cách đồng hành — *-ine-* + hậu tố sở hữu, nghĩa là "cùng với..."):** diễn tả người đi cùng hoặc vật/đặc điểm đính kèm, chủ yếu dùng trong **văn viết trang trọng, báo chí, văn học, thông báo chính thức** (B2–C1).

            **Khi nào dùng:**
            • Đi cùng người thân/đoàn tùy tùng: *Presidentti saapui **puolisoineen*** (Tổng thống đến cùng phu nhân/phu quân), *Hän muutti Suomeen **perheineen*** (Anh ấy chuyển đến Phần Lan cùng gia đình).
            • Kèm theo bộ phận/đồ đạc/đặc điểm: *Asunto vuokrataan **kalusteineen*** (Căn hộ cho thuê kèm nội thất), *Kaupunki **kaikkine puistoineen*** (Thành phố cùng tất cả công viên của nó).
            • Lưu ý đặc biệt: Hình thức Komitatiivi **luôn có dấu hiệu số nhiều *-i-***, ngay cả khi thực tế chỉ có 1 người/1 vật (*perheineen* = cùng gia đình [1 gia đình] hoặc cùng các gia đình)!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tạo thân số nhiều MẠNH (kết thúc bằng -i-)",
                detailVi = "• Vì hậu tố **-ine-** mở âm tiết phía trước, K-P-T thuận giữ **MẠNH**, K-P-T ngược nâng lên **MẠNH**:\n• *perhe → perhei-*, *lapsi → lapsi-*, *vaimo → vaimoi-*, *ystävä → ystävi-*, *kukka → kukki-*, *tavara → tavaroi-*, *kaikki → kaikki-*, *puoliso → puolisoi-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn -ne- + Hậu tố sở hữu BẮT BUỘC vào danh từ",
                detailVi = "• Danh từ ở Komitatiivi **bắt buộc** phải mang hậu tố sở hữu phù hợp với chủ ngữ:\n  - *minä* → **-ineni** (*perheineni* = cùng gia đình tôi)\n  - *sinä* → **-inesi** (*perheinesi*)\n  - *hän / he* → **-ineen** (*perheineen* — dạng phổ biến nhất!)\n  - *me* → **-inemme** (*perheinemme*)\n  - *te* → **-inenne** (*perheinenne*)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Tính từ đứng trước chỉ gắn -ine- (KHÔNG gắn hậu tố sở hữu!)",
                detailVi = "• *uusi perhe* → ***uusine** perheineen* (KHÔNG viết *uusineen perheineen*!)\n• *pieni lapsi* → ***pienine** lapsineen*\n• *kaikki tavarat* → ***kaikkine** tavaroineen*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Komitatiivi theo 6 ngôi sở hữu (mẫu: perhe = gia đình)",
                headers = listOf("Chủ ngữ", "Komitatiivi", "Tương đương đời thường (kanssa)"),
                rows = listOf(
                    listOf("minä", "perheineni", "perheeni kanssa"),
                    listOf("sinä", "perheinesi", "perheesi kanssa"),
                    listOf("hän", "perheineen", "perheensä kanssa"),
                    listOf("me", "perheinemme", "perheemme kanssa"),
                    listOf("te", "perheinenne", "perheenne kanssa"),
                    listOf("he", "perheineen", "perheensä kanssa")
                ),
                footnoteVi = "Cụm tính từ + danh từ: kaikkine tavaroineen (cùng toàn bộ đồ đạc), pienine lapsineen (cùng các con nhỏ)."
            )
        ),
        exceptionsVi = listOf(
            "**Không phân biệt số ít/số nhiều:** *Hän tuli **vaimoineen*** vẫn viết dạng có *-i-* dù chỉ có một người vợ. Bối cảnh quyết định số lượng.",
            "Hậu tố sở hữu ngôi 3 ở Komitatiivi là **-en** (tức *-ine- + -en = -ineen*), không dùng *-inensa* trong tiếng Phần Lan hiện đại."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Hän muutti Suomeen **perheineen**.", "Anh ấy đã chuyển đến Phần Lan cùng với gia đình mình.", "perhe → perheineen (= perheensä kanssa)."),
            GrammarRichExample("Dễ", "Tulemme juhliin **lapsinemme**.", "Chúng tôi sẽ đến bữa tiệc cùng với các con của chúng tôi.", "me → lapsinemme."),
            GrammarRichExample("Trung bình", "Presidentti saapui tilaisuuteen **puolisoineen**.", "Tổng thống đã đến buổi lễ cùng phu nhân/phu quân.", "puoliso → puolisoineen (rất hay gặp trên báo Yle)."),
            GrammarRichExample("Trung bình", "Vuokraan kalustetun asunnon **kaikkine tavaroineen**.", "Tôi cho thuê căn hộ đầy đủ đồ đạc cùng tất cả vật dụng của nó.", "kaikki → kaikkine (không hậu tố sở hữu) + tavaroineen."),
            GrammarRichExample("Khó", "Naapurimme lähti pitkälle matkalle **pienine lapsineen** ja **koirineen**.", "Hàng xóm của chúng tôi đã đi du lịch dài ngày cùng con nhỏ và chú chó của họ.", "pieni → pienine; lapsineen; koira → koirineen."),
            GrammarRichExample("Khó", "Lähden lomalle **hyvine ystävineni** nauttimaan kesästä **kaikkine iloineen**.", "Tôi đi nghỉ mát cùng những người bạn tốt để tận hưởng mùa hè cùng mọi niềm vui của nó.", "minä → hyvine ystävineni; ilo → iloineen.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän tuli perheine / vaimoine.", "Hän tuli perheineen / vaimoineen.", "Danh từ ở Komitatiivi BẮT BUỘC phải có hậu tố sở hữu (-ni, -si, -en, -mme, -nne)."),
            GrammarMistakeItem("Hän saapui pienineen lapsineen.", "Hän saapui pienine lapsineen.", "Tính từ đứng trước KHÔNG mang hậu tố sở hữu, chỉ danh từ chính mới mang."),
            GrammarMistakeItem("Hän tuli ystävineen kanssa.", "Hän tuli ystävineen / ystävänsä kanssa.", "Không bao giờ dùng 'kanssa' đi kèm Komitatiivi vì bản thân -ine- đã mang nghĩa 'cùng với'.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Komitatiivi (-ine- + sở hữu) vs. Genetiivi + kanssa",
                differenceVi = "Nghĩa gần như giống hệt, nhưng *Genetiivi + kanssa* là cách nói tự nhiên hàng ngày và dùng được với cả người khác không thuộc chủ ngữ (*menin Mikan kanssa*). Komitatiivi trang trọng, súc tích và luôn gắn với chủ thể sở hữu (*menin perheineni*).",
                exampleFi = "Hän asuu täällä **perheensä kanssa** (đời thường) = Hän asuu täällä **perheineen** (báo chí/trang trọng).",
                exampleVi = "Trong bài viết trang trọng YKI B2, dùng 1–2 cụm Komitatiivi sẽ ăn điểm rất cao."
            )
        ),
        registerComparisonVi = "Komitatiivi là dấu ấn rõ rệt của **kirjakieli** (báo chí, văn học, bài phát biểu). Trong **puhekieli**, người Phần Lan hầu như luôn thay bằng **Genetiivi + kanssa / kaa** (*perheen kaa, lasten kaa, vaimon kaa*).",
        registerPairs = listOf(
            "Hän tuli juhliin perheineen." to "Se tuli juhliin sen perheen kaa.",
            "Lähden matkalle ystävineni." to "Mä lähen matkalle mun kavereitten kaa.",
            "Talo myydään kaikkine tavaroineen." to "Talo myydään kaikkien tavaroitten kaa."
        ),
        memoryTipDetailedVi = "**Mẹo 'Komitatiivi = -ine- + chủ sở hữu':** Nhớ câu mẫu báo chí kinh điển ***Presidentti saapui puolisoineen*** (Tổng thống đến cùng phu nhân). Danh từ có *-een*, tính từ phía trước chỉ dừng ở *-ine* (*uusine autoineen*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Viết lại bằng Komitatiivi: 'Hän muutti Tampereelle vaimonsa kanssa.'", "Hän muutti Tampereelle vaimoineen.", "vaimo → thân số nhiều vaimoi- + -ne- + -en → vaimoineen."),
            GrammarSelfCheckItem("2. Viết lại bằng Komitatiivi: 'Me lähdemme lomalle lastemme kanssa.'", "Me lähdemme lomalle lapsinemme.", "lapsi → lapsi- + -ne- + -mme (vì chủ ngữ là me)."),
            GrammarSelfCheckItem("3. Sửa lỗi sai: 'Hän saapui uusineen kenkineen.'", "Hän saapui uusine kenkineen.", "Tính từ 'uusine' không mang hậu tố sở hữu -en.")
        )
    )
)
