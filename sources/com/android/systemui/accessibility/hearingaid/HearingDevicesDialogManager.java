package com.android.systemui.accessibility.hearingaid;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesDialogManager {
    public final Executor mBackgroundExecutor;
    public final HearingDevicesChecker mDevicesChecker;
    public SystemUIDialog mDialog;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass45 mDialogFactory;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final Executor mMainExecutor;

    public HearingDevicesDialogManager(DialogTransitionAnimator dialogTransitionAnimator, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass45 anonymousClass45, HearingDevicesChecker hearingDevicesChecker, Executor executor, Executor executor2) {
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mDialogFactory = anonymousClass45;
        this.mDevicesChecker = hearingDevicesChecker;
        this.mBackgroundExecutor = executor;
        this.mMainExecutor = executor2;
    }

    public final void showDialog(Expandable expandable, int i) {
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
            this.mDialog = null;
        }
        HearingDevicesDialogManager$$ExternalSyntheticLambda0 hearingDevicesDialogManager$$ExternalSyntheticLambda0 = new HearingDevicesDialogManager$$ExternalSyntheticLambda0();
        hearingDevicesDialogManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(hearingDevicesDialogManager$$ExternalSyntheticLambda0);
        HearingDevicesDialogManager$$ExternalSyntheticLambda1 hearingDevicesDialogManager$$ExternalSyntheticLambda1 = new HearingDevicesDialogManager$$ExternalSyntheticLambda1();
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$0 = this;
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$1 = future;
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$2 = i;
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$3 = expandable;
        VarHandle.storeStoreFence();
        future.delegate.addListener(hearingDevicesDialogManager$$ExternalSyntheticLambda1, this.mMainExecutor);
    }
}
