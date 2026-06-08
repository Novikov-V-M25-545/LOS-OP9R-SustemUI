package com.android.wifitrackerlib;

import android.net.wifi.ScanResult;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StandardWifiEntry$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        int i3 = ((ScanResult) obj).frequency;
        return i3 >= i && i3 <= i2;
    }
}
