package com.android.mechanics.effects;

import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.builder.Effect;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RevealOnThreshold implements Effect {
    public float cornerMaxSize;
    public float minSize;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Defaults {
        public static final float MinSize = Dp.m739constructorimpl(8);
        public static final float CornerMaxSize = Dp.m739constructorimpl(32);
    }

    @Override // com.android.mechanics.spec.builder.Effect
    /* JADX INFO: renamed from: createSpec-5bR-uw0 */
    public final void mo872createSpec5bRuw0(MotionSpecBuilderImpl motionSpecBuilderImpl, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j) {
        float f3 = f2 - f;
        float fMo58toPx0680j_4 = motionSpecBuilderImpl.$$delegate_0.mo58toPx0680j_4(this.minSize);
        if (fMo58toPx0680j_4 > f3) {
            fMo58toPx0680j_4 = f3;
        }
        Mapping.Companion.getClass();
        Mapping mapping = Mapping.Companion.Zero;
        RevealOnThreshold$$ExternalSyntheticLambda0 revealOnThreshold$$ExternalSyntheticLambda0 = new RevealOnThreshold$$ExternalSyntheticLambda0();
        revealOnThreshold$$ExternalSyntheticLambda0.f$0 = f;
        revealOnThreshold$$ExternalSyntheticLambda0.f$1 = fMo58toPx0680j_4;
        revealOnThreshold$$ExternalSyntheticLambda0.f$2 = f3;
        VarHandle.storeStoreFence();
        List list = EmptyList.INSTANCE;
        motionSpecBuilderImpl.forward(mapping, SegmentHaptics$None.INSTANCE, list, revealOnThreshold$$ExternalSyntheticLambda0);
        motionSpecBuilderImpl.backward(mapping, list, revealOnThreshold$$ExternalSyntheticLambda0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RevealOnThreshold)) {
            return false;
        }
        RevealOnThreshold revealOnThreshold = (RevealOnThreshold) obj;
        return Dp.m740equalsimpl0(this.minSize, revealOnThreshold.minSize) && Dp.m740equalsimpl0(this.cornerMaxSize, revealOnThreshold.cornerMaxSize);
    }

    public final int hashCode() {
        float f = this.minSize;
        float f2 = Dp.Hairline;
        return Float.hashCode(this.cornerMaxSize) + (Float.hashCode(f) * 31);
    }

    public final String toString() {
        return MotionLayout$$ExternalSyntheticOutline0.m("RevealOnThreshold(minSize=", Dp.m741toStringimpl(this.minSize), ", cornerMaxSize=", Dp.m741toStringimpl(this.cornerMaxSize), ")");
    }
}
