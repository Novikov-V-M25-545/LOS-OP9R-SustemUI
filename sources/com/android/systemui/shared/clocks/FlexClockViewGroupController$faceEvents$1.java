package com.android.systemui.shared.clocks;

import android.graphics.Rect;
import com.android.systemui.customization.clocks.view.DigitalClockTextView;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockViewGroupController$faceEvents$1 implements ClockFaceEvents {
    public /* synthetic */ FlexClockViewGroupController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onFontSettingChanged(float f) {
        Iterator it = this.this$0.view.getChildViews().iterator();
        while (it.hasNext()) {
            DigitalClockTextView.applyTextSize$default((FlexClockTextView) it.next(), Float.valueOf(f));
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onThemeChanged(ThemeConfig themeConfig) {
        FlexClockViewGroupController flexClockViewGroupController = this.this$0;
        FlexClockViewGroup flexClockViewGroup = flexClockViewGroupController.view;
        int defaultColor = themeConfig.getDefaultColor(flexClockViewGroupController.clockCtx.context);
        int aodColor = themeConfig.getAodColor(flexClockViewGroupController.clockCtx.context);
        Iterator it = flexClockViewGroup.getChildViews().iterator();
        while (it.hasNext()) {
            ((FlexClockTextView) it.next()).updateColor(defaultColor, aodColor);
        }
        flexClockViewGroup.invalidate();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onTimeTick() {
        FlexClockViewGroupController.access$refreshTime(this.this$0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onSecondaryDisplayChanged(boolean z) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onTargetRegionChanged(Rect rect) {
    }
}
