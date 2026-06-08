package androidx.compose.material3;

import androidx.activity.BackEventCompat;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SearchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MeasureScope f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Placeable f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ Placeable f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ Placeable f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iRoundToInt;
        int iRoundToInt2;
        MeasureScope measureScope = this.f$0;
        long j = this.f$1;
        MutableState mutableState = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        MutableState mutableState2 = this.f$5;
        int i = this.f$6;
        Placeable placeable = this.f$7;
        int i2 = this.f$8;
        Placeable placeable2 = this.f$9;
        int i3 = this.f$10;
        Placeable placeable3 = this.f$11;
        int i4 = this.f$12;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(SearchBarKt.SearchBarPredictiveBackMinMargin);
        BackEventCompat backEventCompat = (BackEventCompat) mutableState.getValue();
        LayoutDirection layoutDirection = measureScope.getLayoutDirection();
        if (backEventCompat == null || f2 == 0.0f) {
            iRoundToInt = 0;
        } else {
            iRoundToInt = MathKt.roundToInt((1 - f) * ((Constraints.m726getMaxWidthimpl(j) * 0.05f) - iMo52roundToPx0680j_4) * f2 * (backEventCompat.swipeEdge == 0 ? 1 : -1) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1));
        }
        BackEventCompat backEventCompat2 = (BackEventCompat) mutableState.getValue();
        BackEventCompat backEventCompat3 = (BackEventCompat) mutableState2.getValue();
        int iMo52roundToPx0680j_42 = measureScope.mo52roundToPx0680j_4(SearchBarKt.SearchBarPredictiveBackMaxOffsetY);
        if (backEventCompat3 == null || backEventCompat2 == null || f2 == 0.0f) {
            iRoundToInt2 = 0;
        } else {
            int iMin = Math.min(Math.max(0, ((Constraints.m725getMaxHeightimpl(j) - i) / 2) - iMo52roundToPx0680j_4), iMo52roundToPx0680j_42);
            iRoundToInt2 = MathKt.roundToInt(MathHelpersKt.lerp(0, Math.abs(r2) / Constraints.m725getMaxHeightimpl(j), iMin) * f2 * Math.signum(backEventCompat2.touchY - backEventCompat3.touchY));
        }
        int i5 = iRoundToInt;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i5, i2 + iRoundToInt2, 0.0f, 4, null);
        int i6 = iRoundToInt2 + i3;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i5, i6, 0.0f, 4, null);
        if (placeable3 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i5, i6 + placeable2.height + i4, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
