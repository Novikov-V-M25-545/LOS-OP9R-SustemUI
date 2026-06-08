package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EditModeButtonKt {
    public static final void EditModeButton(EditModeButtonViewModel editModeButtonViewModel, Modifier modifier, boolean z, Composer composer, int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        EditModeButtonKt$$ExternalSyntheticLambda1 editModeButtonKt$$ExternalSyntheticLambda1;
        Composer composerStartRestartGroup = composer.startRestartGroup(1454905719);
        int i2 = i | (composerStartRestartGroup.changedInstance(editModeButtonViewModel) ? 4 : 2) | 48 | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButton (EditModeButton.kt:80)");
            }
            if (!((Boolean) editModeButtonViewModel.isEditButtonVisible$delegate.getValue()).booleanValue()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    editModeButtonKt$$ExternalSyntheticLambda1 = new EditModeButtonKt$$ExternalSyntheticLambda1(1);
                    editModeButtonKt$$ExternalSyntheticLambda1.f$1 = editModeButtonViewModel;
                    editModeButtonKt$$ExternalSyntheticLambda1.f$2 = modifier;
                    editModeButtonKt$$ExternalSyntheticLambda1.f$0 = z;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(editModeButtonKt$$ExternalSyntheticLambda1);
                }
                return;
            }
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.LocalContentColor;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ProvidedValue providedValueProvides = dynamicProvidableCompositionLocal.provides(Color.m434boximpl(colorScheme.onSurface));
            EditModeButtonKt$$ExternalSyntheticLambda1 editModeButtonKt$$ExternalSyntheticLambda12 = new EditModeButtonKt$$ExternalSyntheticLambda1(0);
            editModeButtonKt$$ExternalSyntheticLambda12.f$0 = z;
            editModeButtonKt$$ExternalSyntheticLambda12.f$1 = editModeButtonViewModel;
            editModeButtonKt$$ExternalSyntheticLambda12.f$2 = modifier;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(949956151, true, editModeButtonKt$$ExternalSyntheticLambda12, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            editModeButtonKt$$ExternalSyntheticLambda1 = new EditModeButtonKt$$ExternalSyntheticLambda1(2);
            editModeButtonKt$$ExternalSyntheticLambda1.f$1 = editModeButtonViewModel;
            editModeButtonKt$$ExternalSyntheticLambda1.f$2 = modifier;
            editModeButtonKt$$ExternalSyntheticLambda1.f$0 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editModeButtonKt$$ExternalSyntheticLambda1);
        }
    }
}
