package com.android.systemui.media.controls.ui.controller;

import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.util.MediaUiEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InstanceId instanceId;
        int i = this.$r8$classId;
        MediaControlPanel mediaControlPanel = this.f$0;
        switch (i) {
            case 0:
                String str = mediaControlPanel.mPackageName;
                if (str != null && (instanceId = mediaControlPanel.mInstanceId) != null) {
                    mediaControlPanel.mLogger.logger.logWithInstanceId(MediaUiEvent.ACTION_SEEK, mediaControlPanel.mUid, str, instanceId);
                }
                break;
            default:
                mediaControlPanel.mMediaViewController.refreshState();
                break;
        }
        return Unit.INSTANCE;
    }
}
