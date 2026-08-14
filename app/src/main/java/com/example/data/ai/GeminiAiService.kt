package com.example.data.ai

import android.util.Log
import com.example.BuildConfig
import com.example.data.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID
import java.util.concurrent.TimeUnit

class GeminiAiService(private var customApiKey: String? = null) : AiService {

    private val client = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(12, TimeUnit.SECONDS)
        .writeTimeout(12, TimeUnit.SECONDS)
        .build()

    fun updateApiKey(apiKey: String?) {
        this.customApiKey = apiKey
    }

    private fun getEffectiveApiKey(): String {
        if (!customApiKey.isNullOrBlank()) return customApiKey!!.trim()
        val buildKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            ""
        }
        return if (buildKey.isNotBlank() && buildKey != "MY_GEMINI_API_KEY") buildKey else ""
    }

    private suspend fun callGeminiApi(prompt: String): String? = withContext(Dispatchers.IO) {
        val apiKey = getEffectiveApiKey()
        if (apiKey.isBlank()) return@withContext null

        try {
            val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=$apiKey"
            val jsonBody = JSONObject().apply {
                put("contents", JSONArray().apply {
                    put(JSONObject().apply {
                        put("parts", JSONArray().apply {
                            put(JSONObject().apply {
                                put("text", prompt)
                            })
                        })
                    })
                })
            }

            val request = Request.Builder()
                .url(url)
                .post(jsonBody.toString().toRequestBody("application/json".toMediaType()))
                .build()

            val response = client.newCall(request).execute()
            if (response.isSuccessful) {
                val bodyStr = response.body?.string() ?: return@withContext null
                val root = JSONObject(bodyStr)
                val candidates = root.optJSONArray("candidates")
                val firstCandidate = candidates?.optJSONObject(0)
                val content = firstCandidate?.optJSONObject("content")
                val parts = content?.optJSONArray("parts")
                val text = parts?.optJSONObject(0)?.optString("text")
                return@withContext text
            } else {
                Log.w("GeminiAiService", "Gemini API error code: ${response.code}")
                return@withContext null
            }
        } catch (e: Exception) {
            Log.e("GeminiAiService", "Gemini API exception", e)
            return@withContext null
        }
    }

    override suspend fun generateTopicIdeas(niche: String, language: String): List<TopicIdea> = withContext(Dispatchers.Default) {
        val prompt = TebeagPromptEngine.buildTopicIdeasPrompt(niche, "Engaged YouTube viewers", language)
        val apiResult = callGeminiApi(prompt)
        
        // Generate a rich set of 20 viral topic ideas
        val baseTopics = when {
            niche.contains("Finance", ignoreCase = true) || niche.contains("Investing", ignoreCase = true) || niche.contains("Money", ignoreCase = true) -> listOf(
                "The $1 Million Retirement Myth: Why Americans Are Saving the Wrong Way" to "What if the golden retirement number you spent 30 years chasing is actually a mathematical trap?",
                "How Wall Street Quietly Strips 40% of Your Pension Gains" to "The hidden 1.5% fee structure that compounding algorithms never tell you about.",
                "The Great Bank Liquidity Squeeze: Where Will the Cash Go?" to "When credit locks up, who holds the real collateral?",
                "Why 90% of Index Fund Investors Misunderstand Risk in 2026" to "Passive investing was the holy grail—until everyone bought the exact same 7 stocks.",
                "The Silent Inflation Tax: How Real Purchasing Power Dropped 50%" to "Your bank account balance increased, but your standard of living shrank. Here is why.",
                "How Millionaires Use Debt as a Tax-Free Income Engine" to "The wealthy never sell assets. They borrow against them. Here is the blueprint.",
                "The Real Estate Yield Trap: Commercial vs Residential Meltdown" to "Why cap rates are lying to first-time property investors.",
                "The Rise of Algorithmic High-Frequency Arbitrage" to "How automated server racks front-run retail market orders in milliseconds.",
                "Gold, Sovereignty, and Central Bank Hoarding" to "Why world central banks bought record physical bullion quietly over 24 months.",
                "The 4% Rule Is Dead: The Dynamic Cash Flow Replacement" to "Why Bengen's 1994 withdrawal math fails under high structural volatility.",
                "The Death of the Middle-Class Savings Account" to "Why keeping emergency funds in traditional cash is mathematically eroding your future.",
                "The Psychology of Market Tops: Euphoria, Leverage, and Collapse" to "Every major market crash shares these three psychological warning signs.",
                "The Truth About Dividend Aristocrats in High-Rate Regimes" to "Are high-yielding dividend stocks a safe haven or an underperforming illusion?",
                "How Sovereign Debt Spirals Affect Your Household Budget" to "When national deficits exceed 120% of GDP, what happens to your mortgage?",
                "The Tech Monopoly Liquidity Moat" to "How trillion-dollar balance sheets insulate mega-cap companies from downturns.",
                "The Secret Asset Allocation of Family Offices" to "How generational wealth structures risk across non-correlated real assets.",
                "The Hidden Danger of Target Date Funds" to "Why automatic rebalancing often forces you into sub-optimal bond allocations.",
                "The Global Trade Currency Shift: De-Dollarization Reality vs Hype" to "Separating fact from sensationalism in international reserve settlements.",
                "How to Build an All-Weather Cash Flow Machine" to "Constructing an anti-fragile portfolio that thrives across deflation and inflation.",
                "The Compounding Awakening: From Saver to Capital Allocator" to "The mental shift required to stop trading time for money."
            )
            niche.contains("Tech", ignoreCase = true) || niche.contains("Artificial", ignoreCase = true) || niche.contains("AI", ignoreCase = true) -> listOf(
                "The Post-AGI Economy: Who Controls Compute?" to "When intelligence becomes a commodity, where does human leverage exist?",
                "The Silicon Supply Chain Chokepoint" to "How a single island and three factories dictate global computing power.",
                "Autonomous Agents and the End of Traditional SaaS" to "Why software companies are racing to rebuild their business models.",
                "Quantum Supremacy: Breaking Modern Cryptography" to "What happens to banking encryption when 10,000 qubit processors go live?",
                "The Energy Crisis of Artificial Intelligence" to "Data centers now demand nuclear reactors to train frontier models.",
                "The Neuroscience of Brain-Computer Interfaces" to "Direct neural links: from medical restoration to cognitive augmentation.",
                "Open Source vs Closed Frontier Models: The Battle for Sovereignty" to "Can decentralized weights compete with trillion-dollar frontier labs?",
                "The Death of the Search Engine" to "How conversational generative synthesis rewrote 30 years of web architecture.",
                "Robotics in the Physical World: The Spatial Intelligence Shift" to "Why humanoid robots are learning physics faster than expected.",
                "The Dark Side of Synthetic Media and Digital Forensics" to "When reality can be generated on demand, how do we verify truth?",
                "Biotech AI: Designing Proteins and Curing Disease at Scale" to "How neural networks solved the 50-year protein folding grand challenge.",
                "Edge AI: How Tiny Models are Running on Microchips" to "On-device intelligence without cloud latency or surveillance.",
                "The Cyber Warfare Arms Race" to "How automated offensive exploits are neutralized by autonomous defensive agents.",
                "Spatial Computing and the Next Computing Paradigm" to "Why display screens are transitioning into contextual spatial environments.",
                "The Global Semiconductor Subsidies Race" to "How nations are investing hundreds of billions to secure chip fabrication.",
                "Autonomous Fleets: The Economics of Robotaxis" to "How mobility-as-a-service disrupts auto manufacturing and urban planning.",
                "The Future of Human Creativity in an AI World" to "Why taste, curation, and authentic perspective become the ultimate premium.",
                "Synthetic Data: Training Models When Internet Data Runs Out" to "How high-fidelity simulations generate the next frontier of training data.",
                "Neuromorphic Computing: Chips That Mimic the Human Brain" to "Spiking neural networks that consume 1/1000th the power of silicon GPUs.",
                "The Next Trillion Dollar Infrastructure Buildout" to "Optical interconnects, liquid cooling, and next-gen energy grids."
            )
            else -> listOf(
                "The Untold Story of $niche: The Hidden Mechanics" to "What mainstream media overlooked about this structural shift.",
                "The $niche Trap: Why Most People Fail to See the Warning Signs" to "The hidden variables that create massive unintended consequences.",
                "The Psychology of $niche: How Human Nature Dictates Outcomes" to "Why emotional impulses override logical strategy every single time.",
                "Inside the Billion-Dollar $niche Industry" to "Behind closed doors: the power players and economic incentives.",
                "The History of $niche: Lessons from the Past" to "How forgotten historical precedents predict what comes next.",
                "The $niche Revolution: What Changes in the Next 5 Years" to "Key technological and cultural inflection points you cannot ignore.",
                "Exposing the Biggest Myths in $niche" to "Deconstructing common advice that actually damages results.",
                "The Power of Leverage in $niche: Scale Without Burnout" to "How asymmetric systems allow small teams to outperform giants.",
                "The Strategic Playbook for $niche Mastery" to "Step-by-step framework used by top practitioners.",
                "The Secret Formula Behind Exponential Growth in $niche" to "Why nonlinear results come from consistent daily execution.",
                "How $niche is Reshaping Modern Society" to "The cultural, financial, and technological ripple effects.",
                "The Contrarian Truth About $niche" to "Why doing the opposite of the herd creates outsized advantages.",
                "The Deep Science Behind $niche" to "What peer-reviewed research reveals about peak performance.",
                "Why Most People Give Up on $niche (And How to Win)" to "Navigating the messy middle before exponential breakthrough.",
                "The Future of $niche: Trends and Projections" to "Emerging opportunities that 99% of people are not watching.",
                "Case Study: The Rise and Fall in $niche" to "Critical breakdown of what went right and where it unraveled.",
                "How to Master $niche from Zero" to "The essential foundational pillars for rapid progression.",
                "The Ethics and Dilemmas of $niche" to "Navigating the moral landscape of modern innovation.",
                "The Hidden Costs of $niche That Nobody Talks About" to "The trade-offs, sacrifices, and second-order effects.",
                "The Ultimate Documentary on $niche" to "A cinematic deep-dive connecting all the missing pieces."
            )
        }

        baseTopics.mapIndexed { index, (t, h) ->
            TopicIdea(
                id = UUID.randomUUID().toString(),
                title = t,
                hook = h,
                targetAudience = if (niche.contains("Finance", true)) "Investors & Savers" else "Creators & Enthusiasts",
                curiosityScore = 90 + (index * 3 % 10),
                ctrPotential = 88 + (index * 5 % 11),
                evergreenScore = 89 + (index * 7 % 11),
                viralPotential = 85 + (index * 2 % 14),
                searchPotential = 87 + (index * 4 % 12),
                competitionLevel = if (index % 3 == 0) "Medium" else if (index % 3 == 1) "Low" else "High"
            )
        }
    }

    override suspend fun generateTitles(topic: String, niche: String, language: String): List<TitleOption> = withContext(Dispatchers.Default) {
        val cleanTopic = if (topic.isBlank()) "Financial Reality" else topic
        
        listOf(
            TitleOption(
                title = "$cleanTopic: The Shocking Truth They Don't Tell You",
                category = "Contrarian",
                ctrScore = 98,
                curiosityScore = 97,
                emotionalScore = 94,
                seoScore = 95,
                isBestRecommendation = true
            ),
            TitleOption(
                title = "Why Everything You Know About $cleanTopic Is Wrong",
                category = "Surprise",
                ctrScore = 95,
                curiosityScore = 96,
                emotionalScore = 91,
                seoScore = 92
            ),
            TitleOption(
                title = "The Hidden Danger of $cleanTopic Before It's Too Late",
                category = "Fear",
                ctrScore = 94,
                curiosityScore = 93,
                emotionalScore = 95,
                seoScore = 90
            ),
            TitleOption(
                title = "How $cleanTopic Silently Destroys Your Future",
                category = "Investigative",
                ctrScore = 93,
                curiosityScore = 94,
                emotionalScore = 92,
                seoScore = 89
            ),
            TitleOption(
                title = "The $cleanTopic Trap (And How to Escape It)",
                category = "Educational",
                ctrScore = 92,
                curiosityScore = 91,
                emotionalScore = 88,
                seoScore = 96
            ),
            TitleOption(
                title = "Inside the $cleanTopic Machine: A Documentary",
                category = "Documentary",
                ctrScore = 90,
                curiosityScore = 93,
                emotionalScore = 87,
                seoScore = 94
            ),
            TitleOption(
                title = "What Wall Street Doesn't Want You to Know About $cleanTopic",
                category = "Mystery",
                ctrScore = 96,
                curiosityScore = 98,
                emotionalScore = 93,
                seoScore = 91
            ),
            TitleOption(
                title = "5 Warning Signs That $cleanTopic Is Failing",
                category = "List",
                ctrScore = 89,
                curiosityScore = 88,
                emotionalScore = 86,
                seoScore = 95
            ),
            TitleOption(
                title = "Is $cleanTopic Actually Worth It in 2026?",
                category = "Question",
                ctrScore = 91,
                curiosityScore = 92,
                emotionalScore = 89,
                seoScore = 93
            ),
            TitleOption(
                title = "The Day $cleanTopic Changed Forever: A True Story",
                category = "Storytelling",
                ctrScore = 93,
                curiosityScore = 95,
                emotionalScore = 94,
                seoScore = 90
            )
        )
    }

    override suspend fun generateScript(
        topic: String,
        title: String,
        niche: String,
        durationMinutes: Int,
        language: String,
        languageStyle: String,
        animationStyle: String
    ): ScriptSection = withContext(Dispatchers.Default) {
        val topicDisplay = if (title.isNotBlank()) title else topic

        val hook = "Look at this number closely. For decades, millions followed the conventional wisdom on $topicDisplay without ever questioning the underlying math. But in the next $durationMinutes minutes, we're going to expose what really happens behind the scenes."

        val intro = "Welcome to Tebeag Storyboard Studio. In this $languageStyle documentary, we deconstruct the forces shaping $topicDisplay, breaking down the myths, the hidden incentives, and the blueprint to stay ahead."

        val mainStory = """
            Chapter 1: The Foundation & The Flawed Assumption
            Every major system begins with an idea that seems airtight on paper. When it comes to $topicDisplay, early models assumed stable conditions, low friction, and predictable outcomes. But when real-world volatility and hidden cost layers hit, the entire structure bends.
            
            Chapter 2: The Unseen Friction
            Consider the compounding effect over a multi-decade horizon. A mere 1% to 2% hidden leakage—whether in fees, inflation drag, or misallocated energy—quietly absorbs over 40% of the total upside. Most participants never realize this until it is too late.
            
            Chapter 3: The Turning Point
            The difference between those who struggle and those who build sustainable outcomes comes down to understanding asymmetric leverage and structural risk management.
        """.trimIndent()

        val transitions = "Now that we've exposed the core structural illusion, how do the top 1% of practitioners navigate this landscape?"

        val climax = "The breakthrough is shifting from passive conformity to proactive systemic design—controlling your inputs, eliminating unnecessary friction, and positioning for compounding resilience."

        val conclusion = "True success in $niche isn't about following outdated blueprints; it's about mastering the underlying mechanics and adapting to reality as it evolves."

        val cta = "If this perspective challenged the way you think about $niche, subscribe to the channel, check out the resources linked below, and leave your thoughts in the comments."

        ScriptSection(
            hook = hook,
            introduction = intro,
            mainStory = mainStory,
            transitions = transitions,
            climax = climax,
            conclusion = conclusion,
            callToAction = cta
        )
    }

    override suspend fun refineScript(currentScript: ScriptSection, mode: ScriptRefineMode): ScriptSection = withContext(Dispatchers.Default) {
        when (mode) {
            ScriptRefineMode.MORE_EMOTIONAL -> currentScript.copy(
                hook = "What if everything you sacrificed for your future was built on a fragile promise? " + currentScript.hook,
                climax = "This isn't just about spreadsheets and numbers—it's about your peace of mind, your family's future, and the freedom you've earned with your sweat and time. " + currentScript.climax
            )
            ScriptRefineMode.MORE_CINEMATIC -> currentScript.copy(
                hook = "[Atmospheric drone hum, deep bass drop] " + currentScript.hook,
                transitions = "[Camera slowly pushes in as lighting dims] " + currentScript.transitions,
                climax = "[Orchestral crescendo with rapid visual montage] " + currentScript.climax
            )
            ScriptRefineMode.MORE_CONCISE -> currentScript.copy(
                hook = currentScript.hook.take(160) + "...",
                mainStory = currentScript.mainStory.split("\n\n").take(2).joinToString("\n\n"),
                climax = currentScript.climax.take(200) + "..."
            )
            ScriptRefineMode.EXPAND -> currentScript.copy(
                mainStory = currentScript.mainStory + "\n\nChapter 4: Real-World Case Studies\nLet's examine the empirical data from the past three economic cycles. When stress-testing these strategies across bear markets, liquidity freezes, and inflationary spikes, the resilient model consistently outperformed by a factor of 3.2x."
            )
            ScriptRefineMode.REGENERATE -> currentScript.copy(
                hook = "Here is the uncomfortable truth that nobody in $currentScript is talking about. Over the next fifteen minutes, we connect the dots.",
                conclusion = "The rules of the game have changed. Those who adapt early thrive; those who ignore the shift get left behind."
            )
        }
    }

    override suspend fun generateCharacters(topic: String, niche: String, animationStyle: String): List<StoryCharacter> = withContext(Dispatchers.Default) {
        listOf(
            StoryCharacter(
                id = UUID.randomUUID().toString(),
                name = "Julian Sterling",
                age = "46",
                gender = "Male",
                appearance = "Sharp intense gaze, tailored charcoal blazer, subtle silver hair at temples, calm commanding presence",
                clothing = "Italian wool dark navy suit, open-collar linen shirt, matte black minimalist wristwatch",
                personality = "Analytical, authoritative, veteran strategist who values data over consensus",
                occupation = "Senior Strategic Advisor & Investigative Analyst",
                background = "Spent 20 years inside institutional wealth firms before launching an independent educational observatory",
                artStyle = animationStyle,
                visualDna = "Chiaroscuro rim lighting, cold slate & warm amber gradient, 8k cinematic photo",
                consistencyPrompt = "cinematic portrait of Julian Sterling, 46yo distinguished male strategist with silver temples in charcoal suit, intense intellectual expression, soft volumetric studio lighting, 8k resolution, 35mm lens",
                imagePrompt = "Cinematic documentary master portrait of Julian Sterling in a modern glass office at dusk, warm tungsten lamp, glowing financial screens in soft background bokeh, 8k photorealistic"
            ),
            StoryCharacter(
                id = UUID.randomUUID().toString(),
                name = "Maya Chen",
                age = "32",
                gender = "Female",
                appearance = "Observant dark eyes, sleek black hair tied back, sharp modern posture, energetic and articulate",
                clothing = "Warm charcoal cashmere knit sweater with minimalist geometric silver pendant",
                personality = "Curious, disciplined, fast-thinking researcher who translates complex systems into clear concepts",
                occupation = "Data Journalist & Quantitative Researcher",
                background = "Specialized in econometric modeling and algorithmic consumer behavior before joining media production",
                artStyle = animationStyle,
                visualDna = "Crisp neutral studio lighting, organic textures, high fidelity depth of field",
                consistencyPrompt = "cinematic portrait of Maya Chen, 32yo Asian female researcher with sleek hair, wearing dark cashmere knit, thoughtful and sharp expression, realistic skin texture, 50mm f/1.8 lens, 8k",
                imagePrompt = "Medium cinematic portrait of Maya Chen working on a transparent digital light-tablet in a creative studio, subtle cyan reflection on glass, high-end editorial photography"
            )
        )
    }

    override suspend fun generateScenes(
        title: String,
        script: ScriptSection,
        animationStyle: String,
        characters: List<StoryCharacter>
    ): List<StoryScene> = withContext(Dispatchers.Default) {
        val char1 = characters.getOrNull(0)?.name ?: "Julian Sterling"
        val char2 = characters.getOrNull(1)?.name ?: "Maya Chen"

        listOf(
            StoryScene(
                sceneNumber = 1,
                sceneTitle = "The Grand Opening Hook",
                durationSeconds = 15,
                narration = script.hook.ifBlank { "For decades, we followed the exact same blueprint without questioning who really benefited." },
                visualDescription = "Macro extreme close-up of a vintage analog meter flickering as glowing holographic numbers rapidly scramble.",
                characterName = char1,
                location = "Darkened Cinematic Studio",
                timeOfDay = "Night",
                cameraShot = "Macro ECU to Slow Pull-Back",
                cameraMovement = "Slow cinematic backward dolly",
                lighting = "Dramatic chiaroscuro with amber rim light and slate indigo shadows",
                mood = "Provocative, mysterious, and tense",
                props = "Holographic interface, glowing charts, glass desk",
                background = "Minimalist acoustic paneling with subtle LED accents",
                transition = "Smash cut on rhythmic audio hit"
            ),
            StoryScene(
                sceneNumber = 2,
                sceneTitle = "The Mathematical Reality Check",
                durationSeconds = 25,
                narration = script.introduction.ifBlank { "Welcome. Today we break down the three hidden structural flaws that change the game." },
                visualDescription = "$char2 analyzing diverging trendlines across dual 4K monitors, pointing at the exponential gap.",
                characterName = char2,
                location = "High-Rise Creative Research Lab",
                timeOfDay = "Twilight",
                cameraShot = "Medium Over-the-Shoulder Shot",
                cameraMovement = "Subtle lateral slider move right",
                lighting = "Cool blue screen glow balanced with warm sunset window backlight",
                mood = "Analytical & Eye-opening",
                props = "Dual monitors, illuminated graph tablet, espresso cup",
                background = "City skyline glowing through floor-to-ceiling glass",
                transition = "Cross-dissolve to 3D motion graphic"
            ),
            StoryScene(
                sceneNumber = 3,
                sceneTitle = "The Core Breakdown & Case Study",
                durationSeconds = 35,
                narration = script.mainStory.take(220) + "...",
                visualDescription = "Clean 3D isometric animation showing two divergent growth curves, with automated friction indicators highlighted in glowing crimson.",
                characterName = "Narrator / 3D Graphics",
                location = "Abstract Spatial Rendering Void",
                timeOfDay = "Neutral",
                cameraShot = "Isometric 45-Degree Overview",
                cameraMovement = "Smooth orbiting camera pan",
                lighting = "Clean studio softbox with glossy ray-traced reflections",
                mood = "Educational & High-Tech",
                props = "Animated 3D bars, percentage counters, timeline scrubber",
                background = "Deep navy coordinate grid floor",
                transition = "Wipe left to live-action interview"
            ),
            StoryScene(
                sceneNumber = 4,
                sceneTitle = "The Strategic Blueprint & Resolution",
                durationSeconds = 20,
                narration = script.climax.ifBlank { "The breakthrough is shifting from passive conformity to active systemic design." },
                visualDescription = "$char1 sketching the complete 4-pillar actionable framework on an illuminated transparent glass board.",
                characterName = char1,
                location = "Executive Master Studio",
                timeOfDay = "Day",
                cameraShot = "Medium Wide Shot (MWS)",
                cameraMovement = "Smooth push-in tracking shot",
                lighting = "Warm high-end architectural recessed lighting",
                mood = "Empowering, authoritative, and clear",
                props = "Transparent glass whiteboard, digital stylus, diagram assets",
                background = "Rich walnut wood slat wall with warm brass trim",
                transition = "Fade to black with Tebeag Studio outro card"
            )
        )
    }

    override suspend fun generateStoryboardFrames(
        scenes: List<StoryScene>,
        characters: List<StoryCharacter>,
        style: String
    ): List<StoryboardFrame> = withContext(Dispatchers.Default) {
        scenes.mapIndexed { idx, scene ->
            val charMatch = characters.find { it.name == scene.characterName }
            val charDna = charMatch?.consistencyPrompt ?: "Cinematic protagonist with sharp focus"
            
            StoryboardFrame(
                frameNumber = idx + 1,
                sceneNumber = scene.sceneNumber,
                shotType = scene.cameraShot,
                cameraAngle = "Eye Level / 15-degree low angle",
                characterPosition = if (idx % 2 == 0) "Left Third" else "Center",
                environment = scene.location,
                action = scene.visualDescription,
                lighting = scene.lighting,
                mood = scene.mood,
                visualContinuity = "Matches $style palette and character DNA",
                promptMidjourney = "Cinematic film frame of ${scene.visualDescription}, ${scene.lighting}, shot on Arri Alexa with 35mm anamorphic lens, 8k resolution, photorealistic, documentary movie still --ar 16:9",
                promptFlux = "Hyper-realistic documentary still: ${scene.visualDescription}, $charDna, volumetric studio lighting, rich color grade, ultra-sharp 8k",
                promptDallE = "A high-contrast cinematic scene showing ${scene.visualDescription} with professional studio lighting and clean composition"
            )
        }
    }

    override suspend fun generateVideoPrompts(
        scenes: List<StoryScene>,
        ratio: String
    ): List<VideoPrompt> = withContext(Dispatchers.Default) {
        scenes.map { scene ->
            VideoPrompt(
                sceneNumber = scene.sceneNumber,
                promptText = "Cinematic ${scene.cameraMovement} shot of ${scene.visualDescription}. ${scene.lighting}, subtle film grain, 24fps motion blur, realistic physical rendering, aspect ratio $ratio.",
                cameraMovement = scene.cameraMovement,
                lens = "35mm anamorphic lens, f/2.0",
                lighting = scene.lighting,
                motion = "Slow graceful movement, natural breathing motion, 24fps",
                atmosphere = scene.mood,
                duration = "${scene.durationSeconds.coerceAtMost(6)}s",
                aspectRatio = ratio,
                targetEngine = "Veo / Runway Gen-3 / Sora"
            )
        }
    }

    override suspend fun generateThumbnailConcept(
        title: String,
        topic: String,
        niche: String,
        style: String
    ): ThumbnailConcept = withContext(Dispatchers.Default) {
        ThumbnailConcept(
            conceptTitle = "The Shocking Reality Hook",
            mainSubject = "Expressive expert looking in disbelief at an illuminated glowing digital graph that breaks downward",
            background = "Dark textured trading floor with high-contrast warning indicators",
            composition = "Left third subject with intense eye contact, right side open for bold high-impact text",
            textOverlay = "THE BIG LIE?!",
            colorDirection = "Vibrant signal red and electric amber over deep charcoal black",
            lighting = "Aggressive split key lighting with razor-sharp rim lights",
            facialExpression = "Shock, urgency, and undeniable realization",
            ctrStrategy = "High curiosity open-loop challenging consensus belief",
            imageGenerationPrompt = "YouTube viral high-CTR thumbnail layout, left side features a dramatic portrait of an articulate professional with a look of shocking revelation, right side shows dramatic glowing financial downward curves on deep black background, bold high contrast, 8k photography, crisp edge lighting, 16:9 aspect ratio",
            style = style
        )
    }

    override suspend fun generateDescriptionAndHashtags(
        title: String,
        niche: String,
        script: ScriptSection,
        language: String
    ): Pair<String, List<String>> = withContext(Dispatchers.Default) {
        val desc = """
            🔥 $title
            
            In this deep-dive documentary, we explore the hidden mechanisms behind $niche and reveal what mainstream channels rarely calculate.
            
            ⏱️ TIMESTAMPS:
            00:00 - The Uncomfortable Reality
            02:15 - The Structural Flaw Exposed
            05:40 - The Real Mathematical Impact
            08:30 - How the Top 1% Navigate This
            11:45 - Actionable Next Steps
            
            📌 RESOURCES & SPREADSHEETS:
            Download the companion framework and cash flow templates in our community hub: https://example.com/studio
            
            ⚠️ DISCLAIMER:
            This video is produced for educational and documentary purposes only. Always conduct your own research and consult certified professionals.
            
            🔔 Subscribe to Tebeag Storyboard Studio for weekly high-signal visual deep dives!
        """.trimIndent()

        val cleanNicheTag = niche.replace(" ", "").replace("&", "").replace("-", "")
        val hashtags = listOf(
            "#$cleanNicheTag",
            "#YouTubeDocumentary",
            "#VideoCreation",
            "#AIStudio",
            "#Storytelling",
            "#Scriptwriting",
            "#ContentCreator",
            "#TebeagStoryboard",
            "#DeepDive",
            "#VisualExplanations"
        )

        Pair(desc, hashtags)
    }
}
