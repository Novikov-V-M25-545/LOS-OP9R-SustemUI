package com.android.systemui.settings.brightness;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ComposableProvider {
    public BrightnessSliderViewModel.Factory brightnessSliderViewModelFactory;

    public final void ProvideComposableContent(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1073990762);
        int i2 = i | (composerStartRestartGroup.changed(this) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.settings.brightness.ComposableProvider.ProvideComposableContent (ComposeDialogComposableProvider.kt:60)");
            }
            ComposeDialogComposableProviderKt.BrightnessSliderForDialog(this.brightnessSliderViewModelFactory, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableProvider$$ExternalSyntheticLambda0 composableProvider$$ExternalSyntheticLambda0 = new ComposableProvider$$ExternalSyntheticLambda0();
            composableProvider$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableProvider$$ExternalSyntheticLambda0);
        }
    }
}
