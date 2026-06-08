package com.android.settingslib.volume;

import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessions$mRemoteSessionCallback$1 implements MediaSessionManager.RemoteSessionCallback {
    public /* synthetic */ MediaSessions this$0;

    public final void onDefaultRemoteSessionChanged(MediaSession.Token token) {
        this.this$0.mHandler.obtainMessage(3, token).sendToTarget();
    }

    public final void onVolumeChanged(MediaSession.Token token, int i) {
        this.this$0.mHandler.obtainMessage(2, i, 0, token).sendToTarget();
    }
}
