package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBarElementProvider implements LockscreenElementProvider {
    public DaggerReferenceGlobalRootComponent.KeyguardStatusBarViewComponentFactory componentFactory;
    public Context context;
    public Lazy elements$delegate;
    public dagger.Lazy notificationPanelView;
    public KeyguardStatusBarViewModel viewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StatusBarElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ StatusBarElementProvider this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(260860334);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.StatusBarElementProvider.StatusBarElement.LockscreenElement (StatusBarElementProvider.kt:83)");
                }
                this.this$0.StatusBar(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                StatusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0 statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0 = new StatusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0();
                statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0.f$0 = this;
                statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0);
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void StatusBar(androidx.compose.ui.Modifier r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.StatusBarElementProvider.StatusBar(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
