package com.android.systemui.qs.tiles;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import com.android.internal.app.MediaRouteDialogPresenter;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.CastTile;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CastTile f$0;
    public /* synthetic */ Expandable f$1;

    public /* synthetic */ CastTile$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 2;
        int i2 = 1;
        switch (this.$r8$classId) {
            case 0:
                CastTile castTile = this.f$0;
                Expandable expandable = this.f$1;
                if (!((KeyguardStateControllerImpl) castTile.mKeyguard).mShowing) {
                    Handler handler = castTile.mUiHandler;
                    CastTile$$ExternalSyntheticLambda3 castTile$$ExternalSyntheticLambda3 = new CastTile$$ExternalSyntheticLambda3(i);
                    castTile$$ExternalSyntheticLambda3.f$0 = castTile;
                    castTile$$ExternalSyntheticLambda3.f$1 = expandable;
                    VarHandle.storeStoreFence();
                    handler.post(castTile$$ExternalSyntheticLambda3);
                } else {
                    ActivityStarter activityStarter = castTile.mActivityStarter;
                    CastTile$$ExternalSyntheticLambda3 castTile$$ExternalSyntheticLambda32 = new CastTile$$ExternalSyntheticLambda3(i2);
                    castTile$$ExternalSyntheticLambda32.f$0 = castTile;
                    castTile$$ExternalSyntheticLambda32.f$1 = expandable;
                    VarHandle.storeStoreFence();
                    activityStarter.postQSRunnableDismissingKeyguard(castTile$$ExternalSyntheticLambda32);
                }
                break;
            case 1:
                CastTile castTile2 = this.f$0;
                Expandable expandable2 = this.f$1;
                Handler handler2 = castTile2.mUiHandler;
                CastTile$$ExternalSyntheticLambda3 castTile$$ExternalSyntheticLambda33 = new CastTile$$ExternalSyntheticLambda3(i);
                castTile$$ExternalSyntheticLambda33.f$0 = castTile2;
                castTile$$ExternalSyntheticLambda33.f$1 = expandable2;
                VarHandle.storeStoreFence();
                handler2.post(castTile$$ExternalSyntheticLambda33);
                break;
            default:
                CastTile castTile3 = this.f$0;
                Expandable expandable3 = this.f$1;
                CastTile.DialogHolder dialogHolder = new CastTile.DialogHolder();
                Context context = castTile3.mShadeDialogContextInteractor.getContext();
                CastTile$$ExternalSyntheticLambda6 castTile$$ExternalSyntheticLambda6 = new CastTile$$ExternalSyntheticLambda6();
                castTile$$ExternalSyntheticLambda6.f$0 = castTile3;
                castTile$$ExternalSyntheticLambda6.f$1 = dialogHolder;
                VarHandle.storeStoreFence();
                Dialog dialogCreateDialog = MediaRouteDialogPresenter.createDialog(context, 4, castTile$$ExternalSyntheticLambda6, R.style.Theme_SystemUI_Dialog_Cast, false);
                dialogHolder.mDialog = dialogCreateDialog;
                SystemUIDialog.setShowForAllUsers(dialogCreateDialog);
                SystemUIDialog.registerDismissListener(dialogCreateDialog, null);
                SystemUIDialog.setWindowOnTop(dialogCreateDialog, ((KeyguardStateControllerImpl) castTile3.mKeyguard).mShowing);
                SystemUIDialog.setDialogSize(dialogCreateDialog);
                Handler handler3 = castTile3.mUiHandler;
                CastTile$$ExternalSyntheticLambda1 castTile$$ExternalSyntheticLambda1 = new CastTile$$ExternalSyntheticLambda1(i2);
                castTile$$ExternalSyntheticLambda1.f$0 = castTile3;
                castTile$$ExternalSyntheticLambda1.f$1 = expandable3;
                castTile$$ExternalSyntheticLambda1.f$2 = dialogCreateDialog;
                VarHandle.storeStoreFence();
                handler3.post(castTile$$ExternalSyntheticLambda1);
                break;
        }
    }
}
