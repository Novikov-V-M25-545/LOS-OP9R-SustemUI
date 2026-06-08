package androidx.compose.foundation.pager;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerMeasureKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ List f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        List list = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        PagerMeasureKt$$ExternalSyntheticLambda1 pagerMeasureKt$$ExternalSyntheticLambda1 = new PagerMeasureKt$$ExternalSyntheticLambda1();
        pagerMeasureKt$$ExternalSyntheticLambda1.f$0 = list;
        VarHandle.storeStoreFence();
        placementScope.motionFrameOfReferencePlacement = true;
        pagerMeasureKt$$ExternalSyntheticLambda1.invoke(placementScope);
        placementScope.motionFrameOfReferencePlacement = false;
        mutableState.getValue();
        return Unit.INSTANCE;
    }
}
