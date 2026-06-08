package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda25 implements Function3 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ MutableIntState f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CoroutineScope coroutineScope = this.f$0;
        MutableIntState mutableIntState = this.f$1;
        MutableState mutableState = this.f$2;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) mutableIntState;
        parcelableSnapshotMutableIntState.setIntValue(Constraints.m726getMaxWidthimpl(constraints.value));
        Animatable animatable = (Animatable) mutableState.getValue();
        if (animatable == null) {
            Animatable animatable2 = new Animatable(Integer.valueOf(parcelableSnapshotMutableIntState.getIntValue()), VectorConvertersKt.IntToVector, null, null, 12);
            mutableState.setValue(animatable2);
            animatable = animatable2;
        }
        AnimationState animationState = animatable.internalState;
        if (((Number) animatable.targetValue$delegate.getValue()).intValue() != parcelableSnapshotMutableIntState.getIntValue()) {
            BuildersKt.launch$default(coroutineScope, null, null, new FooterActionsKt$animatedWidth$1$1$1(animatable, mutableIntState, null), 3);
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(constraints.value, ((Number) animationState.value$delegate.getValue()).intValue(), ((Number) animationState.value$delegate.getValue()).intValue(), 0, 0, 12, null));
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(constraints.value);
        int i = placeableMo549measureBRTryo0.height;
        FooterActionsKt$$ExternalSyntheticLambda31 footerActionsKt$$ExternalSyntheticLambda31 = new FooterActionsKt$$ExternalSyntheticLambda31(1);
        footerActionsKt$$ExternalSyntheticLambda31.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, i, null, footerActionsKt$$ExternalSyntheticLambda31, 4, null);
    }
}
