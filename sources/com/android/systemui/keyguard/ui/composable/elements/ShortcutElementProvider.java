package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutElementProvider implements LockscreenElementProvider {
    public Context context;
    public Lazy elements$delegate;
    public KeyguardIndicationController indicationController;
    public KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder;
    public KeyguardQuickAffordancesCombinedViewModel viewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShortcutElement implements LockscreenElement {
        public final Context context;
        public final boolean isStart;
        public final ElementKey key;

        public ShortcutElement(ElementKey elementKey, boolean z) {
            this.key = elementKey;
            this.isStart = z;
            this.context = ShortcutElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(869762185);
            if ((i & 48) == 0) {
                i2 = (composerStartRestartGroup.changed(this) ? 32 : 16) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.ShortcutElement.LockscreenElement (ShortcutElementProvider.kt:72)");
                }
                ShortcutElementProvider.this.Shortcut(48, composerStartRestartGroup, null, this.isStart);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                ShortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0 shortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0 = new ShortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0();
                shortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0.f$0 = this;
                shortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                shortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(shortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0);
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

    public final void Shortcut(int i, Composer composer, Modifier modifier, boolean z) {
        ShortcutElementProvider shortcutElementProvider;
        KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel = this.viewModel;
        Composer composerStartRestartGroup = composer.startRestartGroup(2043722079);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | 3072 | (composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES);
        if (composerStartRestartGroup.shouldExecute((i2 & 9235) != 9234, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.Shortcut (ShortcutElementProvider.kt:90)");
            }
            int i3 = z ? R.id.start_button : R.id.end_button;
            Flow flow = z ? keyguardQuickAffordancesCombinedViewModel.startButton : keyguardQuickAffordancesCombinedViewModel.endButton;
            ReadonlyStateFlow readonlyStateFlow = keyguardQuickAffordancesCombinedViewModel.transitionAlpha;
            KeyguardIndicationController keyguardIndicationController = this.indicationController;
            KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.keyguardQuickAffordanceViewBinder;
            composerStartRestartGroup.startReplaceGroup(1216883207);
            composerStartRestartGroup.endReplaceGroup();
            shortcutElementProvider = this;
            shortcutElementProvider.Shortcut(i3, flow, readonlyStateFlow, keyguardIndicationController, keyguardQuickAffordanceViewBinder, companion, composerStartRestartGroup, (i2 << 6) & 3670016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = companion;
        } else {
            shortcutElementProvider = this;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutElementProvider$$ExternalSyntheticLambda1 shortcutElementProvider$$ExternalSyntheticLambda1 = new ShortcutElementProvider$$ExternalSyntheticLambda1();
            shortcutElementProvider$$ExternalSyntheticLambda1.f$0 = shortcutElementProvider;
            shortcutElementProvider$$ExternalSyntheticLambda1.f$1 = z;
            shortcutElementProvider$$ExternalSyntheticLambda1.f$4 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutElementProvider$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Shortcut(int r17, kotlinx.coroutines.flow.Flow r18, kotlinx.coroutines.flow.Flow r19, com.android.systemui.statusbar.KeyguardIndicationController r20, com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.Shortcut(int, kotlinx.coroutines.flow.Flow, kotlinx.coroutines.flow.Flow, com.android.systemui.statusbar.KeyguardIndicationController, com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
