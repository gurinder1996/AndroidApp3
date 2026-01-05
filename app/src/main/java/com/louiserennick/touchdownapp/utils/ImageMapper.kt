package com.louiserennick.touchdownapp.utils

import com.louiserennick.touchdownapp.R

// ImageMapper utility function to map JSON image names to drawable resource IDs
// This helper prevents crashes when loading images from the assets JSON files
// If an image name is not found, it returns the launcher icon as a safe fallback
fun getDrawableId(imageName: String): Int {
    return when (imageName.lowercase()) {

        // -----------------------------
        // PLAYERS (5 total)
        // JSON uses "player_1", "player_2", etc.
        // -----------------------------
        "player_1" -> R.drawable.player_1
        "player_2" -> R.drawable.player_2
        "player_3" -> R.drawable.player_3
        "player_4" -> R.drawable.player_4
        "player_5" -> R.drawable.player_5

        // -----------------------------
        // CATEGORY ICONS
        // -----------------------------
        "icon_whistle" -> R.drawable.category_whistle
        "icon_trophy" -> R.drawable.category_trophy
        "icon_ticket" -> R.drawable.category_ticket
        "icon_stopwatch" -> R.drawable.category_stopwatch
        "icon_shoulder_pads" -> R.drawable.category_shoulder_pads
        "icon_shoes" -> R.drawable.category_shoes
        "icon_ppe_facemask" -> R.drawable.category_ppe_facemask
        "icon_outerwear" -> R.drawable.category_outerwear

        // JSON typo support
        "icon_ersey" -> R.drawable.category_jersey
        "icon_jersey" -> R.drawable.category_jersey

        "icon_helmet" -> R.drawable.category_helmet
        "icon_gloves" -> R.drawable.category_gloves
        "icon_integrated_pad_girdle" -> R.drawable.category_pad_girdle
        "icon_football" -> R.drawable.category_football
        "icon_cheerleading_clothes" -> R.drawable.category_cheer_clothes
        "icon_cheerleading_gear" -> R.drawable.category_cheer_gear
        "icon_energy_drink" -> R.drawable.category_energy_drink

        // -----------------------------
        // BRANDS (16 total)
        // -----------------------------
        "brand_no01" -> R.drawable.brand_1
        "brand_no02" -> R.drawable.brand_2
        "brand_no03" -> R.drawable.brand_3
        "brand_no04" -> R.drawable.brand_4
        "brand_no05" -> R.drawable.brand_5
        "brand_no06" -> R.drawable.brand_6
        "brand_no07" -> R.drawable.brand_7
        "brand_no08" -> R.drawable.brand_8
        "brand_no09" -> R.drawable.brand_9
        "brand_no10" -> R.drawable.brand_10
        "brand_no11" -> R.drawable.brand_11
        "brand_no12" -> R.drawable.brand_12
        "brand_no13" -> R.drawable.brand_13
        "brand_no14" -> R.drawable.brand_14
        "brand_no15" -> R.drawable.brand_15
        "brand_no16" -> R.drawable.brand_16

        // -----------------------------
        // HELMETS (8 total)
        // JSON uses "helmet_1", "helmet_2", etc.
        // -----------------------------
        "helmet_1" -> R.drawable.helmet_1
        "helmet_2" -> R.drawable.helmet_2
        "helmet_3" -> R.drawable.helmet_3
        "helmet_4" -> R.drawable.helmet_4
        "helmet_5" -> R.drawable.helmet_5
        "helmet_6" -> R.drawable.helmet_6
        "helmet_7" -> R.drawable.helmet_7
        "helmet_8" -> R.drawable.helmet_8

        // -----------------------------
        // DEFAULT FALLBACK
        // If the image name doesn't match any case above, return the launcher icon
        // This prevents the app from crashing when an image is missing
        // -----------------------------
        else -> R.drawable.ic_launcher_foreground
    }
}





