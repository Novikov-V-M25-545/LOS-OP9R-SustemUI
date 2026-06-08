package com.android.systemui.qs.external.ui.dialog;

import android.content.DialogInterface;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.external.TileData;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileRequestDialogDelegate implements SystemUIDialog.Delegate {
    public DialogInterface.OnClickListener dialogListener;
    public SystemUIDialogFactory sysuiDialogFactory;
    public TileData tileData;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass44 tileRequestDialogViewModelFactory;

    public final void TileRequestDialogContent(SystemUIDialog systemUIDialog, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-522045979);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(systemUIDialog) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate.TileRequestDialogContent (TileRequestDialogDelegate.kt:62)");
            }
            TileRequestDialogDelegate$$ExternalSyntheticLambda1 tileRequestDialogDelegate$$ExternalSyntheticLambda1 = new TileRequestDialogDelegate$$ExternalSyntheticLambda1(i3);
            tileRequestDialogDelegate$$ExternalSyntheticLambda1.f$0 = this;
            tileRequestDialogDelegate$$ExternalSyntheticLambda1.f$1 = systemUIDialog;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1659676847, true, tileRequestDialogDelegate$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileRequestDialogDelegate$$ExternalSyntheticLambda2 tileRequestDialogDelegate$$ExternalSyntheticLambda2 = new TileRequestDialogDelegate$$ExternalSyntheticLambda2();
            tileRequestDialogDelegate$$ExternalSyntheticLambda2.f$0 = this;
            tileRequestDialogDelegate$$ExternalSyntheticLambda2.f$1 = systemUIDialog;
            tileRequestDialogDelegate$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileRequestDialogDelegate$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialogFactory systemUIDialogFactory = this.sysuiDialogFactory;
        TileRequestDialogDelegate$$ExternalSyntheticLambda0 tileRequestDialogDelegate$$ExternalSyntheticLambda0 = new TileRequestDialogDelegate$$ExternalSyntheticLambda0();
        tileRequestDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, null, 0, null, null, ComposableLambdaKt.composableLambdaInstance(-1777087518, true, tileRequestDialogDelegate$$ExternalSyntheticLambda0), 31);
    }
}
