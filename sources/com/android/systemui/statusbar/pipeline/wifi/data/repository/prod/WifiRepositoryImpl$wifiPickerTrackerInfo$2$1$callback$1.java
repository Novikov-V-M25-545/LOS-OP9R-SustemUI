package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1 implements WifiPickerTracker.WifiPickerTrackerCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Ref$ObjectRef $current;
    public /* synthetic */ WifiRepositoryImpl $this_run;

    public static void send$default(WifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1 wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1, int i, boolean z, WifiNetworkModel wifiNetworkModel, List list, int i2) {
        Ref$ObjectRef ref$ObjectRef = wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1.$current;
        if ((i2 & 1) != 0) {
            i = ((WifiRepositoryImpl.WifiPickerTrackerInfo) ref$ObjectRef.element).state;
        }
        if ((i2 & 2) != 0) {
            z = ((WifiRepositoryImpl.WifiPickerTrackerInfo) ref$ObjectRef.element).isDefault;
        }
        if ((i2 & 4) != 0) {
            wifiNetworkModel = ((WifiRepositoryImpl.WifiPickerTrackerInfo) ref$ObjectRef.element).primaryNetwork;
        }
        if ((i2 & 8) != 0) {
            list = ((WifiRepositoryImpl.WifiPickerTrackerInfo) ref$ObjectRef.element).secondaryNetworks;
        }
        WifiRepositoryImpl.WifiPickerTrackerInfo wifiPickerTrackerInfo = new WifiRepositoryImpl.WifiPickerTrackerInfo(i, z, wifiNetworkModel, list);
        ref$ObjectRef.element = wifiPickerTrackerInfo;
        ((ProducerCoroutine) wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1.$$this$callbackFlow).mo2676trySendJP2dKIU(wifiPickerTrackerInfo);
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiEntriesChanged() {
        WifiRepositoryImpl wifiRepositoryImpl = this.$this_run;
        WifiPickerTracker wifiPickerTracker = wifiRepositoryImpl.wifiPickerTracker;
        WifiEntry mergedCarrierEntry = wifiPickerTracker != null ? wifiPickerTracker.getMergedCarrierEntry() : null;
        if (mergedCarrierEntry == null || !mergedCarrierEntry.isDefaultNetwork()) {
            mergedCarrierEntry = wifiPickerTracker != null ? wifiPickerTracker.mConnectedWifiEntry : null;
        }
        LogBuffer logBuffer = wifiRepositoryImpl.inputLogger;
        LogMessage logMessageObtain = logBuffer.obtain("WifiTrackerLibInputLog", LogLevel.DEBUG, new WifiRepositoryImpl$$ExternalSyntheticLambda0(2), null);
        ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(mergedCarrierEntry);
        logBuffer.commit(logMessageObtain);
        WifiPickerTracker wifiPickerTracker2 = wifiRepositoryImpl.wifiPickerTracker;
        Iterable arrayList = wifiPickerTracker2 != null ? new ArrayList(wifiPickerTracker2.mActiveWifiEntries) : EmptyList.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            WifiEntry wifiEntry = (WifiEntry) obj;
            if (!Intrinsics.areEqual(wifiEntry, mergedCarrierEntry) && !wifiEntry.isPrimaryNetwork()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            WifiEntry wifiEntry2 = (WifiEntry) obj2;
            wifiEntry2.getClass();
            arrayList3.add(wifiRepositoryImpl.toWifiNetworkModel(wifiEntry2));
        }
        WifiNetworkModel wifiNetworkModel = WifiRepositoryImpl.WIFI_NETWORK_DEFAULT;
        if (mergedCarrierEntry != null && mergedCarrierEntry.isPrimaryNetwork()) {
            wifiNetworkModel = wifiRepositoryImpl.toWifiNetworkModel(mergedCarrierEntry);
        }
        send$default(this, 0, mergedCarrierEntry != null ? mergedCarrierEntry.isDefaultNetwork() : false, wifiNetworkModel, arrayList3, 1);
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiStateChanged() {
        WifiPickerTracker wifiPickerTracker = this.$this_run.wifiPickerTracker;
        Integer numValueOf = wifiPickerTracker != null ? Integer.valueOf(wifiPickerTracker.mInjector.mCachedWifiState) : null;
        LogBuffer logBuffer = this.$this_run.inputLogger;
        LogMessage logMessageObtain = logBuffer.obtain("WifiTrackerLibInputLog", LogLevel.DEBUG, new WifiRepositoryImpl$$ExternalSyntheticLambda0(3), null);
        ((LogMessageImpl) logMessageObtain).int1 = numValueOf != null ? numValueOf.intValue() : -1;
        logBuffer.commit(logMessageObtain);
        send$default(this, numValueOf != null ? numValueOf.intValue() : 1, false, null, null, 14);
    }
}
