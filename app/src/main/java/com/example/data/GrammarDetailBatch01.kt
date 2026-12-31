package com.example.data

/**
 * Rich Grammar Details — Batch 01 (Formulas #1–#8):
 * Vokaaliharmonia, K-P-T (suora & käänteinen), Verbityypit 1–5.
 */
internal val grammarDetailBatch01: Map<String, GrammarFormulaDetail> = mapOf(
    "vokaaliharmonia" to GrammarFormulaDetail(
        formulaId = "vokaaliharmonia",
        meaningAndUsageVi = """
            Hòa âm nguyên âm (**vokaaliharmonia**) là quy tắc phát âm và chính tả cốt lõi nhất của tiếng Phần Lan: trong một từ đơn (không phải từ ghép), nguyên âm sau (**a, o, u**) và nguyên âm trước (**ä, ö, y**) không đứng cùng nhau. Do đó, mọi đuôi cách, đuôi động từ và hậu tố có 2 biến thể (sau vs. trước) bắt buộc phải chọn biến thể khớp với gốc từ.

            **Khi nào áp dụng:**
            • Khi gắn mọi đuôi cách có a/ä, o/ö, u/y: *-ssa/-ssä, -sta/-stä, -lla/-llä, -lta/-ltä, -na/-nä, -a/-ä, -ta/-tä, -tta/-ttä*.
            • Khi chia động từ: *-vat/-vät, -nut/-nyt, -ko/-kö, -kaa/-kää, -maan/-mään, -taan/-tään*.
            • Khi gắn tiểu từ nối: *-ko/-kö, -kaan/-kään, -han/-hän, -pa/-pä*.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Phân loại 3 nhóm nguyên âm tiếng Phần Lan",
                detailVi = "• Nguyên âm sau (takavokaalit): **a, o, u**\n• Nguyên âm trước (etuvokaalit): **ä, ö, y**\n• Nguyên âm trung tính (neutraalit vokaalit): **e, i** (đi được với cả hai nhóm)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Kiểm tra gốc từ để chọn đuôi",
                detailVi = "• Nếu từ chứa ít nhất MỘT chữ **a, o, u** → chọn đuôi nhóm sau (**-ssa, -lla, -a, -vat, -ko**): *talo → talossa, katu → kadulla, auto → autoa, opiskelija → opiskelijalla*.\n• Nếu từ chỉ chứa **ä, ö, y** (có hoặc không có e, i) → chọn đuôi nhóm trước (**-ssä, -llä, -ä, -vät, -kö**): *kylä → kylässä, työ → työssä, pöytä → pöydällä*.\n• Nếu từ CHỈ chứa **e, i** (không có a/o/u) → chọn đuôi nhóm trước (**-ssä, -llä, -ä**): *Helsinki → Helsingissä, kieli → kielessä, meri → merellä*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Quy tắc cho từ ghép (yhdyssana)",
                detailVi = "Với từ ghép, hòa âm nguyên âm CHỈ tính theo **từ đứng cuối cùng** (từ chính), không tính từ đứng trước: *jää + kaappi → jääkaapissa* (vì *kaappi* có a); *työ + paikka → työpaikalla* (vì *paikka* có a); *kesä + mökki → kesämökillä* (vì *mökki* có ö); *talo + yhtiö → taloyhtiössä* (vì *yhtiö* có y, ö)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu chọn đuôi theo 3 nhóm nguyên âm",
                headers = listOf("Loại gốc từ", "Ví dụ gốc", "Gắn -ssa/-ssä & -a/-ä"),
                rows = listOf(
                    listOf("Có a, o, u", "talo, kauppa, bussi", "talossa, kauppaa, bussissa"),
                    listOf("Có ä, ö, y", "kylä, pöytä, syksy", "kylässä, pöytää, syksyllä"),
                    listOf("Chỉ có e, i", "Helsinki, kieli, tie", "Helsingissä, kieltä, tiellä"),
                    listOf("Từ ghép (xét từ cuối)", "jääkaappi, taloyhtiö", "jääkaapissa, taloyhtiössä")
                ),
                footnoteVi = "Các đuôi chỉ chứa e hoặc i (-lle, -ksi, -lleen, -in) không có 2 biến thể nên giữ nguyên cho mọi từ."
            )
        ),
        exceptionsVi = listOf(
            "Từ mượn nước ngoài đôi khi chứa cả a/o/u và ä/ö/y trong cùng 1 từ (vd *olympialaiset, analyysi, amatööri, kruunupyyläinen*). Quy tắc chuẩn (Kotus): xét nguyên âm **cuối cùng** thuộc nhóm sau/trước — nếu là y/ä/ö ở âm tiết cuối thì dùng đuôi trước (*analyysissä, amatöörillä*, đôi khi một số từ như *marttyyri* cho phép cả *-lla/-llä* tùy cách phát âm).",
            "Các đuôi không có a/o/u/ä/ö/y như **-lle** (allatiivi), **-ksi** (translatiivi), **-kin** không đổi theo hòa âm (*talolle, kylälle, taloksi, kyläksi*).",
            "Một vài từ ngắn đặc biệt: **meri → merta** (partitiivi dùng -ta dù chỉ có e, i!), **veri → verta** (bất quy tắc lịch sử; nhưng inessiivi vẫn là *meressä, veressä*!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Asun pienessä **talossa**.", "Tôi sống trong một ngôi nhà nhỏ.", "talo có a, o → -ssa; pieni chỉ có i, e → pienessä."),
            GrammarRichExample("Dễ", "Opiskelen suomea **Helsingissä**.", "Tôi học tiếng Phần Lan ở Helsinki.", "Helsinki chỉ có e, i → dùng đuôi trước -ssä."),
            GrammarRichExample("Trung bình", "Maito on **jääkaapissa** ja kahvi on **pöydällä**.", "Sữa ở trong tủ lạnh và cà phê ở trên bàn.", "Từ ghép jääkaappi xét theo kaappi → -ssa; pöytä có ö, ä → -llä."),
            GrammarRichExample("Trung bình", "He **syövät** lounasta **työpaikalla**.", "Họ ăn trưa ở nơi làm việc.", "syödä → -vät; työpaikka xét từ cuối paikka → -lla."),
            GrammarRichExample("Khó", "**Tiedätkö**, milloin bussi lähtee **lentokentältä**?", "Bạn có biết khi nào xe buýt khởi hành từ sân bay không?", "tietää → -kö; lentokenttä xét kenttä (chỉ có e, ä) → -ltä."),
            GrammarRichExample("Khó", "Keskustelimme **taloyhtiössä** uuden **kesämökkiä** koskevan säännön **merkityksestä**.", "Chúng tôi đã thảo luận ở công ty quản lý tòa nhà về ý nghĩa của quy định mới liên quan đến nhà nghỉ hè.", "taloyhtiö → -ssä; kesämökki → -ä; merkitys → -stä.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Asun Helsingissa.", "Asun Helsingissä.", "Từ chỉ có e và i (không có a, o, u) bắt buộc đi với nhóm nguyên âm trước (-ssä, -llä, -ä)."),
            GrammarMistakeItem("Ruoka on jääkaapissä.", "Ruoka on jääkaapissa.", "Từ ghép jää + kaappi chỉ xét từ đứng cuối (kaappi có a), nên phải dùng -ssa."),
            GrammarMistakeItem("He asuvät Espoossa.", "He asuvat Espoossa.", "Động từ asua có nguyên âm sau a, u nên ngôi he phải là -vat, không phải -vät.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Từ chứa e/i + a/o/u vs. Từ CHỈ chứa e/i",
                differenceVi = "e và i là nguyên âm trung tính: hễ có MỘT nguyên âm sau (a/o/u) đi chung, cả từ lập tức theo nhóm sau; chỉ khi đứng hoàn toàn không có a/o/u thì e/i mới kéo theo nhóm trước.",
                exampleFi = "**kieli → kielessä** (chỉ e, i → -ssä) ≠ **kilo → kilossa** (có o → -ssa)",
                exampleVi = "Chỉ cần quét mắt tìm a, o, u trong từ chính cuối cùng."
            )
        ),
        registerComparisonVi = "Hòa âm nguyên âm áp dụng chặt chẽ như nhau trong cả **kirjakieli** lẫn **puhekieli**. Ngay cả khi rút gọn âm cuối trong văn nói, nguyên âm trước/sau vẫn giữ đúng cặp (*Helsingis, pöydäl, tykkääks sä, asuuks se*).",
        registerPairs = listOf(
            "Oletko Helsingissä?" to "Ooks sä Helsingis?",
            "Lähdetkö kotiin?" to "Läheks sä kotiin?",
            "En tiedäkään." to "En tiiäkään."
        ),
        memoryTipDetailedVi = "**Mẹo 3 giây 'Săn A-O-U':** Nhìn vào từ cuối cùng — thấy có **a, o hoặc u** → chọn ngay đuôi không chấm (**-ssa, -lla, -a, -ko, -vat**). Không thấy bất kỳ a/o/u nào → chọn ngay đuôi có chấm (**-ssä, -llä, -ä, -kö, -vät**). Nhớ thêm 2 ngoại lệ partitiivi: *meri → merta*, *veri → verta*.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia inessiivi (-ssa/-ssä) cho từ 'keittiö' (nhà bếp).", "keittiössä", "keittiö chứa ö (nguyên âm trước) nên dùng -ssä."),
            GrammarSelfCheckItem("2. Chia inessiivi cho từ ghép 'työpaikka' (nơi làm việc).", "työpaikassa", "Từ ghép chỉ xét từ cuối 'paikka' (có a) và áp dụng K-P-T kk → k → työpaikassa."),
            GrammarSelfCheckItem("3. Gắn hậu tố hỏi -ko/-kö vào 'hän tietää' (anh ấy biết).", "tietääkö", "tietää có ä (nguyên âm trước) nên chọn -kö → tietääkö.")
        )
    ),

    "kpt_suora" to GrammarFormulaDetail(
        formulaId = "kpt_suora",
        meaningAndUsageVi = """
            Biến âm **K-P-T thuận (suora astevaihtelu: Mạnh → Yếu)** là hiện tượng các phụ âm **k, p, t** (đứng ở ranh giới giữa âm tiết cuối và âm tiết áp chót) yếu đi khi âm tiết cuối bị **đóng lại** bởi một đuôi kết thúc bằng phụ âm (như *-n, -t, -ssa, -sta, -lla, -lta, -lle, -ksi*).

            **Khi nào dùng:**
            • Danh từ & tính từ kết thúc bằng nguyên âm (trừ đuôi *-e*): khi chia sang Genetiivi (*-n*), số nhiều Nominatiivi (*-t*), Inessiivi (*-ssa*), Elatiivi (*-sta*), Adessiivi (*-lla*), Ablatiivi (*-lta*), Allatiivi (*-lle*), Translatiivi (*-ksi*).
            • Động từ nhóm 1: ở 4 ngôi *minä, sinä, me, te*, dạng phủ định hiện tại (*en/et/ei...*), mệnh lệnh *sinä*, và thể bị động.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Kiểm tra xem từ có cặp phụ âm K-P-T ở ranh giới âm tiết cuối không",
                detailVi = "Chỉ biến âm khi **k, p, t** nằm ngay trước nguyên âm cuối của thân từ (âm tiết cuối): *pan**kk**i → pan**k**in*, *kau**pp**a → kau**p**assa*, *ka**tt**o → ka**t**olla*. Không biến âm nếu đứng ở đầu từ (*kauppa* giữ nguyên chữ k đầu) hoặc đứng trong cụm *sk, st, sp, tk, hk* (*matka → matkan*, *posti → postissa*, *lasku → laskun*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Áp dụng đúng 12 cặp chuyển đổi Mạnh → Yếu",
                detailVi = "• **Đôi → Đơn:** kk → k, pp → p, tt → t\n• **Đơn → Yếu:** k → ∅ (biến mất; hoặc k → j sau l/r + e, vd *kulkea → kuljen*, *särkeä → särjen*; k → v giữa hai u/y, vd *luku → luvun*, *kyky → kyvyn*), p → v, t → d\n• **Cụm mũi/lỏng → Đôi:** nk → ng, mp → mm, nt → nn, lt → ll, rt → rr."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Nhận biết các vị trí KHÔNG hạ bậc (giữ MẠNH)",
                detailVi = "• Danh từ: **Partitiivi số ít** (*pankkia, kauppaa*), **Illatiivi** (*pankkiin, kauppaan*), **Essiivi** (*pankkina, kauppana*), và trước hậu tố sở hữu gắn trực tiếp vào dạng gốc (*kauppani*).\n• Động từ nhóm 1: ngôi **hän** (*hän nukkuu, hän antaa*), ngôi **he** (*he nukkuvat*), phân từ **-va/-nut**, và MA-infinitiivi (*nukkumaan*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 1 · 12 cặp biến âm K-P-T thuận (Mạnh → Yếu)",
                headers = listOf("Cặp đổi", "Danh từ (Nom. → Gen.)", "Động từ nhóm 1 (Inf. → minä)"),
                rows = listOf(
                    listOf("kk → k", "pankki → pankin", "nukkua → nukun"),
                    listOf("pp → p", "kauppa → kaupan", "oppia → opin"),
                    listOf("tt → t", "katto → katon", "ottaa → otan"),
                    listOf("k → ∅", "joki → joen", "lukea → luen"),
                    listOf("p → v", "apu → avun", "leipoa → leivon"),
                    listOf("t → d", "katu → kadun", "tietää → tiedän"),
                    listOf("nk → ng", "Helsinki → Helsingin", "tinkiä → tingin"),
                    listOf("mp → mm", "kampa → kamman", "ampua → ammun"),
                    listOf("nt → nn", "ranta → rannan", "antaa → annan"),
                    listOf("lt → ll", "silta → sillan", "kieltää → kiellän"),
                    listOf("rt → rr", "parta → parran", "kertoa → kerron"),
                    listOf("k → j / v", "jälki → jäljen / luku → luvun", "kulkea → kuljen / pukea → puen")
                ),
                footnoteVi = "Lưu ý: k → v chỉ xảy ra khi k đứng giữa hai chữ u hoặc hai chữ y (luku → luvun, suku → suvun, kyky → kyvyn)."
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 2 · So sánh bậc Mạnh vs. Yếu ở danh từ 'kauppa' & động từ 'antaa'",
                headers = listOf("Vị trí / Ngôi", "kauppa (cửa hàng)", "antaa (cho)"),
                rows = listOf(
                    listOf("Gốc / hän", "kauppa (mạnh)", "hän antaa (mạnh)"),
                    listOf("Gen. / minä", "kaupan (yếu)", "minä annan (yếu)"),
                    listOf("Số nhiều Nom. / sinä", "kaupat (yếu)", "sinä annat (yếu)"),
                    listOf("Iness. / me", "kaupassa (yếu)", "me annamme (yếu)"),
                    listOf("Partitiivi / he", "kauppaa (mạnh)", "he antavat (mạnh)"),
                    listOf("Illatiivi / Phủ định", "kauppaan (mạnh)", "en anna / ei anna (yếu)")
                )
            )
        ),
        exceptionsVi = listOf(
            "Các cụm **sk, st, sp, tk, hk** KHÔNG biến âm K-P-T: *lasku → laskun*, *posti → postissa*, *matka → matkan*, *nahka → nahan* (riêng *hk* có vài từ cổ hay biến âm *h*, như *nahka → nahan* hoặc *nahkan*, *vihko → vihkon/vihon*; trong thực tế dùng *vihkon* phổ biến hơn).",
            "Nhiều từ mượn mới và tên riêng nước ngoài KHÔNG áp dụng K-P-T đơn (k/p/t đơn): *auto → auton* (KHÔNG phải *audon*!), *muki → mukin*, *bussi → bussin*, *Nato → Naton*, *Kela → Kelan*. Tuy nhiên từ mượn có phụ âm đôi thường vẫn hạ bậc: *pankki → pankin*, *taksi* (không có kk/pp/tt) → *taksin*, *netti → netissä*.",
            "Tên người thường không biến âm k/p/t đơn (*Mika → Mikan*, *Satu → Satun* hoặc *Sadun* tùy chủ nhân chọn), nhưng tên địa danh Phần Lan vẫn theo K-P-T (*Turku → Turussa*, *Helsinki → Helsingissä*, *Kokkola → Kokkolassa*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Käyn **pankissa** ja **kaupassa**.", "Tôi ghé ngân hàng và cửa hàng.", "kk → k (pankki), pp → p (kauppa)."),
            GrammarRichExample("Dễ", "Minä **luen** kirjaa, mutta hän **lukee** lehteä.", "Tôi đọc sách, còn anh ấy đọc báo.", "lukea: minä hạ k → ∅ (luen), hän giữ mạnh (lukee)."),
            GrammarRichExample("Trung bình", "Asun tämän **kadun** päässä, lähellä **rantaa**.", "Tôi sống ở cuối con phố này, gần bờ biển.", "katu → kadun (t → d); ranta ở partitiivi giữ mạnh (rantaa)."),
            GrammarRichExample("Trung bình", "Menen **kauppaan** ostamaan maitoa, mutta en **ota** muovipussia.", "Tôi đi vào cửa hàng mua sữa, nhưng tôi không lấy túi nilon.", "Illatiivi kauppaan giữ mạnh; phủ định en ota hạ tt → t."),
            GrammarRichExample("Khó", "**Kerron** sinulle kaiken **matkan** jälkeen, kun **olen** levännyt **Helsingissä**.", "Tôi sẽ kể cho bạn nghe mọi chuyện sau chuyến đi, khi tôi đã nghỉ ngơi ở Helsinki.", "kertoa → kerron (rt → rr); matka không đổi (tk); Helsinki → Helsingissä (nk → ng)."),
            GrammarRichExample("Khó", "**Suvun** vanha talo seisoo **joen** rannalla, ja sen **katon** korjaamiseen tarvitaan **apua**.", "Ngôi nhà cũ của dòng họ đứng bên bờ sông, và cần sự giúp đỡ để sửa mái nhà của nó.", "suku → suvun (k→v); joki → joen (k→∅); katto → katon (tt→t); apu ở partitiivi giữ mạnh (apua).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Menen pankkissa / Minä nukkun.", "Menen pankkiin / Käyn pankissa / Minä nukun.", "Inessiivi (-ssa) và ngôi minä (-n) đóng âm tiết nên phải hạ kk → k; còn Illatiivi (-in) giữ nguyên kk."),
            GrammarMistakeItem("Ostan uuden audon.", "Ostan uuden auton.", "auto là từ mượn nên không hạ t → d; giữ nguyên t thành auton."),
            GrammarMistakeItem("Hän ei nukkuu hyvin.", "Hän ei nuku hyvin.", "Động từ sau ei dùng thân yếu (giống ngôi minä bỏ -n), nên nukkua → ei nuku.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "K-P-T thuận (Mạnh → Yếu) vs. K-P-T ngược (Yếu → Mạnh)",
                differenceVi = "K-P-T thuận xảy ra ở từ gốc đang MẠNH (danh từ đuôi nguyên âm trừ -e, động từ nhóm 1) → yếu đi khi chia. K-P-T ngược xảy ra ở từ gốc đang YẾU (danh từ đuôi -e, -as, -in, động từ nhóm 3, 4, 6) → mạnh lên khi chia.",
                exampleFi = "Thuận: **pankki → pankin** | Ngược: **osoite → osoitteen**",
                exampleVi = "Nhìn đuôi từ gốc để biết đi hướng nào."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, K-P-T thuận vẫn giữ nguyên gần như hoàn toàn ở các cặp phổ biến (*kaupas, pankis, mä nukun, mä luen*), riêng chữ **d** (t → d) hay biến mất hoặc đọc lướt trong một số từ rất quen (*en tiiä* = *en tiedä*, *meijän* = *meidän*, *yheksän* = *yhdeksän*).",
        registerPairs = listOf(
            "Minä en tiedä." to "Mä en tiiä.",
            "Menen kauppaan ja käyn pankissa." to "Meen kauppaan ja käyn pankis.",
            "Minä annan sen sinulle." to "Mä annan sen sulle."
        ),
        memoryTipDetailedVi = "**Mẹo nhớ nhanh 3 nhóm K-P-T thuận:**\n1. Phụ âm đôi chặt bớt 1 chữ (**kk→k, pp→p, tt→t**).\n2. Phụ âm đơn tụt bậc (**k→∅, p→v, t→d**).\n3. Có n/l/r/m đi trước thì nuốt luôn k/p/t thành đôi (**nt→nn, lt→ll, rt→rr, mp→mm**, riêng **nk→ng**).\nVà nhớ: **Partitiivi số ít + Illatiivi + ngôi hän/he luôn giữ MẠNH!**",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia inessiivi (-ssa/-ssä) cho 'kauppa' (cửa hàng) và 'Turku'.", "kaupassa / Turussa", "pp → p (kaupassa); k → ∅ (Turussa)."),
            GrammarSelfCheckItem("2. Chia ngôi 'minä' và 'hän' cho động từ 'kertoa' (kể).", "minä kerron / hän kertoo", "minä hạ bậc rt → rr (kerron); ngôi hän giữ bậc mạnh (kertoo)."),
            GrammarSelfCheckItem("3. Chia Genetiivi (-n) cho 'luku' (con số/chương) và 'matka' (chuyến đi).", "luvun / matkan", "luku có k nằm giữa hai u → k → v (luvun); matka có cụm tk nên không biến âm (matkan).")
        )
    ),

    "kpt_kaanteinen" to GrammarFormulaDetail(
        formulaId = "kpt_kaanteinen",
        meaningAndUsageVi = """
            Biến âm **K-P-T ngược (käänteinen astevaihtelu: Yếu → Mạnh)** là chiều ngược lại của K-P-T thuận: từ ở dạng từ điển (nguyên mẫu / Nominatiivi số ít) đang ở **bậc yếu**, nên khi mở âm tiết để chia động từ hoặc biến cách danh từ/tính từ, phụ âm **phình lên bậc mạnh**.

            **Khi nào dùng:**
            • **Động từ nhóm 3** (*-la/-lä, -na/-nä, -ra/-rä, -sta/-stä*), **nhóm 4** (*-Vta/-Vtä*) và **nhóm 6** (*-eta/-etä*): nâng lên bậc mạnh ở **tất cả 6 ngôi hiện tại** (và cả phủ định hiện tại!).
            • **Danh từ & tính từ** kết thúc bằng phụ âm hoặc **-e**: nhóm *-e* (*osoite, vaate, taide*), nhóm *-as/-äs* (*rikas, asiakas, hammas*), nhóm *-is* (*raitis*), nhóm *-in* (*puhelin, soitin*), nhóm *-ton/-tön* (*työtön, maksamaton*), nhóm *-tar/-tär* (*tytär*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Nhận diện từ thuộc nhóm K-P-T ngược",
                detailVi = "Hễ thấy danh từ/tính từ đuôi **-e, -as/-äs, -in, -ton/-tön, -tar/-tär** hoặc động từ nhóm **3, 4, 6**, hãy cảnh giác: dạng từ điển đang ở bậc YẾU!"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Nâng phụ âm từ Yếu → Mạnh",
                detailVi = "• **Đơn → Đôi:** k → kk (*rikas → rikkaan*), p → pp (*opas → oppaan*), t → tt (*osoite → osoitteen*)\n• **Yếu → Đơn mạnh:** ∅ → k (*paeta → pakenen*, *tae → takeen*), v → p (*tavata → tapaan*, *tarve → tarpeen*), d → t (*taide → taiteen*, *sade → sateen*)\n• **Đôi/ng → Cụm mạnh:** nn → nt (*ranne → ranteen*), ll → lt (*kuunnella → kuuntelen*), rr → rt (*porras → portaan*), mm → mp (*hammas → hampaan*, *lämmetä → lämpenen*), ng → nk (*kangas → kankaan*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Biết vị trí giữ nguyên bậc YẾU",
                detailVi = "• Ở danh từ K-P-T ngược: chỉ **Nominatiivi số ít** và **Partitiivi số ít** giữ bậc yếu (*osoite → osoitetta*, *rikas → rikasta*, *hammas → hammasta*); tất cả các cách khác (*-n, -t, -ssa, -sta, -lla, -seen...*) đều lên bậc MẠNH (*osoitteen, osoitteessa, osoitteeseen*).\n• Ở động từ nhóm 3, 4, 6: **6 ngôi hiện tại, phủ định hiện tại, imperfekti khẳng định, konditionaali** đều ở bậc MẠNH (*tapaan, en tapaa, tapasin, tapaisin*); còn **nguyên mẫu, phân từ -nut, bị động, potentiaali** giữ bậc YẾU (*tavata, tavannut, tavataan, tavannee*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 1 · Danh từ K-P-T ngược (Số ít & Số nhiều)",
                headers = listOf("Nom. số ít (Yếu)", "Gen. số ít (Mạnh)", "Nom. số nhiều (Mạnh)"),
                rows = listOf(
                    listOf("osoite (địa chỉ)", "osoitteen", "osoitteet"),
                    listOf("vaate (quần áo)", "vaatteen", "vaatteet"),
                    listOf("tarve (nhu cầu)", "tarpeen", "tarpeet"),
                    listOf("sade (cơn mưa)", "sateen", "sateet"),
                    listOf("rikas (giàu)", "rikkaan", "rikkaat"),
                    listOf("hammas (răng)", "hampaan", "hampaat"),
                    listOf("soitin (nhạc cụ)", "soittimen", "soittimet"),
                    listOf("työtön (thất nghiệp)", "työttömän", "työttömät")
                ),
                footnoteVi = "Partitiivi số ít giữ bậc yếu: osoitetta, vaatetta, tarvetta, sadetta, rikasta, hammasta, soitinta, työtöntä."
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 2 · Động từ K-P-T ngược (tavata — nhóm 4 & kuunnella — nhóm 3)",
                headers = listOf("Ngôi", "tavata (gặp gỡ)", "kuunnella (lắng nghe)"),
                rows = listOf(
                    listOf("minä", "tapaan / en tapaa", "kuuntelen / en kuuntele"),
                    listOf("sinä", "tapaat / et tapaa", "kuuntelet / et kuuntele"),
                    listOf("hän", "tapaa / ei tapaa", "kuuntelee / ei kuuntele"),
                    listOf("me", "tapaamme / emme tapaa", "kuuntelemme / emme kuuntele"),
                    listOf("te", "tapaatte / ette tapaa", "kuuntelette / ette kuuntele"),
                    listOf("he", "tapaavat / eivät tapaa", "kuuntelevat / eivät kuuntele")
                ),
                footnoteVi = "Chú ý: Phủ định hiện tại ở nhóm 3, 4, 6 VẪN GIỮ BẬC MẠNH (en tapaa, en kuuntele)!"
            )
        ),
        exceptionsVi = listOf(
            "Không phải mọi từ đuôi -e đều có K-P-T ngược — chỉ từ nào có phụ âm thuộc bảng yếu (*k, p, t, v, d, ll, rr, nn, mm, ng*) đứng trước -e mới biến âm. Từ như *huone → huoneen*, *perhe → perheen*, *kirje → kirjeen* không có phụ âm K-P-T nên giữ nguyên.",
            "Cẩn thận cặp **∅ → k** dễ bị bỏ sót: *hylje → hylkeen* (hải cẩu), *tae → takeen* (bảo chứng), *paeta → pakenen* (chạy trốn), *vaieta → vaikenen* (im lặng), *maata → makaan* (nằm dài), *kokous* (nhóm -us/-kse-) không có K-P-T ngược.",
            "Một số từ đuôi -e là từ gốc mới không kéo dài -ee-: *kolme → kolmen*, *itse → itsen*, *nukke → nuken* (đây là danh từ K-P-T thuận!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tapaan** ystäväni kahvilassa ja **kuuntelen** musiikkia.", "Tôi gặp bạn ở quán cà phê và nghe nhạc.", "tavata → tapaan (v→p); kuunnella → kuuntelen (ll→lt)."),
            GrammarRichExample("Dễ", "Mikä sinun uusi **osoitteesi** on?", "Địa chỉ mới của bạn là gì?", "osoite → osoittee- + -si (t→tt)."),
            GrammarRichExample("Trung bình", "Ulkona sataa, joten tarvitsen **sateenvarjon** ja lämpimät **vaatteet**.", "Ngoài trời đang mưa nên tôi cần ô và quần áo ấm.", "sade → sateen (d→t); vaate → vaatteet (t→tt)."),
            GrammarRichExample("Trung bình", "Hän harjaa **hampaat** ennen kuin menee **lepäämään**.", "Cô ấy đánh răng trước khi đi nghỉ.", "hammas → hampaat (mm→mp); levätä → lepäämään (v→p)."),
            GrammarRichExample("Khó", "**Asiakkaan** **tarpeet** otetaan aina huomioon palvelua kehitettäessä.", "Nhu cầu của khách hàng luôn được xem xét khi phát triển dịch vụ.", "asiakas → asiakkaan (k→kk); tarve → tarpeet (v→p)."),
            GrammarRichExample("Khó", "Ilma **lämpenee** keväällä, mutta en **unohda** kiittää **työttömien** tukiryhmän **oppaan** avusta.", "Thời tiết ấm lên vào mùa xuân, nhưng tôi không quên cảm ơn sự giúp đỡ của người hướng dẫn nhóm hỗ trợ người thất nghiệp.", "lämmetä → lämpenee (mm→mp); työtön → työttömien (t→tt); opas → oppaan (p→pp).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minä tavaan ystäväni huomenna.", "Minä tapaan ystäväni huomenna.", "tavata (nhóm 4) biến âm ngược v → p thành tapaan. (Lưu ý: 'tavaan' là động từ 'tavata = đánh vần', khác hoàn toàn 'gặp gỡ'!)."),
            GrammarMistakeItem("Laitoin vaatet kaappiin.", "Laitoin vaatteet kaappiin.", "vaate là danh từ đuôi -e nên vừa kéo dài -ee- vừa nâng K-P-T ngược t → tt thành vaatteet."),
            GrammarMistakeItem("En kuunnele radiota.", "En kuuntele radiota.", "Ở động từ K-P-T ngược (nhóm 3, 4, 6), dạng phủ định hiện tại vẫn lấy thân ngôi minä bỏ -n nên vẫn ở BẬC MẠNH (en kuuntele).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Danh từ đuôi -e (K-P-T ngược) vs. Danh từ đuôi -e ngoại lệ (nukke, nalle)",
                differenceVi = "Hầu hết danh từ đuôi -e kéo dài thành -ee- và biến âm ngược (osoite → osoitteen, parveke → parvekkeen). Chỉ một nhóm nhỏ từ như nukke (búp bê), nalle (gấu bông), kolme (số 3) không kéo dài -ee- và biến âm thuận (nukke → nuken).",
                exampleFi = "**parveke → parvekkeella** (ngược) ≠ **nukke → nukella** (thuận)",
                exampleVi = "Thấy danh từ đuôi -ke, -te, -de (lääke, osoite, taide) thì 99% là kéo dài -ee- + K-P-T ngược."
            )
        ),
        registerComparisonVi = "K-P-T ngược giữ nguyên trong cả **kirjakieli** lẫn **puhekieli** (*mä tapaan, vaatteet, osoitteen, hampaat*). Chỉ có âm cuối hoặc đại từ thay đổi theo khẩu ngữ.",
        registerPairs = listOf(
            "Minä tapaan hänet tänään." to "Mä tapaan sen tänään.",
            "Minä kuuntelen musiikkia." to "Mä kuuntelen musaa.",
            "En tarvitse uusia vaatteita." to "En tarvii uusii vaatteit."
        ),
        memoryTipDetailedVi = "**Mẹo nhận diện K-P-T ngược bằng 1 câu thần chú:** *'Nhóm động từ **3–4–6** và danh từ **-e, -as, -in, -ton** đang bị ép yếu trong từ điển — hễ chia là bật phình lên MẠNH!'* Nhớ thêm từ siêu hay gặp: *osoite → osoitteen*, *vaate → vaatteet*, *asiakas → asiakkaan*, *tavata → tapaan*, *kuunnella → kuuntelen*.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Genetiivi (-n) cho 'parveke' (ban công) và 'asiakas' (khách hàng).", "parvekkeen / asiakkaan", "Cả hai đều có K-P-T ngược k → kk và kéo dài nguyên âm cuối thân (-ee-, -aa-)."),
            GrammarSelfCheckItem("2. Chia ngôi 'hän' và dạng phủ định 'hän ei' cho 'levätä' (nghỉ ngơi).", "hän lepää / hän ei lepää", "levätä (nhóm 4) biến âm ngược v → p ở cả khẳng định lẫn phủ định hiện tại."),
            GrammarSelfCheckItem("3. Chia ngôi 'minä' cho động từ nhóm 6 'lämmetä' (ấm lên) và 'paeta' (chạy trốn).", "lämpenen / pakenen", "Nhóm 6 thêm -ne- và nâng bậc mạnh: mm → mp (lämpenen), ∅ → k (pakenen).")
        )
    ),

    "verbityyppi_1" to GrammarFormulaDetail(
        formulaId = "verbityyppi_1",
        meaningAndUsageVi = """
            **Động từ nhóm 1 (Verbityyppi 1)** là nhóm lớn nhất và thông dụng nhất trong tiếng Phần Lan. Mọi động từ nhóm 1 đều kết thúc bằng **2 nguyên âm với chữ cuối là -a hoặc -ä** (*-aa, -ea, -ia, -oa, -ua, -ää, -eä, -iä, -öä, -yä*), ví dụ: *puhua, asua, lukea, ostaa, antaa, tietää, nukkua, kirjoittaa*.

            **Khi nào dùng:**
            • Dùng để chia thì hiện tại (và nói về tương lai gần), tạo thân phủ định, mệnh lệnh, quá khứ đơn (imperfekti), bị động và phân từ cho phần lớn động từ cơ bản hằng ngày.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tìm thân nguyên âm (Vokaalivartalo)",
                detailVi = "Cắt bỏ chữ **-a** hoặc **-ä** cuối cùng của dạng nguyên mẫu: *puhua → puhu-*, *asua → asu-*, *lukea → luke-*, *nukkua → nukku-*, *antaa → anta-*, *tietää → tietä-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Áp dụng K-P-T thuận ở 4 ngôi (minä, sinä, me, te) — giữ MẠNH ở hän & he",
                detailVi = "• **minä (-n), sinä (-t), me (-mme), te (-tte)** đóng âm tiết → hạ K-P-T thuận: *nukku- → nuku-* (*nukun, nukut, nukumme, nukutte*); *anta- → anna-* (*annan, annat, annamme, annatte*); *luke- → lue-* (*luen, luet, luemme, luette*).\n• **hän** (kéo dài nguyên âm cuối thân) và **he (-vat/-vät)** mở âm tiết → giữ nguyên bậc MẠNH: *hän nukkuu, he nukkuvat; hän antaa, he antavat; hän lukee, he lukevat*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chia phủ định hiện tại & hòa âm nguyên âm",
                detailVi = "• Ngôi **he**: dùng **-vat** (nếu thân có a/o/u: *puhuvat, ostavat*) hoặc **-vät** (nếu thân chỉ có ä/ö/y/e/i: *tietävät, lukevat* → chú ý *lukea* có u nên là *lukevat*, *itkeä* chỉ có i, e nên là *itkevät*!).\n• Phủ định: **en / et / ei / emme / ette / eivät** + thân YẾU (giống ngôi *minä* bỏ *-n*): *en puhu, ei nuku, eivät anna, ei tiedä*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 1 · Động từ 'puhua' (không K-P-T)",
                headers = listOf("Ngôi", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("minä", "puhun", "en puhu"),
                    listOf("sinä", "puhut", "et puhu"),
                    listOf("hän", "puhuu", "ei puhu"),
                    listOf("me", "puhumme", "emme puhu"),
                    listOf("te", "puhutte", "ette puhu"),
                    listOf("he", "puhuvat", "eivät puhu")
                )
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 2 · Động từ 'nukkua' (kk→k) và 'tietää' (t→d)",
                headers = listOf("Ngôi", "nukkua (ngủ)", "tietää (biết)"),
                rows = listOf(
                    listOf("minä", "nukun / en nuku", "tiedän / en tiedä"),
                    listOf("sinä", "nukut / et nuku", "tiedät / et tiedä"),
                    listOf("hän", "nukkuu / ei nuku", "tietää / ei tiedä"),
                    listOf("me", "nukumme / emme nuku", "tiedämme / emme tiedä"),
                    listOf("te", "nukutte / ette nuku", "tiedätte / ette tiedä"),
                    listOf("he", "nukkuvat / eivät nuku", "tietävät / eivät tiedä")
                ),
                footnoteVi = "Lưu ý ngôi hän của động từ đuôi -aa/-ää (như antaa, tietää, ostaa): thân đã có 1 chữ a/ä (anta-, tietä-), kéo dài thành -aa/-ää → hän antaa, hän tietää (giống nguyên mẫu!)."
            )
        ),
        exceptionsVi = listOf(
            "Một số động từ nhóm 1 có biến âm K-P-T đặc biệt: **kulkea → kuljen** (lke → lje), **särkeä → särjen**, **sulkea → suljen**, **pukea → puen**, **alkaa → alan**.",
            "Đừng nhầm động từ nhóm 4 có đuôi **-ta/-tä** (*haluta, pelata, tavata*) với nhóm 1! Nếu ngay trước -a/-ä là chữ **t** đứng sau nguyên âm ngắn (halu-t-a), hãy kiểm tra xem đó là nhóm 4 hay nhóm 1 (nhóm 1 chỉ có đuôi **-taa/-tää** với 2 chữ a/ä như *antaa, ottaa, tietää, auttaa, odottaa*!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Minä **asun** Espoossa ja **puhun** suomea.", "Tôi sống ở Espoo và nói tiếng Phần Lan.", "asua, puhua không có K-P-T."),
            GrammarRichExample("Dễ", "Hän **lukee** uutisia, mutta minä **luen** kirjaa.", "Cô ấy đọc tin tức, còn tôi đọc sách.", "lukea: hän giữ mạnh (lukee), minä hạ k → ∅ (luen)."),
            GrammarRichExample("Trung bình", "Lapset **nukkuvat** jo, mutta minä en **nuku** vielä.", "Bọn trẻ đã ngủ rồi, nhưng tôi vẫn chưa ngủ.", "he giữ mạnh (nukkuvat); phủ định hạ kk → k (en nuku)."),
            GrammarRichExample("Trung bình", "**Tiedätkö**, mihin aikaan kauppa **sulkee** ovensa?", "Bạn có biết mấy giờ cửa hàng đóng cửa không?", "tietää → tiedät (t→d); sulkea ngôi hän giữ mạnh (sulkee)."),
            GrammarRichExample("Khó", "Me **kerromme** opettajalle, että emme **ymmärrä** tätä lausetta.", "Chúng tôi nói với giáo viên rằng chúng tôi không hiểu câu này.", "kertoa → kerromme (rt→rr); ymmärtää → emme ymmärrä (rt→rr)."),
            GrammarRichExample("Khó", "Hän **auttaa** mielellään naapureita, mutta hän ei **ota** rahaa vastaan.", "Anh ấy sẵn lòng giúp hàng xóm, nhưng anh ấy không nhận tiền.", "auttaa ngôi hän giữ mạnh (auttaa); ottaa phủ định hạ tt → t (ei ota).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän luke kirjaa.", "Hän lukee kirjaa.", "Ngôi hän của động từ nhóm 1 bắt buộc kéo dài nguyên âm cuối của thân (luke- → lukee)."),
            GrammarMistakeItem("Hän nukun / Minä nukkun.", "Hän nukkuu / Minä nukun.", "Ngôi minä hạ K-P-T thuận (nukun), còn ngôi hän luôn giữ bậc mạnh và kéo dài nguyên âm (nukkuu)."),
            GrammarMistakeItem("He lukevät kirjaa.", "He lukevat kirjaa.", "Thân luke- chứa nguyên âm sau u nên hòa âm nguyên âm chọn -vat (lukevat), không chọn -vät.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Nhóm 1 đuôi -taa/-tää (ottaa, tietää) vs. Nhóm 4 đuôi -ta/-tä (haluta, pelata)",
                differenceVi = "Nhóm 1 kết thúc bằng 2 nguyên âm (-aa/-ää) và áp dụng K-P-T thuận; nhóm 4 kết thúc bằng -t- + 1 chữ -a/-ä và bỏ -t- + K-P-T ngược.",
                exampleFi = "**ottaa → otan, hän ottaa** (Nhóm 1) ≠ **pelata → pelaan, hän pelaa** (Nhóm 4)",
                exampleVi = "Đếm số nguyên âm cuối từ điển: 2 nguyên âm → Nhóm 1."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, ngôi *me* chuyển sang thể bị động (*me puhutaan, me nukutaan*), ngôi *he* đổi thành *ne* + động từ ngôi 3 số ít (*ne puhuu, ne lukee*), còn nhóm 1 có *-ea/-oa/-ua* đôi khi đồng hóa ở dạng nguyên mẫu (*puhuu, lukee, sanoo*).",
        registerPairs = listOf(
            "Me asumme Tampereella." to "Me asutaan Tampereel.",
            "He lukevat kirjaa." to "Ne lukee kirjaa.",
            "Minä en tiedä." to "Mä en tiiä."
        ),
        memoryTipDetailedVi = "**Mẹo '4 Yếu – 2 Mạnh':** Ở nhóm 1 hiện tại, 4 ngôi (*minä, sinä, me, te*) + toàn bộ dạng phủ định đều **YẾU**; chỉ có 2 ngôi **hän** và **he** là **MẠNH** (và ngôi *hän* kéo dài nguyên âm cuối thân thành 2 chữ!).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia ngôi 'minä' và 'hän' cho động từ 'antaa' (cho).", "minä annan / hän antaa", "minä hạ bậc nt → nn (annan); ngôi hän giữ mạnh và kéo dài a → aa (antaa)."),
            GrammarSelfCheckItem("2. Chia phủ định ngôi 'he' cho động từ 'ymmärtää' (hiểu).", "he eivät ymmärrä", "Phủ định dùng eivät + thân yếu của ymmärtää (rt → rr → ymmärrä)."),
            GrammarSelfCheckItem("3. Chia ngôi 'he' cho 'itkeä' (khóc) và 'lukea' (đọc).", "he itkevät / he lukevat", "itkeä chỉ có i, e → -vät; lukea có nguyên âm sau u → -vat.")
        )
    ),

    "verbityyppi_2" to GrammarFormulaDetail(
        formulaId = "verbityyppi_2",
        meaningAndUsageVi = """
            **Động từ nhóm 2 (Verbityyppi 2)** gồm các động từ kết thúc bằng **-da** hoặc **-dä**, ví dụ: *syödä, juoda, voida, saada, käydä, tuoda, viedä, myydä, uida, imuroida, tupakoida, pysäköidä*. Nhóm này rất ngắn gọn và dễ chia nhất trong 6 nhóm.

            **Khi nào dùng:**
            • Rất hay gặp với các động từ sinh hoạt cốt lõi (ăn, uống, bơi, mua/bán, ghé thăm, có thể, nhận được) và hàng loạt động từ mượn/kỹ thuật đuôi **-oida/-öidä** (*kopioida, organisoida, pysäköidä, opiskella* không phải mà là *annotoida, kommentoida*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Bỏ đuôi -da/-dä",
                detailVi = "Cắt bỏ 2 chữ cuối **-da/-dä** là ra ngay thân hiện tại: *syödä → syö-*, *juoda → juo-*, *voida → voi-*, *saada → saa-*, *käydä → käy-*, *pysäköidä → pysäköi-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn đuôi ngôi (CHÚ Ý: ngôi hän KHÔNG kéo dài nguyên âm!)",
                detailVi = "• minä: **-n** (*syön, juon, voin, saan*)\n• sinä: **-t** (*syöt, juot, voit, saat*)\n• hän: **KHÔNG thêm gì cả!** Vì thân đã có nguyên âm đôi/dài sẵn rồi: *hän syö, hän juo, hän voi, hän saa, hän käy, hän pysäköi*.\n• me: **-mme**, te: **-tte**, he: **-vat/-vät** (*syövät, juovat, voivat, saavat, käyvät*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chia phủ định hiện tại",
                detailVi = "Trợ động từ phủ định (**en, et, ei, emme, ette, eivät**) + thân sau khi bỏ *-da/-dä*: *en syö, et juo, ei voi, emme saa, eivät käy*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 1 · Động từ nhóm 2 chuẩn ('syödä' và 'voida')",
                headers = listOf("Ngôi", "syödä (ăn)", "voida (có thể)"),
                rows = listOf(
                    listOf("minä", "syön / en syö", "voin / en voi"),
                    listOf("sinä", "syöt / et syö", "voit / et voi"),
                    listOf("hän", "syö / ei syö", "voi / ei voi"),
                    listOf("me", "syömme / emme syö", "voimme / emme voi"),
                    listOf("te", "syötte / ette syö", "voitte / ette voi"),
                    listOf("he", "syövät / eivät syö", "voivat / eivät voi")
                )
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 2 · 2 động từ ngoại lệ quan trọng 'tehdä' & 'nähdä'",
                headers = listOf("Ngôi", "tehdä (làm)", "nähdä (nhìn thấy)"),
                rows = listOf(
                    listOf("minä", "teen / en tee", "näen / en näe"),
                    listOf("sinä", "teet / et tee", "näet / et näe"),
                    listOf("hän", "tekee / ei tee", "näkee / ei näe"),
                    listOf("me", "teemme / emme tee", "näemme / emme näe"),
                    listOf("te", "teette / ette tee", "näette / ette näe"),
                    listOf("he", "tekevät / eivät tee", "näkevät / eivät näe")
                ),
                footnoteVi = "tehdä và nähdä có thân mạnh teke-/näke- (hän tekee, he tekevät) và thân yếu tee-/näe- (k → ∅ ở 4 ngôi và phủ định)!"
            )
        ),
        exceptionsVi = listOf(
            "**tehdä** (làm) và **nähdä** (thấy) là 2 ngoại lệ lớn nhất của nhóm 2: chúng có thân **teke- / näke-** với K-P-T thuận *k → ∅* (minä *teen/näen*, hän *tekee/näkee*, he *tekevät/näkevät*, phủ định *en tee/en näe*).",
            "Các động từ nhóm 2 còn lại **KHÔNG có biến âm K-P-T** (*pysäköidä → pysäköin*, *tupakoida → tupakoin*, *saada → saan*).",
            "Ở thì quá khứ đơn (imperfekti), các nguyên âm đôi 1 âm tiết của nhóm 2 bị rút gọn 1 chữ trước -i-: *syödä → söin*, *juoda → join*, *tuoda → toin*, *viedä → vein*, *käydä → kävin* (bất quy tắc *y → v*!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Hän **juo** kahvia ja **syö** pullaa.", "Anh ấy uống cà phê và ăn bánh ngọt.", "Ngôi hän không kéo dài: juo, syö."),
            GrammarRichExample("Dễ", "**Voinko** maksaa kortilla?", "Tôi có thể thanh toán bằng thẻ không?", "voida → voin + -ko."),
            GrammarRichExample("Trung bình", "Me **käymme** saunassa joka lauantai, mutta emme **ui** talvella.", "Chúng tôi xông hơi sauna mỗi thứ Bảy, nhưng không bơi vào mùa đông.", "käydä → käymme; uida → emme ui."),
            GrammarRichExample("Trung bình", "Hän **tekee** etätöitä kotona, eikä hän **pysäköi** autoa keskustaan.", "Cô ấy làm việc từ xa ở nhà và không đỗ xe ở trung tâm.", "Ngoại lệ tehdä → tekee; nhóm -oida → ei pysäköi."),
            GrammarRichExample("Khó", "**Näetkö** tuon rakennuksen, jossa he **myyvät** tuoretta kalaa?", "Bạn có thấy tòa nhà kia nơi họ bán cá tươi không?", "nähdä → näet; myydä → myyvät."),
            GrammarRichExample("Khó", "Täällä ei **saa** tupakoida, mutta asiakkaat **voivat** **tuoda** oman kahvikupin.", "Ở đây không được phép hút thuốc, nhưng khách hàng có thể mang cốc cà phê riêng.", "saada phủ định → ei saa; voida ngôi he → voivat.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän juoo vettä ja syöö leipää.", "Hän juo vettä ja syö leipää.", "Động từ nhóm 2 đã có 2 nguyên âm ở thân rồi nên ngôi hän KHÔNG bao giờ kéo dài thêm nguyên âm."),
            GrammarMistakeItem("Minä tehen ruokaa / Hän tehee.", "Minä teen ruokaa / Hän tekee.", "tehdä là ngoại lệ: 4 ngôi yếu là tee-, ngôi hän/he là teke- (hän tekee, he tekevät)."),
            GrammarMistakeItem("Hän ei tekee mitään.", "Hän ei tee mitään.", "Phủ định của tehdä dùng thân yếu 'tee' cho cả 6 ngôi (en tee, ei tee, eivät tee).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Ngôi hän Nhóm 1 (kéo dài nguyên âm) vs. Nhóm 2 (không kéo dài)",
                differenceVi = "Nhóm 1 có thân kết thúc bằng 1 nguyên âm ngắn nên ngôi hän kéo dài thêm 1 chữ (puhu- → puhuu); nhóm 2 có thân kết thúc bằng nguyên âm đôi/dài sẵn rồi nên ngôi hän giữ nguyên (syö- → syö, voi- → voi).",
                exampleFi = "**hän puhuu** (Nhóm 1) ≠ **hän syö / hän voi** (Nhóm 2)",
                exampleVi = "Chỉ 2 ngoại lệ tehdä/nähdä mới có đuôi -ee ở ngôi hän (tekee, näkee)."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, nhóm 2 gần như không đổi dạng ở các ngôi số ít (*mä syön, sä juot, se voi, mä teen, mä nään* — chú ý *näen* thường đọc thành *nään*!). Ngôi *me* dùng bị động (*me syödään, me tehään*) và ngôi *ne* dùng số ít (*ne syö, ne tekee*).",
        registerPairs = listOf(
            "Me syömme kotona." to "Me syödään kotona.",
            "Minä näen sinut huomenna." to "Mä nään sut huomenna.",
            "Mitä te teette?" to "Mitä te teette / Mitä me tehään?"
        ),
        memoryTipDetailedVi = "**Mẹo 2 điểm chốt cho Nhóm 2:**\n1. Cắt **-da/-dä**, ngôi **hän** đứng trơ trọi KHÔNG thêm chữ nào (*syö, juo, saa, voi, käy*).\n2. Thuộc lòng cặp song sinh ngoại lệ **tehdä (teen / tekee)** và **nähdä (näen / näkee)** — dùng hằng ngày hàng chục lần!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia ngôi 'hän' và 'he' cho 'käydä' (ghé qua).", "hän käy / he käyvät", "Bỏ -dä → thân käy-; ngôi hän giữ nguyên (käy), ngôi he thêm -vät (hòa âm ä, y)."),
            GrammarSelfCheckItem("2. Chia phủ định ngôi 'minä' và khẳng định ngôi 'hän' cho 'nähdä' (thấy).", "minä en näe / hän näkee", "nähdä là ngoại lệ nhóm 2: thân yếu näe-, thân mạnh näke-."),
            GrammarSelfCheckItem("3. Chia ngôi 'hän' cho 'pysäköidä' (đỗ xe) và 'saada' (nhận/được phép).", "hän pysäköi / hän saa", "Nhóm 2 cắt -da/-dä và ngôi hän không kéo dài nguyên âm.")
        )
    ),

    "verbityyppi_3" to GrammarFormulaDetail(
        formulaId = "verbityyppi_3",
        meaningAndUsageVi = """
            **Động từ nhóm 3 (Verbityyppi 3)** kết thúc bằng **-la/-lä, -na/-nä, -ra/-rä** hoặc **-sta/-stä**, ví dụ: *tulla, olla, mennä, panna, purra, surra, nousta, pestä, juosta, opiskella, kuunnella, ajatella, kävellä, katsella*.

            **Khi nào dùng:**
            • Chiếm rất nhiều động từ chuyển động, sinh hoạt, học tập và đặc biệt là nhóm động từ hậu tố **-ella/-ellä** (*opiskella, kuunnella, keskustella, harjoitella, esitellä, suositella*) xuất hiện dày đặc từ A1 đến B2.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Cắt 2 chữ cuối (-la/-lä, -na/-nä, -ra/-rä, -ta/-tä) rồi thêm -e-",
                detailVi = "• **-la/-lä:** tulla → tul- + e → **tule-**; opiskella → opiskel- + e → **opiskele-**\n• **-na/-nä:** mennä → men- + e → **mene-**\n• **-ra/-rä:** purra → pur- + e → **pure-**\n• **-sta/-stä:** (cắt -ta/-tä, giữ lại s!) nousta → nous- + e → **nouse-**; pestä → pes- + e → **pese-**."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Áp dụng K-P-T NGƯỢC (Yếu → Mạnh) cho CẢ 6 NGÔI & phủ định",
                detailVi = "Rất nhiều động từ đuôi **-ella/-ellä** có K-P-T ngược ở nguyên mẫu → khi thêm -e- phải nâng lên bậc MẠNH cho cả 6 ngôi:\n• *kuunnella → kuuntelen* (ll → lt)\n• *ajatella → ajattelen* (t → tt)\n• *harjoitella → harjoittelen* (t → tt)\n• *esitellä → esittelen* (t → tt)\n• *suunnitella → suunnittelen* (t → tt)\n• *ommella → ompelen* (mm → mp)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Gắn đuôi ngôi & chia phủ định",
                detailVi = "• Gắn đủ 6 đuôi ngôi vào thân **-e-**: *-n, -t, -e (kéo dài thành -ee), -mme, -tte, -vat/-vät*: *tulen, tulet, tulee, tulemme, tulette, tulevat*.\n• Phủ định hiện tại: **en / et / ei / emme / ette / eivät** + thân **-e** (vẫn ở bậc MẠNH nếu có K-P-T ngược): *en tule, ei mene, emme kuuntele, eivät ajattele*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 1 · Động từ 'tulla' (chuẩn) & 'kuunnella' (K-P-T ngược ll→lt)",
                headers = listOf("Ngôi", "tulla (đến)", "kuunnella (lắng nghe)"),
                rows = listOf(
                    listOf("minä", "tulen / en tule", "kuuntelen / en kuuntele"),
                    listOf("sinä", "tulet / et tule", "kuuntelet / et kuuntele"),
                    listOf("hän", "tulee / ei tule", "kuuntelee / ei kuuntele"),
                    listOf("me", "tulemme / emme tule", "kuuntelemme / emme kuuntele"),
                    listOf("te", "tulette / ette tule", "kuuntelette / ette kuuntele"),
                    listOf("he", "tulevat / eivät tule", "kuuntelevat / eivät kuuntele")
                )
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 2 · Động từ 'olla' (bất quy tắc ngôi 3) & 'juosta' (ngoại lệ -kse-)",
                headers = listOf("Ngôi", "olla (là / ở)", "juosta (chạy)"),
                rows = listOf(
                    listOf("minä", "olen / en ole", "juoksen / en juokse"),
                    listOf("sinä", "olet / et ole", "juokset / et juokse"),
                    listOf("hän", "on / ei ole", "juoksee / ei juokse"),
                    listOf("me", "olemme / emme ole", "juoksemme / emme juokse"),
                    listOf("te", "olette / ette ole", "juoksette / ette juokse"),
                    listOf("he", "ovat / eivät ole", "juoksevat / eivät juokse")
                ),
                footnoteVi = "Chú ý 'olla': ngôi hän là 'on' và ngôi he là 'ovat' (KHÔNG dùng *olee/olevat*), nhưng phủ định lại theo quy tắc: ei ole, eivät ole!"
            )
        ),
        exceptionsVi = listOf(
            "**olla** (là/ở): bất quy tắc ở ngôi 3 số ít (**on**) và ngôi 3 số nhiều (**ovat**); 4 ngôi còn lại và phủ định hoàn toàn theo quy tắc (*olen, olet, olemme, olette; en/ei/eivät ole*).",
            "**juosta** (chạy): khi chia chèn thêm **-k-** thành thân **juokse-** (*juoksen, juokset, juoksee, en juokse*). Tương tự: **piestä → pieksen** (ít gặp).",
            "**seistä** (đứng — dạng cổ của *seisoa*): chia thành *seison* (từ *seisoa*), nên trong tiếng hiện đại dùng *seisoa* (nhóm 1)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Menen** nyt kotiin ja **tulen** takaisin huomenna.", "Bây giờ tôi về nhà và ngày mai tôi quay lại.", "mennä → menen; tulla → tulen."),
            GrammarRichExample("Dễ", "Hän **opiskelee** suomea ja **kävelee** kouluun joka päivä.", "Cô ấy học tiếng Phần Lan và đi bộ đến trường mỗi ngày.", "opiskella → opiskelee; kävellä → kävelee."),
            GrammarRichExample("Trung bình", "Lapset **kuuntelevat** tarinaa, eivätkä he **pese** käsiä vielä.", "Bọn trẻ đang nghe truyện và chúng chưa rửa tay.", "kuunnella → kuuntelevat (ll→lt); pestä → eivät pese."),
            GrammarRichExample("Trung bình", "Mitä sinä **ajattelet** tästä kurssista?", "Bạn nghĩ gì về khóa học này?", "ajatella có K-P-T ngược t → tt → ajattelet."),
            GrammarRichExample("Khó", "Aamulla hän **juoksee** puistossa ja **nousee** sitten junaan.", "Buổi sáng anh ấy chạy bộ ở công viên rồi lên tàu.", "Ngoại lệ juosta → juoksee; nousta → nousee."),
            GrammarRichExample("Khó", "Me **suunnittelemme** uutta projektia ja **harjoittelemme** esitystä yhdessä.", "Chúng tôi đang lên kế hoạch cho dự án mới và cùng nhau tập thuyết trình.", "suunnitella → suunnittelemme; harjoitella → harjoittelemme (cả hai đều t → tt).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minä opiskelan suomea.", "Minä opiskelen suomea.", "Động từ nhóm 3 cắt 2 chữ cuối (-la) và thêm thân -e- (opiskele-), không giữ nguyên chữ -a-."),
            GrammarMistakeItem("Hän kuunnelee musiikkia / Minä ajatelen.", "Hän kuuntelee musiikkia / Minä ajattelen.", "Nhóm 3 có K-P-T ngược: ll → lt (kuunnella → kuuntelee), t → tt (ajatella → ajattelen)."),
            GrammarMistakeItem("Minä juosen nopeasti.", "Minä juoksen nopeasti.", "juosta là ngoại lệ thêm -k- vào thân → juoksen, juokset, juoksee.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Nhóm 3 đuôi -sta/-stä (nousta, pestä) vs. Nhóm 1 đuôi -staa/-stää (ostaa, muistaa)",
                differenceVi = "Nhóm 3 chỉ có 1 chữ a/ä ở cuối (-sta/-stä) → thân thêm -e- (nousee, pesee). Nhóm 1 có 2 chữ a/ä (-staa/-stää) → bỏ 1 chữ a/ä (ostaa, muistaa).",
                exampleFi = "**nousta → nousen** (Nhóm 3) ≠ **ostaa → ostan** (Nhóm 1)",
                exampleVi = "Kiểm tra nguyên mẫu có 1 hay 2 chữ a/ä ở cuối."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, 3 động từ nhóm 3 siêu thông dụng bị rụng phụ âm giữa thành nguyên âm dài: **olen → oon, tulet → tuut, menen → meen, panen → paan**. Ngoài ra đuôi *-ella/-ellä* giữ khá rõ thân *-ele-* nhưng ngôi *me/ne* đổi sang bị động và số ít (*me opiskellaan, ne kuuntelee*).",
        registerPairs = listOf(
            "Minä tulen huomenna." to "Mä tuun huomenna.",
            "Menenkö minä nyt?" to "Meenks mä nyt?",
            "Me opiskelemme suomea." to "Me opiskellaan suomee."
        ),
        memoryTipDetailedVi = "**Mẹo 'L-N-R-S thêm E':** Hễ thấy nguyên mẫu kết thúc bằng **-la/-na/-ra/-sta** (hoặc ä), cắt 2 chữ cuối rồi nhét **-e-** vào (nhớ giữ chữ **s** ở *-sta*!). Đừng quên 2 ngoại lệ vàng: **olla (on/ovat)** và **juosta (juokse-)**, cùng K-P-T ngược ở các động từ **-ella/-ellä** (*kuuntelen, ajattelen, harjoittelen*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia ngôi 'hän' và phủ định 'ei' cho 'ajatella' (suy nghĩ).", "hän ajattelee / hän ei ajattele", "ajatella (nhóm 3) nâng K-P-T ngược t → tt và thêm -e- cho cả khẳng định lẫn phủ định."),
            GrammarSelfCheckItem("2. Chia ngôi 'minä' và 'he' cho 'pestä' (giặt/rửa).", "minä pesen / he pesevät", "pestä cắt -tä giữ s + e → pese-; hòa âm nguyên âm trước e → he pesevät."),
            GrammarSelfCheckItem("3. Chia ngôi 'sinä' cho 'juosta' (chạy) và 'harjoitella' (luyện tập).", "juokset / harjoittelet", "juosta có thân ngoại lệ juokse-; harjoitella nâng t → tt thành harjoittele-.")
        )
    ),

    "verbityyppi_4" to GrammarFormulaDetail(
        formulaId = "verbityyppi_4",
        meaningAndUsageVi = """
            **Động từ nhóm 4 (Verbityyppi 4)** kết thúc bằng **nguyên âm + -ta/-tä** (*-ata/-ätä, -ota/-ötä, -uta/-ytä*), ví dụ: *haluta, tavata, pelata, siivota, vastata, varata, herätä, levätä, osata, pakata, tykätä*. Đây là nhóm sinh động từ mới nhiều nhất (cả từ mượn như *meilata, googlata, skannata*).

            **Khi nào dùng:**
            • Rất hay xuất hiện trong giao tiếp hằng ngày: muốn (*haluta*), gặp (*tavata*), dọn dẹp (*siivota*), trả lời (*vastata*), đặt lịch (*varata*), thích (*tykätä*), thức dậy (*herätä*), biết kỹ năng (*osata*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Bỏ chữ -t- (giữ nguyên -a/-ä cuối)",
                detailVi = "Cắt chữ **-t-** đứng trước -a/-ä để lấy thân: *halu**t**a → halua-*, *siivo**t**a → siivoa-*, *pela**t**a → pelaa-*, *herä**t**ä → herää-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Áp dụng K-P-T NGƯỢC (Yếu → Mạnh) cho CẢ 6 NGÔI & phủ định",
                detailVi = "Nếu gốc trước đuôi có phụ âm yếu, nâng lên bậc mạnh ngay:\n• *tavata → tapaan* (v → p)\n• *levätä → lepään* (v → p)\n• *tykätä → tykkään* (k → kk)\n• *pakata → pakkaan* (k → kk)\n• *pudota → putoan* (d → t)\n• *hypätä → hyppään* (p → pp)\n• *mitata → mittaan* (t → tt)\n• *kammata → kampaan* (mm → mp)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Gắn đuôi ngôi (CHÚ Ý QUY TẮC TỐI ĐA 2 NGUYÊN ÂM ở ngôi hän!)",
                detailVi = "• Nếu thân kết thúc bằng **-aa / -ää** sẵn rồi (*pelaa-, tapaa-, tykkää-, herää-*): ngôi **hän KHÔNG thêm chữ a/ä thứ ba**! → *hän pelaa, hän tapaa, hän tykkää, hän herää*.\n• Nếu thân kết thúc bằng 2 nguyên âm KHÁC nhau (*halua-, siivoa-, putoa-*): ngôi **hän kéo dài chữ a/ä cuối** → *hän haluaa, hän siivoaa, hän putoaa*.\n• Phủ định hiện tại: **en / et / ei / emme / ette / eivät** + thân mạnh (ngôi *minä* bỏ *-n*): *en halua, ei pelaa, ei tapaa, eivät tykkää*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 1 · 'haluta' (-ua → hän -uaa) và 'pelata' (-aa → hän -aa)",
                headers = listOf("Ngôi", "haluta (muốn)", "pelata (chơi)"),
                rows = listOf(
                    listOf("minä", "haluan / en halua", "pelaan / en pelaa"),
                    listOf("sinä", "haluat / et halua", "pelaat / et pelaa"),
                    listOf("hän", "haluaa / ei halua", "pelaa / ei pelaa"),
                    listOf("me", "haluamme / emme halua", "pelaamme / emme pelaa"),
                    listOf("te", "haluatte / ette halua", "pelaatte / ette pelaa"),
                    listOf("he", "haluavat / eivät halua", "pelaavat / eivät pelaa")
                )
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 2 · K-P-T ngược 'tykätä' (k→kk) và 'tavata' (v→p)",
                headers = listOf("Ngôi", "tykätä (thích)", "tavata (gặp gỡ)"),
                rows = listOf(
                    listOf("minä", "tykkään / en tykkää", "tapaan / en tapaa"),
                    listOf("sinä", "tykkäät / et tykkää", "tapaat / et tapaa"),
                    listOf("hän", "tykkää / ei tykkää", "tapaa / ei tapaa"),
                    listOf("me", "tykkäämme / emme tykkää", "tapaamme / emme tapaa"),
                    listOf("te", "tykkäätte / ette tykkää", "tapaatte / ette tapaa"),
                    listOf("he", "tykkäävät / eivät tykkää", "tapaavat / eivät tapaa")
                )
            )
        ),
        exceptionsVi = listOf(
            "Một vài động từ đuôi **-eta/-etä** thuộc **Nhóm 4** chứ KHÔNG phải Nhóm 6: **ruveta → rupean** (bắt đầu), **kiivetä → kiipeän** (leo trèo), **katketa → katkean** (đứt gãy), **ratketa → ratkean** (được giải quyết), **todeta → totean** (nhận định), **hävetä → häpeän** (xấu hổ), **langeta → lankean** (ngã/rơi vào).",
            "Một số động từ đuôi **-ita/-itä** cũng thuộc **Nhóm 4** chứ không phải Nhóm 5: **selvitä → selviän** (vượt qua/rõ ra), **keritä → kerkiän** (kịp — khẩu ngữ), **häiritä** là nhóm 5 (*häiritsen*).",
            "**maata** (nằm dài) có K-P-T ngược ∅ → k: *makaan, makaat, makaa, en makaa*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Minä **haluan** oppia suomea ja **pelaan** tennistä.", "Tôi muốn học tiếng Phần Lan và tôi chơi quần vợt.", "haluta → haluan; pelata → pelaan."),
            GrammarRichExample("Dễ", "Hän **siivoaa** asunnon ja **vastaa** viesteihin.", "Cô ấy dọn căn hộ và trả lời tin nhắn.", "siivoa- → siivoaa; vastaa- → vastaa (không viết vastaaa)."),
            GrammarRichExample("Trung bình", "**Herään** aikaisin, mutta viikonloppuna **lepään** pitkään.", "Tôi dậy sớm, nhưng cuối tuần tôi nghỉ ngơi lâu.", "herätä → herään; levätä → lepään (v→p)."),
            GrammarRichExample("Trung bình", "Lapset **tykkäävät** jäätelöstä, mutta he eivät **osaa** vielä uida.", "Lũ trẻ thích kem, nhưng chúng vẫn chưa biết bơi.", "tykätä → tykkäävät (k→kk); osata → eivät osaa."),
            GrammarRichExample("Khó", "Me **varaamme** ajan lääkärille ja **pakkaamme** matkalaukut ennen matkaa.", "Chúng tôi đặt lịch khám bác sĩ và xếp hành lý trước chuyến đi.", "varata → varaamme; pakata → pakkaamme (k→kk)."),
            GrammarRichExample("Khó", "Hän **rupeaa** pian **toteamaan**, että ongelma **ratkeaa** helposti, kun **tapaamme** kasvotusten.", "Anh ấy sắp nhận ra rằng vấn đề sẽ được giải quyết dễ dàng khi chúng ta gặp mặt trực tiếp.", "ruveta → rupeaa, todeta → toteaa, ratketa → ratkeaa đều là ngoại lệ -eta thuộc Nhóm 4.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän pelaaa jalkapalloa.", "Hän pelaa jalkapalloa.", "Tiếng Phần Lan KHÔNG BAO GIỜ có 3 nguyên âm giống nhau liên tiếp; thân pelaa- đã có 2 chữ a nên giữ nguyên là pelaa."),
            GrammarMistakeItem("Minä halutan kahvia.", "Minä haluan kahvia.", "Nhóm 4 phải bỏ chữ -t- trước -a/-ä (haluta → haluan), không giữ -t-."),
            GrammarMistakeItem("Minä tykään tästä / Hän ei pakaa.", "Minä tykkään tästä / Hän ei pakkaa.", "Nhóm 4 có K-P-T ngược k → kk ở tất cả các ngôi và phủ định hiện tại.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Động từ đuôi -eta/-etä thuộc Nhóm 4 (ruveta, kiivetä, todeta) vs. Nhóm 6 (vanheta, lämmetä)",
                differenceVi = "Nhóm 6 thường bắt nguồn từ tính từ mang nghĩa 'trở nên... hơn' (vanha → vanheta, lämmin → lämmetä) và chia bằng -ne-; còn các động từ hành động như ruveta, kiivetä, todeta, hävetä thuộc Nhóm 4 (bỏ -t-).",
                exampleFi = "**kiivetä → kiipeän** (Nhóm 4) ≠ **vanheta → vanhenen** (Nhóm 6)",
                exampleVi = "Thấy nghĩa 'trở nên...' (già đi, nóng lên, dài ra) thì chắc chắn là Nhóm 6."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, nhóm 4 đuôi *-ua/-oa* thường đồng hóa nguyên âm cuối: **haluan → haluun, haluaa → haluu, siivoan → siivoon**. Ngôi *me* dùng bị động (*me pelataan, me tavataan*) và ngôi *ne* dùng số ít (*ne haluu, ne pelaa*).",
        registerPairs = listOf(
            "Minä haluan nukkua." to "Mä haluun nukkuu.",
            "Me tapaamme illalla." to "Me tavataan illal.",
            "He pelaavat korttia." to "Ne pelaa korttii."
        ),
        memoryTipDetailedVi = "**Mẹo 'Cắt T – Phình K-P-T – Tối đa 2 nguyên âm':** Thấy nguyên mẫu đuôi **-ata/-ota/-uta**, xóa chữ **t**, nâng K-P-T ngược (*tavata→tapaa, tykätä→tykkää*), và ở ngôi **hän** nhớ tuyệt đối không viết 3 nguyên âm giống nhau (*pelaa*, *haluaa*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia ngôi 'hän' cho 'vastata' (trả lời) và 'siivota' (dọn dẹp).", "hän vastaa / hän siivoaa", "vastaa- đã có 2 chữ a nên giữ nguyên vastaa; siivoa- kéo dài chữ a cuối thành siivoaa."),
            GrammarSelfCheckItem("2. Chia ngôi 'minä' và phủ định 'ei' cho 'pudota' (rơi xuống).", "minä putoan / hän ei putoa", "pudota thuộc Nhóm 4 có K-P-T ngược d → t thành putoa-."),
            GrammarSelfCheckItem("3. Chia ngôi 'minä' cho động từ ngoại lệ 'ruveta' (bắt đầu) và 'pakata' (đóng gói).", "rupean / pakkaan", "ruveta (v→p) là ngoại lệ -eta thuộc Nhóm 4; pakata có k → kk.")
        )
    ),

    "verbityyppi_5" to GrammarFormulaDetail(
        formulaId = "verbityyppi_5",
        meaningAndUsageVi = """
            **Động từ nhóm 5 (Verbityyppi 5)** kết thúc bằng **-ita / -itä**, ví dụ: *tarvita* (cần), *valita* (chọn), *häiritä* (làm phiền), *mainita* (nhắc tới), *tulkita* (phiên dịch/diễn giải), *harkita* (cân nhắc), *palkita* (thưởng), *sijaita* (tọa lạc), *hallita* (kiểm soát/thành thạo), *merkitä* (có nghĩa là/đánh dấu).

            **Khi nào dùng:**
            • Rất thông dụng trong đời sống lẫn công việc & kỳ thi YKI (diễn tả nhu cầu, lựa chọn, ý nghĩa, vị trí địa lý, cân nhắc quyết định).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Cắt đuôi -ta/-tä và thêm -tse-",
                detailVi = "Giữ lại chữ **-i-**, bỏ **-ta/-tä**, rồi gắn **-tse-**:\n• *tarvi-ta → tarvi + tse → **tarvitse-***\n• *vali-ta → vali + tse → **valitse-***\n• *häiri-tä → häiri + tse → **häiritse-***\n• *sijai-ta → sijai + tse → **sijaitse-***\n• *merki-tä → merki + tse → **merkitse-***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · KHÔNG có K-P-T! Gắn đuôi ngôi trực tiếp",
                detailVi = "Động từ nhóm 5 hoàn toàn **không có biến âm K-P-T** (*tulkita → tulkitsen*, *harkita → harkitsen*, *palkita → palkitsen*). Gắn đủ 6 đuôi ngôi vào thân **-tse-** (ngôi *hän* kéo dài thành **-tsee**; ngôi *he* chọn **-tsevat/-tsevät** theo hòa âm nguyên âm)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chia phủ định hiện tại",
                detailVi = "Dùng **en / et / ei / emme / ette / eivät** + thân **-tse** (bỏ *-n* của ngôi *minä*): *en tarvitse, et valitse, ei häiritse, emme mainitse, eivät merkitse*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia 6 ngôi 'tarvita' (hòa âm sau) & 'häiritä' (hòa âm trước)",
                headers = listOf("Ngôi", "tarvita (cần)", "häiritä (làm phiền)"),
                rows = listOf(
                    listOf("minä", "tarvitsen / en tarvitse", "häiritsen / en häiritse"),
                    listOf("sinä", "tarvitset / et tarvitse", "häiritset / et häiritse"),
                    listOf("hän", "tarvitsee / ei tarvitse", "häiritsee / ei häiritse"),
                    listOf("me", "tarvitsemme / emme tarvitse", "häiritsemme / emme häiritse"),
                    listOf("te", "tarvitsette / ette tarvitse", "häiritsette / ette häiritse"),
                    listOf("he", "tarvitsevat / eivät tarvitse", "häiritsevät / eivät häiritse")
                ),
                footnoteVi = "Ở quá khứ đơn (imperfekti), chữ -e- trong -tse- rụng trước -i-: tarvitsin, valitsin, häiritsin, mainitsi."
            )
        ),
        exceptionsVi = listOf(
            "Không phải mọi động từ đuôi -ita/-itä đều là Nhóm 5! Một vài động từ rất quen thuộc đuôi -ita/-itä lại thuộc **Nhóm 4** (bỏ -t-): **selvitä → selviän** (vượt qua/sáng tỏ), **keritä → kerkiän** (kịp — khẩu ngữ), **hirvitä → hirviän** (dám/kinh hãi).",
            "Chú ý cấu trúc phủ định bắt buộc: **Minun ei tarvitse + nguyên mẫu** = 'Tôi không cần phải...' (dùng *tarvitse* thay cho *ei täyty*!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tarvitsen** uuden talvitakin talveksi.", "Tôi cần một chiếc áo khoác mùa đông mới cho mùa đông.", "tarvita → tarvitsen."),
            GrammarRichExample("Dễ", "Hän **valitsee** aina vihreän teen.", "Cô ấy luôn chọn trà xanh.", "valita ngôi hän → valitsee."),
            GrammarRichExample("Trung bình", "Anteeksi, **häiritsenkö** sinua nyt?", "Xin lỗi, tôi có đang làm phiền bạn không?", "häiritä → häiritsen + -kö (hòa âm ä, i)."),
            GrammarRichExample("Trung bình", "Sinun ei **tarvitse** maksaa tätä laskua vielä tänään.", "Bạn không cần trả hóa đơn này ngay hôm nay đâu.", "Cấu trúc 'ei tarvitse' = không cần phải."),
            GrammarRichExample("Khó", "Hotelli **sijaitsee** aivan rautatieaseman vieressä.", "Khách sạn tọa lạc ngay cạnh nhà ga tàu hỏa.", "sijaita → sijaitsee."),
            GrammarRichExample("Khó", "He **harkitsevat** muuttoa toiseen kaupunkiin, koska uusi työ **merkitsee** heille paljon.", "Họ đang cân nhắc chuyển sang thành phố khác, vì công việc mới có ý nghĩa rất lớn với họ.", "harkita → harkitsevat; merkitä → merkitsee (không K-P-T).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minä tarvitan apua / tarvian apua.", "Minä tarvitsen apua.", "tarvita thuộc Nhóm 5 nên bắt buộc bỏ -ta và chèn -tse- (tarvitsen)."),
            GrammarMistakeItem("Mitä tämä sana merkii?", "Mitä tämä sana merkitsee?", "merkitä (có nghĩa là) thuộc Nhóm 5 → merkitsee."),
            GrammarMistakeItem("Minä selvitse hyvin.", "Minä selviän hyvin.", "selvitä là ngoại lệ đuôi -itä nhưng thuộc Nhóm 4 (selviän, hän selviää).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Nhóm 5 (-ita/-itä → -tse-) vs. Nhóm 4 (-ita/-itä ngoại lệ: selvitä)",
                differenceVi = "Hầu hết động từ -ita/-itä (tarvita, valita, häiritä, mainita, sijaita, merkitä, harkita, hallita) đều chèn -tse- và không có K-P-T. Riêng selvitä chia theo Nhóm 4 (selviän).",
                exampleFi = "**tarvita → tarvitsen** (Nhóm 5) ≠ **selvitä → selviän** (Nhóm 4)",
                exampleVi = "Chỉ cần thuộc nhóm ~10 động từ Nhóm 5 hay dùng nhất là đủ cho A2–B2."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, động từ siêu quen **tarvita** thường rút gọn mạnh thành **tarvii** (không có -tse-!): *Mä tarviin apuu*, *Sun ei tarvii tulla*. Còn các động từ nhóm 5 khác (*valita, häiritä, merkitä*) vẫn giữ *-tse-* trong giao tiếp hằng ngày.",
        registerPairs = listOf(
            "Minä tarvitsen apua." to "Mä tarviin apuu.",
            "Sinun ei tarvitse tulla." to "Sun ei tarvii tulla.",
            "Hän ei häiritse ketään." to "Se ei häiritse ketään."
        ),
        memoryTipDetailedVi = "**Mẹo 'Nhóm 5 có TSE':** Nhớ cụm câu vàng chứa 5 động từ Nhóm 5 hay gặp nhất: *'Tôi **cần** (tarvitsen) **chọn** (valitsen) một nơi **tọa lạc** (sijaitsee) yên tĩnh, không ai **làm phiền** (häiritsee) và **cân nhắc** (harkitsen) kỹ!'* — tất cả đều có **-tse-** và **không bao giờ có K-P-T**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia ngôi 'hän' cho 'sijaita' (tọa lạc) và 'merkitä' (có nghĩa là).", "sijaitsee / merkitsee", "Bỏ -ta/-tä thêm -tsee cho ngôi hän."),
            GrammarSelfCheckItem("2. Chia phủ định ngôi 'he' cho 'häiritä' (làm phiền).", "he eivät häiritse", "Phủ định dùng eivät + thân -tse (không kéo dài -tsee)."),
            GrammarSelfCheckItem("3. Chia ngôi 'minä' cho 'harkita' (cân nhắc) và ngoại lệ 'selvitä' (vượt qua).", "harkitsen / selviän", "harkita là Nhóm 5 (-tse-, không K-P-T); selvitä là ngoại lệ Nhóm 4.")
        )
    )
)
