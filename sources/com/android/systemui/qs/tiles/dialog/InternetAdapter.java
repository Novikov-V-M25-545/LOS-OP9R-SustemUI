package com.android.systemui.qs.tiles.dialog;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.app.viewcapture.data.ViewNode;
import com.android.settingslib.Utils;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetAdapter extends RecyclerView.Adapter {
    public CoroutineScope mCoroutineScope;
    public View mHolderView;
    public InternetDetailsContentController mInternetDetailsContentController;
    public Boolean mIsInDetailsView;
    protected int mMaxEntriesCount;
    public List mWifiEntries;
    protected int mWifiEntriesCount;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternetViewHolder extends RecyclerView.ViewHolder {
        public Context mContext;
        public CoroutineScope mCoroutineScope;
        public InternetDetailsContentController mInternetDetailsContentController;
        public Boolean mIsInDetailsView;
        public StandaloneCoroutine mJob;
        public ImageView mWifiEndIcon;
        public ImageView mWifiIcon;
        public LinearLayout mWifiListLayout;
        public TextView mWifiSummaryText;
        public TextView mWifiTitleText;

        public final void wifiConnect(WifiEntry wifiEntry, View view) {
            InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
            if (wifiEntry.shouldEditBeforeConnect()) {
                String key = wifiEntry.getKey();
                Intent intent = new Intent("com.android.settings.WIFI_DIALOG");
                intent.putExtra("key_chosen_wifientry_key", key);
                intent.putExtra("connect_for_caller", true);
                intent.addFlags(268435456);
                intent.addFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE);
                internetDetailsContentController.mActivityStarter.startActivity(intent, false);
                return;
            }
            if (!wifiEntry.canConnect()) {
                if (wifiEntry.isSaved()) {
                    Log.w("InternetAdapter", "The saved Wi-Fi network does not allow to connect. SSID:" + wifiEntry.getSsid());
                    internetDetailsContentController.launchWifiDetailsSetting(view, wifiEntry.getKey());
                    return;
                }
                return;
            }
            internetDetailsContentController.getClass();
            boolean z = InternetDetailsContentController.DEBUG;
            if (wifiEntry.getWifiConfiguration() != null) {
                if (z) {
                    BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(new StringBuilder("connect networkId="), wifiEntry.getWifiConfiguration().networkId, "InternetDetailsContentController");
                }
            } else if (z) {
                Log.d("InternetDetailsContentController", "connect to unsaved network " + wifiEntry.getTitle());
            }
            ActivityStarter activityStarter = internetDetailsContentController.mActivityStarter;
            InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback = new InternetDetailsContentController.WifiEntryConnectCallback();
            wifiEntryConnectCallback.mActivityStarter = activityStarter;
            wifiEntryConnectCallback.mWifiEntry = wifiEntry;
            wifiEntryConnectCallback.mInternetDetailsContentController = internetDetailsContentController;
            VarHandle.storeStoreFence();
            wifiEntry.connect(wifiEntryConnectCallback);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.mWifiEntriesCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Drawable drawable;
        InternetViewHolder internetViewHolder = (InternetViewHolder) viewHolder;
        List list = this.mWifiEntries;
        if (list == null || i >= this.mWifiEntriesCount) {
            return;
        }
        WifiEntry wifiEntry = (WifiEntry) list.get(i);
        ImageView imageView = internetViewHolder.mWifiIcon;
        Drawable wifiDrawable = internetViewHolder.mInternetDetailsContentController.getWifiDrawable(wifiEntry);
        int i2 = 0;
        Drawable drawable2 = null;
        if (wifiDrawable == null) {
            drawable = null;
        } else {
            wifiDrawable.setTint(Utils.getColorAttrDefaultColor(R.attr.textColorTertiary, 0, internetViewHolder.mContext));
            AtomicReference atomicReference = new AtomicReference();
            atomicReference.set(wifiDrawable);
            drawable = (Drawable) atomicReference.get();
        }
        imageView.setImageDrawable(drawable);
        String title = wifiEntry.getTitle();
        Spanned spannedFromHtml = Html.fromHtml(wifiEntry.getSummary(false), 0);
        internetViewHolder.mWifiTitleText.setText(title);
        if (TextUtils.isEmpty(spannedFromHtml)) {
            internetViewHolder.mWifiSummaryText.setVisibility(8);
        } else {
            internetViewHolder.mWifiSummaryText.setVisibility(0);
            internetViewHolder.mWifiSummaryText.setText(spannedFromHtml);
        }
        int connectedState = wifiEntry.getConnectedState();
        int i3 = 1;
        char c = 3;
        switch (com.android.wifitrackerlib.Utils.getSingleSecurityTypeFromMultipleSecurityTypes(wifiEntry.getSecurityTypes())) {
            case 1:
                c = 1;
                break;
            case 2:
                c = 2;
                break;
            case 3:
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                break;
            case 4:
                c = 5;
                break;
            case 5:
                c = 6;
                break;
            case 6:
                c = 4;
                break;
            case 7:
            case 8:
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
            default:
                c = 0;
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                c = 7;
                break;
        }
        if (connectedState != 0) {
            drawable2 = internetViewHolder.mContext.getDrawable(com.android.wm.shell.R.drawable.ic_settings_24dp);
        } else if (c != 0 && c != 4) {
            drawable2 = internetViewHolder.mContext.getDrawable(com.android.wm.shell.R.drawable.ic_friction_lock_closed);
        }
        if (drawable2 == null) {
            internetViewHolder.mWifiEndIcon.setVisibility(8);
        } else {
            internetViewHolder.mWifiEndIcon.setVisibility(0);
            internetViewHolder.mWifiEndIcon.setImageDrawable(drawable2);
        }
        internetViewHolder.mWifiListLayout.setEnabled(wifiEntry.canConnect() || wifiEntry.canDisconnect() || wifiEntry.isSaved());
        if (internetViewHolder.mIsInDetailsView.booleanValue()) {
            internetViewHolder.mWifiTitleText.setTextAppearance(com.android.wm.shell.R.style.TextAppearance_TileDetailsEntryTitle);
            internetViewHolder.mWifiSummaryText.setTextAppearance(com.android.wm.shell.R.style.TextAppearance_TileDetailsEntrySubTitle);
            if (internetViewHolder.mWifiIcon.getDrawable() != null) {
                internetViewHolder.mWifiIcon.setColorFilter(internetViewHolder.mContext.getColor(R.color.materialColorOnTertiaryFixed));
            }
            if (internetViewHolder.mWifiEndIcon.getDrawable() != null) {
                internetViewHolder.mWifiEndIcon.setColorFilter(internetViewHolder.mContext.getColor(R.color.materialColorOnTertiaryFixed));
            }
        }
        if (connectedState != 0) {
            LinearLayout linearLayout = internetViewHolder.mWifiListLayout;
            InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0 = new InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0(i2);
            internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0.f$0 = internetViewHolder;
            internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0.f$1 = wifiEntry;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0);
            return;
        }
        LinearLayout linearLayout2 = internetViewHolder.mWifiListLayout;
        InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02 = new InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0(i3);
        internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02.f$0 = internetViewHolder;
        internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02.f$1 = wifiEntry;
        VarHandle.storeStoreFence();
        linearLayout2.setOnClickListener(internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        this.mHolderView = LayoutInflater.from(viewGroup.getContext()).inflate(com.android.wm.shell.R.layout.internet_list_item, viewGroup, false);
        View view = this.mHolderView;
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        CoroutineScope coroutineScope = this.mCoroutineScope;
        Boolean bool = this.mIsInDetailsView;
        InternetViewHolder internetViewHolder = new InternetViewHolder(view);
        internetViewHolder.mContext = view.getContext();
        internetViewHolder.mInternetDetailsContentController = internetDetailsContentController;
        internetViewHolder.mCoroutineScope = coroutineScope;
        internetViewHolder.mIsInDetailsView = bool;
        internetViewHolder.mWifiListLayout = (LinearLayout) view.requireViewById(com.android.wm.shell.R.id.wifi_list);
        internetViewHolder.mWifiIcon = (ImageView) view.requireViewById(com.android.wm.shell.R.id.wifi_icon);
        internetViewHolder.mWifiTitleText = (TextView) view.requireViewById(com.android.wm.shell.R.id.wifi_title);
        internetViewHolder.mWifiSummaryText = (TextView) view.requireViewById(com.android.wm.shell.R.id.wifi_summary);
        internetViewHolder.mWifiEndIcon = (ImageView) view.requireViewById(com.android.wm.shell.R.id.wifi_end_icon);
        VarHandle.storeStoreFence();
        return internetViewHolder;
    }
}
