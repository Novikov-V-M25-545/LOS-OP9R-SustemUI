package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.record.shared.model.ScreenCaptureRecordParametersModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HydratedActivatable f$0;

    public /* synthetic */ RecordDetailsSettingsKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Object value2;
        int i = this.$r8$classId;
        HydratedActivatable hydratedActivatable = this.f$0;
        switch (i) {
            case 0:
                ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel = (ScreenCaptureRecordParametersViewModel) hydratedActivatable;
                if (((Boolean) obj).booleanValue()) {
                    if (screenCaptureRecordParametersViewModel.getShouldRecordMicrophone()) {
                        screenCaptureRecordParametersViewModel.setAudioSource(ScreenRecordingAudioSource.MIC_AND_INTERNAL);
                    } else {
                        screenCaptureRecordParametersViewModel.setAudioSource(ScreenRecordingAudioSource.INTERNAL);
                    }
                } else if (screenCaptureRecordParametersViewModel.getShouldRecordMicrophone()) {
                    screenCaptureRecordParametersViewModel.setAudioSource(ScreenRecordingAudioSource.MIC);
                } else {
                    screenCaptureRecordParametersViewModel.setAudioSource(ScreenRecordingAudioSource.NONE);
                }
                break;
            case 1:
                ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel2 = (ScreenCaptureRecordParametersViewModel) hydratedActivatable;
                if (((Boolean) obj).booleanValue()) {
                    if (screenCaptureRecordParametersViewModel2.getShouldRecordDevice()) {
                        screenCaptureRecordParametersViewModel2.setAudioSource(ScreenRecordingAudioSource.MIC_AND_INTERNAL);
                    } else {
                        screenCaptureRecordParametersViewModel2.setAudioSource(ScreenRecordingAudioSource.MIC);
                    }
                } else if (screenCaptureRecordParametersViewModel2.getShouldRecordDevice()) {
                    screenCaptureRecordParametersViewModel2.setAudioSource(ScreenRecordingAudioSource.INTERNAL);
                } else {
                    screenCaptureRecordParametersViewModel2.setAudioSource(ScreenRecordingAudioSource.NONE);
                }
                break;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                StateFlowImpl stateFlowImpl = ((ScreenCaptureRecordParametersViewModel) hydratedActivatable).interactor.repository._parameters;
                do {
                    value = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value, ScreenCaptureRecordParametersModel.copy$default((ScreenCaptureRecordParametersModel) value, null, false, zBooleanValue, 119)));
                break;
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                StateFlowImpl stateFlowImpl2 = ((ScreenCaptureRecordParametersViewModel) hydratedActivatable).interactor.repository._parameters;
                do {
                    value2 = stateFlowImpl2.getValue();
                } while (!stateFlowImpl2.compareAndSet(value2, ScreenCaptureRecordParametersModel.copy$default((ScreenCaptureRecordParametersModel) value2, null, zBooleanValue2, false, 123)));
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                StateFlowImpl stateFlowImpl3 = ((RecordDetailsTargetViewModel) hydratedActivatable)._selectedIndex;
                stateFlowImpl3.getClass();
                stateFlowImpl3.updateState(null, num);
                break;
        }
        return Unit.INSTANCE;
    }
}
