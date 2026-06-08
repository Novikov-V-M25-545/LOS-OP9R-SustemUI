package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LocalBluetoothLeBroadcastAssistant$$ExternalSyntheticLambda0 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Long l = (Long) obj;
        return (l.longValue() == 0 || l.longValue() == 4294967295L) ? false : true;
    }
}
