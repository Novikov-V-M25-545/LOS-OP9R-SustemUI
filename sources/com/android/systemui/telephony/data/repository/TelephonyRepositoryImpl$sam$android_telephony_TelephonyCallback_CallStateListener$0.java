package com.android.systemui.telephony.data.repository;

import android.telephony.TelephonyCallback;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 implements TelephonyCallback.CallStateListener {
    public /* synthetic */ Function1 function;

    @Override // android.telephony.TelephonyCallback.CallStateListener
    public final /* synthetic */ void onCallStateChanged(int i) {
        this.function.invoke(Integer.valueOf(i));
    }
}
