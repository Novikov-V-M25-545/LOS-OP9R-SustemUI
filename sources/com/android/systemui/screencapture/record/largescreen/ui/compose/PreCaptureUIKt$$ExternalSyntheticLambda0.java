package com.android.systemui.screencapture.record.largescreen.ui.compose;

import com.android.systemui.screencapture.ScreenCaptureEvent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreCaptureUIKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PreCaptureViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PreCaptureViewModel preCaptureViewModel = this.f$0;
        preCaptureViewModel.uiEventLogger.log(ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE);
        preCaptureViewModel.screenCaptureUiInteractor.hide(ScreenCaptureType.RECORD);
        return Unit.INSTANCE;
    }
}
