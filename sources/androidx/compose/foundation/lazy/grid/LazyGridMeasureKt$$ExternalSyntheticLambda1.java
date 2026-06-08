package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridMeasureKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        List list = this.f$1;
        List list2 = this.f$2;
        boolean z = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.motionFrameOfReferencePlacement = true;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((LazyGridMeasuredItem) list.get(i)).place(placementScope, z);
        }
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((LazyGridMeasuredItem) list2.get(i2)).place(placementScope, z);
        }
        placementScope.motionFrameOfReferencePlacement = false;
        mutableState.getValue();
        return Unit.INSTANCE;
    }
}
