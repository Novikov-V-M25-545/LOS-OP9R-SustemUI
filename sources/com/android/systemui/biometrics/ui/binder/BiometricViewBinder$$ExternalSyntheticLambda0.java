package com.android.systemui.biometrics.ui.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricViewBinder$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PromptViewModel f$0;
    public /* synthetic */ Spaghetti.Callback f$1;

    public /* synthetic */ BiometricViewBinder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        switch (i) {
            case 0:
                PromptViewModel promptViewModel = this.f$0;
                Spaghetti.Callback callback = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.biometrics.ui.binder.BiometricViewBinder.bind.<anonymous> (BiometricViewBinder.kt:143)");
                    }
                    BiometricViewBinder$$ExternalSyntheticLambda0 biometricViewBinder$$ExternalSyntheticLambda0 = new BiometricViewBinder$$ExternalSyntheticLambda0(i2);
                    biometricViewBinder$$ExternalSyntheticLambda0.f$0 = promptViewModel;
                    biometricViewBinder$$ExternalSyntheticLambda0.f$1 = callback;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(222280347, true, biometricViewBinder$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                PromptViewModel promptViewModel2 = this.f$0;
                Spaghetti.Callback callback2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.biometrics.ui.binder.BiometricViewBinder.bind.<anonymous>.<anonymous> (BiometricViewBinder.kt:143)");
                    }
                    BiometricPromptFallbackViewKt.BiometricPromptFallbackView(promptViewModel2, callback2, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
