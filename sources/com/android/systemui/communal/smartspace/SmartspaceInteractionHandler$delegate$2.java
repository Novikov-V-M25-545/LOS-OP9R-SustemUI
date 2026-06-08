package com.android.systemui.communal.smartspace;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import com.android.systemui.communal.util.InteractionHandlerDelegate;
import com.android.systemui.communal.widgets.CommunalTransitionAnimatorController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SmartspaceInteractionHandler$delegate$2 implements InteractionHandlerDelegate.IntentStarter {
    public /* synthetic */ SmartspaceInteractionHandler this$0;

    @Override // com.android.systemui.communal.util.InteractionHandlerDelegate.IntentStarter
    public final void startActivity(PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, CommunalTransitionAnimatorController communalTransitionAnimatorController) {
        this.this$0.activityStarter.startPendingIntentWithoutDismissing(pendingIntent, false, null, communalTransitionAnimatorController, intent, activityOptions.toBundle());
    }
}
