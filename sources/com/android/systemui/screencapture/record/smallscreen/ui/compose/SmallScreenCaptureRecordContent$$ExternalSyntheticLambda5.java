package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsPopupType;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.domain.ScreenRecordingParameters;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.domain.interactor.Status;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SmallScreenCaptureRecordContent$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RecordDetailsTargetItemViewModel recordDetailsTargetItemViewModel;
        ScreenCaptureTarget screenCaptureTarget;
        Boolean bool;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((SmallScreenCaptureRecordViewModel) obj).screenCaptureUiInteractor.hide(ScreenCaptureType.RECORD);
                return Unit.INSTANCE;
            case 1:
                ((SmallScreenCaptureRecordViewModel) obj).detailsPopup$delegate.setValue(RecordDetailsPopupType.AppSelector);
                return Unit.INSTANCE;
            case 2:
                ((SmallScreenCaptureRecordViewModel) obj).detailsPopup$delegate.setValue(RecordDetailsPopupType.Settings);
                return Unit.INSTANCE;
            case 3:
                SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = (SmallScreenCaptureRecordViewModel) obj;
                ScreenRecordingServiceInteractor screenRecordingServiceInteractor = smallScreenCaptureRecordViewModel.screenRecordingServiceInteractor;
                if (((Status) screenRecordingServiceInteractor.status.getValue()) instanceof Status.Started) {
                    screenRecordingServiceInteractor.stopRecording(1);
                } else {
                    ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel = smallScreenCaptureRecordViewModel.recordDetailsParametersViewModel;
                    ScreenRecordingAudioSource screenRecordingAudioSource = (ScreenRecordingAudioSource) screenCaptureRecordParametersViewModel.audioSource$delegate.getValue();
                    if (screenRecordingAudioSource != null && (recordDetailsTargetItemViewModel = (RecordDetailsTargetItemViewModel) smallScreenCaptureRecordViewModel.recordDetailsTargetViewModel.currentTarget$delegate.getValue()) != null && (screenCaptureTarget = recordDetailsTargetItemViewModel.getScreenCaptureTarget()) != null && (bool = (Boolean) screenCaptureRecordParametersViewModel.lowQuality$delegate.getValue()) != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        Boolean bool2 = (Boolean) screenCaptureRecordParametersViewModel.longerDuration$delegate.getValue();
                        if (bool2 != null) {
                            boolean zBooleanValue2 = bool2.booleanValue();
                            Boolean bool3 = (Boolean) screenCaptureRecordParametersViewModel.hevc$delegate.getValue();
                            if (bool3 != null) {
                                boolean zBooleanValue3 = bool3.booleanValue();
                                if (screenCaptureTarget instanceof ScreenCaptureTarget.Fullscreen) {
                                    Boolean bool4 = (Boolean) screenCaptureRecordParametersViewModel.shouldShowTaps$delegate.getValue();
                                    if (bool4 != null) {
                                        screenRecordingServiceInteractor.startRecording(new ScreenRecordingParameters(null, screenRecordingAudioSource, ((ScreenCaptureTarget.Fullscreen) screenCaptureTarget).displayId, bool4.booleanValue(), zBooleanValue, zBooleanValue2, zBooleanValue3));
                                    }
                                } else {
                                    if (!(screenCaptureTarget instanceof ScreenCaptureTarget.App)) {
                                        throw new IllegalStateException(("Unsupported target=" + screenCaptureTarget).toString());
                                    }
                                    ActivityOptions.LaunchCookie launchCookie = new ActivityOptions.LaunchCookie("screen_record");
                                    IActivityTaskManager iActivityTaskManager = smallScreenCaptureRecordViewModel.activityTaskManager;
                                    ScreenCaptureTarget.App app = (ScreenCaptureTarget.App) screenCaptureTarget;
                                    int i2 = app.taskId;
                                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                                    activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
                                    activityOptionsMakeBasic.setLaunchCookie(launchCookie);
                                    iActivityTaskManager.startActivityFromRecents(i2, activityOptionsMakeBasic.toBundle());
                                    screenRecordingServiceInteractor.startRecording(new ScreenRecordingParameters(new MediaProjectionCaptureTarget(launchCookie, i2), screenRecordingAudioSource, app.displayId, false, zBooleanValue, zBooleanValue2, zBooleanValue3));
                                }
                            }
                        }
                    }
                }
                smallScreenCaptureRecordViewModel.screenCaptureUiInteractor.hide(ScreenCaptureType.RECORD);
                return Unit.INSTANCE;
            default:
                return ((SmallScreenCaptureRecordContent) obj).viewModelFactory.create();
        }
    }
}
