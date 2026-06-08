package com.android.compose.grid;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GridsKt$Grid$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ ListBuilder f$4;
    public /* synthetic */ float f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        float f = this.f$2;
        int i3 = this.f$3;
        ListBuilder listBuilder = this.f$4;
        float f2 = this.f$5;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int iMo52roundToPx0680j_4 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int iMax = 0;
            int iMo52roundToPx0680j_42 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                int i6 = (i4 * i2) + i5;
                if (i6 < i3) {
                    Placeable placeable = (Placeable) listBuilder.get(i6);
                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable, iMo52roundToPx0680j_42, iMo52roundToPx0680j_4, 0.0f, 4, null);
                    iMo52roundToPx0680j_42 += placementScope.mo52roundToPx0680j_4(f2) + placeable.width;
                    iMax = Math.max(iMax, placeable.height);
                }
            }
            iMo52roundToPx0680j_4 += placementScope.mo52roundToPx0680j_4(f) + iMax;
        }
        return Unit.INSTANCE;
    }
}
