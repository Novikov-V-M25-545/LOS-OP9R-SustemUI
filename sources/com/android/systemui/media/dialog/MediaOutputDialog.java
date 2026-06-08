package com.android.systemui.media.dialog;

import android.os.Bundle;
import android.util.Log;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.media.InfoMediaManager;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.shared.system.SysUiStatsLog;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputDialog extends MediaOutputBaseDialog {
    public DialogTransitionAnimator mDialogTransitionAnimator;
    public UiEventLogger mUiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaOutputEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ MediaOutputEvent[] $VALUES;
        public static final MediaOutputEvent MEDIA_OUTPUT_DIALOG_SHOW;
        private int mId;

        /* JADX INFO: Fake field, exist only in values array */
        MediaOutputEvent EF0;

        static {
            MediaOutputEvent mediaOutputEvent = new MediaOutputEvent("MEDIA_OUTPUT_DIALOG_SHOW", 0);
            mediaOutputEvent.mId = 655;
            VarHandle.storeStoreFence();
            MEDIA_OUTPUT_DIALOG_SHOW = mediaOutputEvent;
            $VALUES = new MediaOutputEvent[]{mediaOutputEvent};
        }

        public static MediaOutputEvent valueOf(String str) {
            return (MediaOutputEvent) Enum.valueOf(MediaOutputEvent.class, str);
        }

        public static MediaOutputEvent[] values() {
            return (MediaOutputEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.mId;
        }
    }

    @Override // com.android.systemui.media.dialog.MediaOutputBaseDialog, com.android.systemui.statusbar.phone.SystemUIDialog, android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mUiEventLogger.log(MediaOutputEvent.MEDIA_OUTPUT_DIALOG_SHOW);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputBaseDialog
    public final void onStopButtonClick() {
        MediaSwitchingController mediaSwitchingController = this.mMediaSwitchingController;
        if (mediaSwitchingController.mLocalMediaManager.mInfoMediaManager.getActiveRoutingSession().getReleaseType() == 2) {
            MediaOutputMetricLogger mediaOutputMetricLogger = mediaSwitchingController.mMetricLogger;
            if (MediaOutputMetricLogger.DEBUG) {
                mediaOutputMetricLogger.getClass();
                Log.d("MediaOutputMetricLogger", "logInteraction - Stop sharing");
            }
            SysUiStatsLog.write(5, 0, mediaOutputMetricLogger.getLoggingPackageName(), false, 0);
        } else {
            MediaOutputMetricLogger mediaOutputMetricLogger2 = mediaSwitchingController.mMetricLogger;
            if (MediaOutputMetricLogger.DEBUG) {
                mediaOutputMetricLogger2.getClass();
                Log.d("MediaOutputMetricLogger", "logInteraction - Stop casting");
            }
            SysUiStatsLog.write(2, 0, mediaOutputMetricLogger2.getLoggingPackageName(), false, 0);
        }
        InfoMediaManager infoMediaManager = mediaSwitchingController.mLocalMediaManager.mInfoMediaManager;
        infoMediaManager.releaseSession(infoMediaManager.getActiveRoutingSession());
        this.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        dismiss();
    }
}
