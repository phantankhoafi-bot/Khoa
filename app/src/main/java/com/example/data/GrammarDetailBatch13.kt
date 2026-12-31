package com.example.data

/**
 * Batch 13 of 16 (Formulas #97–#104):
 * Everyday Puhekieli — pronouns, me-passive, ne-singular, possessive drop, numbers, -ks questions, final drop, vowel assimilation.
 */
internal val grammarDetailBatch13: Map<String, GrammarFormulaDetail> = mapOf(
    "puhekieli_pronominit" to GrammarFormulaDetail(
        formulaId = "puhekieli_pronominit",
        meaningAndUsageVi = """
            Trong giao tiếp tiếng Phần Lan đời thường (puhekieli), hệ thống đại từ nhân xưng được rút ngắn gọn hẳn so với văn viết (kirjakieli): minä → mä, sinä → sä, hän → se, he → ne.
            Điểm quan trọng nhất đối với người Việt mới sang Phần Lan: gọi một người khác là "se" hay nhiều người là "ne" trong hội thoại hàng ngày là hoàn toàn tự nhiên và lịch sự — không hề mang nghĩa xem thường như "it" trong tiếng Anh. Ngược lại, dùng "hän" quá nhiều khi nói chuyện thân mật có thể nghe hơi cứng hoặc trang trọng quá mức.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Đổi 4 đại từ ngôi chính ở Nominatiivi",
                "minä → mä (vùng Tampere/Oulu hay nói mää) | sinä → sä (sää) | hän → se | he → ne. Riêng me và te giữ nguyên."
            ),
            GrammarFormationStep(
                "Bước 2: Rút gọn thân biến cách của minä và sinä",
                "Thân minu- → mu- và sinu- → su-. Từ đó suy ra cả loạt cách: Genetiivi mun / sun, Partitiivi mua / sua, Adessiivi mulla (mul) / sulla (sul), Allatiivi mulle / sulle, Ablatiivi multa / sulta."
            ),
            GrammarFormationStep(
                "Bước 3: Biến cách hän → se và he → ne theo bảng chỉ định",
                "se → sen (Gen.), sitä (Part.), sillä/sil (Adess.), sille (Allat.), siltä (Ablat.). Số nhiều ne → niiden/niitten (Gen.), niitä (Part.), niillä/niil (Adess.), niille (Allat.)."
            ),
            GrammarFormationStep(
                "Bước 4: Chuyển trạng thái khi bước vào văn viết",
                "Khi viết email công việc, bài luận YKI hay giấy tờ hành chính (Kela, Vero), phải trả toàn bộ về minä, sinä, hän, he và các dạng đầy đủ minun, sinun, hänen, heidän."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Đại từ nhân xưng: Văn viết ↔ Văn nói (6 ngôi)",
                headers = listOf("Ngôi", "Kirjakieli", "Puhekieli", "Genetiivi (nói)", "Partitiivi (nói)"),
                rows = listOf(
                    listOf("Tôi", "minä", "mä (mää)", "mun", "mua"),
                    listOf("Bạn", "sinä", "sä (sää)", "sun", "sua"),
                    listOf("Anh/Chị ấy", "hän", "se", "sen", "sitä"),
                    listOf("Chúng tôi", "me", "me", "meidän / meijän", "meitä"),
                    listOf("Các bạn", "te", "te", "teidän / teijän", "teitä"),
                    listOf("Họ", "he", "ne", "niiden / niitten", "niitä")
                )
            ),
            GrammarInflectionTable(
                titleVi = "Các cách sở hữu & hướng phổ biến (minä / sinä / hän)",
                headers = listOf("Cách", "Văn viết", "Văn nói phổ biến"),
                rows = listOf(
                    listOf("Adessiivi (có/ở chỗ)", "minulla / sinulla / hänellä", "mulla (mul) / sulla (sul) / sillä (sil)"),
                    listOf("Allatiivi (cho ai)", "minulle / sinulle / hänelle", "mulle / sulle / sille"),
                    listOf("Ablatiivi (từ ai)", "minulta / sinulta / häneltä", "multa (mult) / sulta (sult) / siltä (silt)"),
                    listOf("Akkusatiivi (tân ngữ)", "minut / sinut / hänet", "mut / sut / sen")
                ),
                footnoteVi = "Chú ý: 'hänet' trong văn nói đổi thành 'sen' (VD: Mä näin sen eilen = Minä näin hänet eilen)."
            )
        ),
        exceptionsVi = listOf(
            "Một số vùng phương ngữ miền Tây và Tây Nam Phần Lan (như Turku) vẫn dùng 'hän' tự nhiên trong văn nói, kể cả khi nói về thú cưng.",
            "Khi nói lịch sự với người lạ lớn tuổi hoặc khách hàng (teitittely), vẫn dùng ngôi 'te' (te / teidän / teille), không đổi sang 'sä'.",
            "Tân ngữ trực tiếp của 'se' dùng 'sen' thay cho 'hänet' (Mä tapasin sen kaupassa = Minä tapasin hänet kaupassa)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Mä** asun Espoossa, entä **sä**?", "Mình sống ở Espoo, còn cậu?", "mä = minä, sä = sinä."),
            GrammarRichExample("Dễ", "Anna se kirja **mulle**.", "Đưa cuốn sách đó cho mình nhé.", "mulle = minulle."),
            GrammarRichExample("Trung bình", "**Se** soitti **mulle** eilen ja kertoi uutisen.", "Bạn ấy gọi cho mình hôm qua và kể tin mới.", "se = hän (chỉ người hoàn toàn bình thường)."),
            GrammarRichExample("Trung bình", "Mä näin **sut** ja **sun** veljen asemalla.", "Mình thấy cậu và anh trai cậu ở ga.", "sut = sinut, sun = sinun."),
            GrammarRichExample("Khó", "Onks **sulla** numero, josta mä saan **sen** kiinni?", "Cậu có số nào để mình liên lạc được với bạn ấy không?", "sulla = sinulla, sen = hänet."),
            GrammarRichExample("Khó", "**Ne** lupas lähettää **meille** kuvat, kun **ne** pääsee kotiin.", "Họ hứa sẽ gửi ảnh cho tụi mình khi họ về tới nhà.", "ne = he, đi cùng động từ ngôi 3 số ít.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Mä haen tätä työpaikkaa, koska mulla on paljon kokemusta.",
                rightFi = "Haen tätä työpaikkaa, koska minulla on paljon kokemusta.",
                reasonVi = "Trong đơn xin việc hoặc bài thi viết YKI trang trọng, tuyệt đối không dùng 'mä' hay 'mulla'; phải dùng văn viết chuẩn."
            ),
            GrammarMistakeItem(
                wrongFi = "Mä näin hänet eilen, ja se oli tosi iloinen.",
                rightFi = "Mä näin sen eilen, ja se oli tosi iloinen.",
                reasonVi = "Trộn lẫn 'mä/se' (puhekieli) với 'hänet' (kirjakieli) trong cùng một câu nói nghe thiếu tự nhiên; văn nói dùng 'sen', văn viết dùng 'Minä näin hänet..., ja hän...'."
            ),
            GrammarMistakeItem(
                wrongFi = "Mä rakastan sinut.",
                rightFi = "Mä rakastan sua.",
                reasonVi = "Động từ 'rakastaa' luôn đòi Partitiivi: văn nói là 'sua' (văn viết 'sinua'), không dùng Akkusatiivi 'sinut/sut'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "se (chỉ người trong văn nói) vs. hän (văn viết)",
                differenceVi = "'se' là chuẩn giao tiếp hàng ngày ở Phần Lan cho cả người lẫn vật; 'hän' dùng trong văn viết, báo chí, phát biểu trang trọng và bài thi viết YKI.",
                exampleFi = "Se tulee kohta. ↔ Hän tulee pian.",
                exampleVi = "Bạn ấy tới ngay bây giờ. (Nói ↔ Viết)"
            ),
            GrammarComparisonItem(
                otherStructureVi = "me/te (giữ nguyên) vs. mä/sä/se/ne (đổi hình thức)",
                differenceVi = "Chỉ 4 đại từ thay đổi hình thức Nominatiivi, nhưng cách chia động từ đi sau 'me' (bị động) và 'ne' (số ít) cũng biến đổi theo văn nói.",
                exampleFi = "Me mennään yhdessä. / Ne tulee myöhemmin.",
                exampleVi = "Tụi mình đi cùng nhau. / Họ sẽ đến sau."
            )
        ),
        registerComparisonVi = "Đây chính là nền tảng phân biệt hai tầng ngôn ngữ Phần Lan. Ở bài thi nói YKI, dùng nhất quán 'mä / sä / se / ne' là hoàn toàn được chấm điểm cao; ở bài thi viết trang trọng (thư khiếu nại, ý kiến), bắt buộc dùng 'minä / sinä / hän / he'.",
        registerPairs = listOf(
            "Minä pidän sinusta." to "Mä tykkään susta.",
            "Hän antoi sen minulle." to "Se anto sen mulle.",
            "Minulla ei ole aikaa." to "Mulla ei oo aikaa.",
            "He tulevat huomenna." to "Ne tulee huomenna."
        ),
        memoryTipDetailedVi = "Mẹo 4 cặp vàng: minä→mä, sinä→sä, hän→se, he→ne. Hễ nhớ thân 'mu-/su-' là tự tạo được hết: mun/sun, mua/sua, mulla/sulla, mulle/sulle, mut/sut.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn nói tự nhiên: 'Minulla on sinulle hyvä uutinen.'",
                answerFi = "Mulla on sulle hyvä uutinen.",
                explanationVi = "minulla → mulla (hoặc mul), sinulle → sulle."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển câu văn nói sang văn viết chuẩn (YKI): 'Mä näin sen kaupassa.'",
                answerFi = "Minä näin hänet kaupassa.",
                explanationVi = "mä → minä; khi 'sen' chỉ một người làm tân ngữ trực tiếp, văn viết là 'hänet'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Điền dạng văn nói đúng của 'sinä': 'Mä ootan ___ (sinä) pysäkillä.'",
                answerFi = "sua",
                explanationVi = "Động từ 'odottaa' đòi Partitiivi: sinua → sua."
            )
        )
    ),

    "puhekieli_me_passiivi" to GrammarFormulaDetail(
        formulaId = "puhekieli_me_passiivi",
        meaningAndUsageVi = """
            Trong tiếng Phần Lan giao tiếp hàng ngày, ngôi 'me' (chúng tôi / tụi mình) gần như KHÔNG dùng đuôi -mme (me menemme), mà dùng dạng động từ BỊ ĐỘNG (passiivi) đi sau chữ 'me': me mennään, me syödään, me ostettiin.
            Đây là đặc điểm phổ biến bậc nhất trên toàn Phần Lan. Ngoài ra, khi bỏ chữ 'me' ở đầu câu, chính dạng bị động này còn có nghĩa rủ rê "Chúng ta cùng ... nhé!" (Mennään! = Đi thôi!).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Khẳng định hiện tại — me + bị động hiện tại",
                "Lấy dạng bị động hiện tại (-taan/-tään, -daan/-dään, -laan/-lään, -naan/-nään, -raan/-rään, -staan/-stään) đặt sau 'me': me puhutaan, me syödään, me tullaan, me mennään."
            ),
            GrammarFormationStep(
                "Bước 2: Phủ định hiện tại — me ei + gốc bị động (bỏ -an/-än)",
                "KHÔNG dùng 'emme'! Luôn dùng 'me ei' + bị động hiện tại bỏ hai chữ cuối: me mennään → me ei mennä; me puhutaan → me ei puhuta; me tehdään → me ei tehdä."
            ),
            GrammarFormationStep(
                "Bước 3: Quá khứ khẳng định & phủ định",
                "Khẳng định: me + bị động quá khứ (-ttiin/-tiin): me mentiin, me syötiin, me ostettiin. Phủ định: me ei + TU-partisiippi: me ei menty, me ei syöty, me ei ostettu."
            ),
            GrammarFormationStep(
                "Bước 4: Perfekti, Konditionaali và luật Tân ngữ đặc biệt",
                "Perfekti: me ollaan menty / me ei olla menty. Konditionaali: me mentäis(iin) / me ei mentäis(i). QUAN TRỌNG: Vì động từ ở thể bị động, tân ngữ đếm được số ít ở câu khẳng định KHÔNG có đuôi -n (Nominatiivi): Me ostetaan uus auto (chứ không phải uuden auton!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Chia ngôi 'me' qua 4 thì (Văn viết ↔ Văn nói)",
                headers = listOf("Thì / Dạng", "Kirjakieli (me)", "Puhekieli (me)", "Nghĩa"),
                rows = listOf(
                    listOf("Hiện tại (+)", "me menemme", "me mennään", "chúng tôi đi"),
                    listOf("Hiện tại (-)", "me emme mene", "me ei mennä", "chúng tôi không đi"),
                    listOf("Quá khứ (+)", "me menimme", "me mentiin", "chúng tôi đã đi"),
                    listOf("Quá khứ (-)", "me emme menneet", "me ei menty", "chúng tôi đã không đi"),
                    listOf("Perfekti (+)", "me olemme menneet", "me ollaan menty", "chúng tôi đã từng đi"),
                    listOf("Perfekti (-)", "me emme ole menneet", "me ei olla menty", "chúng tôi chưa đi"),
                    listOf("Konditionaali (+)", "me menisimme", "me mentäis", "chúng tôi sẽ/muốn đi"),
                    listOf("Konditionaali (-)", "me emme menisi", "me ei mentäis", "chúng tôi sẽ không đi")
                )
            ),
            GrammarInflectionTable(
                titleVi = "Động từ thông dụng với 'me' trong giao tiếp",
                headers = listOf("Nguyên mẫu", "Hiện tại (+)", "Hiện tại (-)", "Quá khứ (+)"),
                rows = listOf(
                    listOf("olla", "me ollaan", "me ei olla", "me oltiin"),
                    listOf("tehdä", "me tehdään", "me ei tehdä", "me tehtiin"),
                    listOf("tulla", "me tullaan", "me ei tulla", "me tultiin"),
                    listOf("ostaa", "me ostetaan", "me ei osteta", "me ostettiin"),
                    listOf("haluta", "me halutaan", "me ei haluta", "me haluttiin"),
                    listOf("nähdä", "me nähdään", "me ei nähdä", "me nähtiin")
                )
            )
        ),
        exceptionsVi = listOf(
            "Đại từ nhân xưng làm tân ngữ vẫn dùng đuôi -t (hoặc dạng rút gọn mut/sut): 'Me nähdään sut huomenna' (văn viết: Me näemme sinut huomenna).",
            "Khi bỏ chữ 'me', câu trở thành lời rủ rê (như Let's): 'Mennään kahville!' (Đi uống cà phê thôi!), phủ định rủ rê: 'Ei mennä vielä!' (Đừng đi vội!).",
            "Không bao giờ ghép đại từ 'me' với động từ phủ định 'emme' rồi gắn bị động (*me emme mennään là sai hoàn toàn)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Me mennään** tänään saunaan.", "Hôm nay tụi mình đi xông hơi sauna.", "me mennään = me menemme."),
            GrammarRichExample("Dễ", "**Me ei tiedetä** vielä, milloin bussi tulee.", "Tụi mình vẫn chưa biết khi nào xe buýt tới.", "Phủ định dùng 'me ei' + bị động bỏ -än."),
            GrammarRichExample("Trung bình", "**Me ostettiin** eilen uusi sohva olohuoneeseen.", "Hôm qua tụi mình đã mua một bộ sofa mới cho phòng khách.", "Tân ngữ 'uusi sohva' không có -n vì động từ ở thể bị động!"),
            GrammarRichExample("Trung bình", "**Me ei ehditty** siihen junaan, joten otettiin taksi.", "Tụi mình không kịp chuyến tàu đó nên đã bắt taxi.", "Phủ định quá khứ: me ei + TU-partisiippi (ehditty)."),
            GrammarRichExample("Khó", "**Me ollaan asuttu** tässä talossa jo viisi vuotta.", "Tụi mình đã sống trong ngôi nhà này được năm năm rồi.", "Perfekti văn nói: me ollaan + asuttu."),
            GrammarRichExample("Khó", "**Me mentäis** mielellään mukaan, jos **meillä olis** vapaapäivä.", "Tụi mình rất muốn đi cùng nếu tụi mình có ngày nghỉ.", "Konditionaali văn nói: me mentäis (= me menisimme).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Me emme mennään huomenna töihin.",
                rightFi = "Me ei mennä huomenna töihin.",
                reasonVi = "Khi dùng cấu trúc bị động cho ngôi 'me', trợ từ phủ định PHẢI là 'ei' và động từ bỏ đuôi -än (mennä), không dùng 'emme' hay giữ 'mennään'."
            ),
            GrammarMistakeItem(
                wrongFi = "Me ostetaan uuden auton ensi viikolla.",
                rightFi = "Me ostetaan uusi auto ensi viikolla.",
                reasonVi = "Động từ bị động (ostetaan) kéo tân ngữ toàn phần số ít về Nominatiivi (uusi auto), không gắn -n. Nếu muốn dùng 'uuden auton', phải viết 'Me ostamme uuden auton'."
            ),
            GrammarMistakeItem(
                wrongFi = "Me ollaan oltiin siellä viime kesänä.",
                rightFi = "Me ollaan oltu siellä viime kesänä.",
                reasonVi = "Perfekti của 'me' văn nói là 'me ollaan' + TU-partisiippi (oltu), không ghép hai động từ chia thì quá khứ cạnh nhau."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Me mennään (văn nói 'chúng mình đi') vs. Mennään (bị động / rủ rê)",
                differenceVi = "Có 'me' là khẳng định chủ ngữ 'chúng tôi'; bỏ 'me' ở đầu câu thường mang nghĩa rủ rê ('Đi thôi!'), hoặc nghĩa bị động chung chung ('Người ta đi...').",
                exampleFi = "Me syödään nyt. / Syödään nyt!",
                exampleVi = "Tụi mình ăn bây giờ. / Ăn thôi nào!"
            ),
            GrammarComparisonItem(
                otherStructureVi = "Me ostetaan auto (nói) vs. Me ostamme auton (viết)",
                differenceVi = "Không chỉ động từ thay đổi từ -mme sang bị động, mà tân ngữ số ít cũng mất đuôi -n trong thể bị động.",
                exampleFi = "Me tehdään kakku. ↔ Me teemme kakun.",
                exampleVi = "Chúng tôi làm bánh kem."
            )
        ),
        registerComparisonVi = "Trong hội thoại thực tế ở Phần Lan, hơn 95% người bản xứ dùng 'me mennään' thay vì 'me menemme'. Tuy nhiên, trong bài thi viết trang trọng YKI, báo cáo và email hành chính, bạn BẮT BUỘC dùng 'me menemme / me emme mene / me menimme'.",
        registerPairs = listOf(
            "Me asumme Tampereella." to "Me asutaan Tampereella.",
            "Me emme ymmärrä tätä." to "Me ei ymmärretä tätä.",
            "Me ostimme uuden auton." to "Me ostettiin uusi auto.",
            "Me emme olleet siellä." to "Me ei oltu siellä."
        ),
        memoryTipDetailedVi = "Nhớ combo 3 bước của 'me' văn nói: Khẳng định = 'me + bị động' (me mennään), Phủ định = 'me ei + cụt đuôi' (me ei mennä), Tân ngữ = 'bỏ -n' (uusi auto)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Đổi sang văn nói: 'Me emme puhu ruotsia.'",
                answerFi = "Me ei puhuta ruotsia.",
                explanationVi = "Bị động của 'puhua' là 'puhutaan' → phủ định văn nói ngôi 'me' là 'me ei puhuta'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn tân ngữ đúng trong câu nói (làm trọn một chiếc bánh): 'Me leivotaan ___ (kakku / kakun) huomenna.'",
                answerFi = "kakku",
                explanationVi = "Vì 'leivotaan' ở thể bị động, tân ngữ đếm được số ít toàn phần dùng Nominatiivi 'kakku' (không gắn -n)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Đổi câu văn nói sang văn viết chuẩn: 'Me ei käyty eilen kaupassa.'",
                answerFi = "Me emme käyneet eilen kaupassa.",
                explanationVi = "Văn viết dùng trợ từ 'emme' + NUT-partisiippi số nhiều 'käyneet'."
            )
        )
    ),

    "puhekieli_ne_yksikko" to GrammarFormulaDetail(
        formulaId = "puhekieli_ne_yksikko",
        meaningAndUsageVi = """
            Trong văn nói (puhekieli), chủ ngữ ngôi 3 số nhiều — bao gồm cả đại từ 'ne' (họ/chúng) lẫn mọi danh từ số nhiều (lapset, kaupat, kengät, bussit) — đều đi với động từ chia ở NGÔI 3 SỐ ÍT thay vì ngôi 3 số nhiều (-vat/-vät).
            Ví dụ: thay vì nói 'He tulevat', người Phần Lan nói 'Ne tulee'; thay vì 'Lapset leikkivät', họ nói 'Lapset leikkii'. Điều này giúp lời nói nhanh và nhẹ hơn rất nhiều.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Hiện tại khẳng định — chủ ngữ số nhiều + động từ ngôi 3 số ít",
                "Đổi he → ne (hoặc giữ danh từ số nhiều), bỏ đuôi -vat/-vät, chia như hän: he asuvat → ne asuu; lapset syövät → lapset syö; kaupat ovat auki → kaupat on auki."
            ),
            GrammarFormationStep(
                "Bước 2: Hiện tại phủ định — dùng 'ei' thay cho 'eivät'",
                "he eivät tiedä → ne ei tiedä (hoặc ne ei tiiä); bussit eivät kulje → bussit ei kulje."
            ),
            GrammarFormationStep(
                "Bước 3: Quá khứ & Perfekti — chia ngôi 3 số ít và NUT-partisiippi số ít",
                "Quá khứ (+): he menivät → ne meni. Quá khứ (-): he eivät menneet → ne ei menny(t). Perfekti (+): he ovat tulleet → ne on tullu(t). Perfekti (-): he eivät ole tulleet → ne ei oo tullu(t)."
            ),
            GrammarFormationStep(
                "Bước 4: Chú ý tính từ bổ ngữ vẫn giữ số nhiều!",
                "Chỉ ĐỘNG TỪ rút về số ít; tính từ mô tả chủ ngữ số nhiều vẫn chia số nhiều (hoặc Partitiivi số nhiều): 'Nää kengät on uudet' (đôi giày này mới), 'Lapset on iloisia' (bọn trẻ đang vui)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Chia động từ với chủ ngữ số nhiều (Văn viết ↔ Văn nói)",
                headers = listOf("Thì / Dạng", "Kirjakieli", "Puhekieli"),
                rows = listOf(
                    listOf("Hiện tại (+)", "He tulevat.", "Ne tulee."),
                    listOf("Hiện tại (-)", "He eivät tule.", "Ne ei tuu."),
                    listOf("Quá khứ (+)", "He tulivat.", "Ne tuli."),
                    listOf("Quá khứ (-)", "He eivät tulleet.", "Ne ei tullu."),
                    listOf("Perfekti (+)", "He ovat tulleet.", "Ne on tullu."),
                    listOf("Perfekti (-)", "He eivät ole tulleet.", "Ne ei oo tullu."),
                    listOf("Konditionaali (+)", "He tulisivat.", "Ne tulis."),
                    listOf("Danh từ số nhiều", "Kaupat ovat auki.", "Kaupat on auki.")
                )
            )
        ),
        exceptionsVi = listOf(
            "Dù động từ ở số ít (on), tính từ vị ngữ (predikatiivi) vẫn phải chia số nhiều theo chủ ngữ: 'Kengät on vanhat' (đôi giày cũ — KHÔNG nói 'Kengät on vanha').",
            "Hiện tượng này CHỈ áp dụng cho ngôi 3 số nhiều (ne / danh từ số nhiều). Ngôi 1 số ít (mä tuun), ngôi 2 số ít (sä tuut), ngôi 2 số nhiều (te tuutte) vẫn giữ đuôi ngôi bình thường."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Ne asuu** nykyään Turussa.", "Hiện nay họ sống ở Turku.", "Văn viết: He asuvat nykyään Turussa."),
            GrammarRichExample("Dễ", "**Kaupat on** tänään auki yhdeksään asti.", "Hôm nay các cửa hàng mở cửa tới 9 giờ.", "Danh từ số nhiều 'kaupat' + 'on'."),
            GrammarRichExample("Trung bình", "**Lapset leikkii** pihalla, vaikka ulkona sataa.", "Bọn trẻ đang chơi ngoài sân dù trời đang mưa.", "Văn viết: Lapset leikkivät."),
            GrammarRichExample("Trung bình", "**Ne ei vastannu** puhelimeen, kun mä soitin.", "Họ đã không nghe máy khi mình gọi.", "Phủ định quá khứ: ei + vastannu (= eivät vastanneet)."),
            GrammarRichExample("Khó", "Mun vanhemmat **on käyny** Suomessa kaks kertaa.", "Bố mẹ mình đã từng sang Phần Lan hai lần.", "Perfekti văn nói: on käyny (= ovat käyneet)."),
            GrammarRichExample("Khó", "**Ihmiset sanoo**, et ens talvesta **tulee** kylmä.", "Mọi người bảo rằng mùa đông tới sẽ lạnh đấy.", "Ihmiset sanoo = Ihmiset sanovat.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Artikkelin mukaan nuoret käyttää liikaa puhelinta.",
                rightFi = "Artikkelin mukaan nuoret käyttävät liikaa puhelinta.",
                reasonVi = "Trong bài viết học thuật hoặc bài thi viết YKI, danh từ số nhiều (nuoret) BẮT BUỘC đi với động từ ngôi 3 số nhiều (käyttävät)."
            ),
            GrammarMistakeItem(
                wrongFi = "Nää omenat on hyvä.",
                rightFi = "Nää omenat on hyviä.",
                reasonVi = "Động từ 'on' rút gọn về số ít trong văn nói, nhưng tính từ mô tả chủ ngữ số nhiều (nää omenat) vẫn phải ở số nhiều (hyviä / hyvät)."
            ),
            GrammarMistakeItem(
                wrongFi = "Ne eivät tulee tänään.",
                rightFi = "Ne ei tuu tänään.",
                reasonVi = "Không ghép 'eivät' với động từ chia ngôi 3 'tulee'. Văn nói dùng 'ne ei tuu'; văn viết dùng 'he eivät tule'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Kaupat on auki (văn nói số nhiều) vs. Kadulla on autoja (câu tồn tại)",
                differenceVi = "Trong câu tồn tại (eksistentiaalilause), động từ 'on' là chuẩn ở CẢ văn viết lẫn văn nói ('Kadulla on autoja' đúng cả trong YKI viết). Còn 'Kaupat on auki' chỉ đúng trong văn nói; văn viết phải đổi thành 'Kaupat ovat auki'.",
                exampleFi = "Kadulla on autoja. (viết OK) | Autot ovat kadulla. (viết) ↔ Autot on kadulla. (nói)",
                exampleVi = "Trên đường có nhiều xe. | Những chiếc xe đang ở trên đường."
            )
        ),
        registerComparisonVi = "Sự đồng nhất động từ số ít cho chủ ngữ số nhiều là dấu hiệu cực mạnh của puhekieli. Nghe thì phải hiểu ngay, nói thì dùng thoải mái, nhưng viết bài chính thức phải kiểm tra kỹ sự hòa hợp chủ ngữ–động từ (kongruenssi) để đổi lại thành -vat/-vät và eivät.",
        registerPairs = listOf(
            "He opiskelevat suomea." to "Ne opiskelee suomee.",
            "He eivät halua lähteä." to "Ne ei haluu lähtee.",
            "Bussit kulkevat harvoin." to "Bussit kulkee harvoin.",
            "Kaverini ovat jo tulleet." to "Mun kaverit on jo tullu."
        ),
        memoryTipDetailedVi = "Mẹo cực gọn: Trong văn nói Phần Lan, ngôi 3 số nhiều bị 'xóa sổ' động từ! Cứ thấy 'ne' hay danh từ đuôi '-t' số nhiều thì chia động từ y hệt 'se' (on, tulee, meni, ei tuu).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn nói: 'Vanhempani asuvat Oulussa.'",
                answerFi = "Mun vanhemmat asuu Oulussa.",
                explanationVi = "vanhempani → mun vanhemmat; asuvat → asuu."
            ),
            GrammarSelfCheckItem(
                promptVi = "Sửa câu sau cho đúng chuẩn văn viết YKI: 'Opiskelijat on tyytyväisiä uuteen kurssiin.'",
                answerFi = "Opiskelijat ovat tyytyväisiä uuteen kurssiin.",
                explanationVi = "Văn viết chuẩn yêu cầu chủ ngữ số nhiều 'opiskelijat' đi với 'ovat'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn nói: 'He eivät ole vielä syöneet.'",
                answerFi = "Ne ei oo vielä syöny.",
                explanationVi = "he → ne, eivät ole → ei oo, syöneet → syöny (rút về số ít và rụng -t)."
            )
        )
    ),

    "puhekieli_omistus_mun_auto" to GrammarFormulaDetail(
        formulaId = "puhekieli_omistus_mun_auto",
        meaningAndUsageVi = """
            Trong văn viết chuẩn (kirjakieli), sở hữu bắt buộc phải có hậu tố sở hữu (omistusliite: -ni, -si, -nsa/-nsä, -mme, -nne) gắn vào cuối danh từ: minun autoni, sinun nimesi, hänen talonsa.
            Nhưng trong văn nói (puhekieli), người Phần Lan lược bỏ hầu hết hậu tố sở hữu và CHỈ GIỮ đại từ sở hữu ở đầu cụm: mun auto, sun nimi, sen talo, meidän koira.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Đặt đại từ sở hữu dạng văn nói trước danh từ",
                "mun (của mình), sun (của cậu), sen (của bạn ấy), meidän / meijän (của tụi mình), teidän / teijän (của các bạn), niiden / niitten (của họ)."
            ),
            GrammarFormationStep(
                "Bước 2: Giữ danh từ ở dạng trần, KHÔNG gắn -ni/-si/-mme/-nne/-nsa",
                "minun puhelimeni → mun puhelin; sinun kaverisi → sun kaveri; meidän asuntomme → meidän asunto."
            ),
            GrammarFormationStep(
                "Bước 3: Áp dụng cả khi danh từ chia cách hoặc đi với giới từ sau (postpositio)",
                "minun autossani → mun autossa (mun autos); sinun kanssasi → sun kanssa (sun kans); hänen luonaan → sen luona; minun mielestäni → mun mielestä (mun mielest)."
            ),
            GrammarFormationStep(
                "Bước 4: Khôi phục đầy đủ khi viết bài trang trọng",
                "Khi viết YKI hoặc email chính thức, gắn lại hậu tố sở hữu. Với ngôi 1 và 2, văn viết có thể bỏ đại từ 'minun/sinun' nhưng BẮT BUỘC giữ đuôi: 'autoni' hoặc 'minun autoni'."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "So sánh cụm sở hữu 6 ngôi (Kirjakieli ↔ Puhekieli)",
                headers = listOf("Ngôi", "Kirjakieli", "Puhekieli", "Trong Inessiivi (nói)"),
                rows = listOf(
                    listOf("minun", "(minun) autoni", "mun auto", "mun autossa / autos"),
                    listOf("sinun", "(sinun) autosi", "sun auto", "sun autossa / autos"),
                    listOf("hänen", "hänen autonsa", "sen auto", "sen autossa / autos"),
                    listOf("meidän", "(meidän) automme", "meidän auto", "meidän autossa / autos"),
                    listOf("teidän", "(teidän) autonne", "teidän auto", "teidän autossa / autos"),
                    listOf("heidän", "heidän autonsa", "niiden / niitten auto", "niiden autossa / autos")
                )
            )
        ),
        exceptionsVi = listOf(
            "Một số cụm từ cố định hoặc trạng từ vẫn giữ hậu tố sở hữu ngay cả trong văn nói: 'yksinäni' (một mình tôi), 'mielelläni' (rất sẵn lòng), 'tietääkseni' (theo tôi biết), 'omasta mielestäni' (hoặc mun mielestä).",
            "Khi chỉ đồ vật của chính chủ ngữ ngôi 3 trong văn nói, người ta vẫn dùng 'sen' hoặc 'oma' để tránh hiểu nhầm: 'Se otti oman laukun' (Nó lấy túi của chính nó) vs. 'Se otti sen laukun' (Nó lấy cái túi kia / túi của người kia).",
            "Trong văn viết trang trọng, ngôi 3 'hänen' + danh từ PHẢI có cả 'hänen' lẫn '-nsa/-Vn' khi khác chủ ngữ: 'Näin hänen talonsa'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Missä **mun puhelin** on?", "Điện thoại của mình đâu rồi?", "Văn viết: Missä (minun) puhelimeni on?"),
            GrammarRichExample("Dễ", "Mikä **sun nimi** on?", "Tên cậu là gì?", "Văn viết: Mikä (sinun) nimesi on?"),
            GrammarRichExample("Trung bình", "**Meidän koira** rakastaa juosta lumessa.", "Chó nhà tụi mình mê chạy trong tuyết lắm.", "Văn viết: Meidän koiramme..."),
            GrammarRichExample("Trung bình", "Voinks mä tulla **sun kanssa** kauppaan?", "Mình đi siêu thị cùng cậu được không?", "sun kanssa = sinun kanssasi."),
            GrammarRichExample("Khó", "**Mun mielestä** **sen uusi työpaikka** kuulostaa tosi kivalta.", "Theo mình thì chỗ làm mới của bạn ấy nghe thú vị lắm.", "mun mielestä = minun mielestäni; sen uusi työpaikka = hänen uusi työpaikkansa."),
            GrammarRichExample("Khó", "Mä unohdin **mun avaimet** **niiden eteiseen**.", "Mình để quên chìa khóa của mình ở hành lang nhà họ rồi.", "mun avaimet = avaimeni; niiden eteiseen = heidän eteiseensä.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Minun mielestä tämä kirja on hyödyllinen.",
                rightFi = "Minun mielestäni tämä kirja on hyödyllinen.",
                reasonVi = "Trong bài viết YKI (văn viết), viết 'minun mielestä' mà quên đuôi '-ni' là lỗi pha tạp văn nói rất dễ bị trừ điểm. Hoặc dùng 'Mielestäni' / 'Minusta'."
            ),
            GrammarMistakeItem(
                wrongFi = "Mun autoni on rikki.",
                rightFi = "Mun auto on rikki.",
                reasonVi = "Ghép đại từ văn nói 'mun' với hậu tố văn viết '-ni' nghe khá lệch tông. Nói thì dùng 'Mun auto', viết thì dùng '(Minun) autoni'."
            ),
            GrammarMistakeItem(
                wrongFi = "Hän otti hän laukku.",
                rightFi = "Se otti sen laukun.",
                reasonVi = "Đại từ sở hữu PHẢI ở dạng Genetiivi (sen / hänen), không bao giờ dùng Nominatiivi 'hän'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "mun auto (puhekieli) vs. autoni / minun autoni (kirjakieli)",
                differenceVi = "Văn nói giữ đại từ trước (mun) và bỏ đuôi sau; văn viết bắt buộc có đuôi sau (-ni) và có thể bỏ đại từ trước (autoni).",
                exampleFi = "Mun koti on lähellä. ↔ Kotini on lähellä.",
                exampleVi = "Nhà tôi ở gần đây."
            )
        ),
        registerComparisonVi = "Ở Phần Lan, nếu bạn nói chuyện với bạn bè mà nói 'Missä minun puhelimeni on?' thì nghe đúng ngữ pháp nhưng giống như đang đọc sách giáo khoa. Ngược lại, viết 'minun puhelin' vào bài thi YKI sẽ bị đánh lỗi thiếu omistusliite.",
        registerPairs = listOf(
            "Asuntoni on keskustassa." to "Mun asunto on keskustassa.",
            "Tulen sinun kanssasi." to "Mä tuun sun kanssa.",
            "Minun mielestäni se on hyvä." to "Mun mielestä se on hyvä.",
            "Heidän lapsensa käy koulua." to "Niiden lapsi käy koulua."
        ),
        memoryTipDetailedVi = "Quy tắc cân bằng: Văn NÓI giữ ĐẦU bỏ ĐUÔI (mun auto); Văn VIẾT giữ ĐUÔI (minun autoni / autoni). Đừng bao giờ mất cả hai!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn nói: 'Haluaisin esitellä teille ystäväni.'",
                answerFi = "Mä haluisin esitellä teille mun kaverin.",
                explanationVi = "ystäväni → mun kaverin / mun ystävän (tân ngữ tổng thể vẫn giữ -n ở số ít!)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn viết chuẩn (YKI): 'Meidän perhe asuu Helsingissä.'",
                answerFi = "Meidän perheemme asuu Helsingissä.",
                explanationVi = "Thân 'perhe' là 'perhee-' + hậu tố sở hữu '-mme' → 'perheemme' (hoặc chỉ cần 'Perheemme asuu Helsingissä')."
            ),
            GrammarSelfCheckItem(
                promptVi = "Đổi sang văn nói tự nhiên: 'Minun mielestäni sinun ideasi on loistava.'",
                answerFi = "Mun mielestä sun idea on loistava.",
                explanationVi = "minun mielestäni → mun mielestä, sinun ideasi → sun idea."
            )
        )
    ),

    "puhekieli_numerot" to GrammarFormulaDetail(
        formulaId = "puhekieli_numerot",
        meaningAndUsageVi = """
            Khi đi siêu thị, nghe giá tiền ở quầy thu ngân, hỏi số điện thoại, đọc biển số hay hỏi giờ tại Phần Lan, người bản xứ hầu như không đọc đủ âm tiết của các con số như trong sách.
            Họ rút gọn âm -i cuối (yksi → yks), bỏ chữ -d- trong kahdeksan/yhdeksän (kaheksan/yheksän), và nén '-kymmentä' thành '-kyt' (viisikymmentä → viiskyt). Nắm bảng số văn nói là kỹ năng sinh tồn cực thiết yếu!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Rụng âm -i cuối ở 1, 2, 5, 6",
                "yksi → yks, kaksi → kaks, viisi → viis, kuusi → kuus. Số 3 (kolme) và 4 (neljä) giữ nguyên."
            ),
            GrammarFormationStep(
                "Bước 2: Đồng hóa -ts- và rơi âm -d- ở 7, 8, 9",
                "seitsemän → seittemän (ts → tt), kahdeksan → kaheksan (rơi d), yhdeksän → yheksän (rơi d). Số 10: kymmenen (hoặc gọi tắt tờ/điểm 10 là kymppi)."
            ),
            GrammarFormationStep(
                "Bước 3: Số 11–19 (rút gọn phần đầu + -toist(a))",
                "ykstoista (ykstoist), kakstoista, kolmetoista, neljätoista, viistoista, kuustoista, seittemäntoista, kaheksantoista, yheksäntoista."
            ),
            GrammarFormationStep(
                "Bước 4: Hàng chục 20–90 (nén -kymmentä → -kyt)",
                "kakskyt (20), kolmekyt (30), nelkyt (40), viiskyt (50), kuuskyt (60), seiskyt (70), kahekskyt (80), yhekskyt (90). Ghép hàng đơn vị nối liền: kakskytviis (25), kolmekytkaks (32)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Số đếm 1–10: Văn viết ↔ Văn nói",
                headers = listOf("Số", "Kirjakieli", "Puhekieli", "Tên lóng tiền/điểm"),
                rows = listOf(
                    listOf("1", "yksi", "yks", "ykkönen"),
                    listOf("2", "kaksi", "kaks", "kakkonen"),
                    listOf("3", "kolme", "kolme", "kolmonen"),
                    listOf("4", "neljä", "neljä", "nelonen"),
                    listOf("5", "viisi", "viis", "vitonen (tờ 5€)"),
                    listOf("6", "kuusi", "kuus", "kutonen"),
                    listOf("7", "seitsemän", "seittemän", "seiska"),
                    listOf("8", "kahdeksan", "kaheksan", "kasi"),
                    listOf("9", "yhdeksän", "yheksän", "ysi"),
                    listOf("10", "kymmenen", "kymmenen", "kymppi (tờ 10€)")
                )
            ),
            GrammarInflectionTable(
                titleVi = "Hàng chục & số lớn trong văn nói",
                headers = listOf("Số", "Kirjakieli", "Puhekieli", "Ví dụ giá tiền"),
                rows = listOf(
                    listOf("20", "kaksikymmentä", "kakskyt", "kakskymppinen (20€)"),
                    listOf("30", "kolmekymmentä", "kolmekyt", "kolmekytviis (35)"),
                    listOf("40", "neljäkymmentä", "nelkyt", "nelkytkaks (42)"),
                    listOf("50", "viisikymmentä", "viiskyt", "viiskymppinen (50€)"),
                    listOf("70", "seitsemänkymmentä", "seiskyt", "seiskytviis (75)"),
                    listOf("100", "sata", "sata", "satanen (100€)"),
                    listOf("1000", "tuhat", "tuhat", "tonni (1000€)")
                )
            )
        ),
        exceptionsVi = listOf(
            "Tên xe buýt, tuyến tàu điện, số phòng hay điểm số (thang 4–10) thường dùng dạng danh từ hóa: 'Mä meen kasilla' (Tôi đi chuyến số 8), 'Sain ysin kokeesta' (Tôi được 9 điểm bài kiểm tra).",
            "Khi giá tiền có xu (sentti), thu ngân thường đọc rất gọn bỏ từ 'euroa' và 'senttiä': 'kaks viiskyt' = 2,50€, 'kaheksan yhekskyt' = 8,90€.",
            "Khi chia cách (như kahdessa, viideltä), số vẫn giữ nguyên thân biến cách — không dùng 'kaksssa' mà vẫn là 'kahessa / kahdessa', 'viideltä / viidelt'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tää kahvi maksaa **kolme viiskyt**.", "Ly cà phê này giá ba euro năm mươi xu.", "3,50€ đọc tắt bỏ 'euroa' và 'senttiä'."),
            GrammarRichExample("Dễ", "Nähdään **puoli seittemältä** aseman edessä!", "Hẹn gặp lúc sáu rưỡi trước ga nhé!", "puoli seittemältä = puoli seitsemältä (6:30)."),
            GrammarRichExample("Trung bình", "Mä oon **kakskytkaheksan** vuotta vanha.", "Mình hai mươi tám tuổi.", "28 = kaksikymmentäkahdeksan → kakskytkaheksan."),
            GrammarRichExample("Trung bình", "Sain lainattua **kympin** kaverilta.", "Mình đã mượn được tờ 10 euro từ bạn.", "kymppi (Gen./Akk. kympin) = 10 euro."),
            GrammarRichExample("Khó", "Me odotettiin **nelkytviis** minuuttia, ennen ku **seiska** tuli.", "Tụi mình đã đợi 45 phút trước khi chuyến xe số 7 tới.", "nelkytviis = 45; seiska = chuyến số 7."),
            GrammarRichExample("Khó", "Se maksoi siitä käytetystä autosta melkein kolme **tonnia**.", "Bạn ấy đã trả gần ba nghìn euro cho chiếc xe cũ đó.", "tonni = 1000 euro (Partitiivi: tonnia).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Se maksaa kakskyt eurot.",
                rightFi = "Se maksaa kakskyt euroa.",
                reasonVi = "Dù đọc số theo văn nói 'kakskyt', danh từ sau số ≥ 2 vẫn phải ở Partitiivi số ít ('euroa' hoặc nói nhanh 'euroo'), không dùng số nhiều 'eurot'."
            ),
            GrammarMistakeItem(
                wrongFi = "Mä asun kaheksan kerroksessa.",
                rightFi = "Mä asun kaheksannessa kerroksessa.",
                reasonVi = "Chỉ tầng nhà phải dùng số thứ tự (kahdeksannessa / kaheksannessa), không dùng số đếm 'kaheksan'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "seitsemän / seittemän (số đếm) vs. seiska (tên gọi số 7)",
                differenceVi = "'seittemän' dùng để đếm số lượng (seittemän euroa) hoặc nói giờ (puoli seittemän); 'seiska' là danh từ chỉ con số 7 (tuyến xe số 7, điểm 7, lá bài 7, số điện thoại).",
                exampleFi = "Seiska lähtee seittemältä.",
                exampleVi = "Chuyến xe số 7 khởi hành lúc 7 giờ."
            )
        ),
        registerComparisonVi = "Khi viết con số bằng chữ trong văn bản trang trọng (hợp đồng, bài thi viết), luôn viết đủ dạng chuẩn (kaksikymmentäviisi, seitsemän). Trong đời sống thực tế, luyện nghe 'kaheksan / yheksän / kakskyt / viiskyt' sẽ giúp bạn không bị đứng hình ở quầy thu ngân.",
        registerPairs = listOf(
            "kaksikymmentäviisi euroa" to "kakskytviis euroo",
            "seitsemänkymmentä" to "seiskyt",
            "kahdeksantoista" to "kaheksantoist",
            "yhdeksän euroa viisikymmentä senttiä" to "yheksän viiskyt"
        ),
        memoryTipDetailedVi = "Mẹo 3 quy tắc số nói nhanh: (1) Cắt -i cuối (yks, kaks, viis, kuus), (2) Bỏ -d- (kaheksan, yheksän) & ts→tt (seittemän), (3) Nén '-kymmentä' thành '-kyt'!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Thu ngân nói 'Kaheksan nelkytviis'. Bạn phải trả bao nhiêu tiền?",
                answerFi = "8,45 € (kahdeksan euroa neljäkymmentäviisi senttiä)",
                explanationVi = "kaheksan = 8, nelkytviis = 45."
            ),
            GrammarSelfCheckItem(
                promptVi = "Đọc số '67' theo kiểu văn nói nhanh:",
                answerFi = "kuuskytseittemän",
                explanationVi = "kuusikymmentä → kuuskyt, seitsemän → seittemän."
            ),
            GrammarSelfCheckItem(
                promptVi = "Câu 'Mä sain kokeesta ysin' nghĩa là gì?",
                answerFi = "Mình được 9 điểm trong bài kiểm tra.",
                explanationVi = "ysi (Gen. ysin) là tên gọi thân mật của số 9 (thang điểm trường học Phần Lan là 4–10)."
            )
        )
    ),

    "puhekieli_kysymys_onks" to GrammarFormulaDetail(
        formulaId = "puhekieli_kysymys_onks",
        meaningAndUsageVi = """
            Trong câu hỏi Có/Không của văn viết, ta gắn hậu tố -ko/-kö vào động từ đầu câu (Onko? Tuletko? Voitko?).
            Trong văn nói (puhekieli), đuôi -ko/-kö được rút gọn thành -ks (hoặc gộp luôn với đại từ 'sä' thành -ksä): Onks? Tuuks? Voiks? Ooksä? Đây là dạng câu hỏi xuất hiện gần như trong mọi cuộc trò chuyện ở Phần Lan.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Đổi -ko/-kö thành -ks (không cần hòa âm nguyên âm!)",
                "Khác với -ko/-kö phải phân biệt a/ä, đuôi -ks dùng chung cho MỌI từ: Onko → Onks, Oliko → Oliks, Eikö → Eiks, Saako → Saaks, Pitääkö → Pitääks."
            ),
            GrammarFormationStep(
                "Bước 2: Kết hợp với động từ rút gọn ngôi 'sä'",
                "Oletko → Ooks (sä)? | Tuletko → Tuuks (sä)? | Menetkö → Meeks (sä)? | Voitko → Voiks (sä)? | Haluatko → Haluuks (sä)? | Tiedätkö → Tiiäks (sä)? (chữ -t- của ngôi 2 biến mất trước -ks)."
            ),
            GrammarFormationStep(
                "Bước 3: Gộp luôn chữ 'sä' thành -ksä (rất phổ biến ở miền Nam)",
                "Ooks sä → Ooksä? | Tuuks sä → Tuuksä? | Voiks sä → Voiksä? | Haluuks sä → Haluuksä? | Tiiäks sä → Tiiäksä?"
            ),
            GrammarFormationStep(
                "Bước 4: Dùng -ks với động từ quá khứ và động từ khác",
                "Saitko → Saiks sä? | Näitkö → Näiks sä? | Kävitkö → Käviks sä? | Teitkö → Teiks sä? | Pitikö → Pitiks?"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Các câu hỏi -ks / -ksä thông dụng nhất",
                headers = listOf("Kirjakieli", "Puhekieli (-ks)", "Gộp 'sä' (-ksä)", "Nghĩa"),
                rows = listOf(
                    listOf("Onko...?", "Onks...?", "—", "Có ... không?"),
                    listOf("Oletko...?", "Ooks sä...?", "Ooksä...?", "Cậu có đang/là ... không?"),
                    listOf("Tuletko...?", "Tuuks sä...?", "Tuuksä...?", "Cậu có đến không?"),
                    listOf("Menetkö...?", "Meeks sä...?", "Meeksä...?", "Cậu có đi không?"),
                    listOf("Voitko...?", "Voiks sä...?", "Voiksä...?", "Cậu có thể ... không?"),
                    listOf("Haluatko...?", "Haluuks sä...?", "Haluuksä...?", "Cậu có muốn ... không?"),
                    listOf("Tiedätkö...?", "Tiiäks sä...?", "Tiiäksä...?", "Cậu có biết không?"),
                    listOf("Eikö...?", "Eiks...?", "—", "Chẳng phải ... sao?")
                )
            )
        ),
        exceptionsVi = listOf(
            "Một số vùng nói '-k' thay vì '-ks' (như 'Ootko sä' hoặc 'Oot sä'), nhưng '-ks' (Onks, Voiks, Tuuks) được hiểu rộng rãi trên khắp Phần Lan.",
            "Chú ý: '-ks' ở cuối động từ đầu câu là câu hỏi (-ko/-kö), khác hoàn toàn với '-ks' ở cuối danh từ/tính từ là Translatiivi rút gọn (-ksi → -ks, như 'anteeks', 'valmiiks').",
            "Khi hỏi lịch sự người lạ bằng ngôi 'te', vẫn dùng dạng rõ hơn: 'Voitteko auttaa?' hoặc 'Onko teillä...?' thay vì rút gọn quá mức."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Onks** sulla hetki aikaa?", "Cậu có chút thời gian không?", "Onks sulla = Onko sinulla."),
            GrammarRichExample("Dễ", "**Haluuks** sä kahvia vai teetä?", "Cậu muốn uống cà phê hay trà?", "Haluuks sä = Haluatko sinä."),
            GrammarRichExample("Trung bình", "**Voiks** sä auttaa mua tän laatikon kanssa?", "Cậu giúp mình bê cái thùng này được không?", "Voiks sä = Voitko sinä."),
            GrammarRichExample("Trung bình", "**Ooksä** käyny jo siinä uudessa ravintolassa?", "Cậu đã đi thử nhà hàng mới đó chưa?", "Ooksä käyny = Oletko sinä käynyt."),
            GrammarRichExample("Khó", "**Tiiäksä**, monelta viimeinen bussi lähtee keskustasta?", "Cậu có biết mấy giờ chuyến xe buýt cuối chạy từ trung tâm không?", "Tiiäksä = Tiedätkö sinä."),
            GrammarRichExample("Khó", "**Eiks** meidän pitäny tavata aseman pääovella?", "Chẳng phải tụi mình đã hẹn gặp ở cửa chính nhà ga sao?", "Eiks = Eikö, pitäny = pitänyt.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Onks on sulla autoa?",
                rightFi = "Onks sulla autoa?",
                reasonVi = "'Onks' đã bao gồm động từ 'on' (= on + ko), không được lặp lại chữ 'on' thêm một lần nữa."
            ),
            GrammarMistakeItem(
                wrongFi = "Voitks sä tulla?",
                rightFi = "Voiks sä tulla?",
                reasonVi = "Trong văn nói, chữ -t của ngôi 'sä' biến mất trước -ks (voitko → voiks, tuletko → tuuks, oletko → ooks)."
            ),
            GrammarMistakeItem(
                wrongFi = "Onks teillä vapaita huoneita ensi viikonlopuksi?",
                rightFi = "Onko teillä vapaita huoneita ensi viikonlopuksi?",
                reasonVi = "Khi viết email đặt phòng khách sạn hoặc giao tiếp trang trọng, không dùng 'Onks'; phải viết đầy đủ 'Onko'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Onks (câu hỏi -ko) vs. anteeks / miks (rụng -i từ -ksi)",
                differenceVi = "Cùng kết thúc bằng '-ks', nhưng 'Onks / Voiks / Tuuks' đến từ đuôi hỏi '-ko/-kö'; còn 'anteeks / miks / valmiiks' đến từ đuôi '-ksi'.",
                exampleFi = "Miks sä et tuu? / Voiks sä tulla?",
                exampleVi = "Sao cậu không đến? / Cậu có thể đến không?"
            )
        ),
        registerComparisonVi = "Trong hội thoại tự nhiên, 'Onks / Voiks / Ooks / Tuuks' cực kỳ phổ biến và tạo cảm giác thân thiện. Tuy nhiên khi gửi email công việc hay thi viết YKI, luôn viết đủ '-ko/-kö'.",
        registerPairs = listOf(
            "Onko tämä paikka vapaa?" to "Onks tää paikka vapaa?",
            "Tuletko mukaan lounaalle?" to "Tuuks sä mukaan lounaalle?",
            "Oletko nähnyt avaimiani?" to "Ooksä nähny mun avaimia?",
            "Eikö se olekin helppoa?" to "Eiks se ookin helppoo?"
        ),
        memoryTipDetailedVi = "Thấy chữ '-ks' ở đầu câu hỏi = '-ko/-kö'! Cứ đọc tách ra: Onks = Onko, Ooks = Oletko, Tuuks = Tuletko, Meeks = Menetkö, Tiiäks = Tiedätkö.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển câu hỏi sang văn nói: 'Voitko soittaa minulle illalla?'",
                answerFi = "Voiks sä soittaa mulle illalla?",
                explanationVi = "Voitko → Voiks (sä), minulle → mulle."
            ),
            GrammarSelfCheckItem(
                promptVi = "Giải mã câu văn nói sau sang văn viết chuẩn: 'Ooksä jo syöny?'",
                answerFi = "Oletko sinä jo syönyt?",
                explanationVi = "Ooksä = Oletko sinä; syöny = syönyt."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển sang văn nói: 'Eikö tänään olekin perjantai?'",
                answerFi = "Eiks tänään ookin perjantai?",
                explanationVi = "Eikö → Eiks, olekin → ookin."
            )
        )
    ),

    "puhekieli_loppuheitto_i" to GrammarFormulaDetail(
        formulaId = "puhekieli_loppuheitto_i",
        meaningAndUsageVi = """
            Rụng âm cuối (loppuheitto) là hiện tượng lược bỏ nguyên âm cuối (-a/-ä, -i) hoặc phụ âm -t cuối từ khi nói nhanh, đặc biệt phổ biến ở vùng thủ đô Helsinki và miền Nam Phần Lan.
            Nhờ rụng âm cuối, các đuôi cách dài hai âm tiết trở nên gọn chỉ còn 1 âm tiết: talossa → talos, asemalla → asemal, bussista → bussist, anteeksi → anteeks, ollut → ollu.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Rụng -a/-ä ở 4 cách địa điểm dài (-ssa, -sta, -lla, -lta)",
                "-ssa/-ssä → -s (kaupassa → kaupas, tässä → täs) | -sta/-stä → -st (bussista → bussist, minusta → must) | -lla/-llä → -l (asemalla → asemal, minulla → mul) | -lta/-ltä → -lt (asemalta → asemalt)."
            ),
            GrammarFormationStep(
                "Bước 2: Rụng -i ở đuôi Translatiivi (-ksi) và Konditionaali (-isi)",
                "-ksi → -ks (anteeksi → anteeks, miksi → miks, valmiiksi → valmiiks) | -isi → -is (olisi → olis/ois, tulisi → tulis, menisi → menis, haluaisin → haluisin)."
            ),
            GrammarFormationStep(
                "Bước 3: Rụng -t cuối ở NUT-partisiippi (thì Perfekti & Quá khứ phủ định)",
                "-nut/-nyt → -nu/-ny: ollut → ollu, tullut → tullu, mennyt → menny, käynyt → käyny, syönyt → syöny, nähnyt → nähny. Hiện tượng này phổ biến trên TOÀN Phần Lan."
            ),
            GrammarFormationStep(
                "Bước 4: Rụng âm cuối ở từ nối, trạng từ và số đếm quen thuộc",
                "mutta → mut, että → et, kun/kuin → ku, sitten → sit, kohta → koht, kanssa → kans, yksi → yks, kaksi → kaks, viisi → viis, kuusi → kuus."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng quy tắc rụng âm cuối phổ biến",
                headers = listOf("Đuôi chuẩn", "Rút gọn", "Kirjakieli", "Puhekieli"),
                rows = listOf(
                    listOf("-ssa / -ssä", "-s", "kaupassa / tässä", "kaupas / täs"),
                    listOf("-sta / -stä", "-st", "kaupasta / tästä", "kaupast / täst"),
                    listOf("-lla / -llä", "-l", "asemalla / täällä", "asemal / tääl"),
                    listOf("-lta / -ltä", "-lt", "asemalta / kello viideltä", "asemalt / viidelt"),
                    listOf("-ksi", "-ks", "anteeksi / miksi", "anteeks / miks"),
                    listOf("-isi", "-is", "olisi / tulisi", "olis (ois) / tulis"),
                    listOf("-nut / -nyt", "-nu / -ny", "ollut / käynyt", "ollu / käyny"),
                    listOf("từ ngắn", "rụng cuối", "mutta / sitten / kanssa", "mut / sit / kans")
                )
            )
        ),
        exceptionsVi = listOf(
            "Không rụng âm cuối ở các đuôi cách ngắn dễ gây hiểu nhầm như Illatiivi (-Vn: kauppaan), Allatiivi (-lle: asemalle — vẫn giữ -lle, không cắt thành -l để tránh trùng Adessiivi!), hay Genetiivi (-n).",
            "Mức độ rụng âm tùy từng người và vùng miền: rụng -t ở '-nut/-nyt' (ollu, tullu) và rụng -i ở '-isi' (olis, tulis) hầu như ai cũng dùng; còn rụng '-ssa → -s' (kaupas) nghe rõ nhất ở vùng Nam Phần Lan (Helsinki, Turku)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Anteeks**, **mut** mä en kuullu.", "Xin lỗi, nhưng mình không nghe rõ.", "anteeks = anteeksi, mut = mutta, kuullu = kuullut."),
            GrammarRichExample("Dễ", "Mä oon nyt **kaupas**, tuun **koht** kotiin.", "Mình đang ở cửa hàng, lát nữa về nhà ngay.", "kaupas = kaupassa, koht = kohta."),
            GrammarRichExample("Trung bình", "**Miks** sä et **sanonu** mitään aikasemmin?", "Sao cậu không nói gì sớm hơn?", "miks = miksi, sanonu = sanonut."),
            GrammarRichExample("Trung bình", "**Olis** tosi kiva, jos sä **pääsisit** mukaan.", "Sẽ vui lắm nếu cậu có thể đi cùng.", "olis = olisi."),
            GrammarRichExample("Khó", "Mä nousin **bussist** **asemal** ja kävelin sielt kotiin.", "Mình xuống xe buýt ở ga rồi đi bộ từ đó về nhà.", "bussist = bussista, asemal = asemalla, sielt = sieltä."),
            GrammarRichExample("Khó", "**Must** tää suunnitelma ei **toimis** käytännös, **mut** kokeillaan **sit**.", "Theo mình kế hoạch này sẽ không chạy được trên thực tế, nhưng cứ thử vậy.", "must = minusta, toimis = toimisi, käytännös = käytännössä, sit = sitten.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Olen asunut Helsingis kolme vuotta.",
                rightFi = "Olen asunut Helsingissä kolme vuotta.",
                reasonVi = "Trong văn viết chuẩn không bao giờ cắt đuôi cách thành '-s'; phải viết đủ 'Helsingissä'."
            ),
            GrammarMistakeItem(
                wrongFi = "Mä menin asemal.",
                rightFi = "Mä menin asemalle.",
                reasonVi = "'asemal' là rút gọn của Adessiivi 'asemalla' (Ở nhà ga). Hướng TỚI nhà ga (Allatiivi 'asemalle') KHÔNG cắt thành 'asemal'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "talos (-ssa) vs. talost (-sta) vs. talol (-lla) vs. talolt (-lta)",
                differenceVi = "Chỉ khác nhau 1 phụ âm cuối (-s / -st / -l / -lt)! Khi nghe người Phần Lan nói nhanh, cần tinh tai phân biệt âm -t cuối ở '-st' và '-lt'.",
                exampleFi = "Oon tääl. ↔ Lähden täält.",
                exampleVi = "Mình đang ở đây (täällä). ↔ Mình rời khỏi đây (täältä)."
            )
        ),
        registerComparisonVi = "Hiểu quy tắc rụng âm cuối là chìa khóa vàng để nghe hiểu podcast, phim và hội thoại đời thực tại Phần Lan. Khi nói, bạn không bắt buộc phải rụng mọi âm cuối (nói 'kaupassa' vẫn rất tự nhiên), nhưng rụng '-nut → -nu' (ollu, tullu) và '-isi → -is' (olis) sẽ giúp giọng nói mềm mại hơn hẳn.",
        registerPairs = listOf(
            "Anteeksi, missä asema on?" to "Anteeks, mis asema on?",
            "En ole koskaan käynyt siellä." to "Mä en oo koskaan käyny siel.",
            "Olisi mukavaa tavata huomenna." to "Olis kiva tavata huomenna.",
            "Minusta se on valmiiksi hyvä." to "Must se on valmiiks hyvä."
        ),
        memoryTipDetailedVi = "Mẹo giải mã khi nghe: nghe thấy đuôi '-s / -st / -l / -lt / -ks / -is / -nu', hãy tự động 'bơm' lại nguyên âm bị thiếu (-ssa, -sta, -lla, -lta, -ksi, -isi, -nut) trong đầu!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Khôi phục về văn viết chuẩn: 'Mä tulin just kaupast ja oon nyt kotona.'",
                answerFi = "Minä tulin juuri kaupasta ja olen nyt kotona.",
                explanationVi = "kaupast = kaupasta, oon = olen, just = juuri."
            ),
            GrammarSelfCheckItem(
                promptVi = "Khôi phục về văn viết chuẩn: 'Olis kiva, jos sä et olis unohtanu sitä.'",
                answerFi = "Olisi mukavaa (kiva), jos sinä et olisi unohtanut sitä.",
                explanationVi = "olis = olisi, unohtanu = unohtanut."
            ),
            GrammarSelfCheckItem(
                promptVi = "Trong hai dạng 'asemal' và 'asemalt', dạng nào có nghĩa 'từ nhà ga'?",
                answerFi = "asemalt",
                explanationVi = "asemalt = asemalta (Ablatiivi: từ nhà ga), còn asemal = asemalla (Adessiivi: tại nhà ga)."
            )
        )
    ),

    "puhekieli_ea_oa_vokaalit" to GrammarFormulaDetail(
        formulaId = "puhekieli_ea_oa_vokaalit",
        meaningAndUsageVi = """
            Trong văn nói (puhekieli), khi một từ kết thúc bằng hai nguyên âm khác nhau với chữ cuối là -a hoặc -ä (như -ea, -eä, -oa, -ua, -ia, -iä), nguyên âm cuối thường bị ĐỒNG HÓA giống hệt nguyên âm đứng ngay trước nó, tạo thành một nguyên âm dài: vaikea → vaikee, tärkeä → tärkee, sanoa → sanoo, haluan → haluun, kahvia → kahvii.
            Đây là hiện tượng xảy ra ở cả tính từ, danh từ Partitiivi lẫn động từ nguyên mẫu và động từ chia ngôi!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Tính từ đuôi -ea / -eä → -ee",
                "korkea → korkee, vaikea → vaikee, nopea → nopee, oikea → oikee, ruskea → ruskee | tärkeä → tärkee, pimeä → pimee, kipeä → kipee, pehmeä → pehmee, hirveä → hirvee."
            ),
            GrammarFormationStep(
                "Bước 2: Động từ nguyên mẫu VT1 đuôi -oa / -ua / -yä / -öä → -oo / -uu / -yy / -öö",
                "sanoa → sanoo, kertoa → kertoo, katsoa → kattoo, puhua → puhuu, halua(a) → haluu, asua → asuu, kysyä → kysyy, pysyä → pysyy."
            ),
            GrammarFormationStep(
                "Bước 3: Động từ chia ngôi 1, 2 và phủ định có -ua- / -oa-",
                "haluan → haluun, haluat → haluut, en halua → en haluu | siivoan → siivoon, siivoat → siivoot, en siivoa → en siivoo | putoan → putoon."
            ),
            GrammarFormationStep(
                "Bước 4: Danh từ/tính từ ở Partitiivi đuôi -oa / -ua / -ia / -iä → -oo / -uu / -ii",
                "maitoa → maitoo, autoa → autoo, koulua → kouluu, kahvia → kahvii, uusia → uusii, kiviä → kivii, suomea → suomee, kaikkea → kaikkee."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Các nhóm đồng hóa nguyên âm cuối (Kirjakieli ↔ Puhekieli)",
                headers = listOf("Cặp nguyên âm", "Biến thành", "Kirjakieli", "Puhekieli"),
                rows = listOf(
                    listOf("-ea", "-ee", "nopea / vaikea / oikea", "nopee / vaikee / oikee"),
                    listOf("-eä", "-ee", "tärkeä / kipeä / pimeä", "tärkee / kipee / pimee"),
                    listOf("-oa", "-oo", "sanoa / kertoa / maitoa", "sanoo / kertoo / maitoo"),
                    listOf("-ua", "-uu", "haluan / puhua / koulua", "haluun / puhuu / kouluu"),
                    listOf("-ia / -iä", "-ii", "kahvia / uusia / kirjoja*", "kahvii / uusii (kirjoja giữ)"),
                    listOf("-yä / -öä", "-yy / -öö", "kysyä / näkyä / säilöä", "kysyy / näkyy / säilöö")
                ),
                footnoteVi = "Chỉ xảy ra khi hai nguyên âm đứng LIỀN NHAU. Nếu có phụ âm xen giữa (như kirjoja, taloja) thì KHÔNG đồng hóa."
            )
        ),
        exceptionsVi = listOf(
            "Một số từ 2 âm tiết rất ngắn như 'sika → sikaa' đã là nguyên âm dài sẵn nên giữ nguyên; các từ như 'asia' thường thành 'asiaa' chứ ít rút thành 'asii' ở Nominatiivi.",
            "Cẩn thận nhầm lẫn khi nghe: 'Mä haluun sanoo' (= Minä haluan sanoa) có chữ 'sanoo' giống hệt ngôi 3 hiện tại (hän sanoo), nhưng thực ra đó là động từ nguyên mẫu 'sanoa' bị đồng hóa!",
            "Tính từ 'oikea' và 'vaikea' sau khi thành 'oikee, vaikee' đôi khi vẫn nghe dạng chuẩn ở một số phương ngữ Đông Phần Lan."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tää tehtävä oli tosi **nopee** ja **helppoo**.", "Bài tập này làm nhanh thật và dễ nữa.", "nopee = nopea, helppoo = helppoa."),
            GrammarRichExample("Dễ", "Mä **haluun** juoda **kahvii** aamulla.", "Mình muốn uống cà phê vào buổi sáng.", "haluun = haluan, kahvii = kahvia."),
            GrammarRichExample("Trung bình", "Ulkona on jo ihan **pimee**, vaikka kello on vasta neljä.", "Ngoài trời đã tối om rồi dù mới bốn giờ.", "pimee = pimeä."),
            GrammarRichExample("Trung bình", "Mä en **haluu** **sanoo** mitään väärää.", "Mình không muốn nói điều gì sai đâu.", "haluu = halua, sanoo = sanoa (nguyên mẫu!)."),
            GrammarRichExample("Khó", "On **tärkee** **puhuu** **suomee** rohkeesti joka päivä.", "Điều quan trọng là dám nói tiếng Phần Lan mỗi ngày.", "tärkee = tärkeää/tärkeä, puhuu = puhua, suomee = suomea."),
            GrammarRichExample("Khó", "Voiks sä tuoda kaupasta **maitoo** ja **uusii** perunoita?", "Cậu có thể mua từ siêu thị sữa và khoai tây mới không?", "maitoo = maitoa, uusii = uusia.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Mä haluun syö nyt.",
                rightFi = "Mä haluun syödä nyt.",
                reasonVi = "Chỉ các nguyên mẫu kết thúc bằng hai nguyên âm (-oa/-ua/-ea/-yä) mới đồng hóa thành nguyên âm dài. 'syödä' là VT2 (-dä), không rút thành 'syö' (có vùng nói 'syyä', nhưng chuẩn nhất vẫn là 'syödä')."
            ),
            GrammarMistakeItem(
                wrongFi = "Suomen kieli on välillä vaikee, mutta se on tärkee oppia.",
                rightFi = "Suomen kieli on välillä vaikeaa, mutta se on tärkeää oppia.",
                reasonVi = "Trong bài thi viết YKI, phải khôi phục đầy đủ dạng văn viết 'vaikeaa / tärkeää', không viết 'vaikee / tärkee'."
            ),
            GrammarMistakeItem(
                wrongFi = "Mä en haluun sanoo mitään.",
                rightFi = "Mä en haluu sanoo mitään.",
                reasonVi = "Phủ định văn nói bỏ đuôi ngôi '-n': khẳng định 'mä haluun', phủ định phải là 'mä en haluu' (và 'sanoo' ở đây là nguyên mẫu 'sanoa' bị đồng hóa oa → oo)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "sanoo (ngôi 3: hän sanoo) vs. sanoo (nguyên mẫu văn nói: sanoa)",
                differenceVi = "Nhìn vào vị trí trong câu để phân biệt: đứng sau động từ khiếm khuyết (voin, haluun, pitää) thì 'sanoo/kertoo/puhuu' là nguyên mẫu; đứng làm động từ chính sau chủ ngữ (se sanoo) thì là ngôi 3.",
                exampleFi = "Se sanoo, et se haluu sanoo jotain.",
                exampleVi = "Nó nói (hän sanoo) rằng nó muốn nói (sanoa) điều gì đó."
            )
        ),
        registerComparisonVi = "Đồng hóa nguyên âm cuối (-ea → -ee, -oa → -oo, -ua → -uu, -ia → -ii) là đặc sản nghe hiểu của tiếng Phần Lan giao tiếp. Trong văn viết chuẩn luôn phải khôi phục lại nguyên âm -a/-ä gốc.",
        registerPairs = listOf(
            "Minä haluan puhua suomea." to "Mä haluun puhuu suomee.",
            "Tämä on todella tärkeää." to "Tää on tosi tärkee(tä).",
            "Voitko kertoa minulle?" to "Voiks sä kertoo mulle?",
            "Ostan maitoa ja kahvia." to "Mä ostan maitoo ja kahvii."
        ),
        memoryTipDetailedVi = "Mẹo 'kéo dài chữ áp chót': khi thấy từ văn nói kết thúc bằng -ee, -oo, -uu, -ii mà không khớp từ điển, hãy thử đổi chữ cuối lại thành -a hoặc -ä (nopee → nopea, maitoo → maitoa, kahvii → kahvia)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển câu văn nói về văn viết chuẩn: 'Mä en haluu puhuu siitä nyt.'",
                answerFi = "Minä en halua puhua siitä nyt.",
                explanationVi = "haluu → halua (thân phủ định), puhuu → puhua (nguyên mẫu)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Đổi các từ sau sang dạng đồng hóa văn nói: 'vaikea', 'tärkeä', 'maitoa', 'kahvia'.",
                answerFi = "vaikee, tärkee, maitoo, kahvii",
                explanationVi = "ea/eä → ee, oa → oo, ia → ii."
            ),
            GrammarSelfCheckItem(
                promptVi = "Trong câu 'Se haluu kertoo sulle yhen jutun', hai chữ 'haluu' và 'kertoo' tương ứng với dạng văn viết nào?",
                answerFi = "haluaa (ngôi 3 số ít) và kertoa (nguyên mẫu)",
                explanationVi = "haluaa rút thành haluu; kertoa đồng hóa oa → oo thành kertoo."
            )
        )
    )
)
