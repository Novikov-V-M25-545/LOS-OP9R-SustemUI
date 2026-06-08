package androidx.compose.foundation.layout;

import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WindowInsetsPaddingKt {
    public static final ProvidableModifierLocal ModifierLocalConsumedWindowInsets;

    static {
        WindowInsetsPaddingKt$$ExternalSyntheticLambda0 windowInsetsPaddingKt$$ExternalSyntheticLambda0 = new WindowInsetsPaddingKt$$ExternalSyntheticLambda0();
        ProvidableModifierLocal providableModifierLocal = new ProvidableModifierLocal();
        providableModifierLocal.defaultFactory = windowInsetsPaddingKt$$ExternalSyntheticLambda0;
        ModifierLocalConsumedWindowInsets = providableModifierLocal;
    }

    public static final Modifier windowInsetsPadding(Modifier modifier, WindowInsets windowInsets) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        WindowInsetsPaddingKt$consumeWindowInsets$2 windowInsetsPaddingKt$consumeWindowInsets$2 = new WindowInsetsPaddingKt$consumeWindowInsets$2(1);
        windowInsetsPaddingKt$consumeWindowInsets$2.$insets = windowInsets;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, windowInsetsPaddingKt$consumeWindowInsets$2);
    }
}
