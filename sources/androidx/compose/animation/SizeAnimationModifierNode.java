package androidx.compose.animation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SizeAnimationModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
    public BiasAlignment alignment;
    public ParcelableSnapshotMutableState animData$delegate;
    public SpringSpec animationSpec;
    public long lookaheadConstraints;
    public boolean lookaheadConstraintsAvailable;
    public long lookaheadSize;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimData {
        public Animatable anim;
        public long startSize;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) obj;
            return this.anim.equals(animData.anim) && IntSize.m762equalsimpl0(this.startSize, animData.startSize);
        }

        public final int hashCode() {
            return Long.hashCode(this.startSize) + (this.anim.hashCode() * 31);
        }

        public final String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + ((Object) IntSize.m763toStringimpl(this.startSize)) + ')';
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(final MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0;
        char c;
        long j2;
        AnimData animData;
        long jM732constrain4WqzIAM;
        AnimData animData2;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.animData$delegate;
        if (measureScope.isLookingAhead()) {
            this.lookaheadConstraints = j;
            this.lookaheadConstraintsAvailable = true;
            placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        } else {
            placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(this.lookaheadConstraintsAvailable ? this.lookaheadConstraints : j);
        }
        final Placeable placeable = placeableMo549measureBRTryo0;
        long j3 = (((long) placeable.height) & 4294967295L) | (((long) placeable.width) << 32);
        if (measureScope.isLookingAhead()) {
            this.lookaheadSize = j3;
            c = ' ';
            jM732constrain4WqzIAM = j3;
            j2 = jM732constrain4WqzIAM;
        } else {
            c = ' ';
            j2 = j3;
            long j4 = !IntSize.m762equalsimpl0(this.lookaheadSize, AnimationModifierKt.InvalidSize) ? this.lookaheadSize : j2;
            AnimData animData3 = (AnimData) parcelableSnapshotMutableState.getValue();
            if (animData3 != null) {
                Animatable animatable = animData3.anim;
                AnimationState animationState = animatable.internalState;
                boolean z = (IntSize.m762equalsimpl0(j4, ((IntSize) animationState.value$delegate.getValue()).packedValue) || animatable.isRunning()) ? false : true;
                if (!IntSize.m762equalsimpl0(j4, ((IntSize) animatable.targetValue$delegate.getValue()).packedValue) || z) {
                    animData3.startSize = ((IntSize) animationState.value$delegate.getValue()).packedValue;
                    animData2 = animData3;
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new SizeAnimationModifierNode$animateTo$data$1$1(animData2, j4, this, null), 3);
                } else {
                    animData2 = animData3;
                }
                animData = animData2;
            } else {
                long j5 = 1;
                Animatable animatable2 = new Animatable(IntSize.m760boximpl(j4), VectorConvertersKt.IntSizeToVector, IntSize.m760boximpl((j5 & 4294967295L) | (j5 << 32)), null, 8);
                animData = new AnimData();
                animData.anim = animatable2;
                animData.startSize = j4;
                VarHandle.storeStoreFence();
            }
            parcelableSnapshotMutableState.setValue(animData);
            jM732constrain4WqzIAM = ConstraintsKt.m732constrain4WqzIAM(j, ((IntSize) animData.anim.internalState.value$delegate.getValue()).packedValue);
        }
        final int i = (int) (jM732constrain4WqzIAM >> c);
        final int i2 = (int) (jM732constrain4WqzIAM & 4294967295L);
        final long j6 = j2;
        return MeasureScope.layout$default(measureScope, i, i2, null, new Function1() { // from class: androidx.compose.animation.SizeAnimationModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope.m567place70tqf50$default((Placeable.PlacementScope) obj, placeable, this.this$0.alignment.mo342alignKFBX0sM(j6, (((long) i) << 32) | (((long) i2) & 4294967295L), measureScope.getLayoutDirection()));
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.lookaheadSize = AnimationModifierKt.InvalidSize;
        this.lookaheadConstraintsAvailable = false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        this.animData$delegate.setValue(null);
    }
}
