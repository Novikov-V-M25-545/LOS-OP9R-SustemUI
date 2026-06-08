package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockIconElementProvider implements LockscreenElementProvider {
    public CoroutineScope applicationScope;
    public AuthController authController;
    public Context context;
    public Lazy deviceEntryBackgroundViewModel;
    public Lazy deviceEntryForegroundViewModel;
    public Lazy deviceEntryIconViewModel;
    public kotlin.Lazy elements$delegate;
    public Lazy falsingManager;
    public FeatureFlagsClassicDebug featureFlags;
    public LogBuffer logBuffer;
    public CoroutineDispatcher mainDispatcher;
    public Lazy msdlPlayer;
    public Lazy vibratorHelper;
    public WindowManager windowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LockIconElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ LockIconElementProvider this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(1694410371);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider.LockIconElement.LockscreenElement (LockIconElementProvider.kt:87)");
                }
                this.this$0.m2326LockIconxlTTphs(null, null, composerStartRestartGroup, 0, 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0 lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0 = new LockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0();
                lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0.f$0 = this;
                lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0);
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

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX INFO: renamed from: LockIcon-xlTTphs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2326LockIconxlTTphs(androidx.compose.ui.graphics.Color r8, androidx.compose.ui.Modifier r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider.m2326LockIconxlTTphs(androidx.compose.ui.graphics.Color, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
