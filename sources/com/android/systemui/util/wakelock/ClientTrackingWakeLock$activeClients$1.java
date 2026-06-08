package com.android.systemui.util.wakelock;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ClientTrackingWakeLock$activeClients$1 implements ToIntFunction {
    public static final ClientTrackingWakeLock$activeClients$1 INSTANCE = new ClientTrackingWakeLock$activeClients$1();

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ((AtomicInteger) obj).get();
    }
}
