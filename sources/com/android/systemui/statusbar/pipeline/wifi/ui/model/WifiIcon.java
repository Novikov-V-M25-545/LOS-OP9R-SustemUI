package com.android.systemui.statusbar.pipeline.wifi.ui.model;

import android.content.Context;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.connectivity.WifiIcons;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WifiIcon extends Diffable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Hidden implements WifiIcon {
        public static final Hidden INSTANCE = new Hidden();

        public final String toString() {
            return "hidden";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Visible implements WifiIcon {
        public final ContentDescription.Loaded contentDescription;
        public final Icon.Resource icon;

        public Visible(int i, ContentDescription.Loaded loaded) {
            this.contentDescription = loaded;
            this.icon = new Icon.Resource(i, loaded);
        }

        public final String toString() {
            return String.valueOf(this.contentDescription.description);
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        if (Intrinsics.areEqual(((WifiIcon) diffable).toString(), toString())) {
            return;
        }
        tableRowLogger.logChange("icon", toString());
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("icon", toString());
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = null;

        public static WifiIcon fromModel(WifiNetworkModel wifiNetworkModel, Context context, boolean z) {
            WifiNetworkModel.HotspotDeviceType hotspotDeviceType;
            int i;
            boolean z2 = wifiNetworkModel instanceof WifiNetworkModel.Unavailable;
            Hidden hidden = Hidden.INSTANCE;
            if (z2 || (wifiNetworkModel instanceof WifiNetworkModel.Invalid) || (wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged)) {
                return hidden;
            }
            if (wifiNetworkModel instanceof WifiNetworkModel.Inactive) {
                int[] iArr = WifiIcons.WIFI_FULL_ICONS;
                return new Visible(R.drawable.ic_wifi_0, new ContentDescription.Loaded(AbstractResolvableFuture$$ExternalSyntheticOutline0.m(context.getString(R.string.accessibility_no_wifi), ",", context.getString(R.string.data_connection_no_internet))));
            }
            if (!(wifiNetworkModel instanceof WifiNetworkModel.Active)) {
                throw new NoWhenBranchMatchedException();
            }
            WifiNetworkModel.Active active = (WifiNetworkModel.Active) wifiNetworkModel;
            if (!z || (hotspotDeviceType = active.hotspotDeviceType) == WifiNetworkModel.HotspotDeviceType.NONE) {
                int i2 = active.level;
                String string = context.getString(AccessibilityContentDescriptions.WIFI_CONNECTION_STRENGTH[i2]);
                return active.isValidated ? new Visible(WifiIcons.WIFI_FULL_ICONS[i2], new ContentDescription.Loaded(string)) : new Visible(WifiIcons.WIFI_NO_INTERNET_ICONS[i2], new ContentDescription.Loaded(AbstractResolvableFuture$$ExternalSyntheticOutline0.m(string, ",", context.getString(R.string.data_connection_no_internet))));
            }
            switch (hotspotDeviceType.ordinal()) {
                case 0:
                    throw new IllegalStateException("NONE checked earlier");
                case 1:
                case 2:
                case 7:
                    i = R.drawable.ic_hotspot_phone;
                    break;
                case 3:
                    i = R.drawable.ic_hotspot_tablet;
                    break;
                case 4:
                    i = R.drawable.ic_hotspot_laptop;
                    break;
                case 5:
                    i = R.drawable.ic_hotspot_watch;
                    break;
                case 6:
                    i = R.drawable.ic_hotspot_auto;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return new Visible(i, new ContentDescription.Loaded(context.getString(R.string.accessibility_wifi_other_device)));
        }

        public static /* synthetic */ void getNO_INTERNET$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
        }
    }
}
