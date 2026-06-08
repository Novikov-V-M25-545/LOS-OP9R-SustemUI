package com.android.systemui.qs.tiles;

import android.app.Dialog;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.CastDetailsViewModel;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.DialogKt;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CastTile f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ CastTile$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogTransitionAnimator.Controller controllerM;
        switch (this.$r8$classId) {
            case 0:
                CastTile castTile = this.f$0;
                Consumer consumer = (Consumer) this.f$1;
                CastDetailsViewModel castDetailsViewModel = (CastDetailsViewModel) this.f$2;
                if (!((KeyguardStateControllerImpl) castTile.mKeyguard).mShowing) {
                    consumer.accept(castDetailsViewModel);
                } else {
                    ActivityStarter activityStarter = castTile.mActivityStarter;
                    CastTile$$ExternalSyntheticLambda2 castTile$$ExternalSyntheticLambda2 = new CastTile$$ExternalSyntheticLambda2();
                    castTile$$ExternalSyntheticLambda2.f$0 = consumer;
                    castTile$$ExternalSyntheticLambda2.f$1 = castDetailsViewModel;
                    VarHandle.storeStoreFence();
                    activityStarter.dismissKeyguardThenExecute(castTile$$ExternalSyntheticLambda2, null, true);
                }
                break;
            default:
                CastTile castTile2 = this.f$0;
                Expandable expandable = (Expandable) this.f$1;
                Dialog dialog = (Dialog) this.f$2;
                if (expandable == null || (controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "cast", expandable)) == null) {
                    if (dialog.getWindow() != null) {
                        DialogKt.registerAnimationOnBackInvoked$default(dialog, dialog.getWindow().getDecorView());
                    }
                    dialog.show();
                } else {
                    castTile2.mDialogTransitionAnimator.show(dialog, controllerM, false);
                }
                break;
        }
    }
}
