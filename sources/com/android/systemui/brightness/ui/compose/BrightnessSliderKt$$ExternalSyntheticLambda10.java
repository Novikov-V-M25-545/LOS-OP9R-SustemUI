package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BrightnessSliderViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ ContainerColors f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ BrightnessSliderKt$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BrightnessSliderViewModel brightnessSliderViewModel = this.f$0;
                Modifier modifier = this.f$1;
                ContainerColors containerColors = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                BrightnessSliderKt.BrightnessSliderContainer(brightnessSliderViewModel, modifier, containerColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                BrightnessSliderViewModel brightnessSliderViewModel2 = this.f$0;
                Modifier modifier2 = this.f$1;
                ContainerColors containerColors2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                BrightnessSliderKt.BrightnessSliderContainer(brightnessSliderViewModel2, modifier2, containerColors2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
