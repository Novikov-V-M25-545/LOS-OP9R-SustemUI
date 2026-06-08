package com.android.systemui.statusbar.pipeline;

import android.R;
import android.content.Context;
import com.android.systemui.flags.FeatureFlags;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarPipelineFlags {
    public final FeatureFlags featureFlags;
    public final String mobileSlot;
    public final String wifiSlot;

    public StatusBarPipelineFlags(Context context, FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
        this.mobileSlot = context.getString(R.string.sync_binding_label);
        this.wifiSlot = context.getString(R.string.time_picker_dialog_title);
    }
}
