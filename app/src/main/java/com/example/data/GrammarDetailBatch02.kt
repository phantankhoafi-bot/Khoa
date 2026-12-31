package com.example.data

/**
 * Rich Grammar Details — Batch 02 (Formulas #9–#16):
 * Verbityyppi 6, Kieltoverbi ei, Nominatiivi, Genetiivi, Partitiivi (sg/pl), Inessiivi, Elatiivi.
 */
internal val grammarDetailBatch02: Map<String, GrammarFormulaDetail> = mapOf(
    "verbityyppi_6" to GrammarFormulaDetail(
        formulaId = "verbityyppi_6",
        meaningAndUsageVi = """
            **Động từ nhóm 6 (Verbityyppi 6)** kết thúc bằng **-eta / -etä**, phần lớn được tạo từ **tính từ** và mang nghĩa **"trở nên ... hơn / thay đổi trạng thái"**, ví dụ: *vanheta* (già đi), *nuoreta* (trẻ ra), *lämmetä* (ấm lên), *kylmetä* (lạnh đi), *pidetä* (dài ra), *lyhetä* (ngắn lại), *suureta* (to ra), *pienetä* (nhỏ đi), *parata* (khỏe lại — ngoại lệ -ata!), *paeta* (chạy trốn), *vaieta* (im lặng), *kalveta* (tái nhợt).

            **Khi nào dùng:**
            • Mô tả thời tiết, sức khỏe, số liệu tăng giảm, sự thay đổi tự nhiên theo thời gian (rất hay gặp trong tin tức và bài viết YKI B1–B2).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Cắt -ta/-tä cuối và thêm -ne-",
                detailVi = "• *vanhe-ta → vanhe + ne → **vanhene-***\n• *piene-tä → piene + ne → **pienene-***\n• *lyhe-tä → lyhe + ne → **lyhene-***\n• *suure-ta → suure + ne → **suurene-***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Áp dụng K-P-T NGƯỢC (Yếu → Mạnh) cho cả 6 ngôi & phủ định",
                detailVi = "Nhiều động từ nhóm 6 có phụ âm yếu ở nguyên mẫu → nâng mạnh trước -ne-:\n• *lämmetä → läm**p**enen* (mm → mp)\n• *paeta → pa**k**enen* (∅ → k)\n• *vaieta → vai**k**enen* (∅ → k)\n• *pidetä → pi**t**enen* (d → t)\n• *kylmetä → kylmenen* (không K-P-T)\n• *loitota → loi**tt**onen* (t → tt)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Gắn đuôi ngôi & chia phủ định",
                detailVi = "• Gắn 6 đuôi ngôi vào thân **-ne-** (ngôi *hän* kéo dài thành **-nee**; ngôi *he* theo hòa âm **-nevat/-nevät**): *lämpenen, lämpenet, lämpenee, lämpenemme, lämpenette, lämpenevät*.\n• Phủ định hiện tại: **en / et / ei / emme / ette / eivät** + thân **-ne** (vẫn ở bậc mạnh): *en pakene, ei lämpene, eivät pitene*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia 6 ngôi 'lämmetä' (mm→mp) và 'paeta' (∅→k)",
                headers = listOf("Ngôi", "lämmetä (ấm lên)", "paeta (chạy trốn)"),
                rows = listOf(
                    listOf("minä", "lämpenen / en lämpene", "pakenen / en pakene"),
                    listOf("sinä", "lämpenet / et lämpene", "pakenet / et pakene"),
                    listOf("hän", "lämpenee / ei lämpene", "pakenee / ei pakene"),
                    listOf("me", "lämpenemme / emme lämpene", "pakenemme / emme pakene"),
                    listOf("te", "lämpenette / ette lämpene", "pakenette / ette pakene"),
                    listOf("he", "lämpenevät / eivät lämpene", "pakenevat / eivät pakene")
                ),
                footnoteVi = "Ở quá khứ đơn (imperfekti), chữ -e- cuối của -ne- đổi thành -i-: lämpenin, pakenin, vanheni, parani."
            )
        ),
        exceptionsVi = listOf(
            "**parata** (khỏe lại/tốt hơn — từ *paras/parempi*) có đuôi **-ata** nhưng vẫn chia theo Nhóm 6: **paranen, paranee, parani, ei parane**! (Phân biệt với *parantaa* = chữa khỏi cho ai, nhóm 1).",
            "**loitota** (xa dần) và **haparoida** không phải: *loitota → loittonen* (t→tt, đuôi -ota nhưng thuộc Nhóm 6).",
            "Các động từ đuôi -eta/-etä KHÔNG mang nghĩa 'trở nên...' như **ruveta (rupean), kiivetä (kiipeän), hävetä (häpeän), todeta (totean), katketa (katkean), ratketa (ratkean)** thuộc **Nhóm 4**, KHÔNG dùng -ne-!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Ilma **lämpenee** keväällä nopeasti.", "Thời tiết ấm dần lên nhanh chóng vào mùa xuân.", "lämmetä → lämpenee (mm→mp)."),
            GrammarRichExample("Dễ", "Päivä **pitenee** maaliskuussa ja **lyhenee** syksyllä.", "Ban ngày dài ra vào tháng Ba và ngắn lại vào mùa thu.", "pidetä → pitenee (d→t); lyhetä → lyhenee."),
            GrammarRichExample("Trung bình", "Toivottavasti **paranet** pian flunssasta!", "Hy vọng bạn sẽ sớm khỏe lại sau cơn cảm cúm!", "Ngoại lệ parata → paranet."),
            GrammarRichExample("Trung bình", "Kaikki ihmiset **vanhenevat**, mutta mieli ei **vanhene** yhtä nopeasti.", "Mọi người đều già đi, nhưng tâm hồn không già nhanh như vậy.", "vanheta → vanhenevat / ei vanhene."),
            GrammarRichExample("Khó", "Sää ei **kylmene** vielä tällä viikolla, mutta työttömyys **pienenee** hitaasti.", "Thời tiết vẫn chưa lạnh đi trong tuần này, còn tỷ lệ thất nghiệp giảm dần chậm rãi.", "kylmetä → ei kylmene; pienetä → pienenee."),
            GrammarRichExample("Khó", "Lintu **pakenee** heti, jos koira juoksee lähelle, ja metsä **vaikenee**.", "Con chim bay trốn ngay nếu con chó chạy lại gần, và khu rừng trở nên im bặt.", "paeta → pakenee (∅→k); vaieta → vaikenee (∅→k).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Ilma lämmenee keväällä.", "Ilma lämpenee keväällä.", "lämmetä có K-P-T ngược mm → mp khi chia hiện tại và quá khứ."),
            GrammarMistakeItem("Hän rupenee opiskelemaan.", "Hän rupeaa opiskelemaan.", "ruveta là động từ Nhóm 4 (bỏ -t-, v → p), không phải Nhóm 6."),
            GrammarMistakeItem("Päivä pidenee keväällä.", "Päivä pitenee keväällä.", "pidetä có K-P-T ngược d → t thành pitenee (cẩn thận nhầm với động từ 'pitää'!).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Nhóm 6 (-ne-: lämpenee = tự ấm lên) vs. Potentiaali (-ne-: puhunee = có lẽ nói)",
                differenceVi = "Động từ nhóm 6 có dấu hiệu -ne- ngay ở thì HIỆN TẠI bình thường (nói sự thật đang xảy ra), KHÔNG mang nghĩa phỏng đoán! Potentiaali của chính nhóm 6 có hai chữ -nn- (lämmetä → lämmennee = có lẽ sẽ ấm lên).",
                exampleFi = "Ilma **lämpenee**. (Trời ấm lên — hiện tại) ≠ Ilma **lämmennee**. (Trời có lẽ sẽ ấm lên — potentiaali)",
                exampleVi = "Phân biệt -ne- đơn (Nhóm 6 hiện tại) với -nne- đôi (Nhóm 6 potentiaali)."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, các động từ nhóm 6 phổ biến vẫn được dùng tự nhiên (*ilma lämpenee, päivä pitenee, mä paranen*), riêng ngôi *ne* kéo động từ về số ít (*ne pakenee, ne vanhenee*).",
        registerPairs = listOf(
            "He pakenevat myrskyä." to "Ne pakenee myrskyy.",
            "Päivät pitenevät keväällä." to "Päivät pitenee kevääl."
        ),
        memoryTipDetailedVi = "**Mẹo 'Tính từ + trở nên → Nhóm 6 (-ne-)':** Cắt *-ta/-tä*, nhớ nâng K-P-T ngược ở 4 từ cốt lõi: **lämmetä → lämpenee**, **pidetä → pitenee**, **paeta → pakenee**, **vaieta → vaikenee** — cộng thêm 1 ngoại lệ hay dùng: **parata → paranee** (khỏe lại).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia ngôi 'hän' cho 'lämmetä' (ấm lên) và 'parata' (khỏe lại).", "lämpenee / paranee", "lämmetä nâng mm → mp + -nee; parata là ngoại lệ Nhóm 6 → paranee."),
            GrammarSelfCheckItem("2. Chia phủ định ngôi 'minä' cho 'paeta' (chạy trốn).", "minä en pakene", "paeta nâng ∅ → k thành pakene-; phủ định giữ nguyên bậc mạnh (en pakene)."),
            GrammarSelfCheckItem("3. Phân biệt: chia ngôi 'hän' cho 'kiivetä' (leo trèo) và 'vanheta' (già đi).", "hän kiipeää / hän vanhenee", "kiivetä thuộc Nhóm 4 (v→p, bỏ -t-); vanheta thuộc Nhóm 6 (+ -ne-).")
        )
    ),

    "kieltoverbi_ei" to GrammarFormulaDetail(
        formulaId = "kieltoverbi_ei",
        meaningAndUsageVi = """
            Khác với tiếng Anh (*not*) hay tiếng Việt (*không*), từ phủ định **ei** trong tiếng Phần Lan là một **động từ phủ định (kieltoverbi)** chia theo đủ 6 ngôi (**en, et, ei, emme, ette, eivät**). Còn động từ chính đứng sau nó đứng ở dạng **thân phủ định không đổi** cho tất cả các ngôi.

            **Khi nào dùng:**
            • Phủ định mọi câu trần thuật, câu hỏi, mệnh đề phụ ở thì hiện tại (và làm trợ động từ phủ định cho cả quá khứ, hoàn thành, điều kiện, phỏng đoán, bị động).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chia động từ phủ định 'ei' theo chủ ngữ",
                detailVi = "minä **en** | sinä **et** | hän / se **ei** | me **emme** | te **ette** | he / ne **eivät**.\nKhi ngôi *minä, sinä, me, te* rõ từ *en, et, emme, ette*, đại từ chủ ngữ thường có thể lược bỏ: *En tiedä* (= Tôi không biết)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Lấy thân phủ định hiện tại của động từ chính (bằng cách cắt -n của ngôi minä!)",
                detailVi = "Quy tắc vàng đúng 100% cho cả 6 nhóm động từ:\n• Nhóm 1: *puhun → **puhu***, *nukun → **nuku***, *tiedän → **tiedä*** (bậc yếu!)\n• Nhóm 2: *syön → **syö***, *teen → **tee***, *näen → **näe***\n• Nhóm 3: *tulen → **tule***, *olen → **ole***, *kuuntelen → **kuuntele*** (bậc mạnh!)\n• Nhóm 4: *haluan → **halua***, *tapaan → **tapaa***, *tykkään → **tykkää*** (bậc mạnh!)\n• Nhóm 5: *tarvitsen → **tarvitse***\n• Nhóm 6: *lämpenen → **lämpene***, *pakenen → **pakene***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chuyển tân ngữ sang Partitiivi & đổi -kin thành -kaan/-kään",
                detailVi = "Trong câu phủ định, hầu hết tân ngữ đều chuyển sang **Partitiivi** (*Ostan auton → En osta autoa*), và từ *myös / -kin* đổi thành **-kaan/-kään** (*Minäkin tulen → Minäkään en tule*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia động từ phủ định đủ 6 ngôi (với 3 nhóm đại diện)",
                headers = listOf("Ngôi", "Kieltoverbi", "nukkua / olla / tavata"),
                rows = listOf(
                    listOf("minä", "en", "en nuku / en ole / en tapaa"),
                    listOf("sinä", "et", "et nuku / et ole / et tapaa"),
                    listOf("hän", "ei", "ei nuku / ei ole / ei tapaa"),
                    listOf("me", "emme", "emme nuku / emme ole / emme tapaa"),
                    listOf("te", "ette", "ette nuku / ette ole / ette tapaa"),
                    listOf("he", "eivät", "eivät nuku / eivät ole / eivät tapaa")
                ),
                footnoteVi = "Khi đặt câu hỏi phủ định, gắn -ko/-kö trực tiếp vào động từ phủ định: Enkö? Etkö? Eikö? Emmekö? Ettekö? Eivätkö?"
            )
        ),
        exceptionsVi = listOf(
            "Ở **câu mệnh lệnh (imperatiivi)**, KHÔNG dùng *ei* mà dùng **älä** (ngôi *sinä*) và **älkää** (ngôi *te*): *Älä mene!*, *Älkää unohtako!*",
            "Với cấu trúc sở hữu (*Minulla on*), câu tồn tại (*Huoneessa on*) và cấu trúc bắt buộc (*Minun täytyy*), động từ phủ định luôn là **ei** ngôi 3 số ít: *Minulla ei ole aikaa*, *Huoneessa ei ole ketään*, *Minun ei tarvitse mennä*.",
            "Khi nối 'và không', gộp *ja + ei* thành **enkä, etkä, eikä, emmekä, ettekä, eivätkä**: *En juo kahvia enkä teetä*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**En puhu** vielä sujuvasti, mutta ymmärrän paljon.", "Tôi chưa nói trôi chảy, nhưng tôi hiểu nhiều.", "minä → en + puhu."),
            GrammarRichExample("Dễ", "Hän **ei ole** kotona tänään.", "Hôm nay anh ấy không ở nhà.", "olla: phủ định là ei ole (không phải *ei on*)."),
            GrammarRichExample("Trung bình", "Me **emme nuku** myöhään arkisin.", "Chúng tôi không ngủ muộn vào ngày thường.", "nukkua hạ K-P-T thuận: emme nuku."),
            GrammarRichExample("Trung bình", "**Etkö halua** kahvia? — Kiitos, **en juo** kahvia illalla.", "Bạn không muốn cà phê à? — Cảm ơn, buổi tối tôi không uống cà phê.", "Câu hỏi phủ định: et + -kö = etkö."),
            GrammarRichExample("Khó", "He **eivät tunne** tätä kaupunkia **eivätkä tiedä**, missä asema on.", "Họ không quen thành phố này và cũng không biết nhà ga ở đâu.", "tuntea → tunne (nt→nn); eivätkä = ja eivät; tietää → tiedä."),
            GrammarRichExample("Khó", "Lapset **eivät kuuntele** aina neuvoja, vaikka vanhemmat **eivät halua** heille mitään pahaa.", "Lũ trẻ không phải lúc nào cũng nghe lời khuyên, mặc dù cha mẹ không muốn điều gì xấu cho chúng.", "kuunnella giữ bậc mạnh (eivät kuuntele); tân ngữ partitiivi (mitään pahaa).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän ei nukkuu / He eivät menevät.", "Hän ei nuku / He eivät mene.", "Động từ đứng sau ei KHÔNG chia ngôi; chỉ lấy thân ngôi minä bỏ -n."),
            GrammarMistakeItem("Hän ei on töissä.", "Hän ei ole töissä.", "Phủ định của olla luôn dùng thân 'ole' (en ole, ei ole, eivät ole), không bao giờ dùng 'on'."),
            GrammarMistakeItem("En osta kirjan.", "En osta kirjaa.", "Tân ngữ trong câu phủ định bắt buộc chuyển sang Partitiivi (kirjaa).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Phủ định hiện tại (ei + thân hiện tại) vs. Phủ định quá khứ (ei + -nut/-neet)",
                differenceVi = "Hiện tại dùng thân minä bỏ -n (hän ei mene, he eivät mene); quá khứ đơn dùng phân từ -nut/-nyt (số ít) và -neet (số nhiều): hän ei mennyt, he eivät menneet.",
                exampleFi = "Hän **ei mene** tänään. (hiện tại) ≠ Hän **ei mennyt** eilen. (quá khứ)",
                exampleVi = "Không bao giờ ghép *ei + imperfekti khẳng định* (sai: *ei meni*)."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, ngôi *me* phủ định bằng **me ei + bị động phủ định** (*me ei mennä, me ei puhuta*), ngôi *he* dùng **ne ei + thân ngắn** (*ne ei tuu, ne ei tiiä*), còn *ei ole* rút gọn thành **ei oo**, *eikö* thành **eiks**.",
        registerPairs = listOf(
            "Me emme mene tänään." to "Me ei mennä tänään.",
            "He eivät tiedä sitä." to "Ne ei tiiä sitä.",
            "Eikö hän ole kotona?" to "Eiks se oo kotona?"
        ),
        memoryTipDetailedVi = "**Công thức 1 bước duy nhất cho mọi phủ định hiện tại:** Hãy nghĩ ngay dạng **minä** khẳng định rồi **xóa chữ -n cuối cùng** — đó chính là động từ đứng sau *en, et, ei, emme, ette, eivät*! VD: *olen → ei ole*, *nukun → ei nuku*, *tapaan → ei tapaa*, *tarvitsen → ei tarvitse*.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chuyển sang phủ định: 'Hän lukee kirjan.' (Anh ấy đọc cuốn sách.)", "Hän ei lue kirjaa.", "lukea → thân yếu lue; tân ngữ kirjan chuyển sang partitiivi kirjaa."),
            GrammarSelfCheckItem("2. Chuyển sang phủ định: 'He ovat kotona.' (Họ ở nhà.)", "He eivät ole kotona.", "Phủ định ngôi he của olla là eivät ole."),
            GrammarSelfCheckItem("3. Chuyển sang phủ định: 'Me kuuntelemme musiikkia.' (Chúng tôi nghe nhạc.)", "Me emme kuuntele musiikkia.", "kuunnella (nhóm 3) giữ bậc mạnh kuuntele sau emme.")
        )
    ),

    "nominatiivi_yksikko_monikko" to GrammarFormulaDetail(
        formulaId = "nominatiivi_yksikko_monikko",
        meaningAndUsageVi = """
            **Nominatiivi (Danh cách)** là dạng cơ bản nhất của danh từ, tính từ và đại từ — chính là dạng tra trong từ điển ở số ít, và có đuôi **-t** (**t-monikko**) ở số nhiều.

            **Khi nào dùng:**
            • Làm **chủ ngữ** của câu xác định (*Kissa nukkuu. Kissat nukkuvat.*).
            • Làm **bổ ngữ (predikatiivi)** sau động từ *olla* khi miêu tả vật đếm được xác định (*Tämä on talo. Nämä ovat uudet kengät.*).
            • Làm **tân ngữ toàn phần số nhiều** (*Ostin uudet kengät*) hoặc **tân ngữ toàn phần số ít** sau mệnh lệnh, bị động, cấu trúc *täytyy* (*Osta lippu! Minun täytyy ostaa lippu.*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Số ít Nominatiivi = Dạng nguyên gốc từ điển",
                detailVi = "Không thêm đuôi nào cả: *talo, pankki, kauppa, nainen, huone, uusi, puhelin*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Số nhiều Nominatiivi (t-monikko) = Thân Genetiivi + -t",
                detailVi = "Mẹo bất bại: chỉ cần biết dạng **Genetiivi (-n)** rồi **đổi chữ -n cuối thành -t** là ra chính xác 100% Nominatiivi số nhiều (đã đúng sẵn mọi quy tắc K-P-T và biến đổi thân từ!):\n• *talo → talon → **talot***\n• *pankki → pankin → **pankit*** (K-P-T thuận kk → k)\n• *kauppa → kaupan → **kaupat*** (pp → p)\n• *nainen → naisen → **naiset*** (-nen → -se-)\n• *huone → huoneen → **huoneet*** (-e → -ee-)\n• *osoite → osoitteen → **osoitteet*** (K-P-T ngược t → tt)\n• *uusi → uuden → **uudet*** (-si → -de-)\n• *puhelin → puhelimen → **puhelimet*** (-in → -ime-)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đồng dạng tính từ & động từ với chủ ngữ số nhiều",
                detailVi = "Khi chủ ngữ là Nominatiivi số nhiều, cả tính từ đứng trước lẫn động từ đều chia số nhiều: *Uude**t** kaupa**t** **ovat** auki* (Các cửa hàng mới đang mở cửa)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng số ít → Genetiivi → Số nhiều Nominatiivi (-t) theo nhóm từ",
                headers = listOf("Nhóm từ", "Số ít (Nom.)", "Số nhiều (Nom. -t)"),
                rows = listOf(
                    listOf("Nguyên âm thường", "talo, kirja", "talot, kirjat"),
                    listOf("K-P-T thuận", "pankki, kauppa, katu", "pankit, kaupat, kadut"),
                    listOf("Đuôi -i cũ / -si", "ovi, Suomi, uusi, vesi", "ovet, (—), uudet, vedet"),
                    listOf("Đuôi -nen", "nainen, ihminen", "naiset, ihmiset"),
                    listOf("Đuôi -e (K-P-T ngược)", "huone, osoite, vaate", "huoneet, osoitteet, vaatteet"),
                    listOf("Đuôi -as/-in/-us", "asiakas, puhelin, kysymys", "asiakkaat, puhelimet, kysymykset")
                ),
                footnoteVi = "Một số danh từ chỉ cặp/bộ luôn dùng số nhiều -t ngay cả khi chỉ 1 chiếc: housut (quần), sakset (kéo), silmälasit (kính mắt), kasvot (khuôn mặt), häät (đám cưới)."
            )
        ),
        exceptionsVi = listOf(
            "**lapsi** (đứa trẻ) → **lapset**; **mies** (đàn ông) → **miehet**; **veli** (anh/em trai) → **veljet**; **kevät** (mùa xuân) → **keväät**; **tytär** (con gái) → **tyttäret**.",
            "Các từ chỉ cặp đồ vật (**pluraalisanat**) luôn ở số nhiều *-t*: *housut, farkut, sakset, silmälasit, avaimet* (chùm chìa khóa), *syntymäpäivät* (sinh nhật) → động từ đi kèm chia số nhiều (*Silmälasit ovat pöydällä*).",
            "KHÔNG dùng số nhiều *-t* sau **số đếm ≥ 2** (*kaksi taloa*, không phải *kaksi talot*) hay sau **paljon** (*paljon ihmisiä*, không phải *paljon ihmiset*)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Kaupat** ovat auki tänään kello yhdeksään.", "Các cửa hàng hôm nay mở cửa đến 9 giờ.", "kauppa → kaupat (pp→p)."),
            GrammarRichExample("Dễ", "**Lapset** leikkivät pihalla.", "Lũ trẻ đang chơi ngoài sân.", "lapsi → lapset (bất quy tắc)."),
            GrammarRichExample("Trung bình", "**Uudet naapurit** ovat todella ystävällisiä.", "Những người hàng xóm mới rất thân thiện.", "uusi → uudet; naapuri → naapurit."),
            GrammarRichExample("Trung bình", "Minun **silmälasini** ja **avaimet** ovat pöydällä.", "Kính mắt của tôi và chìa khóa đang ở trên bàn.", "silmälasit là từ luôn số nhiều (khi gắn -ni thì -t bị nuốt!)."),
            GrammarRichExample("Khó", "Ostin alennusmyynnistä lämpimät **vaatteet** ja uudet **kengät**.", "Tôi đã mua quần áo ấm và đôi giày mới trong đợt giảm giá.", "Tân ngữ toàn phần số nhiều dùng -t (vaatteet, kengät: nk→ng)."),
            GrammarRichExample("Khó", "Kaikki **asiakkaat** saavat **liput** ja tarkat **ohjeet** sähköpostitse.", "Tất cả khách hàng đều nhận được vé và hướng dẫn chi tiết qua email.", "asiakas → asiakkaat (k→kk); lippu → liput (pp→p); ohje → ohjeet.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Kauppat ja pankkit ovat kiinni.", "Kaupat ja pankit ovat kiinni.", "Đuôi -t đóng âm tiết cuối nên bắt buộc hạ K-P-T thuận: pp → p, kk → k."),
            GrammarMistakeItem("Minulla on kaksi kissat.", "Minulla on kaksi kissaa.", "Sau số đếm từ 2 trở lên KHÔNG dùng số nhiều -t mà phải dùng Partitiivi số ít (kissaa)."),
            GrammarMistakeItem("Paljon ihmiset asuvat täällä.", "Paljon ihmisiä asuu täällä.", "Sau paljon dùng Partitiivi số nhiều (ihmisiä) và động từ chia số ít (asuu).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Nominatiivi số nhiều (-t) vs. Partitiivi số nhiều (-ia/-ja/-ita)",
                differenceVi = "Nominatiivi -t chỉ toàn bộ tập hợp hoặc đối tượng xác định ('những cái bàn đó, tất cả sinh viên'). Partitiivi số nhiều chỉ một số lượng không xác định ('có vài/nhiều sinh viên').",
                exampleFi = "**Opiskelijat** ovat luokassa. (Các sinh viên [đã biết] ở trong lớp) ≠ Luokassa on **opiskelijoita**. (Trong lớp có [một số] sinh viên)",
                exampleVi = "Câu tồn tại luôn ưu tiên Partitiivi số nhiều."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, số nhiều *-t* vẫn giữ nguyên ở danh từ (*kaupat, lapset, kengät*), nhưng động từ đi kèm chủ ngữ số nhiều thường kéo về số ít (*Kaupat on auki, Lapset leikkii pihalla*).",
        registerPairs = listOf(
            "Kaupat ovat auki." to "Kaupat on auki.",
            "Nämä kengät ovat uudet." to "Nää kengät on uudet.",
            "Lapset nukkuvat jo." to "Lapset nukkuu jo."
        ),
        memoryTipDetailedVi = "**Quy tắc đổi 1 chữ 'N → T':** Đừng học thuộc 2 bảng riêng cho Genetiivi và số nhiều Nominatiivi! Hễ biết Genetiivi (*pankin, uuden, osoitteen, miehen, lapsen*), thay **-n → -t** là ra ngay Nominatiivi số nhiều (*pankit, uudet, osoitteet, miehet, lapset*)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chuyển sang Nominatiivi số nhiều: 'kenkä' (giày) và 'kukka' (hoa).", "kengät / kukat", "Áp dụng K-P-T thuận: nk → ng (kengät), kk → k (kukat)."),
            GrammarSelfCheckItem("2. Chuyển sang Nominatiivi số nhiều: 'uusi huone' (căn phòng mới).", "uudet huoneet", "uusi → uudet (-si → -de-); huone → huoneet (-e → -ee-)."),
            GrammarSelfCheckItem("3. Chuyển sang Nominatiivi số nhiều: 'rikas asiakas' (khách hàng giàu có).", "rikkaat asiakkaat", "Cả hai đều có K-P-T ngược k → kk và kéo dài -aa-.")
        )
    ),

    "genetiivi_omistus" to GrammarFormulaDetail(
        formulaId = "genetiivi_omistus",
        correctedCommonMistakeVi = "❌ kirja opiskelijan / jälkeen työn → ✅ opiskelijan kirja / työn jälkeen (Genetiivi đứng TRƯỚC danh từ chính và TRƯỚC hậu giới từ).",
        meaningAndUsageVi = """
            **Genetiivi (Sở hữu cách: -n ở số ít; -en/-den/-tten/-ten ở số nhiều)** là một trong 3 cách quan trọng nhất tiếng Phần Lan. Ngoài nghĩa sở hữu ("của..."), Genetiivi còn xuất hiện trong hàng loạt cấu trúc cốt lõi.

            **Khi nào dùng:**
            • Chỉ sở hữu hoặc quan hệ thuộc về — luôn đứng **TRƯỚC** danh từ chính (*Suomen lippu, äidin auto*).
            • Đứng trước hầu hết **hậu giới từ** (*ystävän kanssa, työn jälkeen, pöydän alla, talon edessä*).
            • Làm chủ ngữ của cấu trúc bắt buộc (**Minun** täytyy mennä, **Liisan** pitää opiskella).
            • Làm dạng của **tân ngữ toàn phần số ít** trong câu khẳng định có chủ ngữ (*Luin **kirjan***).
            • Làm chủ ngữ tác nhân trong phân từ tác nhân & cấu trúc tường thuật (**äidin** leipoma pulla, tiedän **hänen** tulevan).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Genetiivi số ít = Thân nguyên âm (có K-P-T) + -n",
                detailVi = "• Từ K-P-T thuận: hạ bậc yếu + **-n** (*pankki → pankin*, *katto → katon*, *katu → kadun*, *Helsinki → Helsingin*).\n• Từ K-P-T ngược: nâng bậc mạnh + **-n** (*osoite → osoitteen*, *rikas → rikkaan*, *puhelin → puhelimen*).\n• Đuôi *-nen → -sen* (*nainen → naisen*); *-si → -den* (*uusi → uuden*, *vesi → veden*); *-i* cũ → *-en* (*Suomi → Suomen*, *ovi → oven*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Genetiivi số nhiều (Monikon genetiivi: -en / -den / -tten / -ten)",
                detailVi = "• **Từ có thân số nhiều -i- ngắn** (sau 1 phụ âm): thêm **-en** (*talo → talojen*, *kirja → kirjojen*, *pankki → pankkien*, *kissa → kissojen*).\n• **Từ dài hoặc đuôi nguyên âm dài/đôi** (Partitiivi số nhiều kết thúc bằng **-ita/-itä**): đổi *-ta/-tä* thành **-den** (hoặc **-tten**): *maa → maiden*, *huone → huoneiden*, *opiskelija → opiskelijoiden*, *rikas → rikkaiden*.\n• **Từ kết thúc bằng phụ âm** (Partitiivi số ít kết thúc bằng **-ta/-tä**): thêm **-ten** vào thân phụ âm: *nainen → naisten*, *ihminen → ihmisten*, *lapsi → lasten*, *mies → miesten*, *suuri → suurten* (hoặc *suurien*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đồng dạng trong cụm danh từ",
                detailVi = "Mọi tính từ và đại từ đứng trước danh từ ở Genetiivi đều phải chia Genetiivi cùng số: *tämän uuden talon ovi* (cửa của ngôi nhà mới này); *näiden uusien talojen ovet* (cửa của những ngôi nhà mới này)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Genetiivi số ít & số nhiều theo nhóm từ tiêu biểu",
                headers = listOf("Nom. số ít", "Gen. số ít (-n)", "Gen. số nhiều"),
                rows = listOf(
                    listOf("talo (nhà)", "talon", "talojen"),
                    listOf("pankki (ngân hàng)", "pankin", "pankkien"),
                    listOf("kauppa (cửa hàng)", "kaupan", "kauppojen"),
                    listOf("nainen (phụ nữ)", "naisen", "naisten"),
                    listOf("lapsi (trẻ em)", "lapsen", "lasten"),
                    listOf("huone (phòng)", "huoneen", "huoneiden"),
                    listOf("opiskelija (SV)", "opiskelijan", "opiskelijoiden"),
                    listOf("uusi (mới)", "uuden", "uusien")
                ),
                footnoteVi = "Đại từ nhân xưng ở Genetiivi: minun, sinun, hänen, meidän, teidän, heidän (văn nói: mun, sun, sen, meidän, teidän, niiden)."
            )
        ),
        exceptionsVi = listOf(
            "Đại từ chỉ định ở Genetiivi: *tämä → **tämän*** / *nämä → **näiden***; *tuo → **tuon*** / *nuo → **noiden***; *se → **sen*** / *ne → **niiden***.",
            "Một số từ có 2 dạng Genetiivi số nhiều hợp chuẩn: *omena → omenoiden / omenien*, *kaupunki → kaupunkien*, *suuri → suurten / suurien*, *kieli → kielten / kielien*.",
            "Khi gắn hậu tố sở hữu (*-ni, -si, -nsa...*) vào danh từ ở Genetiivi số ít, chữ **-n** bị nuốt mất (*ystäväni nimi* = tên của bạn tôi, KHÔNG viết *ystävänni*!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Suomen** kesä on lyhyt mutta valoisa.", "Mùa hè của Phần Lan ngắn nhưng rất sáng.", "Suomi (-i cũ) → Suomen."),
            GrammarRichExample("Dễ", "Tulen kotiin **työn** jälkeen.", "Tôi về nhà sau giờ làm.", "Đứng trước hậu giới từ jälkeen."),
            GrammarRichExample("Trung bình", "**Äidin** uusi auto on **talon** edessä.", "Chiếc xe mới của mẹ ở trước nhà.", "äiti → äidin (t→d); talo → talon + edessä."),
            GrammarRichExample("Trung bình", "**Minun** täytyy lukea tämän **kirjan** viimeinen luku.", "Tôi phải đọc chương cuối của cuốn sách này.", "Chủ ngữ täytyy (minun) + cụm đồng dạng (tämän kirjan)."),
            GrammarRichExample("Khó", "**Lasten** ja **nuorten** harrastukset ovat tärkeitä **kaupungin** kehitykselle.", "Các hoạt động ngoại khóa của trẻ em và thanh thiếu niên rất quan trọng cho sự phát triển của thành phố.", "Gen. số nhiều: lasten, nuorten; Gen. số ít: kaupungin (nk→ng)."),
            GrammarRichExample("Khó", "**Opiskelijoiden** palautteen ansiosta **huoneiden** ja **luokkien** varustelu parani.", "Nhờ phản hồi của các sinh viên, trang thiết bị của các phòng và lớp học đã được cải thiện.", "Gen. số nhiều: opiskelijoiden, huoneiden, luokkien (kk giữ mạnh ở số nhiều -ien!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Kirja opiskelijan / jälkeen työn.", "Opiskelijan kirja / työn jälkeen.", "Trong tiếng Phần Lan, từ ở Genetiivi luôn đứng TRƯỚC danh từ chính và TRƯỚC hậu giới từ."),
            GrammarMistakeItem("Pankkin osoite on muuttunut.", "Pankin osoite on muuttunut.", "Genetiivi số ít (-n) đóng âm tiết nên áp dụng K-P-T thuận: pankki → pankin."),
            GrammarMistakeItem("Minun ystävänni auto.", "Minun ystäväni auto.", "Khi gắn hậu tố sở hữu (-ni, -si...) sau Genetiivi, chữ -n của Genetiivi biến mất (ystävä + ni).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Genetiivi số nhiều (-ien/-iden/-ten) vs. Genetiivi số ít (-n)",
                differenceVi = "Genetiivi số ít có K-P-T thuận (pankin, kaupan); nhưng Genetiivi số nhiều đuôi -ien giữ BẬC MẠNH (pankkien, luokkien, kauppojen)!",
                exampleFi = "Yhden **pankin** asiakas ≠ Monien **pankkien** asiakkaat",
                exampleVi = "Chú ý K-P-T không hạ ở pankkien, kauppojen."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Genetiivi của danh từ vẫn giữ nguyên *-n* (*Suomen, äidin, kaupan*), nhưng đại từ sở hữu rút gọn thành **mun, sun, sen, meidän/meijän, teidän/teijän, niiden/niitten**, và bỏ hậu tố sở hữu ở danh từ theo sau (*mun kirja*).",
        registerPairs = listOf(
            "Minun ystäväni auto" to "Mun kaverin auto",
            "Hänen nimensä on Mikko." to "Sen nimi on Mikko.",
            "Opiskelijoiden kirjat" to "Opiskelijoitten kirjat"
        ),
        memoryTipDetailedVi = "**Mẹo 'Genetiivi là chìa khóa mở 8 cách':** Biết được Genetiivi số ít (*pankin, uuden, osoitteen, naisen*) là bạn có ngay thân cho 7 cách khác (**-t, -ssa, -sta, -lla, -lta, -lle, -ksi**) — chỉ cần thay **-n** bằng đuôi cách mong muốn!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Genetiivi số ít cho 'uusi kaupunki' (thành phố mới).", "uuden kaupungin", "uusi → uuden (-si → -de-); kaupunki → kaupungin (nk → ng)."),
            GrammarSelfCheckItem("2. Chia Genetiivi số nhiều cho 'lapsi' (trẻ em) và 'huone' (phòng).", "lasten / huoneiden", "lapsi dùng đuôi -ten (lasten); huone dùng đuôi -iden (huoneiden)."),
            GrammarSelfCheckItem("3. Dịch sang tiếng Phần Lan: 'trước cửa hàng của mẹ'.", "äidin kaupan edessä", "äiti → äidin, kauppa → kaupan, đặt trước hậu giới từ edessä.")
        )
    ),

    "partitiivi_yksikko" to GrammarFormulaDetail(
        formulaId = "partitiivi_yksikko",
        meaningAndUsageVi = """
            **Partitiivi số ít (Bộ phận cách số ít: -a/-ä, -ta/-tä, -tta/-ttä)** là nét đặc trưng nổi tiếng nhất của tiếng Phần Lan, dùng để chỉ một **phần chưa trọn vẹn, số lượng không đếm được, hành động chưa kết thúc hoặc phủ định**.

            **Khi nào dùng:**
            • Danh từ chất liệu, trừu tượng, không đếm được (*Juon **kahvia** ja **vettä***; *Minulla on **aikaa***).
            • Sau **số đếm ≥ 2** và các từ chỉ lượng như *monta, puoli, pari* (*kaksi **kissaa**, viisi **euroa**, monta **päivää***).
            • Tân ngữ của **câu phủ định** (*En osta **autoa***; *Minulla ei ole **koiraa***).
            • Tân ngữ của hành động đang diễn ra/chưa xong (*Luen **kirjaa***) hoặc động từ đòi Partitiivi (*rakastaa, auttaa, odottaa, etsiä, pelätä, katsoa, opiskella*).
            • Sau tiền giới từ (*ilman **sokeria**, ennen **kokousta**, keskellä **kaupunkia***).
            • Lời chúc ngắn: *Hyvää **huomenta**, hyvää **viikonloppua**, onnea!*
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn 1 trong 3 đuôi (-a/-ä, -ta/-tä, -tta/-ttä) theo kết thúc từ gốc",
                detailVi = "• **1 nguyên âm ngắn** (trừ -e và -i cũ): cộng **-a / -ä** (*talo → taloa, kirja → kirjaa, pankki → pankkia, katu → katua, kylä → kylää*).\n• **2 nguyên âm giống/khác nhau (1 âm tiết hoặc nguyên âm dài/đôi) HOẶC kết thúc bằng phụ âm**: cộng **-ta / -tä** (*maa → maata, tie → tietä, työ → työtä, puhelin → puhelinta, rikas → rikasta, mies → miestä*).\n• **Đuôi -e**: cộng **-tta / -ttä** (*huone → huonetta, osoite → osoitetta, vaate → vaatetta, perhe → perhettä*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Xử lý các nhóm đuôi đặc biệt (-nen, -i cũ, -si)",
                detailVi = "• **-nen → -sta / -stä:** *nainen → naista, ihminen → ihmistä, suomalainen → suomalaista, kysyminen → kysymistä*.\n• **-i cũ** (từ gốc Phần Lan): đổi *-i → -e* + **-a/-ä** (*ovi → ovea, Suomi → Suomea, järvi → järveä*), HOẶC nếu trước *-i* là *l, n, r, s* thì bỏ *-i* + **-ta/-tä** (*kieli → kieltä, pieni → pientä, suuri → suurta, lapsi → lasta, meri → merta, veri → verta*!).\n• **-si → -tta / -ttä:** *uusi → uutta, vesi → vettä, käsi → kättä, vuosi → vuotta, kuukausi → kuukautta*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · NHỚ: Partitiivi số ít KHÔNG bao giờ áp dụng K-P-T thuận hay ngược!",
                detailVi = "Dạng gốc giữ nguyên 100% bậc phụ âm từ điển: *pankki → pank**k**ia* (giữ kk), *kauppa → kaup**p**aa* (giữ pp), *osoite → osoi**t**etta* (giữ t yếu), *rikas → ri**k**asta* (giữ k yếu)!"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Partitiivi số ít theo 8 nhóm danh từ/tính từ cốt lõi",
                headers = listOf("Nhóm kết thúc", "Đuôi", "Ví dụ (Nom. → Part. số ít)"),
                rows = listOf(
                    listOf("1 nguyên âm ngắn", "-a / -ä", "talo → taloa, pankki → pankkia"),
                    listOf("2 nguyên âm (1 âm tiết)", "-ta / -tä", "maa → maata, yö → yötä, tee → teetä"),
                    listOf("Kết thúc bằng phụ âm", "-ta / -tä", "puhelin → puhelinta, rikas → rikasta"),
                    listOf("Đuôi -e", "-tta / -ttä", "huone → huonetta, osoite → osoitetta"),
                    listOf("Đuôi -nen", "-sta / -stä", "nainen → naista, ihminen → ihmistä"),
                    listOf("Đuôi -i cũ (thân e)", "-ea / -eä", "ovi → ovea, järvi → järveä, Suomi → Suomea"),
                    listOf("Đuôi -li/-ni/-ri", "-ta / -tä", "kieli → kieltä, pieni → pientä, suuri → suurta"),
                    listOf("Đuôi -si (uusi/vesi)", "-tta / -ttä", "uusi → uutta, vesi → vettä, vuosi → vuotta")
                ),
                footnoteVi = "Đại từ nhân xưng ở Partitiivi: minua, sinua, häntä, meitä, teitä, heitä."
            )
        ),
        exceptionsVi = listOf(
            "**lumi → lunta** (tuyết: m → n trước -ta); **lapsi → lasta** (rụng p); **veitsi → veistä** (con dao); **yksi → yhtä**, **kaksi → kahta**.",
            "**meri → merta** và **veri → verta**: chỉ chứa e, i nhưng lại dùng **-ta** (hòa âm nguyên âm sau) do di tích lịch sử!",
            "Từ 2 âm tiết kết thúc bằng **-ea/-eä, -ia/-iä, -oa/-öä** dùng **-a/-ä** (đôi khi có thể dùng -ta/-tä ở văn học/một số từ như *korkea → korkeaa / korkeata*, nhưng dạng chuẩn hiện đại ngắn gọn hơn là **korkeaa, vaikeaa, nopeaa, vihreää**)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Juon aamulla **kahvia** ja kylmää **vettä**.", "Buổi sáng tôi uống cà phê và nước lạnh.", "kahvi → kahvia; vesi → vettä."),
            GrammarRichExample("Dễ", "Minulla on kaksi **kissaa** ja kolme **huonetta**.", "Tôi có hai con mèo và ba căn phòng.", "Sau số ≥ 2 dùng partitiivi số ít; huone → huonetta."),
            GrammarRichExample("Trung bình", "En ymmärrä tätä **sanaa** enkä tunne tuota **naista**.", "Tôi không hiểu từ này và cũng không quen người phụ nữ kia.", "Phủ định + tân ngữ partitiivi; nainen → naista."),
            GrammarRichExample("Trung bình", "Opiskelen **suomen kieltä** jo toista **vuotta**.", "Tôi đã học tiếng Phần Lan sang năm thứ hai rồi.", "kieli → kieltä; vuosi → vuotta."),
            GrammarRichExample("Khó", "Etsin **uutta asuntoa**, jossa olisi **suurta parveketta** vastaava tila.", "Tôi đang tìm một căn hộ mới có không gian tương đương một ban công lớn.", "uusi → uutta; suuri → suurta; parveke → parveketta (giữ k yếu!)."),
            GrammarRichExample("Khó", "Ulkona sataa **lunta**, joten juon teetä ilman **sokeria** ennen **kokousta**.", "Ngoài trời đang rơi tuyết nên tôi uống trà không đường trước cuộc họp.", "lumi → lunta; ilman + partitiivi; kokous → kokousta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Minulla on kolme autot / kolme autoja.", "Minulla on kolme autoa.", "Sau số đếm ≥ 2 luôn dùng Partitiivi SỐ ÍT (autoa), tuyệt đối không dùng số nhiều."),
            GrammarMistakeItem("Etsin uuden pankia.", "Etsin uutta pankkia.", "Partitiivi số ít KHÔNG hạ K-P-T (pankki → pankkia) và uusi → uutta."),
            GrammarMistakeItem("Hän puhuu hyvin suomikieli.", "Hän puhuu hyvin suomen kieltä.", "Động từ puhua (nói ngôn ngữ) dùng Partitiivi (suomea / suomen kieltä).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Partitiivi (-a/-ta) vs. Genetiivi (-n) ở tân ngữ",
                differenceVi = "Partitiivi diễn tả hành động ĐANG làm/chưa xong, một phần, hoặc câu phủ định. Genetiivi (-n) diễn tả hành động ĐÃ/SẼ LÀM XONG TRỌN VẸN 100% trong câu khẳng định.",
                exampleFi = "Luen **kirjaa**. (Tôi đang đọc sách) ≠ Luen **kirjan**. (Tôi đọc hết cuốn sách)",
                exampleVi = "Thấy 'ei' thì 99% chọn Partitiivi."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Partitiivi số ít của từ đuôi *-ea/-oa/-ia* hay đồng hóa nguyên âm cuối (*kahvii = kahvia, maitoo = maitoa, vaikeeta/vaikeet = vaikeaa*), còn đại từ rút gọn thành **mua, sua, sitä, meitä, teitä, niitä**.",
        registerPairs = listOf(
            "Haluatko kahvia tai maitoa?" to "Haluuks sä kahvii vai maitoo?",
            "Minä rakastan sinua." to "Mä rakastan sua.",
            "Minulla ei ole aikaa." to "Mul ei oo aikaa."
        ),
        memoryTipDetailedVi = "**Mẹo 'Partitiivi số ít = Không đụng K-P-T':** Cứ giữ nguyên xương sống của dạng từ điển rồi gắn đúng 1 trong 3 đuôi: **-a/-ä** (1 nguyên âm), **-ta/-tä** (2 nguyên âm/phụ âm), **-tta/-ttä** (đuôi *-e* và *-si*). Nhớ thêm *-nen → -sta/-stä* và *lumi → lunta*.",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Partitiivi số ít cho 'uusi puhelin' (điện thoại mới).", "uutta puhelinta", "uusi → uutta (-si → -tta); puhelin kết thúc bằng phụ âm → + -ta (puhelinta)."),
            GrammarSelfCheckItem("2. Chia Partitiivi số ít cho 'vaikea kysymys' (câu hỏi khó).", "vaikeaa kysymystä", "vaikea + -a → vaikeaa; kysymys kết thúc bằng s → + -tä (kysymystä)."),
            GrammarSelfCheckItem("3. Điền dạng đúng: 'Minulla on viisi ____ (suomalainen ystävä).'", "suomalaista ystävää", "Sau số 5 dùng Partitiivi số ít: -nen → -sta (suomalaista), ystävä + -ä → ystävää.")
        )
    ),

    "partitiivi_monikko" to GrammarFormulaDetail(
        formulaId = "partitiivi_monikko",
        meaningAndUsageVi = """
            **Partitiivi số nhiều (Monikon partitiivi: -ia/-iä, -ja/-jä, -ita/-itä)** là dạng số nhiều phổ biến bậc nhất trong tiếng Phần Lan, dùng cho hầu hết các cụm số lượng không xác định, câu tồn tại số nhiều và câu phủ định số nhiều.

            **Khi nào dùng:**
            • Sau từ chỉ số lượng không cụ thể: *paljon, vähän, useita, monia, joitakin, kaikenlaisia* (*paljon **järviä**, vähän **aikaa**, useita **kirjoja***).
            • Trong **câu tồn tại số nhiều** (*Pöydällä on **omenoita***; *Suomessa on **metsiä***).
            • Tân ngữ số nhiều trong **câu phủ định**, câu chưa hoàn tất, hoặc với động từ Partitiivi (*En tunne uusia **naapureita***; *Autan **ystäviä***).
            • Bổ ngữ tính từ miêu tả chủ ngữ số nhiều (*Lapset ovat **iloisia***; *Nämä kengät ovat **mukavia***).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Biến đổi nguyên âm cuối thân trước dấu hiệu số nhiều -i-",
                detailVi = "• **-o, -ö, -u, -y**: giữ nguyên + **-ja/-jä** (*talo → taloja, katu → katuja, tyttö → tyttöjä*).\n• **-a (2 âm tiết)**: nếu nguyên âm đầu là **a, e, i** → đổi *-a → -o-* + **-ja** (*kirja → kirjoja, kala → kaloja, kissa → kissoja*); nếu nguyên âm đầu là **o, u** → rụng *-a* + **-ia** (*koira → koiria, kukka → kukkia, muna → munia*!).\n• **-ä, -e, -i cũ**: rụng nguyên âm cuối + **-iä/-ia** (*päivä → päiviä, kylä → kyliä, ovi → ovia, lapsi → lapsia, nainen → naisia*).\n• **-i mới (pankki, bussi)**: đổi *-i → -e-* + **-ja/-jä** (*pankki → pankkeja, bussi → busseja, tunti → tunteja*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Chọn đuôi -ita/-itä cho từ dài (≥ 3 âm tiết), từ đuôi nguyên âm dài/đôi, và đuôi -e/-as/-is",
                detailVi = "• 1 âm tiết nguyên âm đôi/dài: bỏ 1 nguyên âm + **-ita/-itä** (*maa → maita, tie → teitä, työ → töitä, yö → öitä*).\n• Từ đuôi **-e** (*huone → huoneita, osoite → osoitteita, vaate → vaatteita* — K-P-T ngược lên MẠNH!).\n• Từ đuôi **-as/-äs** (*asiakas → asiakkaita, rikas → rikkaita* — K-P-T ngược!).\n• Từ ≥ 3 âm tiết đuôi *-ja/-jä, -la/-lä, -na/-nä, -ra/-rä*: *opiskelija → opiskelijoita, ravintola → ravintoloita, omena → omenoita, peruna → perunoita*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Kiểm tra K-P-T ở Partitiivi số nhiều",
                detailVi = "• Từ K-P-T thuận: **KHÔNG hạ bậc** (giữ MẠNH!): *kukka → kuk**k**ia, kauppa → kaup**p**oja, pankki → pank**k**eja, matto → mat**t**oja*.\n• Từ K-P-T ngược: **NÂNG lên bậc MẠNH!**: *vaate → vaat**t**eita, osoite → osoit**t**eita, asiakas → asiak**k**aita, työtön → työt**t**ömiä*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Partitiivi số nhiều theo quy tắc nguyên âm & nhóm từ",
                headers = listOf("Nhóm từ", "Ví dụ số ít", "Partitiivi số nhiều"),
                rows = listOf(
                    listOf("-o, -ö, -u, -y", "talo, katu, tyttö", "taloja, katuja, tyttöjä"),
                    listOf("-a (đầu a/e/i → o)", "kirja, kissa, kauppa", "kirjoja, kissoja, kauppoja"),
                    listOf("-a (đầu o/u → rụng)", "koira, kukka, kuva", "koiria, kukkia, kuvia"),
                    listOf("-ä / -i cũ / -nen", "päivä, järvi, nainen", "päiviä, järviä, naisia"),
                    listOf("-i mới (→ -eja)", "pankki, bussi, kahvi", "pankkeja, busseja, kahveja"),
                    listOf("1 âm tiết 2 nguyên âm", "maa, työ, tie, yö", "maita, töitä, teitä, öitä"),
                    listOf("-e / -as (K-P-T ngược)", "huone, vaate, asiakas", "huoneita, vaatteita, asiakkaita"),
                    listOf("Từ dài -ja / -la / -na", "opiskelija, ravintola, omena", "opiskelijoita, ravintoloita, omenoita")
                ),
                footnoteVi = "Từ đuôi -nen (suomalainen, iloinen, punainen) đổi thành -sia/-siä: suomalaisia, iloisia, punaisia."
            )
        ),
        exceptionsVi = listOf(
            "**monta** (nhiều) là ngoại lệ nổi tiếng: dù mang nghĩa số nhiều nhưng luôn đi với **Partitiivi SỐ ÍT** (*monta kirjaa, monta ihmistä* — KHÔNG viết *monta kirjoja*!); còn **paljon, useita, monia** đi với Partitiivi số nhiều (*paljon kirjoja, monia ihmisiä*).",
            "**pitkä → pitkiä**, **hyvä → hyviä**, **uusi → uusia**, **pieni → pieniä**, **suuri → suuria**, **lapsi → lapsia**, **mies → miehiä**.",
            "Tính từ đuôi **-ea/-eä** dùng **-ita/-itä**: *vaikea → vaikeita, tärkeä → tärkeitä, nopea → nopeita, vihreä → vihreitä*."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Suomessa on paljon **järviä** ja **metsiä**.", "Ở Phần Lan có rất nhiều hồ và rừng.", "järvi → järviä; metsä → metsiä."),
            GrammarRichExample("Dễ", "Ostan torilta tuoreita **omenoita** ja **kukkia**.", "Tôi mua táo tươi và hoa ngoài chợ.", "tuore → tuoreita; omena → omenoita; kukka giữ kk → kukkia."),
            GrammarRichExample("Trung bình", "En tunne vielä uusia **naapureita** enkä **työkavereita**.", "Tôi chưa quen những người hàng xóm mới lẫn đồng nghiệp.", "naapuri → naapureita; työkaveri → työkavereita."),
            GrammarRichExample("Trung bình", "Nämä harjoitukset ovat **tärkeitä**, eivätkä ne ole liian **vaikeita**.", "Những bài tập này rất quan trọng và chúng không quá khó.", "Tính từ -ea/-eä → tärkeitä, vaikeita."),
            GrammarRichExample("Khó", "Kaupungissa on useita hyviä **ravintoloita** ja pieniä **kauppoja**.", "Trong thành phố có nhiều nhà hàng ngon và các cửa hàng nhỏ.", "ravintola → ravintoloita; kauppa giữ pp và a→o → kauppoja."),
            GrammarRichExample("Khó", "Meillä on paljon **töitä** tällä viikolla, mutta saamme apua mukavilta **opiskelijoilta** ja **asiakkailta**.", "Tuần này chúng tôi có nhiều việc, nhưng chúng tôi nhận được sự giúp đỡ từ các sinh viên và khách hàng dễ mến.", "työ → töitä; (opiskelijoita/asiakkaita ở ablatiivi cùng dùng thân số nhiều -oi-/-ai-).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Suomessa on paljon järvet.", "Suomessa on paljon järviä.", "Sau paljon luôn dùng Partitiivi số nhiều (järviä), không dùng Nominatiivi -t."),
            GrammarMistakeItem("Ostan uusia kaupoja / pankeja.", "Ostan uusia kauppoja / näen pankkeja.", "Partitiivi số nhiều KHÔNG hạ K-P-T thuận (kauppa → kauppoja, pankki → pankkeja)."),
            GrammarMistakeItem("Minulla on monta ystäviä.", "Minulla on monta ystävää / paljon ystäviä.", "Riêng 'monta' luôn đi với Partitiivi SỐ ÍT (monta ystävää).")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "K-P-T ở Partitiivi số nhiều vs. Inessiivi số nhiều (-issa)",
                differenceVi = "Partitiivi số nhiều luôn ở BẬC MẠNH cho cả từ thuận lẫn từ ngược (kauppoja, kukkia, vaatteita). Còn khi gắn đuôi đóng âm tiết như -ssa/-lla/-n thì từ K-P-T thuận mới hạ bậc (kaupoissa, kukissa).",
                exampleFi = "Näen **kauppoja** (mạnh) ≠ Käyn **kaupoissa** (yếu)",
                exampleVi = "Thân số nhiều -i- là chìa khóa cho tất cả các cách số nhiều."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi *-ia/-iä* và *-oja/-öjä* rất hay co gọn bằng cách bỏ chữ *-a/-ä* hoặc kéo dài *-ii/-ei*: *kirjoja → kirjoi, kukkia → kukkii, uusia vaatteita → uusii vaatteit, paljon töitä → paljo töit*.",
        registerPairs = listOf(
            "Minulla on paljon töitä." to "Mul on paljo töitä / töit.",
            "Ostan uusia vaatteita." to "Ostan uusii vaatteit.",
            "Luen suomalaisia kirjoja." to "Luen suomalaisii kirjoi."
        ),
        memoryTipDetailedVi = "**Mẹo 'A-E-I sang O, O-U rụng A' (cho từ 2 âm tiết đuôi -a):**\n• Đầu là **a, e, i** → a đổi thành **o** + *-ja* (*kissa→kissoja, kirja→kirjoja, herra→herroja*).\n• Đầu là **o, u** → **rụng a** + *-ia* (*koira→koiria, kukka→kukkia, kuva→kuvia*).\nVà nhớ: **Partitiivi số nhiều luôn giữ BẬC MẠNH!**",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Partitiivi số nhiều cho 'kukka' (hoa) và 'kirja' (sách).", "kukkia / kirjoja", "kukka có nguyên âm đầu u nên rụng a (kukkia, giữ kk); kirja có nguyên âm đầu i nên a → o (kirjoja)."),
            GrammarSelfCheckItem("2. Chia Partitiivi số nhiều cho 'vaate' (quần áo) và 'pankki' (ngân hàng).", "vaatteita / pankkeja", "vaate là K-P-T ngược (-e → -eita: vaatteita); pankki là -i mới (-i → -eja: pankkeja, giữ kk)."),
            GrammarSelfCheckItem("3. Sửa lỗi câu: 'Minulla on monta ystäviä ja paljon kirjat.'", "Minulla on monta ystävää ja paljon kirjoja.", "monta + Partitiivi số ít (ystävää); paljon + Partitiivi số nhiều (kirjoja).")
        )
    ),

    "inessiivi_missa" to GrammarFormulaDetail(
        formulaId = "inessiivi_missa",
        meaningAndUsageVi = """
            **Inessiivi (-ssa / -ssä)** là cách địa điểm bên trong, trả lời câu hỏi **Missä?** ("Ở đâu? Bên trong cái gì?"). Ngoài vị trí vật lý, Inessiivi còn dùng rất nhiều cho thời gian, trang phục và trạng thái.

            **Khi nào dùng:**
            • Ở **bên trong** không gian kín, tòa nhà, quốc gia, hầu hết thành phố (*talossa, kaupassa, Suomessa, Vietnamissa, Helsingissä, Turussa*).
            • **Tháng trong năm** (*tammikuussa, toukokuussa, joulukuussa*) và thời gian hoàn tất một việc (*kahdessa tunnissa* = trong vòng 2 tiếng).
            • Quần áo đang mặc trên người (*Hänellä on punainen takki päällä / Hän on mustassa takissa*) hoặc tiếp xúc dính chặt (*Kengässä on kivi; Puu kasvaa maassa*).
            • Đi với động từ rektio *käydä, asua, onnistua, epäonnistua, pärjätä* (*Käyn kaupassa; Onnistuin kokeessa*).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân Genetiivi (đổi -n → -ssa / -ssä)",
                detailVi = "Cắt **-n** của Genetiivi số ít rồi gắn **-ssa** (từ có a/o/u) hoặc **-ssä** (từ chỉ có ä/ö/y/e/i):\n• *talo → talon → **talossa***\n• *pankki → pankin → **pankissa*** (K-P-T thuận kk → k)\n• *kauppa → kaupan → **kaupassa*** (pp → p)\n• *Helsinki → Helsingin → **Helsingissä*** (nk → ng, chỉ có e, i → -ssä)\n• *huone → huoneen → **huoneessa*** (-e → -ee-)\n• *uusi → uuden → **uudessa*** (-si → -de-)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Inessiivi số nhiều (-issa / -issä)",
                detailVi = "Lấy thân số nhiều **-i-** (giống Partitiivi số nhiều bỏ *-a/-ä/-ta/-tä*), **áp dụng K-P-T thuận** rồi gắn **-ssa/-ssä**:\n• *taloja → taloi- → **taloissa***\n• *kauppoja → kaupoi- → **kaupoissa*** (pp → p!)\n• *pankkeja → pankei- → **pankeissa*** (kk → k!)\n• *huoneita → huonei- → **huoneissa***\n• *uusia → uusi- → **uusissa***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Đồng dạng cả cụm danh từ",
                detailVi = "Đại từ và tính từ đứng trước đều gắn *-ssa/-ssä*: *tässä isossa valkoisessa talossa*; *näissä uusissa kaupoissa*."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Inessiivi số ít & số nhiều theo nhóm danh từ",
                headers = listOf("Nom. số ít", "Inessiivi số ít", "Inessiivi số nhiều"),
                rows = listOf(
                    listOf("talo (nhà)", "talossa", "taloissa"),
                    listOf("pankki (ngân hàng)", "pankissa", "pankeissa"),
                    listOf("kauppa (cửa hàng)", "kaupassa", "kaupoissa"),
                    listOf("katu (con phố)", "kadussa", "kaduissa"),
                    listOf("huone (phòng)", "huoneessa", "huoneissa"),
                    listOf("osoite (địa chỉ)", "osoitteessa", "osoitteissa"),
                    listOf("uusi (mới)", "uudessa", "uusissa"),
                    listOf("Suomi / Helsinki", "Suomessa / Helsingissä", "—")
                ),
                footnoteVi = "Chú ý: 'koti' (nhà) có dạng đặc biệt là 'kotona' (ở nhà — không dùng *kodissa* khi nói 'tôi đang ở nhà'!), nhưng khi có tính từ bổ nghĩa thì dùng 'uudessa kodissa'."
            )
        ),
        exceptionsVi = listOf(
            "**kotona** = ở nhà (dạng essiivi cổ), thay cho *kodissa*. Nhưng khi nhấn mạnh ngôi nhà cụ thể/mới thì dùng *kodissa* (*Meidän uudessa kodissamme on sauna*).",
            "Một số thành phố Phần Lan bắt buộc dùng **-lla/-llä** (Adessiivi) thay vì *-ssa/-ssä*: **Tampereella, Vantaalla, Rovaniemellä, Imatralla, Kempeleellä, Seinäjoella, Riihimäellä, Keravalla, Hyvinkäällä, Lohjalla, Järvenpäällä**! (Còn *Helsingissä, Espoossa, Turussa, Oulussa, Jyväskylässä, Kuopiossa, Lahdessa* dùng *-ssa/-ssä*).",
            "**Venäjällä** (ở Nga) dùng *-llä*, còn hầu hết các quốc gia khác dùng *-ssa/-ssä* (*Suomessa, Vietnamissa, Ruotsissa, Virossa, Saksassa*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Asun **Helsingissä**, mutta ystäväni asuu **Espoossa**.", "Tôi sống ở Helsinki, còn bạn tôi sống ở Espoo.", "Helsinki → Helsingissä (nk→ng, -ssä); Espoo → Espoossa."),
            GrammarRichExample("Dễ", "Kurssi alkaa **syyskuussa** ja päättyy **joulukuussa**.", "Khóa học bắt đầu vào tháng Chín và kết thúc vào tháng Mười Hai.", "Các tháng trong năm luôn dùng -ssa."),
            GrammarRichExample("Trung bình", "Kävin nopeasti **kaupassa** ja **apteekissa** kotimatkalla.", "Tôi ghé nhanh siêu thị và hiệu thuốc trên đường về nhà.", "käydä luôn đi với Missä (-ssa), không dùng -an."),
            GrammarRichExample("Trung bình", "Onnistuin hyvin **kokeessa**, vaikka alussa jännitin **luokassa**.", "Tôi đã làm bài thi tốt, dù lúc đầu tôi hồi hộp trong lớp.", "onnistua đòi Inessiivi (-ssa)."),
            GrammarRichExample("Khó", "Luin koko kirjan **kahdessa päivässä** rauhallisessa **kirjastossa**.", "Tôi đã đọc hết cuốn sách trong vòng hai ngày ở thư viện yên tĩnh.", "kahdessa päivässä = hoàn thành trong vòng 2 ngày."),
            GrammarRichExample("Khó", "Monissa **suomalaisissa kaupoissa** ja **pankeissa** on ystävällinen palvelu, ja vanhoissa **taloissa** on lämmin tunnelma.", "Ở nhiều cửa hàng và ngân hàng Phần Lan có dịch vụ thân thiện, và trong những ngôi nhà cũ có bầu không khí ấm cúng.", "Tất cả danh từ & tính từ số nhiều đều hạ K-P-T thuận: kaupoissa, pankeissa, taloissa.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Asun Tamperessa / Käyn kauppaan.", "Asun Tampereella / Käyn kaupassa.", "Tampere dùng -lla (Tampereella); động từ käydä (ghé qua rồi về) luôn đòi Missä (-ssa)."),
            GrammarMistakeItem("Olen kodissa tänään.", "Olen kotona tänään.", "Nói 'ở nhà' chung chung dùng 'kotona', chỉ dùng 'kodissa' khi miêu tả ngôi nhà cụ thể (uudessa kodissa)."),
            GrammarMistakeItem("Kävin isoissa kauppoissa.", "Kävin isoissa kaupoissa.", "Inessiivi số nhiều (-issa) đóng âm tiết nên áp dụng K-P-T thuận: kauppa → kaupoissa.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Inessiivi (-ssa: bên trong) vs. Adessiivi (-lla: trên bề mặt / ngoài trời)",
                differenceVi = "-ssa dùng cho không gian có tường/mái bao quanh (talossa, koulussa, autossa, Suomessa); -lla dùng cho bề mặt, không gian mở, bến tàu/chợ (pöydällä, kadulla, torilla, asemalla, pysäkillä).",
                exampleFi = "Olen **bussissa** (trong xe buýt) ≠ Olen **pysäkillä** (ở trạm dừng)",
                exampleVi = "Lưu ý: 'trên phố' là kadulla (-lla), còn 'trong lòng đường' là kadussa (-ssa)."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-ssa/-ssä** rất hay rụng âm cuối thành **-s**: *talossa → talos, kaupassa → kaupas, Helsingissä → Helsingis, töissä → töis*.",
        registerPairs = listOf(
            "Olen nyt kaupassa." to "Mä oon nyt kaupas.",
            "Hän on töissä Helsingissä." to "Se on töis Helsingis.",
            "Missä sinä olet?" to "Mis sä oot?"
        ),
        memoryTipDetailedVi = "**Mẹo 'Thân Genetiivi + -ssa/-ssä':** Cứ đổi **-n** của Genetiivi thành **-ssa/-ssä**. Nhớ 3 ngoại lệ địa điểm hay bẫy nhất: **kotona** (ở nhà), **Tampereella / Vantaalla** (-lla), và **käydä + -ssa** (ghé qua!).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Chia Inessiivi số ít cho 'pieni kaupunki' (thành phố nhỏ).", "pienessä kaupungissa", "pieni → pienessä (chỉ có i, e → -ssä); kaupunki → kaupungissa (nk → ng)."),
            GrammarSelfCheckItem("2. Chia Inessiivi số nhiều cho 'uusi huone' và 'kauppa'.", "uusissa huoneissa / kaupoissa", "huone → huoneissa; kauppa hạ pp → p thành kaupoissa."),
            GrammarSelfCheckItem("3. Chọn đúng: 'Käyn ____ (posti) ja asun ____ (Tampere).'", "postissa / Tampereella", "käydä dùng -ssa (postissa); thành phố Tampere là ngoại lệ dùng -lla (Tampereella).")
        )
    ),

    "elatiivi_mista" to GrammarFormulaDetail(
        formulaId = "elatiivi_mista",
        meaningAndUsageVi = """
            **Elatiivi (-sta / -stä)** là cách chuyển động **từ bên trong đi ra**, trả lời câu hỏi **Mistä?** ("Từ đâu ra? Về chủ đề gì? Làm bằng gì?"). Đây cũng là cách rektio cực kỳ phổ biến cho cảm xúc, sở thích và nguồn gốc thông tin.

            **Khi nào dùng:**
            • Rời khỏi một không gian kín, thành phố, quốc gia (*Tulen **kaupasta**, lähden **kotoa**, olen kotoisin **Vietnamista***).
            • **Chủ đề** của lời nói, suy nghĩ, bài viết (*Puhumme **suomen kielestä**, kerron **matkasta***).
            • **Mua/tìm/đọc/lấy TỪ đâu** (*Ostin maitoa **kaupasta**, löysin tiedon **netistä**, hain paketin **postista***).
            • **Sở thích & cảm xúc** (*tykätä, pitää, nauttia, olla kiinnostunut, ylpeä, varma* + **-sta/-stä**).
            • **Chất liệu** (*Pöytä on tehty **puusta*** = Bàn làm bằng gỗ) và **theo quan điểm của ai** (*Minu**sta** tämä on hyvä* = Theo tôi cái này tốt).
            • Mốc thời gian bắt đầu (*maanantai**sta** perjantaihin* = từ thứ Hai đến thứ Sáu).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Elatiivi số ít = Thân Genetiivi + -sta / -stä",
                detailVi = "Đổi **-n** của Genetiivi số ít thành **-sta** (có a/o/u) hoặc **-stä** (chỉ có ä/ö/y/e/i):\n• *kauppa → kaupan → **kaupasta*** (pp → p)\n• *pankki → pankin → **pankista*** (kk → k)\n• *koti → kodin → **kodista*** (hoặc dạng đặc biệt **kotoa** = rời từ nhà)\n• *Helsinki → Helsingin → **Helsingistä*** (nk → ng, -stä)\n• *uusi → uuden → **uudesta***\n• *huone → huoneen → **huoneesta***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Elatiivi số nhiều (-ista / -istä)",
                detailVi = "Dùng đúng thân của Inessiivi số nhiều (có K-P-T thuận!) rồi đổi *-ssa/-ssä* thành **-sta/-stä**:\n• *kaupoissa → **kaupoista***\n• *pankeissa → **pankeista***\n• *huoneissa → **huoneista***\n• *uusissa → **uusista***\n• *ystävissä → **ystävistä***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dùng với 'kiitos' và ý kiến cá nhân",
                detailVi = "• Cảm ơn VỀ điều gì: *Kiitos **avusta**! Kiitos **kahvista**! Kiitos **viestistä**!*\n• Theo ý kiến của ai: *Minu**sta**... / Häne**stä**... / Opettaja**sta**...* (= *Minun mielestäni*)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng Elatiivi số ít & số nhiều",
                headers = listOf("Nom. số ít", "Elatiivi số ít", "Elatiivi số nhiều"),
                rows = listOf(
                    listOf("kauppa (cửa hàng)", "kaupasta", "kaupoista"),
                    listOf("kirja (sách)", "kirjasta", "kirjoista"),
                    listOf("kieli (ngôn ngữ)", "kielestä", "kielistä"),
                    listOf("huone (phòng)", "huoneesta", "huoneista"),
                    listOf("osoite (địa chỉ)", "osoitteesta", "osoitteista"),
                    listOf("ystävä (bạn bè)", "ystävästä", "ystävistä"),
                    listOf("uusi (mới)", "uudesta", "uusista"),
                    listOf("minä / sinä / hän", "minusta / sinusta / hänestä", "meistä / teistä / heistä")
                ),
                footnoteVi = "Rời từ nhà: dùng 'kotoa' (lähden kotoa aamulla), tương ứng bộ ba kotiin → kotona → kotoa."
            )
        ),
        exceptionsVi = listOf(
            "**kotoa** = đi ra từ nhà (bộ ba bất quy tắc: *kotiin* [về nhà] — *kotona* [ở nhà] — *kotoa* [từ nhà đi]).",
            "Các thành phố dùng *-lla* thì đi từ đó ra dùng **-lta/-ltä** (Ablatiivi), KHÔNG dùng *-sta*: *Tampereelta, Vantaalta, Rovaniemeltä, Venäjältä*.",
            "Cẩn thận đừng nhầm Partitiivi số ít của từ đuôi **-nen** (*naista, suomalaista*) với Elatiivi số ít (*naisesta, suomalaisesta*)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tulen juuri **kaupasta** ja olen kotoisin **Vietnamista**.", "Tôi vừa đi siêu thị về và tôi quê ở Việt Nam.", "kauppa → kaupasta (pp→p); Vietnam → Vietnamista."),
            GrammarRichExample("Dễ", "Kiitos **kahvista** ja **avusta**!", "Cảm ơn về ly cà phê và sự giúp đỡ!", "kiitos + Elatiivi; apu → avusta (p→v)."),
            GrammarRichExample("Trung bình", "Pidän **suomen kielestä**, mutta en tykkää kylmästä **säästä**.", "Tôi thích tiếng Phần Lan, nhưng tôi không thích thời tiết lạnh.", "pitää / tykätä + -sta/-stä."),
            GrammarRichExample("Trung bình", "Ostin takin tästä **kaupasta** ja löysin ohjeen **netistä**.", "Tôi đã mua áo khoác từ cửa hàng này và tìm thấy hướng dẫn trên mạng.", "ostaa / löytää dùng Mistä (-sta), không dùng -ssa!"),
            GrammarRichExample("Khó", "**Minusta** tämä uusi kirja kertoo kiinnostavasti suomalaisista **perinteistä**.", "Theo tôi cuốn sách mới này kể rất thú vị về các truyền thống Phần Lan.", "Minusta = theo tôi; perinne → perinteistä (số nhiều Elatiivi)."),
            GrammarRichExample("Khó", "Lähdin **kotoa** jo seitsemältä, ja olen ylpeä **opiskelijoista**, jotka pitävät huolta **ympäristöstä**.", "Tôi đã rời khỏi nhà từ 7 giờ, và tôi tự hào về các sinh viên biết chăm lo cho môi trường.", "kotoa (bất quy tắc); ylpeä + -sta; pitää huolta + -sta.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Ostin leipää kaupassa.", "Ostin leipää kaupasta.", "Mua/lấy/tìm đồ vật hay thông tin từ một nơi phải dùng Elatiivi (kaupasta = từ cửa hàng)."),
            GrammarMistakeItem("Tykkään sinua / Pidän kahvia.", "Tykkään sinusta / Pidän kahvista.", "tykätä và pitää đều đòi Elatiivi (-sta/-stä), khác với rakastaa (+ Partitiivi)."),
            GrammarMistakeItem("Lähden kodista kello kahdeksan.", "Lähden kotoa kello kahdeksan.", "Rời khỏi nhà đi làm/đi học dùng dạng cố định 'kotoa'.")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Partitiivi đuôi -nen (-sta: naista) vs. Elatiivi đuôi -nen (-sesta: naisesta)",
                differenceVi = "Partitiivi số ít của nhóm -nen chỉ có -sta/-stä (naista = phụ nữ [tân ngữ]), còn Elatiivi phải đi qua thân -se- rồi mới cộng -sta/-stä (naisesta = về/từ người phụ nữ).",
                exampleFi = "Autan **naista**. (Partitiivi) ≠ Puhun **naisesta**. (Elatiivi)",
                exampleVi = "Thấy -sesta/-sestä chắc chắn là Elatiivi."
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, đuôi **-sta/-stä** thường rụng âm cuối thành **-st**: *kaupasta → kaupast, Suomesta → Suomest, minusta → musta/must, mistä → mist*.",
        registerPairs = listOf(
            "Minusta se on hyvä idea." to "Must se on hyvä idea.",
            "Tulen juuri kaupasta." to "Tuun just kaupast.",
            "Mistä sinä puhut?" to "Mist sä puhut?"
        ),
        memoryTipDetailedVi = "**Mẹo 5 chữ vàng của Elatiivi (-sta/-stä):** **Đi RA** (*kaupasta, kotoa*) — **Mua/Tìm TỪ** (*kaupasta, netistä*) — **Nói VỀ** (*asiasta*) — **Thích/Cảm ơn** (*tykkään kahvista, kiitos avusta*) — **Theo tôi** (*minusta*).",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền dạng đúng: 'Ostin tämän kirjan ____ (kirjakauppa) ja kiitos ____ (apu)!'", "kirjakaupasta / avusta", "ostaa và kiitos đều đòi Elatiivi; pp → p (kaupasta), p → v (avusta)."),
            GrammarSelfCheckItem("2. Phân biệt: điền Partitiivi và Elatiivi số ít cho 'suomalainen'.", "suomalaista (Part.) / suomalaisesta (Elat.)", "Partitiivi cắt -nen + -sta; Elatiivi dùng thân -se- + -sta."),
            GrammarSelfCheckItem("3. Chia Elatiivi số nhiều cho 'uusi ystävä' (người bạn mới).", "uusista ystävistä", "uusi → uusista; ystävä → ystävistä (hòa âm trước).")
        )
    )
)
