package com.android.wifitrackerlib;

import android.net.wifi.sharedconnectivity.app.HotspotNetwork;
import com.android.app.viewcapture.data.ViewNode;
import java.net.InetAddress;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiEntry$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WifiEntry$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(!((WifiEntry) obj).isPrimaryNetwork());
            case 1:
                return Boolean.valueOf(!((WifiEntry) obj).isSuggestion());
            case 2:
                return Integer.valueOf(-((WifiEntry) obj).getLevel());
            case 3:
                return ((InetAddress) obj).getHostAddress();
            case 4:
                return ((WifiEntry) obj).getTitle();
            case 5:
                return ((WifiEntry) obj).getTitle();
            case 6:
                return Boolean.valueOf(((WifiEntry) obj).getConnectedState() != 2);
            case 7:
                return Boolean.valueOf(!(((WifiEntry) obj) instanceof KnownNetworkEntry));
            case 8:
                return Boolean.valueOf(!(((WifiEntry) obj) instanceof HotspotNetworkEntry));
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                WifiEntry wifiEntry = (WifiEntry) obj;
                int connectionStrength = 0;
                if (wifiEntry instanceof HotspotNetworkEntry) {
                    HotspotNetworkEntry hotspotNetworkEntry = (HotspotNetworkEntry) wifiEntry;
                    synchronized (hotspotNetworkEntry) {
                        HotspotNetwork hotspotNetwork = hotspotNetworkEntry.mHotspotNetworkData;
                        if (hotspotNetwork != null) {
                            connectionStrength = hotspotNetwork.getNetworkProviderInfo().getConnectionStrength();
                        }
                    }
                    connectionStrength = -connectionStrength;
                }
                return Integer.valueOf(connectionStrength);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return Boolean.valueOf(!((WifiEntry) obj).canConnect());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return Boolean.valueOf(!((WifiEntry) obj).isSubscription());
            default:
                return Boolean.valueOf(!((WifiEntry) obj).isSaved());
        }
    }
}
