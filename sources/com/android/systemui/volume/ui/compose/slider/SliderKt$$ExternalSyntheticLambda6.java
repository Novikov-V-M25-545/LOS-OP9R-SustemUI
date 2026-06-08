package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ AccessibilityParams f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ ClosedFloatingPointRange f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AccessibilityParams accessibilityParams = this.f$0;
        boolean z = this.f$1;
        float f = this.f$2;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$3;
        float f2 = this.f$4;
        Function1 function1 = this.f$5;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, accessibilityParams.contentDescription);
        if (z) {
            String str = accessibilityParams.stateDescription;
            if (str != null) {
                SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, str);
            }
            SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsConfiguration, new ProgressBarRangeInfo(f, closedFloatingPointRange, 0));
        } else {
            SemanticsPropertiesKt.disabled(semanticsConfiguration);
        }
        SliderKt$$ExternalSyntheticLambda8 sliderKt$$ExternalSyntheticLambda8 = new SliderKt$$ExternalSyntheticLambda8();
        sliderKt$$ExternalSyntheticLambda8.f$0 = f;
        sliderKt$$ExternalSyntheticLambda8.f$1 = f2;
        sliderKt$$ExternalSyntheticLambda8.f$2 = closedFloatingPointRange;
        sliderKt$$ExternalSyntheticLambda8.f$3 = function1;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.SetProgress, new AccessibilityAction(null, sliderKt$$ExternalSyntheticLambda8));
        return Unit.INSTANCE;
    }
}
