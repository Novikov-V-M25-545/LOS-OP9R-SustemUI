package com.android.systemui.util.wakelock;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ClientTrackingWakeLock$acquire$count$1 implements Function {
    public static final ClientTrackingWakeLock$acquire$count$1 INSTANCE = new ClientTrackingWakeLock$acquire$count$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return new AtomicInteger(0);
    }
}
