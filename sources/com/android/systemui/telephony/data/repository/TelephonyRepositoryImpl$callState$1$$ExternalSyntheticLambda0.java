package com.android.systemui.telephony.data.repository;

import com.android.systemui.telephony.TelephonyListenerManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TelephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TelephonyRepositoryImpl f$0;
    public /* synthetic */ TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TelephonyRepositoryImpl telephonyRepositoryImpl = this.f$0;
        TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 = this.f$1;
        TelephonyListenerManager telephonyListenerManager = telephonyRepositoryImpl.manager;
        telephonyListenerManager.mTelephonyCallback.mCallStateListeners.remove(telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0);
        telephonyListenerManager.updateListening();
        return Unit.INSTANCE;
    }
}
