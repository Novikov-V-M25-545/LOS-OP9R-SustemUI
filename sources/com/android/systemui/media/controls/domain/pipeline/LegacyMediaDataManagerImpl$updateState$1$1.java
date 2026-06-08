package com.android.systemui.media.controls.domain.pipeline;

import android.app.StatusBarManager;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyMediaDataManagerImpl$updateState$1$1 implements Runnable {
    public /* synthetic */ MediaData $it;
    public /* synthetic */ String $key;
    public /* synthetic */ PlaybackState $state;
    public /* synthetic */ LegacyMediaDataManagerImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$updateState$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ String $key;
        public /* synthetic */ LegacyMediaDataManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
            String str = this.$key;
            legacyMediaDataManagerImpl.onMediaDataLoaded$1(str, str, this.$data);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaData mediaData = this.$it;
        MediaSession.Token token = mediaData.token;
        if (token == null) {
            Log.d("MediaDataManager", "State updated, but token was null");
            return;
        }
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
        String str = mediaData.packageName;
        MediaController mediaControllerCreate = legacyMediaDataManagerImpl.mediaControllerFactory.create(token);
        UserHandle userHandle = new UserHandle(this.$it.userId);
        legacyMediaDataManagerImpl.mediaFlags.getClass();
        MediaButton mediaButtonCreateActionsFromState = !StatusBarManager.useMediaSessionActionsForApp(str, userHandle) ? null : MediaActionsKt.createActionsFromState(legacyMediaDataManagerImpl.context, str, mediaControllerCreate);
        MediaData mediaDataCopy$default = mediaButtonCreateActionsFromState != null ? MediaData.copy$default(this.$it, null, null, mediaButtonCreateActionsFromState, null, null, null, null, null, Boolean.valueOf(NotificationMediaManager.isPlayingState(this.$state.getState())), MediaProcessingHelperKt.getActiveTimestamp(this.this$0.systemClock), 0L, null, 0, 526384639) : MediaData.copy$default(this.$it, null, null, null, null, null, null, null, null, Boolean.valueOf(NotificationMediaManager.isPlayingState(this.$state.getState())), MediaProcessingHelperKt.getActiveTimestamp(this.this$0.systemClock), 0L, null, 0, 526385151);
        Log.d("MediaDataManager", "State updated outside of notification");
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl2 = this.this$0;
        DelayableExecutor delayableExecutor = legacyMediaDataManagerImpl2.foregroundExecutor;
        String str2 = this.$key;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = legacyMediaDataManagerImpl2;
        anonymousClass1.$key = str2;
        anonymousClass1.$data = mediaDataCopy$default;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }
}
