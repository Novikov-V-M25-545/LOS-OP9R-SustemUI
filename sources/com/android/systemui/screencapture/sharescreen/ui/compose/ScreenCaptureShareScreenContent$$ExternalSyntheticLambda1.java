package com.android.systemui.screencapture.sharescreen.ui.compose;

import com.android.systemui.lifecycle.Hydrator$StateDelegateProvider$provideDelegate$1;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenCaptureShareScreenContent$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ScreenCaptureShareScreenViewModel f$0;
    public /* synthetic */ ScreenCaptureShareScreenContent f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel = this.f$0;
        ScreenCaptureShareScreenContent screenCaptureShareScreenContent = this.f$1;
        Hydrator$StateDelegateProvider$provideDelegate$1 hydrator$StateDelegateProvider$provideDelegate$1 = screenCaptureShareScreenViewModel.isLargeScreen$delegate;
        KProperty kProperty = ScreenCaptureShareScreenViewModel.$$delegatedProperties[0];
        Boolean bool = (Boolean) hydrator$StateDelegateProvider$provideDelegate$1.$internalState.getValue();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return (ScreenCaptureContent) screenCaptureShareScreenContent.largeShareScreenContent.get();
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return (ScreenCaptureContent) screenCaptureShareScreenContent.smallShareScreenContent.get();
        }
        return null;
    }
}
