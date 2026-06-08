package com.android.systemui.statusbar.events.ui.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.statusbar.events.BackgroundAnimatableView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryStatusEventComposeChip extends FrameLayout implements BackgroundAnimatableView {
    public final ComposeView composeInner;
    public final LinearLayout roundedContainer;

    public BatteryStatusEventComposeChip(int i, int i2, boolean z, Context context) {
        super(context, null);
        FrameLayout.inflate(context, R.layout.status_bar_event_chip_compose, this);
        LinearLayout linearLayout = (LinearLayout) requireViewById(R.id.rounded_container);
        this.roundedContainer = linearLayout;
        ComposeView composeView = (ComposeView) requireViewById(R.id.compose_view);
        this.composeInner = composeView;
        BatteryStatusEventComposeChip$$ExternalSyntheticLambda0 batteryStatusEventComposeChip$$ExternalSyntheticLambda0 = new BatteryStatusEventComposeChip$$ExternalSyntheticLambda0(0);
        batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$0 = i;
        batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$1 = i2;
        batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-1443489792, true, batteryStatusEventComposeChip$$ExternalSyntheticLambda0));
        linearLayout.setBackground(((FrameLayout) this).mContext.getDrawable(R.drawable.statusbar_battery_chip_bg));
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public final View getContentView() {
        return this.composeInner;
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public final void setBoundsForAnimation(int i, int i2, int i3, int i4) {
        this.roundedContainer.setLeftTopRightBottom(i - getLeft(), i2 - getTop(), i3 - getLeft(), i4 - getTop());
    }
}
