package com.android.systemui.qs.tiles;

import android.view.View;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.tiles.CastTile;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public /* synthetic */ CastTile f$0;
    public /* synthetic */ CastTile.DialogHolder f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CastTile castTile = this.f$0;
        CastTile.DialogHolder dialogHolder = this.f$1;
        DialogTransitionAnimator dialogTransitionAnimator = castTile.mDialogTransitionAnimator;
        dialogTransitionAnimator.getClass();
        DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator, view);
        if (anonymousClass1CreateActivityTransitionController$default == null) {
            dialogHolder.mDialog.dismiss();
        }
        castTile.mActivityStarter.postStartActivityDismissingKeyguard(castTile.getLongClickIntent(), 0, anonymousClass1CreateActivityTransitionController$default);
    }
}
