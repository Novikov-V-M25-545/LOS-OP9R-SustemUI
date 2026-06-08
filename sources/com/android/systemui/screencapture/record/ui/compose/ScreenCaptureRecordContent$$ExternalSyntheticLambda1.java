package com.android.systemui.screencapture.record.ui.compose;

import com.android.systemui.lifecycle.Hydrator$StateDelegateProvider$provideDelegate$1;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenCaptureRecordContent$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ScreenCaptureRecordViewModel f$0;
    public /* synthetic */ ScreenCaptureRecordContent f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenCaptureRecordViewModel screenCaptureRecordViewModel = this.f$0;
        ScreenCaptureRecordContent screenCaptureRecordContent = this.f$1;
        Hydrator$StateDelegateProvider$provideDelegate$1 hydrator$StateDelegateProvider$provideDelegate$1 = screenCaptureRecordViewModel.isLargeScreen$delegate;
        KProperty kProperty = ScreenCaptureRecordViewModel.$$delegatedProperties[0];
        Boolean bool = (Boolean) hydrator$StateDelegateProvider$provideDelegate$1.$internalState.getValue();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return (ScreenCaptureContent) screenCaptureRecordContent.largeScreenCaptureContent.get();
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return (ScreenCaptureContent) screenCaptureRecordContent.smallScreenCaptureRecordContent.get();
        }
        return null;
    }
}
