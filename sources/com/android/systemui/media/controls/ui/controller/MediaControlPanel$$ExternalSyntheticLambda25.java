package com.android.systemui.media.controls.ui.controller;

import android.view.View;
import com.android.systemui.media.controls.shared.model.SuggestedMediaDeviceData;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda25 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda25(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                MediaControlPanel mediaControlPanel = (MediaControlPanel) obj;
                if (!mediaControlPanel.mFalsingManager.isFalseTap(1)) {
                    mediaControlPanel.closeGuts(false);
                }
                break;
            case 1:
                MediaControlPanel mediaControlPanel2 = (MediaControlPanel) obj;
                if (!mediaControlPanel2.mFalsingManager.isFalseTap(1)) {
                    MediaUiEventLogger mediaUiEventLogger = mediaControlPanel2.mLogger;
                    mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.OPEN_SETTINGS_LONG_PRESS, mediaControlPanel2.mUid, mediaControlPanel2.mPackageName, mediaControlPanel2.mInstanceId);
                    mediaControlPanel2.mActivityStarter.startActivity(MediaControlPanel.SETTINGS_INTENT, true);
                }
                break;
            default:
                ((SuggestedMediaDeviceData) obj).connect.invoke();
                break;
        }
    }
}
