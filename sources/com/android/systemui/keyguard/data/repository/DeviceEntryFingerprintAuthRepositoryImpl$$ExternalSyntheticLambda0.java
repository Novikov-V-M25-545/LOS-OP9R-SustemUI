package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl f$1;

    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                CoroutineScope coroutineScope = (CoroutineScope) this.f$0;
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = this.f$1;
                break;
            case 1:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl2 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl2.keyguardUpdateMonitor.removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$authenticationStatus$1$callback$1) this.f$0);
                break;
            case 2:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl3 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl3.authController.removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$availableFpSensorType$1$callback$1) this.f$0);
                break;
            case 3:
                ProducerScope producerScope = (ProducerScope) this.f$0;
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(this.f$1.keyguardUpdateMonitor.isFingerprintLockedOut()));
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("DeviceEntryFingerprintAuthRepositoryImpl", "Failed to send onLockedOutStateChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
                break;
            case 4:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl4 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl4.keyguardUpdateMonitor.removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$isLockedOut$2$1$callback$1) this.f$0);
                break;
            case 5:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl5 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl5.keyguardUpdateMonitor.removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1) this.f$0);
                break;
            default:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl6 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl6.keyguardUpdateMonitor.removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1) this.f$0);
                break;
        }
        return Unit.INSTANCE;
    }
}
