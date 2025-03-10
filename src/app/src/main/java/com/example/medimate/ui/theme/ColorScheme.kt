import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ExtendedColorScheme(
    val taskCompleted: Color,
    val taskNone: Color,
    val taskPartial: Color,
    val base: ColorScheme
)

val LocalExtendedColorScheme = staticCompositionLocalOf {
    ExtendedColorScheme(
        taskCompleted = Color.Unspecified,
        taskNone = Color.Unspecified,
        taskPartial = Color.Unspecified,
        base = lightColorScheme()
    )
}

val ColorScheme.taskCompleted: Color
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColorScheme.current.taskCompleted

val ColorScheme.taskNone: Color
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColorScheme.current.taskNone

val ColorScheme.taskPartial: Color
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColorScheme.current.taskPartial