package com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel;

import android.content.Context;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.volume.dialog.domain.interactor.DesktopAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputActionsInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel;
import com.android.systemui.volume.panel.shared.model.Result;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputViewModel {
    public MediaOutputActionsInteractor actionsInteractor;
    public ReadonlyStateFlow connectedDeviceViewModel;
    public Context context;
    public ReadonlyStateFlow deviceIconViewModel;
    public ReadonlyStateFlow enabled;
    public MediaOutputComponentInteractor mediaOutputComponentInteractor;
    public UiEventLogger uiEventLogger;

    public final void onBarClick(Expandable expandable) {
        this.uiEventLogger.log(VolumePanelUiEvent.VOLUME_PANEL_MEDIA_OUTPUT_CLICKED);
        Result result = (Result) this.mediaOutputComponentInteractor.mediaOutputModel.$$delegate_0.getValue();
        MediaOutputActionsInteractor mediaOutputActionsInteractor = this.actionsInteractor;
        DialogTransitionAnimator.Controller controllerDialogTransitionController = null;
        Result.Data data = result instanceof Result.Data ? (Result.Data) result : null;
        MediaOutputComponentModel mediaOutputComponentModel = data != null ? (MediaOutputComponentModel) data.data : null;
        DesktopAudioTileDetailsFeatureInteractor desktopAudioTileDetailsFeatureInteractor = mediaOutputActionsInteractor.desktopAudioTileDetailsFeatureInteractor;
        DesktopAudioTileDetailsFeatureInteractor desktopAudioTileDetailsFeatureInteractor2 = mediaOutputActionsInteractor.desktopAudioTileDetailsFeatureInteractor;
        MediaOutputDialogManager mediaOutputDialogManager = mediaOutputActionsInteractor.mediaOutputDialogManager;
        desktopAudioTileDetailsFeatureInteractor.getClass();
        if (!(mediaOutputComponentModel instanceof MediaOutputComponentModel.MediaSession)) {
            if (expandable != null) {
                desktopAudioTileDetailsFeatureInteractor2.getClass();
                controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "media_output"));
            }
            mediaOutputDialogManager.createAndShow(null, false, controllerDialogTransitionController, false, null, null);
            return;
        }
        String str = ((MediaOutputComponentModel.MediaSession) mediaOutputComponentModel).session.packageName;
        if (expandable != null) {
            desktopAudioTileDetailsFeatureInteractor2.getClass();
            controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "media_output"));
        }
        MediaOutputDialogManager.createAndShowWithController$default(mediaOutputDialogManager, str, false, controllerDialogTransitionController, null, null, 24);
    }
}
