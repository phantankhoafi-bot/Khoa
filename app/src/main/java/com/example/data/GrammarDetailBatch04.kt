package com.example.data

/**
 * Rich grammar formula details — Batch 04 (Formulas #25–#32):
 * Instruktiivi, Minulla on, Omistusliite, Demonstratiivipronominit,
 * Kysymyssanat, Refleksiivipronomini itse, Objekti totaali, Objekti partitiivi.
 */
val grammarDetailBatch04: Map<String, GrammarFormulaDetail> = mapOf(
    "instruktiivi_keino" to GrammarFormulaDetail(
        formulaId = "instruktiivi_keino",
        meaningAndUsageVi = """
            **Instruktiivi (Cách phương thức / công cụ — *-in*, chủ yếu ở dạng số nhiều):** diễn tả **cách thức, bộ phận cơ thể, phương tiện hoặc tần suất** thực hiện một hành động.

            **Khi nào dùng:**
            • **Bằng bộ phận cơ thể / đôi tay, đôi chân, đôi mắt:** ***jalan*** (đi bộ — số ít cố định!), ***paljain jaloin*** (chân trần), ***molemmin käsin*** (bằng cả hai tay), ***omin silmin*** (tận mắt), ***omin avuin*** (bằng chính sức mình).
            • **Cách thức & phương tiện trừu tượng:** ***monin tavoin*** (bằng nhiều cách), ***kaikin keinoin / kaikin voimin*** (bằng mọi cách/hết sức), ***toisin sanoin*** (nói cách khác), ***hyvin mielin*** (với tâm trạng vui vẻ).
            • **Các trạng từ tần suất & mức độ cực phổ biến (thực chất là Instruktiivi!):** ***usein*** (thường xuyên), ***harvoin*** (hiếm khi), ***yksin*** (một mình), ***kaksin*** (hai mình), ***oikein*** (rất/đúng), ***hyvin*** (tốt/rất), ***paljon*** (nhiều — gốc số ít), ***tuskin*** (hầu như không).
            • Ngoài ra, đuôi **-en** của E-infinitiivi (*kävellen, hymyillen* — công thức #90) cũng là một dạng Instruktiivi của động từ.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân số nhiều YẾU (-i-) + -n",
                detailVi = "• Vì **-in** đóng âm tiết phía trước, K-P-T thuận hạ **YẾU**, K-P-T ngược nâng **MẠNH**:\n• *jalka → jaloin* (lk→l, a→o), *tapa → tavoin* (p→v, a→o), *apu → avuin* (p→v), *käsi → käsin*, *silmä → silmin*, *sana → sanoin*, *voima → voimin*, *paljas → paljain*, *hidas → hitain* (K-P-T ngược d→t)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Tính từ đi kèm cũng chia Instruktiivi (đồng dạng)",
                detailVi = "• *oma silmä → **omin silmin*** (bằng chính mắt mình)\n• *paljas jalka → **paljain jaloin*** (bằng chân trần)\n• *toinen sana → **toisin sanoin*** (nói cách khác)\n• *kaikki voimat → **kaikin voimin*** (bằng toàn bộ sức lực)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Phân biệt với Adessiivi (-lla) khi chọn công cụ",
                detailVi = "• Công cụ vật lý cụ thể hàng ngày (dao, thìa, xe buýt, điện thoại): **KHÔNG** dùng Instruktiivi mà dùng **Adessiivi (-lla/-llä)** (*syön haarukalla, menen bussilla*).\n• Instruktiivi chỉ dùng trong cụm thành ngữ, bộ phận cơ thể đi theo cặp, cách thức trừu tượng, và trạng từ cố định."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng các cụm Instruktiivi phổ biến nhất cần thuộc (B1–B2)",
                headers = listOf("Cụm Instruktiivi", "Từ gốc", "Nghĩa tiếng Việt"),
                rows = listOf(
                    listOf("jalan", "jalka (số ít!)", "đi bộ (Menen jalan)"),
                    listOf("paljain jaloin", "paljas jalka", "đi chân trần"),
                    listOf("molemmin käsin", "molemmat kädet", "bằng cả hai tay"),
                    listOf("omin silmin", "oma silmä", "tận mắt chứng kiến"),
                    listOf("omin avuin", "oma apu", "tự lực, bằng sức mình"),
                    listOf("toisin sanoin", "toinen sana", "nói cách khác"),
                    listOf("monin tavoin", "moni tapa", "bằng nhiều cách"),
                    listOf("kaikin voimin", "kaikki voima", "hết sức lực"),
                    listOf("usein / harvoin", "usea / harva", "thường xuyên / hiếm khi"),
                    listOf("yksin / kaksin", "yksi / kaksi", "một mình / hai người với nhau")
                ),
                footnoteVi = "Chú ý: 'jalan' (đi bộ) là một trong rất ít dạng Instruktiivi SỐ ÍT còn sống trong tiếng Phần Lan hiện đại."
            )
        ),
        exceptionsVi = listOf(
            "**jalan** (đi bộ) trông giống hệt Genetiivi số ít (*jalan* = của bàn chân), nhưng trong câu *Menen töihin **jalan*** nó là Instruktiivi số ít!",
            "Instruktiivi **không bao giờ mang hậu tố sở hữu** (muốn gắn sở hữu thì đổi sang Adessiivi: *omilla silmilläni* thay vì *omin silminni* — sai!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Menen töihin **jalan**, mutta käyn **harvoin** keskustassa.", "Tôi đi làm bằng cách đi bộ, nhưng hiếm khi ra trung tâm.", "jalan (số ít cố định); harvoin (trạng từ Instruktiivi)."),
            GrammarRichExample("Dễ", "Asun **yksin**, mutta matkustan **usein** ystävien kanssa.", "Tôi sống một mình, nhưng thường xuyên đi du lịch cùng bạn bè.", "yksin, usein đều là Instruktiivi cố định."),
            GrammarRichExample("Trung bình", "Lapset juoksivat kesällä rannalla **paljain jaloin**.", "Mùa hè lũ trẻ chạy trên bãi biển bằng chân trần.", "paljas → paljain; jalka → jaloin (lk→l, a→o)."),
            GrammarRichExample("Trung bình", "Pidä kiinni **molemmin käsin**, ettet kaadu!", "Hãy bám chắc bằng cả hai tay để khỏi ngã!", "molemmat kädet → molemmin käsin."),
            GrammarRichExample("Khó", "Näin sen **omin silmin** — **toisin sanoin**, kukaan ei keksinyt tätä tarinaa.", "Tôi đã tận mắt nhìn thấy chuyện đó — nói cách khác, không ai bịa ra câu chuyện này.", "omin silmin; toisin sanoin (cụm liên kết rất hay cho YKI B2)."),
            GrammarRichExample("Khó", "Selvisin ongelmasta **omin avuin** ja autoin häntä **monin tavoin** sekä **kaikin voimin**.", "Tôi tự vượt qua vấn đề bằng sức mình và đã giúp anh ấy bằng nhiều cách lẫn hết sức lực.", "apu → avuin (p→v); tapa → tavoin (p→v); voima → voimin.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Menen töihin jalkalla / jaloilla.", "Menen töihin jalan.", "Đi bộ trong tiếng Phần Lan luôn là 'jalan' (hoặc 'kävellen'), không nói 'jalkalla'."),
            GrammarMistakeItem("Näin sen omin silminni.", "Näin sen omin silmin / omilla silmilläni.", "Instruktiivi không bao giờ nhận hậu tố sở hữu."),
            GrammarMistakeItem("Syön keittoa lusikoin.", "Syön keittoa lusikalla.", "Dụng cụ vật lý cụ thể dùng Adessiivi (-lla/-llä), không chia Instruktiivi tự do.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Instruktiivi (-in) vs. Superlatiivi (-in)",
                differenceVi = "Cùng kết thúc bằng *-in* nhưng khác hoàn toàn chức năng: Superlatiivi là tính từ so sánh nhất (*suurin, pisin, kaunein*), còn Instruktiivi đóng vai trò trạng ngữ chỉ cách thức (*paljain jaloin, monin tavoin, usein*).",
                exampleFi = "**suurin** talo (ngôi nhà lớn nhất — Superlatiivi) ≠ **suurin** joukoin (với đám đông lớn — Instruktiivi).",
                exampleVi = "Nhìn xem từ đó bổ nghĩa cho danh từ hay cho động từ."
            )
        ),
        registerComparisonVi = "Các từ Instruktiivi phổ thông như **jalan, yksin, usein, harvoin, paljain jaloin, omin silmin** dùng y nguyên trong cả **kirjakieli** lẫn **puhekieli**. Các cụm văn chương như *kaikin keinoin, hitain askelin, toisin sanoin* chủ yếu xuất hiện ở **kirjakieli** và báo chí.",
        registerPairs = listOf(
            "Menen tänään kouluun jalan." to "Mä meen tänään kouluun jalan.",
            "Hän selvisi siitä omin avuin." to "Se selvis siitä ite / omin avuin.",
            "Toisin sanoin, emme ehdi." to "Eli me ei ehitä."
        ),
        memoryTipDetailedVi = "**Mẹo 'Instruktiivi = 10 cụm vàng tay–chân–mắt–cách':** Không cần tự chế Instruktiivi cho từ mới — chỉ cần nhớ chắc 10 cụm chuẩn: **jalan, paljain jaloin, molemmin käsin, omin silmin, omin avuin, toisin sanoin, monin tavoin, kaikin voimin, usein, harvoin**.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Dịch sang tiếng Phần Lan: 'Tôi đi bộ tới trường.'", "Menen kouluun jalan.", "jalan = đi bộ (Instruktiivi số ít cố định)."),
            GrammarSelfCheckItem("2. Điền cụm Instruktiivi: 'Näin onnettomuuden ____ (oma silmä).'", "omin silmin", "oma → omin; silmä → silmin (rụng ä + -in)."),
            GrammarSelfCheckItem("3. Điền cụm nối ý nghĩa 'nói cách khác': '____ (toinen sana), kurssi alkaa huomenna.'", "Toisin sanoin", "toinen → toisin; sana → sanoin (a→o + -in).")
        )
    ),

    "omistusrakenne_minulla_on" to GrammarFormulaDetail(
        formulaId = "omistusrakenne_minulla_on",
        meaningAndUsageVi = """
            **Cấu trúc sở hữu *Minulla on / Minulla ei ole*:** Tiếng Phần Lan **KHÔNG có động từ "have"** (như tiếng Anh). Thay vào đó, ta nói theo tư duy **"Ở chỗ tôi có..."**: **Chủ sở hữu (Adessiivi *-lla/-llä*) + *on* (hoặc *ei ole*) + Vật sở hữu**.

            **Khi nào dùng:**
            • Nói ai đó có/không có đồ vật, người thân, thú cưng: ***Minulla on** koira*, ***Meillä ei ole** autoa*.
            • Nói trạng thái cơ thể/cảm giác/tình huống rất quen thuộc: ***Minulla on** nälkä / jano / kiire / kuuma / kylmä / päänsärky / ikävä sinua* (Tôi đói / khát / vội / nóng / lạnh / đau đầu / nhớ bạn).
            • Nói độ tuổi hoặc thời gian rảnh: ***Minulla on** aikaa*, ***Lapsella on** syntymäpäivä*.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia chủ sở hữu ở Adessiivi (-lla / -llä)",
                detailVi = "• Đại từ: **minulla, sinulla, hänellä, meillä, teillä, heillä**.\n• Danh từ/tên riêng: *Mikolla* (Mikko→Mikolla), *äidillä* (äiti→äidillä), *opiskelijalla*, *Suomella*, *koiralla*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Động từ LUÔN ở ngôi thứ 3 SỐ ÍT (on / ei ole)",
                detailVi = "• Dù vật sở hữu là **số nhiều**, động từ vẫn là **on** (quá khứ: **oli**, điều kiện: **olisi**, phủ định: **ei ole / ei ollut / ei olisi**) — KHÔNG BAO GIỜ chia *ovat* hay *eivät ole*!\n• Đúng: *Minulla **on** uudet kengät.* / *Minulla **on** kaksi kissaa.*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chọn cách cho vật sở hữu (khẳng định vs. phủ định)",
                detailVi = "• **Câu khẳng định:**\n  - 1 vật đếm được: **Nominatiivi số ít** (*Minulla on **uusi puhelin***).\n  - Cặp / bộ / số nhiều xác định: **Nominatiivi số nhiều** (*Minulla on **siniset silmät / uudet kengät***).\n  - Không đếm được / sau số ≥ 2 / số nhiều không xác định: **Partitiivi** (*Minulla on **rahaa / aikaa / kaksi kissaa / hyviä ystäviä***).\n• **Câu phủ định (*ei ole*):** Vật sở hữu **LUÔN ở Partitiivi** (*Minulla ei ole **puhelinta / uusia kenkiä / rahaa / aikaa***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 6 ngôi sở hữu (Khẳng định & Phủ định)",
                headers = listOf("Ngôi", "Khẳng định (+ Nom./Part.)", "Phủ định (+ Partitiivi!)"),
                rows = listOf(
                    listOf("minä", "Minulla on auto / rahaa.", "Minulla ei ole autoa / rahaa."),
                    listOf("sinä", "Sinulla on kissa / kiire.", "Sinulla ei ole kissaa / kiirettä."),
                    listOf("hän", "Hänellä on uusi talo.", "Hänellä ei ole uutta taloa."),
                    listOf("me", "Meillä on kaksi lasta.", "Meillä ei ole lapsia."),
                    listOf("te", "Teillä on hyvät ideat.", "Teillä ei ole aikaa."),
                    listOf("he", "Heillä on iso perhe.", "Heillä ei ole koiraa.")
                ),
                footnoteVi = "Câu hỏi: Onko sinulla...? (Bạn có... không?) — Trả lời ngắn: On. / Ei ole."
            )
        ),
        exceptionsVi = listOf(
            "Một số trạng thái cảm giác cố định dùng Nominatiivi khi khẳng định nhưng đổi sang Partitiivi khi phủ định: *Minulla on **nälkä / kiire / kuuma*** → *Minulla ei ole **nälkä** (hoặc **nälkää**) / **kiirettä** / **kuuma*** (lưu ý: *minulla ei ole nälkä / jano / kuuma / kylmä* thường giữ nguyên Nominatiivi như tính từ/trạng từ trong tiếng Phần Lan thực tế, còn *kiire → kiirettä*, *aika → aikaa* dùng Partitiivi!).",
            "Với **bộ phận cơ thể hoặc đồ dùng mang theo**: *Minulla on **pää kipeä*** (Tôi bị đau đầu), *Minulla on **passi mukana*** (Tôi có mang theo hộ chiếu)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Minulla on** pieni koira, mutta **minulla ei ole** kissaa.", "Tôi có một chú chó nhỏ, nhưng tôi không có mèo.", "Khẳng định: koira (Nom.); Phủ định: kissaa (Part.)."),
            GrammarRichExample("Dễ", "**Onko sinulla** tänään aikaa kahville?", "Hôm nay bạn có thời gian đi cà phê không?", "Câu hỏi: Onko + Adessiivi."),
            GrammarRichExample("Trung bình", "**Äidilläni on** ruskeat silmät ja **hänellä on** aina hyvä tuuli.", "Mẹ tôi có đôi mắt nâu và lúc nào cũng vui vẻ.", "Dù 'ruskeat silmät' là số nhiều vẫn dùng 'on', KHÔNG dùng 'ovat'."),
            GrammarRichExample("Trung bình", "**Meillä ei ollut** eilen kiirettä, vaikka **meillä oli** paljon töitä.", "Hôm qua chúng tôi không vội dù chúng tôi có nhiều việc.", "Quá khứ: oli / ei ollut; kiire → kiirettä."),
            GrammarRichExample("Khó", "**Mikolla on** kaksi veljeä ja **heillä kaikilla on** omat yritykset.", "Mikko có hai người anh/em trai và tất cả họ đều có công ty riêng.", "Mikko → Mikolla (kk→k); omat yritykset (Nom. pl.) vẫn đi với 'on'."),
            GrammarRichExample("Khó", "Jos **sinulla olisi** enemmän vapaa-aikaa, mitä tekisit?", "Nếu bạn có nhiều thời gian rảnh hơn thì bạn sẽ làm gì?", "Konditionaali: olisi (ngôi 3 số ít).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minä olen auto / Minä on kissa.", "Minulla on auto / Minulla on kissa.", "Tiếng Phần Lan không dùng 'minä olen' cho sở hữu — phải chia chủ thể sang Adessiivi (minulla on)."),
            GrammarMistakeItem("Minulla ovat uudet kengät.", "Minulla on uudet kengät.", "Trong cấu trúc sở hữu, động từ LUÔN là 'on' (số ít), kể cả khi vật sở hữu là số nhiều!"),
            GrammarMistakeItem("Minulla ei ole auto.", "Minulla ei ole autoa.", "Sau 'ei ole', vật sở hữu bắt buộc phải chia Partitiivi (autoa).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Minulla on (ai sở hữu) vs. Talossa on (ở nơi nào có — Câu tồn tại)",
                differenceVi = "Người/chủ thể sở hữu dùng Adessiivi (*Minulla on, Koiralla on*). Không gian vật lý chứa cái gì bên trong dùng Inessiivi (*Talossa on sauna*, *Kaupungissa on kirjasto*).",
                exampleFi = "**Minulla on** sauna (Tôi sở hữu phòng xông hơi) ≠ **Talossa on** sauna (Trong nhà có phòng xông hơi).",
                exampleVi = "Rất nhiều người Việt nhầm dùng 'Talolla on' thay vì 'Talossa on'!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cụm sở hữu rút gọn rất ngắn: **mul on / mul ei oo**, **sul on / sul ei oo**, **sil on / sil ei oo**, **meil on**, **teil on**, **niil on**, câu hỏi **Onks sul...?**. Đuôi *ole* rút thành **oo**.",
        registerPairs = listOf(
            "Minulla on kova nälkä." to "Mul on hirvee nälkä.",
            "Onko sinulla aikaa?" to "Onks sul aikaa?",
            "Hänellä ei ole uutta puhelinta." to "Sil ei oo uutta puhelinta."
        ),
        memoryTipDetailedVi = "**Mẹo 'Công thức bất di bất dịch':** **-lla/-llä + ON** (luôn số ít, cấm dùng *ovat*!) + **Nom./Part.**; Phủ định: **-lla/-llä + EI OLE + Partitiivi**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Dịch: 'Tôi có hai đôi giày mới (uudet kengät) nhưng không có ô (sateenvarjo).'", "Minulla on uudet kengät, mutta minulla ei ole sateenvarjoa.", "Luôn dùng 'on' với 'uudet kengät'; sau 'ei ole' dùng Partitiivi 'sateenvarjoa'."),
            GrammarSelfCheckItem("2. Sửa lỗi sai: 'Heillä ovat kolme lapset.'", "Heillä on kolme lasta.", "Động từ luôn là 'on' và sau số 3 dùng Partitiivi số ít 'lasta'."),
            GrammarSelfCheckItem("3. Đặt câu hỏi: 'Anh/chị (Te) có câu hỏi nào không?'", "Onko teillä kysymyksiä?", "Onko + teillä + Partitiivi số nhiều 'kysymyksiä'.")
        )
    ),

    "omistusliite" to GrammarFormulaDetail(
        formulaId = "omistusliite",
        meaningAndUsageVi = """
            **Omistusliite (Hậu tố sở hữu: *-ni, -si, -nsa/-nsä/-Vn, -mme, -nne*):** được gắn trực tiếp vào **cuối danh từ (sau đuôi cách)** để chỉ "của tôi, của bạn, của anh/chị ấy, của chúng tôi, của các bạn, của họ".

            **Khi nào dùng:**
            • Trong **kirjakieli (văn viết chuẩn, bài thi YKI B1–B2)**, hậu tố sở hữu là **bắt buộc** khi nói về sở hữu của các ngôi: *(minun) nimeni, (sinun) perheesi, hänen autonsa, (meidän) kotimme*.
            • Khi đại từ là ngôi 1 & 2 (*minun, sinun, meidän, teidän*), đại từ có thể lược bỏ nếu không cần nhấn mạnh (*Nimeni on Linh*, *Asun perheeni kanssa*), nhưng hậu tố sở hữu vẫn giữ!
            • Khi đại từ là ngôi 3 (*hänen, heidän*), **giữ đại từ** nếu chủ sở hữu KHÁC chủ ngữ câu (*Näin **hänen autonsa***), và **KHÔNG dùng *hänen/heidän*** nếu chủ sở hữu CHÍNH LÀ chủ ngữ câu (*Mikko myi **autonsa*** = Mikko bán xe của chính anh ấy ≠ *Mikko myi **hänen autonsa*** = Mikko bán xe của một người khác!).
            • Cũng bắt buộc xuất hiện trong hậu giới từ (*edessäni, kanssasi*), danh từ Komitatiivi (*perheineen*), và các mệnh đề rút gọn (*opiskellakseni, tullessaan, tietääkseni*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn đúng hậu tố cho 6 ngôi",
                detailVi = "• **minä** → **-ni** (*taloni*)\n• **sinä** → **-si** (*talosi*)\n• **hän / he** → **-nsa / -nsä** HOẶC **-Vn** (kéo dài nguyên âm cuối + *n*)\n• **me** → **-mme** (*talomme*)\n• **te** → **-nne** (*talonne*)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Quy tắc vàng: Dùng THÂN MẠNH + RỤNG -n/-t trước hậu tố sở hữu!",
                detailVi = "• Ở Nominatiivi số ít, Genetiivi số ít và Nominatiivi số nhiều, đuôi **-n** và **-t** bị **RỤNG** và thân quay về **THÂN MẠNH**!\n  - *pankki* (Nom.) / *pankin* (Gen.) / *pankit* (Nom. pl.) + *-ni* → cả 3 đều thành **pankkini**!\n  - *äiti / äidin / äidit* + *-ni* → **äitini**!\n  - *nimi → nimeni*, *käsi → käteni*, *uusi → uuteni*, *huone → huoneeni*, *nainen → naiseni*, *puhelin → puhelimeni*.\n• Với các cách khác (-ssa, -sta, -lla, -lta, -lle, -na, -a/-ta): giữ nguyên dạng cách rồi gắn hậu tố sở hữu (*talossani, pankissani, äidilläni, autoani*).\n• Với Illatiivi (-Vn/-hVn/-seen): rụng **-n** cuối rồi gắn (*taloonsa, kotiini, huoneeseeni*).\n• Với Translatiivi (-ksi): đổi **-ksi → -kse-** (*onnekseni, avukseen*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Khi nào ngôi 3 dùng -Vn và khi nào dùng -nsa/-nsä?",
                detailVi = "• Dùng **-nsa / -nsä** (bắt buộc): ở **Nominatiivi, Genetiivi, và Illatiivi** (*autonsa, nimensä, kotiinsa, huoneeseensa*), hoặc khi đuôi cách đã kết thúc bằng nguyên âm dài/đôi (*taloihinsa*).\n• Dùng **-Vn** (rất phổ biến & ưu tiên trong văn chuẩn) khi đuôi cách kết thúc bằng **1 nguyên âm ngắn** (*-ssa → -ssaan/-ssään*, *-sta → -staan/-stään*, *-lla → -llaan/-llään*, *-lta → -ltaan/-ltään*, *-lle → -lleen*, *-na → -naan/-nään*, *-kse → -kseen*, Partitiivi ngắn *autoaan, äitiään, kieltään*). (Lưu ý: dạng *-ssansa/-llansa* cũng đúng ngữ pháp nhưng cổ hơn; chuẩn hiện đại chuộng **-ssaan, -llaan, -lleen**)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng hậu tố sở hữu trên danh từ 'koti' (nhà) và 'pankki' (ngân hàng)",
                headers = listOf("Cách", "minä (-ni)", "sinä (-si)", "hän / he (-nsa / -Vn)"),
                rows = listOf(
                    listOf("Nom. / Gen. / Nom. pl.", "kotini / pankkini", "kotisi / pankkisi", "kotinsa / pankkinsa"),
                    listOf("Partitiivi (kotia)", "kotiani", "kotiasi", "kotiaan / kotiansa"),
                    listOf("Inessiivi (kodissa)", "kodissani", "kodissasi", "kodissaan"),
                    listOf("Elatiivi (kodista)", "kodistani", "kodistasi", "kodistaan"),
                    listOf("Illatiivi (kotiin)", "kotiini", "kotiisi", "kotiinsa"),
                    listOf("Adessiivi (äidillä)", "äidilläni", "äidilläsi", "äidillään"),
                    listOf("Allatiivi (äidille)", "äidilleni", "äidillesi", "äidilleen")
                ),
                footnoteVi = "me → -mme (kotimme, kodissamme); te → -nne (kotinne, kodissanne). Chú ý: kodissani giữ K-P-T yếu của Inessiivi, còn kotini dùng thân mạnh!"
            )
        ),
        exceptionsVi = listOf(
            "**Phân biệt *hänen autonsa* vs. *autonsa*:** *Liisa pesi **autonsa*** = Liisa rửa xe **của chính Liisa**. *Liisa pesi **hänen autonsa*** = Liisa rửa xe **của một người khác** (không phải Liisa)!",
            "**kansa / kanssa:** *minun kanssani* (với tôi), *sinun kanssasi*, *hänen kanssaan*, *meidän kanssamme*, *teidän kanssanne*, *heidän kanssaan*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Nimeni** on Maija ja **perheeni** asuu Turussa.", "Tên tôi là Maija và gia đình tôi sống ở Turku.", "nimi → nimeni; perhe → perheeni (thân mạnh -ee-)."),
            GrammarRichExample("Dễ", "Missä **puhelimesi** ja **avaimesi** ovat?", "Điện thoại và chìa khóa của bạn ở đâu?", "puhelin → puhelimeni/si; avain → avaimeni/si."),
            GrammarRichExample("Trung bình", "Pidän paljon **työstäni** ja **kollegoistani**.", "Tôi rất thích công việc và các đồng nghiệp của mình.", "työstä + -ni; kollegoista + -ni."),
            GrammarRichExample("Trung bình", "Mikko unohti **lompakkonsa** **kotiinsa**.", "Mikko đã quên ví của chính anh ấy ở nhà anh ấy.", "Chủ sở hữu trùng chủ ngữ Mikko → bỏ 'hänen'; kotiin + -nsa → kotiinsa (rụng -n)."),
            GrammarRichExample("Khó", "Hän kertoi **matkastaan** ja lähetti kuvia **ystävälleen**.", "Cô ấy kể về chuyến đi của mình và gửi ảnh cho bạn cô ấy.", "Ngôi 3 sau nguyên âm ngắn dùng -Vn: matkastaan, ystävälleen."),
            GrammarRichExample("Khó", "Opiskelen kovasti **päästäkseni** yliopistoon ja olen ylpeä **tuloksistamme**.", "Tôi học chăm chỉ để đậu đại học và tôi tự hào về kết quả của chúng tôi.", "päästäkseni (-ksi → -kse- + -ni); tuloksista + -mme.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minun nimini / Minun äidini.", "Minun nimeni / Minun äitini.", "Trước hậu tố sở hữu ở Nom./Gen. phải dùng thân nguyên âm MẠNH (nime-, äiti-), KHÔNG dùng dạng từ điển hay thân yếu."),
            GrammarMistakeItem("Hän meni kotiinnsa.", "Hän meni kotiinsa.", "Chữ -n cuối của Illatiivi (kotiin) phải RỤNG đi trước khi gắn -nsa/-ni/-si."),
            GrammarMistakeItem("Pekka myi hänen autonsa (ý muốn nói xe của chính Pekka).", "Pekka myi autonsa.", "Khi chủ sở hữu chính là chủ ngữ ngôi 3 trong cùng mệnh đề, KHÔNG thêm 'hänen' trước danh từ!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Kirjakieli (có hậu tố sở hữu) vs. Puhekieli (bỏ hậu tố sở hữu)",
                differenceVi = "Trong kirjakieli, bắt buộc có hậu tố sở hữu (*minun autoni* hoặc *autoni*). Trong puhekieli, người Phần Lan dùng đại từ ngắn *mun, sun, sen, meidän, teidän, niiden* và BỎ hoàn toàn hậu tố sở hữu (*mun auto, sun nimi, sen äiti*).",
                exampleFi = "**Minun autoni** on uusi (kirjakieli) ↔ **Mun auto** on uus (puhekieli).",
                exampleVi = "Không trộn lẫn nửa nạc nửa mỡ như 'mun autoni' trong bài thi viết!"
            )
        ),
        registerComparisonVi = "Đây là một trong những khác biệt rõ nhất giữa **kirjakieli** và **puhekieli**: khẩu ngữ hầu như bỏ sạch hậu tố sở hữu ở danh từ (*mun koti, sun puhelin, meidän koira*), nhưng vẫn giữ một ít trong vài cụm cố định (*mun mielestä → mielestäni*, *mukanani → mukana*).",
        registerPairs = listOf(
            "Minun nimeni on Anna." to "Mun nimi on Anna.",
            "Hän unohti puhelimensa kotiin." to "Se unohti sen puhelimen kotiin.",
            "Tule minun kanssani!" to "Tuu mun kaa!"
        ),
        memoryTipDetailedVi = "**Mẹo '3 quy tắc vàng của Omistusliite':** (1) **Rụng -n và -t** rồi trả về **thân mạnh** (*pankki/pankin/pankit → pankkini*); (2) **Ngôi 3** sau đuôi cách ngắn thì **kéo dài nguyên âm + n** (*kodissaan, äidilleen*), còn ở Nom./Gen./Ill. dùng **-nsa/-nsä** (*kotinsa, kotiinsa*); (3) **Cùng chủ ngữ ngôi 3 thì bỏ *hänen*** (*Pekka myi autonsa*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Gắn hậu tố sở hữu ngôi 'minä' vào 'uusi asunto' (Nom.) và 'uudessa asunnossa' (Iness.).", "uusi asuntoni / uudessa asunnossani", "Tính từ KHÔNG nhận hậu tố sở hữu! Chỉ danh từ nhận: asuntoni, asunnossani."),
            GrammarSelfCheckItem("2. Gắn hậu tố sở hữu ngôi 'hän' vào 'huoneeseen' (Ill.) và 'huoneessa' (Iness.).", "huoneeseensa / huoneessaan", "Illatiivi rụng -n + -nsa (huoneeseensa); Inessiivi kéo dài a + -n (huoneessaan)."),
            GrammarSelfCheckItem("3. Dịch chuẩn kirjakieli: 'Liisa yêu công việc của chính cô ấy.'", "Liisa rakastaa työtään.", "työtä (Part.) + -än (ngôi 3 -Vn) → työtään; không dùng 'hänen'.")
        )
    ),

    "demonstratiivipronominit" to GrammarFormulaDetail(
        formulaId = "demonstratiivipronominit",
        meaningAndUsageVi = """
            **Đại từ chỉ định (*tämä / nämä, tuo / nuo, se / ne*):** dùng để trỏ người, vật, sự việc theo khoảng cách không gian hoặc theo mạch hội thoại.

            **Khi nào dùng:**
            • **tämä / nämä** (này / những ... này): vật ở **gần người nói**, cầm trên tay, hoặc điều sắp nhắc tới (*Tämä kahvi on kuumaa*, *Nämä kirjat ovat minun*).
            • **tuo / nuo** (kia / những ... kia): vật ở **xa người nói** nhưng vẫn nhìn thấy được (*Tuo talo on vanha*, *Nuo kengät ovat kalliit*).
            • **se / ne** (đó / nó / chúng): vật **ở gần người nghe**, hoặc vật/chuyện **đã được nhắc tới trước đó** trong câu chuyện (tương đương "the/it/that" trong tiếng Anh). Trong khẩu ngữ, *se / ne* còn thay luôn cho *hän / he* khi nói về người!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Ghi nhớ 3 thân đặc biệt ở số ít (tämä → tä-, tuo → tuo-, se → sii-/si-)",
                detailVi = "• **tämä** dùng thân **tä-** ở hầu hết các cách (*tämän, tätä, tässä, tästä, tähän, tällä, tältä, tälle, tänä, täksi*).\n• **tuo** dùng thân **tuo-** rất đều đặn (*tuon, tuota, tuossa, tuosta, tuohon, tuolla, tuolta, tuolle, tuona, tuoksi*).\n• **se** BẤT QUY TẮC ở nhóm cách trong: **siinä** (trong đó), **siitä** (từ/về đó), **siihen** (vào đó) — KHÔNG nói *sessa/sesta/sehen*!"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Ghi nhớ 3 thân số nhiều (nämä → näi-, nuo → noi-, ne → nii-)",
                detailVi = "• **nämä → näi-**: *näiden, näitä, näissä, näistä, näihin, näillä, näiltä, näille*.\n• **nuo → noi-**: *noiden, noita, noissa, noista, noihin, noilla, noilta, noille*.\n• **ne → nii-**: *niiden, niitä, niissä, niistä, niihin, niillä, niiltä, niille*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đồng dạng (Kongruenssi) với danh từ theo sau",
                detailVi = "• Khi đứng trước danh từ, đại từ chỉ định **phải chia cùng cách và cùng số** với danh từ: ***tässä** talossa*, ***siinä** kaupassa*, ***niistä** asioista*, ***näihin** kysymyksiin*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách đại từ chỉ định SỐ ÍT (tämä, tuo, se)",
                headers = listOf("Cách", "tämä (này)", "tuo (kia)", "se (đó/nó)"),
                rows = listOf(
                    listOf("Nominatiivi", "tämä", "tuo", "se"),
                    listOf("Genetiivi", "tämän", "tuon", "sen"),
                    listOf("Partitiivi", "tätä", "tuota", "sitä"),
                    listOf("Inessiivi (-ssa)", "tässä", "tuossa", "siinä (!)"),
                    listOf("Elatiivi (-sta)", "tästä", "tuosta", "siitä (!)"),
                    listOf("Illatiivi (mihin)", "tähän", "tuohon", "siihen (!)"),
                    listOf("Adessiivi (-lla)", "tällä", "tuolla", "sillä"),
                    listOf("Ablatiivi (-lta)", "tältä", "tuolta", "siltä"),
                    listOf("Allatiivi (-lle)", "tälle", "tuolle", "sille")
                ),
                footnoteVi = "Essiivi: tänä, tuona, sinä (tänä päivänä = hôm nay). Translatiivi: täksi, tuoksi, siksi (vì thế!)."
            ),
            GrammarInflectionTable(
                titleVi = "Bảng biến cách đại từ chỉ định SỐ NHIỀU (nämä, nuo, ne)",
                headers = listOf("Cách", "nämä", "nuo", "ne"),
                rows = listOf(
                    listOf("Nominatiivi", "nämä", "nuo", "ne"),
                    listOf("Genetiivi", "näiden", "noiden", "niiden"),
                    listOf("Partitiivi", "näitä", "noita", "niitä"),
                    listOf("Inessiivi", "näissä", "noissa", "niissä"),
                    listOf("Elatiivi", "näistä", "noista", "niistä"),
                    listOf("Illatiivi", "näihin", "noihin", "niihin"),
                    listOf("Adessiivi", "näillä", "noilla", "niillä"),
                    listOf("Allatiivi", "näille", "noille", "niille")
                )
            )
        ),
        exceptionsVi = listOf(
            "**tässä / tuossa / siinä** còn có nghĩa vị trí độc lập: *Tässä on kahvisi* (Cà phê của bạn đây), *Tuossa on bussi* (Xe buýt ngay kia kìa), *Siinä on virhe* (Trong đó có lỗi).",
            "**täällä / tuolla / siellä** (ở đây / đằng kia / ở đó — không gian rộng hơn) vs. **tässä / tuossa / siinä** (ngay tại điểm này/kia/đó — chính xác, cầm/chỉ tay được).",
            "**siksi** (Translatiivi của *se*) mang nghĩa liên từ **'vì vậy, do đó'**!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tämä** kirja on hyvä, mutta **tuo** lehti on vanha.", "Cuốn sách này hay, nhưng tờ báo kia đã cũ.", "tämä (gần) vs. tuo (xa)."),
            GrammarRichExample("Dễ", "**Nämä** omenat ovat makeita, ja **ne** ovat halpoja.", "Những quả táo này ngọt, và chúng lại rẻ.", "nämä (số nhiều gần); ne (nhắc lại chúng)."),
            GrammarRichExample("Trung bình", "Asun **tässä** talossa ja pidän paljon **siitä**.", "Tôi sống ở tòa nhà này và tôi rất thích nó.", "tässä đồng dạng với talossa; pitää + Elatiivi → siitä."),
            GrammarRichExample("Trung bình", "Ostan **tuon** takin, koska **siinä** on lämpimät taskut.", "Tôi mua chiếc áo khoác kia vì nó có túi ấm.", "tuo → tuon (objekti); se → siinä (bất quy tắc!)."),
            GrammarRichExample("Khó", "En tunne **näitä** ihmisiä enkä tiedä mitään **noista** suunnitelmista.", "Tôi không quen những người này và cũng không biết gì về những kế hoạch kia.", "näitä (Part. pl.); noista (Elat. pl.)."),
            GrammarRichExample("Khó", "Tutustuin **niihin** sääntöihin eilen, ja **siksi** osaan vastata **tähän** kysymykseen.", "Hôm qua tôi đã tìm hiểu những quy tắc đó, và vì vậy tôi biết cách trả lời câu hỏi này.", "niihin (Ill. pl.); siksi (= vì thế); tähän (Ill. sg.).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Pidän sestä / Olen sessa talossa.", "Pidän siitä / Olen siinä talossa.", "se biến cách BẤT QUY TẮC ở nhóm cách trong: siinä, siitä, siihen (tuyệt đối không có sessa/sesta/sehen)."),
            GrammarMistakeItem("Tämä talossa asuu ystäväni.", "Tässä talossa asuu ystäväni.", "Đại từ chỉ định đứng trước danh từ phải chia cùng cách (tässä talossa)."),
            GrammarMistakeItem("En nähnyt nämä lapset.", "En nähnyt näitä lapsia.", "Trong câu phủ định, cả đại từ chỉ định lẫn danh từ đều phải chia Partitiivi (näitä lapsia).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "tässä / tuossa / siinä vs. täällä / tuolla / siellä",
                differenceVi = "*tässä / tuossa / siinä* chỉ một **vị trí nhỏ, cụ thể, ngay trước mắt** (cái ghế này, điểm này trên bản đồ). *täällä / tuolla / siellä* chỉ một **khu vực, thành phố, căn phòng rộng hơn** (ở đây/ở Phần Lan/ở đằng kia).",
                exampleFi = "Avain on **tässä** pöydällä (ngay đây trên bàn) ≠ Asun **täällä** Helsingissä (ở khu vực Helsinki này).",
                exampleVi = "Cùng cặp 3 hướng: täällä–täältä–tänne; siellä–sieltä–sinne."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, 4 đại từ rút ngắn rất gọn: **tämä → tää**, **tuo → toi**, **nämä → nää**, **nuo → noi**; Genetiivi số nhiều thành **näitten, noitten, niitten**; *tässä → täs*, *tuossa → tos*, *siinä → siin*.",
        registerPairs = listOf(
            "Tämä on hyvä, mutta tuo on parempi." to "Tää on hyvä, mut toi on parempi.",
            "Nämä kengät ovat kalliit." to "Nää kengät on kalliit.",
            "En tiedä siitä mitään." to "Mä en tiiä siit mitää."
        ),
        memoryTipDetailedVi = "**Mẹo 'Bộ 3 bất quy tắc của SE':** Hãy đọc thành nhịp 3 chữ: **SII-NÄ · SII-TÄ · SII-HEN** (trong đó · từ/về đó · vào đó). Còn lại **tämä** cứ lấy **tä-**, **tuo** lấy **tuo-**, số nhiều là **näi- / noi- / nii-**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng của 'se': 'En pidä ____ (se) elokuvasta.'", "siitä", "pitää + Elatiivi; Elatiivi của se là 'siitä'."),
            GrammarSelfCheckItem("2. Điền đúng dạng của 'tämä': 'Vastaan ____ (tämä) viestiin tänään.'", "tähän", "vastata + Illatiivi; Illatiivi của tämä là 'tähän'."),
            GrammarSelfCheckItem("3. Chia số nhiều cho cụm 'tuossa vanhassa talossa'.", "noissa vanhoissa taloissa", "tuo → nuo → noissa; vanha → vanhoissa; talo → taloissa.")
        )
    ),

    "kysymyssanat" to GrammarFormulaDetail(
        formulaId = "kysymyssanat",
        meaningAndUsageVi = """
            **Từ để hỏi (*Kysymyssanat*) và biến cách của *mikä* / *kuka*:** Trong tiếng Phần Lan, câu hỏi dùng từ để hỏi **không đảo ngữ bắt buộc** (trật tự tự nhiên: Từ để hỏi + Động từ/Chủ ngữ) và **KHÔNG thêm *-ko/-kö*** vào câu hỏi đã có từ để hỏi!

            **Nhóm từ để hỏi cốt lõi:**
            • **Ai / Cái gì:** *kuka?* (ai), *mikä?* (cái gì), *kumpi?* (cái nào trong 2 cái).
            • **Nơi chốn (bộ 3 hướng):** *missä?* (ở đâu), *mistä?* (từ đâu), *mihin? / minne?* (đi đâu).
            • **Thời gian, lý do, cách thức:** *milloin? / koska?* (khi nào), *miksi?* (tại sao), *miten? / kuinka?* (như thế nào).
            • **Tính chất & số lượng:** *millainen?* (như thế nào — tính chất), *minkälainen?* (loại như thế nào), *kuinka paljon?* (bao nhiêu — không đếm được), *kuinka monta?* (bao nhiêu — đếm được + Part. số ít), *kuinka kauan?* (bao lâu).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Hiểu sự biến cách của 'mikä' (cái gì — dùng thân mi- / min-)",
                detailVi = "• **mikä** (Nom.), **minkä** (Gen. — *Minkä värinen?* = màu gì?), **mitä** (Part. — *Mitä sinä teet?*), **missä** (ở đâu), **mistä** (từ đâu/về cái gì), **mihin** (vào đâu), **millä** (bằng gì/trên gì), **miltä** (cảm thấy thế nào), **mille** (lên/cho cái gì), **minä** (vào thứ mấy: *Minä päivänä?*), **miksi** (tại sao/thành gì)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Hiểu sự biến cách của 'kuka' (ai — dùng thân kene- ở số ít, kei- ở số nhiều!)",
                detailVi = "• Số ít: **kuka** (ai), **kenen** (của ai), **ketä** (ai — Partitiivi), **kenet** (ai — Accusative toàn phần!), **kenessä, kenestä, keneen, kenellä** (ai có?), **keneltä** (từ ai?), **kenelle** (cho ai?).\n• Số nhiều: **ketkä** (những ai?), **keiden** (của những ai?), **keitä**, **keillä, keiltä, keille**."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dùng Rektio để chọn đúng dạng biến cách của mikä / kuka",
                detailVi = "• Động từ đòi Elatiivi (*pitää -sta*) → hỏi bằng ***Mistä** pidät?* (Bạn thích cái gì?) hoặc ***Kenestä** pidät?* (Bạn thích ai?).\n• Động từ đòi Allatiivi (*soittaa -lle*) → hỏi bằng ***Kenelle** soitat?* (Bạn gọi cho ai?).\n• Động từ giác quan (*maistua -lta*) → hỏi bằng ***Miltä** tämä maistuu?* (Cái này vị thế nào?)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách đầy đủ của 'mikä' và 'kuka'",
                headers = listOf("Cách", "mikä (cái gì)", "kuka (ai — số ít)", "ketkä (ai — số nhiều)"),
                rows = listOf(
                    listOf("Nominatiivi", "mikä (pl. mitkä)", "kuka", "ketkä"),
                    listOf("Genetiivi", "minkä", "kenen", "keiden"),
                    listOf("Partitiivi", "mitä", "ketä", "keitä"),
                    listOf("Accusative (-t)", "—", "kenet", "ketkä"),
                    listOf("Inessiivi", "missä", "kenessä", "keissä"),
                    listOf("Elatiivi", "mistä", "kenestä", "keistä"),
                    listOf("Illatiivi", "mihin", "keneen", "keihin"),
                    listOf("Adessiivi", "millä", "kenellä", "keillä"),
                    listOf("Ablatiivi", "miltä", "keneltä", "keiltä"),
                    listOf("Allatiivi", "mille", "kenelle", "keille")
                ),
                footnoteVi = "Lưu ý: 'Kenen tämä kirja on?' (Cuốn sách này của ai?); 'Kenellä on avain?' (Ai giữ chìa khóa?)."
            )
        ),
        exceptionsVi = listOf(
            "**koska** vừa có nghĩa là **'khi nào?'** (trong câu hỏi: *Koska juna lähtee?* ≈ *Milloin juna lähtee?*), vừa có nghĩa là **'bởi vì'** (trong câu trần thuật: *Jään kotiin, koska sataa*). Ở văn viết chuẩn, nên ưu tiên **milloin** cho 'khi nào' và **koska** cho 'bởi vì' để tránh nhầm!",
            "**miten** và **kuinka** gần như đồng nghĩa ('như thế nào'), nhưng với tính từ/trạng từ đo lường thường dùng **kuinka** (*kuinka vanha, kuinka pitkä, kuinka paljon, kuinka kauan*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Mitä** sinä teet ja **missä** sinä asut?", "Bạn đang làm gì và bạn sống ở đâu?", "mitä (Part. của mikä); missä (Iness.)."),
            GrammarRichExample("Dễ", "**Kenen** tämä puhelin on, ja **kenellä** on laturi?", "Điện thoại này của ai, và ai có cục sạc?", "kuka → kenen (của ai), kenellä (ai có)."),
            GrammarRichExample("Trung bình", "**Mistä** maasta olet kotoisin ja **milloin** muutit Suomeen?", "Bạn đến từ nước nào và chuyển đến Phần Lan khi nào?", "mistä đồng dạng với maasta."),
            GrammarRichExample("Trung bình", "**Miltä** uusi työsi tuntuu ja **millainen** pomosi on?", "Công việc mới của bạn cảm thấy thế nào và sếp bạn là người ra sao?", "tuntua + Ablatiivi → miltä; millainen hỏi tính chất."),
            GrammarRichExample("Khó", "**Kenelle** lähetit sähköpostin ja **keneltä** sait vastauksen?", "Bạn đã gửi email cho ai và nhận câu trả lời từ ai?", "lähettää + -lle → kenelle; saada + -lta → keneltä."),
            GrammarRichExample("Khó", "**Ketkä** osallistuvat kokoukseen ja **mihin** kysymyksiin meidän täytyy vastata?", "Những ai sẽ tham gia cuộc họp và chúng ta phải trả lời những câu hỏi nào?", "ketkä (số nhiều của kuka); mihin (Illatiivi) đồng dạng với kysymyksiin.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Mitäko sinä teet? / Missäkö asut?", "Mitä sinä teet? / Missä sinä asut?", "KHÔNG gắn -ko/-kö vào câu hỏi đã có từ để hỏi (mikä, missä, kuka...)."),
            GrammarMistakeItem("Kukalla on kynä? / Kukalle soitat?", "Kenellä on kynä? / Kenelle soitat?", "Thân biến cách của 'kuka' là 'kene-' (kenellä, kenelle, keneltä), không phải 'kuka-'!"),
            GrammarMistakeItem("Kuinka monta ihmiset siellä on?", "Kuinka monta ihmistä siellä on?", "Sau 'kuinka monta' luôn dùng Partitiivi SỐ ÍT (ihmistä).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "miten / kuinka vs. millainen",
                differenceVi = "*miten / kuinka* hỏi **cách thức** làm hành động (*Miten pääsen asemalle?* = Đi ra ga bằng cách nào?). *millainen* hỏi **tính chất/đặc điểm** của danh từ (*Millainen sää tänään on?* = Thời tiết hôm nay thế nào?).",
                exampleFi = "**Miten** voit? (Bạn khỏe thế nào?) ≠ **Millainen** ihminen hän on? (Anh ấy là người thế nào?).",
                exampleVi = "Thấy động từ → miten; thấy danh từ → millainen."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **kuka** hay rút thân thành **ke-**: **kellä** (kenellä), **keltä** (keneltä), **kelle** (kenelle), và **minkä** đôi khi nói **minkä/mikä**; **millainen → minkälainen / millanen**; **kuinka → miten / kuinka**.",
        registerPairs = listOf(
            "Kenellä on avaimet?" to "Kellä on avaimet?",
            "Kenelle sinä soitat?" to "Kelle sä soitat?",
            "Millainen ilma ulkona on?" to "Millanen ilma ulkon on?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Kuka biến hình thành KENE-':** Chỉ riêng Nominatiivi là *kuka*, còn tất cả các cách khác ở số ít đều bắt đầu bằng **kene-** (*kenen, kenellä, keneltä, kenelle, kenet*), trừ Partitiivi ngắn là **ketä**! Và **mikä** thực chất chính là mẹ đẻ của *missä, mistä, mihin, millä, miltä, miksi*!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền dạng đúng của 'kuka': '____ (kuka) kanssa menet elokuviin?'", "Kenen", "kanssa đòi Genetiivi → kuka → kenen."),
            GrammarSelfCheckItem("2. Điền dạng đúng của 'mikä': '____ (mikä) sinä pidät eniten Suomessa?'", "Mistä", "pitää đòi Elatiivi → mikä → mistä."),
            GrammarSelfCheckItem("3. Chọn 'miten' hay 'millainen': '____ uusi asuntosi on?'", "Millainen", "Hỏi tính chất của danh từ (asunto) → dùng millainen.")
        )
    ),

    "refleksiivipronomini_itse" to GrammarFormulaDetail(
        formulaId = "refleksiivipronomini_itse",
        meaningAndUsageVi = """
            **Đại từ phản thân *itse* (chính mình / bản thân / tự mình):** có hai cách dùng lớn trong tiếng Phần Lan:

            **Khi nào dùng:**
            • **Phản thân (chia theo cách + BẮT BUỘC gắn hậu tố sở hữu):** khi chủ ngữ thực hiện hành động hướng về chính bản thân mình (*Katson **itseäni** peilistä* = Tôi nhìn chính mình trong gương; *Ostan **itselleni** kahvia* = Tôi mua cà phê cho bản thân; *Hän puhuu **itsestään*** = Anh ấy nói về bản thân).
            • **Nhấn mạnh "tự mình" (KHÔNG chia cách, KHÔNG hậu tố sở hữu):** *Tein kakun **itse*** (Tôi tự làm bánh), *Pomo tuli **itse** paikalle* (Sếp tự mình đến hiện trường).
            • **Cụm cố định rất hay gặp:** *itsekseen* (một mình / tự nó), *itsestään* (tự động), *itse asiassa* (thực ra mà nói).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia 'itse' sang đúng cách mà động từ/Rektio yêu cầu",
                detailVi = "• Partitiivi: *itseä-* (*katsoa, rakastaa, auttaa, kehittää*)\n• Elatiivi: *itsestä-* (*puhua, pitää, huolehtia*)\n• Illatiivi: *itsee-* (*uskoa, luottaa, tutustua*)\n• Allatiivi: *itselle-* (*ostaa, luvata, antaa*)\n• Adessiivi: *itsellä-* (*minulla itselläni on* = bản thân tôi có)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn hậu tố sở hữu trùng khớp với CHỦ NGỮ câu",
                detailVi = "• *minä* → **-ni**: *itseäni, itselleni, itsestäni, itseeni*\n• *sinä* → **-si**: *itseäsi, itsellesi, itsestäsi, itseesi*\n• *hän / he* → **-än / -nsa**: *itseään, itselleen, itsestään, itseensä*\n• *me* → **-mme**: *itseämme, itsellemme, itsestämme*\n• *te* → **-nne**: *itseänne, itsellenne, itsestänne*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dùng 'itseni / itsesi / itsensä' làm tân ngữ toàn phần (Accusative)",
                detailVi = "• Khi là tân ngữ toàn phần (ví dụ *tunnistin **itseni** kuvasta* = tôi nhận ra chính mình trong ảnh; *hän loukkasi **itsensä*** = anh ấy tự làm mình bị thương), dùng **itseni, itsesi, itsensä, itsemme, itsenne, itsensä**."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách đại từ phản thân 'itse' theo các cách thông dụng",
                headers = listOf("Cách", "minä", "sinä", "hän / he", "me"),
                rows = listOf(
                    listOf("Accusative / Gen.", "itseni", "itsesi", "itsensä", "itsemme"),
                    listOf("Partitiivi (-ä)", "itseäni", "itseäsi", "itseään", "itseämme"),
                    listOf("Inessiivi (-ssä)", "itsessäni", "itsessäsi", "itsessään", "itsessämme"),
                    listOf("Elatiivi (-stä)", "itsestäni", "itsestäsi", "itsestään", "itsestämme"),
                    listOf("Illatiivi (-en)", "itseeni", "itseesi", "itseensä", "itseemme"),
                    listOf("Adessiivi (-llä)", "itselläni", "itselläsi", "itsellään", "itsellämme"),
                    listOf("Allatiivi (-lle)", "itselleni", "itsellesi", "itselleen", "itsellemme")
                ),
                footnoteVi = "Ngôi 'te' thay đuôi bằng -nne: itsenne, itseänne, itsellenne, itsestänne, itseenne."
            )
        ),
        exceptionsVi = listOf(
            "**itsestään** ngoài nghĩa 'về bản thân anh/cô ấy' còn có nghĩa cố định là **'tự động, tự nó'** (*Ovi avautui **itsestään*** = Cửa tự động mở ra).",
            "**itsekseen** (Translatiivi + sở hữu) nghĩa là **'một mình, thầm kín với chính mình'** (*Hän nauroi **itsekseen*** = Anh ấy cười một mình).",
            "**itse asiassa** = thực ra mà nói (cụm mở câu rất tự nhiên trong giao tiếp và thi nói YKI)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Leivoin tämän kakun **itse**.", "Tôi đã tự nướng chiếc bánh này.", "Nhấn mạnh 'tự mình' → không chia cách, không hậu tố sở hữu."),
            GrammarRichExample("Dễ", "Ostan **itselleni** kupin kahvia.", "Tôi mua cho bản thân mình một tách cà phê.", "ostaa + Allatiivi → itselleni (chủ ngữ minä)."),
            GrammarRichExample("Trung bình", "Sinun täytyy luottaa **itseesi** ja uskoa **itseesi**!", "Bạn phải tin tưởng vào chính mình!", "luottaa / uskoa + Illatiivi → itseesi (chủ ngữ sinä)."),
            GrammarRichExample("Trung bình", "Hän pitää huolta **itsestään** ja kehittää **itseään** jatkuvasti.", "Cô ấy chăm sóc bản thân và không ngừng phát triển chính mình.", "pitää huolta + -sta → itsestään; kehittää + Part. → itseään."),
            GrammarRichExample("Khó", "Meidän on vaikea tunnistaa **itseämme** tästä vanhasta valokuvasta.", "Thật khó để chúng tôi nhận ra chính mình trong tấm ảnh cũ này.", "Chủ ngữ me → itseämme (vì có tính từ vaikea / ngữ cảnh phần hoặc dạng chuẩn itsemme nếu nhận ra toàn bộ; trong 'vaikea + inf.' dùng Part. khi không chắc chắn hoặc Accusative 'itsemme' khi khẳng định nhận ra rõ)."),
            GrammarRichExample("Khó", "**Itse asiassa** ovi sulkeutui **itsestään**, ja hän jäi nauramaan **itsekseen**.", "Thực ra thì cánh cửa đã tự đóng lại, và anh ấy ở lại cười một mình.", "3 cụm thành ngữ rất hay dùng với itse.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Ostan minulle uuden takin.", "Ostan itselleni uuden takin.", "Khi người nhận TRÙNG với chủ ngữ (tôi mua cho chính tôi), phải dùng phản thân 'itselleni', không lặp lại 'minulle'!"),
            GrammarMistakeItem("Hän katsoo häntä peilistä (ý nói nhìn chính mình).", "Hän katsoo itseään peilistä.", "'katsoo häntä' có nghĩa là nhìn một NGƯỜI KHÁC; nhìn chính mình phải dùng 'itseään'."),
            GrammarMistakeItem("Hän luottaa itseen.", "Hän luottaa itseensä.", "Đại từ phản thân chia cách BẮT BUỘC phải có hậu tố sở hữu (itseensä).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "itse (không chia) vs. itseni/itseäni/itselleni (chia cách + sở hữu)",
                differenceVi = "Dùng **itse** trần khi nhấn mạnh 'tự tay làm, không nhờ ai' (*Korjasin pyörän itse*). Chia cách + hậu tố sở hữu khi bản thân là **tân ngữ / người nhận** của hành động (*Autan itseäni*, *Ostan itselleni*).",
                exampleFi = "Tein ruoan **itse** (tự làm) ≠ Tein ruokaa **itselleni** (làm cho bản thân mình).",
                exampleVi = "Thậm chí có thể dùng cả hai trong một câu: *Tein ruoan itse itselleni!*"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **itse** biến âm **ts → tt** thành **ite** (và chia cách theo thân **itte-**): *Mä tein sen ite*, *ostan itelleni / itelle*, *katon itteeni*, *huolehdi itestäs*.",
        registerPairs = listOf(
            "Tein tämän kaiken itse." to "Mä tein tän kaiken ite.",
            "Ostan itselleni uuden puhelimen." to "Mä ostan itelleni uuden puhelimen.",
            "Itse asiassa minulla on kiire." to "Ite asias mul on kiire."
        ),
        memoryTipDetailedVi = "**Mẹo 'Soi gương thì dùng ITSE + cách + sở hữu':** Khi hành động dội ngược lại chính chủ ngữ (*mua cho mình, tin vào mình, chăm sóc mình*), cấm lặp *minulle/häntä* — thay bằng **itse + cách + hậu tố sở hữu trùng ngôi chủ ngữ**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng phản thân: 'Hän osti ____ (itse) uuden auton.'", "itselleen", "ostaa + Allatiivi (-lle) + ngôi 3 (-en) → itselleen."),
            GrammarSelfCheckItem("2. Điền đúng dạng phản thân: 'Minun täytyy huolehtia ____ (itse).'", "itsestäni", "huolehtia đòi Elatiivi (-stä) + ngôi minä (-ni) → itsestäni."),
            GrammarSelfCheckItem("3. Dịch: 'Họ tự xây ngôi nhà này.'", "He rakensivat tämän talon itse.", "Nhấn mạnh 'tự làm' → dùng 'itse' không chia.")
        )
    ),

    "objekti_totaali" to GrammarFormulaDetail(
        formulaId = "objekti_totaali",
        meaningAndUsageVi = """
            **Tân ngữ toàn phần (*Totaaliobjekti*):** dùng khi hành động **khẳng định** và **được hoàn thành trọn vẹn 100%** trên toàn bộ một đối tượng đếm được (hoặc một lượng xác định).

            **4 điều kiện để dùng Tân ngữ toàn phần (phải thỏa TẤT CẢ):**
            1. Câu **khẳng định** (không có *ei / älä*).
            2. Động từ **không phải động từ Partitiivi** (*rakastaa, auttaa, odottaa, etsiä...* luôn bắt buộc Partitiivi).
            3. Hành động **hoàn tất / có kết quả rõ ràng** (đã làm xong hoặc chắc chắn sẽ làm xong toàn bộ).
            4. Tân ngữ là **vật đếm được cụ thể** (1 cái, hoặc toàn bộ nhóm số nhiều xác định — không phải chất liệu không đếm được như *kahvia, vettä*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Số ít thông thường → dùng đuôi -n (trông giống Genetiivi)",
                detailVi = "• Áp dụng khi câu có **chủ ngữ bình thường** ở câu khẳng định: *Ostan **uuden auton***, *Luin **koko kirjan***, *Syön **omenan***, *Tapaan **ystävän***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · 4 trường hợp đặc biệt ở số ít → dùng Nominatiivi (KHÔNG có -n!)",
                detailVi = "• **1. Câu mệnh lệnh (Imperatiivi):** *Osta **uusi auto**!* · *Avaa **ovi**!* · *Sulje **ikkuna**!*\n• **2. Câu bị động (Passiivi):** *Ostetaan **uusi auto**.* · *Kirja **luettiin** loppuun.*\n• **3. Cấu trúc bắt buộc (täytyy / pitää / on pakko / kannattaa):** *Minun täytyy ostaa **uusi auto**.* · *Sinun pitää lukea **tämä kirja**.*\n• **4. Cấu trúc 'On + tính từ + nguyên mẫu':** *On helppoa oppia **tämä sääntö**.*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Số nhiều toàn phần & Đại từ nhân xưng → dùng đuôi -t",
                detailVi = "• **Tất cả tân ngữ toàn phần SỐ NHIỀU** luôn dùng **-t** (kể cả trong câu mệnh lệnh, bị động hay *täytyy*): *Ostan **uudet kengät***, *Osta **uudet kengät**!*, *Minun täytyy ostaa **uudet kengät***.\n• **Đại từ nhân xưng & *kuka*** có dạng tân ngữ riêng đuôi **-t**: **minut, sinut, hänet, meidät, teidät, heidät, kenet** — dùng trong MỌI câu toàn phần (kể cả *täytyy*, bị động, mệnh lệnh: *Minun täytyy tavata **hänet***, *Vie **minut** kotiin!*, ***Hänet** valittiin johtajaksi*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tổng hợp 4 hình thức của Tân ngữ toàn phần",
                headers = listOf("Ngữ cảnh câu khẳng định hoàn tất", "Số ít (uusi auto)", "Số nhiều (uudet autot)", "Đại từ (hän)"),
                rows = listOf(
                    listOf("Câu thường có chủ ngữ", "uuden auton (-n)", "uudet autot (-t)", "hänet (-t)"),
                    listOf("Mệnh lệnh (Osta! / Vie!)", "uusi auto (Nom.)", "uudet autot (-t)", "hänet (-t)"),
                    listOf("Bị động (Ostetaan / Valitaan)", "uusi auto (Nom.)", "uudet autot (-t)", "hänet (-t)"),
                    listOf("Bắt buộc (Minun täytyy...)", "uusi auto (Nom.)", "uudet autot (-t)", "hänet (-t)"),
                    listOf("On + tính từ + inf.", "uusi auto (Nom.)", "uudet autot (-t)", "hänet (-t)")
                ),
                footnoteVi = "Lưu ý: Với động từ có thể làm hoặc khuyết thiếu (haluan, voin, aion, yritän + inf.) có chủ ngữ Nominatiivi bình thường, tân ngữ số ít VẪN dùng -n! (Haluan ostaa uuden auton)."
            )
        ),
        exceptionsVi = listOf(
            "**Số đếm ≥ 2** (kaksi, kolme...) làm tân ngữ toàn phần **không nhận đuôi -n** mà giữ nguyên Nominatiivi (+ danh từ ở Partitiivi số ít): *Ostan **kaksi lippua*** (KHÔNG viết *kahden lipun*!). Nhưng số **yksi** vẫn chia *-n*: *Ostan **yhden lipun*** (câu thường) vs. *Osta **yksi lippu**!* (mệnh lệnh).",
            "Cấu trúc **täytyy** có chủ ngữ ở Genetiivi (*Minun täytyy*), nên tân ngữ dùng Nominatiivi (*uusi auto*). Nhưng **haluan / aion / voin** có chủ ngữ ở Nominatiivi (*Minä haluan*), nên tân ngữ dùng **-n** (*uuden auton*)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Syön **omenan** ja juon **kupin** kahvia.", "Tôi ăn hết quả táo và uống hết một tách cà phê.", "Câu khẳng định hoàn tất có chủ ngữ → đuôi -n."),
            GrammarRichExample("Dễ", "Avaa **ikkuna** ja sammuta **valo**, kiitos!", "Làm ơn mở cửa sổ và tắt đèn nhé!", "Câu mệnh lệnh → Nominatiivi không có -n."),
            GrammarRichExample("Trung bình", "Minun täytyy maksaa **lasku** tänään, mutta haluan ostaa **uuden takin** huomenna.", "Hôm nay tôi phải trả hóa đơn, nhưng ngày mai tôi muốn mua áo khoác mới.", "Đối chiếu ngay: täytyy → lasku (Nom.); haluan → uuden takin (-n)!"),
            GrammarRichExample("Trung bình", "Korjasimme **kaikki virheet** ja lähetimme **valmiit paperit**.", "Chúng tôi đã sửa hết tất cả lỗi và gửi những tờ giấy đã xong.", "Số nhiều toàn phần luôn dùng -t."),
            GrammarRichExample("Khó", "Huomenna tavataan **uusi johtaja** ja esitellään **hänet** koko tiimille.", "Ngày mai (người ta/chúng ta) sẽ gặp giám đốc mới và giới thiệu anh ấy với cả nhóm.", "Bị động: danh từ dùng Nom. (uusi johtaja), nhưng đại từ nhân xưng VẪN dùng -t (hänet)!"),
            GrammarRichExample("Khó", "Ostin **yhden kirjan** ja **kaksi vihkoa**, ja luen **ne** loppuun viikonloppuna.", "Tôi đã mua một cuốn sách và hai quyển vở, và cuối tuần tôi sẽ đọc hết chúng.", "yksi → yhden; kaksi giữ nguyên + Part.; ne (số nhiều).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minun täytyy ostaa uuden auton.", "Minun täytyy ostaa uusi auto.", "Sau cấu trúc bắt buộc (täytyy/pitää/on pakko), tân ngữ toàn phần số ít KHÔNG có đuôi -n."),
            GrammarMistakeItem("Avaa oven! / Osta kirjan!", "Avaa ovi! / Osta kirja!", "Trong câu mệnh lệnh khẳng định, tân ngữ số ít dùng Nominatiivi trần."),
            GrammarMistakeItem("Minun täytyy tavata hän.", "Minun täytyy tavata hänet.", "Đại từ nhân xưng (minut, sinut, hänet, meidät, teidät, heidät) LUÔN dùng dạng -t ngay cả sau täytyy hoặc bị động!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Haluan ostaa uuden auton (-n) vs. Minun täytyy ostaa uusi auto (Nom.)",
                differenceVi = "Bí quyết nhận diện cực nhanh: nếu chủ ngữ đứng ở **Nominatiivi** (*Minä haluan / voin / aion*), tân ngữ nhận **-n**. Nếu câu **không có chủ ngữ Nominatiivi** (mệnh lệnh, bị động, hoặc chủ ngữ ở Genetiivi *Minun täytyy / pitää*), tân ngữ số ít bỏ **-n**!",
                exampleFi = "Minä aion lukea **tämän kirjan**. ≠ Minun pitää lukea **tämä kirja**.",
                exampleVi = "Quy tắc 'không có chủ ngữ Nom. → bỏ -n' đúng cho hầu hết tiếng Phần Lan!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, quy tắc tân ngữ toàn phần vẫn giữ y nguyên ở người bản xứ! Đáng chú ý nhất là vì khẩu ngữ dùng **bị động cho ngôi *me*** (*Me ostetaan...*), nên tân ngữ số ít đi theo *me + bị động* cũng bỏ **-n**: ***Me ostetaan uus auto*** (trong khi kirjakieli là *Me ostamme uuden auton*)!",
        registerPairs = listOf(
            "Me ostamme uuden auton." to "Me ostetaan uus auto.",
            "Minun täytyy tavata hänet tänään." to "Mun täytyy tavata se tänään.",
            "Sulje ovi!" to "Sulje ovi! / Laita ovi kii!"
        ),
        memoryTipDetailedVi = "**Mẹo 'Quy tắc 4 không -n':** Tân ngữ toàn phần số ít bình thường có **-n** (*ostan auton*), nhưng gặp **Mệnh lệnh · Bị động · Täytyy/Pitää · On + adj.** thì **BỎ -n** (*osta auto, ostetaan auto, täytyy ostaa auto*). Còn **số nhiều** và **đại từ người** (*minut, sinut, hänet...*) thì **LUÔN -t**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền dạng đúng của 'tämä tehtävä': 'Minun täytyy tehdä ____ tänään.'", "tämä tehtävä", "Sau täytyy dùng Nominatiivi không có -n."),
            GrammarSelfCheckItem("2. Điền dạng đúng của 'tämä tehtävä': 'Haluan tehdä ____ tänään.'", "tämän tehtävän", "Sau haluan (chủ ngữ Nom.) dùng đuôi -n."),
            GrammarSelfCheckItem("3. Điền dạng đúng của 'hän': 'Huomenna ____ (hän) kutsutaan haastatteluun.'", "hänet", "Bị động toàn phần với đại từ nhân xưng luôn dùng dạng -t: hänet.")
        )
    ),

    "objekti_partitiivi" to GrammarFormulaDetail(
        formulaId = "objekti_partitiivi",
        meaningAndUsageVi = """
            **Tân ngữ bộ phận (*Partitiiviobjekti*):** là loại tân ngữ xuất hiện nhiều nhất trong tiếng Phần Lan thực tế. Chỉ cần **1 trong 4 điều kiện** dưới đây xảy ra, tân ngữ lập tức phải chia **Partitiivi** (không được dùng *-n* hay Nominatiivi!).

            **4 quy tắc sắt chọn Tân ngữ Partitiivi:**
            1. **Câu phủ định (*ei, en, et, älä...*):** *En osta **autoa***, *Älä sulje **ovea***, *Kukaan ei nähnyt **häntä***.
            2. **Hành động đang diễn ra, chưa xong, hoặc không có điểm kết thúc:** *Luen **kirjaa*** (đang đọc dở), *Rakennamme **taloa*** (đang xây), *Siivoan **huonetta*** (đang dọn).
            3. **Danh từ không đếm được / chất liệu / số nhiều không xác định:** *Juon **kahvia***, *Ostan **leipää** ja **omenoita***, *Tarvitsen **apua***.
            4. **Động từ Partitiivi (Partitiiviverbit):** động từ diễn tả cảm xúc, quá trình hoặc hướng tới mà không biến đổi hoàn toàn đối tượng (*rakastaa, vihata, auttaa, odottaa, etsiä, pelätä, katsoa, kuunnella, opiskella, ajatella, käyttää, pelata, soittaa, häiritä, kiittää, onnitella, ihailla, kaivata*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Kiểm tra 4 câu hỏi theo thứ tự ưu tiên (chỉ cần 1 cái 'CÓ' → dùng Partitiivi!)",
                detailVi = "1) Câu có **phủ định** không? → CÓ = Partitiivi.\n2) Động từ có nằm trong **nhóm Partitiivi** (*auttaa, odottaa, etsiä, rakastaa, opiskella, katsoa...*) không? → CÓ = Partitiivi.\n3) Tân ngữ có phải **chất liệu không đếm được** (*vettä, maitoa, aikaa, rahaa*) hay **số lượng không xác định** (*omenoita, kirjoja*) không? → CÓ = Partitiivi.\n4) Hành động có **đang diễn ra / chưa xong** không? → CÓ = Partitiivi.\n→ Nếu cả 4 đều KHÔNG → chuyển sang Tân ngữ toàn phần (công thức #31)!"
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chia đúng Partitiivi số ít hoặc số nhiều (kèm tính từ đồng dạng)",
                detailVi = "• Số ít: *uusi auto → **uutta autoa***; *hyvä ystävä → **hyvää ystävää***; *suomen kieli → **suomen kieltä***.\n• Số nhiều: *uudet kengät → **uusia kenkiä***; *vaikeat sanat → **vaikeita sanoja***.\n• Đại từ nhân xưng: **minua, sinua, häntä, meitä, teitä, heitä**."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đối chiếu 4 tình huống bắt buộc dùng Tân ngữ Partitiivi",
                headers = listOf("Lý do dùng Partitiivi", "Ví dụ (Partitiiviobjekti)", "Đối chiếu Totaaliobjekti"),
                rows = listOf(
                    listOf("1. Câu phủ định", "En lue **kirjaa**. / Älä osta **autoa**.", "Luen **kirjan**. / Osta **auto**!"),
                    listOf("2. Đang làm / chưa xong", "Kirjoitan **sähköpostia**. (đang viết)", "Kirjoitin **sähköpostin**. (viết xong)"),
                    listOf("3. Chất liệu / không xác định", "Juon **vettä**. / Ostan **omenoita**.", "Juon **lasin** vettä. / Ostan **omenat**."),
                    listOf("4. Động từ Partitiivi", "Autan **sinua**. / Etsin **asuntoa**.", "(Không có dạng toàn phần thông thường)")
                ),
                footnoteVi = "Chú ý câu nghi ngờ/giới hạn: ngay cả trong câu 'Minun ei tarvitse ostaa autoa' (phủ định ở động từ täytyy/tarvita), tân ngữ vẫn chia Partitiivi!"
            )
        ),
        exceptionsVi = listOf(
            "Một số động từ Partitiivi vẫn có thể đổi sang **Totaaliobjekti** khi đi kèm kết quả rõ rệt (thường có trạng từ kết thúc như *loppuun, kuntoon, ulos, rikki*): *Katsoin **elokuvaa*** (đang xem) vs. *Katsoin **elokuvan** loppuun* (xem hết cả phim); *Autoin **häntä*** (giúp anh ấy) vs. *Autoin **hänet** ylös* (đỡ anh ấy đứng dậy).",
            "Các động từ **tietää** (biết), **tuntea** (quen biết), **ymmärtää** (hiểu), **muistaa** (nhớ), **nähdä** (nhìn thấy) thường dùng Totaaliobjekti ở khẳng định (*Tunnen **hänet***, *Tiedän **vastauksen***) và lập tức sang Partitiivi khi phủ định (*En tunne **häntä***, *En tiedä **vastausta***)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "En juo **kahvia**, mutta juon mielelläni **teetä**.", "Tôi không uống cà phê, nhưng tôi thích uống trà.", "Phủ định + chất liệu không đếm được."),
            GrammarRichExample("Dễ", "Rakastan **sinua** ja autan **äitiä** keittiössä.", "Tôi yêu bạn và tôi giúp mẹ trong bếp.", "rakastaa, auttaa là động từ Partitiivi."),
            GrammarRichExample("Trung bình", "Odotan **bussia** pysäkillä ja kuuntelen **musiikkia**.", "Tôi đang đợi xe buýt ở trạm và nghe nhạc.", "odottaa, kuunnella luôn dùng Partitiivi."),
            GrammarRichExample("Trung bình", "Siivoan juuri **asuntoa** ja pesen **vaatteita**.", "Tôi đang dọn căn hộ và giặt quần áo.", "Hành động đang diễn ra (juuri) + số nhiều không xác định."),
            GrammarRichExample("Khó", "Opiskelen **suomen kieltä**, koska etsin **uutta työpaikkaa** Suomesta.", "Tôi đang học tiếng Phần Lan vì tôi đang tìm một công việc mới ở Phần Lan.", "opiskella, etsiä là động từ Partitiivi."),
            GrammarRichExample("Khó", "Emme löytäneet **avaimia** emmekä ehtineet katsoa **elokuvaa** loppuun.", "Chúng tôi không tìm thấy chìa khóa và cũng không kịp xem hết bộ phim.", "Phủ định làm mọi tân ngữ chuyển sang Partitiivi (avaimia, elokuvaa).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Odotan bussin / Autan äidin.", "Odotan bussia / Autan äitiä.", "odottaa và auttaa là động từ Partitiivi — không dùng đuôi -n."),
            GrammarMistakeItem("En ymmärrä tämä kysymys.", "En ymmärrä tätä kysymystä.", "Câu có 'ei/en/et' luôn bắt buộc tân ngữ ở Partitiivi."),
            GrammarMistakeItem("Ostan nyt leivän? (nếu ý là mua bánh mì nói chung).", "Ostan leipää (bánh mì nói chung) / Ostan yhden leivän (1 ổ bánh mì cụ thể).", "Chất liệu/thực phẩm không chỉ rõ số lượng phải dùng Partitiivi.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Luen kirjaa (Partitiivi) vs. Luen kirjan (Totaali)",
                differenceVi = "Cùng một động từ *lukea* nhưng thay đổi tân ngữ sẽ đổi nghĩa thời gian/mức độ hoàn tất! *Luen kirjaa* = đang đọc (chưa xong). *Luen kirjan* = tôi sẽ đọc hết cuốn sách đó.",
                exampleFi = "Kirjoitan **kirjettä** (đang viết thư) ≠ Kirjoitan **kirjeen** tänään (hôm nay sẽ viết xong bức thư).",
                exampleVi = "Tiếng Phần Lan dùng tân ngữ để diễn đạt thì tiếp diễn vs. hoàn tất!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, quy tắc chọn Tân ngữ Partitiivi hoàn toàn giống **kirjakieli** — đây là cốt lõi tư duy của tiếng Phần Lan. Chỉ có hình thức từ rút gọn (*mua, sua, sitä, kahvii, maitoo, kieltä*).",
        registerPairs = listOf(
            "Minä odotan sinua asemalla." to "Mä ootan sua asemal.",
            "En tiedä vastausta." to "Mä en tiiä vastaust.",
            "Juon aamulla kahvia." to "Mä juon aamul kahvii."
        ),
        memoryTipDetailedVi = "**Mẹo '4P thần thánh của Partitiiviobjekti':** **P**hủ định (*ei*), **P**rocess (đang làm chưa xong), **P**hần/chất liệu (*vettä, omenoita*), **P**artitiiviverbit (*auttaa, odottaa, etsiä, rakastaa, opiskella, katsoa*). Chỉ cần dính 1 chữ P → chia Partitiivi ngay!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chọn đúng: 'Etsin ____ (uusi asunto / uuden asunnon / uutta asuntoa).'", "uutta asuntoa", "etsiä (tìm kiếm) là động từ Partitiivi → uutta asuntoa."),
            GrammarSelfCheckItem("2. Phân biệt nghĩa: 'Hän söi omenaa' vs. 'Hän söi omenan'.", "söi omenaa = đang ăn dở / ăn một phần táo; söi omenan = đã ăn hết sạch quả táo.", "Partitiivi = chưa xong/một phần; Totaali (-n) = hoàn tất 100%."),
            GrammarSelfCheckItem("3. Điền dạng đúng: 'Älä avaa ____ (tämä ovi)!'", "tätä ovea", "Mệnh lệnh PHỦ ĐỊNH (älä) vẫn là câu phủ định → bắt buộc Partitiivi: tätä ovea.")
        )
    )
)
