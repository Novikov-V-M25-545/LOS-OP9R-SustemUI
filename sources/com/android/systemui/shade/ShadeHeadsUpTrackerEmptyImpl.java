package com.android.systemui.shade;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController$$ExternalSyntheticLambda0;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeadsUpTrackerEmptyImpl implements ShadeHeadsUpTracker {
    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public final ExpandableNotificationRow getTrackedHeadsUpNotification() {
        return null;
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public final void addTrackingHeadsUpListener(Consumer consumer) {
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public final void removeTrackingHeadsUpListener(HeadsUpAppearanceController$$ExternalSyntheticLambda0 headsUpAppearanceController$$ExternalSyntheticLambda0) {
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public final void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController) {
    }
}
