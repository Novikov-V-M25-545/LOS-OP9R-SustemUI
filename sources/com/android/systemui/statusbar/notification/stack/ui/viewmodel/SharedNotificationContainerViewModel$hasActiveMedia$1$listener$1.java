package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedNotificationContainerViewModel$hasActiveMedia$1$listener$1 implements MediaDataManager.Listener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SharedNotificationContainerViewModel this$0;

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.mediaDataManager.hasActiveMedia()));
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.mediaDataManager.hasActiveMedia()));
    }
}
