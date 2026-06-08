package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class DeviceUnlockedInteractor$handleLockEvents$6 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return DeviceUnlockedInteractor.access$onLockEvent((DeviceUnlockedInteractor) this.receiver, (DeviceUnlockedInteractor.LockEvent) obj, (Continuation) obj2);
    }
}
