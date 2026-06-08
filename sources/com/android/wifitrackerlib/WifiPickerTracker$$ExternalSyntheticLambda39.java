package com.android.wifitrackerlib;

import android.util.ArraySet;
import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda39 implements Consumer {
    public /* synthetic */ Set f$0;
    public /* synthetic */ Map f$1;
    public /* synthetic */ Set f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Set set = this.f$0;
        Map map = this.f$1;
        Set set2 = this.f$2;
        StandardWifiEntry standardWifiEntry = (StandardWifiEntry) obj;
        StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey = standardWifiEntry.mKey;
        ((ArraySet) set).add(standardWifiEntryKey);
        standardWifiEntry.updateScanResultInfo((List) map.get(standardWifiEntryKey.mScanResultKey));
        boolean zContains = set2.contains(standardWifiEntryKey);
        synchronized (standardWifiEntry) {
            standardWifiEntry.mIsUserShareable = zContains;
        }
    }
}
