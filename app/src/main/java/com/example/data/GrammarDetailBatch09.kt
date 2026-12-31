package com.example.data

/**
 * Rich grammar formula details — Batch 09 (Formulas #65–#72):
 * Rektio nguyên tắc chung, Rektio Elatiivi (pitää/tykätä), Partitiivi (auttaa/odottaa),
 * Illatiivi (tutustua/osallistua), Mihin (jäädä/jättää/unohtaa), Mistä (ostaa/löytää/hakea),
 * Giao tiếp (kysyä/pyytää/vastata), Nói chuyện (kertoa/puhua/keskustella).
 */
val grammarDetailBatch09: Map<String, GrammarFormulaDetail> = mapOf(
    "rektio_verbit" to GrammarFormulaDetail(
        formulaId = "rektio_verbit",
        meaningAndUsageVi = """
            **Nguyên tắc Rektio (Cách bắt buộc đi theo động từ / tính từ):** Trong tiếng Phần Lan, thay vì dùng giới từ rời như tiếng Anh (*listen **to**, interested **in**, depend **on***), mỗi động từ hoặc tính từ lại **ép danh từ / đại từ / từ để hỏi đứng sau nó phải chia ở MỘT CÁCH CỐ ĐỊNH**. Quy tắc ràng buộc này gọi là **Rektio**.

            **Tại sao Rektio quyết định trình độ B1–B2:**
            • Không thể dịch từng chữ từ tiếng Việt hay tiếng Anh để đoán cách! Ví dụ: tiếng Việt nói *"mua **ở** cửa hàng"* nhưng tiếng Phần nói *"mua **từ** cửa hàng"* (*ostaa kaupasta*); *"quên **ở** nhà"* nhưng tiếng Phần nói *"quên **vào** nhà"* (*unohtaa kotiin*)!
            • Rektio còn chi phối cả **câu hỏi** (*Mistä pidät?*, *Kenelle soitat?*) và **đại từ quan hệ *joka*** (*Elokuva, **josta** pidän* = Bộ phim mà tôi thích).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Học mỗi động từ mới KÈM THEO CÁCH REKTIO của nó như 1 cụm dính liền",
                detailVi = "• Thay vì chỉ học *tykätä = thích*, hãy học: **tykätä jostakin (-sta/-stä)**.\n• Thay vì chỉ học *tutustua = làm quen*, hãy học: **tutustua johonkin (-Vn/-seen)**.\n• Thay vì chỉ học *auttaa = giúp*, hãy học: **auttaa jotakuta (Partitiivi)**."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Ghi nhớ 6 nhóm Rektio lớn nhất của tiếng Phần Lan",
                detailVi = "• **1. Partitiivi (-a/-ta):** *rakastaa, auttaa, odottaa, etsiä, pelätä, katsoa, kuunnella, opiskella*.\n• **2. Elatiivi (-sta/-stä):** *pitää, tykätä, nauttia, kertoa, puhua, ostaa, löytää, johtua, riippua, huolehtia, kiinnostunut, ylpeä*.\n• **3. Illatiivi (-Vn/-seen):** *tutustua, osallistua, ihastua, rakastua, vastata, luottaa, keskittyä, vaikuttaa, jäädä, unohtaa, tyytyväinen, valmis*.\n• **4. Inessiivi (-ssa/-ssä):** *käydä, onnistua, epäonnistua, pärjätä, viihtyä*.\n• **5. Ablatiivi (-lta/-ltä):** *kysyä, pyytää, saada (người), näyttää, maistua, tuntua, kuulostaa*.\n• **6. Allatiivi (-lle):** *soittaa, antaa, kertoa (người), sopia, kelvata, nauraa*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Áp dụng Rektio khi danh từ theo sau là MỘT ĐỘNG TỪ (danh từ hóa -minen)",
                detailVi = "• Nếu sau động từ/tính từ Rektio là một hành động, bạn biến động từ đó thành danh từ **-minen** rồi chia đúng cách Rektio:\n  - *Pidän **uimisesta*** (Tôi thích bơi — Elatiivi!).\n  - *Olen kyllästynyt **odottamiseen*** (Tôi chán đợi — Illatiivi!).\n  - *Kiitos **auttamisesta** / **auttamasta***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bản đồ 6 họ Rektio cốt lõi + Từ để hỏi tương ứng",
                headers = listOf("Cách Rektio", "Hỏi vật / người", "Động từ & tính từ tiêu biểu"),
                rows = listOf(
                    listOf("Partitiivi (-a/-ta)", "Mitä? / Ketä?", "auttaa, odottaa, etsiä, pelätä, rakastaa"),
                    listOf("Elatiivi (-sta/-stä)", "Mistä? / Kenestä?", "pitää, tykätä, kertoa, ostaa, johtua, kiinnostunut"),
                    listOf("Illatiivi (-Vn/-seen)", "Mihin? / Keneen?", "tutustua, osallistua, vastata, vaikuttaa, tyytyväinen"),
                    listOf("Inessiivi (-ssa/-ssä)", "Missä? / Kenessä?", "käydä, onnistua, epäonnistua, pärjätä, viihtyä"),
                    listOf("Ablatiivi (-lta/-ltä)", "Miltä? / Keneltä?", "kysyä, pyytää, maistua, tuntua, näyttää"),
                    listOf("Allatiivi (-lle)", "Mille? / Kenelle?", "soittaa, sopia, antaa, vastata (người)")
                ),
                footnoteVi = "Quy tắc vàng: Hỏi bằng cách nào (Mistä? / Mihin? / Kenelle?) thì trả lời bằng ĐÚNG cách đó!"
            )
        ),
        exceptionsVi = listOf(
            "Nhiều động từ có **2 Rektio khác nhau cho 2 nghĩa khác nhau**! Ví dụ: *pitää **kahvista*** (thích cà phê) vs. *pitää **ovi** auki* (giữ cửa mở); *soittaa **äidille*** (gọi cho mẹ) vs. *soittaa **pianoa*** (chơi đàn piano); *vastata **kysymykseen*** (trả lời câu hỏi) vs. *vastata **opettajalle*** (trả lời giáo viên).",
            "Khi tân ngữ Rektio là **cả một mệnh đề *että***, trong câu viết hay đặt đại từ đệm **siitä / siihen / siltä** ở mệnh đề chính (*Olen varma **siitä**, että onnistut*; *Se riippuu **siitä**, sataako*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Mistä** sinä pidät? — Pidän **kahvista** ja **musiikista**.", "Bạn thích gì? — Tôi thích cà phê và âm nhạc.", "pitää đòi Elatiivi (-sta) ở cả câu hỏi lẫn câu trả lời."),
            GrammarRichExample("Dễ", "**Kenelle** sinä soitat? — Soitan **äidilleni**.", "Bạn đang gọi cho ai? — Tôi đang gọi cho mẹ tôi.", "soittaa đòi Allatiivi (-lle)."),
            GrammarRichExample("Trung bình", "Etsin **uutta asuntoa** ja odotan **vastausta** vuokranantajalta.", "Tôi đang tìm căn hộ mới và đợi câu trả lời từ chủ nhà.", "etsiä & odottaa đòi Partitiivi; từ người dùng Ablatiivi (-lta)."),
            GrammarRichExample("Trung bình", "Haluan tutustua **suomalaiseen kulttuuriin** ja osallistua **kurssiin**.", "Tôi muốn tìm hiểu văn hóa Phần Lan và tham gia khóa học.", "tutustua & osallistua đòi Illatiivi."),
            GrammarRichExample("Khó", "Tämä on juuri se työpaikka, **josta** haaveilin ja **johon** hain viime kuussa.", "Đây chính là công việc mà tôi từng mơ ước và đã ứng tuyển tháng trước.", "Rektio chi phối đại từ quan hệ 'joka': haaveilla -sta (josta); hakea -Vn (johon)."),
            GrammarRichExample("Khó", "Onnistuminen riippuu **siitä**, kuinka hyvin keskitymme **harjoitteluun** ja välitämme **palautteesta**.", "Thành công phụ thuộc vào việc chúng ta tập trung vào luyện tập và quan tâm đến góp ý tốt đến đâu.", "riippua + siitä; keskittyä + Ill.; välittää + Elat.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Mitä sinä pidät? — Pidän kahvia.", "Mistä sinä pidät? — Pidän kahvista.", "Động từ 'pitää' (thích) đòi Elatiivi (-sta) ở cả từ để hỏi (Mistä) lẫn danh từ (kahvista)."),
            GrammarMistakeItem("Osallistun kurssissa / Tutustun kulttuurista.", "Osallistun kurssiin / Tutustun kulttuuriin.", "osallistua và tutustua đều mang nghĩa 'hướng vào tham gia/làm quen' nên đòi Illatiivi!"),
            GrammarMistakeItem("Se riippuu jos sataa.", "Se riippuu siitä, sataako.", "riippua đòi Elatiivi (siitä) và câu hỏi gián tiếp dùng -ko/-kö, không dùng 'jos'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Rektio cố định vs. Cách địa điểm tự do",
                differenceVi = "Với cách địa điểm tự do (*Olen talossa / Menen taloon / Tulen talosta*), bạn chọn cách theo hướng di chuyển. Với Rektio (*Pidän talosta / Tutustun taloon / Käyn talossa*), **động từ khóa cứng 1 cách duy nhất** bất kể tư duy tiếng Việt ra sao.",
                exampleFi = "**Käyn** kaupassa (Iness.) ≠ **Menen** kauppaan (Ill.) ≠ **Ostan** kaupasta (Elat.).",
                exampleVi = "Cùng là siêu thị nhưng 3 động từ bắt buộc 3 cách khác nhau!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, quy tắc Rektio hầu như **KHÔNG ĐỔI** so với kirjakieli (*Mä tykkään kahvist, Meen käymään kaupas, Ostin sen kaupast, Tutustuin siihen*) — chỉ rút ngắn phát âm đuôi cách (*-sta → -st, -ssa → -s, -lta → -lt*)!",
        registerPairs = listOf(
            "Mistä sinä pidät eniten?" to "Mist sä tykkäät eniten?",
            "Ostin tämän takin kaupasta." to "Mä ostin tän takin kaupast.",
            "Unohdin avaimet kotiin." to "Mä unohdin avaimet kotiin."
        ),
        memoryTipDetailedVi = "**Mẹo 'Học động từ kèm câu hỏi':** Khi ghi chép từ mới vào Rương từ, hãy luôn ghi kèm chữ hỏi ngắn: **pitää (mistä?)**, **tutustua (mihin?)**, **auttaa (ketä?)**, **kysyä (keneltä?)**, **soittaa (kenelle?)**, **käydä (missä?)**. Sau 2 tuần bạn sẽ phản xạ Rektio tự nhiên như người bản xứ!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng từ để hỏi theo Rektio: '____ (pitää) sinä pidät? / ____ (soittaa) sinä soitat? / ____ (odottaa) sinä odotat?'", "Mistä / Kenelle / Ketä (hoặc Mitä)", "pitää → Mistä; soittaa → Kenelle; odottaa → Ketä/Mitä."),
            GrammarSelfCheckItem("2. Điền đúng dạng của 'joka': 'Kurssi, ____ (osallistua) ensi viikolla, ja kirja, ____ (nauttia) todella.'", "johon / josta", "osallistua đòi Illatiivi (johon); nauttia đòi Elatiivi (josta)."),
            GrammarSelfCheckItem("3. Ghép 1 câu đúng Rektio với 'riippua' và 'sää' (thời tiết).", "Matkamme riippuu säästä.", "riippua đòi Elatiivi (-sta/-stä): sää → säästä.")
        )
    ),

    "rektio_pitaa_tykata" to GrammarFormulaDetail(
        formulaId = "rektio_pitaa_tykata",
        meaningAndUsageVi = """
            **Rektio Elatiivi (*-sta/-stä*) — nhóm sở thích & tận hưởng (*pitää, tykätä, nauttia*):** Diễn tả "thích / khoái / tận hưởng cái gì hoặc ai đó" — cả 3 động từ đều ép đối tượng theo sau chia ở **Elatiivi (-sta/-stä)**!

            **Sắc thái 3 động từ:**
            • **pitää** (trung tính, chuẩn kirjakieli & lịch sự): *Pidän **kahvista*** (Tôi thích cà phê), *Pidän **sinusta*** (Tôi thích bạn).
            • **tykätä** (thân mật, cực phổ biến trong giao tiếp đời thường & cả bài viết nhẹ): *Tykkään **jäätelöstä*** (Tôi thích kem), *Tykkään **sinusta***!
            • **nauttia** ("tận hưởng, thưởng thức sâu sắc"): *Nautin **kesästä*** (Tôi tận hưởng mùa hè), *Nautin **hiljaisuudesta*** (Tôi tận hưởng sự yên tĩnh).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia đúng K-P-T cho cả 3 động từ (CỰC HAY SAI!)",
                detailVi = "• **pitää (VT1, K-P-T thuận t → d):** *pidän, pidät, pitää, pidämme, pidätte, pitävät* (PĐ: *en pidä*; QK: *pidin*, *en pitänyt*).\n• **tykätä (VT4, K-P-T ngược k → kk):** *tykkään, tykkäät, tykkää, tykkäämme, tykkäätte, tykkäävät* (PĐ: *en tykkää*; QK: *tykkäsin*, *en tykännyt*).\n• **nauttia (VT1, K-P-T thuận tt → t):** *nautin, nautit, nauttii, nautimme, nautitte, nauttivat* (PĐ: *en nauti*; QK: *nautin*, *en nauttinut*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia danh từ / đại từ theo sau ở Elatiivi (-sta / -stä)",
                detailVi = "• Số ít: *kahvi → **kahvista***, *suomen kieli → **suomen kielestä***, *uusi työ → **uudesta työstä***, *sinä → **sinusta***.\n• Số nhiều: *koirat → **koirista***, *suomalaiset elokuvat → **suomalaisista elokuvista***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Khi theo sau là ĐỘNG TỪ ('thích làm gì') — CẢNH BÁO BẪY LỚN VỚI 'PITÄÄ'!",
                detailVi = "• Với **pitää** & **nauttia**: **BẮT BUỘC** danh từ hóa động từ sang **-minen + -sta (-misesta)**! (*Pidän **uimisesta*** = Tôi thích bơi; *Nautin **lukemisesta*** = Tôi thích đọc sách).\n  - ⚠️ **KHÔNG** nói *Pidän uida*! Vì *pitää + nguyên mẫu* là cấu trúc bắt buộc nghĩa là *'phải'* (*Minun pitää uida*)!\n• Với **tykätä**: dùng được CẢ HAI — **-misesta** (*Tykkään **uimisesta***) lẫn **A-infinitiivi** (*Tykkään **uida*** — rất tự nhiên trong lời nói!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia 6 ngôi & Rektio của pitää, tykätä, nauttia",
                headers = listOf("Ngôi", "pitää (VT1 t→d)", "tykätä (VT4 k→kk)", "nauttia (VT1 tt→t)"),
                rows = listOf(
                    listOf("minä (KĐ / PĐ)", "pidän / en pidä", "tykkään / en tykkää", "nautin / en nauti"),
                    listOf("sinä", "pidät", "tykkäät", "nautit"),
                    listOf("hän", "pitää", "tykkää", "nauttii"),
                    listOf("me", "pidämme", "tykkäämme", "nautimme"),
                    listOf("te", "pidätte", "tykkäätte", "nautitte"),
                    listOf("he", "pitävät", "tykkäävät", "nauttivat"),
                    listOf("Quá khứ (minä / PĐ)", "pidin / en pitänyt", "tykkäsin / en tykännyt", "nautin / en nauttinut")
                ),
                footnoteVi = "Cả 3 đều đòi Elatiivi (-sta/-stä) ở cả câu khẳng định lẫn phủ định! (En pidä kahvista — KHÔNG đổi sang Partitiivi!)"
            )
        ),
        exceptionsVi = listOf(
            "**Câu phủ định KHÔNG đổi Elatiivi sang Partitiivi!** *Pidän **kahvista*** → *En pidä **kahvista*** (vẫn giữ *-sta*! Quy tắc đổi phủ định sang Partitiivi chỉ áp dụng cho TÂN NGỮ trực tiếp, KHÔNG áp dụng cho cách Rektio *-sta/-Vn/-lla/-lle*!).",
            "**rakastaa** (yêu) và **vihata** (ghét) lại thuộc nhóm **Partitiivi**, KHÔNG dùng Elatiivi (*Rakastan **sinua***, *Vihaan **kylmää säätä***)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Pidän **kahvista**, mutta en tykkää **maidosta**.", "Tôi thích cà phê, nhưng tôi không thích sữa.", "Cả khẳng định lẫn phủ định đều giữ Elatiivi (-sta)."),
            GrammarRichExample("Dễ", "**Nautin** lämpimästä **kesästä** ja pitkistä **illoista**.", "Tôi tận hưởng mùa hè ấm áp và những buổi tối dài.", "nauttia (tt→t) + Elatiivi số ít & số nhiều."),
            GrammarRichExample("Trung bình", "Lapset **tykkäävät** **jäätelöstä** ja **uimisesta** meressä.", "Lũ trẻ thích kem và thích bơi ở biển.", "Động từ sau tykätä/pitää danh từ hóa thành -misesta (uimisesta)."),
            GrammarRichExample("Trung bình", "**Pidätkö** suomalaisesta **ruoasta**? — Kyllä, pidän erityisesti **lohikeitosta**!", "Bạn có thích đồ ăn Phần Lan không? — Có, tôi đặc biệt thích súp cá hồi!", "ruoka → ruoasta (k→∅); lohikeitto → lohikeitosta (tt→t)."),
            GrammarRichExample("Khó", "En ole koskaan **pitänyt** kiireestä, vaan **nautin** rauhallisesta **lukemisesta** ja **matkustamisesta**.", "Tôi chưa bao giờ thích sự vội vã, mà tôi tận hưởng việc đọc sách yên tĩnh và du lịch.", "Perfekti phủ định: en ole pitänyt + Elatiivi."),
            GrammarRichExample("Khó", "Vaikka aluksi en **tykännyt** pimeästä **talvesta**, nyt **nautin** **hiihtämisestä** ja **saunomisesta** ystävien kanssa.", "Dù lúc đầu tôi không thích mùa đông tối tăm, giờ tôi rất tận hưởng việc trượt tuyết và xông hơi cùng bạn bè.", "en tykännyt (giữ k yếu!) + -misesta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tykkään kahvia / Pidän sinua.", "Tykkään kahvista / Pidän sinusta.", "tykätä và pitää luôn đòi Elatiivi (-sta/-stä), khác với rakastaa (+ Partitiivi)!"),
            GrammarMistakeItem("Pidän lukea kirjoja.", "Pidän kirjojen lukemisesta (hoặc: Tykkään lukea kirjoja).", "Không dùng 'pitää + nguyên mẫu' cho nghĩa 'thích' — phải danh từ hóa thành '-misesta'!"),
            GrammarMistakeItem("En tykkännyt siitä.", "En tykännyt siitä.", "NUT-partisiippi của VT4 giữ bậc YẾU của nguyên mẫu: tykätä → tykännyt (1 chữ k!).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "tykätä / pitää (-sta) vs. rakastaa (Partitiivi)",
                differenceVi = "Cùng là nhóm cảm xúc yêu thích nhưng 2 cách khác hẳn: *Tykkään / Pidän **sinusta*** (Elatiivi) ≠ *Rakastan **sinua*** (Partitiivi).",
                exampleFi = "**Pidän** tästä kaupungista, ja oikeastaan **rakastan** tätä kaupunkia!",
                exampleVi = "Hai cách cạnh nhau trong 1 câu là minh chứng rõ nhất của Rektio!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, người Phần Lan dùng **tykätä** nhiều hơn hẳn *pitää* (*Mä tykkään täst*, *En tykkää yhtään*, *Tykkääks sä kahvist?*). *pitää* khi nói 'thích' nghe hơi trang trọng/sách vở trong lời nói hàng ngày.",
        registerPairs = listOf(
            "Pidän paljon tästä musiikista." to "Mä tykkään tosi paljo täst musiikist.",
            "Pidätkö suomalaisesta ruoasta?" to "Tykkääks sä suomalaisest ruuast?",
            "En pitänyt siitä elokuvasta." to "Mä en tykänny siit leffast."
        ),
        memoryTipDetailedVi = "**Mẹo 'Thích – Khoái – Tận hưởng = -STA/-STÄ':** **pitää · tykätä · nauttia** luôn kéo theo **-sta/-stä** kể cả ở câu phủ định (*En pidä siitä*). Thích làm hành động gì với *pitää / nauttia* thì nhớ gắn **-misesta** (*pidän kokkaamisesta*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền dạng đúng: 'En pidä ____ (kylmä talvi), mutta nautin ____ (lämmin sauna).'", "kylmästä talvesta / lämpimästä saunasta", "Cả hai đều dùng Elatiivi (-sta/-stä); lämmin → lämpimästä."),
            GrammarSelfCheckItem("2. Sửa lỗi sai: 'Hän pitää matkustaa ulkomaille.'", "Hän pitää ulkomaille matkustamisesta. (hoặc: Hän tykkää matkustaa ulkomaille.)", "pitää ('thích') đòi danh từ -misesta, không đi với A-infinitiivi."),
            GrammarSelfCheckItem("3. Chia quá khứ khẳng định & phủ định ngôi 'minä' cho 'tykätä' và 'pitää'.", "tykkäsin / en tykännyt — pidin / en pitänyt", "tykätä (k→kk ở khẳng định, giữ k yếu ở tykännyt); pitää (t→d ở pidin, giữ t ở pitänyt).")
        )
    ),

    "rektio_etsia_odottaa_auttaa" to GrammarFormulaDetail(
        formulaId = "rektio_etsia_odottaa_auttaa",
        meaningAndUsageVi = """
            **Rektio Partitiivi (*auttaa, odottaa, etsiä, pelätä, rakastaa, katsoa, kuunnella, opiskella, ajatella, kiittää, häiritä*):** Nhóm **động từ Partitiivi (Partitiiviverbit)** — dù câu khẳng định và tân ngữ là 1 vật/người duy nhất, tân ngữ vẫn **BẮT BUỘC chia Partitiivi (-a/-ä/-ta/-tä)** chứ không dùng đuôi *-n*!

            **Lý do bản chất:** Các động từ này diễn tả **quá trình đang tiếp diễn, cảm xúc, sự hướng tới** mà không làm biến đổi kết quả vật lý hoàn toàn lên đối tượng (bạn đợi xe buýt, tìm chìa khóa, giúp bạn, yêu ai đó, sợ nhện — đối tượng vẫn còn nguyên vẹn!).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia đúng 4 động từ trụ cột (chú ý 'pelätä' K-P-T ngược ∅ → k!)",
                detailVi = "• **auttaa (VT1, tt → t):** *autan, autat, auttaa, autamme, autatte, auttavat* (QK: *autoin, auttoi* [đầu a → -oi-!]; PĐ: *en auta / en auttanut*).\n• **odottaa (VT1, tt → t):** *odotan, odotat, odottaa...* (QK: *odotin, odotti* [3 âm tiết → rụng a!]; PĐ: *en odota / en odottanut*).\n• **etsiä (VT1, không K-P-T):** *etsin, etsit, etsii...* (QK: *etsin, etsi*; PĐ: *en etsi / en etsinyt*).\n• **pelätä (VT4, K-P-T ngược ∅ → k!):** *pelkään, pelkäät, pelkää, pelkäämme, pelkäätte, pelkäävät* (QK: *pelkäsin*; PĐ: *en pelkää / en pelännyt*!)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia tân ngữ ở Partitiivi số ít hoặc số nhiều (đại từ: minua, sinua, häntä, meitä, teitä, heitä)",
                detailVi = "• *Autan **sinua**.* (Tôi giúp bạn.)\n• *Odotan **bussia** / **ystävääni**.* (Tôi đợi xe buýt / bạn tôi.)\n• *Etsin **uutta asuntoa** / **avaimia**.* (Tôi đang tìm căn hộ mới / chìa khóa.)\n• *Pelkään **pimeää** / **hämähäkkejä**.* (Tôi sợ bóng tối / nhện.)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 12 động từ Partitiivi thông dụng nhất + Ví dụ chuẩn",
                headers = listOf("Động từ", "Nghĩa", "Ví dụ (+ Partitiivi)"),
                rows = listOf(
                    listOf("auttaa (autan / autoin)", "giúp đỡ", "Autan äitiä / sinua."),
                    listOf("odottaa (odotan / odotin)", "chờ đợi", "Odotan junaa / vastausta."),
                    listOf("etsiä (etsin / etsin)", "tìm kiếm", "Etsin työpaikkaa / avaimia."),
                    listOf("pelätä (pelkään / pelkäsin)", "sợ hãi", "Pelkään koiria / hammaslääkäriä."),
                    listOf("rakastaa / vihata", "yêu / ghét", "Rakastan sinua. / Vihaan kylmää."),
                    listOf("katsoa / kuunnella", "xem / nghe", "Katson elokuvaa. / Kuuntelen musiikkia."),
                    listOf("opiskella / harjoitella", "học / luyện tập", "Opiskelen suomea / kielioppia."),
                    listOf("ajatella / muistella", "nghĩ về / hồi tưởng", "Ajattelen sinua joka päivä."),
                    listOf("kiittää / onnitella", "cảm ơn / chúc mừng", "Kiitän sinua! / Onnittelen sinua!"),
                    listOf("häiritä (VT5)", "làm phiền", "Anteeksi, häiritsenkö sinua?")
                ),
                footnoteVi = "Cẩn thận: 'löytää' (tìm THẤY — đã có kết quả!) KHÔNG phải động từ Partitiivi (Löysin avaimen [-n]!), khác với 'etsiä' (đang tìm kiếm: Etsin avainta!)."
            )
        ),
        exceptionsVi = listOf(
            "**pelätä** là động từ VT4 có K-P-T ngược ẩn chữ **k** (giống *maata → makaan*, *koota → kokoan*): *pelätä → **pelkään, pelkäät, pelkää, pelkäsin***, nhưng NUT-partisiippi & mệnh lệnh số nhiều vẫn bỏ *k* theo nguyên mẫu: *en **pelännyt***, *älkää **pelätkö***!",
            "**kiittää** và **onnitella**: người được cảm ơn/chúc mừng ở **Partitiivi**, còn lý do ở **Elatiivi (-sta/-stä)**: *Kiitän **sinua** **avusta*** (Cảm ơn bạn vì sự giúp đỡ); *Onnittelen **sinua** **uudesta työstä*** (Chúc mừng bạn về công việc mới)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Autan sinua** mielelläni ja **odotan sinua** asemalla.", "Tôi rất sẵn lòng giúp bạn và sẽ đợi bạn ở nhà ga.", "auttaa, odottaa + Partitiivi 'sinua'."),
            GrammarRichExample("Dễ", "**Etsin uutta työpaikkaa** ja **opiskelen suomen kieltä**.", "Tôi đang tìm việc mới và học tiếng Phần Lan.", "etsiä, opiskella + Partitiivi."),
            GrammarRichExample("Trung bình", "Pieni koira **pelkää ukkosta**, ja kissa **katsoo lintuja** ikkunasta.", "Chú chó nhỏ sợ sấm sét, và con mèo đang ngắm chim qua cửa sổ.", "pelätä → pelkää (∅→k!) + Partitiivi 'ukkosta'."),
            GrammarRichExample("Trung bình", "**Ajattelen sinua** usein ja **kuuntelen** lempibändini **musiikkia**.", "Tôi thường nghĩ về bạn và nghe nhạc của ban nhạc yêu thích.", "ajatella, kuunnella + Partitiivi."),
            GrammarRichExample("Khó", "Anteeksi, jos **häiritsen teitä**, mutta **etsin tärkeää asiakirjaa**, jota en löytänyt pöydältä.", "Xin lỗi nếu tôi làm phiền các anh chị, nhưng tôi đang tìm một tài liệu quan trọng mà tôi không thấy trên bàn.", "häiritä (VT5) + teitä; etsiä + tärkeää asiakirjaa."),
            GrammarRichExample("Khó", "**Onnittelemme sinua** lämpimästi valmistumisesta ja **kiitämme koko tiimiä** hyvästä yhteistyöstä!", "Chúng tôi nhiệt liệt chúc mừng bạn nhân dịp tốt nghiệp và cảm ơn cả đội vì sự hợp tác tuyệt vời!", "onnittella/kiittää + [người Partitiivi] + [lý do Elatiivi].")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Odotan bussin / Etsin uuden asunnon / Autan äidin.", "Odotan bussia / Etsin uutta asuntoa / Autan äitiä.", "odottaa, etsiä, auttaa là động từ Partitiivi — KHÔNG dùng tân ngữ đuôi -n!"),
            GrammarMistakeItem("Minä pelään pimeää.", "Minä pelkään pimeää.", "pelätä là VT4 K-P-T ngược (∅ → k): pelkään, pelkäät, pelkää, pelkäsin!"),
            GrammarMistakeItem("Eilen autin ystävääni.", "Eilen autoin ystävääni.", "auttaa là VT1 2 âm tiết có nguyên âm đầu a → quá khứ đổi -a → -oi- (autoin, auttoi)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "etsiä (tìm kiếm — Partitiivi) vs. löytää (tìm thấy — Totaaliobjekti)",
                differenceVi = "*Etsin **avainta*** = Tôi đang tìm chìa khóa (quá trình, chưa có kết quả → Partitiivi). *Löysin **avaimen*** = Tôi đã tìm thấy chìa khóa (kết quả trọn vẹn → -n)!",
                exampleFi = "**Etsin** asuntoa kaksi kuukautta ja vihdoin **löysin** hyvän asunnon.",
                exampleVi = "Đối chiếu quá trình (Part.) vs. kết quả (Totaali) rõ ràng nhất!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, nhóm động từ này giữ nguyên Rektio Partitiivi 100%, chỉ rút gọn âm nhẹ: **odottaa → oottaa** (*Mä ootan sua*), **katsoa → kattoo** (*Mä katon leffaa*), **pelkään** giữ nguyên *k* (*Mä pelkään pimeetä*).",
        registerPairs = listOf(
            "Odotan sinua pysäkillä." to "Mä ootan sua pysäkil.",
            "Katson illalla televisiota." to "Mä katon illal telkkarii.",
            "Autan sinua huomenna." to "Mä autan sua huomenna."
        ),
        memoryTipDetailedVi = "**Mẹo 'Tứ trụ Partitiivi':** **Auttaa** (giúp) – **Odottaa** (đợi) – **Etsiä** (tìm) – **Pelätä** (sợ — nhớ chữ *k*: **pelkään**!) + **Rakastaa / Katsoa / Kuunnella / Opiskella / Kiittää** luôn bắt tân ngữ chia **Partitiivi** (*sinua, bussia, asuntoa, suomea*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Hän ____ (pelätä — hiện tại) ____ (iso koira).'", "pelkää / isoa koiraa", "pelätä → pelkää (∅→k); đối tượng ở Partitiivi 'isoa koiraa'."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Eilen ____ (auttaa — minä) ____ (vanha naapuri) ja ____ (odottaa) ____ (bussi).'", "autoin / vanhaa naapuria / odotin / bussia", "auttaa → autoin; odottaa → odotin; cả hai tân ngữ ở Partitiivi."),
            GrammarSelfCheckItem("3. Phân biệt và điền dạng đúng của 'avain': 'Etsin ____ koko aamun, ja lopulta löysin ____ sohvan alta.'", "avainta / avaimen", "etsiä đòi Partitiivi (avainta); löytää khẳng định hoàn tất đòi Totaali (-n: avaimen).")
        )
    ),

    "rektio_tutustua_osallistua" to GrammarFormulaDetail(
        formulaId = "rektio_tutustua_osallistua",
        meaningAndUsageVi = """
            **Rektio Illatiivi (*-Vn / -hVn / -seen* — *tutustua, osallistua, ihastua, rakastua, luottaa, keskittyä, tottua, kyllästyä, pettyä*):** Nhóm động từ diễn tả **sự tiếp xúc, tham gia, gắn bó, tin tưởng hoặc hướng tâm trí VÀO** một người, hoạt động hay lĩnh vực nào đó.

            **Tư duy giúp nhớ dễ:** Hãy hình dung bạn đang **"bước vào / hòa vào / hướng thẳng vào"** đối tượng đó → tiếng Phần Lan dùng **Illatiivi (Mihin?)**!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Ghi nhớ 10 động từ Illatiivi quan trọng nhất (hầu hết là VT1 đuôi -ua/-yä!)",
                detailVi = "• **tutustua** (làm quen, tìm hiểu) · **osallistua** (tham gia)\n• **ihastua** (phải lòng, mê mẩn) · **rakastua** (yêu, đem lòng yêu)\n• **tottua** (quen dần với — tt→t: *totun*) · **kyllästyä** (chán ngấy)\n• **pettyä** (thất vọng — tt→t: *petyn*) · **keskittyä** (tập trung — tt→t: *keskityn*)\n• **luottaa** (tin tưởng — tt→t: *luotan*) · **uskoa** (tin vào)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia danh từ / đại từ theo sau sang Illatiivi (NHỚ: Illatiivi luôn THÂN MẠNH!)",
                detailVi = "• *suomalainen kulttuuri → **suomalaiseen kulttuuriin***\n• *uusi kurssi → **uuteen kurssiin***\n• *kaunis kaupunki → **kauniiseen kaupunkiin*** (giữ nk mạnh!)\n• *hän → **häneen***; *sinä → **sinuun***; *se → **siihen***; *ne → **niihin***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Nếu theo sau là hành động (động từ): dùng -maan/-mään hoặc -miseen!",
                detailVi = "• *Olen tottunut **heräämään** aikaisin* (hoặc *aikaisin **heräämiseen***).\n• *Keskityn **opiskelemiseen** / **opiskeluun***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 10 động từ Rektio Illatiivi + Ví dụ thực tế",
                headers = listOf("Động từ", "Nghĩa", "Ví dụ (+ Illatiivi)"),
                rows = listOf(
                    listOf("tutustua", "làm quen, tìm hiểu", "Tutustuin uusiin naapureihin."),
                    listOf("osallistua", "tham gia", "Osallistun kokoukseen / kurssiin."),
                    listOf("ihastua", "mê mẩn, thích mê", "Ihastuin heti tähän asuntoon."),
                    listOf("rakastua", "phải lòng, yêu", "Hän rakastui luokkakaveriinsa."),
                    listOf("tottua (totun)", "quen với", "Olen tottunut kylmään säähän."),
                    listOf("kyllästyä", "chán ngấy", "Kyllästyin jatkuvaan sateeseen."),
                    listOf("keskittyä (keskityn)", "tập trung vào", "Keskityn nyt työhön / kokeeseen."),
                    listOf("luottaa (luotan)", "tin tưởng vào", "Luotan sinuun ja ystäviini."),
                    listOf("uskoa (uskon)", "tin vào (giá trị/khả năng)", "Uskon itseeni ja tulevaisuuteen."),
                    listOf("pettyä (petyn)", "thất vọng về", "Petyin hieman palveluun.")
                ),
                footnoteVi = "Hầu hết động từ đuôi -stua / -ttua / -ttyä (tự biến đổi trạng thái) đều đi với Illatiivi!"
            )
        ),
        exceptionsVi = listOf(
            "**uskoa** có 2 Rektio khác nghĩa rõ rệt: *Uskon **sinua*** (Partitiivi = Tôi tin lời bạn nói là thật) ≠ *Uskon **sinuun*** (Illatiivi = Tôi tin tưởng vào con người/khả năng của bạn)!",
            "Chú ý K-P-T của **tottua → totun**, **keskittyä → keskityn**, **pettyä → petyn**, **luottaa → luotan** (quá khứ: *totuin, keskityin, petyin, luotin* — chú ý *luottaa* âm tiết đầu là *u* nên quá khứ rụng *a*: *luotin*!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tutustuin** kurssilla moneen **uuteen ystävään**.", "Ở khóa học tôi đã làm quen với nhiều người bạn mới.", "tutustua + Illatiivi (uuteen ystävään)."),
            GrammarRichExample("Dễ", "**Osallistutko** huomenna **kokoukseen** ja **juhliin**?", "Ngày mai bạn có tham gia cuộc họp và bữa tiệc không?", "kokous → kokoukseen; juhlat → juhliin."),
            GrammarRichExample("Trung bình", "**Ihastuin** heti **tähän kauniiseen kaupunkiin** ja **sen puistoihin**.", "Tôi lập tức mê mẩn thành phố xinh đẹp này và các công viên của nó.", "kaunis → kauniiseen; kaupunki → kaupunkiin (nk mạnh!)."),
            GrammarRichExample("Trung bình", "Aluksi talvi oli vaikea, mutta nyt olen **tottunut** **pimeyteen** ja **pakkaseen**.", "Ban đầu mùa đông thật khó khăn, nhưng giờ tôi đã quen với bóng tối và cái lạnh âm độ.", "tottua + Illatiivi: pimeys → pimeyteen; pakkanen → pakkaseen."),
            GrammarRichExample("Khó", "**Luotan häneen** täysin, mutta **petyin** hieman **siihen**, ettei kukaan **keskittynyt** **pääasiaan**.", "Tôi hoàn toàn tin tưởng anh ấy, nhưng tôi hơi thất vọng vì không ai tập trung vào vấn đề chính.", "hän → häneen; se → siihen; pääasia → pääasiaan."),
            GrammarRichExample("Khó", "Hän **kyllästyi** **vanhaan työhönsä**, **uskalsi** vaihtaa alaa ja **rakastui** **uuteen ammattiinsa**.", "Cô ấy đã chán ngấy công việc cũ, dám đổi ngành và đem lòng yêu nghề mới của mình.", "työ → työhönsä (-hVn + sở hữu); ammatti → ammattiinsa (tt mạnh!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Osallistun kurssissa / Tutustun sinun kanssasi.", "Osallistun kurssiin / Tutustun sinuun.", "osallistua và tutustua luôn đòi Illatiivi — không dùng -ssa hay 'kanssa'!"),
            GrammarMistakeItem("Luotan sinua / Keskityn työssä.", "Luotan sinuun / Keskityn työhön.", "luottaa và keskittyä đòi Illatiivi (sinuun, työhön)!"),
            GrammarMistakeItem("Olen tottunut kylmässä säässä.", "Olen tottunut kylmään säähän.", "tottua (và tính từ tottunut) đòi Illatiivi (kylmään säähän)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "tutustua + Illatiivi (làm quen) vs. tuntea + Part./Acc. (đã quen biết)",
                differenceVi = "*Tutustun **häneen*** = Tôi bắt đầu làm quen với anh ấy (quá trình tiếp cận → Illatiivi). *Tunnen **hänet*** = Tôi đã quen biết anh ấy rồi (trạng thái → Accusative/Partitiivi).",
                exampleFi = "**Tutustuin häneen** viime vuonna, ja nyt **tunnen hänet** hyvin.",
                exampleVi = "Rất hay đi cặp với nhau khi kể về bạn bè!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, các động từ này giữ nguyên Rektio Illatiivi hoàn toàn giống **kirjakieli**: *Mä tutustuin siihen*, *Oon tottunu tähän*, *Kyllästyin siihen*, *Mä luotan suhun* (chú ý khẩu ngữ *sinuun → suhun*, *minuun → muhun*!).",
        registerPairs = listOf(
            "Luotan sinuun täysin." to "Mä luotan suhun täysin.",
            "Tutustuin häneen kurssilla." to "Mä tutustuin siihen kurssil.",
            "Olen jo tottunut tähän säähän." to "Mä oon jo tottunu tähän säähän."
        ),
        memoryTipDetailedVi = "**Mẹo 'Đuôi -STUA / -TTUA / -TTYÄ → 90% kéo Illatiivi!':** Nhìn thấy **tutustua, osallistua, ihastua, rakastua, tottua, kyllästyä, pettyä, keskittyä** → lập tức chia danh từ sau ở **Illatiivi (-Vn / -hVn / -seen)** và nhớ giữ **THÂN MẠNH**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Haluan tutustua ____ (uusi naapuri) ja osallistua ____ (tämä tapahtuma).'", "uuteen naapuriin / tähän tapahtumaan", "Cả hai động từ đòi Illatiivi số ít."),
            GrammarSelfCheckItem("2. Phân biệt: 'Uskon sinua' vs. 'Uskon sinuun'.", "Uskon sinua = Tôi tin lời bạn nói; Uskon sinuun = Tôi tin tưởng vào bản thân/khả năng của bạn.", "Partitiivi cho lời nói/thông tin; Illatiivi cho niềm tin vào con người/giá trị."),
            GrammarSelfCheckItem("3. Điền đúng dạng: 'Petyin ____ (huono sää) ja kyllästyin ____ (pitkä odotus).'", "huonoon säähän / pitkään odotukseen", "sää → säähän (-hVn); odotus → odotukseen (thân mạnh -ukse- + -en).")
        )
    ),

    "rektio_unohtaa_jaada_jattaa" to GrammarFormulaDetail(
        formulaId = "rektio_unohtaa_jaada_jattaa",
        meaningAndUsageVi = """
            **Rektio hướng động *Mihin?* (*jäädä, jättää, unohtaa, eksyä, rakentaa, kadota, saapua, mahtua*):** Đây là một trong những cú "sốc tư duy" thú vị nhất với người học tiếng Phần Lan! Trong tiếng Việt và tiếng Anh, ta nói *"ở lại **ở** nhà"*, *"để chìa khóa **ở** trên bàn"*, *"quên điện thoại **ở** trên xe buýt"* (tĩnh — *Missä?*), nhưng tiếng Phần Lan nhìn nhận **đích đến cuối cùng của vật/người** nên BẮT BUỘC dùng **hướng ĐỘNG *Mihin?* (Illatiivi *-Vn/-seen* hoặc Allatiivi *-lle*)**!

            **Nhóm động từ Mihin? cốt lõi:**
            • **jäädä** (ở lại): *Jään **kotiin*** (ở lại nhà), *Jään **Suomeen*** (ở lại Phần Lan), *Jään **Tampereelle*** (ở lại Tampere).
            • **jättää** (để lại): *Jätin laukun **lattialle*** (để túi trên sàn), *Jätin auton **pihalle*** (để xe ngoài sân).
            • **unohtaa** (quên bỏ lại ở đâu): *Unohdin puhelimen **bussiin*** (quên điện thoại trên xe buýt), *Unohdin avaimet **kotiin*** (quên chìa khóa ở nhà).
            • **eksyä** (lạc đường ở đâu): *Eksyin **metsään*** (bị lạc trong rừng).
            • **rakentaa / perustaa** (xây dựng / thành lập ở đâu): *Uusi koulu rakennettiin **keskustaan*** (xây ở trung tâm).
            • **saapua** (đến nơi), **mahtua** (vừa vặn trong), **hukkua / kadota** (thất lạc ở).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn đúng hướng Mihin (Illatiivi -Vn/-seen hay Allatiivi -lle) theo từng địa điểm",
                detailVi = "• **Địa điểm nhóm TRONG (-ssa) → chuyển sang Illatiivi (-Vn/-hVn/-seen):**\n  - *koti → **kotiin***, *bussi → **bussiin***, *kauppa → **kauppaan***, *huone → **huoneeseen***, *metsä → **metsään***, *Suomi → **Suomeen***, *Helsinki → **Helsinkiin***.\n• **Địa điểm nhóm NGOÀI (-lla) → chuyển sang Allatiivi (-lle):**\n  - *pöytä → **pöydälle***, *lattia → **lattialle***, *piha → **pihalle***, *asema → **asemalle***, *Tampere → **Tampereelle***, *Vantaa → **Vantaalle***.\n• **Trạng từ vị trí cũng đổi sang hướng Mihin:** *täällä → **tänne***, *siellä → **sinne***, *ulkona → **ulos***, *sisällä → **sisään*** (*Jään **tänne*** = Tôi ở lại đây!)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Nhớ chia K-P-T chuẩn của 3 động từ chính",
                detailVi = "• **jäädä (VT2):** *jään, jäät, jää, jäämme, jäätte, jäävät* (QK: *jäin*; PĐ: *en jää / en jäänyt*).\n• **jättää (VT1, tt → t):** *jätän, jätät, jättää...* (QK: *jätin*; PĐ: *en jätä / en jättänyt*).\n• **unohtaa (VT1, ht → hd):** *unohdan, unohdat, unohtaa...* (QK: *unohdin*; PĐ: *en unohda / en unohtanut*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu Tư duy tiếng Việt (ở đâu) vs. Chuẩn Phần Lan (Mihin?)",
                headers = listOf("Động từ", "Nghĩa tiếng Việt", "SAI (dùng Missä ❌)", "ĐÚNG (dùng Mihin ✅)"),
                rows = listOf(
                    listOf("jäädä", "ở lại nhà / đây", "Jään kotona / täällä", "Jään kotiin / tänne"),
                    listOf("jättää", "để lại trên bàn", "Jätin pöydällä", "Jätin pöydälle"),
                    listOf("unohtaa", "quên trên xe buýt", "Unohdin bussissa", "Unohdin bussiin"),
                    listOf("eksyä", "bị lạc trong rừng", "Eksyin metsässä", "Eksyin metsään"),
                    listOf("rakentaa", "xây ở trung tâm", "Rakensivat keskustassa", "Rakensivat keskustaan"),
                    listOf("saapua", "đến nhà ga", "Saavuin asemalla", "Saavuin asemalle"),
                    listOf("mahtua", "đựng vừa trong túi", "Mahtuu laukussa", "Mahtuu laukkuun")
                ),
                footnoteVi = "Cẩn thận: 'unohtaa' khi nói 'quên 1 sự việc/đồ vật' không kèm nơi chốn chỉ có tân ngữ bình thường (Unohdin nimesi); khi CÓ nơi chốn bị bỏ quên mới dùng Mihin (Unohdin puhelimen kotiin)!"
            )
        ),
        exceptionsVi = listOf(
            "Một số động từ khác cũng theo tư duy Mihin? này: **nukahtaa** (ngủ thiếp đi ở đâu: *Nukahdin **sohvalle*** — ngủ gục trên sofa!), **pysähtyä** (dừng lại ở: *Bussi pysähtyi **pysäkille***), **istua** (khi mang nghĩa 'ngồi xuống chỗ nào': *Istu **tuolille*** / *Istu **tähän*** vs. đang ngồi yên: *Istun **tuolilla***!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tänään sataa, joten **jään kotiin** lukemaan.", "Hôm nay trời mưa nên tôi ở lại nhà đọc sách.", "jäädä + Mihin (kotiin, KHÔNG dùng kotona!)."),
            GrammarRichExample("Dễ", "Voi ei, **unohdin** avaimeni **pöydälle**!", "Ôi không, tôi quên mất chìa khóa trên bàn rồi!", "unohtaa + Allatiivi (pöydälle)."),
            GrammarRichExample("Trung bình", "**Jätin** takkini **naulakkoon** ja polkupyörän **pihalle**.", "Tôi đã để áo khoác lên móc treo và xe đạp ngoài sân.", "jättää + Illatiivi (naulakkoon) / Allatiivi (pihalle)."),
            GrammarRichExample("Trung bình", "Turisti **eksyi** vanhaan **metsään**, ja hänen puhelimensa **katosi** **lumeen**.", "Du khách bị lạc trong khu rừng cổ và điện thoại của anh ấy biến mất trong tuyết.", "eksyä / kadota + Illatiivi."),
            GrammarRichExample("Khó", "Juna **saapui** **Tampereelle** ajoissa, mutta kaikki matkalaukut eivät **mahtuneet** **hyllylle**.", "Tàu đã tới Tampere đúng giờ, nhưng không phải mọi vali đều nhét vừa lên giá để đồ.", "saapua + Tampereelle; mahtua + hyllylle."),
            GrammarRichExample("Khó", "Olin niin väsynyt, että **nukahdin** **sohvalle** ja **jäin** **sinne** koko yöksi.", "Tôi mệt đến mức ngủ thiếp đi trên ghế sofa và ở lại đó suốt cả đêm.", "nukahtaa + sohvalle; jäädä + sinne (không dùng siellä!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Jään kotona tänään / Jään täällä.", "Jään kotiin tänään / Jään tänne.", "jäädä BẮT BUỘC dùng hướng Mihin (kotiin, tänne, Suomeen, Tampereelle)!"),
            GrammarMistakeItem("Unohdin puhelimen bussissa / Jätin avaimet pöydällä.", "Unohdin puhelimen bussiin / Jätin avaimet pöydälle.", "unohtaa và jättää luôn dùng hướng Mihin (bussiin, pöydälle, kotiin)!"),
            GrammarMistakeItem("Nukahdin sängyssä / Bussi pysähtyi pysäkillä.", "Nukahdin sänkyyn / Bussi pysähtyi pysäkille.", "nukahtaa (chìm vào giấc ngủ) và pysähtyä (dừng lại tại) đều đòi Mihin!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Olen kotona (Missä) vs. Jään kotiin (Mihin)",
                differenceVi = "*Olen kotona* = Tôi đang ở nhà (tĩnh). *Jään kotiin* = Tôi quyết định ở lại nhà không đi đâu nữa (hướng Mihin).",
                exampleFi = "Olen nyt **täällä**, ja **jään tänne** iltaan asti.",
                exampleVi = "Phân biệt tĩnh (täällä) và hướng đích (tänne) ngay trong 1 câu!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, quy tắc Mihin cho *jäädä, jättää, unohtaa, nukahtaa* vẫn được người bản xứ dùng chính xác 100% (*Mä jään kotiin, Unohdin kännykän bussiin, Jätin sen pöydälle, Nukahdin sohvalle*)!",
        registerPairs = listOf(
            "Unohdin puhelimeni kotiin." to "Mä unohdin mun kännykän kotiin.",
            "Jäämme tänne vielä tunniksi." to "Me jäädään tänne viel tunniks.",
            "Jätin auton pihalle." to "Mä jätin auton pihalle."
        ),
        memoryTipDetailedVi = "**Mẹo 'Vật rơi/ở lại ĐẾN ĐÂU thì dùng MIHIN':** Hãy tưởng tượng hành động *bỏ lại, quên lại, ngủ gục xuống, xây dựng lên, lạc vào* đều đặt kết quả **VÀO / LÊN** vị trí đó → **jäädä · jättää · unohtaa · eksyä · rakentaa · nukahtaa + MIHIN (-Vn / -lle)**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Jään tänään ____ (koti) ja jätän auton ____ (piha).'", "kotiin / pihalle", "koti → kotiin (Ill.); piha → pihalle (All.)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Hän unohti sateenvarjon ____ (juna) ja eksyi ____ (suuri kaupunki).'", "junaan / suureen kaupunkiin", "unohtaa & eksyä đòi Mihin (Illatiivi thân mạnh: kaupunkiin!)."),
            GrammarSelfCheckItem("3. Chọn đúng: 'Bussi pysähtyi ____ (pysäkillä / pysäkille) ja matkustajat jäivät ____ (siellä / sinne).'", "pysäkille / sinne", "Cả pysähtyä lẫn jäädä đều đòi Mihin!")
        )
    ),

    "rektio_loytaa_ostaa_hakea" to GrammarFormulaDetail(
        formulaId = "rektio_loytaa_ostaa_hakea",
        meaningAndUsageVi = """
            **Rektio hướng đi ra *Mistä?* (*ostaa, löytää, hakea, lukea, kuulla, nähdä, vuokrata, lainata*):** Đây là cú "đảo tư duy" thứ hai song hành với nhóm Mihin (#69)! Khi tiếng Việt nói *"mua **ở** siêu thị"*, *"tìm thấy **trên** mạng"*, *"đọc **trong** báo"*, *"đón con **ở** nhà trẻ"*, tiếng Phần Lan nhìn nhận vật/thông tin **ĐI RA TỪ NƠI ĐÓ đến với bạn**, nên BẮT BUỘC dùng **hướng *Mistä?* (Elatiivi *-sta/-stä* hoặc Ablatiivi *-lta/-ltä*)**!

            **Nhóm động từ Mistä? cực kỳ thiết yếu:**
            • **ostaa** (mua từ): *Ostin leipää **kaupasta***, *Ostin marjoja **torilta***, *Ostin auton **ystävältä***.
            • **löytää** (tìm thấy từ): *Löysin avaimet **taskusta***, *Löysin ohjeen **netistä***.
            • **hakea** (đi lấy/đón từ): *Haen paketin **postista***, *Haen lapsen **päiväkodista***.
            • **lukea / kuulla / nähdä / katsoa** (nguồn thông tin / góc nhìn): *Luin uutisen **lehdestä***, *Kuulin siitä **radiosta***, *Katsoin ulos **ikkunasta***, *Näin sen **televisiosta***.
            • **lainata / vuokrata / ottaa** (mượn/thuê/lấy từ): *Lainasin kirjan **kirjastosta***, *Vuokrasin asunnon **keskustasta***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn đúng -sta/-stä (Elatiivi) hay -lta/-ltä (Ablatiivi) cho nguồn gốc",
                detailVi = "• **Không gian kín / tòa nhà / báo đài / mạng / thành phố nhóm trong → Elatiivi (-sta/-stä):**\n  - *kaupasta, postista, kirjastosta, päiväkodista, netistä, lehdestä, radiosta, televisiosta, taskusta, Helsingistä*.\n• **Nơi công cộng mở / bề mặt / CON NGƯỜI / thành phố nhóm ngoài → Ablatiivi (-lta/-ltä):**\n  - *torilta* (từ chợ ngoài trời), *pöydältä* (từ trên bàn), *asemalta* (từ nhà ga), *ystävältä* (từ bạn), *Tampereelta*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia K-P-T chính xác cho 'hakea' và 'löytää'",
                detailVi = "• **hakea (VT1, k → ∅):** *haen, haet, hakee, haemme, haette, hakevat* (QK: *hain, haki*; PĐ: *en hae / en hakenut*).\n• **löytää (VT1, t → d ở hiện tại; -si- ở quá khứ!):** *löydän, löydät, löytää...* (QK: *löysin, löysi*; PĐ: *en löydä / en löytänyt*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu Tư duy tiếng Việt (ở đâu) vs. Chuẩn Phần Lan (Mistä?)",
                headers = listOf("Động từ", "Nghĩa tiếng Việt", "SAI (dùng Missä ❌)", "ĐÚNG (dùng Mistä ✅)"),
                rows = listOf(
                    listOf("ostaa", "mua ở siêu thị / chợ", "Ostin kaupassa / torilla", "Ostin kaupasta / torilta"),
                    listOf("löytää", "tìm thấy trên mạng", "Löysin netissä", "Löysin netistä"),
                    listOf("hakea", "lấy hàng ở bưu điện", "Haen postissa", "Haen postista"),
                    listOf("lukea", "đọc trong báo", "Luin lehdessä", "Luin lehdestä"),
                    listOf("kuulla", "nghe trên radio", "Kuulin radiossa", "Kuulin radiosta"),
                    listOf("lainata", "mượn ở thư viện", "Lainasin kirjastossa", "Lainasin kirjastosta"),
                    listOf("katsoa", "nhìn qua cửa sổ", "Katsoin ikkunassa", "Katsoin ikkunasta")
                ),
                footnoteVi = "Cẩn thận 2 nghĩa của 'hakea': 'Haen paketin postista' (đi LẤY gói hàng TỪ bưu điện → Mistä) ≠ 'Haen uuteen työpaikkaan / yliopistoon' (ỨNG TUYỂN VÀO công việc/đại học → Mihin)!"
            )
        ),
        exceptionsVi = listOf(
            "**lukea / katsoa** vẫn dùng **Missä (-ssa)** khi chỉ **nơi BẠN đang ngồi** chứ không phải nguồn chữ/hình ảnh! So sánh cực rõ: *Luin uutisen **lehdestä** (nguồn) **kirjastossa** (nơi tôi ngồi)* = Tôi đã đọc tin tức **từ tờ báo** **ở trong thư viện**!",
            "**etsiä** (đang tìm) dùng được **Mistä (-sta/-lta)** cho nơi bạn lục lọi (*Etsin avainta **taskusta / laukusta*** = lục tìm trong túi)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Ostin** tuoretta leipää **kaupasta** ja mansikoita **torilta**.", "Tôi đã mua bánh mì tươi ở siêu thị và dâu tây ngoài chợ.", "kauppa → kaupasta; tori → torilta."),
            GrammarRichExample("Dễ", "**Haen** paketin **postista** ja sitten **haen** lapsen **päiväkodista**.", "Tôi đi lấy bưu kiện ở bưu điện rồi đón con ở nhà trẻ.", "hakea (k→∅: haen) + Elatiivi."),
            GrammarRichExample("Trung bình", "**Löysin** hyvän reseptin **netistä** ja **lainasin** keittokirjan **kirjastosta**.", "Tôi tìm thấy công thức nấu ăn ngon trên mạng và mượn sách dạy nấu ăn ở thư viện.", "löytää (löysin) + netistä; lainata + kirjastosta."),
            GrammarRichExample("Trung bình", "**Luin** mielenkiintoisen artikkelin **lehdestä** ja **kuulin** saman uutisen **radiosta**.", "Tôi đã đọc một bài báo thú vị trên báo và nghe tin y hệt trên đài.", "Nguồn thông tin luôn dùng Mistä: lehdestä, radiosta."),
            GrammarRichExample("Khó", "**Vuokrasimme** pienen asunnon **keskustasta** ja **ostimme** vanhan pöydän **ystävältämme**.", "Chúng tôi đã thuê một căn hộ nhỏ ở trung tâm và mua chiếc bàn cũ từ bạn của chúng tôi.", "keskustasta (-sta); ystävältämme (từ người → -lta + sở hữu)."),
            GrammarRichExample("Khó", "**Katsoin** ulos **ikkunasta** ja **huomasin**, että naapuri **haki** postin **postilaatikosta**.", "Tôi nhìn ra ngoài cửa sổ và nhận ra hàng xóm đang lấy thư từ hòm thư.", "katsoa + ikkunasta; hakea + postilaatikosta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Ostin kengät kaupassa / Löysin tiedon netissä.", "Ostin kengät kaupasta / Löysin tiedon netistä.", "Mua, tìm thấy, lấy, mượn, đọc nguồn tin luôn đi theo chiều TỪ ĐÓ RA (Mistä: kaupasta, netistä)!"),
            GrammarMistakeItem("Haen lapsen päiväkodissa.", "Haen lapsen päiväkodista.", "Đón người / lấy đồ ra khỏi nơi đó luôn dùng Elatiivi (päiväkodista)."),
            GrammarMistakeItem("Luin kirjan kirjastosta (khi ý nói 'ngồi trong thư viện đọc').", "Luin kirjaa kirjastossa / Lainasin kirjan kirjastosta.", "Nơi bạn NGỒI đọc là kirjastossa (-ssa); nguồn lấy chữ (lehdestä) hoặc mượn mang về (kirjastosta) mới dùng -sta!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "hakea + Mistä (đi lấy/đón từ) vs. hakea + Mihin (nộp đơn xin vào)",
                differenceVi = "*Haen paketin **postista*** = lấy hàng từ bưu điện đi ra (Mistä). *Haen **yliopistoon / työpaikkaan*** = nộp đơn xin bước vào đại học/công việc (Mihin)!",
                exampleFi = "**Hain** yliopistoon keväällä, ja nyt **haen** opiskelijakortin toimistosta.",
                exampleVi = "Rất hay gặp trong bài đọc hiểu đời sống sinh viên ở Phần Lan!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, quy tắc Mistä của nhóm động từ này được người bản xứ tuân thủ tuyệt đối 100%, chỉ rút gọn âm cuối *-sta → -st, -lta → -lt*: *Ostin tän kaupast, Löysin sen netist, Haen paketin postist, Luin lehdest*.",
        registerPairs = listOf(
            "Ostin maitoa kaupasta." to "Mä ostin maitoo kaupast.",
            "Löysin tämän ohjeen netistä." to "Mä löysin tän ohjeen netist.",
            "Luin siitä uutisista." to "Mä luin siit uutisist."
        ),
        memoryTipDetailedVi = "**Mẹo 'Kéo về phía mình = MISTÄ (-sta/-lta)':** Mua đồ (*ostaa*), nhặt/tìm thấy (*löytää*), đón/lấy (*hakea*), mượn (*lainata*), đọc/nghe tin (*lukea/kuulla*) đều là bạn **KÉO đồ vật/thông tin TỪ nguồn đó về phía mình** → dùng **-sta/-stä** (tòa nhà/báo/mạng) hoặc **-lta/-ltä** (người/chợ/bàn)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Ostin takin ____ (tämä kauppa) ja löysin hyvän hinnan ____ (netti).'", "tästä kaupasta / netistä", "ostaa & löytää đòi Mistä (-sta/-stä); kauppa → kaupasta, netti → netistä."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Hän lainasi kirjan ____ (kirjasto) ja osti polkupyörän ____ (ystävä).'", "kirjastosta / ystävältä", "Từ tòa nhà dùng -sta (kirjastosta); từ người dùng -lta (ystävältä)."),
            GrammarSelfCheckItem("3. Phân biệt và điền dạng đúng của 'hakea': 'Aion hakea ____ (tämä kurssi) ja huomenna haen kirjat ____ (posti).'", "tälle kurssille / postista", "Đăng ký vào khóa học → Mihin (tälle kurssille); lấy đồ từ bưu điện → Mistä (postista).")
        )
    ),

    "rektio_kysya_pyytaa_vastata" to GrammarFormulaDetail(
        formulaId = "rektio_kysya_pyytaa_vastata",
        meaningAndUsageVi = """
            **Rektio giao tiếp (*kysyä, pyytää, vastata*):** Ba động từ giao tiếp thiết yếu nhất hàng ngày nhưng lại dùng **3 cách Rektio rất dễ lẫn nhau** nếu không phân biệt rõ **NGƯỜI** và **VẬT/CÂU HỎI**!

            **Sơ đồ chính xác:**
            • **kysyä** (hỏi): hỏi **TỪ AI (-lta/-ltä)** + **CÁI GÌ (Partitiivi / câu hỏi gián tiếp)** (*Kysyn **opettajalta** **tietä / neuvoa***).
            • **pyytää** (nhờ / xin):
              1. Xin **TỪ AI (-lta/-ltä)** + **VẬT GÌ (Partitiivi)**: *Pyydän **ystävältä** **apua***.
              2. Nhờ **AI (Partitiivi!)** + **LÀM GÌ (-maan/-mään)**: *Pyydän **ystävää** **auttamaan***.
            • **vastata** (trả lời):
              1. Trả lời **CÂU HỎI / TIN NHẮN / ĐIỆN THOẠI (Illatiivi -Vn/-seen)**: *Vastaan **kysymykseen / sähköpostiin / puhelimeen***.
              2. Trả lời **AI (Allatiivi -lle)**: *Vastaan **sinulle / opettajalle***.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Nhớ K-P-T & thì quá khứ của 3 động từ",
                detailVi = "• **kysyä (VT1):** *kysyn, kysyy*, QK: *kysyin*, PĐ: *en kysy / en kysynyt*.\n• **pyytää (VT1, t→d ở hiện tại; -si- ở quá khứ!):** *pyydän, pyytää*, QK: ***pyysin, pyysi***, PĐ: *en pyydä / en pyytänyt*.\n• **vastata (VT4):** *vastaan, vastaa*, QK: *vastasin*, PĐ: *en vastaa / en vastannut*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Soi rõ đối tượng là NGƯỜI hay VẬT/HÀNH ĐỘNG",
                detailVi = "• Hỏi ai? → **kysyä + -lta/-ltä** (*Kysyn **sinulta*** — KHÔNG dùng *sinulle* hay *sinua*!).\n• Nhờ ai làm gì? → **pyytää + Partitiivi + -maan/-mään** (*Pyydän **sinua tulemaan***).\n• Xin ai cái gì? → **pyytää + -lta/-ltä + Partitiivi** (*Pyydän **sinulta anteeksi / apua***).\n• Trả lời ai / cái gì? → **vastata + -lle (người) / -Vn (vật)** (*Vastaan **sinulle** **viestiin***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng sơ đồ Rektio của kysyä, pyytää, vastata",
                headers = listOf("Động từ", "Với NGƯỜI", "Với VẬT / HÀNH ĐỘNG", "Ví dụ chuẩn"),
                rows = listOf(
                    listOf("kysyä", "Ablatiivi (-lta/-ltä)", "Partitiivi / Elatiivi (về gì)", "Kysyn opettajalta asiaa / kokeesta."),
                    listOf("pyytää (xin vật)", "Ablatiivi (-lta/-ltä)", "Partitiivi (vật xin)", "Pyydän sinulta apua / anteeksi."),
                    listOf("pyytää (nhờ làm)", "Partitiivi (-a/-ta)", "MA-inf. (-maan/-mään)", "Pyydän sinua auttamaan."),
                    listOf("vastata", "Allatiivi (-lle)", "Illatiivi (-Vn/-seen)", "Vastaan sinulle / kysymykseen / puhelimeen.")
                ),
                footnoteVi = "Cụm cực hay dùng: 'Pyydän anteeksi!' (Tôi xin lỗi!) / 'Pyysin häneltä anteeksi' (Tôi đã xin lỗi anh ấy)."
            )
        ),
        exceptionsVi = listOf(
            "**kysyä + Elatiivi (-sta/-stä)** khi nói 'hỏi VỀ chủ đề gì': *Kysyin **häneltä** **uudesta työstä*** (Tôi hỏi anh ấy về công việc mới).",
            "**vastata + Elatiivi (-sta/-stä)** có một nghĩa hoàn toàn khác trong công việc: **'chịu trách nhiệm về...'**! (*Hän **vastaa** **projektista*** = Anh ấy phụ trách/chịu trách nhiệm về dự án!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Saanko **kysyä sinulta** yhden kysymyksen?", "Tôi có thể hỏi bạn một câu hỏi được không?", "kysyä + Ablatiivi 'sinulta'."),
            GrammarRichExample("Dễ", "**Vastaan puhelimeen** heti ja **vastaan sinulle** illalla.", "Tôi nghe điện thoại ngay và sẽ trả lời bạn vào buổi tối.", "puhelin → puhelimeen (Ill.); sinä → sinulle (All.)."),
            GrammarRichExample("Trung bình", "**Pyysin ystävältäni** apua muutossa, ja hän lupasi auttaa.", "Tôi đã xin bạn tôi giúp chuyển nhà, và anh ấy hứa sẽ giúp.", "pyytää + Ablatiivi (ystävältäni) + danh từ Part. (apua)."),
            GrammarRichExample("Trung bình", "**Pyysin ystävääni** **tulemaan** asemalle vastaan.", "Tôi đã nhờ bạn tôi ra nhà ga đón.", "pyytää + Partitiivi (ystävääni) + -maan (tulemaan)!"),
            GrammarRichExample("Khó", "Opiskelija **kysyi opettajalta** **kokeesta**, ja opettaja **vastasi kaikkiin kysymyksiin** selkeästi.", "Sinh viên hỏi giáo viên về kỳ thi, và giáo viên đã trả lời mọi câu hỏi một cách rõ ràng.", "kysyä -lta + -sta; vastata + Ill. pl. (kaikkiin kysymyksiin)."),
            GrammarRichExample("Khó", "Hän **pyysi minulta anteeksi** myöhästymistä ja kertoi **vastaavansa** itse **uudesta projektista**.", "Anh ấy đã xin lỗi tôi vì đến muộn và nói rằng chính anh ấy phụ trách dự án mới.", "pyytää -lta anteeksi; vastata -sta = chịu trách nhiệm về!")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Kysyn sinua / Kysyn sinulle.", "Kysyn sinulta.", "kysyä (hỏi ai) luôn mang tư duy 'lấy thông tin TỪ ai' nên bắt buộc dùng Ablatiivi (sinulta, opettajalta)!"),
            GrammarMistakeItem("Vastaan kysymystä / Vastaan sähköpostia.", "Vastaan kysymykseen / Vastaan sähköpostiin.", "vastata (trả lời câu hỏi/tin nhắn/điện thoại) BẮT BUỘC dùng Illatiivi, KHÔNG dùng Partitiivi!"),
            GrammarMistakeItem("Pyydän sinulta auttamaan.", "Pyydän sinua auttamaan (hoặc: Pyydän sinulta apua).", "Khi theo sau là ĐỘNG TỪ (-maan/-mään), người được nhờ chia ở Partitiivi (sinua), không dùng -lta!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "vastata + Illatiivi (trả lời) vs. vastata + Elatiivi (chịu trách nhiệm)",
                differenceVi = "Chỉ đổi 1 cách mà đổi nghĩa hoàn toàn: *Vastaan **viestiin*** (Tôi trả lời tin nhắn) ≠ *Vastaan **projektista*** (Tôi phụ trách dự án).",
                exampleFi = "Kuka **vastaa asiakaspalvelusta** ja **vastaa tähän sähköpostiin**?",
                exampleVi = "Rất hay xuất hiện trong email công sở và bài đọc YKI B1–B2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cả 3 Rektio này giữ nguyên 100%, chỉ rút gọn đại từ: *Kysyn sult, Pyydän sult apuu, Pyydän sua auttaa, Vastaan sulle / puhelimeen*.",
        registerPairs = listOf(
            "Kysyn sitä opettajalta." to "Mä kysyn sitä opettajalt.",
            "Pyydän sinua auttamaan minua." to "Mä pyydän sua auttaa mua.",
            "En ehtinyt vastata viestiisi." to "Mä en ehtiny vastata sun viestiin."
        ),
        memoryTipDetailedVi = "**Mẹo 'Hỏi–Xin TỪ ai (-lta) · Trả lời VÀO câu hỏi (-Vn) / CHO ai (-lle)':**\n• **kysyä -lta** (*kysyn sinulta*)\n• **pyytää -lta** + vật (*apua*) ↔ **pyytää Part.** + làm gì (*sinua auttamaan*)\n• **vastata -Vn** (*kysymykseen, puhelimeen*) / **-lle** (*sinulle*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Kysyin ____ (lääkäri) neuvoa ja hän vastasi ____ (minä) heti.'", "lääkäriltä / minulle", "kysyä + Ablatiivi (-ltä); vastata cho người + Allatiivi (-lle)."),
            GrammarSelfCheckItem("2. Điền đúng dạng: 'Pyydän ____ (sinä) apua / Pyydän ____ (sinä) ____ (soittaa) minulle.'", "sinulta / sinua soittamaan", "Xin vật (apua) → sinulta; nhờ làm việc → sinua + -maan (soittamaan)."),
            GrammarSelfCheckItem("3. Điền đúng dạng: 'Muista vastata ____ (tärkeä sähköposti) ja ____ (puhelin)!'", "tärkeään sähköpostiin / puhelimeen", "vastata + Illatiivi (tärkeään sähköpostiin, puhelimeen).")
        )
    ),

    "rektio_kertoa_puhua_keskustella" to GrammarFormulaDetail(
        formulaId = "rektio_kertoa_puhua_keskustella",
        meaningAndUsageVi = """
            **Rektio nói chuyện & trao đổi (*kertoa, puhua, keskustella, jutella, kirjoittaa, mainita*):** Tất cả các động từ diễn tả **nói, kể, thảo luận, viết VỀ một chủ đề** đều dùng **Elatiivi (-sta/-stä)** cho chủ đề, và phân biệt rõ cách cho **người nghe / bạn đối thoại**!

            **Sơ đồ chuẩn:**
            • **kertoa** (kể cho ai nghe về gì): **Allatiivi (-lle)** cho người nghe + **Elatiivi (-sta/-stä)** cho chủ đề (*Kerron **ystävälle** **matkasta***).
            • **puhua** (nói chuyện): **Genetiivi + kanssa** (nói chuyện cùng ai) + **Elatiivi (-sta/-stä)** (về chủ đề) — hoặc **Allatiivi (-lle)** khi nói 1 chiều với ai (*Puhuin **pomolle** **palkasta***).
            • **keskustella / jutella** (thảo luận / tán gẫu): **Genetiivi + kanssa** (với ai) + **Elatiivi (-sta/-stä)** (về chủ đề) (*Keskustelemme **opettajan kanssa** **tulevaisuudesta***).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Nhớ K-P-T & nhóm động từ của 4 từ cốt lõi",
                detailVi = "• **kertoa (VT1, rt → rr):** *kerron, kerrot, kertoo, kerromme, kerrotte, kertovat* (QK: *kerroin*; PĐ: *en kerro / en kertonut*).\n• **puhua (VT1):** *puhun, puhuu*, QK: *puhuin*, PĐ: *en puhu / en puhunut*.\n• **keskustella (VT3):** *keskustelen, keskustelee*, QK: *keskustelin*, PĐ: *en keskustele / en keskustellut*.\n• **jutella (VT3, K-P-T ngược t → tt!):** *juttelen, juttelee*, QK: *juttelin*, PĐ: *en juttele / en jutellut*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Phân biệt 3 Rektio đi với riêng động từ 'puhua'!",
                detailVi = "• **Nói NGÔN NGỮ nào (biết nói):** *puhua* + **Partitiivi** (*Puhun **suomea** ja **englantia***).\n• **Nói BẰNG ngôn ngữ nào (phương tiện):** *puhua* + **Translatiivi (-ksi)** (*Puhutaan **suomeksi**!*).\n• **Nói VỀ chủ đề gì:** *puhua* + **Elatiivi (-sta/-stä)** (*Puhumme **Suomesta** ja **työstä***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng sơ đồ Rektio cho nhóm động từ nói chuyện & kể chuyện",
                headers = listOf("Động từ", "Người đối thoại / nghe", "Chủ đề ('về gì')", "Ví dụ chuẩn"),
                rows = listOf(
                    listOf("kertoa (kerron)", "Allatiivi (-lle)", "Elatiivi (-sta/-stä)", "Kerron äidille uudesta työstä."),
                    listOf("puhua (puhun)", "Gen. + kanssa / -lle", "Elatiivi (-sta/-stä)", "Puhun ystävän kanssa matkasta."),
                    listOf("keskustella (keskustelen)", "Gen. + kanssa", "Elatiivi (-sta/-stä)", "Keskustelimme pomon kanssa palkasta."),
                    listOf("jutella (juttelen)", "Gen. + kanssa", "Elatiivi (-sta/-stä)", "Juttelin naapurin kanssa säästä."),
                    listOf("kirjoittaa (kirjoitan)", "Allatiivi (-lle)", "Elatiivi (-sta/-stä)", "Kirjoitan sinulle lomastani.")
                ),
                footnoteVi = "Lưu ý: 'kertoa + tân ngữ trực tiếp' khi kể một danh từ cụ thể (Kerron sinulle uutisen / vitsin / totuuden); khi kể VỀ chủ đề thì dùng -sta (Kerron sinulle Suomesta)."
            )
        ),
        exceptionsVi = listOf(
            "**keskustella** và **jutella** là hành động **2 chiều** nên người trò chuyện cùng luôn đi với **Genetiivi + kanssa** (*Keskustelen **hänen kanssaan*** — KHÔNG nói *Keskustelen hänelle*!).",
            "Tương tự với **sanoa** (nói lời gì cho ai): *Sanon **sinulle** totuuden* (người nghe dùng **Allatiivi -lle**)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Kerron sinulle** **perheestäni** ja **kotimaastani**.", "Tôi kể cho bạn nghe về gia đình và quê hương tôi.", "kertoa + Allatiivi (sinulle) + Elatiivi (perheestäni)."),
            GrammarRichExample("Dễ", "**Puhun suomea**, ja kurssilla **puhumme** usein **suomalaisesta kulttuurista**.", "Tôi biết nói tiếng Phần Lan, và ở lớp chúng tôi hay nói về văn hóa Phần Lan.", "Ngôn ngữ (suomea) vs. chủ đề (suomalaisesta kulttuurista)."),
            GrammarRichExample("Trung bình", "**Keskustelimme** **opettajan kanssa** **YKI-testistä** ja **opiskeluvinkeistä**.", "Chúng tôi đã thảo luận với giáo viên về kỳ thi YKI và các mẹo học tập.", "keskustella + Gen. + kanssa + Elatiivi."),
            GrammarRichExample("Trung bình", "**Juttelin** kahvilassa vanhan **ystäväni kanssa** **kaikesta mahdollisesta**.", "Tôi đã tán gẫu ở quán cà phê với người bạn cũ về đủ mọi chuyện.", "jutella (t→tt!) + kanssa + Elatiivi."),
            GrammarRichExample("Khó", "Artikkeli **kertoo** **ilmastonmuutoksesta**, ja tutkijat **keskustelevat** **sen vaikutuksista** luontoon.", "Bài báo nói về biến đổi khí hậu, và các nhà nghiên cứu thảo luận về ảnh hưởng của nó lên thiên nhiên.", "kertoa / keskustella + Elatiivi; vaikutus + Ill. (luontoon)."),
            GrammarRichExample("Khó", "**Mainitsin pomolle** **ongelmasta** ja **kirjoitin** siitä raportin, josta **puhumme** huomenna tiimin kanssa.", "Tôi đã nhắc với sếp về vấn đề đó và viết một bản báo cáo về nó mà ngày mai chúng tôi sẽ bàn cùng nhóm.", "mainita + -lle + -sta; josta puhumme (Rektio trên 'joka').")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Keskustelen opettajalle asiasta.", "Keskustelen opettajan kanssa asiasta.", "keskustella và jutella (trò chuyện 2 chiều) phải dùng 'Genetiivi + kanssa', không dùng -lle!"),
            GrammarMistakeItem("Kerron sinua matkasta / Puhun Suomea (khi ý là 'nói VỀ nước Phần Lan').", "Kerron sinulle matkasta / Puhun Suomesta.", "1) kertoa đòi -lle cho người nghe (sinulle); 2) nói VỀ nước Phần Lan là Suomesta (Elatiivi), còn 'puhun suomea' là biết nói tiếng Phần!"),
            GrammarMistakeItem("Minä kerton sinulle uutisen.", "Minä kerron sinulle uutisen.", "kertoa có K-P-T thuận rt → rr (kerron, kerrot, kerroin)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "puhua suomea vs. puhua Suomesta vs. puhua suomeksi",
                differenceVi = "Bộ 3 siêu kinh điển của động từ *puhua*:\n• *Puhun **suomea*** (Part.) = Tôi biết nói tiếng Phần.\n• *Puhun **Suomesta*** (Elat.) = Tôi nói về đất nước Phần Lan.\n• *Puhutaan **suomeksi*** (Transl.) = Ta hãy nói chuyện bằng tiếng Phần nhé!",
                exampleFi = "Puhumme **suomeksi** **Suomesta**, koska osaamme jo puhua **suomea**.",
                exampleVi = "Cả 3 dạng cùng xuất hiện trong 1 câu hoàn hảo!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **jutella** (tán gẫu) cực kỳ phổ biến hơn *keskustella*, và **kanssa** rút thành **kaa** (*Mä juttelin kaverin kaa siit, Kerro mulle kaikest*)!",
        registerPairs = listOf(
            "Keskustelin hänen kanssaan asiasta." to "Mä juttelin sen kaa siit asiast.",
            "Kerro minulle matkastasi!" to "Kerro mulle sun matkast!",
            "Mistä te puhutte?" to "Mist te puhutte?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Chủ đề luôn -STA · Trò chuyện 2 chiều dùng KANSSA':** Hễ nói/kể/thảo luận/viết **VỀ** gì → gắn **-sta/-stä**! Kể 1 chiều (*kertoa, sanoa, kirjoittaa*) → cho người nghe ở **-lle** (*sinulle*); trò chuyện 2 chiều (*keskustella, jutella*) → **Gen. + kanssa** (*ystävän kanssa*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Kerron ____ (ystävä) ____ (uusi työ) ja keskustelen ____ (hän + kanssa) ____ (tulevaisuus).'", "ystävälle / uudesta työstä / hänen kanssaan / tulevaisuudesta", "kertoa -lle + -sta; keskustella Gen. + kanssa + -sta."),
            GrammarSelfCheckItem("2. Phân biệt: 'Puhun ruotsia' vs. 'Puhun Ruotsista' vs. 'Puhun ruotsiksi'.", "biết nói tiếng Thụy Điển / nói về nước Thụy Điển / nói bằng tiếng Thụy Điển", "Partitiivi (ngôn ngữ), Elatiivi (chủ đề), Translatiivi (phương tiện)."),
            GrammarSelfCheckItem("3. Chia quá khứ khẳng định & phủ định ngôi 'minä' cho 'kertoa' và 'jutella'.", "kerroin / en kertonut — juttelin / en jutellut", "kertoa (rt→rr ở kerroin, giữ rt ở kertonut); jutella (t→tt ở juttelin, giữ t yếu ở jutellut).")
        )
    )
)
