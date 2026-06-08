package com.android.systemui.statusbar;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import com.android.systemui.statusbar.events.BackgroundAnimatableView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectedDisplayChip extends FrameLayout implements BackgroundAnimatableView {
    public FrameLayout iconContainer;

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.iconContainer.setBackground(getContext().getDrawable(R.drawable.statusbar_chip_bg));
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public final void setBoundsForAnimation(int i, int i2, int i3, int i4) {
        this.iconContainer.setLeftTopRightBottom(i - getLeft(), i2 - getTop(), i3 - getLeft(), i4 - getTop());
    }
}
