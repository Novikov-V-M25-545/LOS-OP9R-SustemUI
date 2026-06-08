package com.android.systemui.keyguard.ui.view.layout.sections;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.shade.LargeScreenHeaderHelper;
import com.android.wm.shell.R;
import dagger.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultNotificationStackScrollLayoutSection extends NotificationStackScrollLayoutSection {
    public Lazy largeScreenHeaderHelperLazy;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin);
        boolean z = this.context.getResources().getBoolean(R.bool.config_use_large_screen_shade_header);
        int largeScreenHeaderHeight = ((LargeScreenHeaderHelper) this.largeScreenHeaderHelperLazy.get()).getLargeScreenHeaderHeight();
        if (!z) {
            largeScreenHeaderHeight = 0;
        }
        constraintSet.connect(R.id.nssl_placeholder, 3, R.id.smart_space_barrier_bottom, 4, dimensionPixelSize + largeScreenHeaderHeight);
        constraintSet.connect(R.id.nssl_placeholder, 6, 0, 6);
        constraintSet.connect(R.id.nssl_placeholder, 7, 0, 7);
        constraintSet.createBarrier(R.id.nssl_placeholder_barrier_bottom, 2, 0, R.id.device_entry_icon_view, R.id.ambient_indication_container);
        constraintSet.connect(R.id.nssl_placeholder, 4, R.id.nssl_placeholder_barrier_bottom, 3);
    }
}
