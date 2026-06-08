package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapFlingBehaviorKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ Ref$FloatRef f$1;
    public /* synthetic */ ScrollScope f$2;
    public /* synthetic */ Function1 f$3;

    public /* synthetic */ SnapFlingBehaviorKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fScrollBy;
        switch (this.$r8$classId) {
            case 0:
                float f = this.f$0;
                Ref$FloatRef ref$FloatRef = this.f$1;
                ScrollScope scrollScope = this.f$2;
                Function1 function1 = this.f$3;
                AnimationScope animationScope = (AnimationScope) obj;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationScope.value$delegate;
                if (Math.abs(((Number) parcelableSnapshotMutableState.getValue()).floatValue()) >= Math.abs(f)) {
                    float fCoerceToTarget = SnapFlingBehaviorKt.coerceToTarget(((Number) parcelableSnapshotMutableState.getValue()).floatValue(), f);
                    SnapFlingBehaviorKt.animateDecay$consumeDelta(animationScope, scrollScope, function1, fCoerceToTarget - ref$FloatRef.element);
                    animationScope.cancelAnimation();
                    ref$FloatRef.element = fCoerceToTarget;
                } else {
                    SnapFlingBehaviorKt.animateDecay$consumeDelta(animationScope, scrollScope, function1, ((Number) parcelableSnapshotMutableState.getValue()).floatValue() - ref$FloatRef.element);
                    ref$FloatRef.element = ((Number) parcelableSnapshotMutableState.getValue()).floatValue();
                }
                break;
            default:
                float f2 = this.f$0;
                Ref$FloatRef ref$FloatRef2 = this.f$1;
                ScrollScope scrollScope2 = this.f$2;
                Function1 function12 = this.f$3;
                AnimationScope animationScope2 = (AnimationScope) obj;
                float fCoerceToTarget2 = SnapFlingBehaviorKt.coerceToTarget(((Number) animationScope2.value$delegate.getValue()).floatValue(), f2);
                float f3 = fCoerceToTarget2 - ref$FloatRef2.element;
                try {
                    fScrollBy = scrollScope2.scrollBy(f3);
                } catch (CancellationException unused) {
                    animationScope2.cancelAnimation();
                    fScrollBy = 0.0f;
                }
                function12.invoke(Float.valueOf(fScrollBy));
                if (Math.abs(f3 - fScrollBy) > 0.5f || fCoerceToTarget2 != ((Number) animationScope2.value$delegate.getValue()).floatValue()) {
                    animationScope2.cancelAnimation();
                }
                ref$FloatRef2.element += fScrollBy;
                break;
        }
        return Unit.INSTANCE;
    }
}
