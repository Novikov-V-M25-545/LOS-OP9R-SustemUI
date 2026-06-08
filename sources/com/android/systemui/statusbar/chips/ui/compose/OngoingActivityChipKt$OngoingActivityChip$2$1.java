package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingActivityChipKt$OngoingActivityChip$2$1 implements Function3 {
    public /* synthetic */ float $minWidth;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt$OngoingActivityChip$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ long $constraints;
        public /* synthetic */ float $minWidth;
        public /* synthetic */ Placeable $placeable;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
            if (Constraints.m726getMaxWidthimpl(this.$constraints) >= placementScope.mo52roundToPx0680j_4(this.$minWidth)) {
                placementScope.place(this.$placeable, 0, 0, 0.0f);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        long j = ((Constraints) obj3).value;
        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(j);
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        float f = this.$minWidth;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$constraints = j;
        anonymousClass1.$minWidth = f;
        anonymousClass1.$placeable = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, anonymousClass1, 4, null);
    }
}
