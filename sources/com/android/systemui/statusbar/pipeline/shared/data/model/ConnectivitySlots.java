package com.android.systemui.statusbar.pipeline.shared.data.model;

import android.R;
import android.content.Context;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectivitySlots {
    public final Map slotByName;

    public ConnectivitySlots(Context context) {
        this.slotByName = MapsKt.mapOf(new Pair(context.getString(R.string.status_bar_zen), ConnectivitySlot.AIRPLANE), new Pair(context.getString(R.string.sync_binding_label), ConnectivitySlot.MOBILE), new Pair(context.getString(R.string.time_picker_dialog_title), ConnectivitySlot.WIFI), new Pair(context.getString(R.string.storage_usb), ConnectivitySlot.ETHERNET));
    }
}
