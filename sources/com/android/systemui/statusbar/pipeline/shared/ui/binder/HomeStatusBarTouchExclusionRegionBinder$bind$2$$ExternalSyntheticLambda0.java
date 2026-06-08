package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.graphics.Region;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HomeStatusBarTouchExclusionRegionBinder$bind$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PhoneStatusBarView f$0;
    public /* synthetic */ AppHandlesViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HomeStatusBarTouchExclusionRegionBinder.access$updateTouchableRegion(this.f$0, (Region) this.f$1.touchableExclusionRegion$delegate.getValue());
        return Unit.INSTANCE;
    }
}
