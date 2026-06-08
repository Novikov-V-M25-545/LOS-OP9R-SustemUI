package com.android.wifitrackerlib;

import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda5 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Map f$0;

    public /* synthetic */ WifiPickerTracker$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Map map = this.f$0;
        switch (i) {
            case 0:
                return !map.keySet().contains(((KnownNetworkEntry) obj).mKey.mScanResultKey);
            default:
                return map.containsKey((StandardWifiEntry.ScanResultKey) obj);
        }
    }
}
