package com.android.systemui.kairos;

import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda2;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CombineKt$$ExternalSyntheticLambda11 implements Function6 {
    public /* synthetic */ CellularIconViewModelKairos$$ExternalSyntheticLambda2 f$0;

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        return Boolean.valueOf(((Boolean) obj4).booleanValue() || (!((Boolean) obj6).booleanValue() && zBooleanValue2 && zBooleanValue && ((Boolean) obj5).booleanValue()));
    }
}
