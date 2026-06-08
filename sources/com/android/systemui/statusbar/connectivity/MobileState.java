package com.android.systemui.statusbar.connectivity;

import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.settingslib.Utils;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.settingslib.mobile.TelephonyIcons;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileState extends ConnectivityState {
    public final NetworkTypeResIdCache networkTypeResIdCache;
    public ServiceState serviceState;
    public SignalStrength signalStrength;
    public String networkName = null;
    public String networkNameData = null;
    public boolean dataSim = false;
    public boolean dataConnected = false;
    public boolean isEmergency = false;
    public boolean airplaneMode = false;
    public boolean carrierNetworkChangeMode = false;
    public boolean isDefault = false;
    public boolean userSetup = false;
    public boolean roaming = false;
    public int dataState = 0;
    public boolean defaultDataOff = false;
    public TelephonyDisplayInfo telephonyDisplayInfo = new TelephonyDisplayInfo(0, 0, false, false, false);
    public int carrierId = -1;

    public MobileState() {
        MobileIconCarrierIdOverridesImpl mobileIconCarrierIdOverridesImpl = new MobileIconCarrierIdOverridesImpl();
        NetworkTypeResIdCache networkTypeResIdCache = new NetworkTypeResIdCache();
        networkTypeResIdCache.overrides = mobileIconCarrierIdOverridesImpl;
        VarHandle.storeStoreFence();
        this.networkTypeResIdCache = networkTypeResIdCache;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final void copyFrom(ConnectivityState connectivityState) {
        MobileState mobileState = connectivityState instanceof MobileState ? (MobileState) connectivityState : null;
        if (mobileState == null) {
            throw new IllegalArgumentException("MobileState can only update from another MobileState");
        }
        super.copyFrom(mobileState);
        this.networkName = mobileState.networkName;
        this.networkNameData = mobileState.networkNameData;
        this.dataSim = mobileState.dataSim;
        this.dataConnected = mobileState.dataConnected;
        this.isEmergency = mobileState.isEmergency;
        this.airplaneMode = mobileState.airplaneMode;
        this.carrierNetworkChangeMode = mobileState.carrierNetworkChangeMode;
        this.isDefault = mobileState.isDefault;
        this.userSetup = mobileState.userSetup;
        this.roaming = mobileState.roaming;
        this.dataState = mobileState.dataState;
        this.defaultDataOff = mobileState.defaultDataOff;
        this.telephonyDisplayInfo = mobileState.telephonyDisplayInfo;
        this.serviceState = mobileState.serviceState;
        this.signalStrength = mobileState.signalStrength;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!MobileState.class.equals(obj != null ? obj.getClass() : null) || !super.equals(obj)) {
            return false;
        }
        MobileState mobileState = (MobileState) obj;
        return Intrinsics.areEqual(this.networkName, mobileState.networkName) && Intrinsics.areEqual(this.networkNameData, mobileState.networkNameData) && this.carrierId == mobileState.carrierId && this.dataSim == mobileState.dataSim && this.dataConnected == mobileState.dataConnected && this.isEmergency == mobileState.isEmergency && this.airplaneMode == mobileState.airplaneMode && this.carrierNetworkChangeMode == mobileState.carrierNetworkChangeMode && this.isDefault == mobileState.isDefault && this.userSetup == mobileState.userSetup && this.roaming == mobileState.roaming && this.dataState == mobileState.dataState && this.defaultDataOff == mobileState.defaultDataOff && Intrinsics.areEqual(this.telephonyDisplayInfo, mobileState.telephonyDisplayInfo) && Intrinsics.areEqual(this.serviceState, mobileState.serviceState) && Intrinsics.areEqual(this.signalStrength, mobileState.signalStrength);
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.networkName;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.networkNameData;
        int iHashCode3 = (this.telephonyDisplayInfo.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.carrierId, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.dataSim), 31, this.dataConnected), 31, this.isEmergency), 31, this.airplaneMode), 31, this.carrierNetworkChangeMode), 31, this.isDefault), 31, this.userSetup), 31, this.roaming) + this.dataState) * 31, 31, this.defaultDataOff)) * 31;
        ServiceState serviceState = this.serviceState;
        int iHashCode4 = (iHashCode3 + (serviceState != null ? serviceState.hashCode() : 0)) * 31;
        SignalStrength signalStrength = this.signalStrength;
        return iHashCode4 + (signalStrength != null ? signalStrength.hashCode() : 0);
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final List tableColumns() {
        return CollectionsKt.plus((Iterable) Arrays.asList("dataSim", "carrierId", "networkName", "networkNameData", "dataConnected", "roaming", "isDefault", "isEmergency", "airplaneMode", "carrierNetworkChangeMode", "userSetup", "dataState", "defaultDataOff", "showQuickSettingsRatIcon", "voiceServiceState", "isInService", "networkTypeIconCache", "serviceState", "signalStrength", "displayInfo"), (Collection) super.tableColumns());
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final List tableData() {
        SignalIcon$IconGroup signalIcon$IconGroup;
        Boolean boolValueOf = Boolean.valueOf(this.dataSim);
        Integer numValueOf = Integer.valueOf(this.carrierId);
        String str = this.networkName;
        String str2 = this.networkNameData;
        Boolean boolValueOf2 = Boolean.valueOf(this.dataConnected);
        Boolean boolValueOf3 = Boolean.valueOf(this.roaming);
        Boolean boolValueOf4 = Boolean.valueOf(this.isDefault);
        Boolean boolValueOf5 = Boolean.valueOf(this.isEmergency);
        Boolean boolValueOf6 = Boolean.valueOf(this.airplaneMode);
        Boolean boolValueOf7 = Boolean.valueOf(this.carrierNetworkChangeMode);
        Boolean boolValueOf8 = Boolean.valueOf(this.userSetup);
        Integer numValueOf2 = Integer.valueOf(this.dataState);
        Boolean boolValueOf9 = Boolean.valueOf(this.defaultDataOff);
        Boolean boolValueOf10 = Boolean.valueOf(this.dataConnected || (((signalIcon$IconGroup = this.iconGroup) == TelephonyIcons.DATA_DISABLED || signalIcon$IconGroup == TelephonyIcons.NOT_DEFAULT_DATA) && this.userSetup));
        ServiceState serviceState = this.serviceState;
        Integer numValueOf3 = Integer.valueOf(serviceState != null ? serviceState.getState() : -1);
        Boolean boolValueOf11 = Boolean.valueOf(Utils.isInService(this.serviceState));
        ServiceState serviceState2 = this.serviceState;
        String strAccess$minLog = serviceState2 != null ? MobileStateKt.access$minLog(serviceState2) : "(null)";
        SignalStrength signalStrength = this.signalStrength;
        List listAsList = Arrays.asList(boolValueOf, numValueOf, str, str2, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, numValueOf2, boolValueOf9, boolValueOf10, numValueOf3, boolValueOf11, this.networkTypeResIdCache, strAccess$minLog, signalStrength != null ? MobileStateKt.access$minLog(signalStrength) : "(null)", this.telephonyDisplayInfo);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsList, 10));
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next()));
        }
        return CollectionsKt.plus((Iterable) arrayList, (Collection) super.tableData());
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final void toString(StringBuilder sb) {
        SignalIcon$IconGroup signalIcon$IconGroup;
        super.toString(sb);
        sb.append(',');
        sb.append("dataSim=" + this.dataSim + ",");
        sb.append("carrierId=" + this.carrierId);
        sb.append("networkName=" + this.networkName + ",");
        sb.append("networkNameData=" + this.networkNameData + ",");
        sb.append("dataConnected=" + this.dataConnected + ",");
        sb.append("roaming=" + this.roaming + ",");
        sb.append("isDefault=" + this.isDefault + ",");
        sb.append("isEmergency=" + this.isEmergency + ",");
        sb.append("airplaneMode=" + this.airplaneMode + ",");
        sb.append("carrierNetworkChangeMode=" + this.carrierNetworkChangeMode + ",");
        sb.append("userSetup=" + this.userSetup + ",");
        sb.append("dataState=" + this.dataState + ",");
        sb.append("defaultDataOff=" + this.defaultDataOff + ",");
        sb.append("showQuickSettingsRatIcon=" + (this.dataConnected || (((signalIcon$IconGroup = this.iconGroup) == TelephonyIcons.DATA_DISABLED || signalIcon$IconGroup == TelephonyIcons.NOT_DEFAULT_DATA) && this.userSetup)) + ",");
        ServiceState serviceState = this.serviceState;
        sb.append("voiceServiceState=" + (serviceState != null ? serviceState.getState() : -1) + ",");
        sb.append("isInService=" + Utils.isInService(this.serviceState) + ",");
        StringBuilder sb2 = new StringBuilder("networkTypeIconCache=");
        sb2.append(this.networkTypeResIdCache);
        sb.append(sb2.toString());
        ServiceState serviceState2 = this.serviceState;
        sb.append("serviceState=" + (serviceState2 != null ? MobileStateKt.access$minLog(serviceState2) : "(null)") + ",");
        SignalStrength signalStrength = this.signalStrength;
        sb.append("signalStrength=" + (signalStrength != null ? MobileStateKt.access$minLog(signalStrength) : "(null)") + ",");
        sb.append("displayInfo=" + this.telephonyDisplayInfo);
    }

    public static /* synthetic */ void getNetworkTypeResIdCache$annotations() {
    }
}
