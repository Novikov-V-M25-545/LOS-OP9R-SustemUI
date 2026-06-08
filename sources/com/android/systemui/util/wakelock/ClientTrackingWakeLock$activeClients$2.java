package com.android.systemui.util.wakelock;

import java.util.function.IntBinaryOperator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ClientTrackingWakeLock$activeClients$2 implements IntBinaryOperator {
    public static final ClientTrackingWakeLock$activeClients$2 INSTANCE = new ClientTrackingWakeLock$activeClients$2();

    @Override // java.util.function.IntBinaryOperator
    public final int applyAsInt(int i, int i2) {
        return Integer.sum(i, i2);
    }
}
