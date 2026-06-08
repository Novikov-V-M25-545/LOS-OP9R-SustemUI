package com.android.systemui.telephony.domain.interactor;

import com.android.systemui.telephony.data.repository.TelephonyRepositoryImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TelephonyInteractor {
    public final Flow callState;
    public final ReadonlyStateFlow isInCall;
    public final TelephonyRepositoryImpl repository;

    public TelephonyInteractor(TelephonyRepositoryImpl telephonyRepositoryImpl) {
        this.repository = telephonyRepositoryImpl;
        this.callState = telephonyRepositoryImpl.callState;
        this.isInCall = telephonyRepositoryImpl.isInCall;
    }
}
