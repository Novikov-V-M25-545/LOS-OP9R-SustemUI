package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderKt$slideOnKeyEvents$2 implements Function1 {
    public /* synthetic */ boolean $enabled;
    public /* synthetic */ Function0 $onValueChangeFinishedState;
    public /* synthetic */ Function1 $onValueChangeState;
    public /* synthetic */ boolean $reverseDirection;
    public /* synthetic */ int $steps;
    public /* synthetic */ float $value;
    public /* synthetic */ ClosedFloatingPointRange $valueRange;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
        float f = this.$value;
        Function1 function1 = this.$onValueChangeState;
        ClosedFloatingPointRange closedFloatingPointRange = this.$valueRange;
        if (!this.$enabled) {
            return Boolean.FALSE;
        }
        if (function1 == null) {
            return Boolean.FALSE;
        }
        int iM525getTypeZmokQxo = KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent);
        boolean z = false;
        if (iM525getTypeZmokQxo == 2) {
            ClosedFloatRange closedFloatRange = (ClosedFloatRange) closedFloatingPointRange;
            float f2 = closedFloatRange._endInclusive;
            float f3 = closedFloatRange._start;
            float fAbs = Math.abs(f2 - f3);
            int i = this.$steps;
            float f4 = fAbs / (i > 0 ? i + 1 : 100);
            int i2 = this.$reverseDirection ? -1 : 1;
            long jKey = Key_androidKt.Key(keyEvent.getKeyCode());
            if (Key.m522equalsimpl0(jKey, Key.DirectionUp)) {
                function1.invoke(RangesKt.coerceIn(Float.valueOf((i2 * f4) + f), closedFloatingPointRange));
            } else if (Key.m522equalsimpl0(jKey, Key.DirectionDown)) {
                function1.invoke(RangesKt.coerceIn(Float.valueOf(f - (i2 * f4)), closedFloatingPointRange));
            } else if (Key.m522equalsimpl0(jKey, Key.DirectionRight)) {
                function1.invoke(RangesKt.coerceIn(Float.valueOf((i2 * f4) + f), closedFloatingPointRange));
            } else if (Key.m522equalsimpl0(jKey, Key.DirectionLeft)) {
                function1.invoke(RangesKt.coerceIn(Float.valueOf(f - (i2 * f4)), closedFloatingPointRange));
            } else if (Key.m522equalsimpl0(jKey, Key.MoveHome)) {
                function1.invoke(Float.valueOf(f3));
            } else if (Key.m522equalsimpl0(jKey, Key.MoveEnd)) {
                function1.invoke(Float.valueOf(closedFloatRange._endInclusive));
            } else if (Key.m522equalsimpl0(jKey, Key.PageUp)) {
                function1.invoke(RangesKt.coerceIn(Float.valueOf(f - (RangesKt.coerceIn(r8 / 10, 1, 10) * f4)), closedFloatingPointRange));
            } else if (Key.m522equalsimpl0(jKey, Key.PageDown)) {
                function1.invoke(RangesKt.coerceIn(Float.valueOf((RangesKt.coerceIn(r8 / 10, 1, 10) * f4) + f), closedFloatingPointRange));
            }
            z = true;
        } else if (iM525getTypeZmokQxo == 1) {
            long jKey2 = Key_androidKt.Key(keyEvent.getKeyCode());
            if (Key.m522equalsimpl0(jKey2, Key.DirectionUp) || Key.m522equalsimpl0(jKey2, Key.DirectionDown) || Key.m522equalsimpl0(jKey2, Key.DirectionRight) || Key.m522equalsimpl0(jKey2, Key.DirectionLeft) || Key.m522equalsimpl0(jKey2, Key.MoveHome) || Key.m522equalsimpl0(jKey2, Key.MoveEnd) || Key.m522equalsimpl0(jKey2, Key.PageUp) || Key.m522equalsimpl0(jKey2, Key.PageDown)) {
                Function0 function0 = this.$onValueChangeFinishedState;
                if (function0 != null) {
                    function0.invoke();
                }
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
