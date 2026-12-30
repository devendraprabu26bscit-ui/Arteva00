package com.arteva.folkarts.data

import androidx.compose.ui.graphics.Color
import com.arteva.folkarts.ui.theme.BrownUmber
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary

data class FolkArtStory(
    val id: String,
    val traditionId: String,
    val title: String,
    val subtitle: String,
    val region: String,
    val readTime: String,
    val accent: Color,
    val teaser: String,
    val paragraphs: List<String>,
    val takeaway: String
)

val curatedStories = listOf(
    FolkArtStory(
        id = "story_kolam",
        traditionId = "kolam",
        title = "The Dawn Threshold of Rice & Geometry",
        subtitle = "Behind Kolam",
        region = "Tamil Nadu",
        readTime = "2 min read",
        accent = GoldAntique,
        teaser = "Before the sun rises over quiet streets, a pinch of rice flour becomes a daily offering to both guests and tiny creatures.",
        paragraphs = listOf(
            "Long before a village wakes, doorways across Tamil Nadu are sprinkled with water and swept clean. In the cool half-light of dawn, women kneel at the threshold and let coarse rice flour slip between thumb and forefinger, turning empty ground into a lattice of evenly spaced dots called pulli.",
            "From those dots emerge continuous, looping curves that never leave a loose end. Folklore says a closed loop keeps out restlessness while inviting welcome and balance. As a quiet act of math and memory, elders pass intricate patterns down through practice—no ruler, no eraser, only steady rhythm.",
            "By midday, footsteps soften the design and ants gather the flour. That impermanence is the heart of Kolam: beauty does not need to last forever to bless a home or feed the living world around it."
        ),
        takeaway = "Kolam blends geometry, hospitality, and quiet generosity into a single morning ritual."
    ),
    FolkArtStory(
        id = "story_therukoothu",
        traditionId = "therukoothu",
        title = "When the Village Street Becomes a Stage",
        subtitle = "Behind Therukoothu",
        region = "Tamil Nadu",
        readTime = "2 min read",
        accent = TerracottaPrimary,
        teaser = "As dusk settles, oil lamps glow, wooden crowns shimmer with mirror foil, and an entire street turns into a theatre of epics.",
        paragraphs = listOf(
            "In rural Tamil Nadu, the most memorable stories were never locked behind velvet curtains. They unfolded directly under the stars in open village squares, where Therukoothu—literally 'street theatre'—brought neighbours together after the day's work.",
            "Performers spend hours painting bold colors on their faces and tying towering wooden crowns inlaid with glittering foil. Each hue signals a character's spirit before a single word is spoken, helping even distant spectators follow the moral drama.",
            "Driven by the pulse of the mrdangam and harmonium, the actors sing, spin, and improvise witty dialogue until first light. Through laughter and epic emotion alike, Therukoothu has kept Tamil oral storytelling alive for generations."
        ),
        takeaway = "Therukoothu turns shared public space into a living archive of song, drama, and memory."
    ),
    FolkArtStory(
        id = "story_karagattam",
        traditionId = "karagattam",
        title = "Dancing With the Rain's Blessing",
        subtitle = "Behind Karagattam",
        region = "Tamil Nadu",
        readTime = "2 min read",
        accent = TerracottaDeep,
        teaser = "In reverence to the rain goddess Mariamman, dancers balance a flower-crowned pot through leaps and rapid drumbeats.",
        paragraphs = listOf(
            "When dry summer winds lingered over agrarian towns, temple festivals called for Karagattam. The tradition honors Mariamman, the goddess of rain and fertility, whose blessing sustained fields, cattle, and village wells.",
            "At the center of the dance sits the karagam—a pot carefully weighted with grain or water, wrapped in fragrant jasmine and marigold garlands, and topped with a tapered floral spire. Balancing it without a hand requires total stillness at the crown and fearless energy below.",
            "As nadaswaram melodies climb and thavil drums accelerate, performers bend low, leap, and twirl in unison with the crowd's cheers. Every steady step celebrates grace under pressure and gratitude for the monsoon."
        ),
        takeaway = "Karagattam transforms devotion for rain and harvest into breathtaking poise and rhythm."
    ),
    FolkArtStory(
        id = "story_madhubani",
        traditionId = "madhubani",
        title = "Walls Painted for Weddings & Gods",
        subtitle = "Behind Madhubani",
        region = "Bihar",
        readTime = "2 min read",
        accent = TerracottaPrimary,
        teaser = "In the Mithila region, freshly plastered mud walls once became glowing canvases for blessings, lotuses, and sacred geometry.",
        paragraphs = listOf(
            "According to regional lore, Mithila's art blossomed centuries ago when homes were decorated with auspicious murals for royal and family weddings. Inside cool courtyards, women dipped bamboo twigs and cotton swabs into pigments ground from flowers, soot, and turmeric.",
            "A defining hallmark of Madhubani is its joyful fullness: fish for fertility, peacocks for love, sun and moon for constancy, and delicate double borders framing every corner. Empty space is patiently woven with fine hatching or vivid washes of earth color.",
            "When droughts in the 1960s encouraged artisans to paint on handmade paper, those intimate courtyard blessings traveled far beyond village walls—carrying Mithila's visual poetry to galleries around the world."
        ),
        takeaway = "What began as a family blessing on mud walls became an enduring voice for rural women artists."
    ),
    FolkArtStory(
        id = "story_warli",
        traditionId = "warli",
        title = "The Circle of the Tarpa Harvest",
        subtitle = "Behind Warli",
        region = "Maharashtra",
        readTime = "2 min read",
        accent = BrownUmber,
        teaser = "Two triangles, a circle, and white rice paste on red ochre earth are enough to capture an entire village dancing as one.",
        paragraphs = listOf(
            "High in the green Sahyadri hills, the Warli community tells its stories with striking simplicity. Using red ochre mud as a backdrop and ground white rice paste painted with a chewed bamboo stick, artists capture harvest, forest life, and celebration.",
            "Notice how the human figures hold hands in a winding spiral around the Tarpa wind instrument player. That continuous ring reflects a deep philosophy: no single dancer stands above another, and the village moves together like the turning of the seasons.",
            "Even the shapes carry quiet meaning—triangles mirror mountains and sacred trees, circles trace the sun and moon, and square enclosures frame life's milestones."
        ),
        takeaway = "Warli reminds us that the simplest shapes can express the deepest sense of community."
    ),
    FolkArtStory(
        id = "story_pattachitra",
        traditionId = "pattachitra",
        title = "Scrolls That Remember the Temple",
        subtitle = "Behind Pattachitra",
        region = "Odisha",
        readTime = "2 min read",
        accent = GoldAntique,
        teaser = "Cotton cloth stiffened with chalk and tamarind seed glue becomes a jewel-toned stage for Odisha's oldest legends.",
        paragraphs = listOf(
            "In the quiet lanes of Raghurajpur near Puri, painting begins long before a brush touches color. Chitrakar families paste layers of cotton cloth together with tamarind-seed glue, coat them with white chalk, and burnish the surface with smooth river stones until it feels like parchment.",
            "Working without pencil drafts, master artisans border the canvas first—creating a sacred frame—before painting mythological episodes in steady black ink, natural reds, deep yellows, and crisp white accents.",
            "Rooted in the temple rituals of Lord Jagannath, Pattachitra scrolls once served as portable visual epics for pilgrims who could carry temple stories home across distant towns."
        ),
        takeaway = "Patient preparation and disciplined linework turn simple cloth into heirloom storytelling."
    ),
    FolkArtStory(
        id = "story_gond",
        traditionId = "gond_art",
        title = "Every Creature Holds a Spirit",
        subtitle = "Behind Gond Art",
        region = "Madhya Pradesh",
        readTime = "2 min read",
        accent = TerracottaDeep,
        teaser = "Across central India, forests come alive with birds, trees, and spirits woven from rhythmic dots and sweeping lines.",
        paragraphs = listOf(
            "Among the Pardhan Gond storytellers of central India, songs and images have always traveled side by side. Guided by the belief that seeing a good image invites good fortune, families adorned their doorways with vibrant animals, plants, and folklore.",
            "Once a bold outline is drawn, the true magic begins inside it. Every artist develops a personal signature fill—tiny dashes, concentric ripples, scales, or clustered dots—breathing shimmer and movement into antlers, leaves, and wings.",
            "In Gond imagination, trees shelter hummingbirds, rivers remember ancestors, and nature is never merely a background; it is a living neighbour full of voice and grace."
        ),
        takeaway = "Gond art turns rhythmic patterns into a loving portrait of the living forest."
    ),
    FolkArtStory(
        id = "story_thappattam",
        traditionId = "thappattam",
        title = "Heartbeat of the Ancient Parai",
        subtitle = "Behind Thappattam",
        region = "Tamil Nadu",
        readTime = "2 min read",
        accent = GoldAntique,
        teaser = "Mentioned in ancient Sangam poetry, the circular parai drum once carried news, celebration, and courage across entire villages.",
        paragraphs = listOf(
            "Before bells or broadcasts, the resonant voice of the parai frame drum echoed across Tamil landscapes. Ancient Sangam verses describe its sound announcing royal proclamations, harvest gatherings, and solemn rites alike.",
            "Held vertically against the chest, the taut drumhead is struck with two slender sticks—one drawing deep earthy tones from the center, the other snapping crisp rhythms along the rim.",
            "In Thappattam, music and motion become inseparable. Dancers leap, spin, and trade lightning-fast beat patterns, turning an age-old instrument of communication into an unforgettable pulse of collective pride."
        ),
        takeaway = "Thappattam carries the unbroken rhythmic heartbeat of ancient Tamil public life."
    )
)
