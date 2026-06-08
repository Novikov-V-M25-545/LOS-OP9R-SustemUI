package com.android.systemui.qs.panels.ui.dialog;

import android.content.Context;
import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.LifecycleRegistry;
import com.android.systemui.dialog.ui.composable.AlertDialogContentKt;
import com.android.systemui.qs.panels.domain.interactor.SizedTilesResetInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSResetDialogDelegate implements SystemUIDialog.Delegate {
    public ComponentSystemUIDialog currentDialog;
    public Function0 onReset;
    public SizedTilesResetInteractor resetInteractor;
    public ShadeDialogContextInteractorImpl shadeDialogContextInteractor;
    public SystemUIDialogFactory sysuiDialogFactory;

    public final void ResetConfirmationDialog(SystemUIDialog systemUIDialog, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1857595153);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(systemUIDialog) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate.ResetConfirmationDialog (QSResetDialogDelegate.kt:75)");
            }
            ComposableLambda composableLambda = ComposableSingletons$QSResetDialogDelegateKt.lambda$2017574447;
            ComposableLambda composableLambda2 = ComposableSingletons$QSResetDialogDelegateKt.f52lambda$1974505458;
            QSResetDialogDelegate$$ExternalSyntheticLambda1 qSResetDialogDelegate$$ExternalSyntheticLambda1 = new QSResetDialogDelegate$$ExternalSyntheticLambda1();
            qSResetDialogDelegate$$ExternalSyntheticLambda1.f$0 = systemUIDialog;
            qSResetDialogDelegate$$ExternalSyntheticLambda1.f$1 = this;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1065843285, true, qSResetDialogDelegate$$ExternalSyntheticLambda1, composerStartRestartGroup, 54);
            QSResetDialogDelegate$$ExternalSyntheticLambda2 qSResetDialogDelegate$$ExternalSyntheticLambda2 = new QSResetDialogDelegate$$ExternalSyntheticLambda2();
            qSResetDialogDelegate$$ExternalSyntheticLambda2.f$0 = systemUIDialog;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m2287AlertDialogContentegy_3UM(composableLambda, composableLambda2, null, null, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-762955894, true, qSResetDialogDelegate$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), null, 0.0f, composerStartRestartGroup, 221238, 204);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QSResetDialogDelegate$$ExternalSyntheticLambda3 qSResetDialogDelegate$$ExternalSyntheticLambda3 = new QSResetDialogDelegate$$ExternalSyntheticLambda3();
            qSResetDialogDelegate$$ExternalSyntheticLambda3.f$0 = this;
            qSResetDialogDelegate$$ExternalSyntheticLambda3.f$1 = systemUIDialog;
            qSResetDialogDelegate$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(qSResetDialogDelegate$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        Assert.isMainThread();
        if (this.currentDialog != null) {
            Log.d("ResetDialogDelegate", "Dialog is already open, dismissing it and creating a new one.");
            ComponentSystemUIDialog componentSystemUIDialog = this.currentDialog;
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.dismiss();
            }
        }
        SystemUIDialogFactory systemUIDialogFactory = this.sysuiDialogFactory;
        Context context = this.shadeDialogContextInteractor.getContext();
        QSResetDialogDelegate$$ExternalSyntheticLambda0 qSResetDialogDelegate$$ExternalSyntheticLambda0 = new QSResetDialogDelegate$$ExternalSyntheticLambda0();
        qSResetDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, null, null, ComposableLambdaKt.composableLambdaInstance(423726146, true, qSResetDialogDelegate$$ExternalSyntheticLambda0), 30);
        LifecycleRegistry lifecycleRegistry$1 = componentSystemUIDialogCreate$default.getLifecycleRegistry$1();
        QSResetDialogDelegate$createDialog$2$1 qSResetDialogDelegate$createDialog$2$1 = new QSResetDialogDelegate$createDialog$2$1();
        qSResetDialogDelegate$createDialog$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        lifecycleRegistry$1.addObserver(qSResetDialogDelegate$createDialog$2$1);
        this.currentDialog = componentSystemUIDialogCreate$default;
        return componentSystemUIDialogCreate$default;
    }
}
