package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import android.graphics.Rect;
import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.ColorProfile;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ BatteryViewModel f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        BatteryViewModel batteryViewModel = this.f$1;
        return ((IsAreaDark) function0.invoke()).isDarkTheme((Rect) this.f$2.getValue()) ? ((ColorProfile) batteryViewModel.colorProfile$delegate.getValue()).dark : ((ColorProfile) batteryViewModel.colorProfile$delegate.getValue()).light;
    }
}
