package com.example.data

/**
 * Batch 14 of 16 (Formulas #105–#112):
 * Puhekieli high-frequency verbs, demonstratives, negation/conjunctions, filler words, word order, existential, -ko, -kin/-kaan.
 */
internal val grammarDetailBatch14: Map<String, GrammarFormulaDetail> = mapOf(
    "puhekieli_olla_tulla_menna" to GrammarFormulaDetail(
        formulaId = "puhekieli_olla_tulla_menna",
        meaningAndUsageVi = """
            Bốn động từ tần suất cao nhất tiếng Phần Lan — olla (là/ở), tulla (đến), mennä (đi), panna (đặt/để) — cùng vài động từ siêu quen thuộc (tietää, katsoa, odottaa, tarvita, tehdä, nähdä) có dạng rút gọn riêng trong văn nói (puhekieli).
            Nắm vững nhóm động từ rút gọn này là bước ngoặt giúp bạn nghe hiểu ngay 60–70% câu nói đời thường của người bản xứ.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Rơi phụ âm -l- / -n- giữa hai nguyên âm (olla, tulla, mennä, panna)",
                "olla: olen → oon, olet → oot, olette → ootte, ei ole → ei oo | tulla: tulen → tuun, tulet → tuut, ei tule → ei tuu | mennä: menen → meen, menet → meet, ei mene → ei mee | panna: panen → paan, ei pane → ei paa."
            ),
            GrammarFormationStep(
                "Bước 2: Giữ ngôi 3 số ít gần với văn viết (hoặc chỉ đổi nhẹ)",
                "hän/se on, se tulee (một số vùng: tullee), se menee, se panee. Lưu ý: KHÔNG nói *se oo hay *se tuu ở khẳng định! Dạng 'oo / tuu / mee' chỉ dùng ở PHỦ ĐỊNH và MỆNH LỆNH!"
            ),
            GrammarFormationStep(
                "Bước 3: Mệnh lệnh & phủ định rút gọn",
                "Tule! → Tuu! | Mene! → Mee! | Ole hyvä! → Oo hyvä / Ole hyvä! | Phủ định: en oo, et oo, ei oo; en tuu, ei tuu; en mee, ei mee."
            ),
            GrammarFormationStep(
                "Bước 4: Các động từ giao tiếp siêu phổ biến khác",
                "tietää: tiedän → tiiän, en tiedä → en tiiä | katsoa: katson → katon, katso! → kato! | odottaa: odotan → ootan, odota! → oota! | tarvita: tarvitsen → tarviin, en tarvitse → en tarvii | tehdä → tehä, nähdä → nähä."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Chia 6 ngôi văn nói: olla, tulla, mennä",
                headers = listOf("Ngôi (nói)", "olla (+ / -)", "tulla (+ / -)", "mennä (+ / -)"),
                rows = listOf(
                    listOf("mä", "oon / en oo", "tuun / en tuu", "meen / en mee"),
                    listOf("sä", "oot / et oo", "tuut / et tuu", "meet / et mee"),
                    listOf("se", "on / ei oo", "tulee / ei tuu", "menee / ei mee"),
                    listOf("me", "ollaan / ei olla", "tullaan / ei tulla", "mennään / ei mennä"),
                    listOf("te", "ootte / ette oo", "tuutte / ette tuu", "meette / ette mee"),
                    listOf("ne", "on / ei oo", "tulee / ei tuu", "menee / ei mee")
                ),
                footnoteVi = "Perfekti/Quá khứ phủ định bỏ -t: oon ollu, oon tullu, oon menny, ei ollu, ei tullu, ei menny."
            ),
            GrammarInflectionTable(
                titleVi = "Động từ giao tiếp rút gọn hay gặp khác",
                headers = listOf("Kirjakieli", "Puhekieli (mä)", "Puhekieli (phủ định)", "Mệnh lệnh"),
                rows = listOf(
                    listOf("tietää (biết)", "mä tiiän", "en tiiä", "—"),
                    listOf("katsoa (nhìn)", "mä katon", "en kato", "kato!"),
                    listOf("odottaa (đợi)", "mä ootan", "en oota", "oota!"),
                    listOf("tarvita (cần)", "mä tarviin", "en tarvii", "—"),
                    listOf("sanoa (nói)", "mä sanon", "en sano", "sano!"),
                    listOf("tehdä / nähdä", "teen / nään", "en tee / en nää", "tee! / nää!")
                )
            )
        ),
        exceptionsVi = listOf(
            "Tuyệt đối không dùng 'se oo' cho khẳng định! Ngôi 3 khẳng định vẫn là 'se on', 'se tulee', 'se menee'. Chỉ sang phủ định mới thành 'se ei oo', 'se ei tuu', 'se ei mee'.",
            "Động từ 'nähdä' ngôi 1–2 văn viết là 'näen / näet', sang văn nói đọc dài thành 'nään / näät' (và phủ định 'en nää').",
            "Konditionaali của 'olla' trong văn nói rất hay rút gọn thêm một nấc: olisin → oisin, olisi → ois ('Ois kiva!' = Olisi kiva!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Mä oon** nyt kotona, **tuu** vaan tänne!", "Mình đang ở nhà rồi, cứ sang đây nhé!", "oon = olen, tuu = tule."),
            GrammarRichExample("Dễ", "**Oota** hetki, **mä meen** hakeen takin.", "Đợi một chút, mình đi lấy áo khoác đã.", "oota = odota, meen = menen, hakeen = hakemaan."),
            GrammarRichExample("Trung bình", "**Kato** tätä kuvaa, eiks **oo** hieno?", "Nhìn tấm ảnh này xem, đẹp quá phải không?", "kato = katso, oo = ole."),
            GrammarRichExample("Trung bình", "Mä **en tiiä**, **tuutko** sä huomenna töihin.", "Mình không biết mai cậu có đi làm không.", "en tiiä = en tiedä, tuutko = tuletko."),
            GrammarRichExample("Khó", "Mä **en tarvii** apua nyt, mutta **ois** kiva jos **oot** linjoilla.", "Mình chưa cần giúp bây giờ, nhưng sẽ tốt nếu cậu vẫn trực tuyến.", "en tarvii = en tarvitse, ois = olisi, oot = olet."),
            GrammarRichExample("Khó", "Mä **oon jo käyny** siel, eikä se **ollu** yhtään kallis.", "Mình đã từng tới đó rồi, và chỗ đó chẳng đắt chút nào.", "oon käyny = olen käynyt, ollu = ollut.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Se oo mun hyvä kaveri.",
                rightFi = "Se on mun hyvä kaveri.",
                reasonVi = "Dạng 'oo' chỉ dùng trong phủ định (ei oo) và mệnh lệnh (oo!). Ngôi 3 khẳng định LUÔN là 'on'."
            ),
            GrammarMistakeItem(
                wrongFi = "Se tuu huomenna Helsinkiin.",
                rightFi = "Se tulee huomenna Helsinkiin.",
                reasonVi = "Ngôi 3 khẳng định vẫn là 'tulee' (không phải 'tuu'). 'tuu' chỉ dùng cho phủ định 'ei tuu' hoặc mệnh lệnh 'Tuu tänne!'."
            ),
            GrammarMistakeItem(
                wrongFi = "Mä en tarviin tätä enää.",
                rightFi = "Mä en tarvii tätä enää.",
                reasonVi = "Phủ định không mang đuôi ngôi -n: khẳng định 'mä tarviin' → phủ định 'mä en tarvii'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "oota (odota: đợi) vs. ota (ota: lấy)",
                differenceVi = "Độ dài nguyên âm 'oo' quyết định hoàn toàn nghĩa! 'Oota!' (2 chữ o) = Đợi đã! còn 'Ota!' (1 chữ o) = Lấy đi!",
                exampleFi = "Oota vähän! / Ota kahvia!",
                exampleVi = "Đợi một lát! / Lấy cà phê đi!"
            ),
            GrammarComparisonItem(
                otherStructureVi = "nään (näen: tôi thấy) vs. nää (nämä: những cái này)",
                differenceVi = "Cẩn thận âm -n ở cuối: 'nään' là động từ 'tôi nhìn thấy', còn 'nää' là đại từ chỉ định số nhiều 'những cái này'.",
                exampleFi = "Mä nään nää vuoret täältä.",
                exampleVi = "Mình nhìn thấy những ngọn núi này từ đây."
            )
        ),
        registerComparisonVi = "Trong hội thoại thực tế, nói 'oon, tuun, meen, oota, kato, en tiiä' giúp bạn nghe tự nhiên và hòa nhập tức thì. Tuy nhiên, trong mọi văn bản chính thức và bài thi viết YKI, phải khôi phục đầy đủ 'olen, tulen, menen, odota, katso, en tiedä, en tarvitse'.",
        registerPairs = listOf(
            "Olen tulossa pian." to "Mä oon tulos koht.",
            "En tiedä, mitä hän tekee." to "En tiiä, mitä se tekee.",
            "Odota hetki, katson kalenterista." to "Oota hetki, mä katon kalenterist.",
            "En tarvitse kuittia, kiitos." to "En tarvii kuittii, kiitti."
        ),
        memoryTipDetailedVi = "Mẹo 'bốc hơi chữ L/N': oLen→oon, tuLen→tuun, meNen→meen, paNen→paan. Và nhớ câu thần chú 3 từ sống còn: 'Oota! Kato! En tiiä!' (Đợi đã! Nhìn kìa! Mình không biết!).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn nói tự nhiên: 'Minä en tule tänään, koska olen kipeä.'",
                answerFi = "Mä en tuu tänään, ku mä oon kipee.",
                explanationVi = "en tule → en tuu, koska → ku, olen → oon, kipeä → kipee."
            ),
            GrammarSelfCheckItem(
                promptVi = "Câu 'Kato, tuolla se menee!' viết theo văn viết chuẩn như thế nào?",
                answerFi = "Katso, tuolla hän menee!",
                explanationVi = "kato → katso, se → hän (nếu chỉ người)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Phân biệt nghĩa của 'Oota!' và 'Ota!':",
                answerFi = "Oota! = Đợi đã! (odota) | Ota! = Lấy đi! (ottaa)",
                explanationVi = "Độ dài nguyên âm đôi 'oo' tạo ra từ hoàn toàn khác."
            )
        )
    ),

    "puhekieli_tama_tuo_se" to GrammarFormulaDetail(
        formulaId = "puhekieli_tama_tuo_se",
        meaningAndUsageVi = """
            Các đại từ chỉ định (demonstratiivipronominit) tämä (này), tuo (kia), nämä (những... này), nuo (những... kia) và các tính từ chỉ loại (tällainen, tuollainen, sellainen) đều rút gọn cực mạnh trong tiếng Phần Lan giao tiếp.
            Khi đi mua sắm, chọn đồ ăn hay chỉ đường, bạn sẽ nghe 'tää, toi, nää, noi' và 'tällanen, tollanen, sellanen' liên tục thay cho dạng sách giáo khoa.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Đổi 4 đại từ chỉ định ở Nominatiivi",
                "tämä → tää | tuo → toi | nämä → nää | nuo → noi. (Riêng 'se' và 'ne' giữ nguyên hình thức.)"
            ),
            GrammarFormationStep(
                "Bước 2: Rút gọn các dạng biến cách số ít và số nhiều",
                "tämän → tän, tuon → ton, tässä → täs, tuossa → tos, siinä → siin, täällä → tääl, tuolla → tuol, siellä → siel. Genetiivi số nhiều đổi -den → -tten: näiden → näitten, noiden → noitten, niiden → niitten."
            ),
            GrammarFormationStep(
                "Bước 3: Rút gọn nhóm tính từ chỉ loại (-lainen → -lanen / -monen)",
                "tällainen → tällanen / tämmönen (như thế này) | tuollainen → tollanen / tommonen (như thế kia) | sellainen → sellanen / semmonen (như vậy) | millainen → millanen / mimmonen (như thế nào)."
            ),
            GrammarFormationStep(
                "Bước 4: Chú ý sự hòa hợp với danh từ đi sau",
                "Dù rút gọn sang văn nói, đại từ chỉ định vẫn giữ luật hòa hợp cách với danh từ: tän kirjan (= tämän kirjan), tolta mieheltä (= tuolta mieheltä), näitten kenkien (= näiden kenkien)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Đại từ chỉ định: Kirjakieli ↔ Puhekieli",
                headers = listOf("Cách", "tämä (này)", "tuo (kia)", "nämä / nuo (số nhiều)"),
                rows = listOf(
                    listOf("Nominatiivi", "tämä → tää", "tuo → toi", "nämä → nää | nuo → noi"),
                    listOf("Genetiivi", "tämän → tän", "tuon → ton", "näiden → näitten | noiden → noitten"),
                    listOf("Partitiivi", "tätä → tätä", "tuota → tota", "näitä → näitä | noita → noita"),
                    listOf("Inessiivi", "tässä → täs", "tuossa → tos", "näissä → näis | noissa → nois"),
                    listOf("Adessiivi", "tällä → täl", "tuolla → tol/tuol", "näillä → näil | noilla → noil"),
                    listOf("Chỉ loại", "tällanen / tämmönen", "tollanen / tommonen", "sellanen / semmonen")
                )
            )
        ),
        exceptionsVi = listOf(
            "Chữ 'tota' vừa là Partitiivi văn nói của 'tuo' ('Mä otan tota kakkua' = Tôi lấy bánh kia), vừa là từ đệm ngập ngừng ('Tota... mä mietin...' = À ờ thì... mình nghĩ...).",
            "Trạng từ 'tuolla' (ở đằng kia) rút thành 'tuol', còn Adessiivi đại từ 'tuolla (miehellä)' thường rút thành 'tol (miehel)'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tää** kahvi on tosi hyvää!", "Cà phê này ngon thật đấy!", "tää = tämä."),
            GrammarRichExample("Dễ", "**Toi** takki sopii sulle tosi hyvin.", "Cái áo khoác kia hợp với cậu lắm.", "toi = tuo."),
            GrammarRichExample("Trung bình", "Paljonko **nää** kengät maksaa?", "Đôi giày này giá bao nhiêu?", "nää = nämä."),
            GrammarRichExample("Trung bình", "Mä haluisin ostaa **ton** sinisen laukun.", "Mình muốn mua cái túi màu xanh kia.", "ton = tuon."),
            GrammarRichExample("Khó", "Mä en oo koskaan nähny **tämmöstä** myrskyä Suomessa.", "Mình chưa bao giờ thấy một cơn bão như thế này ở Phần Lan.", "tämmöstä = tällaista."),
            GrammarRichExample("Khó", "**Noi** on just **semmosia** kirjoja, joista mä tykkään.", "Đằng kia chính là những cuốn sách kiểu mà mình thích.", "noi = nuo, semmosia = sellaisia.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Tää kirjan nimi on mielenkiintoinen.",
                rightFi = "Tän kirjan nimi on mielenkiintoinen.",
                reasonVi = "Đại từ chỉ định phải chia cùng cách Genetiivi với 'kirjan': tämän → tän (không giữ 'tää')."
            ),
            GrammarMistakeItem(
                wrongFi = "Toi kengät on uudet.",
                rightFi = "Noi kengät on uudet.",
                reasonVi = "'kengät' là số nhiều nên dùng 'noi' (= nuo), không dùng số ít 'toi' (= tuo)."
            ),
            GrammarMistakeItem(
                wrongFi = "Tää ongelma on erittäin tärkeä yhteiskunnalle.",
                rightFi = "Tämä ongelma on erittäin tärkeä yhteiskunnalle.",
                reasonVi = "Không viết 'tää / toi / nää / noi' trong bài luận trang trọng YKI; phải viết 'tämä / tuo / nämä / nuo'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "tää / nää (gần) vs. toi / noi (chỉ tay ở xa) vs. se / ne (đã nhắc tới)",
                differenceVi = "Giữ nguyên logic 3 khoảng cách của tiếng Phần Lan: tää/nää trong tầm tay người nói, toi/noi nhìn thấy ở xa, se/ne đã nói tới trong câu chuyện.",
                exampleFi = "Ota tää! / Kato toi! / Muistaks sä sen?",
                exampleVi = "Lấy cái này! / Nhìn cái kia kìa! / Cậu nhớ cái đó không?"
            )
        ),
        registerComparisonVi = "Ở cửa hàng, quán cà phê hay khi trò chuyện, 'tää / toi / nää / noi' chiếm ưu thế tuyệt đối. Trong văn viết chuẩn, luôn quay về 'tämä / tuo / nämä / nuo' và 'tällainen / sellainen'.",
        registerPairs = listOf(
            "Tämä on minun paikkani." to "Tää on mun paikka.",
            "Haluaisin tuon pullan." to "Mä ottaisin ton pullan.",
            "Nuo talot ovat vanhoja." to "Noi talot on vanhoja.",
            "Millaista kahvia juot?" to "Millasta / Mimmöstä kahvii sä juot?"
        ),
        memoryTipDetailedVi = "4 âm ngắn cực vần: tää–nää (này – những này), toi–noi (kia – những kia). Còn đuôi chỉ loại cứ nhớ bộ: tällanen / tollanen / sellanen (hoặc tämmönen / tommonen / semmonen)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn nói khi đi mua sắm: 'Paljonko nämä omenat ja tuo leipä maksavat?'",
                answerFi = "Paljonko nää omenat ja toi leipä maksaa?",
                explanationVi = "nämä → nää, tuo → toi, maksavat → maksaa."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn viết chuẩn: 'Mä en oo koskaan kuullu semmosesta paikasta.'",
                answerFi = "Minä en ole koskaan kuullut sellaisesta paikasta.",
                explanationVi = "semmosesta = sellaisesta."
            ),
            GrammarSelfCheckItem(
                promptVi = "Điền đại từ văn nói đúng: 'Mä luin ___ (tämän) kirjan yhdessä illassa.'",
                answerFi = "tän",
                explanationVi = "Genetiivi của 'tämä' trong văn nói là 'tän'."
            )
        )
    ),

    "puhekieli_kielto_en_ma" to GrammarFormulaDetail(
        formulaId = "puhekieli_kielto_en_ma",
        meaningAndUsageVi = """
            Trong giao tiếp hàng ngày, các cụm phủ định và liên từ nối câu được nén lại rất ngắn để giữ nhịp nói trôi chảy: ei ole → ei oo, en tiedä → en tiiä, eikö → eiks, mutta → mut, että → et, kun/kuin/koska → ku, vaikka → vaik, sitten → sit.
            Ngoài ra, người Phần Lan rất thích trật tự phủ định đặc trưng 'En mä...' (đưa trợ từ phủ định lên trước đại từ 'mä/sä/se') nghe tự nhiên và thân thiện hơn nhiều so với 'Minä en...'.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Đảo 'En mä / Et sä / Ei se' ở đầu câu phủ định",
                "Thay vì nói 'Mä en tiiä', người bản xứ rất hay nói 'En mä tiiä' (Mình đâu có biết / Mình không biết đâu), 'Et sä voi tehä noin' (Cậu không làm thế được đâu), 'Ei se haittaa' (Không sao đâu)."
            ),
            GrammarFormationStep(
                "Bước 2: Câu hỏi đuôi phủ định 'Eiks / Eiks nii?'",
                "Eikö → Eiks (Chẳng phải ... sao?). Cụm 'Eiks nii?' (= Eikö niin?) nghĩa là 'Đúng không nào? / Phải không?'. Còn 'Eiks oo?' (= Eikö ole?) = 'Đúng thế không?'."
            ),
            GrammarFormationStep(
                "Bước 3: Rút gọn 6 liên từ nối câu siêu phổ biến",
                "mutta → mut (nhưng) | että → et (rằng) | kun / kuin / koska → ku (khi / hơn / bởi vì) | vaikka → vaik (mặc dù) | sitten → sit (sau đó / thì) | niin → ni (vậy thì / nên)."
            ),
            GrammarFormationStep(
                "Bước 4: Dùng 'ku' cho cả 3 nghĩa kun / kuin / koska — dựa vào ngữ cảnh!",
                "Trong văn nói, chữ 'ku' gánh cả 3 từ: 'ku mä tulin' (khi mình đến), 'parempi ku ennen' (tốt hơn trước), 'en tuu, ku oon kipee' (không đến vì bị ốm)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Cụm phủ định & liên từ rút gọn (Kirjakieli ↔ Puhekieli)",
                headers = listOf("Kirjakieli", "Puhekieli", "Nghĩa tiếng Việt"),
                rows = listOf(
                    listOf("ei ole", "ei oo", "không có / không phải"),
                    listOf("en tiedä", "en tiiä / en mä tiiä", "mình không biết"),
                    listOf("eikö / eikö niin?", "eiks / eiks nii?", "chẳng phải... / đúng không?"),
                    listOf("mutta", "mut", "nhưng"),
                    listOf("että", "et", "rằng / là"),
                    listOf("kun / kuin / koska", "ku", "khi / so với / bởi vì"),
                    listOf("vaikka", "vaik", "mặc dù"),
                    listOf("sitten / niin", "sit / ni", "rồi thì / vậy nên")
                )
            )
        ),
        exceptionsVi = listOf(
            "Trật tự 'En mä...' mang sắc thái phản hồi tự nhiên hoặc nhấn nhẹ vào sự phủ định; không dùng kiểu đảo này trong câu kể trung tính của văn viết trang trọng.",
            "Chữ 'ku' trong văn nói dễ bị người mới học nhầm với 'kuka' (ai). Hãy nhớ: 'ku' luôn là liên từ nối mệnh đề/so sánh; còn 'kuka' vẫn giữ là 'kuka' (hoặc rút nhẹ 'kukahan')."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**En mä tiiä**, **mut** **ei se** varmaan **oo** kallis.", "Mình không biết, nhưng chắc nó không đắt đâu.", "Đảo 'En mä', 'ei se' + mut + oo."),
            GrammarRichExample("Dễ", "Tänään on tosi kaunis ilma, **eiks nii**?", "Hôm nay trời đẹp quá, đúng không?", "eiks nii = eikö niin?"),
            GrammarRichExample("Trung bình", "Mä en pääse tänään, **ku** mulla on vielä töitä.", "Hôm nay mình không đi được vì mình vẫn còn việc.", "ku ở đây = koska (vì)."),
            GrammarRichExample("Trung bình", "Tää kahvila on paljon parempi **ku** se vanha.", "Quán cà phê này ngon hơn hẳn quán cũ.", "ku ở đây = kuin (so với)."),
            GrammarRichExample("Khó", "**Eiks** me sovittu, **et** nähdään asemal **sit** ku elokuva loppuu?", "Chẳng phải tụi mình hẹn gặp ở ga sau khi phim kết thúc sao?", "eiks = eikö, et = että, sit ku = sitten kun."),
            GrammarRichExample("Khó", "**Ei mul oo** kiire, **ni** voidaan käydä syömäs, **vaik** kello on jo paljon.", "Mình không vội đâu, nên có thể ghé ăn dù cũng muộn rồi.", "ei mul oo = minulla ei ole, ni = niin, vaik = vaikka.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "En tiedä, mut mielestäni se ei oo hyvä idea.",
                rightFi = "En tiedä, mutta mielestäni se ei ole hyvä idea.",
                reasonVi = "Trong bài viết YKI, tuyệt đối không viết 'mut', 'et', 'ku', 'oo', 'eiks' — phải viết đầy đủ 'mutta, että, kun/koska/kuin, ole, eikö'."
            ),
            GrammarMistakeItem(
                wrongFi = "En mä en tiiä.",
                rightFi = "En mä tiiä.",
                reasonVi = "Chỉ dùng MỘT trợ từ phủ định 'en' (đặt trước 'mä' là 'En mä tiiä', hoặc sau 'mä' là 'Mä en tiiä'), không lặp hai lần 'en'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Mä en tiiä vs. En mä tiiä",
                differenceVi = "'Mä en tiiä' trung tính; 'En mä tiiä' tự nhiên hơn nhiều trong phản hồi hội thoại (giống 'Mình cũng chẳng biết nữa / Mình không rõ đâu').",
                exampleFi = "Tiiäksä missä se on? — En mä tiiä.",
                exampleVi = "Cậu có biết nó ở đâu không? — Mình chịu thôi."
            )
        ),
        registerComparisonVi = "Nắm bộ từ ngắn 'mut, et, ku, vaik, sit, ni, eiks, ei oo, en tiiä' giúp bạn bắt kịp tốc độ nói tự nhiên của người Phần Lan, đồng thời tránh chép nhầm chúng sang bài viết học thuật.",
        registerPairs = listOf(
            "En tiedä, mutta se ei ole mahdollista." to "En mä tiiä, mut se ei oo mahollist.",
            "Hän sanoi, että tulee myöhemmin." to "Se sano, et tulee myöhemmin.",
            "En voinut tulla, koska olin sairas." to "En voinu tulla, ku olin kipee.",
            "Eikö niin, että tämä on helppoa?" to "Eiks nii, et tää on helppoo?"
        ),
        memoryTipDetailedVi = "6 mảnh ghép tốc độ cao: mut (nhưng), et (rằng), ku (khi/vì/hơn), vaik (dù), sit (rồi), ni (vậy). Và khi phản xạ phủ định, hãy thử nói 'En mä tiiä' hay 'Ei se haittaa' — chuẩn bản xứ ngay!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Trong câu 'Mä tuun kotiin, ku tää kurssi loppuu', chữ 'ku' tương ứng với từ văn viết nào?",
                answerFi = "kun (khi)",
                explanationVi = "Nối mệnh đề thời gian ('khi khóa học kết thúc') nên 'ku' = 'kun'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển câu văn nói sang văn viết chuẩn: 'Eiks me voida lähtee nyt, ku ei sada enää?'",
                answerFi = "Emmekö me voi lähteä nyt, kun ei sada enää?",
                explanationVi = "eiks me voida → emmekö me voi, lähtee → lähteä, ku → kun/koska."
            ),
            GrammarSelfCheckItem(
                promptVi = "Nói câu 'Không sao đâu, mình không vội đâu' theo văn nói tự nhiên:",
                answerFi = "Ei se haittaa, ei mulla oo kiire.",
                explanationVi = "Đảo 'Ei se...' và 'ei mulla oo...' là cách nói cực kỳ tự nhiên ở Phần Lan."
            )
        )
    ),

    "puhekieli_taytesanat" to GrammarFormulaDetail(
        formulaId = "puhekieli_taytesanat",
        meaningAndUsageVi = """
            Tiểu từ đệm (täytesanat / diskurssipartikkelit) như niinku, tota, siis, no, joo, ai jaa, tosi, ihan, vaa(n), kai, vissiin là "chất bôi trơn" giúp cuộc trò chuyện tiếng Phần Lan tự nhiên, mềm mại và giàu sắc thái cảm xúc.
            Khi thi nói YKI, biết dùng đúng lúc 2–3 từ đệm lịch sự như 'No...', 'Siis...', 'Oikeastaan...', 'Tavallaan...' giúp bạn có thêm 1–2 giây suy nghĩ mà không bị im lặng gượng gạo. Tuy nhiên, không được lạm dụng lặp đi lặp lại một từ (nhất là 'niinku') và tuyệt đối không đưa vào văn viết trang trọng.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Mở đầu lượt nói & câu giờ tự nhiên (No, Tota, Oikeastaan)",
                "'No...' (À thì / Nào... — mở đầu câu trả lời), 'Tota / Tuota...' (À ờ... — đang tìm từ), 'Oikeastaan...' (Thực ra thì... — chỉnh lại hoặc nêu quan điểm nhẹ nhàng)."
            ),
            GrammarFormationStep(
                "Bước 2: Giải thích, làm rõ ý & giảm độ gắt (Siis, Niinku, Tavallaan)",
                "'Siis...' (Tức là / Ý là / Thật sự luôn), 'niinku' (kiểu như — dùng tiết chế!), 'tavallaan' (theo một nghĩa nào đó — làm dịu ý kiến cá nhân)."
            ),
            GrammarFormationStep(
                "Bước 3: Phản hồi người nghe (Joo, Juu, Niin, Ai jaa, Aivan, Just)",
                "'Joo / Juu' (Ừ / Vâng), 'Niin' (Đúng vậy), 'Ai jaa' (À thế à!), 'Aivan / Just' (Chính xác / Đúng rồi đấy), 'Ei kai' (Chắc không đâu / Thật hả?)."
            ),
            GrammarFormationStep(
                "Bước 4: Từ tăng/giảm mức độ & phỏng đoán (Tosi, Ihan, Vaan, Kai, Vissiin)",
                "'tosi' (rất), 'ihan' (khá / hoàn toàn — CHÚ Ý: 'ihan hyvä' = khá ổn!), 'vaa(n)' (chỉ / thôi — từ 'vain'), 'kai / vissiin' (chắc là / hình như)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Từ điển tiểu từ đệm giao tiếp thông dụng",
                headers = listOf("Từ đệm", "Nghĩa / Sắc thái", "Mức độ phù hợp YKI Nói"),
                rows = listOf(
                    listOf("no", "à thì, nào, thế...", "Rất tốt để mở đầu câu"),
                    listOf("siis", "tức là, ý mình là", "Rất tốt để giải thích lại"),
                    listOf("oikeastaan", "thực ra thì", "Rất tốt, dùng được cả bán trang trọng"),
                    listOf("tavallaan", "theo một cách nào đó", "Tốt, giúp lập luận mềm hơn"),
                    listOf("tota / tuota", "à ờ thì...", "Dùng ít khi đang nghĩ từ"),
                    listOf("niinku", "kiểu như là", "Hạn chế lặp nhiều!"),
                    listOf("joo / juu / aivan", "ừ / vâng / chính xác", "Tự nhiên khi đối thoại"),
                    listOf("ai jaa", "à thế à!", "Phản hồi khi nghe tin mới"),
                    listOf("kai / vissiin", "chắc là / hình như", "Tốt để diễn đạt phỏng đoán")
                )
            )
        ),
        exceptionsVi = listOf(
            "Bẫy nghĩa văn hóa với 'ihan': Trong tiếng Phần Lan, 'ihan hyvä' KHÔNG phải 'rất ngon/tuyệt vời' mà thường là 'khá ổn / cũng được' (trừ khi nhấn mạnh vào tính từ cực đoan như 'ihan mahtava' = cực kỳ tuyệt vời!). Muốn khen thật lòng hãy dùng 'tosi hyvä' hoặc 'todella hyvä'.",
            "'Joo' có thể nghe hơi thân mật quá khi nói chuyện với người phỏng vấn rất trang trọng — lúc đó xen kẽ 'kyllä', 'niin', 'aivan' sẽ lịch sự hơn.",
            "Chữ 'vaan' trong văn nói vừa có nghĩa 'chỉ / cứ' (thay cho 'vain': 'Mä vaan katson' = Mình chỉ xem thôi), vừa giữ nghĩa liên từ 'mà là' của văn viết ('ei kahvia vaan teetä')."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**No**, mun mielestä tää on **ihan** hyvä idea.", "À thì, theo mình đây là một ý tưởng khá ổn đấy.", "'no' mở câu, 'ihan hyvä' = khá ổn."),
            GrammarRichExample("Dễ", "**Ai jaa**, sä oot muuttanu Tampereelle!", "À thế à, cậu đã chuyển tới Tampere rồi cơ à!", "'ai jaa' bày tỏ sự bất ngờ nhẹ."),
            GrammarRichExample("Trung bình", "**Siis** mä tarkoitin, et me voidaan siirtää tapaamista.", "Ý mình là tụi mình có thể dời lịch hẹn đấy.", "'siis' để giải thích làm rõ."),
            GrammarRichExample("Trung bình", "Mä tulin **vaan** moikkaamaan sua nopeesti.", "Mình chỉ ghé chào cậu một lát thôi.", "vaan = vain (chỉ)."),
            GrammarRichExample("Khó", "**Oikeastaan** se projekti oli **tavallaan** helpompi ku mä pelkäsin.", "Thực ra dự án đó theo một nghĩa nào đó còn dễ hơn mình lo.", "Rất hay cho phần nói B1–B2 YKI."),
            GrammarRichExample("Khó", "**Tota**, se kauppa on **vissiin** jo kiinni, mut käydään **kai** tarkistamassa.", "À ờ, cửa hàng đó hình như đóng cửa rồi, nhưng chắc cứ ghé xem thử đi.", "tota (ngập ngừng), vissiin/kai (phỏng đoán).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Se on niinku tosi niinku hyvä niinku kaupunki.",
                rightFi = "Se on oikeastaan tosi viihtyisä ja rauhallinen kaupunki.",
                reasonVi = "Lạm dụng 'niinku' liên tục trong một câu làm bài nói mất mạch lạc và thiếu chuyên nghiệp."
            ),
            GrammarMistakeItem(
                wrongFi = "No siis mielestäni julkinen liikenne on tosi tärkeää.",
                rightFi = "Mielestäni julkinen liikenne on erittäin tärkeää.",
                reasonVi = "Trong bài viết luận YKI, không dùng từ đệm văn nói ('no', 'siis', 'tosi', 'niinku'); dùng từ nối chuẩn và 'erittäin / todella'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "ihan hyvä (khá ổn) vs. tosi hyvä (rất tốt)",
                differenceVi = "'ihan' đi với tính từ trung tính (hyvä, ok, kiva) mang nghĩa nhẹ 'cũng khá...'; 'tosi' mang nghĩa nhấn mạnh rõ 'rất / cực kỳ'.",
                exampleFi = "Ruoka oli ihan hyvää. ↔ Ruoka oli tosi hyvää!",
                exampleVi = "Đồ ăn cũng khá ổn. ↔ Đồ ăn ngon lắm luôn!"
            )
        ),
        registerComparisonVi = "Tiểu từ đệm thuộc hoàn toàn về ngôn ngữ nói. Trong bài thi nói YKI, dùng tự nhiên 'no, siis, oikeastaan, tavallaan' giúp bạn đạt điểm trôi chảy (sujuvuus), nhưng khi chuyển sang bài viết trang trọng thì loại bỏ hoàn toàn.",
        registerPairs = listOf(
            "Todellakin / Kyllä." to "Joo / Aivan / Just niin.",
            "Tarkoitan, että..." to "Siis mä tarkotin, et...",
            "Luultavasti hän tulee pian." to "Se tulee vissiin / kai kohta.",
            "Tämä on erittäin mielenkiintoista." to "Tää on tosi mielenkiintost."
        ),
        memoryTipDetailedVi = "Bộ tứ vàng cho bài thi nói YKI không bị bí lời: 'No...' (mở câu), 'Oikeastaan...' (thực ra), 'Siis...' (ý là), 'Tavallaan...' (theo một nghĩa nào đó). Tránh lặp 'niinku' quá 1 lần!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Người bạn Phần Lan khen món bạn nấu là 'Ihan hyvää' so với 'Tosi hyvää!' — câu nào khen nhiệt tình hơn?",
                answerFi = "Tosi hyvää!",
                explanationVi = "'tosi hyvää' = rất ngon; 'ihan hyvää' thường mang nghĩa nhẹ 'cũng khá ổn'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Từ đệm nào tự nhiên nhất khi bạn muốn giải thích lại ý mình vừa nói ('Ý mình là...')?",
                answerFi = "Siis...",
                explanationVi = "'Siis' dùng để diễn đạt 'tức là / ý mình là...'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Câu 'Se on vissiin jo kotona' mang nghĩa gì?",
                answerFi = "Hình như / chắc là bạn ấy đã về tới nhà rồi.",
                explanationVi = "'vissiin' là từ văn nói chỉ sự phỏng đoán (giống luultavasti / kai)."
            )
        )
    ),

    "sanajarjestys_perus" to GrammarFormulaDetail(
        formulaId = "sanajarjestys_perus",
        meaningAndUsageVi = """
            Tiếng Phần Lan có trật tự từ linh hoạt hơn tiếng Anh và tiếng Việt rất nhiều nhờ hệ thống 15 cách (sijamuodot) đánh dấu rõ vai trò từng từ. Tuy nhiên, linh hoạt KHÔNG có nghĩa là xếp tùy tiện!
            Nguyên tắc vàng của trật tự từ tiếng Phần Lan là: THÔNG TIN CŨ / ĐÃ BIẾT (teema) đặt đầu câu → THÔNG TIN MỚI / MUỐN NHẤN (reema) đặt cuối câu. Trong câu kể trung tính, trật tự mặc định là Chủ ngữ – Động từ – Tân ngữ (S–V–O).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Trật tự trung tính (S – V – O – Cách thức – Địa điểm – Thời gian)",
                "Câu kể bình thường đặt chủ ngữ trước động từ: 'Minä luen kirjaa kotona illalla.' (Tôi đọc sách ở nhà vào buổi tối). Trong câu trần thuật thông thường, động từ đứng sau chủ ngữ."
            ),
            GrammarFormationStep(
                "Bước 2: Đặt thời gian/địa điểm lên đầu KHÔNG gây đảo động từ (khác tiếng Thụy Điển/Đức!)",
                "Rất nhiều người học hay đảo nhầm theo tiếng Thụy Điển/Đức. Trong tiếng Phần Lan, khi đưa trạng ngữ thời gian/địa điểm lên đầu câu chủ động, ta VẪN GIỮ S–V: 'Huomenna minä menen töihin' (hoặc bỏ minä: 'Huomenna menen töihin'), KHÔNG phải *Huomenna menen minä töihin."
            ),
            GrammarFormationStep(
                "Bước 3: Đảo V–S trong 3 trường hợp chuẩn",
                "(1) Câu tồn tại (Pöydällä on kirja); (2) Câu sở hữu (Minulla on auto); (3) Câu dẫn lời nói trực tiếp ('Tulen pian', sanoi Liisa)."
            ),
            GrammarFormationStep(
                "Bước 4: Đảo tân ngữ/trạng ngữ lên đầu để nhấn mạnh tương phản",
                "Đưa yếu tố muốn nhấn lên ngay đầu câu: 'Kahvia minä juon, en teetä.' (Cà phê tôi mới uống, chứ không uống trà); 'Suomea hän puhuu hyvin, mutta ruotsia hän ei osaa.'"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "So sánh thay đổi nghĩa theo trật tự từ",
                headers = listOf("Câu tiếng Phần Lan", "Thông tin cũ → mới", "Nghĩa chính xác"),
                rows = listOf(
                    listOf("Kirja on pöydällä.", "Cuốn sách → ở trên bàn", "Cuốn sách (đã biết) đang ở trên bàn."),
                    listOf("Pöydällä on kirja.", "Trên bàn → một cuốn sách", "Trên bàn có một cuốn sách (tin mới)."),
                    listOf("Pekka osti auton.", "Pekka → mua xe", "Pekka đã mua một chiếc xe (trung tính)."),
                    listOf("Auton osti Pekka.", "Chiếc xe → người mua là Pekka", "Người mua chiếc xe đó chính là Pekka."),
                    listOf("Huomenna minä lähden.", "Ngày mai → tôi đi", "Ngày mai tôi sẽ đi (KHÔNG đảo V–S!)."),
                    listOf("Kahvia en juo.", "Cà phê → tôi không uống", "Riêng cà phê thì tôi không uống.")
                )
            )
        ),
        exceptionsVi = listOf(
            "Vì tiếng Phần Lan không có mạo từ 'a/the', trật tự từ chính là công cụ thay thế cho 'a' và 'the': 'Mies tuli sisään' (Người đàn ông [the man] bước vào) ↔ 'Sisään tuli mies' (Có một người đàn ông [a man] bước vào).",
            "Trạng từ tần suất như 'aina, usein, joskus, harvoin, yleensä, jo, vielä, myös' thường đứng NGAY SAU động từ chia (hoặc trước động từ chính): 'Juon aina kahvia aamulla', 'Hän ei ole vielä tullut'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Minä opiskelen suomea** joka päivä.", "Tôi học tiếng Phần Lan mỗi ngày.", "Trật tự trung tính S–V–O–Thời gian."),
            GrammarRichExample("Dễ", "**Huomenna minä matkustan** junalla Ouluun.", "Ngày mai tôi sẽ đi tàu tới Oulu.", "Thời gian lên đầu vẫn giữ S–V (minä matkustan)."),
            GrammarRichExample("Trung bình", "**Kissa on** sängyllä, mutta **lattialla on** koira.", "Con mèo (đã biết) ở trên giường, còn trên sàn có một con chó.", "Đối chiếu chủ ngữ xác định vs. câu tồn tại."),
            GrammarRichExample("Trung bình", "En juo **kahvia**, mutta **teetä juon** mielelläni.", "Tôi không uống cà phê, nhưng trà thì tôi rất thích uống.", "Đưa 'teetä' lên đầu để nhấn mạnh tương phản."),
            GrammarRichExample("Khó", "Tämän kakun **leipoi isoäitini**.", "Chiếc bánh này là do bà ngoại tôi nướng đấy.", "O–V–S nhấn mạnh người thực hiện ở cuối câu."),
            GrammarRichExample("Khó", "«Olen heti valmis», **vastasi Mikko** hymyillen.", "«Tôi sẵn sàng ngay đây», Mikko mỉm cười đáp.", "Câu dẫn lời nói trực tiếp đảo động từ 'vastasi' trước chủ ngữ.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Eilen kävin minä kaupassa.",
                rightFi = "Eilen minä kävin kaupassa.",
                reasonVi = "Tiếng Phần Lan KHÔNG có luật V2 như tiếng Thụy Điển/Đức! Đưa 'eilen' lên đầu vẫn giữ 'minä kävin' (hoặc bỏ hẳn 'minä' thành 'Eilen kävin kaupassa')."
            ),
            GrammarMistakeItem(
                wrongFi = "Kissa on huoneessa.",
                rightFi = "Huoneessa on kissa.",
                reasonVi = "Khi muốn giới thiệu thông tin mới ('Trong phòng có một con mèo'), phải đặt địa điểm lên đầu. 'Kissa on huoneessa' mang nghĩa 'con mèo (đã biết) đang ở trong phòng'."
            ),
            GrammarMistakeItem(
                wrongFi = "Minä en vielä ole lukenut kirjaa.",
                rightFi = "Minä en ole vielä lukenut kirjaa.",
                reasonVi = "Trạng từ 'vielä, koskaan, aina' thường đặt sau trợ động từ 'ole', không chen vào giữa 'en' và 'ole'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Câu thường (S–V–O) vs. Câu tồn tại (Địa điểm–V–S)",
                differenceVi = "Câu thường nói về vị trí/hành động của chủ ngữ đã biết; câu tồn tại giới thiệu cái gì đang hiện diện ở một nơi nào đó.",
                exampleFi = "Avain on pöydällä. ↔ Pöydällä on avain.",
                exampleVi = "Chiếc chìa khóa ở trên bàn. ↔ Trên bàn có một chiếc chìa khóa."
            )
        ),
        registerComparisonVi = "Nguyên tắc 'thông tin cũ trước – thông tin mới sau' áp dụng cho cả văn viết lẫn văn nói. Trong văn nói, người ta dùng thêm ngữ điệu nhấn giọng; còn trong văn viết YKI, trật tự từ chính là cách duy nhất để thể hiện rõ điểm nhấn và mạch liên kết giữa các câu.",
        registerPairs = listOf(
            "Huomenna minä menen töihin." to "Huomenna mä meen töihin.",
            "Tämän elokuvan ohjasi Kaurismäki." to "Tän leffan ohjas Kaurismäki.",
            "Hän ei ole vielä tullut." to "Se ei oo vielä tullu."
        ),
        memoryTipDetailedVi = "Hai quy tắc vàng trật tự từ Phần Lan: (1) Đã biết → Đầu câu, Mới tinh → Cuối câu; (2) Đưa 'Huomenna / Suomessa' lên đầu KHÔNG đảo động từ trước chủ ngữ ('Huomenna minä menen' hoặc 'Huomenna menen')!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Sửa lỗi trật tự từ trong câu: 'Ensi viikolla aloitan minä uuden työn.'",
                answerFi = "Ensi viikolla minä aloitan uuden työn. (hoặc: Ensi viikolla aloitan uuden työn.)",
                explanationVi = "Tiếng Phần Lan không đảo V–S khi trạng ngữ thời gian đứng đầu câu."
            ),
            GrammarSelfCheckItem(
                promptVi = "Dịch sang tiếng Phần Lan câu 'Trong vườn có một cây táo' (thông tin mới):",
                answerFi = "Puutarhassa on omenapuu.",
                explanationVi = "Đặt địa điểm 'Puutarhassa' (bối cảnh) lên đầu và thông tin mới 'omenapuu' ra cuối."
            ),
            GrammarSelfCheckItem(
                promptVi = "Câu 'Auton pesi Antti' khác gì về sắc thái so với 'Antti pesi auton'?",
                answerFi = "'Auton pesi Antti' nhấn mạnh người rửa xe chính là Antti (chứ không phải người khác).",
                explanationVi = "Thông tin mới/trọng tâm ('Antti') được đẩy ra cuối câu."
            )
        )
    ),

    "eksistentiaalilause" to GrammarFormulaDetail(
        formulaId = "eksistentiaalilause",
        meaningAndUsageVi = """
            Câu tồn tại (eksistentiaalilause) dùng để nói "Ở nơi X có / không có cái gì" — tương đương với "There is / There are" trong tiếng Anh.
            Đây là cấu trúc có 3 quy tắc ngữ pháp cực kỳ chặt chẽ mà người học tiếng Phần Lan BẮT BUỘC phải thuộc lòng: (1) Địa điểm đứng đầu, (2) Động từ LUÔN chia ngôi 3 số ít (on / oli / ei ole — KHÔNG BAO GIỜ dùng ovat!), và (3) Chủ ngữ đứng cuối chia theo Nominatiivi hay Partitiivi tùy đếm được/số lượng/phủ định.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Đặt địa điểm ở ĐẦU câu (Inessiivi -ssa, Adessiivi -lla, hoặc trạng từ täällä/siellä)",
                "Pöydällä..., Suomessa..., Jääkaapissa..., Kaupungissa..., Täällä..."
            ),
            GrammarFormationStep(
                "Bước 2: Đặt động từ luôn ở NGÔI 3 SỐ ÍT",
                "Thường là 'olla' (on, oli, on ollut, ei ole, ei ollut), ngoài ra còn có các động từ xuất hiện/tồn tại khác như 'tulee, näkyy, kasvaa, asuu, syntyy': 'Metsässä kasvaa sieniä' (Trong rừng có nấm mọc)."
            ),
            GrammarFormationStep(
                "Bước 3: Chọn cách của danh từ đứng cuối trong câu KHẲNG ĐỊNH",
                "• 1 vật đếm được → Nominatiivi số ít: Pöydällä on kirja.\n• Chất không đếm được → Partitiivi số ít: Lasissa on vettä.\n• Nhiều vật (số lượng không xác định) → Partitiivi số nhiều: Kadulla on autoja / Puistossa on ihmisiä.\n• Cặp/bộ luôn ở số nhiều (sakset, housut, häät) → Nominatiivi số nhiều: Pöydällä on sakset."
            ),
            GrammarFormationStep(
                "Bước 4: Chuyển sang PHỦ ĐỊNH — TẤT CẢ danh từ chuyển về Partitiivi!",
                "Trong câu tồn tại phủ định, kể cả 1 vật đếm được cũng đổi sang Partitiivi: Pöydällä on kirja → Pöydällä ei ole kirjaa! | Jääkaapissa ei ole maitoa. | Kadulla ei ole autoja."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng công thức 4 dạng Câu tồn tại (Động từ LUÔN là on / ei ole!)",
                headers = listOf("Loại danh từ", "Khẳng định (+)", "Phủ định (-)", "Cách danh từ"),
                rows = listOf(
                    listOf("1 vật đếm được", "Pöydällä on kirja.", "Pöydällä ei ole kirjaa.", "Nom. sg. → Part. sg."),
                    listOf("Không đếm được", "Kupissa on kahvia.", "Kupissa ei ole kahvia.", "Part. sg. → Part. sg."),
                    listOf("Số nhiều không định lượng", "Kadulla on autoja.", "Kadulla ei ole autoja.", "Part. pl. → Part. pl."),
                    listOf("Cặp/bộ cố định", "Pöydällä on sakset.", "Pöydällä ei ole saksia.", "Nom. pl. → Part. pl."),
                    listOf("Quá khứ", "Puistossa oli lapsia.", "Puistossa ei ollut lapsia.", "oli / ei ollut (số ít!)")
                ),
                footnoteVi = "KHÔNG BAO GIỜ viết 'Kadulla ovat autoja' hay 'Puistossa olivat lapsia'!"
            )
        ),
        exceptionsVi = listOf(
            "Dù danh từ là cặp số nhiều như 'sakset' (cái kéo) hay 'silmälasit' (kính mắt), trong câu tồn tại động từ VẪN là số ít: 'Pöydällä on silmälasit' (Trên bàn có một cặp kính).",
            "Các động từ ngoài 'olla' cũng tạo câu tồn tại với động từ số ít: 'Kurssille tuli paljon uusia opiskelijoita' (Có nhiều học viên mới đến khóa học), 'Taivaalla näkyy tähtiä' (Trên trời thấy nhiều sao).",
            "Khi có từ chỉ số lượng cụ thể (paljon, vähän, kaksi, kolme), động từ vẫn là 'on': 'Huoneessa on kaksi tuolia ja paljon kirjoja'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Pöydällä on** tietokone ja kahvikuppi.", "Trên bàn có một chiếc máy tính và một tách cà phê.", "Khẳng định 1 vật đếm được → Nominatiivi."),
            GrammarRichExample("Dễ", "**Jääkaapissa ei ole** maitoa eikä voita.", "Trong tủ lạnh không có sữa và cũng không có bơ.", "Phủ định → Partitiivi (maitoa, voita)."),
            GrammarRichExample("Trung bình", "**Suomessa on** tuhansia järviä ja paljon metsiä.", "Ở Phần Lan có hàng nghìn hồ nước và rất nhiều rừng.", "Động từ LUÔN là 'on' dù danh từ là số nhiều!"),
            GrammarRichExample("Trung bình", "**Tässä kaupungissa ei ole** vielä raitiovaunua.", "Ở thành phố này vẫn chưa có tàu điện mặt đất.", "Phủ định 1 vật đếm được → Partitiivi (raitiovaunua)."),
            GrammarRichExample("Khó", "Eilen **konsertissa oli** satoja innokkaita katsojia.", "Hôm qua ở buổi hòa nhạc có hàng trăm khán giả hào hứng.", "Quá khứ câu tồn tại dùng 'oli' (không phải olivat)."),
            GrammarRichExample("Khó", "**Metsässä kasvaa** syksyllä paljon mustikoita ja sieniä.", "Vào mùa thu trong rừng mọc rất nhiều việt quất và nấm.", "Động từ 'kasvaa' chia ngôi 3 số ít trong câu tồn tại.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Puistossa ovat paljon lapsia.",
                rightFi = "Puistossa on paljon lapsia.",
                reasonVi = "Câu tồn tại luôn dùng động từ ngôi 3 SỐ ÍT 'on', không bao giờ chia số nhiều 'ovat'!"
            ),
            GrammarMistakeItem(
                wrongFi = "Huoneessa ei ole ikkuna.",
                rightFi = "Huoneessa ei ole ikkunaa.",
                reasonVi = "Trong câu tồn tại phủ định, danh từ đếm được số ít BẮT BUỘC chuyển sang Partitiivi (ikkuna → ikkunaa)."
            ),
            GrammarMistakeItem(
                wrongFi = "Kirjastossa on kirjat.",
                rightFi = "Kirjastossa on kirjoja.",
                reasonVi = "Nói 'trong thư viện có nhiều sách (không xác định)' phải dùng Partitiivi số nhiều 'kirjoja'. Nếu muốn nói 'những cuốn sách đó ở thư viện' thì đảo lại: 'Kirjat ovat kirjastossa'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Autot ovat kadulla (chủ ngữ xác định) vs. Kadulla on autoja (câu tồn tại)",
                differenceVi = "Khi chủ ngữ xác định đứng đầu (Autot), động từ chia SỐ NHIỀU (ovat). Khi địa điểm đứng đầu giới thiệu sự tồn tại (Kadulla), động từ chia SỐ ÍT (on) và danh từ ở Partitiivi (autoja).",
                exampleFi = "Lapset ovat pihalla. ↔ Pihalla on lapsia.",
                exampleVi = "Các con (đã biết) đang ở ngoài sân. ↔ Ngoài sân có mấy đứa trẻ."
            )
        ),
        registerComparisonVi = "Câu tồn tại giống hệt nhau về cấu trúc giữa văn viết và văn nói (chỉ khác phát âm: 'Jääkaapis ei oo maitoo' ↔ 'Jääkaapissa ei ole maitoa'). Lưu ý: đừng nhầm động từ 'on' ở câu tồn tại với lỗi văn nói — 'Kadulla on autoja' là 100% chuẩn văn viết kirjakieli!",
        registerPairs = listOf(
            "Jääkaapissa ei ole maitoa." to "Jääkaapis ei oo maitoo.",
            "Kaupungissa on paljon ihmisiä." to "Kaupungis on paljon ihmisii.",
            "Pöydällä ei ollut yhtään kirjaa." to "Pöydäl ei ollu yhtään kirjaa."
        ),
        memoryTipDetailedVi = "Thần chú 3 bất biến của Câu tồn tại: (1) Địa điểm đi trước, (2) Động từ LUÔN là 'on / oli / ei ole' (cấm dùng ovat!), (3) Phủ định → 100% Partitiivi!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Điền động từ 'olla' và dạng đúng của 'opiskelija' (số nhiều): 'Kurssilla ___ paljon ___.'",
                answerFi = "on, opiskelijoita",
                explanationVi = "Câu tồn tại dùng ngôi 3 số ít 'on' + Partitiivi số nhiều 'opiskelijoita'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển câu sau sang phủ định: 'Asunnossa on parveke.'",
                answerFi = "Asunnossa ei ole parveketta.",
                explanationVi = "Phủ định câu tồn tại chuyển 'parveke' sang Partitiivi số ít 'parveketta'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn câu đúng nghĩa 'Trên bàn có hai cái cốc': 'Pöydällä ovat kaksi kuppia' hay 'Pöydällä on kaksi kuppia'?",
                answerFi = "Pöydällä on kaksi kuppia.",
                explanationVi = "Cả câu tồn tại lẫn số từ 'kaksi' đều đòi động từ ngôi 3 số ít 'on'."
            )
        )
    ),

    "liitepartikkeli_ko" to GrammarFormulaDetail(
        formulaId = "liitepartikkeli_ko",
        meaningAndUsageVi = """
            Hậu tố -ko / -kö dùng để tạo câu hỏi Có/Không (vaihtoehtokysymys) trong tiếng Phần Lan mà không cần dùng trợ động từ như 'Do/Does' trong tiếng Anh.
            Đặc biệt, -ko/-kö có khả năng NHẤN MẠNH cực linh hoạt: gắn vào động từ là hỏi bình thường ('Asutko Helsingissä?'), gắn vào bất kỳ từ nào khác đưa lên đầu câu là hỏi xoáy vào đúng thông tin đó ('Helsingissäkö asut?' = Có phải ở HELSINKI bạn sống không?).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Chọn đúng hậu tố theo hòa âm nguyên âm",
                "• Có a, o, u → gắn -ko (asutko, onko, haluatko, talossako).\n• Có ä, ö, y hoặc chỉ có i, e → gắn -kö (tiedätkö, menetkö, syötkö, sinäkö, eikö)."
            ),
            GrammarFormationStep(
                "Bước 2: Đặt từ mang -ko/-kö ở vị trí ĐẦU TIÊN của câu",
                "Câu hỏi thường đưa động từ chia ngôi lên đầu: 'Sinä puhut suomea.' → 'Puhutko (sinä) suomea?' | Câu phủ định gắn vào động từ phủ định: 'Etkö (sinä) tule?' (Bạn không đến à?)."
            ),
            GrammarFormationStep(
                "Bước 3: Hỏi nhấn mạnh vào một thành phần cụ thể",
                "Đưa từ muốn xác minh lên đầu câu rồi gắn -ko/-kö: 'Huomennako tentti on?' (Có phải NGÀY MAI thi không?), 'Kahviako sinä juot?' (Bạn đang uống CÀ PHÊ à?)."
            ),
            GrammarFormationStep(
                "Bước 4: Cách trả lời chuẩn bản xứ — lặp lại ĐỘNG TỪ!",
                "Tiếng Phần Lan trả lời câu hỏi -ko/-kö bằng cách lặp lại đúng động từ (ở ngôi trả lời) thay vì chỉ nói 'Kyllä / Ei': 'Asutko Suomessa?' → 'Asun.' (Có) / 'En asu.' (Không)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Các dạng câu hỏi -ko/-kö và cách trả lời chuẩn",
                headers = listOf("Câu hỏi (-ko/-kö)", "Trả lời Có", "Trả lời Không", "Nghĩa"),
                rows = listOf(
                    listOf("Puhutko suomea?", "Puhun. (Kyllä puhun.)", "En puhu. / En.", "Bạn nói tiếng Phần không?"),
                    listOf("Onko sinulla auto?", "On. (Minulla on.)", "Ei ole. / Ei.", "Bạn có ô tô không?"),
                    listOf("Menetkö huomenna töihin?", "Menen.", "En mene.", "Mai bạn đi làm không?"),
                    listOf("Etkö pidä kahvista?", "En pidä. (đồng ý là không)", "Pidän kyllä! (phản bác)", "Bạn không thích cà phê à?"),
                    listOf("Helsingissäkö asut?", "Helsingissä.", "En, vaan Espoossa.", "Có phải bạn sống ở Helsinki?"),
                    listOf("Tuliko hän jo?", "Tuli.", "Ei tullut.", "Anh ấy đã đến chưa?")
                ),
                footnoteVi = "Chú ý câu hỏi phủ định 'Etkö...?': trả lời 'En' = đúng, tôi KHÔNG thích; trả lời 'Pidän kyllä / Kyllä pidän' = không đâu, tôi CÓ thích!"
            )
        ),
        exceptionsVi = listOf(
            "Không gắn -ko/-kö vào từ đã là từ để hỏi (mikä, missä, milloin...) trong câu hỏi thông thường! Chỉ gắn (như 'Missäkö?' = Ở đâu cơ à?) khi lặp lại câu hỏi của người khác để suy nghĩ hoặc ngạc nhiên.",
            "Hậu tố -ko/-kö cũng bắt buộc dùng trong câu hỏi gián tiếp Có/Không (epäsuora kysymys): 'En tiedä, tuleeko hän' (Tôi không biết anh ấy có đến không) — KHÔNG dùng 'jos'!",
            "Gắn -ko/-kö KHÔNG bao giờ gây biến đổi K-P-T cho từ phía trước (tule + ko → tuleeko, on + ko → onko)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Asutko** sinä lähellä keskustaa?", "Bạn có sống gần trung tâm không?", "Câu hỏi thường: đưa động từ lên đầu + -ko."),
            GrammarRichExample("Dễ", "**Onko** sinulla hetki aikaa?", "Bạn có chút thời gian không?", "Hỏi sở hữu dùng 'Onko sinulla...'."),
            GrammarRichExample("Trung bình", "**Etkö** todella muista minua?", "Bạn thực sự không nhớ tôi sao?", "Hỏi phủ định gắn -kö vào động từ phủ định 'et'."),
            GrammarRichExample("Trung bình", "**Huomennako** uusi kurssi jo alkaa?", "Có phải ngày mai khóa học mới đã bắt đầu rồi không?", "Gắn -ko vào 'huomenna' để nhấn mạnh thời điểm."),
            GrammarRichExample("Khó", "Haluatko juoda kahvia **vai** teetä?", "Bạn muốn uống cà phê hay trà?", "Trong câu hỏi lựa chọn hai vế, dùng 'vai' (không phải 'tai')."),
            GrammarRichExample("Khó", "Voitko tarkistaa, **ovatko** liput vielä saatavilla?", "Bạn có thể kiểm tra xem vé còn bán không?", "Dùng -ko trong câu hỏi gián tiếp.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Sinä puhutko suomea?",
                rightFi = "Puhutko sinä suomea?",
                reasonVi = "Từ gắn -ko/-kö BẮT BUỘC đứng ĐẦU câu hỏi, không đứng sau chủ ngữ."
            ),
            GrammarMistakeItem(
                wrongFi = "Menetko kotiin nyt?",
                rightFi = "Menetkö kotiin nyt?",
                reasonVi = "'menet' chỉ chứa nguyên âm trung tính 'e' (không có a/o/u) nên phải chọn hậu tố nguyên âm trước '-kö'."
            ),
            GrammarMistakeItem(
                wrongFi = "Missäkö sinä asut?",
                rightFi = "Missä sinä asut?",
                reasonVi = "Khi hỏi địa chỉ bình thường, câu đã có từ để hỏi 'missä' nên không gắn thêm '-kö' (chỉ dùng 'Missäkö?' khi hỏi vặn lại câu của người khác)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Puhutko sinä suomea? vs. Sinäkö puhut suomea?",
                differenceVi = "Gắn vào động từ hỏi hành động chung ('Bạn có nói tiếng Phần không?'); gắn vào 'sinä' hỏi nhấn mạnh chủ thể ('Có phải CHÍNH BẠN là người nói tiếng Phần không?').",
                exampleFi = "Tuletko huomenna? ↔ Huomennako tulet?",
                exampleVi = "Mai bạn có đến không? ↔ Có phải NGÀY MAI bạn đến không?"
            )
        ),
        registerComparisonVi = "Trong văn viết luôn giữ nguyên -ko/-kö ở đầu câu; trong văn nói -ko/-kö rút gọn thành -ks (Onks? Tuuks? Voiks? Eiks?) và câu trả lời hay dùng 'Joo / En / On / Ei oo'.",
        registerPairs = listOf(
            "Oletko jo syönyt?" to "Ooksä jo syöny?",
            "Onko tämä vapaana?" to "Onks tää vapaa?",
            "Etkö tulekaan mukaan?" to "Etkö sä tuukaan mukaan?"
        ),
        memoryTipDetailedVi = "Muốn hỏi Có/Không: kéo từ cần hỏi lên ĐẦU câu + dán -ko/-kö (hòa âm: có a/o/u → -ko, còn lại → -kö). Trả lời: nhại lại đúng động từ!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Tạo câu hỏi nhấn mạnh từ 'junalla' cho câu: 'Hän matkustaa junalla Tampereelle.'",
                answerFi = "Junallako hän matkustaa Tampereelle?",
                explanationVi = "Đưa 'junalla' lên đầu câu và gắn -ko (vì có u, a)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Gắn đúng -ko hoặc -kö cho các từ: 'tiedät', 'teet', 'tulee', 'syöt'.",
                answerFi = "tiedätkö, teetkö, tuleeko, syötkö",
                explanationVi = "tiedät (ä→kö), teet (chỉ có e→kö), tulee (u→ko), syöt (y,ö→kö)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Trả lời ngắn khẳng định và phủ định kiểu bản xứ cho câu 'Kävitkö eilen uimassa?'",
                answerFi = "Kävin. / En käynyt.",
                explanationVi = "Lặp lại động từ quá khứ ở ngôi 'minä'."
            )
        )
    ),

    "liitepartikkeli_kin_kaan" to GrammarFormulaDetail(
        formulaId = "liitepartikkeli_kin_kaan",
        meaningAndUsageVi = """
            Hậu tố -kin (cũng / thậm chí / hóa ra lại) và -kaan / -kään (cũng không / chẳng hề / hóa ra không) là cặp cực đối lập bắt buộc theo tính khẳng định hay phủ định của câu.
            Ngoài nghĩa "cũng / cũng không" khi gắn vào danh từ và đại từ, khi gắn vào ĐỘNG TỪ, -kin và -kaan/-kään còn diễn đạt sắc thái bất ngờ cực tinh tế của người Phần Lan: "hóa ra lại làm / hóa ra lại không làm như dự đoán".
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Chọn -kin (khẳng định) hay -kaan/-kään (phủ định)",
                "• Câu KHẲNG ĐỊNH → -kin (KHÔNG đổi theo hòa âm nguyên âm — luôn là -kin!: minäkin, hänkin, talokin).\n• Câu PHỦ ĐỊNH → -kaan (có a/o/u: talokaan, autokaan) / -kään (có ä/ö/y hoặc chỉ e/i: minäkään, hänkään, ei sekään)."
            ),
            GrammarFormationStep(
                "Bước 2: Gắn trực tiếp vào cuối từ cần nhấn (sau mọi đuôi cách và đuôi sở hữu)",
                "minä → minäkin / minäkään | Suomessa → Suomessakin / Suomessakaan | autoni → autonikin / autonikaan. Không gây biến đổi K-P-T!"
            ),
            GrammarFormationStep(
                "Bước 3: Gắn vào động từ để diễn đạt sự bất ngờ ('hóa ra lại...')",
                "Khẳng định: 'Hän tulikin!' (Hóa ra anh ấy lại đến thật — dù tưởng không đến!). Phủ định: 'Hän ei tullutkaan.' (Hóa ra anh ấy lại không đến — dù tưởng sẽ đến!)."
            ),
            GrammarFormationStep(
                "Bước 4: Cặp đại từ bất định đi theo cực khẳng định ↔ phủ định",
                "jokin (cái gì đó) ↔ mikään (chẳng cái gì) | joku (ai đó) ↔ kukaan (chẳng ai) | joskus (đôi khi) ↔ koskaan (chẳng bao giờ) | jossain (đâu đó) ↔ missään (chẳng ở đâu)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Đổi cực -kin (khẳng định) ↔ -kaan/-kään (phủ định)",
                headers = listOf("Khẳng định (-kin)", "Phủ định (-kaan/-kään)", "Nghĩa"),
                rows = listOf(
                    listOf("Minäkin tulen.", "Minäkään en tule.", "Tôi cũng đến / cũng không đến."),
                    listOf("Hänkin osaa suomea.", "Hänkään ei osaa suomea.", "Anh ấy cũng biết / cũng không biết."),
                    listOf("Täälläkin on kylmä.", "Täälläkään ei ole lämmin.", "Ở đây cũng lạnh / cũng không ấm."),
                    listOf("Hän tulikin!", "Hän ei tullutkaan.", "Hóa ra anh ấy lại đến / lại không đến."),
                    listOf("joku / jokin", "ei kukaan / ei mikään", "ai đó / cái gì đó ↔ không ai / không gì"),
                    listOf("joskus / jossain", "ei koskaan / ei missään", "đôi khi / đâu đó ↔ không bao giờ / không đâu")
                )
            )
        ),
        exceptionsVi = listOf(
            "Trong câu hỏi mang sắc thái nghi ngờ hoặc mong chờ câu trả lời 'không', dùng -kaan/-kään dù không có chữ 'ei': 'Tuleeko hän ollenkaan?' (Liệu anh ấy có đến không nữa?), 'Onko täällä ketään?' (Ở đây có ai không?).",
            "Không dùng đồng thời cả 'myös' và '-kin' trên cùng một từ (*Myös minäkin là lặp thừa — chọn 1 trong 2: 'Minäkin tulen' hoặc 'Myös minä tulen').",
            "Khi gắn vào động từ phủ định kết hợp liên từ, dùng dạng 'enkä minäkään / eikä hänkään': 'Hän ei tullut, enkä minäkään.'"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Minäkin** haluan oppia puhumaan sujuvaa suomea.", "Tôi cũng muốn học nói tiếng Phần Lan trôi chảy.", "Khẳng định → -kin (luôn là -kin)."),
            GrammarRichExample("Dễ", "**Minäkään** en tiedä vastausta tähän kysymykseen.", "Tôi cũng không biết câu trả lời cho câu hỏi này.", "Phủ định → -kään (vì minä có ä)."),
            GrammarRichExample("Trung bình", "En ole käynyt Lapissa **koskaan**, enkä **missään** Pohjois-Suomessa.", "Tôi chưa từng tới Lapland bao giờ, và cũng chưa tới đâu ở Bắc Phần Lan.", "Đại từ phủ định koskaan, missään."),
            GrammarRichExample("Trung bình", "Luulin, että sataa, mutta aurinko **paistoikin** koko päivän.", "Tôi tưởng trời sẽ mưa, nhưng hóa ra nắng lại chiếu suốt cả ngày.", "-kin gắn vào động từ diễn đạt kết quả ngược dự đoán."),
            GrammarRichExample("Khó", "Suunnitelma **ei toiminutkaan** niin helposti kuin luulimme.", "Hóa ra kế hoạch đã không vận hành dễ dàng như chúng tôi tưởng.", "-kaan gắn vào động từ phủ định 'toiminut'."),
            GrammarRichExample("Khó", "Kaupassa ei ollut **ketään**, eikä siellä myyty **yhtään** leipääkään.", "Trong cửa hàng chẳng có ai, và cũng chẳng bán nổi một ổ bánh mì nào.", "ketään (Part. của kukaan) và leipääkään.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Minäkin en pidä kylmästä säästä.",
                rightFi = "Minäkään en pidä kylmästä säästä.",
                reasonVi = "Câu phủ định BẮT BUỘC đổi -kin thành -kaan/-kään! Không bao giờ giữ -kin trong câu có 'en/et/ei'."
            ),
            GrammarMistakeItem(
                wrongFi = "Myös minäkin tulen juhliin.",
                rightFi = "Minäkin tulen juhliin.",
                reasonVi = "'myös' và '-kin' đều có nghĩa là 'cũng', ghép chung cả hai là lỗi lặp từ (chọn 'Minäkin tulen' hoặc 'Myös minä tulen')."
            ),
            GrammarMistakeItem(
                wrongFi = "En nähnyt ketäänkin siellä.",
                rightFi = "En nähnyt ketään siellä.",
                reasonVi = "'ketään' (Part. của kukaan) đã mang sẵn gốc phủ định '-kään/-ään', không gắn thêm '-kin'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "myös vs. -kin",
                differenceVi = "Nghĩa tương đương ('cũng'), nhưng '-kin' gắn liền vào từ (nghe tự nhiên và cô đọng hơn), còn 'myös' đứng tách phía trước từ đó. Sang phủ định, cả hai đều đổi thành '-kaan/-kään' (không nói *myös ei!).",
                exampleFi = "Myös hän tulee. = Hänkin tulee. | Hänkään ei tule.",
                exampleVi = "Anh ấy cũng đến. | Anh ấy cũng không đến."
            )
        ),
        registerComparisonVi = "Cả -kin và -kaan/-kään đều được dùng cực kỳ phổ biến trong cả văn viết lẫn văn nói. Trong văn nói, âm -n cuối đôi khi đọc nhẹ hoặc giữ nguyên (mäkin, mäkään, ei tullukkaan).",
        registerPairs = listOf(
            "Minäkin tulen mukaan." to "Mäkin tuun mukaan.",
            "Minäkään en ymmärrä." to "Mäkään en ymmärrä.",
            "Hän ei tullutkaan tänään." to "Se ei tullukaan tänään."
        ),
        memoryTipDetailedVi = "Bật công tắc cực câu: Câu DƯƠNG (+) bật '-kin' (1 dạng duy nhất, bất chấp hòa âm!); Câu ÂM (-) bật '-kaan/-kään' (có hòa âm!). Và cấm cặp đôi lặp 'myös ... -kin'!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang phủ định: 'Hänkin asuu Espoossa.'",
                answerFi = "Hänkään ei asu Espoossa.",
                explanationVi = "Khẳng định '-kin' đổi sang phủ định '-kään' (vì 'hän' có ä)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Điền -kin hoặc -kaan/-kään: 'Lähdin kotiin, koska bussi ei tullut___.'",
                answerFi = "tullutkaan",
                explanationVi = "Câu phủ định và từ 'tullut' có nguyên âm sau 'u' → '-kaan' (hóa ra xe buýt lại không tới)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang phủ định: 'Olen joskus käynyt jossain pohjoisessa.'",
                answerFi = "En ole koskaan käynyt missään pohjoisessa.",
                explanationVi = "joskus → koskaan, jossain → missään."
            )
        )
    )
)
