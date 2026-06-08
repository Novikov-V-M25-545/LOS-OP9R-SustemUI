package androidx.compose.foundation.text.selection;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SimpleLayoutKt$SimpleLayout$1$1 implements MeasurePolicy {
    public static final SimpleLayoutKt$SimpleLayout$1$1 INSTANCE = new SimpleLayoutKt$SimpleLayout$1$1();

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            Placeable placeableMo549measureBRTryo0 = ((Measurable) list.get(i)).mo549measureBRTryo0(j);
            iMax = Math.max(iMax, placeableMo549measureBRTryo0.width);
            iMax2 = Math.max(iMax2, placeableMo549measureBRTryo0.height);
            arrayList.add(placeableMo549measureBRTryo0);
        }
        SimpleLayoutKt$SimpleLayout$1$1$$ExternalSyntheticLambda0 simpleLayoutKt$SimpleLayout$1$1$$ExternalSyntheticLambda0 = new SimpleLayoutKt$SimpleLayout$1$1$$ExternalSyntheticLambda0();
        simpleLayoutKt$SimpleLayout$1$1$$ExternalSyntheticLambda0.f$0 = arrayList;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMax, iMax2, null, simpleLayoutKt$SimpleLayout$1$1$$ExternalSyntheticLambda0, 4, null);
    }
}
