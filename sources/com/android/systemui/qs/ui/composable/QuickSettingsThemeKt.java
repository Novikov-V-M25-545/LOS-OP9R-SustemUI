package com.android.systemui.qs.ui.composable;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QuickSettingsThemeKt {
    public static final void QuickSettingsTheme(Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(500179343);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.ui.composable.QuickSettingsTheme (QuickSettingsTheme.kt:26)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ContextThemeWrapper(context, R.style.Theme_SystemUI_QuickSettings);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ProvidedValue providedValueProvides = staticProvidableCompositionLocal.provides((ContextThemeWrapper) objRememberedValue);
            QuickSettingsThemeKt$$ExternalSyntheticLambda0 quickSettingsThemeKt$$ExternalSyntheticLambda0 = new QuickSettingsThemeKt$$ExternalSyntheticLambda0(0);
            quickSettingsThemeKt$$ExternalSyntheticLambda0.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-980863793, true, quickSettingsThemeKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QuickSettingsThemeKt$$ExternalSyntheticLambda0 quickSettingsThemeKt$$ExternalSyntheticLambda02 = new QuickSettingsThemeKt$$ExternalSyntheticLambda0(1);
            quickSettingsThemeKt$$ExternalSyntheticLambda02.f$0 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(quickSettingsThemeKt$$ExternalSyntheticLambda02);
        }
    }
}
