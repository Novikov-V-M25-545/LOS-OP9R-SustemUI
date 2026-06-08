package com.android.wifitrackerlib;

import android.os.UserHandle;
import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda47 implements Consumer {
    public /* synthetic */ Set f$0;
    public /* synthetic */ Map f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ Set f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Set set = this.f$0;
        Map map = this.f$1;
        UserHandle userHandle = this.f$2;
        Set set2 = this.f$3;
        StandardWifiEntry standardWifiEntry = (StandardWifiEntry) obj;
        StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey = standardWifiEntry.mKey;
        StandardWifiEntry.ScanResultKey scanResultKey = standardWifiEntryKey.mScanResultKey;
        set.remove(scanResultKey);
        standardWifiEntry.updateScanResultInfo((List) map.get(scanResultKey));
        if (standardWifiEntryKey.mConfigOwner.equals(userHandle)) {
            return;
        }
        set2.add(standardWifiEntryKey);
    }
}
