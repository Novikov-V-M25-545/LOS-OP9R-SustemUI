package com.android.systemui.shared.clocks;

import android.graphics.Rect;
import android.icu.text.SimpleDateFormat;
import com.android.systemui.customization.clocks.DigitalTimeFormatter;
import com.android.systemui.customization.clocks.DigitalTimespec;
import com.android.systemui.customization.clocks.DigitalTimespecHandler;
import com.android.systemui.customization.clocks.view.DigitalClockTextView;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import com.android.systemui.shared.clocks.view.FlexClockTextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockTextViewController$faceEvents$1 implements ClockFaceEvents {
    public /* synthetic */ FlexClockTextViewController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onFontSettingChanged(float f) {
        DigitalClockTextView.applyTextSize$default(this.this$0.view, Float.valueOf(f));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onThemeChanged(ThemeConfig themeConfig) {
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        flexClockTextViewController.view.updateColor(themeConfig.getDefaultColor(flexClockTextViewController.clockCtx.context), themeConfig.getAodColor(flexClockTextViewController.clockCtx.context));
        flexClockTextViewController.refreshTime();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onTimeTick() {
        DigitalTimeFormatter digitalTimeFormatter;
        SimpleDateFormat simpleDateFormat;
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        flexClockTextViewController.refreshTime();
        FlexClockTextView flexClockTextView = flexClockTextViewController.view;
        DigitalTimespecHandler digitalTimespecHandler = flexClockTextViewController.timespec;
        String str = null;
        if (digitalTimespecHandler.timespec == DigitalTimespec.TIME_FULL_FORMAT && (simpleDateFormat = (digitalTimeFormatter = digitalTimespecHandler.formatter).contentDescriptionFormat) != null) {
            str = simpleDateFormat.format(digitalTimeFormatter.timeKeeper.cal.getTime());
        }
        flexClockTextView.setContentDescription(str);
        flexClockTextView.setImportantForAccessibility(flexClockTextView.getContentDescription() == null ? 2 : 1);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onSecondaryDisplayChanged(boolean z) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onTargetRegionChanged(Rect rect) {
    }
}
