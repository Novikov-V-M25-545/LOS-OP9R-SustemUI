package com.android.systemui.screenshot;

import com.android.systemui.screenshot.ui.viewmodel.AnimationState;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotShelfViewProxy f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.f$0;
        switch (i) {
            case 0:
                ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = screenshotShelfViewProxy.callbacks;
                if (screenshotController$reloadAssets$1 != null) {
                    screenshotController$reloadAssets$1.this$0.screenshotHandler.resetTimeout();
                }
                break;
            case 1:
                screenshotShelfViewProxy.isDismissing = false;
                ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$12 = screenshotShelfViewProxy.callbacks;
                if (screenshotController$reloadAssets$12 != null) {
                    screenshotController$reloadAssets$12.this$0.finishDismiss();
                }
                break;
            default:
                ScreenshotViewModel screenshotViewModel = screenshotShelfViewProxy.viewModel;
                AnimationState animationState = AnimationState.ENTRANCE_REVEAL;
                StateFlowImpl stateFlowImpl = screenshotViewModel._animationState;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, animationState);
                break;
        }
        return Unit.INSTANCE;
    }
}
