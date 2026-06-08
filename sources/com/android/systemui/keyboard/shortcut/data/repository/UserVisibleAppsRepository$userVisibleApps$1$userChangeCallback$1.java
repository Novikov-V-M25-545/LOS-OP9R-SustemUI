package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import android.util.Log;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ UserVisibleAppsRepository this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        UserVisibleAppsRepository userVisibleAppsRepository = this.this$0;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(userVisibleAppsRepository.launcherApps.getActivityList(null, ((UserTrackerImpl) userVisibleAppsRepository.userTracker).getUserHandle()));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("UserVisibleAppsRepository", "Failed to send onUserChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
