package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.PreShareToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreShareUIKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PreShareToolbarViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.screenCaptureUiInteractor.hide(ScreenCaptureType.SHARE_SCREEN);
        return Unit.INSTANCE;
    }
}
