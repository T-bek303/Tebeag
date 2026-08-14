package com.example.data.sample

import com.example.data.model.*

object SampleProjectProvider {

    fun createSampleProject(): Project {
        val projectId = "sample-finance-doc-01"
        
        val ideas = listOf(
            TopicIdea(
                title = "The $1 Million Retirement Myth: Why Saving 401(k) Is Broken",
                hook = "What if the golden retirement number you spent 30 years chasing is actually a mathematical trap?",
                targetAudience = "Middle-class savers, 25-55 year old investors",
                curiosityScore = 96,
                ctrPotential = 94,
                evergreenScore = 98,
                viralPotential = 92,
                searchPotential = 95,
                competitionLevel = "Medium"
            ),
            TopicIdea(
                title = "How Inflation Silently Confiscated 60% of Your Purchasing Power",
                hook = "Your bank account says you're richer than 10 years ago. The grocery store proves you're not.",
                targetAudience = "General public, economy enthusiasts",
                curiosityScore = 91,
                ctrPotential = 89,
                evergreenScore = 95,
                viralPotential = 90,
                searchPotential = 93,
                competitionLevel = "High"
            ),
            TopicIdea(
                title = "The Secret Wall Street Liquidity Trap Nobody Tells You About",
                hook = "When the next credit freeze happens, where does the money actually vanish to?",
                targetAudience = "Finance junkies, active traders",
                curiosityScore = 88,
                ctrPotential = 87,
                evergreenScore = 90,
                viralPotential = 84,
                searchPotential = 86,
                competitionLevel = "Medium"
            )
        )

        val titles = listOf(
            TitleOption(
                title = "The $1 Million Retirement Myth: Why Americans Are Saving the Wrong Way",
                category = "Contrarian",
                ctrScore = 97,
                curiosityScore = 98,
                emotionalScore = 91,
                seoScore = 95,
                isBestRecommendation = true
            ),
            TitleOption(
                title = "Why $1,000,000 Won't Be Enough When You Retire",
                category = "Fear",
                ctrScore = 94,
                curiosityScore = 95,
                emotionalScore = 93,
                seoScore = 92
            ),
            TitleOption(
                title = "The 401(k) Lie: How Wall Street Captured Your Future",
                category = "Investigative",
                ctrScore = 92,
                curiosityScore = 93,
                emotionalScore = 89,
                seoScore = 90
            ),
            TitleOption(
                title = "How to Fix Your Retirement Before It's Too Late",
                category = "Educational",
                ctrScore = 88,
                curiosityScore = 86,
                emotionalScore = 85,
                seoScore = 96
            )
        )

        val characters = listOf(
            StoryCharacter(
                id = "char-01",
                name = "Marcus Vance",
                age = "48",
                gender = "Male",
                appearance = "Sharp structured jawline, graying temples, attentive dark eyes, weathered by corporate stress",
                clothing = "Tailored charcoal navy wool blazer over crisp open-collar white shirt, minimalist matte silver watch",
                personality = "Analytical, pragmatic, disillusioned Wall Street veteran turned whistleblower educator",
                occupation = "Former Senior Portfolio Strategist",
                background = "Managed $400M pension fund during the 2008 subprime crisis before investigating fee erosion models",
                artStyle = "Hyper-realistic cinematic documentary",
                visualDna = "High-contrast chiaroscuro lighting, slate blue tones, crisp corporate texture",
                consistencyPrompt = "cinematic portrait of Marcus Vance, 48yo sharp man with graying temples, wearing charcoal navy blazer, serious analytical gaze, soft dramatic volumetric studio lighting, 8k resolution, 35mm lens photorealistic",
                imagePrompt = "Cinematic documentary portrait of Marcus Vance, 48-year-old financial strategist with graying temples, dressed in a sleek navy blazer, sitting in front of faint glowing financial charts in an understated dark office, sharp focus, 8k photography, 35mm anamorphic"
            ),
            StoryCharacter(
                id = "char-02",
                name = "Elena Ramos",
                age = "34",
                gender = "Female",
                appearance = "Warm olive complexion, thoughtful amber-brown eyes, sleek dark hair in low chignon",
                clothing = "Olive green silk trench coat, delicate gold hoop earrings",
                personality = "Empathetic, data-driven, investigative financial journalist",
                occupation = "Macroeconomic Investigative Reporter",
                background = "Former Bloomberg investigative correspondent specializing in shadow banking",
                artStyle = "Hyper-realistic cinematic documentary",
                visualDna = "Warm amber rim light, shallow depth of field, sophisticated newsroom aesthetic",
                consistencyPrompt = "cinematic medium close-up of Elena Ramos, 34yo woman with dark sleek hair, olive silk coat, looking directly into camera with intense thoughtful expression, cinematic warm lighting, 8k resolution, f/1.8 bokeh",
                imagePrompt = "Elena Ramos 34yo female investigative reporter standing in high-rise window overlooking city at dusk, soft golden hour lighting reflecting on glass, 8k documentary still"
            )
        )

        val script = ScriptSection(
            hook = "Look at this number closely: One. Million. Dollars. For four decades, financial planners have sold this exact figure as the promised land of financial freedom. But right now, in 2026, millions of hard-working people who hit that goal are discovering a terrifying mathematical reality: they are running out of money.",
            introduction = "The idea originated back in the early 1980s when the 401(k) was created as a minor tax loophole, not as the primary retirement engine for 150 million citizens.",
            mainStory = "Back then, a 7% interest rate in safe Treasury bonds meant a million-dollar nest egg spun off \$70,000 every single year in pure cash flow without touching principal. Today, with sustained inflation and high asset valuations, the real safe withdrawal rate has plummeted.",
            transitions = "And that brings us to the second hidden predator eating your wealth: compounding management fees.",
            climax = "Over a 35-year working career, a modest 1.5% fee in actively managed mutual funds robs you of nearly 42% of your lifetime final portfolio value.",
            conclusion = "The wealthy don't accumulate a static pile of cash and pray it lasts. They construct non-correlated cash flow velocity engines.",
            callToAction = "If you want to protect your portfolio before the next economic cycle, subscribe and download our Cash Flow blueprint in the description."
        )

        val scenes = listOf(
            StoryScene(
                sceneNumber = 1,
                sceneTitle = "The $1M Illusion",
                durationSeconds = 15,
                cameraShot = "Extreme Close-Up to Wide Cinematic",
                cameraMovement = "Slow Push-In with shallow depth of field",
                visualDescription = "Macro lens on a glowing vintage vault dial clicking into place, slowly pulling back into a shadowy minimalist room with floating golden numerical equations dissipating like smoke.",
                narration = "Look at this number closely: One. Million. Dollars. For four decades, financial planners sold this as the promised land of financial freedom.",
                lighting = "Low sub-bass chiaroscuro with resonant amber metallic ticks",
                transition = "Seamless Cut"
            ),
            StoryScene(
                sceneNumber = 2,
                sceneTitle = "The 1980s 401(k) Genesis",
                durationSeconds = 18,
                cameraShot = "Medium Portrait",
                cameraMovement = "Slow Dolly Left",
                visualDescription = "Marcus Vance sitting in front of faint blue trading terminal screens, leaning forward with an authoritative, analytical expression.",
                narration = "The idea originated back in the early 1980s when the 401(k) was created as a minor tax loophole, never intended as the primary retirement engine for an entire country.",
                lighting = "Three-point cool blue key with soft gold rim",
                transition = "Whip Pan to City"
            ),
            StoryScene(
                sceneNumber = 3,
                sceneTitle = "Sequence of Returns Risk",
                durationSeconds = 15,
                cameraShot = "Bird's-Eye Drone Shot",
                cameraMovement = "Elevated Tracking Shot",
                visualDescription = "Cinematic aerial view of Manhattan financial district shrouded in morning low fog, sunbeams cutting through skyscrapers with digital red percentage bars cascading down facades.",
                narration = "When you withdraw money in high volatility regimes, the mathematical sequence of returns destroys compounding before you even notice.",
                lighting = "High contrast morning fog with sunbeam shafts",
                transition = "Match Cut"
            ),
            StoryScene(
                sceneNumber = 4,
                sceneTitle = "The Cash Flow Blueprint",
                durationSeconds = 20,
                cameraShot = "Close-Up Macro Over-The-Shoulder",
                cameraMovement = "Static with subtle rack focus",
                visualDescription = "Elena Ramos sketching a 3-tier cash flow waterfall diagram on a transparent glass whiteboard with glowing white neon marker.",
                narration = "So what is the actual blueprint? The wealthy don't accumulate a static pile of cash and pray it lasts. They construct non-correlated cash flow machines.",
                lighting = "Warm neon illumination on glass reflection",
                transition = "Fade to Outro"
            )
        )

        val storyboards = listOf(
            StoryboardFrame(
                id = "frame-01",
                sceneNumber = 1,
                frameNumber = 1,
                shotType = "Extreme Close-Up",
                cameraAngle = "Eye-level Macro 100mm",
                action = "Macro photograph of a heavy brushed-steel bank vault dial with golden numbers, dramatic chiaroscuro side lighting",
                lighting = "Dramatic low-key side illumination with warm amber rim light",
                mood = "Investigative & Suspenseful",
                promptMidjourney = "Macro photograph of a heavy brushed-steel bank vault dial with golden numbers, dramatic chiaroscuro side lighting, 8k photorealism, shot on 100mm macro lens f/2.8, volumetric dust motes, cinematic color grading --ar 16:9 --style raw",
                promptFlux = "Close up brushed steel vault dial glowing with gold luminescence, cinematic 35mm photography, high detail, f/1.8",
                promptDallE = "Photorealistic macro close-up of a vintage steel bank vault dial with golden numbers"
            ),
            StoryboardFrame(
                id = "frame-02",
                sceneNumber = 2,
                frameNumber = 2,
                shotType = "Medium Portrait",
                cameraAngle = "Medium Close-Up 50mm",
                action = "Marcus Vance analyzing financial terminal charts in dark modern office",
                lighting = "Soft wrap-around key light with subtle cyan back-kick",
                mood = "Analytical & Authoritative",
                promptMidjourney = "Cinematic documentary frame of Marcus Vance, 48yo male financial strategist with graying hair, tailored charcoal blazer, seated in modern dark office with translucent Bloomberg terminals in background, warm bokeh, 8k resolution, Arri Alexa 35mm --ar 16:9 --style raw",
                promptFlux = "Portrait of Marcus Vance, 48-year-old financial analyst in navy suit, dark office with glowing market monitors in background, photoreal 8k",
                promptDallE = "Cinematic portrait of a 48 year old financial consultant in front of market screens"
            ),
            StoryboardFrame(
                id = "frame-03",
                sceneNumber = 3,
                frameNumber = 3,
                shotType = "Aerial Establishing",
                cameraAngle = "High Angle Drone 24mm",
                action = "Drone shot over Manhattan skyscrapers in dawn fog with digital financial overlay",
                lighting = "Golden hour sunrise breaking through low overcast clouds",
                mood = "Epic & Monumental",
                promptMidjourney = "Epic cinematic drone shot of New York financial skyscrapers rising out of dense sea fog at dawn, golden sunbeam hitting glass facades, moody atmosphere, ultra-photorealistic, shot on Hasselblad H6D-100c --ar 16:9 --v 6.1",
                promptFlux = "Aerial cinematic view of modern skyscrapers covered in morning mist, golden morning sunlight hitting glass towers, hyperrealistic",
                promptDallE = "Cinematic drone view of financial district skyscrapers enveloped in morning fog"
            )
        )

        val videoPrompts = listOf(
            VideoPrompt(
                id = "vid-01",
                sceneNumber = 1,
                promptText = "Slow cinematic push-in toward a heavy metallic safe door dial slowly revolving into lock position, warm tungsten light shimmering across brushed steel texture, photorealistic 8k documentary style.",
                cameraMovement = "Slow Dolly In, 0.5x speed",
                lens = "50mm anamorphic lens, f/1.8",
                lighting = "Moody chiaroscuro with warm golden rim accent",
                motion = "Slow deliberate mechanical rotation",
                atmosphere = "Tense, investigative, mysterious",
                duration = "4 seconds",
                aspectRatio = "16:9",
                targetEngine = "Veo / Runway Gen-3"
            ),
            VideoPrompt(
                id = "vid-02",
                sceneNumber = 2,
                promptText = "Medium close-up of a middle-aged male analyst in a charcoal suit speaking thoughtfully to an off-camera interviewer, micro-facial expressions of concern, subtle depth of field shift to background charts.",
                cameraMovement = "Slow subtle handheld drift with gentle parallax",
                lens = "85mm portrait telephoto lens, f/2.0",
                lighting = "Three-point studio lighting with warm background bokeh",
                motion = "Natural hand sketching motion, confident smile",
                atmosphere = "Authoritative, educational, inspiring",
                duration = "5 seconds",
                aspectRatio = "16:9",
                targetEngine = "Veo / Sora"
            )
        )

        val thumbnail = ThumbnailConcept(
            conceptTitle = "The Broken $1M Promise",
            mainSubject = "Shocked professional staring at an alarm clock with money disintegrating inside it",
            background = "Dark Wall Street trading floor with red downward trendlines",
            composition = "Left heavy subject facing right toward bold high-contrast text block",
            textOverlay = "1M IS A TRAP?!",
            colorDirection = "Vibrant danger red, electric neon yellow, deep graphite black",
            lighting = "Aggressive edge rim lighting with high contrast split tone",
            facialExpression = "Urgent realization and disbelief",
            ctrStrategy = "Direct curiosity hook challenging universal retirement wisdom",
            imageGenerationPrompt = "YouTube viral thumbnail layout, left side has a dramatic medium close-up of a middle-aged man in a suit with a look of shocking realization, right side features a bold empty space with glowing red financial warning charts, high contrast hyper-realistic 8k, saturated bold colors, crisp studio lighting, 16:9 aspect ratio",
            style = "Finance Documentary"
        )

        val description = """
            Is saving $1,000,000 actually enough to retire comfortably today? For decades, the $1M goal has been treated as the ultimate financial milestone. In this investigative documentary, we break down why the traditional 401(k) model and the famous 4% rule are mathematically broken in the modern economy.
            
            📌 What You Will Discover:
            00:00 - The $1 Million Myth
            02:15 - The Flaws in the 4% Safe Withdrawal Rule
            05:40 - The Silent 1.5% Fee Erosion Snowball
            08:30 - Real Inflation vs Nominal Balance
            11:45 - The Cash Flow Velocity Blueprint
            13:50 - Actionable Takeaways for Your Portfolio
            
            📈 Download our free Cash Flow Allocation Matrix: https://example.com/matrix
            
            ⚠️ Disclaimer: This video is for educational and documentary purposes only and does not constitute individual financial advice. Always consult a certified fiduciary professional.
            
            🔔 Subscribe to Tebeag Finance Studio for weekly deep-dive financial documentaries!
        """.trimIndent()

        val hashtags = listOf(
            "#PersonalFinance",
            "#RetirementPlanning",
            "#Investing",
            "#WealthBuilding",
            "#FinancialFreedom",
            "#401k",
            "#StockMarket",
            "#Economy",
            "#MoneyManagement",
            "#FinanceDocumentary"
        )

        return Project(
            id = projectId,
            name = "The $1 Million Retirement Myth",
            niche = "Personal Finance",
            topic = "Retirement Crisis & The Broken $1M Rule",
            selectedTitle = "The $1 Million Retirement Myth: Why Americans Are Saving the Wrong Way",
            durationMinutes = 15,
            videoRatio = "16:9",
            language = "English",
            languageStyle = "Cinematic Documentary",
            animationStyle = "Documentary",
            targetAudience = "Middle-class savers, 25-55 year old investors",
            tone = "Investigative, educational, suspenseful",
            script = script,
            topicIdeas = ideas,
            titleOptions = titles,
            characters = characters,
            scenes = scenes,
            storyboardFrames = storyboards,
            videoPrompts = videoPrompts,
            thumbnail = thumbnail,
            description = description,
            hashtags = hashtags,
            status = "Completed",
            progress = 100,
            createdAt = System.currentTimeMillis() - 86400000L * 2,
            updatedAt = System.currentTimeMillis() - 3600000L * 4
        )
    }

    fun createIndonesianSampleProject(): Project {
        val projectId = "sample-id-doc-02"

        val ideas = listOf(
            TopicIdea(
                title = "Ilusi Menabung 1 Miliar: Mengapa Cara Kita Menyiapkan Masa Depan Salah",
                hook = "Bagaimana jika angka 1 Miliar yang Anda kejar selama puluhan tahun ternyata adalah jebakan matematika?",
                targetAudience = "Pekerja muda, profesional, investor pemula Indonesia",
                curiosityScore = 98,
                ctrPotential = 96,
                evergreenScore = 97,
                viralPotential = 95,
                searchPotential = 96,
                competitionLevel = "Sedang"
            ),
            TopicIdea(
                title = "Bagaimana Inflasi Riil Merampas 60% Daya Beli Gaji Anda Tanpa Disadari",
                hook = "Saldo bank Anda mungkin bertambah, namun harga bahan pokok dan properti membuktikan hal sebaliknya.",
                targetAudience = "Masyarakat umum, pemerhati ekonomi Indonesia",
                curiosityScore = 93,
                ctrPotential = 91,
                evergreenScore = 96,
                viralPotential = 92,
                searchPotential = 94,
                competitionLevel = "Tinggi"
            ),
            TopicIdea(
                title = "Rahasia Perputaran Modal Konglomerat yang Tidak Pernah Diajarkan di Sekolah",
                hook = "Mengapa orang kaya tidak pernah membiarkan uang mereka mengendap di rekening tabungan?",
                targetAudience = "Pebisnis muda, investor aktif",
                curiosityScore = 95,
                ctrPotential = 94,
                evergreenScore = 94,
                viralPotential = 91,
                searchPotential = 90,
                competitionLevel = "Sedang"
            )
        )

        val titles = listOf(
            TitleOption(
                title = "Ilusi 1 Miliar: Mengapa Cara Kita Menabung dan Pensiun Sebenarnya Rusak",
                category = "Contrarian",
                ctrScore = 98,
                curiosityScore = 99,
                emotionalScore = 93,
                seoScore = 96,
                isBestRecommendation = true
            ),
            TitleOption(
                title = "Mengapa Tabungan 1 Miliar Tidak Cukup Lagi di Indonesia",
                category = "Fear",
                ctrScore = 95,
                curiosityScore = 96,
                emotionalScore = 94,
                seoScore = 93
            ),
            TitleOption(
                title = "Jebakan Finansial Kelas Menengah: Rahasia Arus Kas vs Aset Mati",
                category = "Investigative",
                ctrScore = 93,
                curiosityScore = 94,
                emotionalScore = 90,
                seoScore = 91
            ),
            TitleOption(
                title = "Cara Membangun Mesin Cash Flow Anti-Inflasi untuk Pemula",
                category = "Educational",
                ctrScore = 90,
                curiosityScore = 88,
                emotionalScore = 87,
                seoScore = 97
            )
        )

        val characters = listOf(
            StoryCharacter(
                id = "char-id-01",
                name = "Arya Pratama",
                age = "36",
                gender = "Laki-laki",
                appearance = "Pria berwibawa dengan tatapan tajam analitis, rambut hitam rapi, ekspresi tenang dan terpercaya",
                clothing = "Blazer modern abu-abu charcoal berpadu kemeja hitam kasual tanpa dasi",
                personality = "Tenang, berbasis data, berbobot, mampu menyederhanakan konsep keuangan rumit menjadi bahasa publik",
                occupation = "Peneliti Ekonomi & Host Dokumenter",
                background = "Mantan analis pasar modal yang kini fokus mengedukasi literasi keuangan publik",
                artStyle = "Hyper-realistic cinematic documentary",
                visualDna = "Pencahayaan sinematik kontras tinggi, palet warna teal dan amber modern",
                consistencyPrompt = "cinematic portrait of Arya Pratama, 36yo Indonesian man with sharp analytical gaze, dark modern blazer, warm dramatic studio lighting, 8k resolution, 35mm lens photorealistic",
                imagePrompt = "Cinematic frame of Arya Pratama, 36yo Indonesian economics presenter standing in modern studio with holographic financial data, 8k"
            )
        )

        val script = ScriptSection(
            hook = "Perhatikan angka ini baik-baik: Satu. Miliar. Rupiah. Selama bertahun-tahun kita dicekoki anggapan bahwa mengumpulkan 1 Miliar adalah tiket emas menuju kebebasan finansial. Namun hari ini, jutaan orang yang mencapai angka tersebut baru menyadari kenyataan pahit: daya beli uang itu telah lenyap.",
            introduction = "Di era 1990-an, deposito bank memberikan bunga belasan persen. Menyimpan 1 miliar berarti Anda menerima puluhan juta per bulan tanpa menyentuh pokok tabungan.",
            mainStory = "Namun di era modern dengan inflasi riil sektor pangan dan properti di atas 8-10%, membiarkan uang kas menganggur di tabungan justru menjamin kemiskinan perlahan.",
            transitions = "Dan ini membawa kita pada pilar pertama yang sering disembunyikan: Kehancuran Nilai Riil Uang Kas.",
            climax = "Orang kaya tidak pernah menimbun uang mati di brankas atau sekadar berharap bunga bank. Mereka mengubah modal menjadi mesin arus kas (cash flow) yang menghasilkan pendapatan berulang dari aset nyata.",
            conclusion = "Kunci kebebasan finansial sejati bukanlah saldo nominal rekening Anda, melainkan kecepatan dan ketahanan arus kas Anda.",
            callToAction = "Jika Anda ingin memahami cara membangun portofolio anti-inflasi, tekan tombol subscribe dan simak tautan panduan di deskripsi."
        )

        val scenes = listOf(
            StoryScene(
                sceneNumber = 1,
                sceneTitle = "Ilusi 1 Miliar Rupiah",
                durationSeconds = 12,
                cameraShot = "Close-Up Sinematik ke Macro",
                cameraMovement = "Slow Push-In dengan depth of field tipis",
                visualDescription = "Uang kertas dan jam pasir di atas meja kayu gelap, pasir waktu jatuh perlahan dengan partikel cahaya emas berkilau di udara.",
                narration = "Perhatikan angka ini baik-baik: Satu. Miliar. Rupiah. Angka impian yang selama ini Anda kejar, ternyata menyimpan rahasia matematika mengejutkan.",
                lighting = "Pencahayaan amber emas dramatis berlatar gelap",
                transition = "Seamless Cut"
            ),
            StoryScene(
                sceneNumber = 2,
                sceneTitle = "Realita Inflasi & Daya Beli",
                durationSeconds = 16,
                cameraShot = "Medium Portrait Presenter",
                cameraMovement = "Slow Dolly Left",
                visualDescription = "Arya Pratama duduk di meja studio minimalis berlatar grafik pertumbuhan ekonomi, menatap kamera dengan tenang dan percaya diri.",
                narration = "Di era bunga tinggi dulu, menyimpan kas mungkin masuk akal. Namun di era modern, membiarkan uang menganggur sama dengan membiarkan nilai jerih payah Anda terkikis habis.",
                lighting = "Pencahayaan studio profesional hangat dengan bokeh",
                transition = "Match Cut"
            )
        )

        val storyboards = listOf(
            StoryboardFrame(
                id = "frame-id-01",
                sceneNumber = 1,
                frameNumber = 1,
                shotType = "Extreme Close-Up",
                cameraAngle = "Macro Eye-Level 100mm",
                action = "Jam pasir elegan dengan pasir emas bercahaya di atas meja batu gelap",
                lighting = "Dramatic golden amber rim lighting on dark background",
                mood = "Sinematik & Penuh Misteri",
                promptMidjourney = "Cinematic macro shot of an elegant hourglass with glowing golden sand particles, dramatic chiaroscuro lighting on dark slate texture, 8k resolution, shot on 100mm lens, photorealistic film still --ar 16:9 --style raw",
                promptFlux = "Macro shot of glowing golden hourglass on dark marble, cinematic lighting, ultra-high definition",
                promptDallE = "Cinematic close-up of a modern glowing hourglass on dark background"
            )
        )

        val videoPrompts = listOf(
            VideoPrompt(
                id = "vid-id-01",
                sceneNumber = 1,
                promptText = "Slow cinematic camera track around an ancient glowing hourglass on a sleek black stone table, glowing embers drifting through dark studio air, photoreal 8k.",
                cameraMovement = "Circular Orbit 0.5x speed",
                lens = "50mm anamorphic f/1.8",
                lighting = "Warm candlelight and amber neon rim",
                motion = "Slow steady sand pouring",
                atmosphere = "Intriguing, cinematic, deep",
                duration = "5 detik",
                aspectRatio = "16:9",
                targetEngine = "Veo / Sora"
            )
        )

        val thumbnail = ThumbnailConcept(
            conceptTitle = "Jebakan 1 Miliar",
            mainSubject = "Pria profesional menatap grafik merah yang runtuh dengan ekspresi terkejut dan tercerahkan",
            background = "Studio gelap dengan sorotan garis tren keuangan merah dan kuning menyala",
            composition = "Subjek di sebelah kiri, ruang teks kontras tinggi di sebelah kanan",
            textOverlay = "1 MILIAR ILUSI?!",
            colorDirection = "Merah neon, kuning menyala, hitam grafit pekat",
            lighting = "Rim light tajam dramatis",
            facialExpression = "Keterkejutan tajam dan kesadaran mendalam",
            ctrStrategy = "Pertanyaan kontroversial yang menantang target finansial umum",
            imageGenerationPrompt = "YouTube viral thumbnail layout, left side features dramatic medium close-up of an Indonesian man in blazer looking shocked at a glowing red inflation graph, bold negative space on right side, hyper-realistic 8k, crisp studio lighting, 16:9 aspect ratio",
            style = "Dokumenter Keuangan"
        )

        val description = """
            Apakah menabung 1 Miliar Rupiah masih cukup untuk menjamin kebebasan finansial Anda di era modern?
            Di video dokumenter investigatif ini, kita membongkar ilusi matematika di balik target 1 Miliar dan bagaimana inflasi riil menggerogoti daya beli secara diam-diam.
            
            📌 Garis Waktu Pembahasan:
            00:00 - Ilusi 1 Miliar Rupiah
            02:30 - Mengapa Menabung Kas Adalah Jebakan
            05:15 - Inflasi Riil vs Angka Nominal
            08:40 - Blueprint Membangun Mesin Arus Kas (Cash Flow)
            11:20 - Langkah Aksi Nyata Portofolio Anda
            
            ⚠️ Penafian (Disclaimer): Video ini dibuat untuk tujuan edukasi dan literasi, bukan merupakan saran investasi individual.
            
            🔔 Subscribe ke Tebeag Storyboard Studio untuk serial dokumenter berbobot lainnya!
        """.trimIndent()

        val hashtags = listOf(
            "#LiterasiKeuangan",
            "#InvestasiCerdas",
            "#CashFlow",
            "#PensiunDini",
            "#Inflasi",
            "#KeuanganPribadi",
            "#DokumenterBisnis",
            "#StrategiInvestasi"
        )

        return Project(
            id = projectId,
            name = "Ilusi Menabung 1 Miliar",
            niche = "Keuangan & Investasi",
            topic = "Krisis Pensiun & Ilusi Menabung 1 Miliar",
            selectedTitle = "Ilusi 1 Miliar: Mengapa Cara Kita Menabung dan Pensiun Sebenarnya Rusak",
            durationMinutes = 12,
            videoRatio = "16:9",
            language = "Indonesian",
            languageStyle = "Dokumenter Sinematik",
            animationStyle = "Documentary",
            targetAudience = "Pekerja muda, profesional, investor pemula Indonesia",
            tone = "Investigatif, edukatif, membuka mata",
            script = script,
            topicIdeas = ideas,
            titleOptions = titles,
            characters = characters,
            scenes = scenes,
            storyboardFrames = storyboards,
            videoPrompts = videoPrompts,
            thumbnail = thumbnail,
            description = description,
            hashtags = hashtags,
            status = "Completed",
            progress = 100,
            createdAt = System.currentTimeMillis() - 86400000L,
            updatedAt = System.currentTimeMillis() - 1800000L
        )
    }
}
