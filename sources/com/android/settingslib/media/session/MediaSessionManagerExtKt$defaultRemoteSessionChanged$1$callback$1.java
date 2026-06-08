package com.android.settingslib.media.session;

import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionManagerExtKt$defaultRemoteSessionChanged$1$callback$1 implements MediaSessionManager.RemoteSessionCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onDefaultRemoteSessionChanged(MediaSession.Token token) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new MediaSessionManagerExtKt$defaultRemoteSessionChanged$1$callback$1$onDefaultRemoteSessionChanged$1(producerScope, token, null), 3);
    }

    public final void onVolumeChanged(MediaSession.Token token, int i) {
    }
}
