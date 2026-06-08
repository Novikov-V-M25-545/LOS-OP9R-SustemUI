package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.PreShareToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreShareToolbarKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreShareToolbarViewModel f$0;

    public /* synthetic */ PreShareToolbarKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PreShareToolbarViewModel preShareToolbarViewModel = this.f$0;
        switch (i) {
            case 0:
                preShareToolbarViewModel.selectedScreenCaptureTarget$delegate.setValue(new ScreenCaptureTarget.AppContent());
                break;
            case 1:
                preShareToolbarViewModel.selectedScreenCaptureTarget$delegate.setValue(new ScreenCaptureTarget.App(0, 0));
                break;
            default:
                preShareToolbarViewModel.screenCaptureUiInteractor.hide(ScreenCaptureType.SHARE_SCREEN);
                StateFlowImpl stateFlowImpl = preShareToolbarViewModel.shareScreenPrivacyIndicatorInteractor.isSharingActive;
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                break;
        }
        return Unit.INSTANCE;
    }
}
