package com.android.systemui.shared.clocks;

import android.util.MathUtils;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.android.compose.animation.scene.MovableElementContentScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlexClockFaceController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MovableElementContentScope f$0;
    public /* synthetic */ FlexClockViewGroup f$1;
    public /* synthetic */ Ref$FloatRef f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MovableElementContentScope movableElementContentScope = this.f$0;
        FlexClockViewGroup flexClockViewGroup = this.f$1;
        Ref$FloatRef ref$FloatRef = this.f$2;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (((LayoutCoordinates) obj).mo556localToWindowMKHz9U(0L) >> 32));
        TransitionState transitionState = movableElementContentScope.getLayoutState().getTransitionState();
        if (transitionState instanceof TransitionState.Transition) {
            float f = ref$FloatRef.element;
            TransitionState.Transition transition = (TransitionState.Transition) transitionState;
            float progress = ((fIntBitsToFloat - f) / transition.getProgress()) + ref$FloatRef.element;
            float progress2 = transition.getProgress();
            if (progress2 > 0.0f && progress2 < 1.0f) {
                float f2 = progress - f;
                List list = f2 > 0.0f ? FlexClockViewGroup.STEP_RIGHT_DELAYS : FlexClockViewGroup.STEP_LEFT_DELAYS;
                int i = 0;
                for (Object obj2 : flexClockViewGroup.getChildViews()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    flexClockViewGroup.digitOffsets.put(Integer.valueOf(((FlexClockTextView) obj2).getId()), Float.valueOf(((MathUtils.constrainedMap(0.0f, 1.0f, ((Number) list.get(i)).floatValue(), ((Number) list.get(i)).floatValue() + FlexClockViewGroup.STEP_ANIMATION_TIME, progress2) * f2) + f) - fIntBitsToFloat));
                    i = i2;
                }
                flexClockViewGroup.invalidate();
            } else if (flexClockViewGroup.digitOffsets.size() > 0) {
                flexClockViewGroup.digitOffsets.clear();
                flexClockViewGroup.invalidate();
            }
        } else {
            ref$FloatRef.element = fIntBitsToFloat;
            if (flexClockViewGroup.digitOffsets.size() > 0) {
                flexClockViewGroup.digitOffsets.clear();
                flexClockViewGroup.invalidate();
            }
        }
        return Unit.INSTANCE;
    }
}
