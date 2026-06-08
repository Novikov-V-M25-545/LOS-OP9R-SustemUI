package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResponsiveLazyHorizontalGridKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda42 f$0;
    public /* synthetic */ BoxWithConstraintsScopeImpl f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ PaddingValuesImpl f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CommunalHubKt$$ExternalSyntheticLambda42 communalHubKt$$ExternalSyntheticLambda42 = this.f$0;
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = this.f$1;
        long j = this.f$2;
        float f = this.f$3;
        long j2 = this.f$4;
        PaddingValuesImpl paddingValuesImpl = this.f$5;
        float fM105getMaxHeightD9Ej5fM = boxWithConstraintsScopeImpl.m105getMaxHeightD9Ej5fM();
        SizeInfo sizeInfo = new SizeInfo();
        sizeInfo.cellSize = j;
        sizeInfo.verticalArrangement = f;
        sizeInfo.gridSize = j2;
        sizeInfo.contentPadding = paddingValuesImpl;
        sizeInfo.maxHeight = fM105getMaxHeightD9Ej5fM;
        VarHandle.storeStoreFence();
        communalHubKt$$ExternalSyntheticLambda42.invoke((LazyGridIntervalContent) obj, sizeInfo);
        return Unit.INSTANCE;
    }
}
