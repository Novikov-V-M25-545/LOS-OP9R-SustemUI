package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MouseWheelScrollingLogic f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$FloatRef f$2;
    public /* synthetic */ ScrollingLogic f$3;
    public /* synthetic */ Ref$BooleanRef f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MouseWheelScrollingLogic mouseWheelScrollingLogic = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        Ref$FloatRef ref$FloatRef = this.f$2;
        ScrollingLogic scrollingLogic = this.f$3;
        Ref$BooleanRef ref$BooleanRef = this.f$4;
        float fFloatValue = ((Float) obj).floatValue();
        MouseWheelScrollingLogic.MouseWheelScrollDelta mouseWheelScrollDeltaSumOrNull = MouseWheelScrollingLogic.sumOrNull(mouseWheelScrollingLogic.channel);
        if (mouseWheelScrollDeltaSumOrNull != null) {
            mouseWheelScrollingLogic.trackVelocity(mouseWheelScrollDeltaSumOrNull);
            MouseWheelScrollingLogic.MouseWheelScrollDelta mouseWheelScrollDeltaPlus = ((MouseWheelScrollingLogic.MouseWheelScrollDelta) ref$ObjectRef.element).plus(mouseWheelScrollDeltaSumOrNull);
            ref$ObjectRef.element = mouseWheelScrollDeltaPlus;
            ref$FloatRef.element = scrollingLogic.m87toFloatk4lQ0M(scrollingLogic.m86reverseIfNeededMKHz9U(mouseWheelScrollDeltaPlus.value));
            ref$BooleanRef.element = !MouseWheelScrollableKt.access$isLowScrollingDelta(r0 - fFloatValue);
        }
        return Boolean.valueOf(mouseWheelScrollDeltaSumOrNull != null);
    }
}
