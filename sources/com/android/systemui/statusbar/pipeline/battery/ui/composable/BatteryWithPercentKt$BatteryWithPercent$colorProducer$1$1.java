package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import android.graphics.Rect;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryWithPercentKt$BatteryWithPercent$colorProducer$1$1 implements Function0 {
    public /* synthetic */ MutableState $bounds$delegate;
    public /* synthetic */ Function0 $isDarkProvider;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long j;
        if (((IsAreaDark) this.$isDarkProvider.invoke()).isDarkTheme((Rect) this.$bounds$delegate.getValue())) {
            BatteryColors.DarkTheme.Default.INSTANCE.getClass();
            j = BatteryColors.DarkTheme.Default.fill;
        } else {
            BatteryColors.LightTheme.Default.INSTANCE.getClass();
            j = BatteryColors.LightTheme.Default.fill;
        }
        return Color.m434boximpl(j);
    }
}
