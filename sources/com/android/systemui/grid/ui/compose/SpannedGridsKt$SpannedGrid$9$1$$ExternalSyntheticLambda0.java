package com.android.systemui.grid.ui.compose;

import androidx.collection.IntIntPair;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SpannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ IntIntPair[] f$1;
    public /* synthetic */ int f$3;
    public /* synthetic */ int[] f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        List list = this.f$0;
        IntIntPair[] intIntPairArr = this.f$1;
        int i3 = this.f$3;
        int[] iArr = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (Object obj2 : list) {
            int i8 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            Placeable placeable = (Placeable) obj2;
            long j = intIntPairArr[i4].packedValue;
            int i9 = (int) (4294967295L & j);
            int i10 = placeable.height;
            int i11 = (int) (j >> 32);
            if (i11 != i5) {
                i7 += i6 + i3;
                i2 = i10;
                i = i11;
            } else {
                int iMax = Math.max(i6, i10);
                i = i5;
                i2 = iMax;
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, iArr[i9], i7, 0.0f, 4, null);
            i4 = i8;
            i5 = i;
            i6 = i2;
        }
        return Unit.INSTANCE;
    }
}
