package com.android.wifitrackerlib;

import android.net.wifi.ScanResult;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScanResultUpdater$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ ScanResultUpdater f$0;
    public /* synthetic */ long f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.mClock.millis() - (((ScanResult) ((Map.Entry) obj).getValue()).timestamp / 1000) > this.f$1;
    }
}
