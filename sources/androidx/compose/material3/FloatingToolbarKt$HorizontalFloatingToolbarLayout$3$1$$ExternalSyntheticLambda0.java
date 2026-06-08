package androidx.compose.material3;

import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FloatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        String str2 = this.f$1;
        MutableState mutableState = this.f$2;
        Function1 function1 = this.f$3;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
        boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
        FloatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda1 floatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda1 = new FloatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda1(0);
        floatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        FloatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda1 floatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda12 = new FloatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda1(1);
        floatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda12.f$0 = function1;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setCustomActions(semanticsConfiguration, Collections.singletonList(zBooleanValue ? new CustomAccessibilityAction(str2, floatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda12) : new CustomAccessibilityAction(str, floatingToolbarKt$HorizontalFloatingToolbarLayout$3$1$$ExternalSyntheticLambda1)));
        return Unit.INSTANCE;
    }
}
