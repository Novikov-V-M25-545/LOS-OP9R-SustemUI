package com.android.systemui.statusbar.notification.icon;

import android.util.Log;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconManager$sensitivityListener$1 implements PipelineEntry.OnSensitivityChangedListener {
    public /* synthetic */ IconManager this$0;

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry.OnSensitivityChangedListener
    public final void onSensitivityChanged(NotificationEntry notificationEntry) {
        try {
            this.this$0.updateIcons(notificationEntry, false);
        } catch (InflationException e) {
            Log.e("IconManager", "Unable to update icon", e);
        }
    }
}
