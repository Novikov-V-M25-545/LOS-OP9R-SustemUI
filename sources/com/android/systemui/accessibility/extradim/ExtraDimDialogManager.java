package com.android.systemui.accessibility.extradim;

import android.os.Handler;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraDimDialogManager {
    public SystemUIDialog dialog;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public Provider extraDimDialogDelegateProvider;
    public ActivityStarter mActivityStarter;
    public Handler mainHandler;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Expandable $expandable;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ExtraDimDialogManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 1;
            switch (this.$r8$classId) {
                case 0:
                    ExtraDimDialogManager extraDimDialogManager = this.this$0;
                    ActivityStarter activityStarter = extraDimDialogManager.mActivityStarter;
                    Expandable expandable = this.$expandable;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                    anonymousClass1.this$0 = extraDimDialogManager;
                    anonymousClass1.$expandable = expandable;
                    VarHandle.storeStoreFence();
                    activityStarter.executeRunnableDismissingKeyguard(anonymousClass1, null, true, true, false);
                    break;
                default:
                    ExtraDimDialogManager extraDimDialogManager2 = this.this$0;
                    Expandable expandable2 = this.$expandable;
                    SystemUIDialog systemUIDialog = extraDimDialogManager2.dialog;
                    if (systemUIDialog != null) {
                        systemUIDialog.dismiss();
                    }
                    SystemUIDialog systemUIDialogCreateDialog = ((ExtraDimDialogDelegate) extraDimDialogManager2.extraDimDialogDelegateProvider.get()).createDialog();
                    extraDimDialogManager2.dialog = systemUIDialogCreateDialog;
                    DialogTransitionAnimator.Controller controllerM = expandable2 != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, null, expandable2) : null;
                    if (controllerM == null) {
                        systemUIDialogCreateDialog.show();
                    } else {
                        extraDimDialogManager2.dialogTransitionAnimator.show(systemUIDialogCreateDialog, controllerM, true);
                    }
                    break;
            }
        }
    }

    public final void dismissKeyguardIfNeededAndShowDialog(Expandable expandable) {
        Handler handler = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$expandable = expandable;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
