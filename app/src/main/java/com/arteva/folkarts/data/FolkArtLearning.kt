package com.arteva.folkarts.data

import androidx.compose.ui.graphics.Color
import com.arteva.folkarts.ui.theme.BrownUmber
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary

data class LearningConcept(
    val id: String,
    val number: String,
    val eyebrow: String,
    val title: String,
    val simpleExplanation: String,
    val keyPoint: String,
    val exampleTraditionId: String,
    val exampleLabel: String,
    val accent: Color
)

data class CulturalFact(
    val id: String,
    val tradition: String,
    val region: String,
    val fact: String,
    val accent: Color
)

val learningConcepts = listOf(
    LearningConcept(
        id = "what_is_folk_art",
        number = "01",
        eyebrow = "BASICS",
        title = "What Makes Art 'Folk Art'?",
        simpleExplanation = "Folk art is created by everyday communities rather than formal royal courts or academies. Families pass patterns, songs, and skills directly from elders to children through daily practice and festivals.",
        keyPoint = "It is art made for community life, celebration, and shared memory.",
        exampleTraditionId = "madhubani",
        exampleLabel = "See Madhubani",
        accent = TerracottaPrimary
    ),
    LearningConcept(
        id = "sacred_geometry",
        number = "02",
        eyebrow = "PATTERNS",
        title = "Why Dots & Shapes Repeat",
        simpleExplanation = "Many folk arts use simple shapes like circles, triangles, and dot grids. Repeating curves help artists create balanced, symmetrical designs freehand—without needing rulers or stencils.",
        keyPoint = "Simple geometry makes beauty easy to remember and teach.",
        exampleTraditionId = "kolam",
        exampleLabel = "See Kolam",
        accent = GoldAntique
    ),
    LearningConcept(
        id = "earth_pigments",
        number = "03",
        eyebrow = "MATERIALS",
        title = "Colors From Nature",
        simpleExplanation = "Traditional artists craft dyes and paints from rice flour, red clay, turmeric, indigo leaves, charcoal soot, and tamarind seeds. These earthy pigments are eco-friendly and harmonize naturally with walls and cotton cloth.",
        keyPoint = "Every region's palette reflects the soil, plants, and minerals around it.",
        exampleTraditionId = "warli",
        exampleLabel = "See Warli",
        accent = BrownUmber
    ),
    LearningConcept(
        id = "rhythm_storytelling",
        number = "04",
        eyebrow = "PERFORMANCE",
        title = "Movement & Music as Stories",
        simpleExplanation = "Folk heritage is not only hung on walls—it is danced, drummed, and acted out in village streets. Costume colors, rhythmic drumbeats, and balanced props help crowds follow epic stories without reading a script.",
        keyPoint = "Live folk performance keeps oral literature vibrant for every generation.",
        exampleTraditionId = "therukoothu",
        exampleLabel = "See Therukoothu",
        accent = TerracottaDeep
    ),
    LearningConcept(
        id = "living_heritage",
        number = "05",
        eyebrow = "PRESERVATION",
        title = "Keeping Traditions Alive",
        simpleExplanation = "Today, folk artists adapt age-old craft traditions onto paper, scarves, murals, and digital archives. Learning the story behind each art form helps preserve artisan livelihoods and cultural pride.",
        keyPoint = "When a craft is understood and valued, it continues to thrive.",
        exampleTraditionId = "pattachitra",
        exampleLabel = "See Pattachitra",
        accent = GoldAntique
    )
)

val culturalFacts = listOf(
    CulturalFact(
        id = "fact_kolam",
        tradition = "Kolam",
        region = "Tamil Nadu",
        fact = "Because Kolam is drawn with edible rice flour, it doubles as a morning meal for ants, birds, and tiny insects—an everyday act of kindness to nature.",
        accent = GoldAntique
    ),
    CulturalFact(
        id = "fact_thappattam",
        tradition = "Thappattam",
        region = "Tamil Nadu",
        fact = "The circular parai drum used in Thappattam is one of South India's oldest percussion instruments, mentioned in ancient Sangam poetry over 2,000 years ago.",
        accent = TerracottaPrimary
    ),
    CulturalFact(
        id = "fact_warli",
        tradition = "Warli",
        region = "Maharashtra",
        fact = "Classic Warli painting uses just three basic geometric shapes—circle, triangle, and square—to draw entire forests, villages, harvests, and dances.",
        accent = BrownUmber
    ),
    CulturalFact(
        id = "fact_madhubani",
        tradition = "Madhubani",
        region = "Bihar",
        fact = "Artists traditionally leave almost no blank space on the page. Empty corners are filled with tiny flowers, leaves, fish, or fine geometric hatching.",
        accent = TerracottaDeep
    ),
    CulturalFact(
        id = "fact_pattachitra",
        tradition = "Pattachitra",
        region = "Odisha",
        fact = "Before painting a Pattachitra scroll, cotton cloth is layered with chalk and tamarind-seed glue, then polished with a smooth stone until it feels like parchment.",
        accent = GoldAntique
    ),
    CulturalFact(
        id = "fact_gond",
        tradition = "Gond Art",
        region = "Madhya Pradesh",
        fact = "Every Gond painter develops a personal signature fill pattern—like tiny dashes, ripples, dots, or fish scales—so each artist's work feels alive and unmistakable.",
        accent = TerracottaPrimary
    ),
    CulturalFact(
        id = "fact_karagattam",
        tradition = "Karagattam",
        region = "Tamil Nadu",
        fact = "Karagattam dancers balance a flower-crowned pot filled with water or grain on their heads throughout leaps and spins—without ever touching it with their hands.",
        accent = TerracottaDeep
    ),
    CulturalFact(
        id = "fact_kalamkari",
        tradition = "Kalamkari",
        region = "Andhra Pradesh",
        fact = "The name Kalamkari literally comes from 'kalam' (pen) and 'kari' (craft)—referring to bamboo or tamarind-twig pens dipped in fermented natural dyes.",
        accent = BrownUmber
    )
)
