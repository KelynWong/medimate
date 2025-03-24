
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ExtendedColorScheme(
    val taskCompleted: Color,
    val taskNone: Color,
    val taskPartial: Color,
    val cyanGreen: Color,
    val cyanGreenBG: Color,
    val orange: Color,
    val orangeBG: Color,
    val purple: Color,
    val purpleBG: Color,
    val base: ColorScheme
)

val LocalExtendedColorScheme = staticCompositionLocalOf {
    ExtendedColorScheme(
        taskCompleted = Color.Unspecified,
        taskNone = Color.Unspecified,
        taskPartial = Color.Unspecified,
        cyanGreen = Color.Unspecified,
        cyanGreenBG = Color.Unspecified,
        orange = Color.Unspecified,
        orangeBG = Color.Unspecified,
        purple = Color.Unspecified,
        purpleBG = Color.Unspecified,
        base = lightColorScheme()
    )
}