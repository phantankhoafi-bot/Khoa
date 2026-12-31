package com.example.data

/**
 * Rich grammar formula details — Batch 07 (Formulas #49–#56):
 * Tulla -masta / lakata, Alkaa vs. ruveta, Voida/osata/saada/pystyä,
 * Sivulause että/koska, jos/kun, vaikka/jotta, ennen kuin/sen jälkeen kun, joka/mikä.
 */
val grammarDetailBatch07: Map<String, GrammarFormulaDetail> = mapOf(
    "tulla_masta_lakata" to GrammarFormulaDetail(
        formulaId = "tulla_masta_lakata",
        meaningAndUsageVi = """
            **MA-infinitiivi Elatiivi (*-masta / -mästä*):** diễn tả chiều **rời khỏi một hoạt động (vừa làm xong về)**, **ngừng một hành động**, hoặc **cấm / ngăn cản / từ chối / cảm ơn ai vì đã làm gì**.

            **4 nhóm động từ chính đòi *-masta / -mästä*:**
            1. **Vừa làm xong từ đâu trở về:** *tulla, palata, lähteä* (*Tulen **uimasta*** = Tôi vừa đi bơi về; *Palasin **syömästä*** = Tôi vừa ăn xong về).
            2. **Ngừng lại / thôi không làm nữa:** *lakata* (*Sade lakkasi **satamasta*** = Trời tạnh mưa; *Lakkaan **valittamasta*** = Tôi ngừng phàn nàn).
            3. **Cấm, ngăn cản, cảnh báo, từ chối:** *kieltää, estää, varoittaa, pelastaa* (+ người ở Partitiivi + *-masta*), *kieltäytyä* (*Hän kieltäytyi **vastaamasta*** = Anh ấy từ chối trả lời).
            4. **Cảm ơn vì đã làm gì:** *kiittää* (*Kiitos **auttamasta**!* = Cảm ơn đã giúp đỡ!; *Kiitän sinua **kuuntelemasta*** = Cảm ơn bạn đã lắng nghe).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân ngôi 'he' (bỏ -vat/-vät) — LUÔN THÂN MẠNH",
                detailVi = "• Giống hệt cách tạo *-maan/-mään* (#47) và *-massa/-mässä* (#48):\n  - *uida → ui-*, *syödä → syö-*, *sataa → sata-*, *tehdä → teke-*, *nähdä → näke-*, *tulla → tule-*, *mennä → mene-*, *vastata → vastaa-*, *valita → valitse-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn -masta / -mästä theo hòa âm nguyên âm",
                detailVi = "• Có a, o, u → **-masta**: *uimasta, satamasta, auttamasta, vastaamasta, juoksemasta, tulemasta, nukkumasta*.\n• Chỉ có ä, ö, y, e, i → **-mästä**: *syömästä, tekemästä, menemästä, lähtemästä, käymästä, häiritsemästä*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Gắn với cấu trúc Rektio có người bị tác động (kieltää / estää / varoittaa)",
                detailVi = "• Mẫu: **Chủ ngữ + kieltää / estää / varoittaa + [Người ở Partitiivi] + [Động từ -masta/-mästä]**:\n  - *Opettaja kielsi **opiskelijoita** **puhumasta** kokeessa.*\n  - *Myrsky esti **meitä** **lähtemästä** ajoissa.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tổng hợp 4 nhóm động từ đi với -masta/-mästä",
                headers = listOf("Nhóm nghĩa", "Động từ chính", "Mẫu câu ví dụ"),
                rows = listOf(
                    listOf("Vừa làm xong về", "tulla, palata", "Tulen juuri uimasta / syömästä."),
                    listOf("Ngừng lại", "lakata", "Lakkaa huutamasta! / Lakkasi satamasta."),
                    listOf("Cấm / ngăn / từ chối", "kieltää, estää, kieltäytyä", "Kielsin häntä menemästä. / Kieltäydyin maksamasta."),
                    listOf("Cảm ơn", "kiittää / Kiitos", "Kiitos auttamasta! / Kiitän sinua tulemasta.")
                ),
                footnoteVi = "Hoàn thiện bộ 3 MA-infinitiivi: Menen uimaan → Olen uimassa → Tulen uimasta!"
            )
        ),
        exceptionsVi = listOf(
            "**Phân biệt *lakata* vs. *lopettaa* (cùng nghĩa 'ngừng/dừng'):** **lakata** đi với **-masta/-mästä** (*Lakkasin polttamasta*), còn **lopettaa** đi với **danh từ (-minen)** (*Lopetin tupakoinnin / Lopeta huutaminen!* — KHÔNG nói *Lopetin polttamasta*!).",
            "Lưu ý K-P-T của **lakata** (VT4, K-P-T ngược k→kk): *lakkaan, lakkaat, lakkaa, lakkaamme, lakkaatte, lakkaavat*; quá khứ *lakkasin*; mệnh lệnh *lakkaa!*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tulen juuri **uimasta** ja minulla on kova nälkä.", "Tôi vừa đi bơi về và tôi đang rất đói.", "tulla + -masta."),
            GrammarRichExample("Dễ", "Kiitos paljon **auttamasta** ja **tulemasta** juhliin!", "Cảm ơn rất nhiều vì đã giúp đỡ và đến dự tiệc!", "Kiitos + -masta/-mästä."),
            GrammarRichExample("Trung bình", "Vihdoinkin sade lakkasi **satamasta** ja aurinko alkoi paistaa.", "Cuối cùng trời cũng tạnh mưa và mặt trời bắt đầu chiếu sáng.", "lakata + -masta."),
            GrammarRichExample("Trung bình", "Lääkäri kielsi minua **juomasta** kahvia illalla.", "Bác sĩ cấm tôi uống cà phê vào buổi tối.", "kieltää + minua (Part.) + juomasta."),
            GrammarRichExample("Khó", "Todistaja kieltäytyi **vastaamasta** kysymyksiin, eivätkä toimittajat estäneet häntä **lähtemästä**.", "Nhân chứng từ chối trả lời các câu hỏi, và các phóng viên cũng không ngăn ông ta rời đi.", "kieltäytyä + -masta; estää + häntä + -mästä."),
            GrammarRichExample("Khó", "Varoitan teitä **tekemästä** samaa virhettä uudelleen — kiitän teitä **kuuntelemasta** tarkasti!", "Tôi cảnh báo các bạn đừng mắc lại sai lầm tương tự — cảm ơn các bạn đã lắng nghe kỹ!", "varoittaa + teitä + tekemästä; kiittää + teitä + kuuntelemasta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Lopetin syömästä / Lopeta puhumasta!", "Lakkasin syömästä / Lopeta puhuminen!", "lopettaa đòi danh từ (-minen: puhuminen, tupakointi); chỉ có 'lakata' mới đi với -masta/-mästä!"),
            GrammarMistakeItem("Kielsin hänet menemästä.", "Kielsin häntä menemästä.", "Với kieltää / estää / varoittaa + -masta, người bị tác động chia ở Partitiivi (häntä, minua, opiskelijoita)!"),
            GrammarMistakeItem("Tulen uimaan (ý nói vừa đi bơi về).", "Tulen uimasta.", "Menen/tulen uimaan = đi đến để bơi; Tulen uimasta = vừa bơi xong trở về.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "lakata + -masta vs. lopettaa + -minen",
                differenceVi = "*lakata* hay dùng cho hiện tượng tự nhiên ngừng lại (*lakkasi satamasta*) hoặc thôi làm gì (*lakkaa itkemästä*) + **-masta/-mästä**. *lopettaa* nhấn mạnh chủ động kết thúc một công việc/thói quen + **danh từ / -minen** (*lopetin työn / lopetin opiskelun / lopeta meluaminen!*).",
                exampleFi = "Hän **lakkasi puhumasta**. = Hän **lopetti puhumisen**.",
                exampleVi = "Rất hay ra câu trắc nghiệm bẫy Rektio ở YKI B1–B2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-masta/-mästä** rút gọn thành **-mast/-mäst**: *Tuun just uimast, Kiitti auttamast, Lopeta jo!* (trong khẩu ngữ người trẻ đôi khi dùng *lopettaa* + danh từ nhiều hơn *lakata*).",
        registerPairs = listOf(
            "Tulen juuri kaupasta ja syömästä." to "Tuun just kaupast ja syömäst.",
            "Kiitos paljon auttamasta!" to "Kiitti paljo auttamast!",
            "Sade lakkasi satamasta." to "Sade loppu / lakkas satamast."
        ),
        memoryTipDetailedVi = "**Mẹo 'Rời khỏi / Ngừng / Cấm / Cảm ơn = -MASTA':** Nhớ 4 cụm mẫu ngắn gọn: **Tulen uimasta** (vừa bơi về), **Lakkasi satamasta** (tạnh mưa), **Kielsi menemästä** (cấm đi), **Kiitos auttamasta** (cảm ơn đã giúp)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Kiitos ____ (kutsua) ja ____ (tehdä) näin hyvää ruokaa!'", "kutsumasta / tekemästä", "Kiitos + -masta/-mästä (thân ngôi he: kutsuvat→kutsumasta, tekevät→tekemästä)."),
            GrammarSelfCheckItem("2. Chọn động từ đúng: 'Hän ____ (lopetti / lakkasi) vastaamasta viesteihini.'", "lakkasi", "Có đuôi -masta (vastaamasta) → bắt buộc dùng 'lakkasi' (lopetti đi với danh từ 'vastaamisen')."),
            GrammarSelfCheckItem("3. Dịch: 'Tuyết rơi dày ngăn chúng tôi ra ngoài (lähteä ulos).'", "Kova lumisade esti meitä lähtemästä ulos.", "estää + Partitiivi (meitä) + -mästä (lähtemästä).")
        )
    ),

    "alkaa_vs_ruveta" to GrammarFormulaDetail(
        formulaId = "alkaa_vs_ruveta",
        meaningAndUsageVi = """
            **Phân biệt *alkaa* (+ nguyên mẫu 1) và *ruveta* (+ *-maan/-mään*):** Cả hai động từ đều có nghĩa là **"bắt đầu làm gì"**, nhưng khác nhau về **nhóm động từ (VT1 vs. VT4)** và **dạng động từ đi theo sau (Rektio)**!

            **Khi nào dùng:**
            • **alkaa** (phổ biến nhất, dùng cho cả người lẫn hiện tượng tự nhiên/thời tiết/sự kiện): ***Alkaa** sataa* (Trời bắt đầu mưa), ***Alan** lukea kirjaa* (Tôi bắt đầu đọc sách), *Elokuva **alkaa** kello seitsemän* (Phim bắt đầu lúc 7 giờ).
            • **ruveta** (chủ yếu chỉ người hoặc hiện tượng bắt đầu chuyển trạng thái — thân mật, rất tự nhiên trong đời sống): ***Rupean** opiskelemaan suomea* (Tôi bắt đầu học tiếng Phần), *Hän **rupesi** nauramaan* (Anh ấy bật cười).
            • **ryhtyä** (trang trọng hơn *ruveta*, cũng đi với **-maan/-mään** — rất hay dùng trong báo chí/YKI B2): *Hallitus **ryhtyi** uudistamaan lakia* (Chính phủ bắt tay cải cách luật).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia 'alkaa' (Nhóm 1, K-P-T thuận lk → l) + A-infinitiivi",
                detailVi = "• **Hiện tại:** *alan, alat, alkaa, alamme, alatte, alkavat* (Phủ định: *en ala*).\n• **Quá khứ:** *aloin, aloit, alkoi, aloimme, aloitte, alkoivat* (2 âm tiết đầu a → *-oi-*! Phủ định: *en alkanut*).\n• **Theo sau:** A-infinitiivi (*Alan **opiskella**, Alkoi **sataa**, Alamme **tehdä** ruokaa*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia 'ruveta' (Nhóm 4, K-P-T ngược v → p) + MA-infinitiivi (-maan/-mään)",
                detailVi = "• **Hiện tại:** *rupean, rupeat, rupeaa, rupeamme, rupeatte, rupeavat* (Phủ định: *en rupea*).\n• **Quá khứ:** *rupesin, rupesit, rupesi, rupesimme, rupesitte, rupesivat* (Phủ định: *en ruvennut*).\n• **Theo sau:** BẮT BUỘC **-maan/-mään** (*Rupean **opiskelemaan**, Rupesi **satamaan**, Rupeamme **tekemään** ruokaa*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia 6 ngôi & so sánh 'alkaa' (VT1) vs. 'ruveta' (VT4)",
                headers = listOf("Ngôi", "alkaa (+ inf.1: tehdä)", "ruveta (+ -maan: tekemään)"),
                rows = listOf(
                    listOf("minä (KĐ / PĐ)", "alan tehdä / en ala tehdä", "rupean tekemään / en rupea tekemään"),
                    listOf("sinä (KĐ / PĐ)", "alat tehdä / et ala tehdä", "rupeat tekemään / et rupea tekemään"),
                    listOf("hän (KĐ / PĐ)", "alkaa tehdä / ei ala tehdä", "rupeaa tekemään / ei rupea tekemään"),
                    listOf("me (KĐ / PĐ)", "alamme tehdä / emme ala tehdä", "rupeamme tekemään / emme rupea tekemään"),
                    listOf("te (KĐ / PĐ)", "alatte tehdä / ette ala tehdä", "rupeatte tekemään / ette rupea tekemään"),
                    listOf("he (KĐ / PĐ)", "alkavat tehdä / eivät ala tehdä", "rupeavat tekemään / eivät rupea tekemään"),
                    listOf("Quá khứ (minä / hän)", "aloin / alkoi (en alkanut)", "rupesin / rupesi (en ruvennut)")
                ),
                footnoteVi = "Lưu ý: 'aloittaa' (bắt đầu CÒN có tân ngữ danh từ: Aloitan kurssin / Aloitan työn) khác với 'alkaa' (nội động từ: Kurssi alkaa)!"
            )
        ),
        exceptionsVi = listOf(
            "**Cập nhật chuẩn ngôn ngữ Kotus (từ 2014):** Trong chuẩn tiếng Phần Lan hiện đại, *alkaa* chấp nhận cả **alkaa tehdä** lẫn **alkaa tekemään**! Tuy nhiên, **alkaa + A-infinitiivi** vẫn là lựa chọn cổ điển, an toàn tuyệt đối trong mọi kỳ thi YKI và bài tập giáo trình.",
            "**KHÔNG nhầm *alkaa* với *aloittaa*:** *Kurssi **alkaa** kello 9* (Khóa học tự nó bắt đầu — không có tân ngữ). *Opettaja **aloittaa** tunnin* (Giáo viên bắt đầu buổi học — có tân ngữ trực tiếp!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Ulkona **alkaa sataa** lunta, joten **alan tehdä** teetä.", "Ngoài trời bắt đầu rơi tuyết nên tôi bắt đầu pha trà.", "alkaa + A-infinitiivi (sataa, tehdä)."),
            GrammarRichExample("Dễ", "**Rupean opiskelemaan** suomea vakavasti tänä syksynä.", "Mùa thu này tôi sẽ bắt đầu học tiếng Phần Lan nghiêm túc.", "ruveta + -maan/-mään (opiskelemaan)."),
            GrammarRichExample("Trung bình", "Lapset **alkoivat leikkiä** pihalla ja koira **rupesi juoksemaan**.", "Lũ trẻ bắt đầu chơi ngoài sân và con chó bắt đầu chạy.", "Quá khứ: alkoivat + inf.1; rupesi + -maan."),
            GrammarRichExample("Trung bình", "Tunti **alkaa** kello yhdeksän, ja silloin **alamme lukea** uutta kappaletta.", "Tiết học bắt đầu lúc 9 giờ, và lúc đó chúng tôi bắt đầu đọc chương mới.", "alkaa dùng được cho sự kiện + cho động từ."),
            GrammarRichExample("Khó", "Kaupunki **ryhtyi rakentamaan** uutta siltaa, kun vanha silta **alkoi hajota**.", "Thành phố bắt tay xây cây cầu mới khi cây cầu cũ bắt đầu xuống cấp.", "ryhtyä (ht→hd, trang trọng) + -maan; alkaa + inf.1."),
            GrammarRichExample("Khó", "Hän **ei ruvennut selittämään** asiaa, vaan **aloitti** heti uuden projektin.", "Anh ấy không thèm bắt đầu giải thích chuyện đó, mà khởi động ngay dự án mới.", "en/ei ruvennut (giữ v yếu!) + -mään; aloittaa + tân ngữ 'uuden projektin'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Rupean opiskella suomea / Ryhdyn tehdä töitä.", "Rupean opiskelemaan suomea / Ryhdyn tekemään töitä.", "ruveta và ryhtyä BẮT BUỘC đi với MA-infinitiivi (-maan/-mään), không bao giờ dùng nguyên mẫu 1!"),
            GrammarMistakeItem("Minä alkan / Minä ruvean.", "Minä alan / Minä rupean.", "alkaa có K-P-T thuận lk→l (alan, aloin); ruveta có K-P-T ngược v→p (rupean, rupesin)!"),
            GrammarMistakeItem("Alkan uuden työn huomenna.", "Aloitan uuden työn huomenna.", "Khi có tân ngữ danh từ (uuden työn, kurssin, kirjan), phải dùng ngoại động từ 'aloittaa', không dùng 'alkaa'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "alkaa (tự bắt đầu / + động từ) vs. aloittaa (bắt đầu cái gì + danh từ)",
                differenceVi = "*alkaa* đi với động từ (*Alan syödä*) hoặc chủ ngữ là sự kiện (*Elokuva alkaa*). *aloittaa* luôn có người chủ động khởi động một danh từ (*Aloitan uuden kurssin*, *Aloitan työt maanantaina*).",
                exampleFi = "Kurssi **alkaa** maanantaina. ≠ **Aloitan** kurssin maanantaina.",
                exampleVi = "Lỗi nhầm alkaa/aloittaa là một trong các lỗi phổ biến nhất ở A2–B1!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, *alkaa* thường đi với *-maan/-mään* (*Mä alan tekee / tekemään*) và *ruveta* rút gọn thành **rupee / rupes** (*Mä rupeen opiskelee, Se rupes nauraa*).",
        registerPairs = listOf(
            "Alan nyt tehdä ruokaa." to "Mä alan nyt tekee ruokaa.",
            "Hän rupesi nauramaan." to "Se rupes nauraa.",
            "Milloin kurssi alkaa?" to "Koska kurssi alkaa?"
        ),
        memoryTipDetailedVi = "**Mẹo 'A-1, R-M':** **A**lkaa → nguyên mẫu **1** (*alan lukea*), **R**uveta / **R**yhtyä → **M**A-infinitiivi (*rupean lukemaan*). Và thấy **tân ngữ danh từ** (*kurssin, työn*) thì chuyển sang **aloittaa**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Huomenna ____ (alkaa + minä) ____ (juosta) ja ystäväni ____ (ruveta + hän) ____ (uida).'", "alan juosta / rupeaa uimaan", "alkaa (lk→l) + inf.1; ruveta (v→p) + -maan."),
            GrammarSelfCheckItem("2. Chọn 'alkaa' hay 'aloittaa': 'Konsertti ____ kello kahdeksan. / Minä ____ uuden työn syksyllä.'", "alkaa / aloitan", "Sự kiện tự bắt đầu → alkaa; người bắt đầu tân ngữ danh từ → aloittaa."),
            GrammarSelfCheckItem("3. Chia quá khứ phủ định ngôi 'he' cho 'alkaa' và 'ruveta'.", "eivät alkaneet / eivät ruvenneet", "NUT-partisiippi số nhiều giữ bậc của nguyên mẫu: alkaneet (lk), ruvenneet (v).")
        )
    ),

    "voida_osata_saada_pystya" to GrammarFormulaDetail(
        formulaId = "voida_osata_saada_pystya",
        meaningAndUsageVi = """
            **Phân biệt 4 động từ "có thể / biết / được": *voida, osata, saada, pystyä*:** Trong tiếng Việt ta đều có thể dịch là "có thể / biết / được", nhưng trong tiếng Phần Lan 4 từ này mang **4 sắc thái ý nghĩa hoàn toàn riêng biệt** và đi với **2 loại nguyên mẫu khác nhau**!

            **Khi nào dùng từng từ:**
            • **voida** (+ A-infinitiivi): **khả năng hoàn cảnh / lời nhờ lịch sự** ("có thể làm được vì rảnh/có điều kiện"): ***Voin** tulla huomenna*, ***Voitko** auttaa?*
            • **osata** (+ A-infinitiivi): **kỹ năng đã học được** ("biết cách làm"): ***Osaan** uida*, ***Osaan** puhua suomea*, ***En osaa** ajaa autoa*.
            • **saada** (+ A-infinitiivi): **sự cho phép / quyền lợi** ("được phép" / phủ định "cấm"): ***Saanko** istua tähän?*, *Täällä **ei saa** kuvata*.
            • **pystyä** (+ **MA-infinitiivi -maan/-mään**!): **năng lực thể chất / tinh thần / đủ sức làm nổi**: ***En pysty** nostamaan tätä laatikkoa*, ***Pystyn** keskittymään hyvin*.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Nhớ nhóm động từ & chia 6 ngôi cho cả 4 động từ",
                detailVi = "• **voida (VT2):** *voin, voit, voi, voimme, voitte, voivat* (PĐ: *en voi*; QK: *voin* [trùng hiện tại!], *en voinut*).\n• **osata (VT4):** *osaan, osaat, osaa, osaamme, osaatte, osaavat* (PĐ: *en osaa*; QK: *osasin*, *en osannut*).\n• **saada (VT2):** *saan, saat, saa, saamme, saatte, saavat* (PĐ: *en saa*; QK: *sain*, *en saanut*).\n• **pystyä (VT1):** *pystyn, pystyt, pystyy, pystymme, pystytte, pystyvät* (PĐ: *en pysty*; QK: *pystyin*, *en pystynyt*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chọn đúng dạng động từ theo sau (3 cái + inf.1, 1 cái + -maan/-mään!)",
                detailVi = "• **voida / osata / saada** → **A-infinitiivi** (*voin **tehdä**, osaan **uida**, saan **mennä***).\n• **pystyä** → **MA-infinitiivi (-maan/-mään)** (*pystyn **tekemään**, en pysty **tulemaan***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu 4 động từ năng lực & cho phép (đủ 6 ngôi)",
                headers = listOf("Động từ", "Nghĩa cốt lõi", "Chia (minä / hän / he)", "Dạng động từ sau"),
                rows = listOf(
                    listOf("voida (VT2)", "Có thể (điều kiện / lịch sự)", "voin / voi / voivat (en voi)", "+ A-inf. (tulla)"),
                    listOf("osata (VT4)", "Biết cách (kỹ năng học được)", "osaan / osaa / osaavat (en osaa)", "+ A-inf. (uida)"),
                    listOf("saada (VT2)", "Được phép (phủ định = cấm)", "saan / saa / saavat (en saa)", "+ A-inf. (mennä)"),
                    listOf("pystyä (VT1)", "Đủ sức / có khả năng làm nổi", "pystyn / pystyy / pystyvät (en pysty)", "+ -maan/-mään (tulemaan)")
                ),
                footnoteVi = "Mở rộng hữu ích: 'päästä' (+ -maan/-mään) = có cơ hội/thoát ra được để làm gì (En pääse tulemaan = Tôi kẹt không đến được)."
            )
        ),
        exceptionsVi = listOf(
            "**osata** cũng đi trực tiếp với **danh từ** (không cần động từ phụ!) khi nói biết ngôn ngữ hay môn học: ***Osaan** suomea* (Tôi biết tiếng Phần Lan), ***Osaan** tämän laulun* (Tôi thuộc bài hát này). Đừng nhầm với **tietää** (biết một thông tin/sự thật: *Tiedän vastauksen*) và **tuntea** (quen biết người/nơi chốn: *Tunnen hänet*)!",
            "**saada** còn có nghĩa độc lập là **'nhận được'** khi đi với danh từ (*Sain lahjan* = Tôi nhận được quà)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Osaan** soittaa kitaraa, mutta **en osaa** laulaa.", "Tôi biết chơi guitar nhưng không biết hát.", "Kỹ năng học được → osata + A-infinitiivi."),
            GrammarRichExample("Dễ", "**Saanko** avata ikkunan? — Totta kai **saat**!", "Tôi có được phép mở cửa sổ không? — Tất nhiên bạn được phép!", "Xin phép → saada + A-infinitiivi."),
            GrammarRichExample("Trung bình", "**Voitko** tulla huomenna? — Valitettavasti **en voi**, koska olen töissä.", "Ngày mai bạn có thể đến không? — Tiếc là tôi không thể vì tôi đi làm.", "Điều kiện thời gian / nhờ vả → voida + A-infinitiivi."),
            GrammarRichExample("Trung bình", "Jalkani on kipeä, joten **en pysty kävelemään** pitkää matkaa.", "Chân tôi bị đau nên tôi không đủ sức đi bộ quãng đường dài.", "Năng lực thể chất → pystyä + -mään."),
            GrammarRichExample("Khó", "Tässä kirjastossa **ei saa** puhua kovaa, jotta muut **pystyvät keskittymään** lukemiseen.", "Trong thư viện này không được phép nói to để người khác có thể tập trung đọc sách.", "ei saa (cấm) + A-inf.; pystyvät + -mään."),
            GrammarRichExample("Khó", "Vaikka **osasin** säännöt ulkoa, **en pystynyt nukkumaan** jännityksen takia enkä **voinut** syödä aamupalaa.", "Dù tôi thuộc làu các quy tắc, tôi không thể ngủ nổi vì hồi hộp và không thể ăn sáng.", "Quá khứ: osasin (VT4), en pystynyt + -maan, en voinut + A-inf.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tiedän uida / Voin puhua suomea (khi muốn nói 'biết bơi / biết nói tiếng Phần').", "Osaan uida / Osaan puhua suomea.", "Kỹ năng phải dùng 'osata'! 'tietää' là biết sự thật/thông tin, KHÔNG đi với nguyên mẫu để chỉ kỹ năng."),
            GrammarMistakeItem("En pysty tehdä sitä.", "En pysty tekemään sitä.", "pystyä BẮT BUỘC đi với MA-infinitiivi (-maan/-mään), không dùng A-infinitiivi!"),
            GrammarMistakeItem("Täällä ei voi polttaa (khi ý muốn nói 'CẤM hút thuốc').", "Täällä ei saa polttaa.", "Cấm đoán/nội quy luôn dùng 'ei saa' (không được phép); 'ei voi' nghĩa là 'không thể vì lý do kỹ thuật/hoàn cảnh'.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "osata (biết kỹ năng) vs. tietää (biết thông tin) vs. tuntea (quen biết)",
                differenceVi = "Ba chữ 'biết' kinh điển trong tiếng Phần Lan: **osata** = biết cách làm (*osaan uida, osaan suomea*); **tietää** = biết câu trả lời/sự kiện (*tiedän, missä hän asuu*); **tuntea** = quen người/địa điểm (*tunnen Mikan, tunnen Helsingin*).",
                exampleFi = "**Tiedän**, kuka hän on, mutta en **tunne** häntä.",
                exampleVi = "Tôi biết anh ấy là ai (thông tin), nhưng tôi không quen biết anh ấy (quan hệ)."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cả 4 động từ này dùng y hệt về nghĩa! Chỉ rút gọn phát âm nhẹ: *Voiks sä auttaa?* (*Voitko?*), *Saaks tähän istuu?* (*Saako?*), *Mä en pysty tekee tätä* (*En pysty tekemään*), *En osaa* giữ nguyên.",
        registerPairs = listOf(
            "Voitko auttaa minua?" to "Voiks sä auttaa mua?",
            "Saanko tulla sisään?" to "Saaks tulla sisään?",
            "En pysty tulemaan tänään." to "Mä en pysty tulee tänään."
        ),
        memoryTipDetailedVi = "**Mẹo '4 ổ khóa':** **VOIDA** = có điều kiện/lịch sự (+ inf.1); **OSATA** = có kỹ năng (+ inf.1); **SAADA** = có giấy phép (+ inf.1); **PYSTYÄ** = có sức lực/khả năng (+ **-maan/-mään** — duy nhất dùng MA-infinitiivi!).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chọn đúng động từ: '____ (Tiedän / Osaan / Saan) puhua kolmea kieltä.'", "Osaan", "Biết ngoại ngữ là kỹ năng học được → dùng 'osaan'."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Anteeksi, en ____ (pystyä) ____ (tulla) kokoukseen.'", "pysty / tulemaan", "en pysty + MA-infinitiivi 'tulemaan'."),
            GrammarSelfCheckItem("3. Dịch: 'Ở bảo tàng này không được phép chụp ảnh (ottaa kuvia).'", "Tässä museossa ei saa ottaa kuvia.", "Cấm đoán/nội quy → dùng 'ei saa' + A-infinitiivi.")
        )
    ),

    "sivulause_etta_koska" to GrammarFormulaDetail(
        formulaId = "sivulause_etta_koska",
        meaningAndUsageVi = """
            **Mệnh đề phụ với *että* ("rằng") và *koska* ("bởi vì"):** là hai liên từ phụ thuộc cơ bản và quan trọng nhất để ghép câu phức trong tiếng Phần Lan.

            **Quy tắc dấu phẩy & trật tự từ BẮT BUỘC:**
            • **Luôn có dấu phẩy (,) ngăn cách mệnh đề chính và mệnh đề phụ** — đặt ngay **TRƯỚC *että*** và **TRƯỚC *koska*** (khác tiếng Anh không có dấu phẩy trước *that / because*!).
            • **Trật tự từ trong mệnh đề phụ GIỮ NGUYÊN** (Chủ ngữ + Động từ + Tân ngữ — không đảo động từ ra cuối như tiếng Đức hay trước chủ ngữ như tiếng Thụy Điển!).
            • *että* luôn đứng sau mệnh đề chính (*Tiedän, **että**...*). *koska* có thể đứng sau (*Jään kotiin, **koska** sataa*) HOẶC đứng đầu câu (***Koska** sataa, jään kotiin*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Dùng 'että' để tường thuật lời nói, suy nghĩ, cảm xúc, nhận xét",
                detailVi = "• Sau các động từ *sanoa, kertoa, tietää, luulla, uskoa, toivoa, ajatella, huomata, kuulla, pelätä, olla varma*:\n  - *Hän sanoi, **että** hän tulee huomenna.*\n  - *Uskon, **että** kaikki menee hyvin.*\n  - *On hienoa, **että** pääsit mukaan!*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Dùng dạng gộp phủ định của 'että' (etten, ettet, ettei, ettemme, ettette, etteivät)",
                detailVi = "• Trong văn viết chuẩn & tự nhiên, *että + en/et/ei...* thường gộp thành 1 từ duy nhất (dù tách ra *että en* vẫn đúng ngữ pháp):\n  - *minä*: **etten** (*Pelkään, **etten** ehdi.*) | *sinä*: **ettet** | *hän/vô nhân xưng*: **ettei** (*Toivon, **ettei** sada.*)\n  - *me*: **ettemme** | *te*: **ettette** | *he*: **etteivät**"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dùng 'koska' để nêu nguyên nhân (và phân biệt với 'sillä')",
                detailVi = "• *Jään kotiin, **koska** olen sairas.* (Trả lời cho *Miksi?*).\n• Khi *koska* đứng đầu câu, đặt dấu phẩy giữa hai mệnh đề: ***Koska** olen sairas, jään kotiin.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng gộp phủ định của 'että' cho đủ 6 ngôi",
                headers = listOf("Ngôi", "Tách rời", "Gộp chuẩn (ưu tiên)", "Ví dụ ngắn"),
                rows = listOf(
                    listOf("minä", "että en", "etten", "Pelkään, etten muista."),
                    listOf("sinä", "että et", "ettet", "Huomasin, ettet tullut."),
                    listOf("hän / (vô ngôi)", "että ei", "ettei", "Toivon, ettei sada."),
                    listOf("me", "että emme", "ettemme", "Sanoimme, ettemme ehdi."),
                    listOf("te", "että ette", "ettette", "Tiedän, ettette halua."),
                    listOf("he", "että eivät", "etteivät", "Luulen, etteivät he tiedä.")
                ),
                footnoteVi = "Lưu ý: 'koska' KHÔNG gộp với động từ phủ định (luôn viết rời: koska en, koska ei)."
            )
        ),
        exceptionsVi = listOf(
            "**Không bao giờ lược bỏ *että*** như tiếng Anh có thể bỏ *that*! Trong tiếng Phần Lan bắt buộc viết *Tiedän, **että** hän tulee* (cấm viết *Tiedän hän tulee*!).",
            "**Tránh nhầm *koska* (bởi vì) với *koska?* (khi nào?)**: trong câu hỏi *Koska juna lähtee?*, *koska* là từ để hỏi (= *milloin*); trong mệnh đề phụ trần thuật *Jään kotiin, koska sataa*, *koska* là liên từ nguyên nhân ('bởi vì')."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tiedän, **että** suomen kieli on aluksi haastavaa.", "Tôi biết rằng tiếng Phần Lan lúc đầu hơi thử thách.", "Luôn có dấu phẩy trước että."),
            GrammarRichExample("Dễ", "Menen aikaisin nukkumaan, **koska** minulla on huomenna koe.", "Tôi đi ngủ sớm vì ngày mai tôi có bài kiểm tra.", "Luôn có dấu phẩy trước koska."),
            GrammarRichExample("Trung bình", "**Koska** ulkona oli todella kylmä, jäimme kotiin juomaan teetä.", "Vì ngoài trời rất lạnh nên chúng tôi ở nhà uống trà.", "koska đứng đầu câu → dấu phẩy nằm giữa 2 mệnh đề."),
            GrammarRichExample("Trung bình", "Toivon, **ettei** huomenna sada, koska meillä on piknik puistossa.", "Tôi hy vọng ngày mai trời không mưa vì chúng tôi có buổi dã ngoại trong công viên.", "että + ei → ettei."),
            GrammarRichExample("Khó", "Hän kertoi, **ettei** hän ollut ehtinyt lukea viestiä, **koska** hänen puhelimensa oli rikki.", "Anh ấy kể rằng anh ấy đã không kịp đọc tin nhắn vì điện thoại của anh ấy bị hỏng.", "Ghép cả 2 mệnh đề phụ trong 1 câu, đều có dấu phẩy chuẩn."),
            GrammarRichExample("Khó", "Olen pahoillani, **ettemme** voineet osallistua, mutta olen varma, **että** tapaamme pian.", "Tôi rất tiếc rằng chúng tôi đã không thể tham dự, nhưng tôi chắc chắn rằng chúng ta sẽ sớm gặp nhau.", "että + emme → ettemme; dấu phẩy trước mỗi mệnh đề phụ.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tiedän hän asuu täällä.", "Tiedän, että hän asuu täällä.", "Tiếng Phần Lan KHÔNG được lược bỏ 'että' và BẮT BUỘC có dấu phẩy trước 'että'."),
            GrammarMistakeItem("Jään kotiin koska sataa.", "Jään kotiin, koska sataa.", "Luôn đặt dấu phẩy ngay trước 'koska' trong văn viết Phần Lan!"),
            GrammarMistakeItem("Koska minulla on kiire, niin en voi tulla. (thừa 'niin' trong văn viết).", "Koska minulla on kiire, en voi tulla.", "Trong kirjakieli, không thêm 'niin' sau dấu phẩy khi mệnh đề 'koska' đứng đầu (chỉ dùng trong khẩu ngữ).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "koska (liên từ + mệnh đề) vs. takia / vuoksi (hậu giới từ + danh từ)",
                differenceVi = "**koska** luôn cần một **mệnh đề có động từ** (*koska sataa*, *koska olen sairas*). Khi chỉ nêu một **danh từ** làm lý do, phải dùng **Genetiivi + takia / vuoksi** (*sateen takia*, *sairauden vuoksi*)!",
                exampleFi = "Jäin kotiin, **koska satoi**. = Jäin kotiin **sateen takia**.",
                exampleVi = "Biến đổi giữa koska ↔ takia là kỹ năng ăn điểm cực cao ở YKI B1–B2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **että** rút ngắn thành **et** (và *ettei* giữ nguyên hoặc *et ei*), còn **koska** thường rút thành **ku** (*Mä meen kotiin, ku oon väsyny*; *Se sano, et se tulee*).",
        registerPairs = listOf(
            "Hän sanoi, että hän tulee huomenna." to "Se sano, et se tulee huomenna.",
            "Jään kotiin, koska olen väsynyt." to "Mä jään kotiin, ku mä oon väsyny.",
            "Toivon, ettei sada." to "Toivon, ettei sada."
        ),
        memoryTipDetailedVi = "**Mẹo 'Thấy ETTÄ / KOSKA → Phẩy ngay phía trước!':** Trong bài viết YKI, cứ gõ *että* hoặc *koska* là kiểm tra dấu phẩy trước nó. Và nhớ bộ gộp siêu gọn **etten / ettet / ettei / ettemme / ettette / etteivät**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Nối 2 câu dùng 'että' và dạng phủ định gộp: 'Pelkään. Minä en ehdi junaan.'", "Pelkään, etten ehdi junaan.", "Phẩy trước että + gộp 'että en' → 'etten'."),
            GrammarSelfCheckItem("2. Viết lại dùng 'koska' thay cho 'sateen takia': 'Emme menneet rannalle sateen takia.'", "Emme menneet rannalle, koska satoi.", "Sau koska phải có động từ chia thì (satoi) và dấu phẩy trước koska."),
            GrammarSelfCheckItem("3. Sửa 2 lỗi chấm câu/từ: 'Luulen hän ei tule koska hänellä on töitä.'", "Luulen, ettei hän tule, koska hänellä on töitä.", "Thêm dấu phẩy + 'että' (hoặc 'ettei') và dấu phẩy trước 'koska'.")
        )
    ),

    "sivulause_jos_kun" to GrammarFormulaDetail(
        formulaId = "sivulause_jos_kun",
        meaningAndUsageVi = """
            **Phân biệt *jos* ("nếu") và *kun* ("khi"):** Hai liên từ phụ thuộc rất quen thuộc nhưng người học hay nhầm ở 2 chỗ: (1) dùng *jos* thay cho câu hỏi gián tiếp ("liệu... có... không") và (2) nhầm giữa điều kiện không chắc chắn (*jos*) với mốc thời gian chắc chắn (*kun*).

            **Khi nào dùng:**
            • **jos ("nếu"):** diễn tả **điều kiện, giả thuyết, khả năng chưa chắc xảy ra**.
              - Điều kiện có thể xảy ra (Preesens): ***Jos** huomenna sataa, jäämme kotiin.*
              - Điều kiện giả định/không có thật (Konditionaali ở CẢ HAI VẾ!): ***Jos** minulla **olisi** auto, **ajaisin** Lappiin.*
            • **kun ("khi / lúc / khi mà"):** diễn tả **thời gian của sự việc ĐÃ xảy ra, ĐANG xảy ra, lặp lại theo quy luật, hoặc CHẮC CHẮN sẽ xảy ra**:
              - Quá khứ: ***Kun** olin lapsi, asuin maalla.*
              - Thói quen/chắc chắn: ***Kun** aurinko nousee, lintujen laulu alkaa.*; ***Kun** saan palkkaa, maksan vuokran.*
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn 'jos' (chưa chắc) vs. 'kun' (chắc chắn / thời điểm quá khứ)",
                detailVi = "• Hỏi bản thân: 'Chuyện này có **chắc chắn** xảy ra / **đã** xảy ra không?'\n  - **CÓ** → dùng **kun** (*Kun tulin kotiin...*, *Kun täytän 30 vuotta...*).\n  - **CHƯA CHẮC / GIẢ ĐỊNH** → dùng **jos** (*Jos minulla on aikaa...*, *Jos voittaisin lotossa...*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Phối hợp thì/thức đúng chuẩn với 'jos'",
                detailVi = "• Điều kiện thực tế: **Jos + Preesens, Preesens / Imperatiivi** (*Jos sataa, ota sateenvarjo!*).\n• Điều kiện giả định hiện tại/tương lai: **Jos + Konditionaali, Konditionaali** (*Jos olisin sinä, menisin lääkäriin*).\n• Điều kiện trái quá khứ: **Jos + Kond. Perfekti, Kond. Perfekti** (*Jos olisin tiennyt, olisin kertonut*).\n• Dạng phủ định gộp trang trọng của *jos* (B2): *jollen, jollet, jollei, jollemme, jollette, jolleivät* (= *jos en, jos et, jos ei...*; còn *jos en/ei* luôn tự nhiên và phổ biến hơn!)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Luôn đặt dấu phẩy phân tách mệnh đề phụ",
                detailVi = "• *Soitan sinulle**, kun** saavun.* | ***Kun** saavun**,** soitan sinulle.*\n• *Tulen mukaan**, jos** ehdin.* | ***Jos** ehdin**,** tulen mukaan.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu 3 cặp sử dụng của 'jos' và 'kun'",
                headers = listOf("Ngữ cảnh", "jos (nếu)", "kun (khi)"),
                rows = listOf(
                    listOf("Quá khứ đã xảy ra", "(chỉ dùng khi giả định: Jos olisin...)", "Kun olin pieni, asuin Turussa."),
                    listOf("Hiện tại / tương lai", "Jos sataa, jään kotiin. (chưa chắc mưa)", "Kun kevät tulee, lumi sulaa. (chắc chắn)"),
                    listOf("Giả định Konditionaali", "Jos olisi aikaa, matkustaisin.", "(hiếm dùng với nghĩa giả định)"),
                    listOf("Câu hỏi gián tiếp ('liệu')", "CẤM DÙNG JOS! (phải dùng -ko/-kö)", "Không dùng 'kun'")
                ),
                footnoteVi = "Cấm kỵ số 1 (ảnh hưởng từ 'if' tiếng Anh): KHÔNG viết 'En tiedä, jos hän tulee' → PHẢI viết 'En tiedä, tuleeko hän'!"
            )
        ),
        exceptionsVi = listOf(
            "**Bẫy dịch từ tiếng Anh 'if':** Trong tiếng Anh, *if* vừa nghĩa là 'nếu' vừa nghĩa là 'liệu có... không' (*I don't know if he comes*). Trong tiếng Phần Lan, **jos CHỈ có nghĩa 'nếu'**; câu hỏi gián tiếp 'liệu có... không' BẮT BUỘC dùng **-ko/-kö** (*En tiedä, **tuleeko** hän* — xem công thức #116)!",
            "**kun** đôi khi còn mang sắc thái nguyên nhân nhẹ ('vì/bởi khi mà...'), đặc biệt trong khẩu ngữ (*En päässyt, kun olin kipeä*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Jos** sinulla on aikaa, mennään kahville!", "Nếu bạn có thời gian thì ta đi uống cà phê nhé!", "Điều kiện chưa chắc → jos + Preesens."),
            GrammarRichExample("Dễ", "**Kun** tulen töistä kotiin, syön ensin illallista.", "Khi đi làm về đến nhà, tôi ăn tối trước tiên.", "Thói quen lặp lại hằng ngày → kun."),
            GrammarRichExample("Trung bình", "**Kun** asuin Vietnamissa, en ollut koskaan nähnyt lunta.", "Khi tôi sống ở Việt Nam, tôi chưa từng bao giờ thấy tuyết.", "Quá khứ đã xảy ra → kun."),
            GrammarRichExample("Trung bình", "**Jos** voittaisin paljon rahaa, ostaisin asunnon meren rannalta.", "Nếu tôi thắng được nhiều tiền, tôi sẽ mua căn hộ bên bờ biển.", "Giả định → Konditionaali ở cả 2 vế."),
            GrammarRichExample("Khó", "Ilmoita minulle heti, **kun** saat tulokset, ja soita, **jos** tarvitset apua!", "Hãy báo ngay cho tôi khi bạn nhận được kết quả, và hãy gọi nếu bạn cần giúp đỡ!", "Phân biệt ngay trong cùng một câu: nhận kết quả (chắc chắn → kun) vs. cần giúp đỡ (chưa chắc → jos)."),
            GrammarRichExample("Khó", "**Jollei** bussi tule kymmenen minuutin kuluttua, lähdemme asemalle kävellen.", "Nếu xe buýt không tới sau 10 phút nữa thì chúng ta sẽ đi bộ ra ga.", "jos + ei → jollei (dạng gộp chuẩn B2).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("En tiedä, jos hän on kotona.", "En tiedä, onko hän kotona.", "KHÔNG BAO GIỜ dùng 'jos' cho câu hỏi gián tiếp 'liệu... có... không' — bắt buộc dùng đuôi -ko/-kö!"),
            GrammarMistakeItem("Jos olin lapsi, pidin jäätelöstä.", "Kun olin lapsi, pidin jäätelöstä.", "Mốc thời gian đã xảy ra trong quá khứ luôn dùng 'kun', không dùng 'jos'."),
            GrammarMistakeItem("Jos minulla on aikaa huomenna niin soitan sinulle.", "Jos minulla on aikaa huomenna, soitan sinulle.", "Trong văn viết chuẩn, đặt dấu phẩy giữa 2 mệnh đề và không cần chèn 'niin'.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "kun (khi) vs. kuin (hơn / như là)",
                differenceVi = "Chỉ khác đúng 1 chữ **i** nhưng nghĩa hoàn toàn khác nhau! **kun** = khi (*Kun tulen...*); **kuin** = hơn/như (*isompi **kuin** sinä*, *ennen **kuin***, *sama **kuin***).",
                exampleFi = "Hän tuli, **kun** soitin. ≠ Hän on vanhempi **kuin** minä.",
                exampleVi = "Lỗi viết nhầm kun/kuin rất hay gặp ngay cả ở người học B1!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **kun** rút thành **ku** (và hay kiêm luôn nghĩa *koska* = bởi vì!), còn sau mệnh đề *jos / ku* đứng đầu, người nói rất hay thêm chữ **ni / niin** (*Jos sataa, ni jäädään kotiin*).",
        registerPairs = listOf(
            "Kun tulen kotiin, soitan sinulle." to "Ku mä tuun kotiin, ni mä soitan sulle.",
            "Jos minulla olisi aikaa, lähtisin." to "Jos mul ois aikaa, mä lähtisin.",
            "En tiedä, tuleeko hän." to "Mä en tiiä, tuleeks se."
        ),
        memoryTipDetailedVi = "**Mẹo '3 không lẫn':** **JOS** = NẾU (chưa chắc — CẤM dùng cho *En tiedä... -ko?*!), **KUN** = KHI (chắc chắn / quá khứ), **KUIN** = HƠN / NHƯ (so sánh *isompi kuin*, *ennen kuin*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chọn 'jos', 'kun' hay '-ko': 'En ole varma, ____ hän pääsee mukaan.'", "pääseekö (không dùng jos!)", "Câu hỏi gián tiếp 'liệu anh ấy có tham gia được không' dùng đuôi -kö: pääseekö hän mukaan."),
            GrammarSelfCheckItem("2. Chọn 'jos' hay 'kun': '____ olin 10-vuotias, opin uimaan. / ____ huomenna paistaa aurinko, menemme rannalle.'", "Kun / Jos", "Quá khứ đã xảy ra → Kun; điều kiện thời tiết chưa chắc → Jos."),
            GrammarSelfCheckItem("3. Chọn 'kun' hay 'kuin': 'Kesä oli lämpimämpi ____ luulin, ____ matkustimme Ouluun.'", "kuin / kun", "So sánh hơn → kuin; chỉ thời điểm → kun.")
        )
    ),

    "sivulause_vaikka_jotta" to GrammarFormulaDetail(
        formulaId = "sivulause_vaikka_jotta",
        meaningAndUsageVi = """
            **Mệnh đề phụ nhượng bộ (*vaikka* = "mặc dù / dù cho") và mục đích (*jotta* = "để mà"):** hai liên từ "ăn điểm" quan trọng từ trình độ B1 trở lên giúp lập luận chặt chẽ và tự nhiên hơn hẳn câu đơn.

            **Khi nào dùng:**
            • **vaikka ("mặc dù / ngay cả khi"):** nối 2 ý tương phản nhau.
              - Sự thật đang/đã xảy ra (Preesens/Imperfekti): ***Vaikka** ulkona satoi, menimme lenkille.* (Dù trời mưa nhưng chúng tôi vẫn đi chạy bộ.)
              - Giả thiết ("ngay cả nếu"): *En myisi tätä taloa, **vaikka** saisin miljoonan!* (Tôi cũng chẳng bán căn nhà này dù có được trả một triệu!)
            • **jotta ("để mà / cốt là để"):** diễn tả **mục đích** của hành động ở mệnh đề chính — đặc biệt khi **2 mệnh đề CÓ CHỦ NGỮ KHÁC NHAU**, hoặc trong câu viết trang trọng/rõ ràng (*Puhun hitaasti, **jotta** kaikki ymmärtävät / ymmärtäisivät* = Tôi nói chậm để mọi người đều hiểu).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Dùng 'vaikka' (NHỚ: KHÔNG kèm 'mutta' ở mệnh đề sau!)",
                detailVi = "• **QUY TẮC BẮT BUỘC:** Tiếng Việt nói *'Mặc dù... nhưng...'*, nhưng tiếng Phần Lan **CẤM dùng cả *vaikka* lẫn *mutta* trong cùng 1 câu**!\n  - ✅ ***Vaikka** olen väsynyt, jatkan opiskelua.*\n  - ❌ *Vaikka olen väsynyt, mutta jatkan opiskelua.*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Dùng 'jotta' (thường đi với Konditionaali hoặc Preesens) & dạng phủ định gộp",
                detailVi = "• Sau *jotta*, người Phần Lan rất chuộng **Konditionaali (-isi-)** vì mục đích là điều ta hướng tới (*Säästän rahaa, **jotta** **voisin** ostaa asunnon*), nhưng Preesens vẫn hoàn toàn đúng (*Säästän rahaa, **jotta** **voin** ostaa asunnon*).\n• Phủ định gộp của *jotta* (hoặc *että*): **jotten / jottet / jottei / jottemme / jottette / jotteivät** (= *jotta en/ei...*; rất hay dùng *ettei* thay cho *jottei*: *Lähdin ajoissa, **jotten / etten** myöhästyisi*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dạng phủ định gộp của 'vaikka' (B2 trang trọng)",
                detailVi = "• Trong văn viết/báo chí B2: **vaikken, vaikket, vaikkei, vaikkemme, vaikkette, vaik eivät / vaikkeivät** (*Lähdin mukaan, **vaikken** tuntenut ketään* = dù tôi không quen ai). Tách rời (*vaikka en*) vẫn luôn đúng 100%!"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng so sánh cấu trúc & phủ định gộp của 'vaikka' và 'jotta'",
                headers = listOf("Liên từ", "Nghĩa", "Phủ định gộp (minä / hän / he)", "Ví dụ chuẩn"),
                rows = listOf(
                    listOf("vaikka", "mặc dù / dù cho", "vaikken / vaikkei / vaikkeivät", "Menin töihin, vaikken voinut hyvin."),
                    listOf("jotta", "để mà (mục đích)", "jotten / jottei / jotteivät", "Lähdin ajoissa, jotten myöhästyisi.")
                ),
                footnoteVi = "Cả 'vaikka' lẫn 'jotta' đều BẮT BUỘC có dấu phẩy phân tách với mệnh đề chính!"
            )
        ),
        exceptionsVi = listOf(
            "**vaikka** dùng đứng độc lập trước 1 từ/cụm từ còn mang nghĩa **'ví dụ như / kể cả / hoặc tùy...'** (*Voidaan tavata **vaikka** huomenna* = Ta có thể gặp nhau chẳng hạn như ngày mai nhé; *Tule **vaikka** heti* = Đến ngay cũng được!).",
            "Khi 2 mệnh đề mục đích **cùng chủ ngữ**, ngoài *jotta* bạn có thể dùng dạng rút gọn **-kse- + sở hữu** (#91) ở văn viết trang trọng (*Säästän rahaa **ostaakseni** asunnon* = *Säästän rahaa, jotta voisin ostaa asunnon*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Vaikka** ulkona on pakkasta, aurinko paistaa kauniisti.", "Mặc dù ngoài trời âm độ nhưng nắng chiếu rất đẹp.", "KHÔNG thêm 'mutta' ở vế hai!"),
            GrammarRichExample("Dễ", "Opiskelen joka päivä, **jotta** oppisin suomea nopeasti.", "Tôi học mỗi ngày để tôi có thể học tiếng Phần Lan nhanh chóng.", "jotta + Konditionaali (oppisin)."),
            GrammarRichExample("Trung bình", "Pidän tästä kaupungista, **vaikka** talvi on täällä melko pitkä.", "Tôi thích thành phố này mặc dù mùa đông ở đây khá dài.", "Phẩy đặt ngay trước vaikka."),
            GrammarRichExample("Trung bình", "Kirjoitan ohjeet selkeästi, **jotta** uudet työntekijät ymmärtävät ne heti.", "Tôi viết hướng dẫn rõ ràng để các nhân viên mới hiểu chúng ngay lập tức.", "2 chủ ngữ khác nhau (minä vs. uudet työntekijät) → dùng jotta."),
            GrammarRichExample("Khó", "Laitoimme herätyksen kuudeksi, **jottemme** myöhästyisi lennolta, **vaikka** olimme tosi väsyneitä.", "Chúng tôi đặt báo thức lúc 6 giờ để chúng tôi không bị trễ chuyến bay, dù chúng tôi rất mệt.", "jotta + emme → jottemme + Konditionaali."),
            GrammarRichExample("Khó", "Hän hymyili ystävällisesti, **vaikkei** ymmärtänyt kaikkea, ja kysyi tarkentavia kysymyksiä, **jotta** asia selviäisi.", "Cô ấy mỉm cười thân thiện dù không hiểu hết mọi thứ, và hỏi thêm câu làm rõ để vấn đề được sáng tỏ.", "vaikka + ei → vaikkei; jotta + selviäisi.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Vaikka sataa, mutta menen lenkille.", "Vaikka sataa, menen lenkille.", "Tuyệt đối KHÔNG dùng đồng thời cả 'vaikka' lẫn 'mutta' trong một câu! Chỉ chọn 1 trong 2."),
            GrammarMistakeItem("Opiskelen suomea että löytää työtä.", "Opiskelen suomea, jotta löytäisin työtä (hoặc: löytääkseni työtä).", "Sau 'jotta / että' phải có ĐỘNG TỪ CHIA NGÔI (löytäisin), KHÔNG dùng nguyên mẫu 1!"),
            GrammarMistakeItem("Puhun hiljaa jottei vauva herää.", "Puhun hiljaa, jottei vauva herää / heräisi.", "Thiếu dấu phẩy bắt buộc ngay trước 'jottei'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "jotta (mệnh đề mục đích) vs. -kse- + sở hữu (rút gọn mục đích #91)",
                differenceVi = "**jotta** dùng được cho **MỌI trường hợp** (cùng chủ ngữ lẫn khác chủ ngữ). Còn **-kse- + sở hữu** (*opiskellakseni*) CHỈ dùng khi **cùng một chủ ngữ** và mang văn phong gọn, trang trọng.",
                exampleFi = "Menin kurssille, **jotta oppisin** kieltä. = Menin kurssille **oppiakseni** kieltä.",
                exampleVi = "Khác chủ ngữ (*Puhun hitaasti, jotta **sinä** ymmärrät*) → BẮT BUỘC dùng jotta!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **vaikka** rút thành **vaik** (*Vaik sataa, me mennään*), còn **jotta** rất hay được thay bằng **et** (= *että*): *Mä puhun hitaasti, et sä ymmärrät* (= *jotta sinä ymmärrät*).",
        registerPairs = listOf(
            "Vaikka olen väsynyt, tulen mukaan." to "Vaik mä oon väsyny, mä tuun mukaan.",
            "Lähden aikaisin, jotten myöhästy." to "Mä lähen aikasii, etten myöhästy.",
            "Puhun hitaasti, jotta ymmärrät." to "Mä puhun hitaasti, et sä ymmärrät."
        ),
        memoryTipDetailedVi = "**Mẹo 'VAIKKA không MUTTA · JOTTA luôn có động từ chia ngôi':** (1) Thấy *vaikka* → gạch bỏ *mutta*; (2) Sau *jotta* luôn chia động từ (đẹp nhất là thêm **-isi-**: *jotta oppisin, jottei unohtuisi*); (3) Luôn đặt dấu phẩy trước cả hai!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Sửa lỗi trong câu: 'Vaikka koe oli vaikea, mutta pääsin läpi.'", "Vaikka koe oli vaikea, pääsin läpi.", "Bỏ 'mutta' khi câu đã có 'vaikka'."),
            GrammarSelfCheckItem("2. Nối 2 câu chỉ mục đích bằng 'jotta' + Konditionaali: 'Säästän rahaa. Voin matkustaa Suomeen.'", "Säästän rahaa, jotta voisin matkustaa Suomeen.", "Phẩy trước jotta + chia Konditionaali (voisin)."),
            GrammarSelfCheckItem("3. Viết lại dùng dạng phủ định gộp 'jottei': 'Otan kartan mukaan, jotta me emme eksy.'", "Otan kartan mukaan, jottemme eksy / eksyisi.", "Chủ ngữ 'me' → jotta + emme = jottemme (chú ý ngôi!).")
        )
    ),

    "ennen_kuin_sen_jalkeen_kun" to GrammarFormulaDetail(
        formulaId = "ennen_kuin_sen_jalkeen_kun",
        meaningAndUsageVi = """
            **Mệnh đề thời gian *ennen kuin* ("trước khi") và *sen jälkeen kun* ("sau khi"):** dùng để sắp xếp rõ ràng **trình tự trước – sau** của hai hành động có động từ đầy đủ (câu ghép 2 mệnh đề).

            **Khi nào dùng:**
            • **ennen kuin** + mệnh đề: "trước khi [ai đó làm gì]" (*Pesen kädet, **ennen kuin** syön* = Tôi rửa tay trước khi ăn).
            • **sen jälkeen kun** + mệnh đề: "sau khi [ai đó đã làm gì]" (***Sen jälkeen kun** olin syönyt, lähdin kävelylle* = Sau khi đã ăn xong, tôi đi dạo).
            • So sánh với giới từ (khi chỉ đi với **DANH TỪ**, không có động từ): **ennen + Partitiivi** (*ennen ruokaa* = trước bữa ăn) và **Genetiivi + jälkeen** (*ruoan jälkeen* = sau bữa ăn)!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Phân biệt MỆNH ĐỀ (có động từ) vs. CỤM DANH TỪ (không có động từ)",
                detailVi = "• **Có động từ chia ngôi:** dùng **ennen kuin** và **sen jälkeen kun**.\n  - *Pesen kädet, **ennen kuin** syön.*\n  - *Menin nukkumaan, **sen jälkeen kun** olin katsonut elokuvan.*\n• **Chỉ có danh từ:** dùng **ennen + Partitiivi** và **Genetiivi + jälkeen**.\n  - *Pesen kädet **ennen ruokaa**.*\n  - *Menin nukkumaan **elokuvan jälkeen**.*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Đặt dấu phẩy ĐÚNG chuẩn Kotus",
                detailVi = "• **ennen kuin** là một liên từ kép → dấu phẩy đặt **TRƯỚC *ennen kuin*** (KHÔNG đặt dấu phẩy giữa *ennen* và *kuin*!): *Lue ohjeet**, ennen kuin** aloitat.*\n• **sen jälkeen kun** cũng hoạt động như 1 liên từ kép → dấu phẩy đặt **TRƯỚC *sen jälkeen kun*** (khi đứng sau) hoặc **CUỐI mệnh đề phụ** (khi đứng đầu): *Lähdin kotiin**, sen jälkeen kun** kokous loppui.* / ***Sen jälkeen kun** kokous oli loppunut**,** lähdin kotiin.* (Lưu ý: nếu muốn nhấn mạnh riêng cụm *sen jälkeen*, cũng có thể viết *Lähdin kotiin sen jälkeen, kun kokous loppui* — cả hai cách phẩy đều được Kotus chấp nhận!)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Phối hợp thì tự nhiên với 'sen jälkeen kun'",
                detailVi = "• Với chuyện **tương lai / hiện tại lặp lại**: dùng **Perfekti** ở mệnh đề *sen jälkeen kun* (*Sen jälkeen kun **olen syönyt**, pesen astiat*).\n• Với chuyện **quá khứ**: dùng **Pluskvamperfekti** hoặc **Imperfekti** (*Sen jälkeen kun **olin muuttanut** Suomeen, aloitin kurssin*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu Trước khi / Sau khi (Mệnh đề vs. Cụm danh từ vs. Rút gọn B2)",
                headers = listOf("Nghĩa", "Cụm danh từ (A2)", "Mệnh đề đầy đủ (B1)", "Rút gọn văn viết (B2)"),
                rows = listOf(
                    listOf("Trước khi", "ennen kokousta (Part.)", "ennen kuin kokous alkaa", "—"),
                    listOf("Sau khi", "kokouksen jälkeen (Gen.)", "sen jälkeen kun kokous loppui", "kokouksen loputtua (#89)")
                ),
                footnoteVi = "Cẩn thận: luôn viết 'ennen kuin' (có chữ i), KHÔNG viết 'ennen kun' trong văn viết chuẩn!"
            )
        ),
        exceptionsVi = listOf(
            "**ennen kuin** luôn dùng **kuin** (có *i*, giống so sánh), còn **sen jälkeen kun** dùng **kun** (không *i*, chỉ thời gian)! Đây là cặp chính tả cực kỳ hay bị nhầm lẫn.",
            "Chú ý: trong mệnh đề **ennen kuin** có thể dùng phủ định khi nhấn mạnh 'mãi cho tới khi' hoặc đơn giản khẳng định như tiếng Việt (*En lähde, **ennen kuin** olet valmis* = Tôi sẽ không đi trước khi bạn xong)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Pesen aina kädet, **ennen kuin** syön.", "Tôi luôn rửa tay trước khi ăn.", "ennen kuin + mệnh đề có động từ; dấu phẩy trước ennen kuin."),
            GrammarRichExample("Dễ", "Lue kysymys tarkasti, **ennen kuin** vastaat.", "Hãy đọc kỹ câu hỏi trước khi trả lời.", "Mệnh lệnh + ennen kuin + Preesens."),
            GrammarRichExample("Trung bình", "**Ennen kuin** muutin Suomeen, opiskelin suomea verkossa.", "Trước khi chuyển đến Phần Lan, tôi đã học tiếng Phần Lan trực tuyến.", "ennen kuin đứng đầu câu → phẩy giữa 2 mệnh đề."),
            GrammarRichExample("Trung bình", "**Sen jälkeen kun** olin valmistunut yliopistosta, sain ensimmäisen työpaikkani.", "Sau khi tôi đã tốt nghiệp đại học, tôi có được công việc đầu tiên.", "Quá khứ: sen jälkeen kun + Pluskvamperfekti (olin valmistunut)."),
            GrammarRichExample("Khó", "Tarkista aina oikeinkirjoitus, **ennen kuin** lähetät hakemuksen, ja odota rauhassa, **sen jälkeen kun** olet palauttanut sen.", "Hãy luôn kiểm tra chính tả trước khi gửi đơn, và hãy kiên nhẫn chờ sau khi bạn đã nộp nó.", "Phối hợp cả 2 liên từ trong 1 câu với Perfekti (olet palauttanut)."),
            GrammarRichExample("Khó", "**Sen jälkeen kun** uusi raitiovaunulinja avattiin, työmatkani lyheni puolella tunnilla.", "Sau khi tuyến tàu điện mới được khai trương, quãng đường đi làm của tôi đã rút ngắn nửa tiếng.", "sen jälkeen kun + bị động quá khứ (avattiin).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Pesen kädet ennen kun syön.", "Pesen kädet, ennen kuin syön.", "1) Phải viết 'ennen kuin' (có chữ i!), không viết 'ennen kun'; 2) Đặt dấu phẩy trước 'ennen kuin'."),
            GrammarMistakeItem("Ennen kuin kokous, juon kahvia.", "Ennen kokousta juon kahvia / Ennen kuin kokous alkaa, juon kahvia.", "Không có động từ thì chỉ dùng 'ennen + Partitiivi' (ennen kokousta), KHÔNG thêm 'kuin'!"),
            GrammarMistakeItem("Jälkeen kun söin, lähdin ulos.", "Sen jälkeen kun olin syönyt, lähdin ulos.", "Tiếng Phần Lan BẮT BUỘC có chữ 'sen' đứng trước 'jälkeen kun' (sen jälkeen kun), không nói trọc 'jälkeen kun'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "sen jälkeen kun (B1) vs. TU-partisiippi -tua/-tyä (B2, #89)",
                differenceVi = "Nghĩa hoàn toàn giống nhau! *Sen jälkeen kun olin syönyt* (mệnh đề đầy đủ, tự nhiên cho cả nói & viết) ↔ *Syötyäni* (rút gọn 1 từ, sang trọng cho văn viết B2).",
                exampleFi = "**Sen jälkeen kun olin syönyt**, lähdin. = **Syötyäni** lähdin.",
                exampleVi = "Nắm cả 2 giúp bạn dễ dàng viết lại câu không bị lặp cấu trúc."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, người Phần Lan hay nói **ennen ku** (đọc rút gọn *kuin → ku*) và **sen jälkeen ku** (*Mä pesen kädet ennen ku syön; Sen jälkeen ku mä söin, mä lähdin*).",
        registerPairs = listOf(
            "Soita minulle, ennen kuin lähdet." to "Soita mulle ennen ku lähet.",
            "Sen jälkeen kun olin syönyt, menin nukkumaan." to "Sen jälkeen ku mä olin syöny, mä menin nukkuu.",
            "Lue teksti ennen kuin vastaat." to "Lue teksti ennen ku vastaat."
        ),
        memoryTipDetailedVi = "**Mẹo chính tả chống mất điểm YKI:** **ennen kUIn** (có **i**!) ↔ **sen jälkeen kUn** (phải có **sen** phía trước, **kun** không có **i**!). Nếu chỉ có danh từ không động từ → **ennen + Part.** / **Gen. + jälkeen**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền 'ennen', 'ennen kuin', 'jälkeen' hoặc 'sen jälkeen kun': 'Juon kahvia ____ (töiden) ja pesen hampaat, ____ (menen nukkumaan).'", "töiden jälkeen / ennen kuin", "töiden (Gen. danh từ) + jälkeen; có động từ (menen) → ennen kuin."),
            GrammarSelfCheckItem("2. Sửa lỗi sai: 'Jälkeen kun saavuin kotiin, tein ruokaa.'", "Sen jälkeen kun olin saapunut / saavuin kotiin, tein ruokaa.", "Thiếu chữ 'sen' trước 'jälkeen kun'."),
            GrammarSelfCheckItem("3. Sửa lỗi sai: 'Soita ennen kun tulet!'", "Soita, ennen kuin tulet!", "Đổi 'kun' → 'kuin' và thêm dấu phẩy trước 'ennen kuin'.")
        )
    ),

    "relatiivipronomini_joka_mika" to GrammarFormulaDetail(
        formulaId = "relatiivipronomini_joka_mika",
        meaningAndUsageVi = """
            **Đại từ quan hệ *joka* vs. *mikä* ("người mà / cái mà / điều mà"):** dùng để mở mệnh đề phụ bổ nghĩa cho một danh từ hoặc cả một câu đứng trước (tương đương *who / which / that* trong tiếng Anh).

            **Quy tắc vàng phân biệt *joka* và *mikä*:**
            • **joka** (phổ biến nhất — dùng cho cả **NGƯỜI lẫn VẬT**!): thay thế cho một **danh từ cụ thể đứng ngay trước nó** (*mies, **joka** asuu täällä*; *kirja, **jota** luen*; *kaupungit, **joissa** kävin*).
            • **mikä** dùng trong 3 trường hợp đặc biệt:
              1. Thay thế cho **CẢ MỘT MỆNH ĐỀ / SỰ VIỆC** đứng trước (*Satoi koko päivän, **mikä** harmitti meitä* = Trời mưa cả ngày, **điều đó** làm chúng tôi bực mình).
              2. Đứng sau **tính từ so sánh nhất (Superlatiivi)** (*Se on paras kirja, **minkä** olen lukenut*).
              3. Đứng sau đại từ bất định/tổng quát như ***kaikki, se, ainoa, jotakin, mitään*** (*Kaikki, **mitä** sanoit, on totta*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Xác định SỐ (ít/nhiều) của 'joka' theo DANH TỪ ĐỨNG TRƯỚC",
                detailVi = "• Danh từ trước số ít → dùng cột số ít (**joka, jonka, jota, jossa...**).\n• Danh từ trước số nhiều → dùng cột số nhiều (**jotka, joiden, joita, joissa...**)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Xác định CÁCH của 'joka' theo ĐỘNG TỪ TRONG MỆNH ĐỀ PHỤ!",
                detailVi = "• Cách của *joka* **KHÔNG** phụ thuộc vào cách của danh từ đứng trước, mà phụ thuộc vào **vai trò/Rektio bên trong mệnh đề quan hệ**!\n  - Chủ ngữ → *joka / jotka*: *Tämä on ystävä, **joka** asuu Oulussa.*\n  - Tân ngữ Partitiivi → *jota / joita*: *Kirja, **jota** luen, on hyvä.*\n  - Sở hữu / tân ngữ toàn phần → *jonka / joiden*: *Nainen, **jonka** auto on punainen*; *Kirja, **jonka** ostin.*\n  - Nơi chốn / Rektio → *jossa, josta, johon, jolla, jolta, jolle*: *Talo, **jossa** asun*; *Elokuva, **josta** pidän* (*pitää -sta*!); *Ystävä, **jolle** soitin* (*soittaa -lle*!)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Luôn đặt dấu phẩy kẹp mệnh đề quan hệ!",
                detailVi = "• Mệnh đề quan hệ ở cuối câu: 1 dấu phẩy trước *joka/mikä* (*Tunnen miehen**, joka** puhuu suomea.*).\n• Mệnh đề quan hệ chen giữa câu: **2 dấu phẩy** mở & đóng (*Mies**, joka** puhuu suomea**,** on opettajani.*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách đầy đủ của 'joka' (số ít & số nhiều) và 'mikä'",
                headers = listOf("Cách", "joka (số ít)", "jotka (số nhiều)", "mikä (cả câu / kaikki)"),
                rows = listOf(
                    listOf("Nominatiivi", "joka", "jotka", "mikä"),
                    listOf("Genetiivi / Obj. -n", "jonka", "joiden", "minkä"),
                    listOf("Partitiivi", "jota", "joita", "mitä"),
                    listOf("Inessiivi (-ssa)", "jossa", "joissa", "missä"),
                    listOf("Elatiivi (-sta)", "josta", "joista", "mistä"),
                    listOf("Illatiivi (mihin)", "johon", "joihin", "mihin"),
                    listOf("Adessiivi (-lla)", "jolla", "joilla", "millä"),
                    listOf("Ablatiivi (-lta)", "jolta", "joilta", "miltä"),
                    listOf("Allatiivi (-lle)", "jolle", "joille", "mille")
                ),
                footnoteVi = "Lưu ý: 'joka' biến cách theo thân jo- (chỉ Nominatiivi là joka/jotka và Genetiivi sg. là jonka!)."
            )
        ),
        exceptionsVi = listOf(
            "**joka** có một từ đồng âm hoàn toàn khác nghĩa: từ bất biến **joka = 'mỗi'** (*joka päivä, joka vuosi, joka kerta*). Đừng nhầm với đại từ quan hệ *joka*!",
            "Khi nhắc tới **địa điểm**, có thể thay *jossa / josta / johon* bằng trạng từ quan hệ ***missä / mistä / mihin*** (*Kaupunki, **jossa** asun* = *Kaupunki, **missä** asun* — tuy nhiên *jossa* luôn trang trọng và chuẩn mực hơn trong văn viết!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tämä on ystäväni, **joka** asuu Tampereella.", "Đây là bạn tôi, người sống ở Tampere.", "joka dùng cho CẢ người lẫn vật!"),
            GrammarRichExample("Dễ", "Talo, **jossa** asumme, on rakennettu vuonna 1980.", "Ngôi nhà nơi chúng tôi đang sống được xây năm 1980.", "asua đòi Inessiivi → jossa; kẹp giữa 2 dấu phẩy."),
            GrammarRichExample("Trung bình", "Pidän paljon kirjasta, **jonka** sain sinulta syntymäpäivälahjaksi.", "Tôi rất thích cuốn sách mà tôi đã nhận từ bạn làm quà sinh nhật.", "Tân ngữ toàn phần của 'sain' → jonka."),
            GrammarRichExample("Trung bình", "Hän pääsi yliopistoon, **mikä** oli koko perheelle suuri ilo.", "Anh ấy đã đậu đại học, điều đó là niềm vui lớn cho cả gia đình.", "mikä thay cho CẢ mệnh đề đứng trước."),
            GrammarRichExample("Khó", "Nämä ovat ne kurssit, **joista** kerroin ja **joihin** haluan osallistua ensi syksynä.", "Đây là những khóa học mà tôi đã kể về và tôi muốn tham gia vào mùa thu tới.", "Số nhiều: kertoa -sta → joista; osallistua -Vn → joihin."),
            GrammarRichExample("Khó", "Tämä on parasta ruokaa, **mitä** olen koskaan syönyt, ja kiitän kaikkia, **joilta** sain apua.", "Đây là món ăn ngon nhất mà tôi từng ăn, và tôi cảm ơn tất cả những người mà tôi đã nhận được sự giúp đỡ từ họ.", "Sau so sánh nhất 'parasta' dùng mitä; saada -lta (pl.) → joilta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tämä on opettaja, kuka opettaa suomea.", "Tämä on opettaja, joka opettaa suomea.", "Trong văn viết chuẩn, đại từ quan hệ cho NGƯỜI luôn là 'joka', KHÔNG dùng từ để hỏi 'kuka'!"),
            GrammarMistakeItem("Hän tuli ajoissa, joka yllätti minut.", "Hän tuli ajoissa, mikä yllätti minut.", "Khi thay thế cho CẢ MỘT CÂU đứng trước ('việc anh ấy đến đúng giờ'), bắt buộc dùng 'mikä', không dùng 'joka'!"),
            GrammarMistakeItem("Elokuva, joka pidän, on uusi.", "Elokuva, josta pidän, on uusi.", "Động từ 'pitää' trong mệnh đề phụ đòi Elatiivi (-sta) → phải chia 'joka' thành 'josta'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "joka (thay 1 danh từ) vs. mikä (thay cả câu / sau kaikki & superlatiivi)",
                differenceVi = "Thử thay bằng tiếng Việt: nếu dịch là '**người mà / cái [danh từ] mà**' → chọn **joka**. Nếu dịch là '**điều mà (cả sự việc vừa nói)**' hoặc đứng sau *kaikki / paras* → chọn **mikä**!",
                exampleFi = "Ostin **kirjan, joka** oli halpa. ≠ Ostin kirjan, **mikä** oli hyvä idea.",
                exampleVi = "Rất hay ra bài điền từ phân biệt joka/mikä ở trình độ B1–B2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, người bản xứ hay dùng **mikä** cho đồ vật (thay cho *joka*: *se kirja, minkä mä ostin*) và đôi khi dùng **kuka** cho người (*se tyyppi, kuka asuu täs*), nhưng trong **kirjakieli / thi YKI** phải giữ đúng chuẩn **joka** cho danh từ cụ thể!",
        registerPairs = listOf(
            "Tämä on se kirja, jonka ostin." to "Tää on se kirja, minkä mä ostin.",
            "Se nainen, joka istuu tuolla, on pomoni." to "Se nainen, kuka / joka istuu tuol, on mun pomo.",
            "Se oli parasta, mitä olen nähnyt." to "Se oli parast, mitä mä oon nähny."
        ),
        memoryTipDetailedVi = "**Mẹo 'JOKA cho 1 vật/người · MIKÄ cho cả câu & superlatiivi':** Nhớ luôn kiểm tra **động từ phía sau *joka*** để chia đúng cách (*josta pidän, jolle soitin, jossa asun, jota odotan*), và luôn đặt dấu phẩy kẹp mệnh đề quan hệ!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng của 'joka': 'Ystävä, ____ (soittaa + -lle) eilen, ja kirjat, ____ (pitää + -sta) eniten.'", "jolle / joista", "Số ít + Allatiivi → jolle; số nhiều + Elatiivi → joista."),
            GrammarSelfCheckItem("2. Chọn 'joka' hay 'mikä': 'Juna oli myöhässä, ____ pilasi suunnitelmamme.'", "mikä", "Thay thế cho cả mệnh đề 'tàu bị trễ' → bắt buộc dùng 'mikä'."),
            GrammarSelfCheckItem("3. Điền đúng dạng của 'joka': 'Kaupunki, ____ (muuttaa + Ill.) viime vuonna, on kaunis.'", "johon", "muuttaa đòi Illatiivi → số ít Illatiivi của joka là 'johon'.")
        )
    )
)
