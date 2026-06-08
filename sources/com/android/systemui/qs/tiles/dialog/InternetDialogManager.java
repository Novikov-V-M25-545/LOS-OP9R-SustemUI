package com.android.systemui.qs.tiles.dialog;

import android.util.Log;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetDialogManager {
    public static SystemUIDialog dialog;
    public final CoroutineDispatcher bgDispatcher;
    public ContextScope coroutineScope;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass26 dialogFactory;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final ShadeModeInteractorImpl shadeModeInteractor;

    public InternetDialogManager(DialogTransitionAnimator dialogTransitionAnimator, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass26 anonymousClass26, CoroutineDispatcher coroutineDispatcher, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.dialogFactory = anonymousClass26;
        this.bgDispatcher = coroutineDispatcher;
        this.shadeModeInteractor = shadeModeInteractorImpl;
    }

    public final void create(boolean z, boolean z2, Expandable expandable) {
        this.shadeModeInteractor.isDualShade();
        if (dialog != null) {
            if (InternetDialogManagerKt.DEBUG) {
                Log.d("InternetDialogFactory", "InternetDialog is showing, do not create it twice.");
                return;
            }
            return;
        }
        CoroutineContext coroutineContextNewTracingContext = TracingKt.newTracingContext("InternetDialogScope");
        CoroutineDispatcher coroutineDispatcher = this.bgDispatcher;
        coroutineDispatcher.getClass();
        ContextScope contextScopeCoroutineScope = CoroutineScopeKt.CoroutineScope(CoroutineContext.DefaultImpls.plus(coroutineDispatcher, coroutineContextNewTracingContext));
        this.coroutineScope = contextScopeCoroutineScope;
        dialog = this.dialogFactory.create(true, z, z2, contextScopeCoroutineScope).createDialog();
        DialogTransitionAnimator.Controller controllerM = expandable != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "internet", expandable) : null;
        if (controllerM != null) {
            SystemUIDialog systemUIDialog = dialog;
            systemUIDialog.getClass();
            this.dialogTransitionAnimator.show(systemUIDialog, controllerM, true);
        } else {
            SystemUIDialog systemUIDialog2 = dialog;
            if (systemUIDialog2 != null) {
                systemUIDialog2.show();
            }
        }
    }

    public final void destroyDialog() {
        if (InternetDialogManagerKt.DEBUG) {
            Log.d("InternetDialogFactory", "destroyDialog");
        }
        if (dialog != null) {
            ContextScope contextScope = this.coroutineScope;
            if (contextScope == null) {
                contextScope = null;
            }
            CoroutineScopeKt.cancel(contextScope, null);
        }
        dialog = null;
    }
}
