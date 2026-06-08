package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import com.android.systemui.statusbar.systemstatusicons.airplane.ui.viewmodel.AirplaneModeIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.alarm.ui.viewmodel.NextAlarmIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.bluetooth.ui.viewmodel.BluetoothIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.connecteddisplay.ui.viewmodel.ConnectedDisplayIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.datasaver.ui.viewmodel.DataSaverIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ethernet.ui.viewmodel.EthernetIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.hotspot.ui.viewmodel.HotspotIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel.MobileSystemStatusIconsViewModel;
import com.android.systemui.statusbar.systemstatusicons.profile.ui.viewmodel.ManagedProfileIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ringer.ui.viewmodel.MuteIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ringer.ui.viewmodel.VibrateIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.vpn.ui.viewmodel.VpnIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.wifi.ui.viewmodel.WifiIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.zenmode.ui.viewmodel.ZenModeIconViewModel;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemStatusIconsViewModel$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemStatusIconsViewModel f$0;

    public /* synthetic */ SystemStatusIconsViewModel$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SystemStatusIconsViewModel systemStatusIconsViewModel = this.f$0;
        switch (i) {
            case 0:
                return Arrays.asList((AirplaneModeIconViewModel) systemStatusIconsViewModel.airplaneModeIcon$delegate.getValue(), (BluetoothIconViewModel) systemStatusIconsViewModel.bluetoothIcon$delegate.getValue(), (ConnectedDisplayIconViewModel) systemStatusIconsViewModel.connectedDisplayIcon$delegate.getValue(), (DataSaverIconViewModel) systemStatusIconsViewModel.dataSaverIcon$delegate.getValue(), (EthernetIconViewModel) systemStatusIconsViewModel.ethernetIcon$delegate.getValue(), (HotspotIconViewModel) systemStatusIconsViewModel.hotspotIcon$delegate.getValue(), (ManagedProfileIconViewModel) systemStatusIconsViewModel.managedProfileIcon$delegate.getValue(), (MobileSystemStatusIconsViewModel) systemStatusIconsViewModel.mobileIcons$delegate.getValue(), (MuteIconViewModel) systemStatusIconsViewModel.muteIcon$delegate.getValue(), (NextAlarmIconViewModel) systemStatusIconsViewModel.nextAlarmIcon$delegate.getValue(), (VibrateIconViewModel) systemStatusIconsViewModel.vibrateIcon$delegate.getValue(), (VpnIconViewModel) systemStatusIconsViewModel.vpnIcon$delegate.getValue(), (WifiIconViewModel) systemStatusIconsViewModel.wifiIcon$delegate.getValue(), (ZenModeIconViewModel) systemStatusIconsViewModel.zenModeIcon$delegate.getValue());
            default:
                List list = (List) systemStatusIconsViewModel.unOrderedIconViewModels$delegate.getValue();
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Object obj : list) {
                    linkedHashMap.put(((SystemStatusIconViewModel) obj).getSlotName(), obj);
                }
                return linkedHashMap;
        }
    }
}
