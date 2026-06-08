package com.android.wifitrackerlib;

import android.net.wifi.ScanResult;
import android.util.ArrayMap;
import android.util.Pair;
import java.lang.invoke.VarHandle;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScanResultUpdater {
    public Clock mClock;
    public Object mLock;
    public long mMaxScanAgeMillis;
    public Map mScanResultsBySsidAndBssid;

    public final List getScanResults() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            arrayList = new ArrayList(((ArrayMap) this.mScanResultsBySsidAndBssid).values());
        }
        return arrayList;
    }

    public final void onScanResultsAvailable(List list, boolean z) {
        synchronized (this.mLock) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ScanResult scanResult = (ScanResult) it.next();
                    Pair pair = new Pair(scanResult.SSID, scanResult.BSSID);
                    ScanResult scanResult2 = (ScanResult) ((ArrayMap) this.mScanResultsBySsidAndBssid).get(pair);
                    if (scanResult2 == null || scanResult2.timestamp < scanResult.timestamp) {
                        ((ArrayMap) this.mScanResultsBySsidAndBssid).put(pair, scanResult);
                    }
                }
                long j = z ? this.mMaxScanAgeMillis : 300000L;
                Set setEntrySet = ((ArrayMap) this.mScanResultsBySsidAndBssid).entrySet();
                ScanResultUpdater$$ExternalSyntheticLambda0 scanResultUpdater$$ExternalSyntheticLambda0 = new ScanResultUpdater$$ExternalSyntheticLambda0();
                scanResultUpdater$$ExternalSyntheticLambda0.f$0 = this;
                scanResultUpdater$$ExternalSyntheticLambda0.f$1 = j;
                VarHandle.storeStoreFence();
                setEntrySet.removeIf(scanResultUpdater$$ExternalSyntheticLambda0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
