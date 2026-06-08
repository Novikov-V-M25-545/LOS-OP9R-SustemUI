package com.android.systemui.window.data.repository;

import android.app.ActivityManager;
import android.os.SystemProperties;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;
    public /* synthetic */ WindowRootViewBlurRepositoryImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProducerScope producerScope = this.f$0;
        WindowRootViewBlurRepositoryImpl windowRootViewBlurRepositoryImpl = this.f$1;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        windowRootViewBlurRepositoryImpl.getClass();
        boolean z = false;
        if (ActivityManager.isHighEndGfx() && !SystemProperties.getBoolean("persist.sysui.disableBlur", false) && zBooleanValue) {
            z = true;
        }
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(z));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("WindowRootViewBlurRepository", "Failed to send unable to send blur enabled/disable state change - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
        return Unit.INSTANCE;
    }
}
