package com.example.data

/**
 * Rich grammar formula details — Batch 10 (Formulas #73–#80):
 * Tính từ + Elatiivi (kiinnostunut/ylpeä), Tính từ + Illatiivi (tyytyväinen/valmis),
 * Nguyên nhân–kết quả (vaikuttaa/johtua/riippua), So sánh (verrata/erota/muistuttaa),
 * Phù hợp & giác quan (sopia/kuulua/maistua), Inessiivi (onnistua/pärjätä/käydä),
 * Chăm lo & phản ánh (huolehtia/valittaa), Động từ + A-infinitiivi (päättää/yrittää/aikoa).
 */
val grammarDetailBatch10: Map<String, GrammarFormulaDetail> = mapOf(
    "rektio_olla_kiinnostunut_ylpea" to GrammarFormulaDetail(
        formulaId = "rektio_olla_kiinnostunut_ylpea",
        meaningAndUsageVi = """
            **Tính từ + Elatiivi (*-sta/-stä* — *kiinnostunut, ylpeä, varma, innostunut, huolissaan, riippuvainen, pahoillaan, onnellinen*):** Không chỉ động từ mà rất nhiều **tính từ & cụm trạng thái đi với *olla*** cũng đòi danh từ theo sau chia ở **Elatiivi (-sta/-stä)**!

            **Nhóm tính từ + Elatiivi ăn điểm cao trong giao tiếp & thi YKI:**
            • **olla kiinnostunut** (quan tâm/hứng thú với): *Olen kiinnostunut **historiasta***.
            • **olla innostunut** (hào hứng với): *Olen innostunut **uudesta työstä***.
            • **olla ylpeä** (tự hào về): *Olen ylpeä **sinusta***!
            • **olla varma** (chắc chắn về): *Olen varma **asiasta***.
            • **olla huolissaan** (lo lắng về — đổi hậu tố sở hữu theo ngôi!): *Olen **huolissani** **terveydestäni***.
            • **olla pahoillaan** (lấy làm tiếc về — đổi hậu tố sở hữu!): *Olen **pahoillani** **myöhästymisestä***.
            • **olla riippuvainen** (phụ thuộc vào), **olla tietoinen** (nhận thức rõ về), **olla onnellinen / iloinen / surullinen** (vui/buồn về).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia tính từ theo SỐ ÍT hoặc SỐ NHIỀU của chủ ngữ!",
                detailVi = "• **Số ít (*minä, sinä, hän*):** *Olen **kiinnostunut***, *Hän on **ylpeä***, *Oletko **varma**?*\n• **Số nhiều (*me, te, he*):** tính từ chia **Partitiivi số nhiều** (hoặc Nominatiivi số nhiều ở vài từ):\n  - *kiinnostunut → **kiinnostuneita*** (*Me olemme kiinnostuneita taiteesta* — thân *-nee-* + *-ita*!)\n  - *innostunut → **innostuneita*** (*Lapset ovat innostuneita matkasta*)\n  - *ylpeä → **ylpeitä*** (*Olemme ylpeitä teistä!*)\n  - *varma → **varmoja*** (*He ovat varmoja voitosta*)\n  - *riippuvainen → **riippuvaisia***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia hậu tố sở hữu cho 'huolissaan' và 'pahoillaan' theo 6 ngôi!",
                detailVi = "• **minä:** *olen **huolissani** / **pahoillani***\n• **sinä:** *olet **huolissasi** / **pahoillasi***\n• **hän / he:** *on / ovat **huolissaan** / **pahoillaan***\n• **me:** *olemme **huolissamme** / **pahoillamme***\n• **te:** *olette **huolissanne** / **pahoillanne***"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chia danh từ / đại từ / động từ (-misesta) theo sau sang Elatiivi (-sta/-stä)",
                detailVi = "• Danh từ: *Olen kiinnostunut **suomen kielestä***.\n• Động từ: *Olen innostunut **matkustamisesta*** (-minen → -misesta).\n• Cả mệnh đề: *Olen varma **siitä**, että onnistut.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tính từ Rektio Elatiivi (Số ít vs. Số nhiều + Ví dụ)",
                headers = listOf("Số ít (minä olen...)", "Số nhiều (me olemme...)", "Nghĩa & Ví dụ (+ -sta/-stä)"),
                rows = listOf(
                    listOf("kiinnostunut", "kiinnostuneita", "quan tâm: kiinnostunut musiikista"),
                    listOf("innostunut", "innostuneita", "hào hứng: innostunut ideasta"),
                    listOf("ylpeä", "ylpeitä", "tự hào: ylpeä lapsistani"),
                    listOf("varma", "varmoja", "chắc chắn: varma vastauksesta"),
                    listOf("riippuvainen", "riippuvaisia", "phụ thuộc: riippuvainen puhelimesta"),
                    listOf("tietoinen", "tietoisia", "biết rõ: tietoinen riskeistä"),
                    listOf("huolissani / -aan", "huolissamme / -aan", "lo lắng: huolissani sinusta"),
                    listOf("pahoillani / -aan", "pahoillamme / -aan", "lấy làm tiếc: pahoillani virheestä")
                ),
                footnoteVi = "Cẩn thận: 'kiinnostunut' là phân từ NUT-partisiippi nên thân số nhiều đổi thành 'kiinnostuneita' (KHÔNG viết 'kiinnostunutja'!)."
            )
        ),
        exceptionsVi = listOf(
            "**huolissaan** và **pahoillaan** thực chất là danh từ ở Inessiivi/Adessiivi số nhiều gắn hậu tố sở hữu, nên **KHÔNG** đổi sang Partitiivi số nhiều — chỉ đổi hậu tố sở hữu theo chủ ngữ (*Olen huolissani, Olemme huolissamme, He ovat huolissaan*).",
            "**olla pahoillaan** là cách xin lỗi trang trọng cực kỳ lịch sự cho email YKI: ***Olen todella pahoillani** tapahtuneesta / viivästyksestä* (Tôi vô cùng lấy làm tiếc về sự việc/sự chậm trễ)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Olen todella **kiinnostunut suomalaisesta luonnosta**.", "Tôi rất quan tâm đến thiên nhiên Phần Lan.", "kiinnostunut + Elatiivi."),
            GrammarRichExample("Dễ", "Äiti on **ylpeä sinusta** ja **iloinen tuloksestasi**!", "Mẹ rất tự hào về con và vui mừng về kết quả của con!", "ylpeä / iloinen + -sta/-stä."),
            GrammarRichExample("Trung bình", "Olemme **innostuneita uudesta kurssista**, mutta olemme hieman **huolissamme kokeesta**.", "Chúng tôi hào hứng với khóa học mới nhưng hơi lo lắng về kỳ thi.", "Số nhiều me: innostuneita; huolissamme (hậu tố -mme!)."),
            GrammarRichExample("Trung bình", "Olen **pahoillani myöhästymisestäni** — en ollut **varma aikataulusta**.", "Tôi rất tiếc vì đến muộn — tôi đã không chắc chắn về lịch trình.", "pahoillani + -stä; varma + -sta."),
            GrammarRichExample("Khó", "Nykyään monet nuoret ovat **riippuvaisia älypuhelimista**, eivätkä kaikki ole **tietoisia** sen **haitoista**.", "Ngày nay nhiều bạn trẻ phụ thuộc vào điện thoại thông minh, và không phải ai cũng nhận thức được tác hại của nó.", "Số nhiều: riippuvaisia, tietoisia + Elatiivi số nhiều."),
            GrammarRichExample("Khó", "Olemme **varmoja siitä**, että hakijat ovat **kiinnostuneita tästä työpaikasta** ja **opiskelemisesta**.", "Chúng tôi chắc chắn rằng các ứng viên quan tâm đến công việc này và việc học tập.", "varmoja siitä, että...; kiinnostuneita + -sta / -misesta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Olen kiinnostunut musiikkiin / musiikissa.", "Olen kiinnostunut musiikista.", "kiinnostunut luôn đòi Elatiivi (-sta/-stä), không dùng -ssa (ảnh hưởng 'in' tiếng Anh)!"),
            GrammarMistakeItem("Me olemme kiinnostunut taiteesta.", "Me olemme kiinnostuneita taiteesta.", "Chủ ngữ số nhiều (me, te, he) bắt buộc đổi kiinnostunut → kiinnostuneita!"),
            GrammarMistakeItem("Minä olen huolissaan sinusta.", "Minä olen huolissani sinusta.", "Hậu tố sở hữu của huolissaan/pahoillaan phải khớp với chủ ngữ: minä → huolissani, sinä → huolissasi, me → huolissamme!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Olen kiinnostunut (Elatiivi) vs. Olen tyytyväinen (Illatiivi)",
                differenceVi = "Rất hay bị trộn lẫn ở B1! Nhóm **cảm xúc xuất phát/quan tâm** (*kiinnostunut, innostunut, ylpeä, varma, huolissaan*) dùng **Elatiivi (-sta/-stä)**. Nhóm **đánh giá hướng vào/thái độ đối với** (*tyytyväinen, valmis, pettynyt, kyllästynyt, tottunut*) dùng **Illatiivi (-Vn/-seen)**!",
                exampleFi = "Olen **kiinnostunut työstä** (-stä) ja **tyytyväinen palkkaan** (-Vn).",
                exampleVi = "Học thành 2 cột đối lập sẽ nhớ chắc hơn gấp đôi!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, hậu tố sở hữu ở *huolissani / pahoillani* vẫn thường được giữ (*Oon huolissani, Oon pahoillani*), hoặc đôi khi dùng *huolissaan* nhẹ trong nói nhanh; đuôi *-sta/-stä* rút gọn thành *-st* (*Oon kiinnostunu siit*).",
        registerPairs = listOf(
            "Olen todella kiinnostunut siitä." to "Mä oon tosi kiinnostunu siit.",
            "Olemme ylpeitä sinusta." to "Me ollaan ylpeit susta.",
            "Olen pahoillani myöhästymisestä." to "Oon pahoillani myöhästymisest / Sori ku myöhästyin."
        ),
        memoryTipDetailedVi = "**Mẹo 'Bộ 6 Elatiivi cảm xúc':** **Kiinnostunut** (quan tâm) · **Innostunut** (hào hứng) · **Ylpeä** (tự hào) · **Varma** (chắc chắn) · **Huolissani** (lo lắng) · **Pahoillani** (tiếc) → TẤT CẢ đều kéo **-sta/-stä**! Và nhớ chia số nhiều **kiinnostuneita / ylpeitä / varmoja**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'He ovat ____ (kiinnostunut) ____ (suomalainen design).'", "kiinnostuneita / suomalaisesta designista", "Chủ ngữ số nhiều → kiinnostuneita; Rektio Elatiivi → suomalaisesta designista."),
            GrammarSelfCheckItem("2. Điền đúng dạng của 'huolissaan' và danh từ: 'Me olemme ____ ____ (ilmastonmuutos).'", "huolissamme / ilmastonmuutoksesta", "Chủ ngữ me → huolissamme; Elatiivi → ilmastonmuutoksesta."),
            GrammarSelfCheckItem("3. Dịch lịch sự: 'Tôi rất tự hào về bạn và chắc chắn về thành công (onnistuminen) của bạn.'", "Olen todella ylpeä sinusta ja varma onnistumisestasi.", "ylpeä + sinusta; varma + onnistumisestasi.")
        )
    ),

    "rektio_olla_tyytyvainen_valmis" to GrammarFormulaDetail(
        formulaId = "rektio_olla_tyytyvainen_valmis",
        meaningAndUsageVi = """
            **Tính từ + Illatiivi (*-Vn / -hVn / -seen* — *tyytyväinen, valmis, kyllästynyt, tottunut, pettynyt, rakastunut, ihastunut, syyllinen*):** Đây là nhóm tính từ & phân từ đối lập với nhóm Elatiivi (#73), luôn ép danh từ theo sau chia ở **Illatiivi (Mihin?)**!

            **Nhóm tính từ Illatiivi cực kỳ phổ biến trong đời sống & YKI B1–B2:**
            • **olla tyytyväinen** (hài lòng với): *Olen tyytyväinen **asuntooni*** (trái nghĩa: *olla **tyytymätön** + Illatiivi*).
            • **olla valmis** (sẵn sàng cho): *Olen valmis **kokeeseen*** (hoặc với động từ: *Olen valmis **lähtemään*** [-maan/-mään]!).
            • **olla kyllästynyt** (chán ngấy): *Olen kyllästynyt **talveen***.
            • **olla tottunut** (quen với): *Olen tottunut **aikaisiin aamuihin***.
            • **olla pettynyt** (thất vọng về): *Olen pettynyt **tulokseen***.
            • **olla rakastunut / ihastunut** (đang yêu / đang mê): *Hän on ihastunut **uuteen opettajaan***.
            • **olla syyllinen** (có tội / có lỗi trong): *Hän ei ole syyllinen **onnettomuuteen***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia tính từ / phân từ sang số nhiều khi chủ ngữ là me / te / he",
                detailVi = "• **tyytyväinen** → số nhiều: **tyytyväisiä** (*Olemme tyytyväisiä palveluun*).\n• **valmis** → số nhiều: **valmiita** (*Oletteko valmiita matkaan?*).\n• **kyllästynyt / tottunut / pettynyt / rakastunut** (phân từ *-nut*) → số nhiều: **kyllästyneitä, tottuneita, pettyneitä, rakastuneita**!"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia danh từ theo sau sang Illatiivi (luôn THÂN MẠNH!)",
                detailVi = "• *palvelu → **palveluun***, *tulos → **tulokseen***, *koe → **kokeeseen***, *palkka → **palkkaan***, *talvi → **talveen***, *sää → **säähän***, *hän → **häneen***, *se → **siihen***.\n• Nếu theo sau là **động từ**: dùng **-maan/-mään** (với *valmis, tottunut*: *Olen valmis **aloittamaan***) hoặc **-miseen** (với *tyytyväinen, kyllästynyt, pettynyt*: *Olen kyllästynyt **odottamiseen***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tính từ Rektio Illatiivi (Số ít, Số nhiều & Ví dụ)",
                headers = listOf("Số ít (minä olen...)", "Số nhiều (me olemme...)", "Nghĩa & Ví dụ (+ Illatiivi)"),
                rows = listOf(
                    listOf("tyytyväinen", "tyytyväisiä", "hài lòng: tyytyväinen tulokseen"),
                    listOf("tyytymätön", "tyytymättömiä", "không hài lòng: tyytymätön palveluun"),
                    listOf("valmis", "valmiita", "sẵn sàng: valmis kokeeseen / lähtemään"),
                    listOf("kyllästynyt", "kyllästyneitä", "chán ngấy: kyllästynyt sateeseen"),
                    listOf("tottunut", "tottuneita", "quen với: tottunut kylmään säähän"),
                    listOf("pettynyt", "pettyneitä", "thất vọng: pettynyt päätökseen"),
                    listOf("ihastunut / rakastunut", "ihastuneita / rakastuneita", "mê / yêu: ihastunut tähän paikkaan"),
                    listOf("syyllinen", "syyllisiä", "có lỗi trong: syyllinen virheeseen")
                ),
                footnoteVi = "Mẹo nhanh: Mọi phân từ tạo từ động từ Illatiivi (#68: tottua, kyllästyä, pettyä, ihastua, rakastua) đều giữ nguyên Rektio Illatiivi!"
            )
        ),
        exceptionsVi = listOf(
            "**valmis** khi nói sẵn sàng làm hành động gì thì dùng **-maan/-mään** (*Olen valmis **auttamaan*** = Tôi sẵn sàng giúp đỡ) — tự nhiên hơn hẳn *-miseen*!",
            "**allerginen** (dị ứng) và **kateellinen** (ghen tị) dùng **Allatiivi (-lle)**, KHÔNG phải Illatiivi: *Olen allerginen **koirille***, *Olen kateellinen **sinulle***!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Olen todella **tyytyväinen uuteen puhelimeeni**.", "Tôi rất hài lòng với chiếc điện thoại mới của mình.", "tyytyväinen + Illatiivi (uuteen puhelimeeni)."),
            GrammarRichExample("Dễ", "Oletko **valmis matkaan** ja **lähtemään** nyt?", "Bạn đã sẵn sàng cho chuyến đi và sẵn sàng xuất phát bây giờ chưa?", "valmis + Illatiivi danh từ (matkaan) / -maan động từ (lähtemään)."),
            GrammarRichExample("Trung bình", "Monet suomalaiset ovat maaliskuussa jo **kyllästyneitä talveen** ja **pimeyteen**.", "Nhiều người Phần Lan vào tháng Ba đã chán ngấy mùa đông và bóng tối rồi.", "Số nhiều: kyllästyneitä + Illatiivi."),
            GrammarRichExample("Trung bình", "Asiakkaat olivat **pettyneitä hitaaseen palveluun** ja **tyytymättömiä hintoihin**.", "Khách hàng thất vọng về dịch vụ chậm chạp và không hài lòng với giá cả.", "hidas → hitaaseen; tyytymätön → tyytymättömiä + hintoihin."),
            GrammarRichExample("Khó", "Olemme **tottuneita kovaan pakkaseen**, joten olemme aina **valmiita** talven **haasteisiin**.", "Chúng tôi đã quen với cái lạnh âm độ khắc nghiệt nên luôn sẵn sàng cho những thử thách của mùa đông.", "Số nhiều: tottuneita, valmiita + Illatiivi."),
            GrammarRichExample("Khó", "En ole **tyytyväinen siihen**, miten asia hoidettiin, enkä ole **valmis hyväksymään** tätä ehdotusta.", "Tôi không hài lòng với cách vấn đề được xử lý, và tôi không sẵn sàng chấp nhận đề xuất này.", "tyytyväinen siihen, miten...; valmis + -mään.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Olen tyytyväinen palkasta / palkalla.", "Olen tyytyväinen palkkaan.", "tyytyväinen (và tyytymätön) luôn đòi Illatiivi (-Vn/-seen), KHÔNG dùng -sta hay -lla!"),
            GrammarMistakeItem("Olen pettynyt tuloksesta.", "Olen pettynyt tulokseen.", "pettyä và pettynyt đòi Illatiivi (tulokseen), đừng nhầm sang Elatiivi!"),
            GrammarMistakeItem("Olemme valmis lähteä.", "Olemme valmiita lähtemään.", "1) Chủ ngữ 'me' → valmiita (số nhiều); 2) valmis + động từ đòi -maan/-mään (lähtemään)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Olen kyllästynyt sateeseen (Illatiivi) vs. Olen väsynyt työhön / työstä",
                differenceVi = "*kyllästynyt* (chán ngấy về mặt tinh thần) luôn đòi **Illatiivi** (*sateeseen*). *väsynyt* (mệt mỏi về thể chất) thường đi với **Illatiivi** khi mệt mỏi vì lặp đi lặp lại (*väsynyt jatkuvaan kiireeseen*) hoặc **Elatiivi** khi nêu nguyên nhân (*väsynyt työstä*).",
                exampleFi = "Olen **kyllästynyt** tähän rutiiniin. (Illatiivi bắt buộc)",
                exampleVi = "Dùng Illatiivi cho nhóm tyytyväinen/valmis/pettynyt/kyllästynyt/tottunut luôn chuẩn 100%!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cấu trúc Illatiivi giữ nguyên hoàn toàn (*Oon tyytyväinen tähän, Oon valmis lähtee, Oon kyllästyny tähän säähän*), chỉ rút ngắn phân từ *-nut → -nu* và bỏ *-n* ở *-maan* (*valmis lähtee*).",
        registerPairs = listOf(
            "Olen tyytyväinen tulokseen." to "Mä oon tyytyväinen tulokseen.",
            "Olen kyllästynyt tähän sateeseen." to "Mä oon kyllästyny tähän sateeseen.",
            "Oletteko valmiita lähtemään?" to "Ootteks te valmiit lähtee?"
        ),
        memoryTipDetailedVi = "**Mẹo '5 chữ vàng Illatiivi':** **Tyytyväinen** (hài lòng) · **Valmis** (sẵn sàng) · **Pettynyt** (thất vọng) · **Kyllästynyt** (chán ngấy) · **Tottunut** (quen với) → LUÔN đi với **Illatiivi (-Vn / -hVn / -seen)**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Olen todella tyytyväinen ____ (uusi asunto) ja valmis ____ (muuttaa).'", "uuteen asuntoon / muuttamaan", "tyytyväinen + Ill. (uuteen asuntoon); valmis + -maan (muuttamaan)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'He olivat ____ (pettynyt) ____ (huono palvelu) ja ____ (korkea hinta).'", "pettyneitä / huonoon palveluun / korkeaan hintaan", "Số nhiều: pettyneitä; Rektio Illatiivi cho cả hai danh từ."),
            GrammarSelfCheckItem("3. Chọn đúng cách: 'Olen kiinnostunut ____ (kurssi), mutta kyllästynyt ____ (kotitehtävät).'", "kurssista / kotitehtäviin", "kiinnostunut → Elatiivi (kurssista); kyllästynyt → Illatiivi số nhiều (kotitehtäviin).")
        )
    ),

    "rektio_vaikuttaa_johtua_riippua" to GrammarFormulaDetail(
        formulaId = "rektio_vaikuttaa_johtua_riippua",
        meaningAndUsageVi = """
            **Rektio Nguyên nhân – Kết quả (*vaikuttaa, johtua, riippua, johtaa, perustua*):** Đây là bộ động từ "xương sống" của **văn nghị luận, báo chí và bài viết luận YKI B2** dùng để phân tích nguyên nhân, hệ quả và mối quan hệ phụ thuộc!

            **Nhớ hướng mũi tên cực logic:**
            • **ĐI VÀO kết quả (Illatiivi -Vn/-seen):**
              - **vaikuttaa** (tác động / ảnh hưởng ĐẾN): *Uni vaikuttaa **terveyteen***.
              - **johtaa** (dẫn ĐẾN): *Liiallinen stressi johtaa **uupumukseen***.
              - **perustua** (dựa VÀO / căn cứ trên): *Päätös perustuu **tutkimukseen***.
            • **XUẤT PHÁT TỪ nguyên nhân (Elatiivi -sta/-stä):**
              - **johtua** (bắt nguồn TỪ / là do): *Myöhästyminen johtuu **liikenteestä***.
              - **riippua** (phụ thuộc VÀO / tùy thuộc TỪ): *Hinta riippuu **laadusta***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Nhớ K-P-T chuẩn của 5 động từ B2 này",
                detailVi = "• **vaikuttaa (VT1, tt → t):** *vaikutan, vaikuttaa*, QK: *vaikutti* (3 âm tiết → rụng a!).\n• **johtua (VT1, ht → hd):** *johdun, johtuu*, QK: *johtui*.\n• **riippua (VT1, pp → p):** *riipun, riippuu*, QK: *riippui*.\n• **johtaa (VT1, ht → hd):** *johdan, johtaa*, QK: *johti* (đầu o → rụng a!).\n• **perustua (VT1):** *perustun, perustuu*, QK: *perustui*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Đặt đúng chiều mũi tên (Tác động/Dẫn tới → Illatiivi; Do từ/Tùy từ → Elatiivi)",
                detailVi = "• **A vaikuttaa B:hen** (A ảnh hưởng lên B) · **A johtaa B:hen** (A dẫn đến B).\n• **B johtuu A:sta** (B là do A) · **B riippuu A:sta** (B phụ thuộc vào A)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Khi phía sau là MỆNH ĐỀ PHỤ (câu hỏi hoặc *että*): dùng đại từ đệm 'siihen / siitä'!",
                detailVi = "• *Sää vaikuttaa **siihen**, lähdemmekö retkelle.*\n• *Onnistuminen riippuu **siitä**, kuinka paljon harjoittelet.*\n• *Ongelma johtuu **siitä**, ettei rahaa ole tarpeeksi.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng so sánh bộ 5 động từ Nguyên nhân – Kết quả (YKI B2)",
                headers = listOf("Động từ", "Nghĩa", "Cách Rektio", "Ví dụ chuẩn"),
                rows = listOf(
                    listOf("vaikuttaa", "ảnh hưởng đến", "Illatiivi (-Vn/-seen)", "Liikunta vaikuttaa terveyteen."),
                    listOf("johtaa", "dẫn đến", "Illatiivi (-Vn/-seen)", "Kiire voi johtaa virheisiin."),
                    listOf("perustua", "dựa trên", "Illatiivi (-Vn/-seen)", "Arvio perustuu faktoihin."),
                    listOf("johtua", "là do, bắt nguồn từ", "Elatiivi (-sta/-stä)", "Viivästys johtuu lumimyrskystä."),
                    listOf("riippua", "phụ thuộc vào", "Elatiivi (-sta/-stä)", "Kaikki riippuu tilanteesta.")
                ),
                footnoteVi = "Cẩn thận nghĩa thứ 2 của 'vaikuttaa': 'vaikuttaa + Ablatiivi (-lta/-ltä)' nghĩa là 'trông có vẻ / có ấn tượng là' (Hän vaikuttaa mukavalta = Anh ấy có vẻ dễ mến)!"
            )
        ),
        exceptionsVi = listOf(
            "**Phân biệt 2 nghĩa của *vaikuttaa*:**\n  1. *vaikuttaa + **Illatiivi*** = **ảnh hưởng đến** (*Tämä päätös vaikuttaa **elämääni***).\n  2. *vaikuttaa + **Ablatiivi (-lta/-ltä)*** = **có vẻ như** (*Suunnitelma vaikuttaa **hyvältä*** ≈ *kuulostaa hyvältä*!).",
            "**Phân biệt *johtaa* vs. *johtua*:** chỉ khác 1 chữ nguyên âm! *joht**aa** (+ Ill.)* = dẫn tới kết quả (nguyên nhân → kết quả); *joht**ua** (+ Elat.)* = bắt nguồn từ nguyên nhân (kết quả ← nguyên nhân)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Sää **vaikuttaa** paljon **mielialaan**.", "Thời tiết ảnh hưởng rất nhiều đến tâm trạng.", "vaikuttaa + Illatiivi (mielialaan)."),
            GrammarRichExample("Dễ", "Se **riippuu säästä** ja **ajasta**.", "Chuyện đó tùy thuộc vào thời tiết và thời gian.", "riippua + Elatiivi (säästä, ajasta)."),
            GrammarRichExample("Trung bình", "Junan myöhästyminen **johtui teknisestä viasta**.", "Việc tàu bị trễ là do sự cố kỹ thuật.", "johtua + Elatiivi (vika → viasta, k→∅!)."),
            GrammarRichExample("Trung bình", "Hän **vaikuttaa** todella **ystävälliseltä**, mutta päätös **perustuu kokemukseen**.", "Anh ấy có vẻ rất thân thiện, nhưng quyết định dựa trên kinh nghiệm.", "vaikuttaa + -ltä ('có vẻ'); perustua + Illatiivi."),
            GrammarRichExample("Khó", "Pitkäaikainen univaje **vaikuttaa keskittymiskykyyn** ja voi **johtaa vakaviin terveysongelmiin**.", "Thiếu ngủ kéo dài ảnh hưởng đến khả năng tập trung và có thể dẫn đến các vấn đề sức khỏe nghiêm trọng.", "vaikuttaa / johtaa + Illatiivi."),
            GrammarRichExample("Khó", "Työllistyminen **riippuu siitä**, kuinka hyvin kielitaito kehittyy, eikä epäonnistuminen aina **johdu** **siitä**, ettei yrittäisi.", "Việc có việc làm phụ thuộc vào khả năng ngôn ngữ phát triển tốt đến đâu, và thất bại không phải lúc nào cũng do không cố gắng.", "riippua / johtua + siitä + mệnh đề phụ.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tämä vaikuttaa minun elämässä / elämästä.", "Tämä vaikuttaa elämääni.", "vaikuttaa ('ảnh hưởng') luôn đi với Illatiivi (elämääni), KHÔNG dùng -ssa hay -sta!"),
            GrammarMistakeItem("Se riippuu säähän / säässä.", "Se riippuu säästä.", "riippua (phụ thuộc vào) luôn đòi Elatiivi (-sta/-stä), khác hẳn tiếng Việt 'vào'!"),
            GrammarMistakeItem("Ongelma johtaa kiireestä.", "Ongelma johtuu kiireestä (hoặc: Kiire johtaa ongelmaan).", "Không trộn lẫn 'johtaa' (dẫn ĐẾN + Ill.) và 'johtua' (là DO từ + Elat.)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "A johtaa B:hen (Illatiivi) ↔ B johtuu A:sta (Elatiivi)",
                differenceVi = "Hai chiều đảo ngược nhau của cùng 1 quan hệ nhân quả! Dùng đổi chiều qua lại trong bài viết YKI B2 giúp câu văn sắc sảo và tránh lặp từ.",
                exampleFi = "Liukas tie **johti onnettomuuteen**. = Onnettomuus **johtui liukkaasta tiestä**.",
                exampleVi = "Đường trơn dẫn đến tai nạn = Tai nạn bắt nguồn từ đường trơn."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, *riippua siitä* và *johtua siitä* rất phổ biến (*Se riippuu siit, sataaks*; *Se johtuu siit*), còn *vaikuttaa* và *johtaa* dùng nhiều trong tin tức, bài luận và công việc.",
        registerPairs = listOf(
            "Se riippuu täysin säästä." to "Se riippuu ihan sääst.",
            "Se johtuu siitä, että minulla on kiire." to "Se johtuu siit, et mul on kiire.",
            "Tämä idea vaikuttaa erittäin hyvältä." to "Tää idea vaikuttaa tosi hyvält."
        ),
        memoryTipDetailedVi = "**Mẹo 'Mũi tên đi VÀO vs. đi RA':**\n• Nguyên nhân **→** Kết quả (**vaikuttaa, johtaa, perustua**) → mũi tên hướng vào → **Illatiivi (-Vn/-seen)**!\n• Kết quả **←** Nguyên nhân (**johtua, riippua**) → nguồn xuất phát ra → **Elatiivi (-sta/-stä)**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Ruokavalio vaikuttaa ____ (terveys), ja väsymys johtuu usein ____ (stressi).'", "terveyteen / stressistä", "vaikuttaa + Ill. (terveys → terveyteen); johtua + Elat. (stressistä)."),
            GrammarSelfCheckItem("2. Viết lại đảo chiều bằng 'johtua': 'Kova tuuli johti sähkökatkoon.'", "Sähkökatko johtui kovasta tuulesta.", "Đưa kết quả lên làm chủ ngữ + johtui + Elatiivi (kovasta tuulesta)."),
            GrammarSelfCheckItem("3. Hoàn thành câu: 'Lähdemmekö retkelle? — Se riippuu ____ (se), paistaako aurinko.'", "siitä", "riippua đòi Elatiivi → đại từ đệm 'siitä' trước câu hỏi gián tiếp.")
        )
    ),

    "rektio_muistuttaa_verrata_erota" to GrammarFormulaDetail(
        formulaId = "rektio_muistuttaa_verrata_erota",
        meaningAndUsageVi = """
            **Rektio So sánh & Khác biệt (*verrata, erota, muistuttaa*):** Ba động từ cực kỳ hữu ích khi so sánh văn hóa, đất nước, sản phẩm, hoặc kể chuyện trong bài nói & viết YKI B1–B2.

            **Rektio chính xác từng động từ:**
            • **verrata** (so sánh A với B): **Partitiivi (A) + Illatiivi (B)** (*Vertaan **Suomea** **Vietnamiin*** = Tôi so sánh Phần Lan với Việt Nam).
            • **erota** (khác biệt với / rời bỏ): **Elatiivi (-sta/-stä)** (*Suomi eroaa **Ruotsista*** = Phần Lan khác Thụy Điển; *Hän erosi **työstään*** = Anh ấy nghỉ việc).
            • **muistuttaa** có **2 nghĩa & 2 Rektio**:
              1. **"trông giống / gợi nhớ đến":** + **Partitiivi** (*Hän muistuttaa **äitiään*** = Cô ấy trông giống mẹ mình).
              2. **"nhắc nhở ai về việc gì":** + **Partitiivi (ai) + Elatiivi (về gì)** (*Muistutin **häntä** **kokouksesta*** = Tôi đã nhắc anh ấy về cuộc họp).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · CHÚ Ý ĐẶC BIỆT: K-P-T ngược của 'verrata' (rr → rt!)",
                detailVi = "• **verrata (VT4, K-P-T ngược rr → rt!):** *vertaan, vertaat, vertaa, vertaamme, vertaatte, vertaavat* (QK: *vertasin*; PĐ: *en vertaa / en verrannut*!).\n• **erota (VT4):** *eroan, eroat, eroaa...* (QK: *erosin*; PĐ: *en eroa / en eronnut*).\n• **muistuttaa (VT1, tt → t):** *muistutan, muistutat, muistuttaa...* (QK: *muistutin*; PĐ: *en muistuta / en muistuttanut*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Lắp đúng khung Rektio khi so sánh trong câu",
                detailVi = "• *verrata* + **Partitiivi** + **Illatiivi** (cũng có cụm phân từ cực hay: ***verrattuna + Illatiivi*** = 'so với...': *Helsinkiin **verrattuna** Oulu on pieni*!).\n• *erota* + **Elatiivi** (*Miten suomen kieli eroaa **englannista**?*).\n• *muistuttaa* + **Partitiivi** (+ **Elatiivi** nếu là nghĩa 'nhắc nhở')."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia & Rektio của verrata, erota, muistuttaa",
                headers = listOf("Động từ", "minä (Hiện tại / QK)", "Rektio", "Ví dụ chuẩn"),
                rows = listOf(
                    listOf("verrata (VT4 rr→rt)", "vertaan / vertasin", "Part. + Ill.", "Vertaan hintaa toiseen kauppaan."),
                    listOf("erota (VT4)", "eroan / erosin", "Elatiivi (-sta)", "Tämä eroaa täysin edellisestä."),
                    listOf("muistuttaa (giống)", "muistutan / muistutin", "Partitiivi", "Poika muistuttaa isäänsä."),
                    listOf("muistuttaa (nhắc)", "muistutan / muistutin", "Part. + Elat.", "Muistutan sinua kokouksesta.")
                ),
                footnoteVi = "Cụm vàng cho bài luận B2: 'Johonkin verrattuna' (So với cái gì đó) — VD: 'Viime vuoteen verrattuna hinnat ovat nousseet.'"
            )
        ),
        exceptionsVi = listOf(
            "**erota** ngoài nghĩa 'khác với' còn có nghĩa **'ly hôn'** (*He erosivat* / *Hän erosi **puolisostaan***) và **'từ chức / nghỉ việc'** (*Hän erosi **tehtävästään***) — cả 3 nghĩa đều đi với **Elatiivi (-sta/-stä)**!",
            "**verrata** trong dạng bị động/phân từ dùng thân nguyên mẫu **rr**: *verrataan, verrattiin, **verrattuna*** (*Suomeen verrattuna* — 2 chữ r!). Còn ở hiện tại/quá khứ chủ động nâng lên **rt**: *vertaan, vertaa, vertasin*!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Miten Suomi **eroaa Vietnamista**?", "Phần Lan khác Việt Nam như thế nào?", "erota + Elatiivi (Vietnamista)."),
            GrammarRichExample("Dễ", "Hän **muistuttaa** todella paljon **äitiään**.", "Cô ấy trông rất giống mẹ của mình.", "muistuttaa ('giống') + Partitiivi (äitiään)."),
            GrammarRichExample("Trung bình", "**Muistutin häntä** **hammaslääkäriajasta**, ettei hän unohtaisi sitä.", "Tôi đã nhắc anh ấy về lịch hẹn nha sĩ để anh ấy không quên.", "muistuttaa ('nhắc') + Partitiivi (häntä) + Elatiivi (-ajasta)."),
            GrammarRichExample("Trung bình", "Ennen ostamista **vertaan** aina **tuotteita toisiinsa** verkossa.", "Trước khi mua tôi luôn so sánh các sản phẩm với nhau trên mạng.", "verrata (rr→rt: vertaan) + Part. pl. (tuotteita) + Ill. (toisiinsa)."),
            GrammarRichExample("Khó", "**Viime kesään verrattuna** tämä kesä on ollut sateisempi ja **eroaa** täysin **odotuksistamme**.", "So với mùa hè năm ngoái thì mùa hè này mưa nhiều hơn và khác hoàn toàn so với kỳ vọng của chúng tôi.", "Illatiivi + verrattuna (cụm so sánh B2); erota + Elatiivi."),
            GrammarRichExample("Khó", "Tämä vanha kaupunginosa **muistuttaa tunnelmaltaan** Keski-Eurooppaa, vaikka sen arkkitehtuuri **eroaa** hieman **muista alueista**.", "Khu phố cổ này gợi nhớ Trung Âu về bầu không khí dù kiến trúc của nó hơi khác các khu vực khác.", "muistuttaa + Part. (Keski-Eurooppaa); erota + Elat. pl.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minä verraan Suomea ja Vietnamia.", "Minä vertaan Suomea Vietnamiin.", "1) verrata có K-P-T ngược rr→rt (vertaan); 2) vật thứ 2 chia Illatiivi (Vietnamiin)!"),
            GrammarMistakeItem("Suomi eroaa Ruotsia / Ruotsiin.", "Suomi eroaa Ruotsista.", "erota luôn đòi Elatiivi (-sta/-stä: tách biệt RA KHỎI cái gì)!"),
            GrammarMistakeItem("Muistutin hänelle kokouksesta.", "Muistutin häntä kokouksesta.", "Người được nhắc nhở sau 'muistuttaa' chia ở Partitiivi (häntä), KHÔNG dùng -lle!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "verrata (Part. + Ill.) vs. vertailla (Partitiivi)",
                differenceVi = "*verrata* = so sánh đối chiếu A với B (*Vertaan **tätä** **tuohon***). *vertailla* (VT3: *vertailen*) = so sánh nhiều thứ với nhau (*Vertailen **hintoja*** = Tôi so sánh giá cả — chỉ cần Partitiivi!).",
                exampleFi = "**Vertailin** eri puhelimia ja **vertasin** uutta mallia vanhaan.",
                exampleVi = "Hai động từ anh em rất hữu ích khi nói về mua sắm và đánh giá!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cả 3 động từ này dùng y hệt chuẩn kirjakieli về Rektio (*Tää muistuttaa sua*, *Muistuta mua siit*, *Se eroaa ihan täysin siit*), chỉ rút gọn nhẹ phát âm cuối.",
        registerPairs = listOf(
            "Muistuta minua siitä huomenna." to "Muistuta mua siit huomenna.",
            "Hän muistuttaa paljon isäänsä." to "Se muistuttaa paljo sen isää.",
            "Tämä eroaa täysin edellisestä." to "Tää eroaa ihan täysin edellisest."
        ),
        memoryTipDetailedVi = "**Mẹo 'So sánh 3 chiều':** **Vertaan** A-Part. **→** B-Ill. (đặt A vào cạnh B); **Eroaa** **←** B-Elat. (tách khỏi B); **Muistuttaa** = giống (+ Part.) / nhắc nhở (+ Part. + -sta)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia hiện tại ngôi 'minä' & điền Rektio: '____ (verrata) uutta ____ (asunto) vanhaan ____ (asunto).'", "Vertaan / asuntoa / asuntoon", "verrata (rr→rt) → vertaan; Part. (asuntoa) + Ill. (asuntoon)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Miten elämä Suomessa eroaa ____ (elämä) ____ (kotimaasi)?'", "elämästä kotimaassasi", "erota đòi Elatiivi (elämästä)."),
            GrammarSelfCheckItem("3. Dịch: 'Hãy nhắc tôi về cuộc họp vào ngày mai nhé!'", "Muistuta minua kokouksesta huomenna!", "muistuttaa + Part. (minua) + Elat. (kokouksesta).")
        )
    ),

    "rektio_kuulua_sopia_kelvata" to GrammarFormulaDetail(
        formulaId = "rektio_kuulua_sopia_kelvata",
        meaningAndUsageVi = """
            **Rektio Phù hợp, Thuộc về & Giác quan (*sopia, kuulua, kelvata* + *maistua, näyttää, tuntua, kuulostaa, tuoksua, haista*):** Nhóm động từ mô tả sự tương thích, quyền sở hữu, thành viên và cảm nhận 5 giác quan xuất hiện liên tục trong hội thoại hàng ngày!

            **3 nhóm Rektio cốt lõi:**
            1. **sopia / kelvata (phù hợp / chấp nhận được):**
               • Phù hợp với **NGƯỜI / lịch trình**: **Allatiivi (-lle)** (*Tämä aika sopii **minulle***; *Tämä kelpaa **meille***).
               • Phù hợp với **VẬT / KHÔNG GIAN / MÀU SẮC**: **Illatiivi (-Vn/-seen)** (*Sohva sopii **olohuoneeseen***; *Solmio sopii **paitaan***).
            2. **kuulua (thuộc về / tình hình):**
               • Thuộc quyền sở hữu của **NGƯỜI** / hỏi thăm sức khỏe: **Allatiivi (-lle)** (*Tämä kirja kuuluu **minulle***; *Mitä **sinulle** kuuluu?*).
               • Thuộc vào **TỔ CHỨC / NHÓM / GIÁ CẢ**: **Illatiivi (-Vn/-seen)** (*Kuulun **urheiluseuraan***; *Hintaan kuuluu **aamiainen***).
            3. **6 động từ GIÁC QUAN → Ablatiivi (-lta/-ltä):** *maistua* (có vị), *näyttää* (trông có vẻ), *tuntua* (cảm thấy), *kuulostaa* (nghe có vẻ), *tuoksua* (thơm mùi), *haista* (hôi mùi) + **-lta/-ltä**!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Ghi nhớ K-P-T đặc biệt của 'sopia' và 'kelvata'",
                detailVi = "• **sopia (VT1, p → v!):** *sovin, sovit, sopii, sovimme, sovitte, sopivat* (QK: *sovin, sopi*; PĐ: *en sovi / en sopinut*).\n• **kelvata (VT4, K-P-T ngược v → p!):** *kelpaan, kelpaat, kelpaa...* (QK: *kelpasin*; PĐ: *en kelpaa / en kelvannut*).\n• **kuulua (VT1):** *kuulun, kuuluu*, QK: *kuului*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Phân biệt nhanh NGƯỜI (-lle) vs. VẬT/NHÓM (-Vn) cho 'sopia' và 'kuulua'",
                detailVi = "• *Aika sopii **minulle**.* (Người → **-lle**) ↔ *Matto sopii **huoneeseen**.* (Vật/phòng → **Illatiivi**).\n• *Laukku kuuluu **hänelle**.* (Người → **-lle**) ↔ *Aamiainen kuuluu **hintaan**.* (Bao gồm trong giá → **Illatiivi**)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dùng Ablatiivi (-lta/-ltä) cho cả 6 động từ giác quan",
                detailVi = "• *Ruoka maistuu **hyvältä*** · *Näytät **väsyneeltä*** · *Kangas tuntuu **pehmeältä*** · *Idea kuulostaa **mahtavalta*** · *Kahvi tuoksuu **tuoreelta*** · *Maito haisee **pahalta***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Rektio nhóm Phù hợp, Thuộc về & 6 Giác quan",
                headers = listOf("Động từ", "Cách Rektio", "Ví dụ chuẩn"),
                rows = listOf(
                    listOf("sopia (người / đồ vật)", "-lle (người) / Ill. (vật)", "Aika sopii minulle. / Väri sopii seinään."),
                    listOf("kuulua (sở hữu / thành viên)", "-lle (người) / Ill. (nhóm)", "Avain kuuluu hänelle. / Kuulun liittoon."),
                    listOf("kelvata (kelpaa)", "Allatiivi (-lle)", "Tämä ratkaisu kelpaa minulle hyvin."),
                    listOf("maistua / tuoksua / haista", "Ablatiivi (-lta/-ltä)", "Keitto maistuu hyvältä ja tuoksuu yrteiltä."),
                    listOf("näyttää / kuulostaa / tuntua", "Ablatiivi (-lta/-ltä)", "Suunnitelma kuulostaa kivalta ja tuntuu oikealta.")
                ),
                footnoteVi = "Lưu ý 2 nghĩa của 'sopia': 'sopia + -lle/-Vn' (phù hợp) vs. 'sopia + Elatiivi (-sta)' = THỎA THUẬN VỀ việc gì (Sovimme aikataulusta = Chúng tôi đã thỏa thuận về lịch trình)!"
            )
        ),
        exceptionsVi = listOf(
            "**sopia + Elatiivi (-sta)** mang nghĩa **'thỏa thuận / chốt với nhau về điều gì'**: *Sovimme **tapaamisesta** kello viideksi* (Chúng tôi hẹn gặp lúc 5 giờ)!",
            "Với 6 động từ giác quan, khi đi với **danh từ** cũng dùng Ablatiivi (*Tämä maistuu **kanelilta*** = Món này có vị quế; *Hän näyttää **opettajalta*** = Trông anh ấy giống giáo viên)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Mitä **sinulle kuuluu**? — Kiitos hyvää! Sopiiko tiistai **sinulle**?", "Bạn khỏe không? — Cảm ơn, tôi khỏe! Thứ Ba có hợp với bạn không?", "kuulua / sopia + Allatiivi (sinulle)."),
            GrammarRichExample("Dễ", "Tämä pulla **maistuu hyvältä** ja **tuoksuu kanelilta**!", "Chiếc bánh ngọt này có vị ngon và thơm mùi quế!", "maistua / tuoksua + Ablatiivi."),
            GrammarRichExample("Trung bình", "Hotellin **hintaan kuuluu** aamiainen, ja tämä huone **kelpaa meille** mainiosti.", "Giá phòng khách sạn đã bao gồm bữa sáng, và căn phòng này rất ổn với chúng tôi.", "kuulua + Illatiivi (hintaan); kelvata + Allatiivi (meille)."),
            GrammarRichExample("Trung bình", "Uusi matto **sopii** hyvin **olohuoneeseen**, ja se **tuntuu** ihanan **pehmeältä**.", "Tấm thảm mới rất hợp với phòng khách và sờ vào thấy mềm dễ chịu.", "sopia + Illatiivi (olohuoneeseen); tuntua + Ablatiivi."),
            GrammarRichExample("Khó", "Suunnitelma **kuulostaa** aluksi **haastavalta**, mutta **sovimme** jo **yksityiskohdista** tiimin kanssa.", "Kế hoạch ban đầu nghe có vẻ thách thức, nhưng chúng tôi đã thống nhất các chi tiết với cả nhóm rồi.", "kuulostaa + Abl.; sopia + Elat. = thỏa thuận về!"),
            GrammarRichExample("Khó", "**Kuulun** paikalliseen **kuoroon**, ja harjoituksissa kaikki **näyttävät iloisilta** ja **innostuneilta**.", "Tôi là thành viên của dàn hợp xướng địa phương, và trong buổi tập ai trông cũng vui vẻ và hào hứng.", "kuulua + Illatiivi (kuoroon); näyttää + Ablatiivi số nhiều!")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tämä ruoka maistuu hyvä / Idea kuulostaa kiva.", "Tämä ruoka maistuu hyvältä / Idea kuulostaa kivalta.", "6 động từ giác quan BẮT BUỘC chia tính từ/danh từ ở Ablatiivi (-lta/-ltä)!"),
            GrammarMistakeItem("Aamiainen kuuluu hinnassa.", "Aamiainen kuuluu hintaan.", "'bao gồm trong giá' trong tiếng Phần là 'kuuluu hintaan' (Illatiivi, không dùng -ssa!)."),
            GrammarMistakeItem("Tämä aika sopii minua / Kelvaa minulle.", "Tämä aika sopii minulle / Kelpaa minulle.", "1) sopia/kelvata + người dùng -lle; 2) kelvata có K-P-T ngược v→p (kelpaa)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Tuntuu hyvältä (Ablatiivi) vs. On hyvä (Nominatiivi)",
                differenceVi = "*Tämä on **hyvä*** = Đây là sự thật khách quan ('Cái này tốt'). *Tämä tuntuu **hyvältä*** = Cảm nhận chủ quan ('Cái này mang lại cảm giác tốt/ổn').",
                exampleFi = "Työ on **vaikeaa**, mutta se ei **tunnu** liian **raskaalta**.",
                exampleVi = "Dùng động từ giác quan + -lta/-ltä làm câu văn tự nhiên và tinh tế hơn hẳn!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cấu trúc này dùng cực kỳ nhiều mỗi ngày: *Mitä sulle kuuluu?*, *Sopii mulle!*, *Kelpaa!*, *Kuulostaa hyvält!*, *Maistuu hyvält!*, *Näyttää kivalta / kivalt*.",
        registerPairs = listOf(
            "Tämä aika sopii minulle hyvin." to "Tää aika sopii mulle hyvin.",
            "Se kuulostaa todella hyvältä!" to "Se kuulostaa tosi hyvält!",
            "Mitä sinulle kuuluu?" to "Mitä sulle kuuluu?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Người → -LLE · Nhóm/Vật → Illatiivi · 6 Giác quan → -LTA/-LTÄ':**\n• Với người (*sopia, kuulua, kelvata*): **-lle** (*minulle*).\n• Với tổ chức/giá/phòng (*kuulua, sopia*): **Illatiivi** (*hintaan, huoneeseen*).\n• Với 6 giác quan (*maistua, näyttää, tuntua, kuulostaa, tuoksua, haista*): luôn **-lta/-ltä**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Hinta ____ (kuulua) -> Aamiainen kuuluu ____ (hinta), ja tämä huone sopii ____ (me).'", "hintaan / meille", "kuulua + vật/giá → Ill. (hintaan); sopia + người → All. (meille)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Tämä takki näyttää ____ (kallis), mutta kangas tuntuu ____ (mukava).'", "kalliilta / mukavalta", "näyttää & tuntua đòi Ablatiivi (-lta/-ltä); kallis → kalliilta."),
            GrammarSelfCheckItem("3. Chia ngôi 'hän' hiện tại của 'kelvata' và 'minä' quá khứ của 'sopia'.", "kelpaa / sovin", "kelvata (v→p: kelpaa); sopia (p→v: sovin).")
        )
    ),

    "rektio_onnistua_epaonnistua_parjata" to GrammarFormulaDetail(
        formulaId = "rektio_onnistua_epaonnistua_parjata",
        meaningAndUsageVi = """
            **Rektio Inessiivi (*-ssa/-ssä* — *onnistua, epäonnistua, pärjätä, käydä, viihtyä*):** Nhóm động từ cốt lõi ép danh từ theo sau chia ở **Inessiivi (-ssa/-ssä)** (hoặc **Adessiivi -lla/-llä** nếu là địa điểm/hoạt động nhóm ngoài như *kurssilla, Tampereella*)!

            **5 động từ "hay gặp nhất mỗi ngày":**
            • **onnistua** (thành công trong): *Onnistuin **kokeessa*** (Tôi đã làm bài thi thành công).
            • **epäonnistua** (thất bại trong): *Epäonnistuin **ajokokeessa*** (Tôi trượt bài thi lái xe).
            • **pärjätä** (xoay xở ổn, làm tốt trong): *Pärjään jo hyvin **suomen kielessä / töissä***.
            • **käydä** (ghé qua rồi về — CỰC QUAN TRỌNG!): *Käyn **kaupassa / Suomessa / Tampereella / saunassa / lääkärissä*** (KHÔNG BAO GIỜ dùng *kauppaan* với *käydä*!).
            • **viihtyä** (cảm thấy thoải mái/dễ chịu, thích sống ở): *Viihdyn todella hyvin **Helsingissä / uudessa työssäni***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Ghi nhớ K-P-T & nhóm động từ của cả 5 từ",
                detailVi = "• **onnistua / epäonnistua (VT1):** *onnistun, onnistuu*, QK: *onnistuin*.\n• **pärjätä (VT4):** *pärjään, pärjäät, pärjää...*, QK: *pärjäsin*, PĐ: *en pärjää / en pärjännyt*.\n• **käydä (VT2, QK bất quy tắc!):** *käyn, käy*, QK: ***kävin, kävi***, PĐ: *en käy / en käynyt*.\n• **viihtyä (VT1, ht → hd):** *viihdyn, viihdyt, viihtyy...*, QK: *viihdyin*, PĐ: *en viihdy / en viihtynyt*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia danh từ theo sau ở Missä (-ssa/-ssä hoặc -lla/-llä); với động từ dùng -maan/-massa!",
                detailVi = "• Danh từ: *kokeessa, työssä, kaupassa, koulussa, kurssilla, Tampereella*.\n• Động từ theo sau **onnistua / epäonnistua**: dùng **-maan/-mään** (*Onnistuin **löytämään** hyvän asunnon* = Tôi đã tìm được căn hộ tốt!).\n• Động từ theo sau **käydä**: dùng **-massa/-mässä** (*Käyn **uimassa / syömässä / lenkillä*** = Tôi đi bơi / đi ăn rồi về!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Rektio nhóm Inessiivi (-ssa/-ssä) & dạng đi với động từ",
                headers = listOf("Động từ", "minä (Hiện tại / QK)", "Với danh từ (Missä)", "Với động từ"),
                rows = listOf(
                    listOf("onnistua", "onnistun / onnistuin", "kokeessa / tehtävässä", "+ -maan (löytämään)"),
                    listOf("epäonnistua", "epäonnistun / epäonnistuin", "kokeessa / yrityksessä", "+ -maan (saamaan)"),
                    listOf("pärjätä (VT4)", "pärjään / pärjäsin", "töissä / suomen kielessä", "—"),
                    listOf("käydä (VT2)", "käyn / kävin (!)", "kaupassa / Tampereella", "+ -massa (uimassa)"),
                    listOf("viihtyä (ht→hd)", "viihdyn / viihdyin", "Helsingissä / työssäni", "—")
                ),
                footnoteVi = "Cẩn thận: 'käydä' luôn ngầm hiểu ĐI ĐẾN ĐÓ RỒI QUAY VỀ (khứ hồi), nên KHÔNG dùng Illatiivi (-Vn) mà luôn dùng Missä (-ssa/-lla)!"
            )
        ),
        exceptionsVi = listOf(
            "**käydä** đi với **töissä** (số nhiều: *Käyn töissä* = Tôi đi làm), **koulussa** (*Käyn koulussa* = Tôi đang đi học), **saunassa**, **lääkärissä** (đi khám bác sĩ), **suihkussa** (đi tắm vòi sen), **kävelyllä / lenkillä** (-llä).",
            "**käydä + -massa** (*Kävin **katsomassa** ystävää*) nghĩa là ghé thăm ai đó rồi về — cực kỳ tự nhiên trong tiếng Phần Lan!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Käyn** nopeasti **kaupassa** ja sitten **suihkussa**.", "Tôi ghé nhanh siêu thị rồi đi tắm.", "käydä luôn đi với Inessiivi (-ssa)."),
            GrammarRichExample("Dễ", "**Viihdyn** todella hyvin **Suomessa** ja **uudessa koulussani**.", "Tôi cảm thấy rất thoải mái ở Phần Lan và ở ngôi trường mới của mình.", "viihtyä (ht→hd: viihdyn) + Inessiivi."),
            GrammarRichExample("Trung bình", "**Onnistuin** hyvin **suomen kokeessa**, enkä **epäonnistunut** missään **tehtävässä**.", "Tôi đã làm bài thi tiếng Phần Lan tốt và không bị trượt bài nào.", "onnistua / epäonnistua + Inessiivi."),
            GrammarRichExample("Trung bình", "**Pärjään** jo hyvin **töissä** suomeksi, vaikka alussa jännitin.", "Tôi đã xoay xở rất ổn ở chỗ làm bằng tiếng Phần dù lúc đầu hơi hồi hộp.", "pärjätä (VT4: pärjään) + Inessiivi (töissä)."),
            GrammarRichExample("Khó", "**Kävimme** kesällä **Tampereella** ja **kävimme** samalla **uimassa** järvessä.", "Mùa hè chúng tôi đã ghé Tampere và nhân tiện đi bơi ở hồ.", "käydä → kävimme; Tampere dùng hệ ngoài (-lla); käydä + -massa (uimassa)."),
            GrammarRichExample("Khó", "**Onnistuimme löytämään** mukavan asunnon keskustasta, ja koko perheemme **viihtyy** siellä **erittäin hyvin**.", "Chúng tôi đã tìm được một căn hộ dễ chịu ở trung tâm, và cả gia đình tôi sống ở đó rất thoải mái.", "onnistua + -maan (löytämään); viihtyä + siellä (Missä!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Käyn kauppaan / Kävin Suomeen viime vuonna.", "Käyn kaupassa / Kävin Suomessa viime vuonna.", "käydä BẮT BUỘC đi với Missä (-ssa/-lla), KHÔNG BAO GIỜ dùng Mihin (-Vn/-lle)!"),
            GrammarMistakeItem("Onnistuin kokeeseen / Pärjään työhön.", "Onnistuin kokeessa / Pärjään työssä.", "onnistua, epäonnistua, pärjätä đòi Inessiivi (-ssa/-ssä)!"),
            GrammarMistakeItem("Kävin uimaan / Viihtyn täällä.", "Kävin uimassa / Viihdyn täällä.", "1) käydä + động từ đòi -massa/-mässä (uimassa); 2) viihtyä có K-P-T thuận ht→hd (viihdyn)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Menen kauppaan (Illatiivi) vs. Käyn kaupassa (Inessiivi)",
                differenceVi = "*Menen kauppaan* = Tôi đi đến siêu thị (chỉ nhấn mạnh chiều ĐI TỚI). *Käyn kaupassa* = Tôi ghé siêu thị mua đồ rồi quay về (nhấn mạnh cả chuyến đi khứ hồi!).",
                exampleFi = "Huomenna **menen** Turkuun (đi tới đó). ≠ Viime kesänä **kävin** Turussa (đã ghé thăm rồi về).",
                exampleVi = "Khi kể 'tôi đã từng đi du lịch ở nước X', người Phần luôn dùng 'Olen käynyt X:ssä'!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cả 5 động từ này dùng y nguyên Rektio Inessiivi, chỉ rút gọn âm cuối *-ssa → -s, -massa → -mas*: *Käyn kaupas, Kävin uimas, Viihdyn tääl hyvin, Pärjään iha hyvi*.",
        registerPairs = listOf(
            "Käyn nopeasti kaupassa." to "Mä käyn nopeesti kaupas.",
            "Olen käynyt uimassa." to "Mä oon käyny uimas.",
            "Viihdyn täällä todella hyvin." to "Mä viihdyn tääl tosi hyvin."
        ),
        memoryTipDetailedVi = "**Mẹo 'Bộ 5 INESSIIVI (-ssa)':** **Käydä** (ghé qua rồi về — nhớ *kävin*!) · **Onnistua** (thành công) · **Epäonnistua** (thất bại) · **Pärjätä** (xoay xở ổn) · **Viihtyä** (thoải mái sống ở) → Cả 5 luôn đi với **Missä (-ssa/-ssä / -lla/-llä)**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Eilen ____ (käydä — minä) ____ (kirjasto) ja ____ (uida).'", "kävin / kirjastossa / uimassa", "käydä quá khứ là 'kävin'; địa điểm dùng -ssa; động từ dùng -massa (uimassa)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Toivottavasti ____ (onnistua — sinä) ____ (YKI-testi) ja ____ (viihtyä — sinä) ____ (uusi työ).'", "onnistut / YKI-testissä / viihdyt / uudessa työssä", "onnistua & viihtyä (ht→hd: viihdyt) đòi Inessiivi."),
            GrammarSelfCheckItem("3. Sửa lỗi sai: 'Olen käynyt Lappiin kahdesti.'", "Olen käynyt Lapissa kahdesti.", "käydä đòi Missä (-ssa: Lappi → Lapissa, pp→p!), không dùng Illatiivi!")
        )
    ),

    "rektio_huolehtia_valittaa_huomauttaa" to GrammarFormulaDetail(
        formulaId = "rektio_huolehtia_valittaa_huomauttaa",
        meaningAndUsageVi = """
            **Rektio Chăm lo, Quan tâm & Phản ánh (*huolehtia, välittää, pitää huolta, valittaa, huomauttaa, kärsiä* + Elatiivi *-sta/-stä*):** Đây là nhóm động từ cực kỳ hữu ích khi viết **email khiếu nại / phản ánh (YKI Viesti)** và **thảo luận chủ đề gia đình, sức khỏe, xã hội (B1–B2)**!

            **Tất cả 6 động từ đều đòi Elatiivi (-sta/-stä):**
            • **huolehtia** (chăm lo, lo liệu cho): *Huolehdin **koirasta / laskuista***.
            • **pitää huolta** (chăm sóc, giữ gìn): *Pidän huolta **terveydestäni***.
            • **välittää** (quan tâm thật lòng đến): *Välitän **ystävistäni***.
            • **valittaa** (phàn nàn, khiếu nại về): *Valitin **melusta / palvelusta***.
            • **huomauttaa** (nhắc nhở, lưu ý, chỉ ra lỗi về): *Opettaja huomautti **virheestä***.
            • **kärsiä** (chịu đựng, mắc phải bệnh/vấn đề): *Kärsin **päänsärystä / unettomuudesta***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Nhớ K-P-T thuận chuẩn xác cho cả 6 động từ (đều là VT1!)",
                detailVi = "• **huolehtia (ht → hd):** *huolehdin, huolehtii*, QK: *huolehdin, huolehti*.\n• **välittää (tt → t):** *välitän, välittää*, QK: *välitin, välitti*.\n• **valittaa (tt → t):** *valitan, valittaa*, QK: *valitin, valitti*.\n• **huomauttaa (tt → t):** *huomautan, huomauttaa*, QK: *huomautin, huomautti*.\n• **kärsiä (không K-P-T):** *kärsin, kärsii*, QK: *kärsin, kärsi*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia danh từ / đại từ theo sau sang Elatiivi (-sta / -stä)",
                detailVi = "• *terveys → **terveydestä***, *melu → **melusta***, *palvelu → **palvelusta***, *lapsi → **lapsista***, *ympäristö → **ympäristöstä***, *unettomuus → **unettomuudesta***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 6 động từ Chăm lo & Phản ánh (+ Elatiivi -sta/-stä)",
                headers = listOf("Động từ (VT1)", "minä (Hiện tại / QK)", "Nghĩa", "Ví dụ (+ -sta/-stä)"),
                rows = listOf(
                    listOf("huolehtia (ht→hd)", "huolehdin / huolehdin", "chăm lo, lo liệu", "Huolehdin koirasta ja kasveista."),
                    listOf("pitää huolta", "pidän / pidin huolta", "chăm sóc, giữ gìn", "Pidä huolta itsestäsi!"),
                    listOf("välittää (tt→t)", "välitän / välitin", "quan tâm (tình cảm)", "Välitän paljon perheestäni."),
                    listOf("valittaa (tt→t)", "valitan / valitin", "phàn nàn, khiếu nại", "Asiakas valitti huonosta palvelusta."),
                    listOf("huomauttaa (tt→t)", "huomautan / huomautin", "nhắc nhở, chỉ ra lỗi", "Naapuri huomautti melusta."),
                    listOf("kärsiä", "kärsin / kärsin", "chịu đựng, mắc phải", "Hän kärsii kovasta päänsärystä.")
                ),
                footnoteVi = "Cẩn thận: 'välittää' (quan tâm, có chấm ä!) vs. 'valittaa' (phàn nàn, chữ a!) — sai 1 dấu chấm là đổi nghĩa hoàn toàn!"
            )
        ),
        exceptionsVi = listOf(
            "**Cặp từ dễ viết nhầm cực nguy hiểm:** **välittää** (quan tâm/yêu thương: *Välitän sinusta*) ≠ **valittaa** (phàn nàn/khiếu nại: *Valitan melusta*)! Luôn kiểm tra kỹ *ä* hay *a*!",
            "**pitää huolta** (giữ chữ *huolta* cố định ở Partitiivi, chỉ chia động từ *pitää* + danh từ đối tượng ở Elatiivi: *Pidämme huolta **ympäristöstä***)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Pidä huolta itsestäsi** ja **terveydestäsi**!", "Hãy chăm sóc bản thân và sức khỏe của bạn nhé!", "pitää huolta + Elatiivi (itsestäsi, terveydestäsi)."),
            GrammarRichExample("Dễ", "**Huolehdin** naapurin **koirasta** viikonloppuna.", "Cuối tuần tôi chăm sóc chú chó của hàng xóm.", "huolehtia (ht→hd: huolehdin) + Elatiivi."),
            GrammarRichExample("Trung bình", "**Välitän** sinusta paljon, mutta en voi sietää sitä, kun hän aina **valittaa säästä**.", "Tôi rất quan tâm đến bạn, nhưng tôi không chịu nổi khi anh ấy lúc nào cũng phàn nàn về thời tiết.", "Đối chiếu cặp välittää (ä) vs. valittaa (a)!"),
            GrammarRichExample("Trung bình", "Monet ihmiset **kärsivät** talvella **väsymyksestä** ja **päänsärystä**.", "Nhiều người vào mùa đông bị mệt mỏi và đau đầu.", "kärsiä + Elatiivi (väsymys → väsymyksestä; päänsärky → päänsärystä)."),
            GrammarRichExample("Khó", "Kirjoitan teille **valittaakseni** **rikkinäisestä tuotteesta**, josta **huomautin** jo viime viikolla.", "Tôi viết thư cho quý công ty để khiếu nại về sản phẩm bị hỏng mà tôi đã phản ánh từ tuần trước.", "Câu mở đầu email khiếu nại cực chuẩn cho YKI Viesti!"),
            GrammarRichExample("Khó", "Yhteiskunnan täytyy **huolehtia ikäihmisistä** ja **välittää** myös **luonnon monimuotoisuudesta**.", "Xã hội phải chăm lo cho người cao tuổi và cũng cần quan tâm đến sự đa dạng sinh học của thiên nhiên.", "huolehtia / välittää + Elatiivi.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Valitan sinusta (khi ý muốn nói 'Tôi quan tâm đến bạn!').", "Välitän sinusta.", "NHẦM DẤU CHẤM: 'valittaa' = phàn nàn; 'välittää' = quan tâm!"),
            GrammarMistakeItem("Huolehdin koiraa / Kärsin päänsärkyä.", "Huolehdin koirasta / Kärsin päänsärystä.", "huolehtia và kärsiä đều đòi Elatiivi (-sta/-stä), không dùng Partitiivi!"),
            GrammarMistakeItem("Minä huolehtin lapsista.", "Minä huolehdin lapsista.", "huolehtia có K-P-T thuận ht → hd (huolehdin, huolehdit, huolehdimme)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "välittää (-sta) vs. huolehtia (-sta)",
                differenceVi = "*välittää* nhấn mạnh **tình cảm, sự coi trọng trong lòng** (*Välitän ystävistäni* = Tôi quan tâm/thương bạn bè). *huolehtia* nhấn mạnh **hành động thực tế lo liệu, chăm nom** (*Huolehdin laskuista ja lapsista* = Tôi lo trả hóa đơn và chăm con).",
                exampleFi = "Koska **välitän** hänestä, **huolehdin** hänestä, kun hän on sairas.",
                exampleVi = "Hai động từ bổ sung nghĩa cực mượt cho nhau!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cả 6 động từ này giữ nguyên Rektio Elatiivi (*Pidä huolt itestäs, Älä valita siit, Mä välitän sust, Mä hoidan / huolehdin siit*), chỉ rút gọn âm cuối *-sta → -st*.",
        registerPairs = listOf(
            "Pidä huolta itsestäsi!" to "Pidä huolta itestäs!",
            "Hän valittaa aina kylmästä säästä." to "Se valittaa aina kylmäst sääst.",
            "Välitän sinusta paljon." to "Mä välitän sust paljo."
        ),
        memoryTipDetailedVi = "**Mẹo 'Cặp chị em VÄLITTÄÄ vs. VALITTAA':** Có dấu **ä** (*v**ä**littää*) = ấm áp, **quan tâm**; chữ **a** (*v**a**littaa*) = kêu ca, **phàn nàn**! Cùng với **huolehtia, pitää huolta, huomauttaa, kärsiä**, tất cả đều đi với **-sta/-stä**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chọn 'välittää' hay 'valittaa' và chia đúng: 'Asiakas ____ (QK) ____ (huono palvelu), mutta johtaja ei ____ (QK PĐ) ____ (se).'", "valitti / huonosta palvelusta / välittänyt / siitä", "Khách hàng phàn nàn (valitti); giám đốc không quan tâm (ei välittänyt)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Minä ____ (huolehtia) ____ (koira), ja sinä pidät huolta ____ (omat tavarasi).'", "huolehdin / koirasta / omista tavaroistasi", "huolehtia (ht→hd: huolehdin) + -sta; pitää huolta + Elat. pl."),
            GrammarSelfCheckItem("3. Dịch: 'Anh ấy bị chứng mất ngủ (unettomuus) từ mùa thu.'", "Hän on kärsinyt unettomuudesta syksystä asti.", "kärsiä + Elatiivi (unettomuus → unettomuudesta).")
        )
    ),

    "rektio_paattaa_yrittaa_aikoa" to GrammarFormulaDetail(
        formulaId = "rektio_paattaa_yrittaa_aikoa",
        meaningAndUsageVi = """
            **Nhóm động từ đi trực tiếp với A-infinitiivi (dạng từ điển / nguyên mẫu 1):** Trong tiếng Phần Lan, khi 2 động từ đi liền nhau (*muốn làm, cố gắng làm, quyết định làm, dự định làm*), động từ thứ 1 quyết định động từ thứ 2 để ở **A-infinitiivi** (*tehdä, mennä, opiskella*) hay **MA-infinitiivi** (*tekemään, menemään, opiskelemaan* — #47).

            **Nhóm 15 động từ cốt lõi luôn đi với A-infinitiivi (KHÔNG dùng *-maan/-mään*!):**
            • **Ý định & quyết định:** *haluta* (muốn), *aikoa* (dự định), *päättää* (quyết định), *luvata* (hứa), *yrittää* (cố gắng).
            • **Năng lực & cơ hội:** *voida* (có thể), *osata* (biết cách), *saada* (được phép), *jaksaa* (đủ sức/không mệt quá), *uskaltaa* (dám), *ehtiä* (kịp).
            • **Trí nhớ & tâm lý:** *muistaa* (nhớ làm), *unohtaa* (quên làm), *pelätä* (sợ làm), *toivoa* (hy vọng — thường dùng *että*, đôi khi inf.), *viitsiä* (không lười/chịu khó làm), *alkaa* (bắt đầu — #50).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chỉ chia ĐỘNG TỪ THỨ 1 (theo ngôi, thì, phủ định), giữ nguyên ĐỘNG TỪ THỨ 2 ở dạng từ điển!",
                detailVi = "• *Minä **päätän** **muuttaa** Suomeen.* / *En **päättänyt** **muuttaa**.*\n• *Me **yritämme** **opiskella** joka päivä.* / *He **yrittivät** **soittaa**.*\n• *Hän **aikoo** **hakea** uutta työtä.* / *En **jaksa** **siivota** tänään.*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Nhớ K-P-T chuẩn cho các động từ quan trọng trong nhóm này",
                detailVi = "• **päättää (VT1, tt → t):** *päätän, päättää*, QK: *päätin*.\n• **yrittää (VT1, tt → t):** *yritän, yrittää*, QK: *yritin*.\n• **aikoa (VT1, k → ∅):** *aion, aikoo*, QK: *aioin*.\n• **uskaltaa (VT1, lt → ll):** *uskallan, uskaltaa*, QK: *uskalsin* (-si-!).\n• **luvata (VT4, v → p):** *lupaan, lupaa*, QK: *lupasin*, PĐ QK: *en luvannut*.\n• **ehtiä (VT1, ht → hd):** *ehdin, ehtii*, QK: *ehdin, ehti*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · So sánh nhanh với nhóm đòi MA-infinitiivi (-maan/-mään) để không bao giờ trộn!",
                detailVi = "• **+ A-infinitiivi (dạng từ điển):** *haluta, aikoa, päättää, yrittää, luvata, voida, osata, saada, jaksaa, uskaltaa, muistaa, unohtaa, viitsiä*.\n• **+ MA-infinitiivi (-maan/-mään):** *mennä, tulla, lähteä, jäädä, oppia, pystyä, ruveta, ryhtyä, päästä, joutua, tottua, suostua, pyytää, auttaa, opettaa*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 12 động từ + A-infinitiivi thông dụng nhất (kèm K-P-T & Ví dụ)",
                headers = listOf("Động từ", "minä (Hiện tại / QK)", "Nghĩa", "Ví dụ (+ A-infinitiivi)"),
                rows = listOf(
                    listOf("haluta (VT4)", "haluan / halusin", "muốn", "Haluan oppia suomea."),
                    listOf("aikoa (k→∅)", "aion / aioin", "dự định", "Aion matkustaa Lappiin."),
                    listOf("päättää (tt→t)", "päätän / päätin", "quyết định", "Päätin vaihtaa työpaikkaa."),
                    listOf("yrittää (tt→t)", "yritän / yritin", "cố gắng", "Yritän nukkua aikaisin."),
                    listOf("luvata (VT4 v→p)", "lupaan / lupasin", "hứa", "Lupasin soittaa hänelle."),
                    listOf("jaksaa", "jaksan / jaksoin", "đủ sức/tinh thần", "En jaksa enää lukea."),
                    listOf("uskaltaa (lt→ll)", "uskallan / uskalsin", "dám", "Uskallan puhua suomea!"),
                    listOf("muistaa", "muistan / muistin", "nhớ làm", "Muista ostaa maitoa!"),
                    listOf("unohtaa (ht→hd)", "unohdan / unohdin", "quên làm", "Unohdin lukita oven."),
                    listOf("viitsiä", "viitsin / viitsin", "chịu khó / không lười", "En viitsi mennä ulos."),
                    listOf("ehtiä (ht→hd)", "ehdin / ehdin", "kịp", "Ehdin juuri syödä."),
                    listOf("tahtoa (ht→hd)", "tahdon / tahdoin", "muốn (trang trọng)", "Tahdon auttaa sinua.")
                ),
                footnoteVi = "Cẩn thận: 'jaksaa' (đủ sức/không quá mệt) vs. 'viitsiä' (không lười/có hứng làm) — hai động từ CỰC KỲ Phần Lan và dùng mỗi ngày!"
            )
        ),
        exceptionsVi = listOf(
            "**ehtiä** (kịp) chấp nhận CẢ A-infinitiivi (*Ehdin **lukea** kirjan*) lẫn MA-infinitiivi (*Ehdin **lukemaan** kirjan*) — dùng A-infinitiivi luôn ngắn gọn và chuẩn nhất!",
            "Chú ý tân ngữ sau chuỗi 2 động từ: nếu động từ 1 ở khẳng định có chủ ngữ Nominatiivi (*Päätin ostaa **uuden auton***), tân ngữ toàn phần số ít dùng **-n**! Nếu động từ 1 ở phủ định (*En halua ostaa **uutta autoa***), tân ngữ chuyển sang **Partitiivi**!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Aion opiskella** tänään ja **yritän tehdä** kaikki tehtävät.", "Hôm nay tôi dự định học và tôi cố gắng làm hết tất cả bài tập.", "aikoa, yrittää + A-infinitiivi."),
            GrammarRichExample("Dễ", "Olen todella väsynyt, **en jaksa siivota** tänään!", "Tôi mệt lắm rồi, hôm nay tôi không đủ sức dọn dẹp nữa!", "en jaksa + siivota."),
            GrammarRichExample("Trung bình", "**Päätin muuttaa** Tampereelle ja **lupasin soittaa** vanhemmilleni joka viikko.", "Tôi quyết định chuyển đến Tampere và hứa sẽ gọi cho bố mẹ mỗi tuần.", "päättää (päätin), luvata (lupasin) + A-infinitiivi."),
            GrammarRichExample("Trung bình", "**Unohdin ostaa** leipää, mutta **muistin hakea** paketin postista.", "Tôi quên mua bánh mì nhưng nhớ lấy bưu kiện ở bưu điện.", "unohtaa, muistaa + A-infinitiivi."),
            GrammarRichExample("Khó", "Aluksi **en uskaltanut puhua** suomea kaupassa, mutta nyt **uskallan kysyä** apua myyjältä.", "Lúc đầu tôi không dám nói tiếng Phần ở cửa hàng, nhưng giờ tôi dám hỏi nhờ nhân viên bán hàng rồi.", "uskaltaa (en uskaltanut / uskallan) + A-infinitiivi."),
            GrammarRichExample("Khó", "**En viitsinyt lähteä** ulos sateeseen, vaikka **olisin ehtinyt käydä** kirjastossa ennen sulkemisaikaa.", "Tôi lười không muốn ra ngoài trời mưa dù tôi đã có thể kịp ghé thư viện trước giờ đóng cửa.", "viitsiä, ehtiä + A-infinitiivi.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Päätin muuttamaan / Yritän opiskelemaan / Aion menemään.", "Päätin muuttaa / Yritän opiskella / Aion mennä.", "päättää, yrittää, aikoa, haluta, luvata, uskaltaa, jaksaa đi với A-infinitiivi (dạng từ điển), KHÔNG thêm -maan/-mään!"),
            GrammarMistakeItem("Minä aikon matkustaa / Minä uskaltaan puhua.", "Minä aion matkustaa / Minä uskallan puhua.", "aikoa có K-P-T k→∅ (aion); uskaltaa có lt→ll (uskallan)!"),
            GrammarMistakeItem("Minä lupain soittaa.", "Minä lupasin soittaa.", "luvata là VT4 (K-P-T ngược v→p) → quá khứ là 'lupasin' (-si-), không phải 'lupain'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "jaksaa (đủ sức) vs. viitsiä (không lười)",
                differenceVi = "*En **jaksa** mennä salille* = Tôi mệt rã rời, không còn sức đi tập nữa. *En **viitsi** mennä salille* = Sức thì vẫn có, nhưng lười / ngại đi quá!",
                exampleFi = "En **jaksa** enää opiskella (mệt) ≠ En **viitsi** siivota tänään (lười).",
                exampleVi = "Hai từ cực kỳ hay dùng trong đời sống hàng ngày tại Phần Lan!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, A-infinitiivi rất hay kéo dài nguyên âm cuối ở động từ đuôi *-ea/-eä/-oa/-ua* (*haluun lähtee = haluan lähteä, en jaksa siivoo = en jaksa siivota, yritän muistaa*), và *viitsiä → viittiä* (*Mä en viitti lähtee*), *aikoa → meinata* (*Mä meinaan ostaa sen*).",
        registerPairs = listOf(
            "En viitsi mennä tänään ulos." to "Mä en viitti mennä tänään ulos.",
            "Aion ostaa uuden pyörän." to "Mä meinaan ostaa uuden pyörän.",
            "Yritän tulla ajoissa." to "Mä yritän tulla ajois."
        ),
        memoryTipDetailedVi = "**Mẹo 'Trong ĐẦU (ý định, quyết định, nhớ/quên, dám, muốn) → A-infinitiivi':** Mọi động từ xuất phát từ **tâm trí / ý chí** (*haluta, aikoa, päättää, yrittää, luvata, muistaa, unohtaa, uskaltaa, jaksaa, viitsiä*) đều kéo **nguyên mẫu từ điển** ngay sau nó!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chọn A-inf. hay -maan: 'Päätin ____ (oppia) suomea ja opin pian ____ (puhua) sujuvasti.'", "oppia / puhumaan", "päättää đòi A-inf. (oppia); oppia đòi MA-inf. (puhumaan)!"),
            GrammarSelfCheckItem("2. Chia quá khứ ngôi 'minä' cho: aikoa, luvata, uskaltaa.", "aioin / lupasin / uskalsin", "aikoa (k→∅: aioin); luvata (VT4 v→p: lupasin); uskaltaa (-si-: uskalsin)."),
            GrammarSelfCheckItem("3. Dịch: 'Tôi không dám gọi nhưng tôi hứa sẽ cố gắng giúp bạn.'", "En uskalla soittaa, mutta lupaan yrittää auttaa sinua.", "Chuỗi 3 động từ đều đi với A-infinitiivi: lupaan yrittää auttaa!")
        )
    )
)
