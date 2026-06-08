package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SettingsMenuElementProvider implements LockscreenElementProvider {
    public ActivityStarter activityStarter;
    public Context context;
    public Lazy elements$delegate;
    public KeyguardTouchHandlingViewModel.Factory touchHandlingViewModelFactory;
    public VibratorHelper vibratorHelper;
    public KeyguardSettingsMenuViewModel viewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsMenuElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ SettingsMenuElementProvider this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(-675733091);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.SettingsMenuElementProvider.SettingsMenuElement.LockscreenElement (SettingsMenuElementProvider.kt:63)");
                }
                this.this$0.SettingsMenu(null, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                SettingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0 settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0 = new SettingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0();
                settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0.f$0 = this;
                settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final ElementKey getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void SettingsMenu(androidx.compose.ui.Modifier r15, androidx.compose.runtime.Composer r16, int r17) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SettingsMenuElementProvider.SettingsMenu(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
