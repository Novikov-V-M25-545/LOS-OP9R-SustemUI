package com.android.systemui.flashlight.ui.dialog;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.flashlight.shared.logger.FlashlightLogger;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightDialogDelegate implements SystemUIDialog.Delegate {
    public ComponentSystemUIDialog currentDialog;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final FlashlightLogger logger;
    public final ShadeDialogContextInteractorImpl shadeDialogContextInteractor;
    public final SystemUIDialogFactory sysuiDialogFactory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass52 viewModelFactory;

    /* JADX INFO: renamed from: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$createDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DefaultLifecycleObserver {
        public /* synthetic */ FlashlightDialogDelegate this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onStop$1() {
            Assert.isMainThread();
            this.this$0.currentDialog = null;
        }
    }

    public FlashlightDialogDelegate(CoroutineContext coroutineContext, SystemUIDialogFactory systemUIDialogFactory, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, DialogTransitionAnimator dialogTransitionAnimator, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass52 anonymousClass52, FlashlightLogger flashlightLogger) {
        this.sysuiDialogFactory = systemUIDialogFactory;
        this.shadeDialogContextInteractor = shadeDialogContextInteractorImpl;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.viewModelFactory = anonymousClass52;
        this.logger = flashlightLogger;
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.flashlight_strength to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.flashlight_strength to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects com.android.systemui.flashlight_strength to be enabled.");
        }
        flashlightLogger.dialogW("UnexpectedlyInLegacyMode on init");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlashlightDialogContent(com.android.systemui.statusbar.phone.SystemUIDialog r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.FlashlightDialogContent(com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.flashlight_strength to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.flashlight_strength to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects com.android.systemui.flashlight_strength to be enabled.");
        }
        FlashlightLogger flashlightLogger = this.logger;
        flashlightLogger.dialogW("UnexpectedlyInLegacyMode on create dialog");
        Assert.isMainThread();
        if (this.currentDialog != null) {
            flashlightLogger.dialogW("Already open when creating, dismissing it and creating a new one");
            ComponentSystemUIDialog componentSystemUIDialog = this.currentDialog;
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.dismiss();
            }
            ComponentSystemUIDialog componentSystemUIDialog2 = this.currentDialog;
            componentSystemUIDialog2.getClass();
            return componentSystemUIDialog2;
        }
        Context context = this.shadeDialogContextInteractor.getContext();
        FlashlightDialogDelegate$$ExternalSyntheticLambda0 flashlightDialogDelegate$$ExternalSyntheticLambda0 = new FlashlightDialogDelegate$$ExternalSyntheticLambda0();
        flashlightDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(this.sysuiDialogFactory, context, 0, null, null, ComposableLambdaKt.composableLambdaInstance(1173823737, true, flashlightDialogDelegate$$ExternalSyntheticLambda0), 30);
        this.currentDialog = componentSystemUIDialogCreate$default;
        LifecycleRegistry lifecycleRegistry$1 = componentSystemUIDialogCreate$default.getLifecycleRegistry$1();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        lifecycleRegistry$1.addObserver(anonymousClass2);
        ComponentSystemUIDialog componentSystemUIDialog3 = this.currentDialog;
        componentSystemUIDialog3.getClass();
        return componentSystemUIDialog3;
    }
}
