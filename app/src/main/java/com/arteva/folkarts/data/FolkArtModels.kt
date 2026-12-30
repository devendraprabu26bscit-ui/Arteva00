package com.arteva.folkarts.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.arteva.folkarts.R
import com.arteva.folkarts.ui.theme.BrownUmber
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary

data class FolkArtTradition(
    val id: String,
    val title: String,
    val origin: String,
    val category: String,
    val filterTags: List<String> = emptyList(),
    val description: String,
    val accent: Color,
    @DrawableRes val imageRes: Int,
    val imageUrl: String = "",
    val history: String,
    val materials: List<String>,
    val techniques: String,
    val culturalImportance: String
)

data class FolkArtCategory(
    val name: String,
    val subtitle: String,
    val accent: Color
)

val artevaCategories = listOf(
    FolkArtCategory(
        name = "Painting",
        subtitle = "Scrolls & murals",
        accent = TerracottaPrimary
    ),
    FolkArtCategory(
        name = "Dance",
        subtitle = "Rhythm & grace",
        accent = TerracottaDeep
    ),
    FolkArtCategory(
        name = "Music",
        subtitle = "Drums & beats",
        accent = GoldAntique
    ),
    FolkArtCategory(
        name = "Crafts",
        subtitle = "Clay, weave & kolam",
        accent = BrownUmber
    ),
    FolkArtCategory(
        name = "Storytelling",
        subtitle = "Epics & folklore",
        accent = TerracottaPrimary
    ),
    FolkArtCategory(
        name = "Traditional Performance",
        subtitle = "Stage & ritual",
        accent = GoldAntique
    )
)

val curatedTraditions = listOf(
    FolkArtTradition(
        id = "kolam",
        title = "Kolam",
        origin = "Tamil Nadu, India",
        category = "Crafts",
        filterTags = listOf("Crafts", "Floor Art"),
        description = "Traditional geometric rice-flour patterns drawn at dawn around dot grids to welcome prosperity and harmony.",
        accent = GoldAntique,
        imageRes = R.drawable.art_kolam,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/d/d6/Kolam_outside_a_house_in_tamil_nadu.jpg",
        history = "Practiced across South India for centuries, Kolam is deeply woven into daily Tamil household life. Passed from mothers and grandmothers to younger generations, its intricate mathematical symmetry appears every morning on freshly swept thresholds.",
        materials = listOf("Coarse rice flour", "Coloured rangoli powders", "Natural red ochre (kaavi)", "Wet rice paste"),
        techniques = "Artists first plot a precise grid of dots (pulli), then draw continuous, unbroken loops and symmetrical curves freehand between the fingers without lifting the hand or leaving open ends.",
        culturalImportance = "Kolam symbolizes auspiciousness, mathematical beauty, and generosity toward nature—using edible rice flour feeds ants, birds, and small insects as a quiet daily act of harmony."
    ),
    FolkArtTradition(
        id = "therukoothu",
        title = "Therukoothu",
        origin = "Tamil Nadu, India",
        category = "Traditional Performance",
        filterTags = listOf("Traditional Performance", "Storytelling", "Theatre"),
        description = "Vibrant open-air street theatre uniting song, dance, ornate crowns, and epic mythological storytelling.",
        accent = TerracottaPrimary,
        imageRes = R.drawable.art_therukoothu,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/5/58/Therukoothu_Therukoothu_-_Make_up.jpg",
        history = "Literally meaning 'street theatre', Therukoothu emerged in rural Tamil Nadu as an accessible nightly performance tradition. For generations, village troupes have staged episodes from the Mahabharata and local epics under starlit skies.",
        materials = listOf("Wooden crowns (kireedam)", "Mirror & gilt foil", "Natural face pigments", "Mrdangam, harmonium & cymbals"),
        techniques = "Performances unfold from dusk until dawn, blending improvised prose dialogue, classical-folk song, rhythmic spinning footwork, and larger-than-life makeup that signals each character's moral nature.",
        culturalImportance = "Therukoothu preserves Tamil oral literature, strengthens community bonds during temple and harvest festivals, and offers sharp social commentary alongside sacred storytelling."
    ),
    FolkArtTradition(
        id = "karagattam",
        title = "Karagattam",
        origin = "Tamil Nadu, India",
        category = "Dance",
        filterTags = listOf("Dance", "Traditional Performance"),
        description = "Graceful folk dance performed while balancing a flower-adorned pot in homage to rain goddess Mariamman.",
        accent = TerracottaDeep,
        imageRes = R.drawable.art_karagattam,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/3/3c/Dancers%2CKarakattam%2CTamil_Nadu358.jpg",
        history = "Rooted in ancient agrarian worship in southern Tamil Nadu, Karagattam honors Mariamman, the goddess of rain and fertility. Historically performed during temple festivals to invoke abundant monsoons, it evolved into both sacred and theatrical forms.",
        materials = listOf("Decorated earthen or brass pot", "Fresh jasmine & marigold garlands", "Bamboo frame cone", "Nadaswaram & thavil drums"),
        techniques = "Performers balance the weighted pot (karagam) effortlessly on their heads without touching it with their hands—executing leaps, knee-bends, and lively turns in tight sync with percussion cues.",
        culturalImportance = "Karagattam celebrates devotion, balance, and rural resilience, keeping centuries-old village festival rhythms vibrant for modern audiences."
    ),
    FolkArtTradition(
        id = "oyilattam",
        title = "Oyilattam",
        origin = "Tamil Nadu, India",
        category = "Dance",
        filterTags = listOf("Dance", "Traditional Performance"),
        description = "Known as the dance of grace, where rows of performers weave synchronized footwork with fluttering scarves.",
        accent = BrownUmber,
        imageRes = R.drawable.art_oyilattam,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/8/80/OYILATTAM_%28Tamil_culture%29.jpg",
        history = "Originating in the southern districts of Tamil Nadu such as Madurai, Tirunelveli, and Tiruchirappalli, Oyilattam evolved as a celebratory community line dance honoring regional deities and heroic ballads.",
        materials = listOf("Bright silk handkerchiefs", "Ankle bells (salangai)", "Traditional veshti & sash", "Thavil & percussion drums"),
        techniques = "Dancers stand in neat rows waving colored cloths in unison while progressing through accelerating tempos—interlocking footwork, turns, and gentle swaying movements that echo classical poise.",
        culturalImportance = "Emphasizing collective discipline and joyful rhythm, Oyilattam unites generations during temple celebrations, cultural parades, and community milestones."
    ),
    FolkArtTradition(
        id = "thappattam",
        title = "Thappattam",
        origin = "Tamil Nadu, India",
        category = "Music",
        filterTags = listOf("Music", "Traditional Performance", "Dance"),
        description = "Energetic folk percussion dance driven by the resonant parai frame drum during village festivals and rituals.",
        accent = GoldAntique,
        imageRes = R.drawable.art_thappattam,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/4/4d/Parai_attam.jpg",
        history = "Centered around the ancient parai—one of the oldest percussion instruments mentioned in Sangam literature—Thappattam historically served to announce important village news, processions, and festival ceremonies across Tamil Nadu.",
        materials = listOf("Neem-wood circular frame", "Taut natural drumhead", "Thin bamboo & wooden drumsticks", "Ankle bells"),
        techniques = "Players hold the drum vertically against the torso and strike contrasting center and rim tones with two sticks while leaping, spinning, and shifting formations in powerful polyrhythms.",
        culturalImportance = "Thappattam is a vivid emblem of Tamil musical heritage, community solidarity, and expressive grassroots storytelling that continues to energize contemporary festivals."
    ),
    FolkArtTradition(
        id = "madhubani",
        title = "Madhubani",
        origin = "Bihar, India",
        category = "Painting",
        filterTags = listOf("Painting", "Storytelling"),
        description = "Intricate geometric and nature motifs painted with natural pigments and bamboo nibs.",
        accent = TerracottaPrimary,
        imageRes = R.drawable.art_madhubani,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/e/ef/Madhubani_painting%2C_Bihar.jpg",
        history = "Also known as Mithila painting, Madhubani originated in the Mithila region of Bihar. Traditionally created by women on the mud walls of homes for weddings and seasonal rites, it gained worldwide acclaim when transferred onto handmade paper and cloth.",
        materials = listOf("Handmade paper or cotton cloth", "Natural plant & mineral pigments", "Bamboo twigs & cotton swabs", "Rice paste & lampblack"),
        techniques = "Artists construct dense compositions with bold double outlines and fine hatching (katchni) or vivid flat fills (bharni), leaving virtually no empty space around sacred lotuses, fish, peacocks, and deities.",
        culturalImportance = "Madhubani expresses harmony between humanity, nature, and divinity while providing vital economic empowerment and global recognition to rural women artisans."
    ),
    FolkArtTradition(
        id = "warli",
        title = "Warli",
        origin = "Maharashtra, India",
        category = "Painting",
        filterTags = listOf("Painting", "Storytelling"),
        description = "Minimalist white-on-ochre compositions celebrating harvest, rhythm, and community life.",
        accent = BrownUmber,
        imageRes = R.drawable.art_warli,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/2/27/Warli_art.jpg",
        history = "Created by the indigenous Warli community in the Sahyadri hills of Maharashtra, this visual language dates back centuries. Murals were traditionally painted on hut walls during harvest celebrations and weddings to honor Mother Nature.",
        materials = listOf("Red ochre clay & mud base", "Ground white rice paste", "Water & tree gum binder", "Chewed bamboo stick brush"),
        techniques = "Using a remarkably spare vocabulary of circles (sun and moon), triangles (mountains and trees), and squares (sacred enclosures), artists depict rhythmic Tarpa dance circles and scenes of everyday farming life.",
        culturalImportance = "Warli art embodies egalitarian community spirit and deep ecological reverence, translating transient tribal wall murals into timeless contemporary design."
    ),
    FolkArtTradition(
        id = "pattachitra",
        title = "Pattachitra",
        origin = "Odisha, India",
        category = "Painting",
        filterTags = listOf("Painting", "Storytelling"),
        description = "Scroll paintings rich in mythological storytelling and crisp gold-toned borders.",
        accent = GoldAntique,
        imageRes = R.drawable.art_pattachitra,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/4/41/Pattachitra_of_Jagannath.jpg",
        history = "Rooted in the temple culture of Puri and the artisan village of Raghurajpur, Pattachitra ('cloth picture') has thrived since ancient times alongside the Jagannath tradition. Chitrakar families still preserve its disciplined visual grammar.",
        materials = listOf("Treated cotton canvas (patta)", "Chalk & tamarind seed glue", "Stone & vegetable pigments", "Fine squirrel-hair brushes"),
        techniques = "Cloth is layered with chalk and tamarind paste, then burnished smooth with stone. Artists draw crisp black borders first, fill flat jewel-toned hues, and finish with delicate white highlights and lacquer protection.",
        culturalImportance = "Pattachitra serves as both sacred iconography and visual literature, anchoring Odisha's temple festivals and sustaining hereditary artisan communities."
    ),
    FolkArtTradition(
        id = "gond_art",
        title = "Gond Art",
        origin = "Madhya Pradesh, India",
        category = "Painting",
        filterTags = listOf("Painting", "Storytelling"),
        description = "Storytelling murals filled with rhythmic dots, dashes, and fine lines celebrating nature, wildlife, and folklore.",
        accent = TerracottaDeep,
        imageRes = R.drawable.art_gond_art,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/b/b2/Gond_Painting.JPG",
        history = "Practiced by the Pardhan Gond community of central India, Gond art grew from traditional mud-wall decorations tied to oral ballads and animist beliefs. In the late 20th century, master painters brought its vibrant forms to canvas and paper.",
        materials = listOf("Canvas or handmade paper", "Earth & natural plant dyes", "Acrylic pigments (modern)", "Fine pointed brushes & pens"),
        techniques = "Artists first sketch bold, fluid silhouettes of trees, birds, deer, and spirits, then fill every form with signature inner patterns—concentric lines, dots, dashes, and scales—that give the image living movement.",
        culturalImportance = "Guided by the belief that seeing a good image brings good fortune, Gond art preserves indigenous folklore and ecological wisdom through striking visual poetry."
    ),
    FolkArtTradition(
        id = "ikat",
        title = "Pochampally Ikat",
        origin = "Telangana, India",
        category = "Crafts",
        filterTags = listOf("Crafts", "Textiles"),
        description = "Resist-dyed handloom weaves renowned for bold geometric rhythms and earthy dyes.",
        accent = TerracottaPrimary,
        imageRes = R.drawable.art_ikat,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/8/80/Saree_Weaving_by_Handloom.jpg",
        history = "Flourishing in Bhoodan Pochampally and neighboring weaving clusters of Telangana, this double-ikat tradition blends centuries-old resist-dyeing mastery with crisp geometric patterning prized across India and abroad.",
        materials = listOf("Fine cotton or mulberry silk yarn", "Natural & mineral vat dyes", "Rubber/thread resist ties", "Traditional wooden pit loom"),
        techniques = "Warp and weft yarns are meticulously bundled, tied according to a plotted grid, and dyed in successive baths before weaving—creating the signature softly feathered geometric edges on the finished cloth.",
        culturalImportance = "Recognized with a Geographical Indication (GI) tag, Pochampally Ikat reflects extraordinary mathematical precision and anchors generations of handloom weaver livelihoods."
    ),
    FolkArtTradition(
        id = "kalamkari",
        title = "Kalamkari",
        origin = "Andhra Pradesh, India",
        category = "Crafts",
        filterTags = listOf("Crafts", "Storytelling", "Textiles"),
        description = "Hand-painted cotton fabrics dyed with tamarind-pen outlines and botanical extracts.",
        accent = BrownUmber,
        imageRes = R.drawable.art_kalamkari,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/7/7d/Kalamkari_painting.jpg",
        history = "Named from 'kalam' (pen) and 'kari' (craft), Kalamkari evolved in temple towns like Srikalahasti and coastal Machilipatnam. Storytellers once carried painted cloth scrolls to illustrate epic songs for village audiences.",
        materials = listOf("Unbleached cotton fabric", "Myrobalan & buffalo milk bath", "Bamboo/tamarind kalam pen", "Madder, indigo & turmeric dyes"),
        techniques = "Cloth undergoes repeated washing, sun-bleaching, and milk-myrobalan soaking so natural dyes bond permanently. Outlines are drawn freehand with fermented iron-jaggery ink before sequential hand-painting and boiling.",
        culturalImportance = "Kalamkari fuses narrative art, botanical chemistry, and sustainable textile heritage, keeping slow handcrafted dyeing alive in a fast-fashion world."
    ),
    FolkArtTradition(
        id = "terracotta_pottery",
        title = "Bankura Terracotta",
        origin = "West Bengal, India",
        category = "Crafts",
        filterTags = listOf("Crafts", "Pottery"),
        description = "Hand-sculpted kiln-fired horses and vessels symbolizing devotion and craft lineage.",
        accent = TerracottaDeep,
        imageRes = R.drawable.art_terracotta_pottery,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/8/86/Bankura_Terracotta_Horses.jpg",
        history = "Centered in the village of Panchmura in West Bengal's Bankura district, these iconic elongated clay horses and temple sculptures grew out of folk votive offerings made by Kumbhakar potters.",
        materials = listOf("Alluvial river clay", "Fine sand & water temper", "Natural ochre slip", "Wood-fired earthen kiln"),
        techniques = "Potters throw individual hollow segments—legs, torso, arched neck, and ornate ears—on a hand-turned wheel, join them seamlessly with wet clay, add stamped motifs, and slow-fire them to a warm terracotta hue.",
        culturalImportance = "A celebrated symbol of Indian folk craft, Bankura Terracotta bridges everyday utility, village ritual devotion, and sculptural artistry."
    ),
    FolkArtTradition(
        id = "jaipur_pottery",
        title = "Jaipur Pottery",
        origin = "Rajasthan, India",
        category = "Crafts",
        filterTags = listOf("Crafts", "Pottery"),
        description = "Glazed quartz-clay vessels patterned with floral arabesques and mineral pigments.",
        accent = TerracottaPrimary,
        imageRes = R.drawable.art_jaipur_pottery,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/5/5e/Blue_pottery_from_Jaipur.jpg",
        history = "Influenced by Turko-Persian glazing traditions introduced to North India and patronized by the royal court of Jaipur in the 19th century, this distinctive craft uses quartz stone paste instead of ordinary earthen clay.",
        materials = listOf("Powdered quartz stone", "Multani mitti & glass powder", "Mineral & oxide pigments", "Transparent glaze slip"),
        techniques = "The dough is pressed into moulds, dried, hand-smoothed with sandpaper, painted with intricate floral motifs using fine squirrel-hair brushes, glazed, and fired at low temperature for a luminous, crack-resistant finish.",
        culturalImportance = "Jaipur's glazed pottery showcases centuries of cross-cultural artistic exchange and continues to be a proud emblem of Rajasthani craft identity."
    ),
    FolkArtTradition(
        id = "chhau_masks",
        title = "Chhau Masks",
        origin = "Purulia, India",
        category = "Crafts",
        filterTags = listOf("Crafts", "Traditional Performance", "Masks"),
        description = "Expressive clay-and-paper dance masks adorned with antique gold and natural lac.",
        accent = GoldAntique,
        imageRes = R.drawable.art_chhau_masks,
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/a/a2/Chhau_Mask.jpg",
        history = "Crafted primarily in the artisan village of Charida in Purulia, West Bengal, Chhau masks are inseparable from the vigorous, acrobatic Purulia Chhau dance performed during the Chaitra Parva spring festival.",
        materials = listOf("Sticky river clay", "Layered papier-mache & muslin", "Natural ash & chalk coat", "Bright lac, sequins & beads"),
        techniques = "Artisans sculpt a clay face mould, apply successive layers of damp paper and cotton cloth with flour paste, sun-dry and detach the shell, smooth it with chalk, and paint bold eyes, crowns, and gilded ornamentation.",
        culturalImportance = "Chhau masks transform ordinary performers into mythic heroes and deities, safeguarding a thrilling synthesis of sculpture, theatre, and martial dance."
    )
)

/**
 * Instant, case-insensitive filter matching folk art name (title), category, and origin.
 * Results are ranked so name prefix matches appear before category or description matches.
 */
fun filterTraditions(
    traditions: List<FolkArtTradition>,
    query: String,
    category: String = "All"
): List<FolkArtTradition> {
    val trimmed = query.trim().lowercase()
    return traditions
        .asSequence()
        .filter { item ->
            category == "All" ||
                item.category.equals(category, ignoreCase = true) ||
                item.filterTags.any { it.equals(category, ignoreCase = true) }
        }
        .mapNotNull { item ->
            if (trimmed.isEmpty()) {
                item to 0
            } else {
                val titleLower = item.title.lowercase()
                val categoryLower = item.category.lowercase()
                val tagsLower = item.filterTags.map { it.lowercase() }
                val originLower = item.origin.lowercase()
                val descLower = item.description.lowercase()
                val rank = when {
                    titleLower == trimmed -> 0
                    titleLower.startsWith(trimmed) -> 1
                    titleLower.contains(trimmed) -> 2
                    categoryLower.startsWith(trimmed) || tagsLower.any { it.startsWith(trimmed) } -> 3
                    categoryLower.contains(trimmed) || tagsLower.any { it.contains(trimmed) } -> 4
                    originLower.contains(trimmed) -> 5
                    descLower.contains(trimmed) -> 6
                    else -> return@mapNotNull null
                }
                item to rank
            }
        }
        .sortedBy { it.second }
        .map { it.first }
        .toList()
}
