package com.android.settingslib.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaRoute2Info;
import android.media.NearbyDevice;
import android.media.RouteListingPreference;
import android.text.TextUtils;
import android.util.Log;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MediaDevice implements Comparable {
    public int mConnectedRecord;
    public final Context mContext;
    public final DynamicRouteAttributes mDynamicRouteAttributes;
    public boolean mIsSuggested;
    public boolean mIsSuggestedByApp;
    public int mRangeZone = 0;
    public final RouteListingPreference.Item mRlpItem;
    public final MediaRoute2Info mRouteInfo;
    public int mState;
    int mType;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Api34Impl {
        public static String composeSubtext(RouteListingPreference.Item item, Context context) {
            int subText = item.getSubText();
            if (subText == 10000) {
                return (String) item.getCustomSubtextMessage();
            }
            switch (subText) {
                case 1:
                    return context.getString(R.string.media_output_status_unknown_error);
                case 2:
                    return context.getString(R.string.media_output_status_require_premium);
                case 3:
                    return context.getString(R.string.media_output_status_not_support_downloads);
                case 4:
                    return context.getString(R.string.media_output_status_try_after_ad);
                case 5:
                    return context.getString(R.string.media_output_status_device_in_low_power_mode);
                case 6:
                    return context.getString(R.string.media_output_status_unauthorized);
                case 7:
                    return context.getString(R.string.media_output_status_track_unsupported);
                default:
                    return "";
            }
        }

        public static boolean hasOngoingSession(RouteListingPreference.Item item) {
            return (item == null || (item.getFlags() & 1) == 0) ? false : true;
        }

        public static boolean isHostForOngoingSession(RouteListingPreference.Item item) {
            int flags = item != null ? item.getFlags() : 0;
            return ((flags & 1) == 0 || (flags & 2) == 0) ? false : true;
        }

        public static boolean isSuggestedDevice(RouteListingPreference.Item item) {
            return (item == null || (item.getFlags() & 4) == 0) ? false : true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MediaDevice(android.content.Context r3, android.media.MediaRoute2Info r4, com.android.settingslib.media.DynamicRouteAttributes r5, android.media.RouteListingPreference.Item r6) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mRangeZone = r0
            r2.mContext = r3
            r2.mRouteInfo = r4
            r2.mRlpItem = r6
            r2.mDynamicRouteAttributes = r5
            r3 = 2
            r5 = 5
            if (r4 != 0) goto L15
            r2.mType = r5
            goto L5d
        L15:
            int r4 = r4.getType()
            if (r4 == r3) goto L5a
            r6 = 3
            if (r4 == r6) goto L57
            r0 = 4
            if (r4 == r0) goto L57
            if (r4 == r5) goto L57
            r0 = 6
            if (r4 == r0) goto L57
            r1 = 19
            if (r4 == r1) goto L57
            r6 = 26
            if (r4 == r6) goto L54
            r6 = 29
            if (r4 == r6) goto L51
            r6 = 1003(0x3eb, float:1.406E-42)
            if (r4 == r6) goto L4c
            r6 = 2000(0x7d0, float:2.803E-42)
            if (r4 == r6) goto L48
            r6 = 22
            if (r4 == r6) goto L51
            r6 = 23
            if (r4 == r6) goto L54
            switch(r4) {
                case 8: goto L54;
                case 9: goto L51;
                case 10: goto L51;
                case 11: goto L51;
                case 12: goto L51;
                case 13: goto L51;
                default: goto L45;
            }
        L45:
            r2.mType = r0
            goto L5d
        L48:
            r4 = 7
            r2.mType = r4
            goto L5d
        L4c:
            r4 = 8
            r2.mType = r4
            goto L5d
        L51:
            r2.mType = r3
            goto L5d
        L54:
            r2.mType = r5
            goto L5d
        L57:
            r2.mType = r6
            goto L5d
        L5a:
            r4 = 1
            r2.mType = r4
        L5d:
            r2.mState = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.MediaDevice.<init>(android.content.Context, android.media.MediaRoute2Info, com.android.settingslib.media.DynamicRouteAttributes, android.media.RouteListingPreference$Item):void");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        String str;
        MediaDevice mediaDevice = (MediaDevice) obj;
        if (mediaDevice == null) {
            return -1;
        }
        if (isConnected() ^ mediaDevice.isConnected()) {
            return isConnected() ? -1 : 1;
        }
        if (this.mState == 4) {
            return -1;
        }
        if (mediaDevice.mState == 4) {
            return 1;
        }
        if (isSuggestedDevice()) {
            return -1;
        }
        if (mediaDevice.isSuggestedDevice()) {
            return 1;
        }
        int i = this.mType;
        int i2 = mediaDevice.mType;
        if (i != i2) {
            return i < i2 ? -1 : 1;
        }
        if (isMutingExpectedDevice()) {
            return -1;
        }
        if (mediaDevice.isMutingExpectedDevice()) {
            return 1;
        }
        if (isFastPairDevice()) {
            return -1;
        }
        if (mediaDevice.isFastPairDevice()) {
            return 1;
        }
        if (isCarKitDevice()) {
            return -1;
        }
        if (mediaDevice.isCarKitDevice()) {
            return 1;
        }
        if (NearbyDevice.compareRangeZones(this.mRangeZone, mediaDevice.mRangeZone) != 0) {
            return NearbyDevice.compareRangeZones(this.mRangeZone, mediaDevice.mRangeZone);
        }
        ConnectionRecordManager connectionRecordManager = ConnectionRecordManager.getInstance();
        synchronized (connectionRecordManager) {
            str = connectionRecordManager.mLastSelectedDevice;
        }
        if (TextUtils.equals(str, getId())) {
            return -1;
        }
        if (TextUtils.equals(str, mediaDevice.getId())) {
            return 1;
        }
        int i3 = this.mConnectedRecord;
        int i4 = mediaDevice.mConnectedRecord;
        return (i3 == i4 || (i4 <= 0 && i3 <= 0)) ? getName().compareToIgnoreCase(mediaDevice.getName()) : i4 - i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MediaDevice) {
            return ((MediaDevice) obj).getId().equals(getId());
        }
        return false;
    }

    public int getCurrentVolume() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getVolume();
        }
        Log.w("MediaDevice", "Unable to get current volume. RouteInfo is empty");
        return 0;
    }

    public final int getDeviceType() {
        return this.mType;
    }

    public abstract Drawable getIcon();

    public abstract Drawable getIconWithoutBackground();

    public abstract String getId();

    public int getMaxVolume() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getVolumeMax();
        }
        Log.w("MediaDevice", "Unable to get max volume. RouteInfo is empty");
        return 0;
    }

    public abstract String getName();

    public int getSelectionBehavior() {
        RouteListingPreference.Item item = this.mRlpItem;
        if (item != null) {
            return item.getSelectionBehavior();
        }
        return 1;
    }

    public final int getSuggestionProvider() {
        if (!isSuggestedDevice()) {
            return 0;
        }
        if (Api34Impl.isSuggestedDevice(this.mRlpItem)) {
            return 1;
        }
        return this.mIsSuggestedByApp ? 2 : 3;
    }

    public final void initDeviceRecord() {
        int i;
        ConnectionRecordManager connectionRecordManager = ConnectionRecordManager.getInstance();
        Context context = this.mContext;
        synchronized (connectionRecordManager) {
            connectionRecordManager.mLastSelectedDevice = context.getSharedPreferences("seamless_transfer_record", 0).getString("last_selected_device", null);
        }
        ConnectionRecordManager connectionRecordManager2 = ConnectionRecordManager.getInstance();
        Context context2 = this.mContext;
        String id = getId();
        synchronized (connectionRecordManager2) {
            i = context2.getSharedPreferences("seamless_transfer_record", 0).getInt(id, 0);
        }
        this.mConnectedRecord = i;
    }

    public boolean isCarKitDevice() {
        return false;
    }

    public abstract boolean isConnected();

    public boolean isFastPairDevice() {
        return false;
    }

    public boolean isMutingExpectedDevice() {
        return false;
    }

    public boolean isSelected() {
        DynamicRouteAttributes dynamicRouteAttributes = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes == null) {
            return false;
        }
        return dynamicRouteAttributes.selected;
    }

    public final boolean isSuggestedDevice() {
        return this.mIsSuggested || Api34Impl.isSuggestedDevice(this.mRlpItem);
    }

    public boolean isVolumeFixed() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getVolumeHandling() == 0;
        }
        Log.w("MediaDevice", "RouteInfo is empty, regarded as volume fixed.");
        return true;
    }

    public final String toString() {
        String simple;
        List<String> features;
        StringBuilder sb = new StringBuilder("MediaDevice (");
        sb.append(getClass().getSimpleName());
        sb.append("): { name=");
        sb.append(getName());
        sb.append(", type=");
        int i = this.mType;
        switch (i) {
            case 0:
                simple = "UNKNOWN";
                break;
            case 1:
                simple = "PHONE_DEVICE";
                break;
            case 2:
                simple = "USB_C_AUDIO_DEVICE";
                break;
            case 3:
                simple = "3POINT5_MM_AUDIO_DEVICE";
                break;
            case 4:
                simple = "FAST_PAIR_BLUETOOTH_DEVICE";
                break;
            case 5:
                simple = "BLUETOOTH_DEVICE";
                break;
            case 6:
                simple = "CAST_DEVICE";
                break;
            case 7:
                simple = "CAST_GROUP_DEVICE";
                break;
            case 8:
                simple = "REMOTE_AUDIO_VIDEO_RECEIVER";
                break;
            default:
                simple = TextUtils.formatSimple("UNSUPPORTED(%d)", new Object[]{Integer.valueOf(i)});
                break;
        }
        sb.append(simple);
        sb.append(", id=");
        sb.append(getId());
        sb.append(", volume=");
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(getCurrentVolume());
        sb2.append("/");
        sb2.append(getMaxVolume());
        String strConcat = "";
        sb2.append(isVolumeFixed() ? "/fixed" : "");
        sb2.append("]");
        sb.append(sb2.toString());
        sb.append(", attributes=");
        ArrayList arrayList = new ArrayList();
        if (isSelected()) {
            arrayList.add("selected");
        }
        DynamicRouteAttributes dynamicRouteAttributes = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes == null ? false : dynamicRouteAttributes.transferable) {
            arrayList.add("transferable");
        }
        DynamicRouteAttributes dynamicRouteAttributes2 = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes2 == null ? false : dynamicRouteAttributes2.selectable) {
            arrayList.add("selectable");
        }
        DynamicRouteAttributes dynamicRouteAttributes3 = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes3 == null ? false : dynamicRouteAttributes3.deselectable) {
            arrayList.add("deselectable");
        }
        if (this.mRlpItem != null) {
            arrayList.add("hasRLP");
        }
        if (Api34Impl.hasOngoingSession(this.mRlpItem)) {
            arrayList.add("ongoingSession");
        }
        if (Api34Impl.isHostForOngoingSession(this.mRlpItem)) {
            arrayList.add("ongoingSessionHost");
        }
        if (isMutingExpectedDevice()) {
            arrayList.add("mutingExpectedDevice");
        }
        sb.append("[" + TextUtils.join(", ", arrayList) + "]");
        if (isSuggestedDevice()) {
            ArrayList arrayList2 = new ArrayList();
            if (this.mIsSuggested) {
                arrayList2.add("IDS");
            }
            if (Api34Impl.isSuggestedDevice(this.mRlpItem)) {
                arrayList2.add("RLP");
            }
            strConcat = ",  suggestedBy=".concat("[" + TextUtils.join(", ", arrayList2) + "]");
        }
        sb.append(strConcat);
        sb.append(", rangeZone=");
        sb.append(NearbyDevice.rangeZoneToString(this.mRangeZone));
        sb.append(", routeFeatures=");
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info == null) {
            Log.w("MediaDevice", "Unable to get features. RouteInfo is empty");
            features = new ArrayList<>();
        } else {
            features = mediaRoute2Info.getFeatures();
        }
        sb.append(String.join("|", features));
        sb.append(" }");
        return sb.toString();
    }
}
