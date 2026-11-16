package com.example.sunwakeup.ui

import android.hardware.display.DisplayManager
import android.os.Handler
import android.os.Looper
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.util.lerp
import com.example.sunwakeup.data.ClockItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/** How long a part of the clock takes to turn round when the phone is turned. */
private const val TURN_MS = 450

/**
 * Turns the parts of the clock by themselves when the phone is turned. The page's window switches to
 * the new way round at once, without the phone's own animation spinning the whole screen; each part
 * then starts out exactly where it was on the glass and turns and slides to its place in the new layout.
 * The light behind is one even colour, so it needn't move at all.
 */
class ScreenTurn internal constructor(private val scope: CoroutineScope) {
    /** The display's rotation, in quarter turns, as last told; read while measuring, to measure again when it changes. */
    internal val rotation = mutableIntStateOf(0)

    private val progress = Animatable(1f)
    /** A turn has been seen but its animation hasn't started yet: the parts stay where they were till then. */
    private var pending = false
    /** The rotation and size the clock was last laid out at. */
    private var frame: Pair<Int, IntSize>? = null
    /** Where each part was last drawn: its centre and angle. */
    private val shown = HashMap<ClockItem, Pair<Offset, Float>>()
    /** Where each part starts out on the turned screen. */
    private val from = HashMap<ClockItem, Pair<Offset, Float>>()

    /** The clock is being laid out on a screen [size] big, turned [quarter] quarter turns. */
    internal fun onFrame(quarter: Int, size: IntSize) {
        val last = frame
        frame = quarter to size
        if (last == null) return
        val (lastQuarter, lastSize) = last
        val delta = (quarter - lastQuarter).mod(4)
        if (delta == 0) return
        // The new rotation and the new size can arrive one after the other; wait until they agree.
        val sameShape = (size.width > size.height) == (lastSize.width > lastSize.height)
        if (sameShape != (delta == 2)) {
            frame = last
            return
        }
        val lastPanel = panelSize(lastQuarter, lastSize)
        val panel = panelSize(quarter, size)
        from.clear()
        shown.forEach { (item, at) ->
            val (center, angle) = at
            from[item] = fromPanel(toPanel(center, lastQuarter, lastPanel), quarter, panel) to
                angle + 90f * (lastQuarter - quarter)
        }
        pending = true
        scope.launch {
            progress.snapTo(0f)
            pending = false
            progress.animateTo(1f, tween(TURN_MS, easing = FastOutSlowInEasing))
        }
    }

    /** Where to draw [item] now, given its [center] and [angle] in the current layout. */
    internal fun place(item: ClockItem, center: Offset, angle: Float): Pair<Offset, Float> {
        val p = progress.value.let { if (pending) 0f else it }
        val start = from[item]
        val drawn = if (start == null || p >= 1f) {
            center to angle
        } else {
            // The short way round to the new angle.
            val startAngle = angle + ((start.second - angle + 180f).mod(360f) - 180f)
            lerp(start.first, center, p) to lerp(startAngle, angle, p)
        }
        shown[item] = drawn
        return drawn
    }
}

/** A [ScreenTurn] following the display this composition is shown on. */
@Composable
fun rememberScreenTurn(): ScreenTurn {
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    val turn = remember { ScreenTurn(scope) }
    DisposableEffect(view) {
        val displays = view.context.getSystemService(DisplayManager::class.java)
        fun update() {
            view.display?.let { turn.rotation.intValue = it.rotation }
        }
        val listener = object : DisplayManager.DisplayListener {
            override fun onDisplayChanged(displayId: Int) = update()
            override fun onDisplayAdded(displayId: Int) {}
            override fun onDisplayRemoved(displayId: Int) {}
        }
        update()
        displays.registerDisplayListener(listener, Handler(Looper.getMainLooper()))
        onDispose { displays.unregisterDisplayListener(listener) }
    }
    return turn
}

/** The display's size as it lies in the hand upright, from a screen [size] big turned [quarter] quarter turns. */
private fun panelSize(quarter: Int, size: IntSize) =
    if (quarter % 2 == 1) Size(size.height.toFloat(), size.width.toFloat()) else Size(size.width.toFloat(), size.height.toFloat())

/** A point on the screen turned [quarter] quarter turns, as a point on the [panel] itself. */
private fun toPanel(p: Offset, quarter: Int, panel: Size) = when (quarter) {
    1 -> Offset(panel.width - p.y, p.x)
    2 -> Offset(panel.width - p.x, panel.height - p.y)
    3 -> Offset(p.y, panel.height - p.x)
    else -> p
}

/** A point on the [panel], as a point on the screen turned [quarter] quarter turns. */
private fun fromPanel(n: Offset, quarter: Int, panel: Size) = when (quarter) {
    1 -> Offset(n.y, panel.width - n.x)
    2 -> Offset(panel.width - n.x, panel.height - n.y)
    3 -> Offset(panel.height - n.y, n.x)
    else -> n
}
