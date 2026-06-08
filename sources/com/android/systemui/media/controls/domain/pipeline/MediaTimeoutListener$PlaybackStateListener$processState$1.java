package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.PlaybackState;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTimeoutListener$PlaybackStateListener$processState$1 implements Runnable {
    public /* synthetic */ PlaybackState $state;
    public /* synthetic */ MediaTimeoutListener this$0;
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener this$1;

    @Override // java.lang.Runnable
    public final void run() {
        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 = this.this$0.stateCallback;
        if (legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 == null) {
            legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 = null;
        }
        legacyMediaDataManagerImpl$$ExternalSyntheticLambda0.invoke(this.this$1.key, this.$state);
    }
}
