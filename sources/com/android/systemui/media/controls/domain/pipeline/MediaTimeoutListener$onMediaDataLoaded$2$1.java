package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTimeoutListener$onMediaDataLoaded$2$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener $it;
    public /* synthetic */ String $key;
    public /* synthetic */ MediaTimeoutListener this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsPlaying$1 = this.$it.isPlaying$1();
        MediaTimeoutLogger mediaTimeoutLogger = this.this$0.logger;
        String str = this.$key;
        LogBuffer logBuffer = mediaTimeoutLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", LogLevel.DEBUG, new MediaTimeoutLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = zIsPlaying$1;
        logBuffer.commit(logMessageObtain);
        this.$it.setMediaData(this.$data);
        MediaTimeoutListener.PlaybackStateListener playbackStateListener = this.$it;
        String str2 = this.$key;
        playbackStateListener.key = str2;
        this.this$0.mediaListeners.put(str2, playbackStateListener);
        if (zIsPlaying$1 != this.$it.isPlaying$1()) {
            MediaTimeoutListener mediaTimeoutListener = this.this$0;
            DelayableExecutor delayableExecutor = mediaTimeoutListener.mainExecutor;
            String str3 = this.$key;
            MediaTimeoutListener.PlaybackStateListener.AnonymousClass1 anonymousClass1 = new MediaTimeoutListener.PlaybackStateListener.AnonymousClass1(3);
            anonymousClass1.this$0 = mediaTimeoutListener;
            anonymousClass1.$data = str3;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }
    }
}
