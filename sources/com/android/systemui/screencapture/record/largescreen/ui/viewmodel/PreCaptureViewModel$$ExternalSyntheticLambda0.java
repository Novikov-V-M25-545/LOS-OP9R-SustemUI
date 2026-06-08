package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreCaptureViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreCaptureViewModel f$0;

    public /* synthetic */ PreCaptureViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PreCaptureViewModel preCaptureViewModel = this.f$0;
        switch (i) {
            case 0:
                ScreenCaptureRegion screenCaptureRegion = ScreenCaptureRegion.PARTIAL;
                StateFlowImpl stateFlowImpl = preCaptureViewModel.captureRegionSource;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, screenCaptureRegion);
                break;
            case 1:
                ScreenCaptureRegion screenCaptureRegion2 = ScreenCaptureRegion.FULLSCREEN;
                StateFlowImpl stateFlowImpl2 = preCaptureViewModel.captureRegionSource;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, screenCaptureRegion2);
                break;
            case 2:
                ScreenCaptureType screenCaptureType = ScreenCaptureType.RECORDING;
                StateFlowImpl stateFlowImpl3 = preCaptureViewModel.captureTypeSource;
                stateFlowImpl3.getClass();
                stateFlowImpl3.updateState(null, screenCaptureType);
                break;
            default:
                ScreenCaptureType screenCaptureType2 = ScreenCaptureType.SCREENSHOT;
                StateFlowImpl stateFlowImpl4 = preCaptureViewModel.captureTypeSource;
                stateFlowImpl4.getClass();
                stateFlowImpl4.updateState(null, screenCaptureType2);
                break;
        }
        return Unit.INSTANCE;
    }
}
