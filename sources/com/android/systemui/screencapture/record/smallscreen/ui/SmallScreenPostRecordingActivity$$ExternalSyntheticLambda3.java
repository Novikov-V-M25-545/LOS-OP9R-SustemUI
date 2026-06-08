package com.android.systemui.screencapture.record.smallscreen.ui;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ PostRecordingViewModel f$0;
    public /* synthetic */ SmallScreenPostRecordingActivity f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object obj;
        PostRecordingViewModel postRecordingViewModel = this.f$0;
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.f$1;
        int i = SmallScreenPostRecordingActivity.$r8$clinit;
        ScreenCaptureUiInteractor screenCaptureUiInteractor = postRecordingViewModel.screenCaptureUiInteractor;
        ScreenCaptureUiParameters screenCaptureUiParameters = new ScreenCaptureUiParameters(ScreenCaptureType.RECORD, false, null, 0, 126);
        MutableStateFlow mutableStateFlowObtainState = screenCaptureUiInteractor.repository.obtainState(screenCaptureUiParameters.screenCaptureType);
        do {
            value = mutableStateFlowObtainState.getValue();
            ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) value;
            boolean z = screenCaptureUiState instanceof ScreenCaptureUiState.Visible;
            obj = screenCaptureUiState;
            if (!z) {
                ScreenCaptureUiState.Visible visible = new ScreenCaptureUiState.Visible();
                visible.parameters = screenCaptureUiParameters;
                VarHandle.storeStoreFence();
                obj = visible;
            }
        } while (!mutableStateFlowObtainState.compareAndSet(value, obj));
        smallScreenPostRecordingActivity.finish();
        return Unit.INSTANCE;
    }
}
