package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenLowerRegionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenLowerRegionElementProvider$LowerRegionElement$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenLowerRegionViewModel f$0;

    public /* synthetic */ LockscreenLowerRegionElementProvider$LowerRegionElement$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        LockscreenLowerRegionViewModel lockscreenLowerRegionViewModel = this.f$0;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        switch (i) {
            case 0:
                reusableGraphicsLayerScope.setTranslationX(((Number) lockscreenLowerRegionViewModel.unfoldTranslations.start$delegate.getValue()).floatValue());
                break;
            default:
                reusableGraphicsLayerScope.setTranslationX(((Number) lockscreenLowerRegionViewModel.unfoldTranslations.end$delegate.getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
