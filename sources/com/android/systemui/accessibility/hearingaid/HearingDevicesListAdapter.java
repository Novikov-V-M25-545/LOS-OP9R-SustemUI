package com.android.systemui.accessibility.hearingaid;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.bluetooth.qsdialog.DeviceItem;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesListAdapter extends RecyclerView.Adapter {
    public HearingDevicesDialogDelegate mCallback;
    public List mItemList;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceItemViewHolder extends RecyclerView.ViewHolder {
        public View mContainer;
        public Context mContext;
        public View mDividerView;
        public ImageView mGearIcon;
        public View mGearView;
        public ImageView mIconView;
        public TextView mNameView;
        public TextView mSummaryView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.mItemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DeviceItem deviceItem = (DeviceItem) this.mItemList.get(i);
        DeviceItemViewHolder deviceItemViewHolder = (DeviceItemViewHolder) viewHolder;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.mCallback;
        View view = deviceItemViewHolder.mContainer;
        boolean z = deviceItem.isEnabled;
        boolean z2 = deviceItem.isActive;
        view.setEnabled(z);
        View view2 = deviceItemViewHolder.mContainer;
        HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0 hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0 = new HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0(0);
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0.f$0 = hearingDevicesDialogDelegate;
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0.f$1 = deviceItem;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0);
        deviceItemViewHolder.mContainer.setBackground(deviceItemViewHolder.mContext.getDrawable(deviceItem.background.intValue()));
        int color = z2 ? deviceItemViewHolder.mContext.getColor(R.color.materialColorOnSecondaryContainer) : deviceItemViewHolder.mContext.getColor(R.color.materialColorOnTertiaryFixed);
        Pair pair = deviceItem.iconWithDescription;
        deviceItemViewHolder.mIconView.setImageDrawable((Drawable) pair.getFirst());
        deviceItemViewHolder.mIconView.setContentDescription((CharSequence) pair.getSecond());
        TextView textView = deviceItemViewHolder.mNameView;
        int i2 = com.android.wm.shell.R.style.TextAppearance_BluetoothTileDialog;
        textView.setTextAppearance(z2 ? 2132018317 : 2132018316);
        deviceItemViewHolder.mNameView.setText(deviceItem.deviceName);
        TextView textView2 = deviceItemViewHolder.mSummaryView;
        if (z2) {
            i2 = 2132018317;
        }
        textView2.setTextAppearance(i2);
        deviceItemViewHolder.mSummaryView.setText(deviceItem.connectionSummary);
        deviceItemViewHolder.mGearIcon.getDrawable().mutate().setTint(color);
        View view3 = deviceItemViewHolder.mGearView;
        HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0 hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02 = new HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0(1);
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02.f$0 = hearingDevicesDialogDelegate;
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02.f$1 = deviceItem;
        VarHandle.storeStoreFence();
        view3.setOnClickListener(hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02);
        deviceItemViewHolder.mDividerView.setBackgroundColor(color);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(com.android.wm.shell.R.layout.bluetooth_device_item, viewGroup, false);
        Context context = viewGroup.getContext();
        DeviceItemViewHolder deviceItemViewHolder = new DeviceItemViewHolder(viewInflate);
        deviceItemViewHolder.mContext = context;
        deviceItemViewHolder.mContainer = viewInflate.requireViewById(com.android.wm.shell.R.id.bluetooth_device_row);
        deviceItemViewHolder.mNameView = (TextView) viewInflate.requireViewById(com.android.wm.shell.R.id.bluetooth_device_name);
        deviceItemViewHolder.mSummaryView = (TextView) viewInflate.requireViewById(com.android.wm.shell.R.id.bluetooth_device_summary);
        deviceItemViewHolder.mIconView = (ImageView) viewInflate.requireViewById(com.android.wm.shell.R.id.bluetooth_device_icon);
        deviceItemViewHolder.mGearIcon = (ImageView) viewInflate.requireViewById(com.android.wm.shell.R.id.gear_icon_image);
        deviceItemViewHolder.mGearView = viewInflate.requireViewById(com.android.wm.shell.R.id.gear_icon);
        deviceItemViewHolder.mDividerView = viewInflate.requireViewById(com.android.wm.shell.R.id.divider);
        VarHandle.storeStoreFence();
        return deviceItemViewHolder;
    }
}
