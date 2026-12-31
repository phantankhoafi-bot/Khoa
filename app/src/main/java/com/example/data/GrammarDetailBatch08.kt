package com.example.data

/**
 * Rich grammar formula details — Batch 08 (Formulas #57–#64):
 * Komparatiivi, Superlatiivi, -sti adverbi, Yhdyssana,
 * Kongruenssi, Partikkeliverbi, Postpositiot (Genetiivi), Prepositiot (Partitiivi).
 */
val grammarDetailBatch08: Map<String, GrammarFormulaDetail> = mapOf(
    "komparatiivi" to GrammarFormulaDetail(
        formulaId = "komparatiivi",
        meaningAndUsageVi = """
            **Komparatiivi (So sánh hơn của tính từ — đuôi *-mpi* + *kuin*):** dùng để so sánh mức độ cao hơn giữa hai người, hai vật hoặc hai trạng thái ("lớn hơn, rẻ hơn, nhanh hơn, tốt hơn").

            **Khi nào dùng:**
            • So sánh trực tiếp với **kuin** ("hơn"): *Helsinki on **suurempi kuin** Turku* (Helsinki lớn hơn Turku).
            • So sánh đảo gọn với **Partitiivi đứng trước** (trang trọng hơn, không cần *kuin*): *Helsinki on **Turkua suurempi*** (y hệt nghĩa trên!).
            • Làm định ngữ trước danh từ (phải chia cách đồng dạng với danh từ!): *Asun **isommassa** talossa* (Tôi sống trong ngôi nhà lớn hơn), *Haluan ostaa **uudemman** puhelimen*.
            • Diễn tả "ngày càng... hơn": *Sää muuttuu **lämpimämmäksi***; *yhä **parempi*** (ngày càng tốt hơn).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) — K-P-T giống Genetiivi!",
                detailVi = "• K-P-T thuận → **YẾU**: *helppo → helpo-*, *halpa → halva-*, *tarkka → tarka-*, *kiltti → kilti-*, *uusi → uude-*.\n• K-P-T ngược → **MẠNH**: *rikas → rikkaa-*, *hidas → hitaa-*, *puhdas → puhtaa-*, *kaunis → kaunii-*, *lämmin → lämpimä-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · QUY TẮC ĐẶC BIỆT: Tính từ 2 âm tiết đuôi -a/-ä → đổi -a/-ä thành -e- trước -mpi!",
                detailVi = "• **2 âm tiết đuôi -a / -ä** (đổi sang **-e-**): *vanha → **vanhempi***, *halpa → **halvempi***, *kylmä → **kylmempi***, *paha → **pahempi***, *kuiva → **kuivempi***, *selvä → **selvempi***, *köyhä → **köyhempi***.\n• **≥ 3 âm tiết đuôi -a / -ä** (GIỮ NGUYÊN -a/-ä!): *mukava → **mukavampi***, *vaikea → **vaikeampi***, *nopea → **nopeampi***, *tärkeä → **tärkeämpi***, *hauska* (2 âm tiết! → ***hauskempi***!), *matala → **matalampi***.\n• **Các nguyên âm khác (-o, -ö, -u, -y, -e, -i, -aa, -ii):** giữ nguyên + **-mpi** (*iso → isompi*, *helppo → helpompi*, *pieni → pienempi*, *suuri → suurempi*, *uusi → uudempi*, *kaunis → kauniimpi*, *rikas → rikkaampi*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Biến cách Komparatiivi (thân mạnh -mpa-/-mpä- · thân yếu -mma-/-mmä-!)",
                detailVi = "• Khi đứng trước danh từ chia cách, *-mpi* áp dụng K-P-T thuận **mp ↔ mm**:\n  - Số ít: *vanhe**mpi*** (Nom.), *vanhe**mman*** (Gen.), *vanhe**mpaa*** (Part. — mạnh!), *vanhe**mmassa*** (Iness. — yếu!), *vanhe**mpaan*** (Ill. — mạnh!).\n  - Số nhiều: *vanhe**mmat*** (Nom. pl.), *vanhe**mpia*** (Part. pl. — mạnh!), *vanhe**mmissa*** (Iness. pl. — yếu!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo & biến cách Komparatiivi (số ít & số nhiều)",
                headers = listOf("Tính từ gốc", "Komparatiivi (Nom.)", "Genetiivi / Inessiivi sg.", "Nom. pl. / Part. pl."),
                rows = listOf(
                    listOf("iso (to)", "isompi", "isomman / isommassa", "isommat / isompia"),
                    listOf("helppo (dễ)", "helpompi", "helpomman / helpommassa", "helpommat / helpompia"),
                    listOf("vanha (cũ/già — 2 âm tiết)", "vanhempi", "vanhemman / vanhemmassa", "vanhemmat / vanhempia"),
                    listOf("halpa (rẻ — 2 âm tiết)", "halvempi", "halvemman / halvemmassa", "halvemmat / halvempia"),
                    listOf("mukava (thoải mái — 3 âm tiết)", "mukavampi", "mukavamman / mukavammassa", "mukavammat / mukavampia"),
                    listOf("kaunis / rikas (ngược)", "kauniimpi / rikkaampi", "kauniimman / rikkaamman", "kauniimmat / rikkaampia"),
                    listOf("hyvä (tốt — bất quy tắc!)", "parempi", "paremman / paremmassa", "paremmat / parempia"),
                    listOf("pitkä (dài — bất quy tắc!)", "pidempi / pitempi", "pidemmän / pidemmässä", "pidemmät / pidempiä")
                ),
                footnoteVi = "Hòa âm: nếu từ gốc có ä/ö/y hoặc chỉ e, i → biến cách theo ä (pienempää, lämpimämpää, pidempää)."
            )
        ),
        exceptionsVi = listOf(
            "**hyvä → parempi** (tốt hơn — hoàn toàn bất quy tắc!).",
            "**pitkä → pidempi / pitempi** (dài hơn — cả hai đều chuẩn, *pidempi* phổ biến hơn).",
            "**lyhyt → lyhyempi** (ngắn hơn), **ohut → ohuempi** (mỏng hơn), **kevyt → kevyempi** (nhẹ hơn).",
            "**kiva → kivempi** (hoặc *kivampi*), **paljon → enemmän** (nhiều hơn), **vähän → vähemmän** (ít hơn)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tämä kahvi on **kuumempaa** ja **parempaa kuin** tuo tee.", "Cà phê này nóng hơn và ngon hơn trà kia.", "kuuma (2 âm tiết) → kuumempi (Part.: kuumempaa); hyvä → parempi."),
            GrammarRichExample("Dễ", "Veljeni on kaksi vuotta **vanhempi kuin** minä.", "Anh trai tôi lớn hơn tôi hai tuổi.", "vanha (2 âm tiết) → vanhempi."),
            GrammarRichExample("Trung bình", "Muutimme **isompaan** ja **rauhallisempaan** asuntoon.", "Chúng tôi đã chuyển đến một căn hộ lớn hơn và yên tĩnh hơn.", "Illatiivi mạnh (-mpaan): isompaan, rauhallisempaan."),
            GrammarRichExample("Trung bình", "Talvella päivät ovat paljon **lyhyempiä** ja **kylmempiä** kuin kesällä.", "Vào mùa đông ban ngày ngắn hơn và lạnh hơn nhiều so với mùa hè.", "Partitiivi số nhiều mạnh (-mpia/-mpiä): lyhyempiä, kylmempiä."),
            GrammarRichExample("Khó", "Suomen kieli tuntuu kuukausi kuukaudelta **helpommalta** ja **mukavammalta**.", "Tiếng Phần Lan cảm thấy mỗi tháng lại dễ hơn và thú vị hơn.", "tuntua + Ablatiivi yếu (-mmalta): helpommalta, mukavammalta."),
            GrammarRichExample("Khó", "Oulua **pohjoisemmassa** on vielä kylmempää, mutta **vanhemmissa** taloissa tunnelma on usein **lämpimämpi**.", "Ở phía bắc hơn Oulu trời còn lạnh hơn nữa, nhưng trong những ngôi nhà cũ hơn bầu không khí thường ấm áp hơn.", "Partitiivi + Komparatiivi (Oulua pohjoisemmassa); Inessiivi pl. yếu (vanhemmissa).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tämä kirja on enemmän hyvä kuin se.", "Tämä kirja on parempi kuin se.", "KHÔNG dịch từng chữ 'more good' thành 'enemmän hyvä' — tiếng Phần Lan luôn dùng đuôi -mpi (hoặc bất quy tắc parempi)!"),
            GrammarMistakeItem("Hän on vanhampi / halpampi kuin minä.", "Hän on vanhempi / halvempi kuin minä.", "1) Tính từ 2 âm tiết đuôi -a/-ä đổi thành -e- (vanhempi, halvempi); 2) K-P-T thuận hạ bậc (halpa → halvempi)."),
            GrammarMistakeItem("Isompi kun minä.", "Isompi kuin minä.", "Từ 'hơn' trong so sánh luôn viết là 'kuin' (có chữ i), không phải 'kun'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "vanhempi kuin minä vs. minua vanhempi",
                differenceVi = "Nghĩa hoàn toàn giống nhau! **Komparatiivi + kuin + Nominatiivi** (*vanhempi kuin minä*) tự nhiên trong cả nói và viết. **Partitiivi + Komparatiivi** (*minua vanhempi*, *Helsinkiä pienempi*) gọn, rất phổ biến trong văn viết và báo chí.",
                exampleFi = "Hän on **pidempi kuin** minä. = Hän on **minua pidempi**.",
                exampleVi = "Lưu ý: không bao giờ trộn cả hai thành 'minua pidempi kuin'!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Komparatiivi hầu như giữ nguyên **-mpi** (đôi khi rụng *-i* thành *-mp* ở vài vùng), nhưng **kuin** rút gọn thành **ku** (*Tää on parempi ku toi*, *Mä oon sua vanhempi*).",
        registerPairs = listOf(
            "Tämä on parempi kuin tuo." to "Tää on parempi ku toi.",
            "Hän on kaksi vuotta minua vanhempi." to "Se on kaks vuotta mua vanhempi.",
            "Haluan isomman kahvin." to "Mä haluun isomman kahvin."
        ),
        memoryTipDetailedVi = "**Mẹo '2 âm tiết -a/-ä → -e-mpi · Biến cách MP ↔ MM':** Nhớ câu thần chú *vanha → **vanhempi**, halpa → **halvempi**, hyvä → **parempi**, pitkä → **pidempi***. Khi gắn cách thì **mp** hạ thành **mm** ở Gen./Iness./Adess. (*vanhemman, vanhemmassa*) và giữ **mp** ở Part./Ill. (*vanhempaa, vanhempaan*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo Komparatiivi cho: kylmä, helppo, mukava, hyvä.", "kylmempi / helpompi / mukavampi / parempi", "kylmä (2 âm tiết → -e-); helppo (pp→p); mukava (3 âm tiết giữ a); hyvä bất quy tắc parempi."),
            GrammarSelfCheckItem("2. Chia Inessiivi số ít cho 'uudempi asunto' (căn hộ mới hơn).", "uudemmassa asunnossa", "uudempi hạ mp→mm trước -ssa → uudemmassa."),
            GrammarSelfCheckItem("3. Viết lại dùng cấu trúc gọn không cần 'kuin': 'Juna on nopeampi kuin bussi.'", "Juna on bussia nopeampi.", "Đưa vật bị so sánh lên trước ở dạng Partitiivi (bussia) + Komparatiivi (nopeampi).")
        )
    ),

    "superlatiivi" to GrammarFormulaDetail(
        formulaId = "superlatiivi",
        meaningAndUsageVi = """
            **Superlatiivi (So sánh nhất của tính từ — đuôi *-in*):** diễn tả mức độ cao nhất trong một tập hợp từ 3 đối tượng trở lên ("lớn nhất, tốt nhất, đẹp nhất, rẻ nhất").

            **Khi nào dùng:**
            • Vị ngữ hoặc định ngữ chỉ cái nhất: *Helsinki on Suomen **suurin** kaupunki* (Helsinki là thành phố lớn nhất Phần Lan), *Tämä on elämäni **paras** päivä* (Đây là ngày tuyệt vời nhất đời tôi).
            • Lưu ý giới từ đi kèm: "nhất trong (tất cả)" dùng **Genetiivi + *kaikkein*** để nhấn mạnh (***kaikkein** suurin* = lớn nhất trong tất cả) hoặc **Elatiivi (-sta/-stä)** (*luokan **paras** / **kaikista** opiskelijoista ahkerin*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) và biến đổi nguyên âm cuối trước -in!",
                detailVi = "• **-a, -ä, -e, -i (nguyên âm đơn) → RỤNG + -in:**\n  - *vanha → **vanhin***, *halpa → **halvin*** (p→v!), *kylmä → **kylmin***, *mukava → **mukavin***, *suuri → **suurin***, *pieni → **pienin***, *uusi → **uusin*** (chú ý: *s* giữ nguyên, KHÔNG thành *uudin*!), *tuore → **tuorein*** (đuôi -e kéo dài *-ee-* rút còn *-e-* + *-in*!).\n• **-o, -ö, -u, -y → GIỮ NGUYÊN + -in:**\n  - *iso → **isoin***, *helppo → **helpoin*** (pp→p!), *hieno → **hienoin***, *paksu → **paksuin***, *hullu → **hulluin***.\n• **-aa / -ää / -ii / -ea / -eä → rút ngắn thành 1 nguyên âm + -in:**\n  - *rikas (rikkaa-) → **rikkain***, *puhdas (puhtaa-) → **puhtain***, *kaunis (kaunii-) → **kaunein*** (i→e!), *kallis (kallii-) → **kallein*** (i→e!), *nopea → **nopein***, *vaikea → **vaikein***, *tärkeä → **tärkein***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Biến cách Superlatiivi (thân mạnh -impa-/-impä- · thân yếu -imma-/-immä-!)",
                detailVi = "• **Nominatiivi sg.:** *vanhin, suurin, helpoin*.\n• **Partitiivi sg.:** *-inta / -intä* (*vanhinta, suurinta, helpointa*) HOẶC *-impaa/-impää* (*vanhimpaa* ít dùng hơn; **-inta/-intä** chuẩn và tự nhiên nhất!).\n• **Genetiivi / Inessiivi / Adessiivi (YẾU -mm-):** *vanhimman, vanhimmassa, suurimmalla, helpoimmasta*.\n• **Illatiivi (MẠNH -mp-):** *vanhimpaan, suurimpaan, kauneimpaan*.\n• **Số nhiều:** *vanhimmat* (Nom. pl.), *vanhimpia* (Part. pl. — mạnh), *vanhimmissa* (Iness. pl. — yếu)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo & biến cách Superlatiivi (số ít & số nhiều)",
                headers = listOf("Tính từ gốc", "Superlatiivi (Nom.)", "Genetiivi / Inessiivi sg.", "Part. sg. / Part. pl."),
                rows = listOf(
                    listOf("vanha (cũ/già)", "vanhin", "vanhimman / vanhimmassa", "vanhinta / vanhimpia"),
                    listOf("helppo (dễ)", "helpoin", "helpoimman / helpoimmassa", "helpointa / helpoimpia"),
                    listOf("suuri / uusi", "suurin / uusin", "suurimman / uusimman", "suurinta / uusimpia"),
                    listOf("nopea / tärkeä", "nopein / tärkein", "nopeimman / tärkeimmän", "nopeinta / tärkeimpiä"),
                    listOf("kaunis / kallis", "kaunein / kallein", "kauneimman / kalleimman", "kauneinta / kalleimpia"),
                    listOf("hyvä (bất quy tắc!)", "paras", "parhaan / parhaassa", "parasta / parhaita"),
                    listOf("pitkä (bất quy tắc!)", "pisin", "pisimmän / pisimmässä", "pisintä / pisimpiä")
                ),
                footnoteVi = "Bất quy tắc đặc biệt: hyvä → paras (thân parhaa-); pitkä → pisin; lyhyt → lyhin; lämmin → lämpimin; uusi → uusin."
            )
        ),
        exceptionsVi = listOf(
            "**hyvä → paras** (tốt nhất — biến cách theo nhóm *-as*: *parhaan, parasta, parhaassa, parhaaseen, parhaat, parhaita*! Đôi khi gặp dạng trang trọng *parhain*).",
            "**pitkä → pisin** (dài nhất), **lyhyt → lyhin** (ngắn nhất), **ohut → ohuin** (mỏng nhất), **uusi → uusin** (mới nhất — KHÔNG thành *uudin*!).",
            "**kaunis → kaunein** và **kallis → kallein** (đổi *-ii-* thành *-ei-* để tránh khó đọc *kauniin* trùng Genetiivi!).",
            "**paljon → eniten** (nhiều nhất), **vähän → vähiten** (ít nhất)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tämä on kaupungin **paras** kahvila ja **halvin** lounaspaikka.", "Đây là quán cà phê ngon nhất và nơi ăn trưa rẻ nhất thành phố.", "hyvä → paras; halpa → halvin (p→v)."),
            GrammarRichExample("Dễ", "Saimaa on Suomen **suurin** järvi ja Kemijoki on **pisin** joki.", "Saimaa là hồ lớn nhất Phần Lan và sông Kemijoki là con sông dài nhất.", "suuri → suurin; pitkä → pisin."),
            GrammarRichExample("Trung bình", "Asumme alueen **vanhimmassa** talossa, mutta meillä on **uusin** keittiö.", "Chúng tôi sống trong ngôi nhà cổ nhất khu vực, nhưng chúng tôi có căn bếp mới nhất.", "vanhin → vanhimmassa (-mm- yếu); uusi → uusin."),
            GrammarRichExample("Trung bình", "Mikä on **tärkeintä** elämässä ja mikä on **kaunein** paikka, missä olet käynyt?", "Điều gì quan trọng nhất trong cuộc sống và đâu là nơi đẹp nhất bạn từng đến?", "tärkeä → tärkeintä (Part. sg.); kaunis → kaunein."),
            GrammarRichExample("Khó", "Valitsimme **nopeimman** reitin, jotta pääsisimme perille **parhaaseen** mahdolliseen aikaan.", "Chúng tôi đã chọn tuyến đường nhanh nhất để tới nơi vào thời điểm tốt nhất có thể.", "nopea → nopeimman; paras → parhaaseen (Ill. -seen!)."),
            GrammarRichExample("Khó", "Hän on yksi **parhaista** ystävistäni ja kuuluu työpaikkamme **ahkerimpiin** työntekijöihin.", "Cô ấy là một trong những người bạn tốt nhất của tôi và thuộc nhóm những nhân viên chăm chỉ nhất công ty.", "yksi + Elat. pl. (parhaista); ahkera → ahkerimpiin (Ill. pl. mạnh -mp-).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän on kaikkein hyvä / hyvänin.", "Hän on (kaikkein) paras.", "So sánh nhất của 'hyvä' là bất quy tắc 'paras' (không thêm -in vào hyvä!)."),
            GrammarMistakeItem("Tämä on kalliin puhelin / uudin puhelin.", "Tämä on kallein puhelin / uusin puhelin.", "'kalliin' là Genetiivi của 'kallis'; Superlatiivi là 'kallein'! Và 'uusi' → 'uusin'."),
            GrammarMistakeItem("Asun suurin kaupungissa.", "Asun suurimmassa kaupungissa.", "Superlatiivi đứng trước danh từ phải chia cùng cách theo thân -imma-/-impa- (suurimmassa)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "yksi parhaista (Elatiivi số nhiều) — mẫu câu 'một trong những ... nhất'",
                differenceVi = "Rất hay dùng trong văn viết/nói YKI: **yksi + [Superlatiivi Elatiivi số nhiều] + [Danh từ Elatiivi số nhiều]** (*yksi **suurimmista** kaupungeista*, *yksi **parhaista** kirjoista*).",
                exampleFi = "Turku on yksi Suomen **vanhimmista** kaupungeista.",
                exampleVi = "Chú ý dùng Elatiivi số nhiều (-immista / parhaista), không dùng Nominatiivi!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Superlatiivi giữ nguyên dạng **-in** và **paras** (*paras kaveri, isoin talo, kallein puhelin*), chỉ có các đuôi cách dài rút gọn nhẹ (*suurimmas kaupungis, parhaas paikas, parast ruokaa*).",
        registerPairs = listOf(
            "Tämä on kaikkein paras vaihtoehto." to "Tää on ihan paras vaihtoehto.",
            "Se on yksi parhaista elokuvista." to "Se on yks parhaist leffoist.",
            "Mikä on tärkeintä sinulle?" to "Mikä on tärkeint sulle?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Bộ 5 bất quy tắc vàng của Superlatiivi':** **hyvä → paras** (thân *parhaa-*), **pitkä → pisin**, **uusi → uusin**, **kaunis → kaunein**, **kallis → kallein**. Khi chia cách, mọi Superlatiivi *-in* đều bung thành **-imma- (yếu) / -impa- (mạnh)** giống hệt Komparatiivi!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo Superlatiivi cho: hyvä, pitkä, kallis, helppo.", "paras / pisin / kallein / helpoin", "hyvä→paras, pitkä→pisin, kallis→kallein, helppo (pp→p, giữ o)→helpoin."),
            GrammarSelfCheckItem("2. Chia Inessiivi số ít cho 'paras ravintola' và 'suurin kaupunki'.", "parhaassa ravintolassa / suurimmassa kaupungissa", "paras → thân parhaa- + -ssa; suurin → thân yếu suurimma- + -ssa."),
            GrammarSelfCheckItem("3. Dịch: 'Đây là một trong những câu hỏi khó nhất.'", "Tämä on yksi vaikeimmista kysymyksistä.", "yksi + Elatiivi pl.: vaikea → vaikein → vaikeimmista kysymyksistä.")
        )
    ),

    "sti_adverbi" to GrammarFormulaDetail(
        formulaId = "sti_adverbi",
        meaningAndUsageVi = """
            **Trạng từ cách thức *-sti* (*Tavan adverbi*):** biến một **tính từ** thành **trạng từ bổ nghĩa cho động từ** (tương đương đuôi *-ly* trong tiếng Anh: "một cách nhanh chóng, cẩn thận, lịch sự, dễ dàng").

            **Khi nào dùng:**
            • Miêu tả **cách thức** thực hiện hành động (trả lời câu hỏi *Miten?*): *Hän puhuu **selvästi** ja **nopeasti*** (Anh ấy nói rõ ràng và nhanh chóng), *Ratkaisin ongelman **helposti*** (Tôi giải quyết vấn đề một cách dễ dàng).
            • Miêu tả thái độ cả câu (đứng đầu câu hoặc sau động từ): ***Valitettavasti** en pääse* (Đáng tiếc là tôi không tham dự được), ***Toivottavasti** näemme pian!* (Hy vọng ta sớm gặp lại!), ***Varmasti** onnistut!* (Chắc chắn bạn sẽ thành công!).
            • Lưu ý: Trạng từ *-sti* **KHÔNG biến đổi theo cách hay số**!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi số ít (bỏ -n) + -sti (KHÔNG đổi theo hòa âm!)",
                detailVi = "• K-P-T thuận → **YẾU**: *helppo → **helposti*** (pp→p), *tarkka → **tarkasti*** (kk→k), *kiltti → **kiltisti*** (tt→t), *nopea → **nopeasti***, *vaikea → **vaikeasti***, *luonnollinen → **luonnollisesti***.\n• K-P-T ngược → **MẠNH**: *hidas → **hitaasti*** (d→t), *kaunis → **kauniisti***, *puhdas → **puhtaasti***, *kohtelias → **kohteliaasti***, *ystävällinen → **ystävällisesti***.\n• Số đếm + **-sti** = **'mấy lần'**: *kerran* (1 lần — bất quy tắc!), *kahdesti* (2 lần), *kolmesti* (3 lần), *monesti* (nhiều lần)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · So sánh hơn (-mmin) và So sánh nhất (-immin) của trạng từ",
                detailVi = "• **So sánh hơn (Komparatiivi):** đổi đuôi *-mpi* của tính từ sang **-mmin**: *nopeampi → **nopeammin*** (nhanh hơn), *helpompi → **helpommin*** (dễ hơn), *hitaampi → **hitaammin*** (chậm hơn), *parempi → **paremmin*** (tốt hơn)!\n• **So sánh nhất (Superlatiivi):** đổi sang **-immin** (hoặc **-iten**): *nopein → **nopeimmin***, *helpoin → **helpoimmin***, *paras → **parhaiten*** (tốt nhất — bất quy tắc!), *usea → **useimmin*** (thường xuyên nhất)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng trạng từ -sti cùng dạng So sánh hơn (-mmin) & So sánh nhất (-immin)",
                headers = listOf("Tính từ gốc", "Trạng từ (-sti)", "So sánh hơn (-mmin)", "So sánh nhất (-immin)"),
                rows = listOf(
                    listOf("nopea (nhanh)", "nopeasti", "nopeammin", "nopeimmin"),
                    listOf("hidas (chậm)", "hitaasti", "hitaammin", "hitaimmin"),
                    listOf("helppo (dễ)", "helposti", "helpommin", "helpoimmin"),
                    listOf("tarkka (cẩn thận)", "tarkasti", "tarkemmin", "tarkimmin"),
                    listOf("kaunis (đẹp)", "kauniisti", "kauniimmin", "kauneimmin"),
                    listOf("selvä (rõ ràng)", "selvästi", "selvemmin", "selvimmin"),
                    listOf("hyvä (tốt — BQT!)", "hyvin (!)", "paremmin", "parhaiten (!)")
                ),
                footnoteVi = "Cảnh báo nổi tiếng: 'hyvästi' KHÔNG có nghĩa là 'tốt' mà nghĩa là 'Vĩnh biệt!' — trạng từ của 'hyvä' là 'hyvin'!"
            )
        ),
        exceptionsVi = listOf(
            "**hyvä → hyvin** (tốt/giỏi — *Puhut suomea **hyvin***). Từ *hyvästi* nghĩa là **'Vĩnh biệt / Tạm biệt mãi mãi'**!",
            "**paljon** (nhiều), **vähän** (ít), **oikein** (đúng/rất), **väärin** (sai) là trạng từ gốc Instruktiivi, không thêm *-sti*.",
            "Số lần: **kerran** (1 lần — KHÔNG nói *yhdesti*), **kahdesti** (2 lần), **kolmesti** (3 lần), từ 4 trở đi thường nói *neljä kertaa, viisi kertaa*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Voisitko puhua vähän **hitaammin** ja **selvemmin**?", "Bạn có thể nói chậm hơn và rõ hơn một chút được không?", "So sánh hơn trạng từ: hitaammin, selvemmin."),
            GrammarRichExample("Dễ", "Hän hymyili **ystävällisesti** ja vastasi **kohteliaasti**.", "Cô ấy mỉm cười thân thiện và trả lời lịch sự.", "ystävällinen → ystävällisesti; kohtelias → kohteliaasti."),
            GrammarRichExample("Trung bình", "**Valitettavasti** en ehdi tänään, mutta **toivottavasti** näemme huomenna!", "Đáng tiếc là hôm nay tôi không kịp, nhưng hy vọng ngày mai ta sẽ gặp nhau!", "Trạng từ đánh giá thái độ đứng đầu câu."),
            GrammarRichExample("Trung bình", "Olen käynyt Rovaniemellä **kahdesti** ja puhun suomea jo melko **hyvin**.", "Tôi đã đến Rovaniemi hai lần và nói tiếng Phần Lan đã khá tốt.", "kahdesti (2 lần); hyvä → hyvin (không dùng hyvästi!)."),
            GrammarRichExample("Khó", "Lue ohjeet **tarkasti**, jotta osaat ratkaista tehtävän **helposti** ja **nopeasti**.", "Hãy đọc hướng dẫn cẩn thận để bạn biết cách giải bài tập một cách dễ dàng và nhanh chóng.", "K-P-T thuận: tarkka → tarkasti; helppo → helposti."),
            GrammarRichExample("Khó", "Opin **parhaiten** harjoittelemalla säännöllisesti, ja nyt ymmärrän uutisia paljon **paremmin** kuin ennen.", "Tôi học tốt nhất bằng cách luyện tập đều đặn, và giờ tôi hiểu tin tức tốt hơn nhiều so với trước đây.", "hyvin → paremmin → parhaiten; säännöllisesti.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän puhuu suomea hyvästi / hyvä.", "Hän puhuu suomea hyvin.", "Trạng từ của 'hyvä' là 'hyvin'! 'hyvästi' nghĩa là 'vĩnh biệt'."),
            GrammarMistakeItem("Hän ajaa hidasti / helpposti.", "Hän ajaa hitaasti / helposti.", "Phải lấy THÂN GENETIIVI trước khi gắn -sti: hidas → hitaa- → hitaasti; helppo → helpo- → helposti!"),
            GrammarMistakeItem("Puhu hitaampi! / Tee se parempi!", "Puhu hitaammin! / Tee se paremmin!", "Bổ nghĩa cho ĐỘNG TỪ (nói chậm hơn, làm tốt hơn) phải dùng so sánh hơn TRẠNG TỪ (-mmin), không dùng tính từ (-mpi)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Tính từ (-mpi / -in) vs. Trạng từ (-sti / -mmin / -immin)",
                differenceVi = "Tính từ bổ nghĩa cho **DANH TỪ** hoặc sau *olla* (*Hän on **nopea*** = Anh ấy nhanh). Trạng từ bổ nghĩa cho **ĐỘNG TỪ hành động** (*Hän juoksee **nopeasti*** = Anh ấy chạy nhanh).",
                exampleFi = "Auto on **nopeampi** (tính từ). ≠ Auto kulkee **nopeammin** (trạng từ).",
                exampleVi = "Thấy động từ hành động (juosta, puhua, ajaa, opiskella) → dùng -sti / -mmin!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-sti** thường giữ nguyên ở nhiều từ (*nopeesti, helposti, varmasti, oikeesti* — lưu ý *ea → ee* trong *nopeesti, oikeesti*!), hoặc đôi khi rút thành *-st* (*hirveest, varmast*). Đuôi **-mmin** giữ nguyên (*nopeemmin, paremmin*).",
        registerPairs = listOf(
            "Tämä on oikeasti todella helppoa." to "Tää on oikeesti tosi helppoo.",
            "Tulen nopeasti takaisin." to "Mä tuun nopeesti takas.",
            "Voisitko puhua vähän hitaammin?" to "Voisiks sä puhuu vähän hitaammin?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Genetiivi + -STI · So sánh -MMIN':** Lấy thân Genetiivi (*hitaa-, helpo-, tarka-, ystävällise-*) + **-sti**. Bổ nghĩa cho động từ ở so sánh hơn thì đổi **-mpi → -mmin** (*paremmin, nopeammin*). Và nhớ mãi: **hyvin** (tốt) ≠ **hyvästi** (vĩnh biệt)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo trạng từ -sti từ: hidas, helppo, tarkka, hyvä.", "hitaasti / helposti / tarkasti / hyvin", "Thân Genetiivi + -sti; riêng hyvä → hyvin."),
            GrammarSelfCheckItem("2. Chuyển sang so sánh hơn trạng từ: 'Hän laulaa kauniisti ja oppii nopeasti.'", "Hän laulaa kauniimmin ja oppii nopeammin.", "kauniimpi → kauniimmin; nopeampi → nopeammin."),
            GrammarSelfCheckItem("3. Điền dạng đúng: '____ (Toivottava) koe menee ____ (hyvä — so sánh nhất)!'", "Toivottavasti / parhaiten", "toivottava → toivottavasti; hyvä → hyvin → paremmin → parhaiten.")
        )
    ),

    "yhdyssana" to GrammarFormulaDetail(
        formulaId = "yhdyssana",
        meaningAndUsageVi = """
            **Từ ghép (*Yhdyssana*) & Quy tắc dấu gạch nối (*yhdysmerkki*):** Tiếng Phần Lan cực kỳ giàu từ ghép — 2, 3 thậm chí 4 từ ghép liền thành **MỘT TỪ DUY NHẤT KHÔNG DẤU CÁCH** (*kirjakauppa* = hiệu sách, *rautatieasema* = nhà ga xe lửa, *lentokenttäbussi* = xe buýt sân bay).

            **Nguyên tắc cốt lõi:**
            • **Từ ĐỨNG CUỐI** là từ chính quyết định nghĩa gốc và **hòa âm nguyên âm của cả từ ghép** (*työpaikka* có từ cuối là *paikka* → hòa âm nguyên âm sau: *työpaikassa*!).
            • **Chỉ phần CUỐI cùng biến cách**, phần đầu giữ nguyên dạng đứng yên (*kirjakauppa → kirjakaupassa*, *suomenkielinen*, *työhuoneessa*).
            • Viết liền hay tách rời có thể **đổi nghĩa hoàn toàn**: *isoäiti* (bà nội/ngoại) ≠ *iso äiti* (người mẹ to lớn)!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Khi nào viết LIỀN 1 từ không gạch nối (90% trường hợp)",
                detailVi = "• **Danh từ + Danh từ (phần đầu ở Nominatiivi hoặc Genetiivi):** *kirja + kauppa → **kirjakauppa***; *Suomen + lippu → **Suomen lippu*** (tên riêng tách rời khi Gen., nhưng *suomenkielinen* viết liền); *työn + tekijä → **työntekijä***; *kahvi + kuppi → **kahvikuppi***; *tieto + kone → **tietokone***.\n• **Tính từ + Danh từ tạo khái niệm mới cố định:** *isoäiti* (bà), *mustikka* / *valkosipuli* (tỏi), *mustavalkoinen* (đen trắng), *pikkusisko* (em gái), *yliopisto* (đại học)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · 3 trường hợp BẮT BUỘC dùng DẤU GẠCH NỐI (-)",
                detailVi = "• **1. Hai nguyên âm GIỐNG HỆT NHAU chạm nhau ở ranh giới ghép:**\n  - *linja + auto → **linja-auto*** (a–a)\n  - *vapaa + aika → **vapaa-aika*** (a–a)\n  - *ala + aste → **ala-aste*** (a–a)\n  - *sivu + uoma → **sivu-uoma*** (u–u)\n  - *(Nếu 2 nguyên âm KHÁC nhau thì KHÔNG gạch nối: **työaika**, **pääovi**, **kotiapu**!)*\n• **2. Phần đầu là TÊN RIÊNG, CHỮ VIẾT TẮT, CHỮ CÁI ĐƠN, hoặc CHỮ SỐ:**\n  - ***YKI-testi***, ***Kela-kortti***, ***EU-maa***, ***T-paita***, ***CD-levy***, ***50-vuotias***, ***Helsinki-Vantaa***, ***Suomi-koulu***.\n• **3. Lược bỏ thành phần lặp (từ ghép chung đầu hoặc chung đuôi):**\n  - ***aamu- ja iltavuoro*** (ca sáng và ca tối — viết chung *vuoro*)\n  - ***koti- ja ulkomaa*** (trong nước và nước ngoài)\n  - ***kesä- ja talvikengät*** (giày mùa hè và mùa đông)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chia cách & Hòa âm của từ ghép",
                detailVi = "• Luôn dựa vào **TỪ CUỐI CÙNG** để chọn hòa âm và chia cách:\n  - *työpaikka* (työ + paikka) → *työpaika**ssa*** (vì *paikka* dùng -ssa!)\n  - *koulupäivä* (koulu + päivä) → *koulupäivä**nä*** (vì *päivä* dùng -nä!)\n  - *vapaa-aika* → *vapaa-aja**lla*** (k→∅ ở *aika*!)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng phân loại 4 quy tắc chính tả Từ ghép chuẩn Kotus",
                headers = listOf("Quy tắc", "Cách viết đúng", "Cách viết SAI cần tránh"),
                rows = listOf(
                    listOf("Khác nguyên âm / phụ âm", "kirjakauppa, työaika, pääovi", "kirja kauppa, työ-aika"),
                    listOf("2 nguyên âm GIỐNG nhau", "linja-auto, vapaa-aika, ala-aste", "linjaauto, vapaaaika"),
                    listOf("Viết tắt / chữ cái / số / tên riêng", "YKI-testi, T-paita, 30-vuotias, EU-maa", "YKI testi, Tpaita, 30 vuotias"),
                    listOf("Chung đuôi với 'ja / tai'", "aamu- ja iltavuoro, koti- ja ulkomaa", "aamu ja iltavuoro")
                ),
                footnoteVi = "Mẹo tách/liền với 'suomen kieli': viết TÁCH 'suomen kieli' (tiếng Phần Lan), nhưng viết LIỀN 'suomenkielinen' (bằng tiếng Phần Lan)!"
            )
        ),
        exceptionsVi = listOf(
            "Một số rất ít từ ghép tính từ + danh từ **chia cách CẢ HAI PHẦN**: *omatunto → **omantunnon*** (lương tâm), *nuoripari → **nuorenparin*** (cặp đôi mới cưới), *Uusimaa → **Uudellamaalla*** (tỉnh Uusimaa), *uudenvuodenaatto* (đêm giao thừa).",
            "Khi tách rời thành 2 từ có nghĩa khác: *musta pörssi* (chợ đen — cụm 2 từ tách) vs. *mustapippuri* (tiêu đen); *iso isä* (người bố to con) vs. *isoisä* (ông nội/ngoại)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Menen **linja-autolla** **rautatieasemalle** ja ostan kirjan **kirjakaupasta**.", "Tôi đi xe buýt ra nhà ga xe lửa và mua sách ở hiệu sách.", "a–a dùng gạch nối (linja-auto); phần đầu không đổi cách."),
            GrammarRichExample("Dễ", "Mitä teet **vapaa-ajallasi** ja mikä on **lempiruokasi**?", "Bạn làm gì vào thời gian rảnh và món ăn yêu thích của bạn là gì?", "vapaa-aika → vapaa-ajallasi (a–a gạch nối, chỉ chia phần cuối 'aika')."),
            GrammarRichExample("Trung bình", "Valmistaudun **YKI-testiin** ja tarvitsen uuden **Kela-kortin** sekä **T-paidan**.", "Tôi đang chuẩn bị cho kỳ thi YKI và tôi cần thẻ Kela mới cùng một chiếc áo thun.", "Chữ viết tắt / tên riêng / chữ cái đơn + danh từ → gạch nối!"),
            GrammarRichExample("Trung bình", "**Työpaikassani** on hyvä ilmapiiri, vaikka **työpäivät** ovat joskus pitkiä.", "Ở nơi làm việc của tôi có bầu không khí tốt dù ngày làm việc đôi khi dài.", "Hòa âm theo từ cuối: työ+paikka → -ssa; työ+päivä → -päivät."),
            GrammarRichExample("Khó", "Sairaalassa työskennellään **aamu-, ilta- ja yövuoroissa**, ja **30-vuotias** ystäväni tekee nyt **iltavuoroa**.", "Ở bệnh viện người ta làm việc theo ca sáng, tối và đêm, và người bạn 30 tuổi của tôi hiện đang làm ca tối.", "Gạch nối chung đuôi (aamu-, ilta- ja yövuoroissa) + chữ số (30-vuotias)."),
            GrammarRichExample("Khó", "Asumme **Uudellamaalla**, ja **isoäitini** kertoi tarinoita **suomen kielen** ja **suomenkielisen** kirjallisuuden historiasta.", "Chúng tôi sống ở tỉnh Uusimaa, và bà tôi kể chuyện về lịch sử tiếng Phần Lan và văn học tiếng Phần Lan.", "Ngoại lệ chia cả 2 phần (Uusimaa → Uudellamaalla); suomen kieli (tách) vs. suomenkielinen (liền).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Menen kirja kauppaan / linja autolla.", "Menen kirjakauppaan / linja-autolla.", "Lỗi tách từ ghép kiểu tiếng Anh (yhdyssanavirhe) là lỗi chính tả rất hay bị trừ điểm trong bài viết Phần Lan!"),
            GrammarMistakeItem("Työpaikässä / koulupäivassa.", "Työpaikassa / koulupäivässä.", "Hòa âm nguyên âm của từ ghép LUÔN theo TỪ CUỐI CÙNG (paikka → -ssa; päivä → -ssä)!"),
            GrammarMistakeItem("YKI testi / vapaaaika / 20 vuotias.", "YKI-testi / vapaa-aika / 20-vuotias.", "Thiếu dấu gạch nối bắt buộc khi có chữ viết tắt, 2 nguyên âm giống nhau chạm nhau, hoặc chữ số.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Từ ghép viết liền (isoäiti, kahvikuppi) vs. Cụm tính từ + danh từ (iso äiti, kuuma kahvi)",
                differenceVi = "Thử chèn chữ **todella / erittäin** (rất) vào giữa! Nếu chèn được mà vẫn có nghĩa (*todella kuuma kahvi*) → **VIẾT TÁCH** (2 từ). Nếu chèn vào nghe vô lý (*todella iso äiti* không còn là 'bà') → **VIẾT LIỀN** (từ ghép)!",
                exampleFi = "**musta** takki (áo khoác đen — tách) ≠ **mustikka** / **mustavalkoinen** (liền).",
                exampleVi = "Mẹo thử chèn 'todella' rất hiệu quả để kiểm tra chính tả khi viết YKI!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, từ ghép dài hay được rút gọn hoặc thay bằng từ ngắn (*linja-auto → bussi, rautatieasema → juna-asema / steissi, tietokone → kone, puhelinnumero → numero*), nhưng quy tắc nói liền 1 nhịp trọng âm đầu tiên vẫn y nguyên.",
        registerPairs = listOf(
            "Menen linja-autolla rautatieasemalle." to "Mä meen bussil juna-asemalle.",
            "Mitä teet vapaa-ajallasi?" to "Mitä sä teet vapaa-ajal?",
            "Minulla on uusi tietokone." to "Mul on uus kone."
        ),
        memoryTipDetailedVi = "**Mẹo '3G dấu gạch nối + Hòa âm theo ĐUÔI':** Dùng gạch nối (-) khi: (1) **G**iống nguyên âm chạm nhau (*linja-auto, vapaa-aika*); (2) **G**ắn viết tắt/số/tên riêng (*YKI-testi, T-paita, 30-vuotias*); (3) **G**ộp chung đuôi (*aamu- ja iltavuoro*). Còn lại viết LIỀN và chia cách/hòa âm theo từ CUỐI!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Ghép đúng chính tả: (linja + auto), (työ + aika), (YKI + koe), (vapaa + aika).", "linja-auto / työaika / YKI-koe / vapaa-aika", "a–a và viết tắt YKI cần gạch nối; ö–a khác nhau nên viết liền 'työaika'."),
            GrammarSelfCheckItem("2. Chia Inessiivi số ít cho: 'työpaikka' và 'koulupäivä'.", "työpaikassa / koulupäivässä", "Hòa âm và K-P-T chỉ áp dụng cho từ cuối cùng (paikka→paikassa, päivä→päivässä)."),
            GrammarSelfCheckItem("3. Viết gọn cụm 'kesäkengät ja talvikengät' dùng dấu gạch nối.", "kesä- ja talvikengät", "Dùng dấu gạch nối treo sau phần đầu 'kesä-' để dùng chung đuôi '-kengät'.")
        )
    ),

    "kongruenssi" to GrammarFormulaDetail(
        formulaId = "kongruenssi",
        meaningAndUsageVi = """
            **Kongruenssi (Sự đồng dạng ngữ pháp):** trong tiếng Phần Lan gồm hai nguyên tắc nền tảng:
            1. **Đồng dạng trong cụm danh từ (Lausekkeen kongruenssi):** mọi **tính từ, đại từ chỉ định, số đếm và phân từ** đứng trước danh từ đều phải **chia cùng CÁCH và cùng SỐ** với danh từ chính (*tässä isossa valkoisessa talossa*, *näille uusille opiskelijoille*).
            2. **Đồng dạng Chủ ngữ – Động từ (Subjektin ja predikaatin kongruenssi):** động từ chia đúng ngôi & số của chủ ngữ (*Minä luen, He lukevat*), TRỪ câu tồn tại, câu sở hữu và chủ ngữ có số lượng (*Pöydällä **on** kirjoja*, *Kaksi kissaa **nukkuu***).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia đồng loạt TẤT CẢ bổ ngữ đứng trước danh từ (trừ 1 nhóm nhỏ bất biến!)",
                detailVi = "• **Số ít:** *tämä uusi punainen auto* → Inessiivi: ***tässä uudessa punaisessa autossa***; Illatiivi: ***tähän uuteen punaiseen autoon***.\n• **Số nhiều:** *nämä uudet punaiset autot* → Inessiivi: ***näissä uusissa punaisissa autoissa***; Elatiivi: ***näistä uusista punaisista autoista***.\n• **Cả số đếm cũng đồng dạng trong các cách địa điểm!** *kahde**ssa** uude**ssa** talo**ssa*** (trong 2 ngôi nhà mới), *kolme**lle** hyvälle ystävä**lle*** (cho 3 người bạn tốt)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Ghi nhớ danh sách các từ BẤT BIẾN (KHÔNG đồng dạng!)",
                detailVi = "• Những từ này đứng trước danh từ nhưng **KHÔNG BAO GIỜ chia cách hay số**:\n  - **eri** (khác nhau): *Asun **eri** kaupungeissa* (KHÔNG nói *erissä*!).\n  - **koko** (toàn bộ): ***koko** päivän*, ***koko** Suomessa*.\n  - **viime** (trước) & **ensi** (tới): ***viime** viikolla*, ***ensi** vuonna*.\n  - **joka** (mỗi): ***joka** päivä*, ***joka** aamuna*.\n  - **pikku** (bé nhỏ): ***pikku** lapselle*.\n  - **aika / melko / tosi / liian** (trạng từ mức độ): ***melko** isossa talossa*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đồng dạng Chủ ngữ – Động từ trong 3 trường hợp đặc biệt",
                detailVi = "• **Chủ ngữ có số đếm ≥ 2** (*Kaksi miestä*, *Viisi lasta*): động từ để **NGÔI 3 SỐ ÍT** (*Kaksi lasta **leikkii** pihalla* — trừ khi xác định hoàn toàn toàn bộ nhóm: *Ne kaksi lasta **leikkivät** pihalla*).\n• **Câu tồn tại & Câu sở hữu:** động từ luôn **số ít** (*Pöydällä **on** omenoita*; *Minulla **on** uudet kengät*).\n• **Bổ ngữ danh từ/tính từ sau *olla*:** với chủ ngữ số nhiều, tính từ chia **Partitiivi số nhiều** (*Nämä omenat ovat **hyviä***) hoặc **Nominatiivi số nhiều** nếu mang tính xác định/cặp đôi (*Kengät ovat **uudet***, *Silmät ovat **siniset***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng mẫu đồng dạng cụm danh từ (số ít & số nhiều)",
                headers = listOf("Cách", "Số ít (tämä + uusi + talo)", "Số nhiều (nämä + uudet + talot)"),
                rows = listOf(
                    listOf("Nominatiivi", "tämä uusi talo", "nämä uudet talot"),
                    listOf("Genetiivi", "tämän uuden talon", "näiden uusien talojen"),
                    listOf("Partitiivi", "tätä uutta taloa", "näitä uusia taloja"),
                    listOf("Inessiivi (-ssa)", "tässä uudessa talossa", "näissä uusissa taloissa"),
                    listOf("Elatiivi (-sta)", "tästä uudesta talosta", "näistä uusista taloista"),
                    listOf("Illatiivi (mihin)", "tähän uuteen taloon", "näihin uusiin taloihin"),
                    listOf("Allatiivi (-lle)", "tälle uudelle talolle", "näille uusille taloille")
                ),
                footnoteVi = "Ngoại lệ đồng dạng ở hậu tố sở hữu: tính từ KHÔNG mang hậu tố sở hữu (uudessa talossani, KHÔNG viết uudessani talossani!)."
            )
        ),
        exceptionsVi = listOf(
            "**Tính từ đứng trước danh từ mang hậu tố sở hữu** đồng dạng về cách & số, nhưng **KHÔNG nhận hậu tố sở hữu**: *pienessä huoneessa**ni*** (đúng) ≠ *pienessäni huoneessani* (sai!).",
            "**Từ chỉ định từ viết tắt hoặc tên riêng đứng trước danh từ** (*Helsingin yliopistossa* — *Helsingin* là Genetiivi sở hữu, không đồng dạng với *-ssa*; khác với tính từ *suomalaisessa yliopistossa*!).",
            "**Komitatiivi** (#24): tính từ chia *-ine-* nhưng KHÔNG mang hậu tố sở hữu (*pienine lapsineen*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Asun **tässä pienessä valkoisessa talossa**.", "Tôi sống trong ngôi nhà nhỏ màu trắng này.", "Cả 4 từ đều chia Inessiivi số ít."),
            GrammarRichExample("Dễ", "Kävin **viime viikolla** **eri kaupoissa** ja ostin **koko perheelle** ruokaa.", "Tuần trước tôi đi nhiều cửa hàng khác nhau và mua đồ ăn cho cả gia đình.", "viime, eri, koko là các từ BẤT BIẾN (không chia cách)!"),
            GrammarRichExample("Trung bình", "Tutustuin **kahteen mukavaan opiskelijaan** **uudella kurssilla**.", "Tôi đã làm quen với hai sinh viên dễ mến ở khóa học mới.", "Số đếm 'kaksi' cũng đồng dạng Illatiivi: kahteen mukavaan opiskelijaan!"),
            GrammarRichExample("Trung bình", "**Kolme opiskelijaa** **odottaa** käytävässä, mutta **kaikki muut opiskelijat** **ovat** jo luokassa.", "Ba sinh viên đang đợi ở hành lang, nhưng tất cả các sinh viên khác đã vào lớp rồi.", "Chủ ngữ số đếm → động từ số ít (odottaa); số nhiều xác định → ovat."),
            GrammarRichExample("Khó", "Olemme ylpeitä **näistä ahkerista ja lahjakkaista nuorista**.", "Chúng tôi tự hào về những bạn trẻ chăm chỉ và tài năng này.", "Đồng dạng toàn bộ cụm ở Elatiivi số nhiều."),
            GrammarRichExample("Khó", "**Ensi kesänä** matkustamme **kolmeen suomalaiseen kansallispuistoon** **uusien ystäviemme** kanssa.", "Mùa hè tới chúng tôi sẽ du lịch tới ba công viên quốc gia Phần Lan cùng những người bạn mới.", "ensi bất biến; số đếm kolmeen đồng dạng Illatiivi; uusien không mang hậu tố sở hữu.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Asun iso talossa / Ostin uusi auton.", "Asun isossa talossa / Ostin uuden auton.", "Quên chia tính từ đồng dạng với danh từ là lỗi A1–A2 phổ biến nhất!"),
            GrammarMistakeItem("Asun erissä kaupungeissa / kokossa Suomessa.", "Asun eri kaupungeissa / koko Suomessa.", "'eri', 'koko', 'viime', 'ensi', 'joka' là từ BẤT BIẾN — không bao giờ gắn đuôi cách!"),
            GrammarMistakeItem("Kolme koiraa juoksevat puistossa.", "Kolme koiraa juoksee puistossa.", "Khi chủ ngữ là [số đếm ≥ 2 + Partitiivi], động từ chia ở NGÔI 3 SỐ ÍT (juoksee)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Kaksi kissaa nukkuu (số ít) vs. Ne kaksi kissaa nukkuvat (số nhiều)",
                differenceVi = "Khi cụm số đếm là nhóm không xác định trước ('có 2 con mèo đang ngủ') → động từ **số ít** (*nukkuu*). Khi đã xác định rõ cả 2 con mèo đó (*Ne kaksi kissaa* / *Molemmat kissat*) → động từ **số nhiều** (*nukkuvat*)!",
                exampleFi = "Viisi opiskelijaa **tuli** ajoissa. ≠ Ne viisi opiskelijaa **tulivat** ajoissa.",
                exampleVi = "Chi tiết rất tinh tế giúp đọc hiểu và viết chuẩn B2."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đồng dạng giữa tính từ & danh từ vẫn giữ nguyên (*uudes talos, kivois paikois*), NHƯNG đồng dạng giữa **chủ ngữ số nhiều (ngôi 3 *ne*) và động từ** bị bỏ — dùng luôn động từ ngôi 3 SỐ ÍT (**ne tulee, lapset leikkii, kengät on uudet**)!",
        registerPairs = listOf(
            "Lapset leikkivät ulkona." to "Lapset leikkii ulkon.",
            "Nämä kirjat ovat hyviä." to "Nää kirjat on hyvii.",
            "Asun uudessa, isossa talossa." to "Mä asun uudes isos talos."
        ),
        memoryTipDetailedVi = "**Mẹo 'Đồng phục cả đội — trừ 5 anh bất biến':** Tính từ, đại từ, số đếm phải mặc CÙNG đuôi cách với danh từ (*kahdessa uudessa talossa*). Chỉ nhớ 5 từ KHÔNG bao giờ đổi áo: **eri · koko · viime · ensi · joka**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia toàn cụm sang Inessiivi số ít: 'koko + tämä + pieni + kaupunki'.", "koko tässä pienessä kaupungissa", "koko bất biến; 3 từ còn lại chia Inessiivi: tässä pienessä kaupungissa."),
            GrammarSelfCheckItem("2. Chia toàn cụm sang Allatiivi số ít: 'kaksi + uusi + opiskelija'.", "kahdelle uudelle opiskelijalle", "Số đếm 'kaksi' cũng đồng dạng Allatiivi (kahdelle) + danh từ SỐ ÍT!"),
            GrammarSelfCheckItem("3. Chọn động từ đúng (kirjakieli): 'Neljä opiskelijaa ____ (opiskella) kirjastossa.'", "opiskelee", "Chủ ngữ [số đếm + Partitiivi] → động từ ngôi 3 số ít 'opiskelee'.")
        )
    ),

    "partikkeliverbi" to GrammarFormulaDetail(
        formulaId = "partikkeliverbi",
        meaningAndUsageVi = """
            **Cụm động từ tiểu từ (*Partikkeliverbi*):** là sự kết hợp giữa một **động từ thông dụng** (*laittaa, panna, ottaa, mennä, tulla, jäädä, pitää, päästä, käydä, antaa*) với một **tiểu từ/trạng từ cố định** (*päälle, pois, kiinni, auki, rikki, mukaan, läpi, eroon, periksi, toimeen*) tạo ra một **nghĩa hoàn toàn mới** (tương tự *Phrasal Verbs* trong tiếng Anh như *turn on, give up, get along*!).

            **Tại sao cực kỳ quan trọng:**
            • Người Phần Lan dùng cụm động từ tiểu từ hàng ngày nhiều hơn hẳn các động từ đơn trang trọng (ví dụ nói ***laittaa valot päälle*** thay vì *sytyttää valot*, ***ottaa selvää*** thay vì *selvittää*, ***antaa periksi*** thay vì *luovuttaa*).
            • Hiểu đúng tiểu từ giúp bạn hiểu tự nhiên cả tin tức Yle lẫn hội thoại đời thường!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chỉ chia ĐỘNG TỪ, giữ nguyên TIỂU TỪ (một số tiểu từ có bộ 3 hướng!)",
                detailVi = "• Động từ chia đầy đủ theo ngôi, thì, phủ định; tiểu từ đứng sau (thường sau tân ngữ) và **không chia ngôi**:\n  - *Laitan valot **päälle**.* / *En laittanut valoja **päälle**.* / *Laita valot **päälle**!*\n• Một vài tiểu từ chỉ vị trí có cặp **động (mihin) vs. tĩnh (missä)**:\n  - *Laitan takin **päälle**.* (Mặc áo vào) ↔ *Minulla on takki **päällä**.* (Đang mặc áo trên người) ↔ *Otan takin **pois päältä**.* (Cởi áo ra).\n  - *Otan sinut **mukaan**.* (Đem/dẫn theo) ↔ *Passi on **mukana**.* (Có mang theo bên mình)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chú ý Rektio đi kèm cụm động từ tiểu từ",
                detailVi = "• **pitää kiinni + Elatiivi (-sta):** bám chặt / giữ đúng (*Pidän kiinni **lupauksestani***).\n• **päästä eroon + Elatiivi (-sta):** thoát khỏi (*Haluan päästä eroon **stressistä***).\n• **ottaa selvää + Elatiivi (-sta):** tìm hiểu kỹ về (*Otan selvää **asiasta***).\n• **tulla toimeen + Genetiivi + kanssa:** hòa thuận với ai (*Tulen hyvin toimeen **naapureiden kanssa***) / xoay xở sống được bằng gì (*Tulen toimeen **palkallani***).\n• **mennä naimisiin + Genetiivi + kanssa:** kết hôn với ai (*Hän meni naimisiin **Mikan kanssa***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 12 cụm động từ tiểu từ (Partikkeliverbi) thông dụng nhất A2–B2",
                headers = listOf("Cụm động từ", "Nghĩa tiếng Việt", "Ví dụ thực tế"),
                rows = listOf(
                    listOf("laittaa päälle / pois", "bật / tắt; mặc vào / cởi ra", "Laita valo päälle / pois!"),
                    listOf("laittaa kiinni / auki", "đóng lại / mở ra", "Laitoin oven kiinni."),
                    listOf("mennä rikki", "bị hỏng, vỡ", "Puhelimeni meni rikki."),
                    listOf("mennä naimisiin", "kết hôn", "He menivät naimisiin kesällä."),
                    listOf("ottaa mukaan", "mang theo", "Ota sateenvarjo mukaan!"),
                    listOf("ottaa selvää (-sta)", "tìm hiểu rõ về", "Otan selvää aikataulusta."),
                    listOf("tulla toimeen (kanssa)", "hòa hợp / xoay xở sống đủ", "Tulen hyvin toimeen hänen kanssaan."),
                    listOf("päästä eroon (-sta)", "thoát khỏi, bỏ được", "Haluan päästä eroon huonosta tavasta."),
                    listOf("pitää kiinni (-sta)", "bám chặt / giữ vững (lời hứa)", "Pidä kiinni kaiteesta!"),
                    listOf("käydä läpi", "xem xét kỹ, duyệt qua", "Käymme läpi kaikki virheet."),
                    listOf("antaa periksi", "bỏ cuộc, nhượng bộ", "Älä anna periksi!"),
                    listOf("jäädä jälkeen (-sta)", "bị tụt lại phía sau", "En halua jäädä jälkeen kurssista.")
                ),
                footnoteVi = "Cụm rất hay dùng thêm: 'tehdä mieli + inf./Part.' = thèm làm gì/ăn gì (Minun tekee mieli kahvia / mennä uimaan)."
            )
        ),
        exceptionsVi = listOf(
            "Nhiều cụm động từ tiểu từ có thể được thay bằng **1 động từ đơn** trong văn viết trang trọng: *laittaa päälle ≈ sytyttää / käynnistää*; *laittaa kiinni ≈ sulkea*; *ottaa selvää ≈ selvittää*; *antaa periksi ≈ luovuttaa*; *mennä rikki ≈ hajota / rikkoutua*.",
            "**Tân ngữ toàn phần vs. Partitiivi:** Tiểu từ mang nghĩa kết thúc rõ rệt (*kiinni, rikki, päälle, pois, läpi*) thường kéo theo **Totaaliobjekti** khi khẳng định (*Laitoin **oven** kiinni*, *Kävin **tekstin** läpi*), và chuyển sang Partitiivi khi phủ định (*En laittanut **ovea** kiinni*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Laita** takki **päälle** ja **ota** avaimet **mukaan**!", "Mặc áo khoác vào và mang theo chìa khóa nhé!", "laittaa päälle; ottaa mukaan."),
            GrammarRichExample("Dễ", "Voi ei, tietokoneeni **meni rikki** juuri ennen koetta!", "Ôi không, máy tính của tôi bị hỏng ngay trước kỳ thi!", "mennä rikki = bị hỏng."),
            GrammarRichExample("Trung bình", "**Otan selvää** asiasta ja **käymme** suunnitelman **läpi** huomenna.", "Tôi sẽ tìm hiểu rõ về chuyện đó và ngày mai chúng ta sẽ rà soát lại kế hoạch.", "ottaa selvää + -sta; käydä läpi + tân ngữ."),
            GrammarRichExample("Trung bình", "**Tulen** todella hyvin **toimeen** uusien työkavereideni kanssa.", "Tôi rất hòa hợp với các đồng nghiệp mới của mình.", "tulla toimeen + Gen. + kanssa."),
            GrammarRichExample("Khó", "Vaikka suomen opiskelu tuntuu joskus vaikealta, älä **anna periksi** — **pidä kiinni** tavoitteestasi!", "Dù việc học tiếng Phần Lan đôi khi có vẻ khó khăn, đừng bỏ cuộc — hãy giữ vững mục tiêu của bạn!", "antaa periksi; pitää kiinni + -sta."),
            GrammarRichExample("Khó", "Hän halusi **päästä eroon** huonoista tavoistaan, joten hän **jätti** tupakoinnin **pois** ja **pääsi** elämässään **eteenpäin**.", "Anh ấy muốn thoát khỏi những thói quen xấu nên đã bỏ thuốc lá và tiến lên phía trước trong cuộc sống.", "päästä eroon + -sta; jättää pois; päästä eteenpäin.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minulla on takki päälle. / Ota passi mukana.", "Minulla on takki päällä. / Ota passi mukaan.", "Phân biệt trạng thái tĩnh (päällä, mukana) và hành động hướng tới (päälle, mukaan)!"),
            GrammarMistakeItem("Otan selvää asiaa / Pääsen eroon stressiä.", "Otan selvää asiasta / Pääsen eroon stressistä.", "Cả 'ottaa selvää' lẫn 'päästä eroon' đều đòi Elatiivi (-sta/-stä)!"),
            GrammarMistakeItem("Hän meni naimisiin hänet.", "Hän meni naimisiin hänen kanssaan.", "'mennä naimisiin' đi với 'Genetiivi + kanssa' (kết hôn VỚI ai).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "laittaa päälle / pois vs. panna päälle / pois",
                differenceVi = "*laittaa* và *panna* gần như đồng nghĩa ('đặt/bật/mặc'), nhưng *laittaa* an toàn và phổ biến rộng rãi hơn trong mọi ngữ cảnh (*laita valot päälle, laita ovi kiinni*); *panna* đôi khi mang sắc thái đời thường/cổ điển hơn (*pane ovi kiinni*).",
                exampleFi = "**Laita** valot päälle! = **Pane** valot päälle!",
                exampleVi = "Nên ưu tiên dùng 'laittaa' khi bạn chưa chắc sắc thái khẩu ngữ của 'panna'."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cụm động từ tiểu từ CỰC KỲ phổ biến và tiểu từ hay rút gọn: **kiinni → kii** (*Laita ovi kii!*), **pois → pois / veke**, **päälle → päälle**, **eteenpäin → eteenpäin**.",
        registerPairs = listOf(
            "Sulje ovi ja sammuta valot!" to "Laita ovi kii ja valot pois!",
            "Selvitän tämän asian huomenna." to "Mä otan täst selvää huomenna.",
            "En aio luovuttaa." to "Mä en anna periks."
        ),
        memoryTipDetailedVi = "**Mẹo 'Học theo cặp đối lập':** **päälle ↔ pois** (bật/mặc ↔ tắt/cởi), **kiinni ↔ auki** (đóng ↔ mở), **mukaan ↔ mukana** (mang đi ↔ có mang theo), **päästä eroon (-sta)** (thoát khỏi) ↔ **pitää kiinni (-sta)** (bám giữ)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền tiểu từ đúng: 'Laita ovi ____ (đóng lại) ja ota sateenvarjo ____ (mang theo)!'", "kiinni / mukaan", "laittaa kiinni (đóng); ottaa mukaan (hành động mang theo → mihin)."),
            GrammarSelfCheckItem("2. Điền đúng dạng danh từ: 'Haluan ottaa selvää ____ (tämä kurssi) ja päästä eroon ____ (jännitys).'", "tästä kurssista / jännityksestä", "Cả hai cụm đều đòi Elatiivi (-sta/-stä)."),
            GrammarSelfCheckItem("3. Dịch tự nhiên: 'Đừng bỏ cuộc! Tôi hòa hợp rất tốt với sếp mới.'", "Älä anna periksi! Tulen todella hyvin toimeen uuden pomoni kanssa.", "antaa periksi; tulla toimeen + Gen. + kanssa.")
        )
    ),

    "postpositiot_genetiivi" to GrammarFormulaDetail(
        formulaId = "postpositiot_genetiivi",
        meaningAndUsageVi = """
            **Hậu giới từ đi với Genetiivi (*Postpositiot*):** Khác tiếng Việt và tiếng Anh đặt giới từ phía TRƯỚC (*trước nhà, dưới bàn, sau giờ làm*), tiếng Phần Lan đặt **hậu giới từ ở PHÍA SAU danh từ**, còn danh từ đứng trước chia ở **Genetiivi (-n / -den)**!

            **3 nhóm hậu giới từ quan trọng nhất:**
            1. **Không gian (có đủ bộ 3 hướng *Missä / Mihin / Mistä*):** *edessä / eteen / edestä* (phía trước), *takana / taakse / takaa* (phía sau), *alla / alle / alta* (ở dưới), *päällä / päälle / päältä* (ở trên), *vieressä / viereen / vierestä* (bên cạnh), *sisällä / sisään / sisältä* (bên trong), *välissä / väliin / välistä* (ở giữa 2 vật).
            2. **Thời gian:** *jälkeen* (sau khi), *aikana* (trong suốt), *päästä / kuluttua* (sau bao lâu nữa), *ennen* (là tiền giới từ! không đặt sau).
            3. **Quan hệ, nguyên nhân, quan điểm:** *kanssa* (cùng với), *takia / vuoksi* (vì lý do), *mukaan* (theo như), *puolesta* (thay mặt / vì), *mielestä* (theo ý kiến của), *kautta* (qua / thông qua), *varten* (dành cho).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia danh từ đứng trước sang Genetiivi (số ít hoặc số nhiều)",
                detailVi = "• Số ít: *talo → **talon** edessä*, *pöytä → **pöydän** alla*, *kauppa → **kaupan** takana*, *työ → **työn** jälkeen*, *sade → **sateen** takia*.\n• Số nhiều: *talot → **talojen** välissä*, *ystävät → **ystävien** kanssa*, *kaksi tuntia → **kahden tunnin** kuluttua*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chọn đúng hướng (Missä / Mihin / Mistä) cho hậu giới từ không gian",
                detailVi = "• **Đứng yên (*Missä?*):** *Kissa nukkuu pöydän **alla*** (ở dưới bàn).\n• **Đi tới (*Mihin?*):** *Kissa juoksi pöydän **alle*** (chui vào dưới bàn).\n• **Đi ra (*Mistä?*):** *Kissa tuli pois pöydän **alta*** (chui ra từ dưới bàn)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dùng với ĐẠI TỪ NHÂN XƯNG → BẮT BUỘC gắn hậu tố sở hữu (trong kirjakieli!)",
                detailVi = "• *minun kanssa**ni*** (với tôi), *sinun edessä**si*** (trước mặt bạn), *hänen takana**an*** (sau lưng anh ấy), *meidän luona**mme*** (ở nhà chúng tôi), *teidän puolesta**nne*** (thay mặt các bạn), *heidän mielestä**än*** (theo ý họ).\n• Ngôi 1 & 2 có thể bỏ đại từ đứng trước: *Tule **kanssani**!*, ***Mielestäni** se on hyvä.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng bộ 3 hướng (Ở đâu / Tới đâu / Từ đâu) của hậu giới từ không gian",
                headers = listOf("Nghĩa", "Ở đâu (Missä)", "Tới đâu (Mihin)", "Từ đâu (Mistä)"),
                rows = listOf(
                    listOf("Phía trước", "edessä", "eteen", "edestä"),
                    listOf("Phía sau", "takana", "taakse", "takaa"),
                    listOf("Ở dưới", "alla", "alle", "alta"),
                    listOf("Ở trên (chạm)", "päällä", "päälle", "päältä"),
                    listOf("Ở phía trên (lơ lửng)", "yläpuolella", "yläpuolelle", "yläpuolelta"),
                    listOf("Bên cạnh", "vieressä", "viereen", "vierestä"),
                    listOf("Ở giữa (2 vật)", "välissä", "väliin", "välistä"),
                    listOf("Ở chỗ / nhà ai", "luona", "luokse / luo", "luota")
                ),
                footnoteVi = "Hậu giới từ chỉ thời gian & lý do (không chia 3 hướng): jälkeen (sau), aikana (trong lúc), kuluttua/päästä (sau ... nữa), takia/vuoksi (vì), kanssa (cùng với)."
            )
        ),
        exceptionsVi = listOf(
            "**päästä / kuluttua** (dùng cho **tương lai**: *Tulen **tunnin kuluttua / päästä*** = 1 tiếng nữa tôi sẽ tới) ≠ **sitten** (dùng cho **quá khứ** và đi với **Partitiivi / Nominatiivi**, KHÔNG phải Genetiivi!: *Tulin **tunti sitten*** / *kaksi vuotta **sitten*** = 1 tiếng / 2 năm trước!).",
            "**luona / luokse / luota** dùng riêng cho **CON NGƯỜI** ('ở nhà/chỗ ai'): *Olin **äidin luona*** (Tôi đã ở nhà mẹ), *Menen **ystävän luokse*** (Tôi đi tới nhà bạn), *Tulen **lääkärin luota*** (Tôi từ chỗ bác sĩ về)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tapaamme **kaupan edessä** ja menemme **ystävän kanssa** kahville.", "Chúng ta gặp nhau trước cửa hàng và đi cà phê cùng bạn.", "kauppa → kaupan; ystävä → ystävän + hậu giới từ."),
            GrammarRichExample("Dễ", "Kissa juoksi **pöydän alle**, mutta nyt se nukkuu **sohvan vieressä**.", "Con mèo chạy chui xuống dưới bàn, nhưng giờ nó ngủ bên cạnh ghế sofa.", "Hướng động (alle) vs. tĩnh (vieressä)."),
            GrammarRichExample("Trung bình", "**Työn jälkeen** menen **äidin luokse** ja palaan kotiin **kahden tunnin kuluttua**.", "Sau giờ làm tôi qua nhà mẹ và sẽ về nhà sau 2 tiếng nữa.", "työn jälkeen; äidin luokse (người); kahden tunnin kuluttua (tương lai)."),
            GrammarRichExample("Trung bình", "Jäimme kotiin **huonon sään takia**, ja **minun mielestäni** se oli hyvä päätös.", "Chúng tôi ở nhà vì thời tiết xấu, và theo ý kiến của tôi đó là quyết định đúng.", "huonon sään takia; mielestäni (hậu tố sở hữu)."),
            GrammarRichExample("Khó", "Bussi lähti aivan **nenäni edestä**, joten jouduin odottamaan **puolen tunnin ajan** pysäkillä.", "Xe buýt chạy ngay trước mũi tôi nên tôi đành phải đợi suốt nửa tiếng ở trạm.", "edestä (đi rời khỏi phía trước); puolen tunnin ajan."),
            GrammarRichExample("Khó", "**Sääennusteen mukaan** huomenna sataa, joten ota takki mukaasi **oman terveytesi vuoksi**.", "Theo dự báo thời tiết ngày mai sẽ mưa, nên hãy mang áo khoác theo vì sức khỏe của chính bạn.", "mukaan (theo như); vuoksi (vì — trang trọng hơn takia).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tapaamme edessä kaupan / kanssa ystävän.", "Tapaamme kaupan edessä / ystävän kanssa.", "Hậu giới từ PHẢI đứng SAU danh từ ở Genetiivi (không đặt trước như tiếng Việt/Anh)!"),
            GrammarMistakeItem("Tulen yhden tunnin sitten / Menin kaksi vuotta päästä.", "Tulen tunnin kuluttua (tương lai) / Menin kaksi vuotta sitten (quá khứ).", "kuluttua/päästä = sau bao lâu nữa (Genetiivi); sitten = cách đây bao lâu (Nom./Part.)."),
            GrammarMistakeItem("Menen ystävän luona.", "Menen ystävän luokse / luo.", "Động từ chuyển động 'mennä' đòi hướng Mihin → luokse / luo (luona là đang ở yên đó!).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "pöydällä (Adessiivi) vs. pöydän päällä (Hậu giới từ)",
                differenceVi = "*Kirja on **pöydällä*** là cách nói tự nhiên, mặc định. *Kirja on **pöydän päällä*** nhấn mạnh vị trí hình học 'nằm chồng lên trên mặt của cái bàn' (đặc biệt hữu ích khi nói 'trên nóc tủ / trên mặt hộp': *kaapin päällä*).",
                exampleFi = "Kissa istuu **katon päällä** / **katolla**.",
                exampleVi = "Với đồ vật bình thường trên bàn, ưu tiên 'pöydällä'; nhấn mạnh vị trí tương đối thì dùng 'päällä'."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **kanssa** rút gọn siêu phổ biến thành **kaa** (*mun kaa, sen kaa, kaverin kaa*), đại từ bỏ hậu tố sở hữu (*mun mielestä, sun takii, meidän luona*), và *takia → takii*.",
        registerPairs = listOf(
            "Tuletko minun kanssani?" to "Tuuks sä mun kaa?",
            "Minun mielestäni se on totta." to "Mun mielest se on totta.",
            "Sateen takia jäimme kotiin." to "Sateen takii me jäätiin kotiin."
        ),
        memoryTipDetailedVi = "**Mẹo 'Ngược chiều tiếng Việt: Danh từ (-n) trước, Vị trí sau!':** Tiếng Việt nói *trước nhà* → Tiếng Phần lật ngược thành *nhà-của trước* (**talon edessä**). Và nhớ cặp thời gian: **tunnin päästä** (1 tiếng NỮA) ↔ **tunti sitten** (1 tiếng TRƯỚC)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Dịch sang tiếng Phần Lan: 'Con chó chạy ra từ phía sau ngôi nhà.'", "Koira juoksi talon takaa.", "talo → talon (Gen.); hướng đi ra từ phía sau → takaa."),
            GrammarSelfCheckItem("2. Dịch chuẩn kirjakieli: 'Vì trời mưa (sade), tôi ở nhà bạn (ystävä) suốt cả buổi tối (koko ilta).'", "Sateen takia olin ystävän luona koko illan ajan.", "sade → sateen + takia; ystävän luona (ở chỗ người); koko illan ajan."),
            GrammarSelfCheckItem("3. Gắn hậu tố sở hữu đúng cho ngôi 'me' và 'hän' với 'kanssa': '(me) ____ / (hän) ____'.", "(meidän) kanssamme / hänen kanssaan", "kanssa + -mme (me); kanssa + -an (hän, kéo dài a + n).")
        )
    ),

    "prepositiot_partitiivi" to GrammarFormulaDetail(
        formulaId = "prepositiot_partitiivi",
        meaningAndUsageVi = """
            **Tiền giới từ đi với Partitiivi (*Prepositiot*):** Ngược với hậu giới từ (đặt sau + Genetiivi), tiếng Phần Lan có một nhóm **tiền giới từ đứng TRƯỚC danh từ**, và danh từ đi sau phải chia ở **Partitiivi (-a/-ä/-ta/-tä/-tta/-ttä)**!

            **Nhóm tiền giới từ Partitiivi thiết yếu nhất:**
            • **Thời gian & thiếu vắng:** ***ennen*** (trước), ***ilman*** (không có), ***vailla*** (thiếu / kém [giờ]).
            • **Không gian & chuyển động:** ***keskellä / keskelle / keskeltä*** (ở giữa), ***lähellä / lähelle / läheltä*** (gần), ***ympäri*** (khắp / vòng quanh), ***pitkin*** (dọc theo), ***kohti*** (hướng về phía), ***päin*** (về phía / đâm vào), ***vasten*** (tựa vào / áp sát).
            • **Loại trừ:** ***paitsi*** (ngoại trừ).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Đặt tiền giới từ ở TRƯỚC, chia danh từ sau sang Partitiivi (số ít hoặc số nhiều)",
                detailVi = "• ***ennen** kokousta* (trước cuộc họp), ***ennen** joulua* (trước Giáng sinh).\n• ***ilman** sokeria* (không đường), ***ilman** sinua* (không có bạn), ***ilman** ongelmia* (không có vấn đề gì).\n• ***keskellä** kaupunkia* (giữa thành phố), ***lähellä** asemaa* (gần nhà ga).\n• ***ympäri** maailmaa* (khắp thế giới), ***pitkin** katua* (dọc theo con phố), ***kohti** rantaa* (hướng về bãi biển)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Lưu ý 3 hướng cho 'keskellä' và 'lähellä'",
                detailVi = "• **Ở yên (*Missä?*):** *Asun **lähellä** keskustaa.* / *Seison **keskellä** toria.*\n• **Đi tới (*Mihin?*):** *Muutan **lähelle** keskustaa.* / *Kävelen **keskelle** toria.*\n• **Đi ra (*Mistä?*):** *Tulen **läheltä** keskustaa.* / *Lähden **keskeltä** toria.*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Nhận biết các từ 'hai mặt' (vừa làm tiền giới từ + Part., vừa làm hậu giới từ + Gen.!)",
                detailVi = "• **lähellä, keskellä, ympäri, pitkin, vastapäätä, paitsi** có thể đứng trước + Partitiivi HOẶC đứng sau + Genetiivi (trừ *ennen* và *ilman* CHỈ đứng trước!):\n  - ***lähellä** asemaa* = *aseman **lähellä*** (gần nhà ga)\n  - ***keskellä** yötä* = *yön **keskellä*** (giữa đêm)\n  - ***pitkin** rantaa* = *rantaa **pitkin*** (chú ý *pitkin* & *kohti* kể cả đứng sau vẫn dùng Partitiivi!)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tổng hợp các Tiền giới từ Partitiivi thông dụng nhất",
                headers = listOf("Tiền giới từ", "Nghĩa tiếng Việt", "Ví dụ (+ Partitiivi)"),
                rows = listOf(
                    listOf("ennen", "trước (thời gian)", "ennen kokousta, ennen ruokaa"),
                    listOf("ilman", "không có", "ilman sokeria, ilman sinua"),
                    listOf("keskellä / -lle / -ltä", "ở giữa / vào giữa / từ giữa", "keskellä kaupunkia, keskellä yötä"),
                    listOf("lähellä / -lle / -ltä", "gần / lại gần / từ gần", "lähellä asemaa, lähelle kotia"),
                    listOf("ympäri", "khắp, vòng quanh", "ympäri Suomea, ympäri maailmaa"),
                    listOf("pitkin", "dọc theo", "pitkin katua, pitkin rantaa"),
                    listOf("kohti", "hướng về phía", "kohti asemaa, kohti tulevaisuutta"),
                    listOf("vasten", "tựa vào, chống lại", "vasten seinää, vasten tahtoaan"),
                    listOf("vailla", "thiếu / kém (giờ)", "kello on kymmentä vailla viisi"),
                    listOf("paitsi", "ngoại trừ", "kaikki paitsi minua / minä")
                ),
                footnoteVi = "Cảnh báo ngoại lệ: 'huolimatta' (bất chấp) là giới từ đi với ELATIIVI (-sta/-stä), KHÔNG phải Partitiivi (sateesta huolimatta / huolimatta sateesta)!"
            )
        ),
        exceptionsVi = listOf(
            "**ennen** và **ilman** KHÔNG BAO GIỜ đứng sau danh từ (luôn là tiền giới từ + Partitiivi: *ennen työtä, ilman rahaa* — cấm viết *työn ennen* hay *rahan ilman*!).",
            "**paitsi** (ngoại trừ): trong câu *Kaikki tulivat paitsi Mikko*, khi đứng đối chiếu chủ ngữ nó có thể giữ cùng cách với chủ ngữ (*paitsi minä / paitsi Mikko*), còn với nghĩa 'ngoài... ra còn...' (*Paitsi suomea, hän puhuu myös ruotsia*) nó đi với cách phù hợp động từ.",
            "**huolimatta** (bất chấp) đòi **Elatiivi (-sta/-stä)**: *Kylmästä säästä **huolimatta** lähdimme matkalle*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Juon kahvia **ilman maitoa** ja **ilman sokeria**.", "Tôi uống cà phê không sữa và không đường.", "ilman + Partitiivi (maitoa, sokeria)."),
            GrammarRichExample("Dễ", "Pesen kädet **ennen ruokaa** ja asun **lähellä asemaa**.", "Tôi rửa tay trước bữa ăn và tôi sống gần nhà ga.", "ennen + ruokaa; lähellä + asemaa."),
            GrammarRichExample("Trung bình", "Kävelimme **pitkin rantaa** ja katsoimme **kohti merta**.", "Chúng tôi đi dạo dọc theo bờ biển và nhìn hướng ra biển.", "pitkin + rantaa; kohti + merta (meri → merta!)."),
            GrammarRichExample("Trung bình", "Kello on varttia **vailla** kahdeksan, ja puhelin soi **keskellä yötä**.", "Bây giờ là 8 giờ kém 15, và điện thoại reo lúc giữa đêm.", "vailla (kém giờ); keskellä + yötä."),
            GrammarRichExample("Khó", "Hän matkusti **ympäri maailmaa** **ilman** suurta matkalaukkua ja muutti lopulta **lähelle** perhettään.", "Anh ấy đã đi du lịch khắp thế giới mà không mang vali lớn và cuối cùng chuyển tới gần gia đình mình.", "ympäri + maailmaa; ilman + Part.; muuttaa đòi hướng động 'lähelle' + perhettään."),
            GrammarRichExample("Khó", "Laitoin pyörän nojaamaan **vasten seinää**, ja huonosta säästä **huolimatta** kaikki saapuivat ajoissa **ennen tilaisuuden alkua**.", "Tôi dựng xe đạp tựa vào tường, và bất chấp thời tiết xấu, mọi người đều đến đúng giờ trước khi buổi lễ bắt đầu.", "vasten + seinää; huolimatta + Elatiivi (säästä!); ennen + alkua.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Juon teetä ilman sokerin / Ennen kokouksen.", "Juon teetä ilman sokeria / Ennen kokousta.", "Tiền giới từ 'ilman' và 'ennen' BẮT BUỘC đi với Partitiivi, KHÔNG dùng Genetiivi!"),
            GrammarMistakeItem("Muutan lähellä Helsinkiä.", "Muutan lähelle Helsinkiä.", "Động từ chuyển động 'muuttaa' (chuyển tới) cần dạng hướng động 'lähelle', không dùng tĩnh 'lähellä'!"),
            GrammarMistakeItem("Huolimatta sadetta menimme ulos.", "Sateesta huolimatta / Huolimatta sateesta menimme ulos.", "'huolimatta' đòi Elatiivi (-sta/-stä), không dùng Partitiivi!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "ennen + Partitiivi (trước) vs. Genetiivi + jälkeen (sau)",
                differenceVi = "Hai từ trái nghĩa nhau nhưng vị trí và cách lại NGƯỢC HẲN NHAU! **ennen** đứng TRƯỚC + **Partitiivi** (*ennen kurssia*); **jälkeen** đứng SAU + **Genetiivi** (*kurssin jälkeen*)!",
                exampleFi = "**Ennen työtä** juon kahvia, ja **työn jälkeen** menen kuntosalille.",
                exampleVi = "Cặp đối xứng kinh điển cần nằm lòng ngay từ A2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, các tiền giới từ Partitiivi dùng hoàn toàn giống **kirjakieli**, chỉ rút gọn nhẹ âm cuối (*lähel asemaa, keskel yötä, ilman rahaa, ennen töitä*). Với *pitkin* và *ympäri*, khẩu ngữ cũng rất hay nói *pitkin katuu, ympäri Suomee*.",
        registerPairs = listOf(
            "Asun lähellä keskustaa." to "Mä asun lähel keskustaa.",
            "En pärjää ilman puhelinta." to "Mä en pärjää ilman puhelint.",
            "Kello on viittä vailla kolme." to "Kello on viittä vaille kolme."
        ),
        memoryTipDetailedVi = "**Mẹo 'Bộ đôi trái chiều ENNEN ↔ JÄLKEEN':**\n• **TRƯỚC** = đặt **TRƯỚC** + **Partitiivi** (*ennen ruokaa, ilman sokeria, lähellä kotia, keskellä yötä*).\n• **SAU** = đặt **SAU** + **Genetiivi** (*ruoan jälkeen, talon edessä, ystävän kanssa*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: '____ (Ennen) ____ (loma) käyn lääkärissä, ja ____ (loma) ____ (jälkeen) palaan töihin.'", "Ennen lomaa / loman jälkeen", "ennen đứng trước + Partitiivi (lomaa); jälkeen đứng sau + Genetiivi (loman)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Menen ulos ____ (ilman + takki) ja kävelen ____ (pitkin + katu).'", "ilman takkia / pitkin katua", "Cả 'ilman' và 'pitkin' đều đi với Partitiivi."),
            GrammarSelfCheckItem("3. Chọn 'lähellä' hay 'lähelle': 'Asun ____ merta, ja huomenna ajamme ____ rantaa.'", "lähellä / lähelle", "asua (tĩnh) → lähellä; ajaa (chuyển động tới) → lähelle.")
        )
    )
)
