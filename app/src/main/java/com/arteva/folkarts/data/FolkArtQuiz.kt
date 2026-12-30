package com.arteva.folkarts.data

import androidx.compose.ui.graphics.Color
import com.arteva.folkarts.ui.theme.BrownUmber
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val tradition: String,
    val accent: Color
)

val folkArtQuizQuestions = listOf(
    QuizQuestion(
        id = "q_kolam",
        question = "Which traditional material is commonly used to draw morning Kolam patterns in Tamil Nadu?",
        options = listOf("Charcoal sticks", "Coarse rice flour", "Oil paint", "Wax chalk"),
        correctIndex = 1,
        explanation = "Edible rice flour creates crisp white patterns and also feeds ants, birds, and tiny insects.",
        tradition = "Kolam",
        accent = GoldAntique
    ),
    QuizQuestion(
        id = "q_warli",
        question = "Warli folk paintings are famous for using which three simple geometric shapes?",
        options = listOf(
            "Hexagon, star, and oval",
            "Circle, triangle, and square",
            "Diamond, pentagon, and cross",
            "Spiral, wave, and rectangle"
        ),
        correctIndex = 1,
        explanation = "Circles represent the sun and moon, triangles represent mountains and trees, and squares frame sacred spaces.",
        tradition = "Warli",
        accent = BrownUmber
    ),
    QuizQuestion(
        id = "q_karagattam",
        question = "During Karagattam, what do dancers gracefully balance on their heads?",
        options = listOf(
            "A wooden shield",
            "A flower-adorned pot (karagam)",
            "A brass trumpet",
            "A woven basket of leaves"
        ),
        correctIndex = 1,
        explanation = "Performed in honour of rain goddess Mariamman, the weighted pot is balanced without using the hands.",
        tradition = "Karagattam",
        accent = TerracottaDeep
    ),
    QuizQuestion(
        id = "q_thappattam",
        question = "Which ancient circular frame drum drives the high-energy rhythm of Thappattam?",
        options = listOf("Tabla", "Parai", "Sitar", "Flute"),
        correctIndex = 1,
        explanation = "The parai drum is mentioned in ancient Sangam literature and historically announced village gatherings and festivals.",
        tradition = "Thappattam",
        accent = GoldAntique
    ),
    QuizQuestion(
        id = "q_madhubani",
        question = "From which Indian state did Madhubani (Mithila) painting originate?",
        options = listOf("Kerala", "Bihar", "Gujarat", "Assam"),
        correctIndex = 1,
        explanation = "Born in the Mithila region of Bihar, Madhubani began as auspicious wall murals painted for weddings and festivals.",
        tradition = "Madhubani",
        accent = TerracottaPrimary
    ),
    QuizQuestion(
        id = "q_pattachitra",
        question = "How is the cotton cloth prepared before painting a traditional Pattachitra scroll?",
        options = listOf(
            "Soaked in lemon juice only",
            "Layered with chalk and tamarind-seed glue",
            "Pressed with iron wax",
            "Painted directly on wet silk"
        ),
        correctIndex = 1,
        explanation = "After coating with chalk and tamarind paste, the cloth is burnished smooth with a stone.",
        tradition = "Pattachitra",
        accent = GoldAntique
    ),
    QuizQuestion(
        id = "q_therukoothu",
        question = "What does the Tamil name 'Therukoothu' literally translate to?",
        options = listOf("Forest song", "Street theatre", "Clay sculpture", "Morning dance"),
        correctIndex = 1,
        explanation = "Therukoothu unfolds in open village squares under the stars with music, glittering crowns, and epic storytelling.",
        tradition = "Therukoothu",
        accent = TerracottaPrimary
    ),
    QuizQuestion(
        id = "q_gond",
        question = "What signature visual technique fills the bold outlines inside Gond Art?",
        options = listOf(
            "Solid metallic leaf",
            "Rhythmic dots, dashes, and fine lines",
            "Watercolor washes only",
            "Stitched cotton thread"
        ),
        correctIndex = 1,
        explanation = "Each Gond painter uses personal rhythmic fill patterns to give nature, birds, and trees a living shimmer.",
        tradition = "Gond Art",
        accent = TerracottaDeep
    )
)
