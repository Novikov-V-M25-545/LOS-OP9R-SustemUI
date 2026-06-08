package androidx.compose.material3;

import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SliderState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        SliderState sliderState = this.f$1;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        if (!z) {
            SemanticsPropertiesKt.disabled(semanticsConfiguration);
        }
        SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, String.valueOf(MathKt.roundToInt(sliderState.valueState$delegate.getFloatValue() * 100) / 100.0f));
        SliderKt$$ExternalSyntheticLambda5 sliderKt$$ExternalSyntheticLambda5 = new SliderKt$$ExternalSyntheticLambda5(1);
        sliderKt$$ExternalSyntheticLambda5.f$0 = sliderState;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.SetProgress, new AccessibilityAction(null, sliderKt$$ExternalSyntheticLambda5));
        return Unit.INSTANCE;
    }
}
