package com.example.data

/**
 * Sample rewrite for Formula #45 (id = "potentiaali") for user review before proceeding in batches of 8.
 * Every Finnish form verified against Kotus / VISK standard kirjakieli.
 */
internal val grammarDetailSample45: Map<String, GrammarFormulaDetail> = mapOf(
    "potentiaali" to GrammarFormulaDetail(
        formulaId = "potentiaali",
        correctedRulePattern = "Chủ động: thân mạnh (nhóm 1) / thân phụ âm (nhóm 2–6) + -ne- (đồng hóa -lle-, -rre-, -sse-, -nne-) + đuôi ngôi | olla → lienee | Phủ định: ei + thân -ne/-lle/-nne | Perfekti: lienee + -nut/-neet | Bị động: thân -tu/-ty đổi -u/-y thành -a/-ä + -neen (tultaneen)",
        correctedMemoryTipVi = "Thấy -ne- / -lle- / -nne- / lienee trên báo Yle là nghĩa 'có lẽ, chắc là'. Nhớ nhanh: gốc potentiaali dùng CHUNG thân phụ âm và cùng kiểu đồng hóa như phân từ -nut/-nyt (tullut → tullee, halunnut → halunnee, noussut → noussee)!",
        correctedCommonMistakeVi = "❌ hän olenee / ei tullee / tulla → tulenee → ✅ hän lienee / ei tulle / tullee (olla bất quy tắc; phủ định không kéo dài -ee; nhóm 3 đồng hóa l+n→ll).",
        meaningAndUsageVi = """
            Potentiaali (thức phỏng đoán / khả năng) diễn tả sự việc mà người nói hoặc người viết cho rằng **có lẽ đúng, rất có thể xảy ra hoặc có lẽ đã xảy ra**, nhưng chưa khẳng định chắc chắn 100%. Nghĩa tương đương các phó từ *ehkä, luultavasti, varmaankin, todennäköisesti* ("có lẽ, chắc là, nhiều khả năng là").

            **Khi nào dùng:**
            • Trong báo chí (Yle, Helsingin Sanomat), bản tin thời tiết, văn bản học thuật, biên bản, báo cáo trang trọng.
            • Trong câu hỏi mang sắc thái phỏng đoán, suy ngẫm, hỏi nhẹ nhàng (*Kuka lienee oven takana?* = Không biết ai đang ở ngoài cửa nhỉ?).
            • Diễn tả 2 mốc thời gian: **Preesens** (hiện tại hoặc tương lai: *Lämpötila noussee huomenna*) và **Perfekti** (phỏng đoán việc đã xảy ra trong quá khứ: *Hän lienee jo lähtenyt*). Potentiaali không có thì imperfekti hay pluskvamperfekti riêng.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn đúng thân từ theo 6 nhóm động từ (và quy tắc K-P-T)",
                detailVi = """
                    • Nhóm 1 (-Va/-Vä): Bỏ -a/-ä cuối, dùng **thân nguyên âm mạnh** (KHÔNG hạ bậc K-P-T): puhua → puhu- + -ne- = puhunee; ottaa → otta- + -ne- = ottanee; lukea → luke- + -ne- = lukenee; nukkua → nukku- + -ne- = nukkunee; tietää → tietä- + -ne- = tietänee.
                    • Nhóm 2 (-da/-dä): Bỏ -da/-dä, gắn thẳng -ne- (không K-P-T): voida → voinee; saada → saanee; syödä → syönee; tehdä → teh- + -ne- = tehnee; nähdä → näh- + -ne- = nähnee.
                    • Nhóm 3 (-la/-lä, -na/-nä, -ra/-rä, -sta/-stä): Bỏ 2 chữ cuối (-la/-na/-ra/-ta) để lấy thân phụ âm (giữ nguyên bậc K-P-T yếu của nguyên mẫu, KHÔNG đổi lên mạnh): tulla → tul-; purra → pur-; mennä → men-; nousta → nous-; kuunnella → kuunnel-; ajatella → ajatel-.
                    • Nhóm 4 (-Vta/-Vtä), Nhóm 5 (-ita/-itä), Nhóm 6 (-eta/-etä): Bỏ -ta/-tä cuối và giữ nguyên bậc K-P-T của nguyên mẫu (bậc yếu): haluta → halut-; tavata → tavat-; pelätä → pelät-; tarvita → tarvit-; vanheta → vanhet-; paeta → paet-.
                """.trimIndent()
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Đồng hóa âm (Assimilaatio) của dấu hiệu -ne-",
                detailVi = """
                    Khi phụ âm cuối thân gặp -ne-, chữ n bị đồng hóa theo phụ âm đứng trước (giống hệt quy tắc của phân từ -nut/-nyt):
                    • l + ne → -lle-: tulla → tullee, kuunnella → kuunnellee, ajatella → ajatellee.
                    • r + ne → -rre-: purra → purree, surra → surree.
                    • s + ne → -sse-: nousta → noussee, päästä → päässee, juosta → juossee, pestä → pessee.
                    • n + ne → -nne-: mennä → mennee, panna → pannee.
                    • t + ne → -nne- (tất cả nhóm 4, 5, 6): haluta → halunnee, tavata → tavannee, pelätä → pelännee, tarvita → tarvinnee, vanheta → vanhennee, paeta → paennee.
                """.trimIndent()
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Gắn đuôi ngôi & hòa âm nguyên âm (Vokaaliharmonia)",
                detailVi = """
                    • Ngôi minä: -n (puhunen, tullen, halunnen)
                    • Ngôi sinä: -t (puhunet, tullet, halunnet)
                    • Ngôi hän: kéo dài -e thành -ee (puhunee, tullee, halunnee, lienee)
                    • Ngôi me: -mme (puhunemme, tullemme, halunnemme)
                    • Ngôi te: -tte (puhunette, tullette, halunnette)
                    • Ngôi he: -vat (thân có a/o/u: puhunevat, tullevat, halunnevat) hoặc -vät (thân chỉ có ä/ö/y/e/i: lienevät, mennevät, pelännevät, tehnevät).
                """.trimIndent()
            ),
            GrammarFormationStep(
                titleVi = "Bước 4 · Phủ định hiện tại (ei + thân potentiaali ngắn)",
                detailVi = """
                    Chia trợ động từ phủ định (en, et, ei, emme, ette, eivät) + thân potentiaali kết thúc bằng **1 chữ -e duy nhất** (tức là ngôi minä bỏ -n, KHÔNG kéo dài thành -ee):
                    • puhua → en puhune, ei puhune
                    • tulla → en tulle, ei tulle, eivät tulle
                    • purra → ei purre | nousta → ei nousse
                    • haluta → en halunne, ei halunne
                    • olla → en liene, ei liene, eivät liene.
                """.trimIndent()
            ),
            GrammarFormationStep(
                titleVi = "Bước 5 · Potentiaali Perfekti (Quá khứ phỏng đoán: lienee + -nut/-neet)",
                detailVi = """
                    • Khẳng định số ít: lienen / lienet / lienee + phân từ chủ động -nut/-nyt (Hän lienee lähtenyt).
                    • Khẳng định số nhiều: lienemme / lienette / lienevät + phân từ -neet (He lienevät lähteneet).
                    • Phủ định số ít: en / et / ei liene + -nut/-nyt (Hän ei liene lähtenyt).
                    • Phủ định số nhiều: emme / ette / eivät liene + -neet (He eivät liene lähteneet).
                """.trimIndent()
            ),
            GrammarFormationStep(
                titleVi = "Bước 6 · Potentiaali Bị động (Passiivi: -taneen / -ttaneen & lienee tehty)",
                detailVi = """
                    • Hiện tại bị động (khẳng định): Lấy phân từ bị động quá khứ (-tu/-ty/-ttu/-tty), đổi -u/-y cuối thành -a/-ä rồi gắn **-neen**:
                      tultu → tultaneen | tehty → tehtäneen | saatu → saataneen | puhuttu → puhuttaneen | otettu → otettaneen | haluttu → haluttaneen | päätetty → päätettäneen.
                    • Hiện tại bị động (phủ định): **ei** + bỏ -en cuối (còn -ne): ei tultane, ei tehtäne, ei saatane, ei puhuttane, ei haluttane.
                    • Perfekti bị động: **lienee + phân từ bị động quá khứ** (Päätös lienee tehty) | Phủ định: **ei liene + phân từ bị động quá khứ** (Päätöstä ei liene tehty).
                """.trimIndent()
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 1 · Động từ 'olla' (bất quy tắc — hay dùng nhất)",
                headers = listOf("Ngôi", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("minä", "lienen", "en liene"),
                    listOf("sinä", "lienet", "et liene"),
                    listOf("hän", "lienee", "ei liene"),
                    listOf("me", "lienemme", "emme liene"),
                    listOf("te", "lienette", "ette liene"),
                    listOf("he", "lienevät", "eivät liene")
                ),
                footnoteVi = "Hòa âm nguyên âm trước (e, i) → ngôi he dùng -vät (lienevät)."
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 2 · Động từ nhóm 3 'tulla' (đồng hóa l + ne → lle)",
                headers = listOf("Ngôi", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("minä", "tullen", "en tulle"),
                    listOf("sinä", "tullet", "et tulle"),
                    listOf("hän", "tullee", "ei tulle"),
                    listOf("me", "tullemme", "emme tulle"),
                    listOf("te", "tullette", "ette tulle"),
                    listOf("he", "tullevat", "eivät tulle")
                ),
                footnoteVi = "Tương tự: purra → purree / ei purre; nousta → noussee / ei nousse; mennä → mennee / ei menne."
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 3 · Động từ nhóm 4 'haluta' (đồng hóa t + ne → nne)",
                headers = listOf("Ngôi", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("minä", "halunnen", "en halunne"),
                    listOf("sinä", "halunnet", "et halunne"),
                    listOf("hän", "halunnee", "ei halunne"),
                    listOf("me", "halunnemme", "emme halunne"),
                    listOf("te", "halunnette", "ette halunne"),
                    listOf("he", "halunnevat", "eivät halunne")
                ),
                footnoteVi = "Tương tự nhóm 5 & 6: tarvita → tarvinnee / ei tarvinne; vanheta → vanhennee / ei vanhenne."
            ),
            GrammarInflectionTable(
                titleVi = "Bảng 4 · Potentiaali Perfekti & Bị động (Passiivi)",
                headers = listOf("Dạng", "Khẳng định", "Phủ định"),
                rows = listOf(
                    listOf("Perfekti (hän)", "lienee lähtenyt", "ei liene lähtenyt"),
                    listOf("Perfekti (he)", "lienevät lähteneet", "eivät liene lähteneet"),
                    listOf("Bị động HT (tulla)", "tultaneen", "ei tultane"),
                    listOf("Bị động HT (puhua)", "puhuttaneen", "ei puhuttane"),
                    listOf("Bị động HT (tehdä)", "tehtäneen", "ei tehtäne"),
                    listOf("Bị động Perfekti", "lienee tehty", "ei liene tehty")
                ),
                footnoteVi = "Bị động hiện tại lấy phân từ -tu/-ty đổi -u/-y → -a/-ä rồi cộng -neen (khẳng định) hoặc -ne (phủ định)."
            )
        ),
        exceptionsVi = listOf(
            "olla hoàn toàn bất quy tắc: KHÔNG dùng *olenee* hay *ollee*, mà dùng gốc cổ **liene-** (lienen, lienet, lienee, lienemme, lienette, lienevät; phủ định: en liene, ei liene). Tuy nhiên bị động của olla vẫn theo quy tắc từ *oltu*: **oltaneen / ei oltane**.",
            "tehdä và nähdä (nhóm 2): giữ phụ âm -h- (giống phân từ tehnyt, nähnyt) → **tehnee / ei tehne**, **nähnee / ei nähne** (KHÔNG dùng *teenee*, *näenee*).",
            "juosta (nhóm 3): thân phụ âm là juos- → **juossee / ei juosse** (không có k).",
            "taitaa (nhóm 1): có 2 dạng đều hợp chuẩn, trong đó dạng đồng hóa **tainnee** (ei tainne) phổ biến hơn dạng đều *taitanee*.",
            "tietää (nhóm 1): chuẩn hiện đại dùng **tietänee** (ei tietäne); trong văn học cổ có thể gặp dạng **tiennee**.",
            "Bậc K-P-T trái ngược giữa nhóm 1 và nhóm 3/4/6: Nhóm 1 luôn dùng bậc MẠNH (nukkua → **nukkunee**, ottaa → **ottanee**), còn nhóm 3, 4, 6 giữ bậc YẾU của nguyên mẫu (kuunnella → **kuunnellee**, tavata → **tavannee**, paeta → **paennee**)."
        ),
        richExamples = listOf(
            GrammarRichExample(
                difficultyVi = "Dễ",
                finnishMarked = "Hän **lienee** jo kotona.",
                vietnamese = "Có lẽ anh ấy đã ở nhà rồi.",
                noteVi = "olla bất quy tắc ngôi hän → lienee."
            ),
            GrammarRichExample(
                difficultyVi = "Dễ",
                finnishMarked = "Lämpötila **noussee** huomenna yli kymmenen asteen.",
                vietnamese = "Nhiệt độ có lẽ sẽ tăng lên trên 10 độ vào ngày mai.",
                noteVi = "nousta (nhóm 3): nous- + -ne- đồng hóa thành noussee."
            ),
            GrammarRichExample(
                difficultyVi = "Trung bình",
                finnishMarked = "Hän **halunnee** pitää tauon, eikä hän **tulle** kokoukseen tänään.",
                vietnamese = "Có lẽ cô ấy muốn nghỉ giải lao, và chắc cô ấy sẽ không đến cuộc họp hôm nay.",
                noteVi = "haluta (nhóm 4) → halunnee; phủ định tulla → ei tulle (không kéo dài -ee)."
            ),
            GrammarRichExample(
                difficultyVi = "Trung bình",
                finnishMarked = "Juna **lienee jo lähtenyt** asemalta.",
                vietnamese = "Chuyến tàu có lẽ đã rời ga rồi.",
                noteVi = "Potentiaali perfekti số ít: lienee + lähtenyt."
            ),
            GrammarRichExample(
                difficultyVi = "Khó",
                finnishMarked = "He **eivät liene huomanneet** virhettä raportissa.",
                vietnamese = "Có lẽ họ đã không nhận ra lỗi sai trong bản báo cáo.",
                noteVi = "Potentiaali perfekti phủ định số nhiều: eivät liene + huomanneet."
            ),
            GrammarRichExample(
                difficultyVi = "Khó",
                finnishMarked = "Uudesta laista **päätettäneen** ensi viikolla, mutta sopimusta **ei liene vielä allekirjoitettu**.",
                vietnamese = "Bộ luật mới có lẽ sẽ được quyết định vào tuần tới, nhưng thỏa thuận có lẽ vẫn chưa được ký.",
                noteVi = "Bị động hiện tại (päätetty → päätettäneen) + Bị động perfekti phủ định (ei liene allekirjoitettu)."
            )
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Hän olenee kotona.",
                rightFi = "Hän lienee kotona.",
                reasonVi = "Động từ olla bất quy tắc ở potentiaali, phải dùng gốc liene- (lienee), không chia đều thành *olenee*."
            ),
            GrammarMistakeItem(
                wrongFi = "Hän ei tullee huomenna.",
                rightFi = "Hän ei tulle huomenna.",
                reasonVi = "Sau trợ động từ phủ định (en/et/ei...), thân potentiaali kết thúc bằng 1 chữ -e duy nhất (tulle, halunne, liene), không kéo dài thành -ee."
            ),
            GrammarMistakeItem(
                wrongFi = "Hän halunee / tapannee ystävänsä.",
                rightFi = "Hän halunnee / tavannee ystävänsä.",
                reasonVi = "Nhóm 4 (haluta, tavata) có -t- đồng hóa với -ne- thành hai chữ -nn- và giữ bậc K-P-T yếu của nguyên mẫu (tava-, không phải tapa-)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Potentiaali (-ne- / lienee) vs. Konditionaali (-isi-)",
                differenceVi = "Potentiaali nói về khả năng thực tế có lẽ đúng/sẽ xảy ra ('có lẽ, chắc là'). Konditionaali nói về giả định không có thật, điều kiện ('nếu... thì sẽ...'), mong muốn hoặc lời mời lịch sự.",
                exampleFi = "Hän **tullee** huomenna. (Có lẽ ngày mai anh ấy sẽ tới) ≠ Hän **tulisi** huomenna, jos ehtisi. (Anh ấy sẽ tới nếu kịp)",
                exampleVi = "Đừng dùng potentiaali trong mệnh đề giả định 'jos...' hoặc để xin lịch sự."
            ),
            GrammarComparisonItem(
                otherStructureVi = "Potentiaali vs. Preesens + ehkä / luultavasti / varmaan",
                differenceVi = "Về nghĩa gần như tương đương, nhưng potentiaali ngắn gọn, trang trọng và mang văn phong báo chí/học thuật; còn ehkä/varmaan + preesens tự nhiên hơn trong giao tiếp hằng ngày.",
                exampleFi = "Asia **ratkennee** pian. ≈ Asia **ratkeaa luultavasti** pian.",
                exampleVi = "Không nên vừa dùng *ehkä/luultavasti* vừa dùng potentiaali trong cùng 1 mệnh đề để tránh lặp nghĩa (vd tránh viết *Hän ehkä lienee kotona*)."
            )
        ),
        registerComparisonVi = """
            • **Văn viết chuẩn (kirjakieli):** Potentiaali xuất hiện rất đều trong tin tức (Yle, HS), dự báo thời tiết, bài nghị luận, văn bản hành chính và đề đọc hiểu YKI mức B2–C1. Hay gặp nhất là **lienee** (cả hiện tại lẫn perfekti) và bị động **-taneen / -ttaneen** (như *tultaneen, päätettäneen, saataneen*).
            • **Văn nói hằng ngày (puhekieli):** Người Phần Lan rất ít chia potentiaali cho động từ thường (rất hiếm ai nói *Mä tullen* hay *Sä halunnet*). Thay vào đó họ dùng **varmaan / varmaankin / ehkä / taitaa + động từ** ở thì hiện tại hoặc perfekti bình thường. Riêng **lienee** thỉnh thoảng vẫn nghe trong câu hỏi bâng quơ (*Mikähän se lienee?* = Không biết cái đó là gì nhỉ?).
        """.trimIndent(),
        registerPairs = listOf(
            "Hän lienee jo lähtenyt." to "Se on varmaan jo lähteny.",
            "Lämpötila noussee huomenna." to "Lämpötila varmaan nousee huomenna.",
            "Hän ei tulle tänään." to "Se ei varmaan tuu tänään.",
            "Asiasta päätettäneen ensi viikolla." to "Siitä asiasta varmaan päätetään ens viikolla."
        ),
        memoryTipDetailedVi = """
            **Mẹo nhớ cực nhanh "Nhìn -nut ra -ne-":**
            Chỉ cần nhớ dạng phân từ quá khứ **-nut/-nyt** của bất kỳ động từ nhóm 2–6 nào (trừ *olla* → *lienee*), thay **-ut/-yt** bằng **-e-** là ra ngay thân potentiaali (đã đúng sẵn cả K-P-T lẫn đồng hóa âm!):
            • tull**ut** → tull**e-** (tullee / ei tulle)
            • purr**ut** → purr**e-** (purree / ei purre)
            • nouss**ut** → nouss**e-** (noussee / ei nousse)
            • halunn**ut** → halunn**e-** (halunnee / ei halunne)
            • tavann**ut** → tavann**e-** (tavannee / ei tavanne)
            • tehn**yt** → tehn**e-** (tehnee / ei tehne)
            Còn **bị động** thì nhìn phân từ bị động **-tu/-ty** đổi -u/-y → -a/-ä + **-neen** (*tultu → tultaneen*, *tehty → tehtäneen*).
        """.trimIndent(),
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "1. Chia động từ ở potentiaali phủ định: Hän ____ (ei + tulla) ajoissa kokoukseen.",
                answerFi = "ei tulle",
                explanationVi = "tulla (nhóm 3) đồng hóa l + ne → lle; dạng phủ định dùng ei + thân ngắn kết thúc bằng 1 chữ -e (ei tulle, không viết ei tullee)."
            ),
            GrammarSelfCheckItem(
                promptVi = "2. Chia động từ nhóm 4 ở potentiaali khẳng định: He ____ (haluta) kuulla tuloksen heti.",
                answerFi = "halunnevat",
                explanationVi = "haluta (nhóm 4) có t + ne → nne (halunne-), cộng đuôi ngôi he hòa âm nguyên âm sau là -vat → halunnevat."
            ),
            GrammarSelfCheckItem(
                promptVi = "3. Chia bị động potentiaali hiện tại: Päätökseen ____ (tulla, passiivi) perjantaihin mennessä.",
                answerFi = "tultaneen",
                explanationVi = "Lấy phân từ bị động quá khứ của tulla là 'tultu', đổi -u thành -a (tulta-) rồi cộng -neen → tultaneen."
            )
        )
    )
)
