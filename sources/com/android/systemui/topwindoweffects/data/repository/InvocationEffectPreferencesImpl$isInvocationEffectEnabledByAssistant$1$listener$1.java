package com.android.systemui.topwindoweffects.data.repository;

import android.content.SharedPreferences;
import android.util.Log;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ InvocationEffectPreferencesImpl this$0;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && str.hashCode() == -1222380723 && str.equals("is_invocation_effect_enabled")) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.isInvocationEffectEnabledByAssistant()));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("InvocationEffectPreferences", "Failed to send updated isInvocationEffectEnabledByAssistantFlow due to enabled status change - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
