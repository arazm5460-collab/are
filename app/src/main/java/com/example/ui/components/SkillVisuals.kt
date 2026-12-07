package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Create
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Workspaces
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R
import com.example.model.SkillId
import com.example.model.WorldBackdropType

fun skillIconFor(skillId: SkillId): ImageVector = when (skillId) {
    SkillId.GRAPHIC_DESIGN -> Icons.Rounded.Palette
    SkillId.CODING -> Icons.Rounded.Code
    SkillId.PHOTOGRAPHY -> Icons.Rounded.CameraAlt
    SkillId.VIDEO_EDITING -> Icons.Rounded.Movie
    SkillId.ENGLISH -> Icons.Rounded.Translate
    SkillId.DRAWING -> Icons.Rounded.Brush
    SkillId.MUSIC -> Icons.Rounded.GraphicEq
    SkillId.WRITING -> Icons.Rounded.EditNote
    SkillId.PUBLIC_SPEAKING -> Icons.Rounded.RecordVoiceOver
    SkillId.COOKING -> Icons.Rounded.Restaurant
    SkillId.BUSINESS -> Icons.Rounded.Workspaces
    SkillId.ENTREPRENEURSHIP -> Icons.Rounded.RocketLaunch
    SkillId.PRODUCTIVITY -> Icons.Rounded.Timer
    SkillId.OTHER_SKILLS -> Icons.Rounded.AutoAwesome
}

@DrawableRes
fun backdropDrawableFor(type: WorldBackdropType): Int = when (type) {
    WorldBackdropType.DESIGN_STUDIO -> R.drawable.img_world_design_bg
    WorldBackdropType.CYBER_CODE -> R.drawable.img_world_code_bg
    WorldBackdropType.CREATIVE_STAGE -> R.drawable.img_world_creative_bg
}
