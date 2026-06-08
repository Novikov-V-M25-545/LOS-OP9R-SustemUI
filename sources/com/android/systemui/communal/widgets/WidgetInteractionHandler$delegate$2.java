package com.android.systemui.communal.widgets;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.util.InteractionHandlerDelegate;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetInteractionHandler$delegate$2 implements InteractionHandlerDelegate.IntentStarter {
    public Job job;
    public /* synthetic */ WidgetInteractionHandler this$0;

    @Override // com.android.systemui.communal.util.InteractionHandlerDelegate.IntentStarter
    public final void startActivity(PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, CommunalTransitionAnimatorController communalTransitionAnimatorController) {
        Job job = this.job;
        if (job != null) {
            job.cancel(null);
        }
        this.job = null;
        WidgetInteractionHandler widgetInteractionHandler = this.this$0;
        ActivityStarter activityStarter = widgetInteractionHandler.activityStarter;
        WidgetInteractionHandler$startActivityIntent$1 widgetInteractionHandler$startActivityIntent$1 = new WidgetInteractionHandler$startActivityIntent$1();
        widgetInteractionHandler$startActivityIntent$1.this$0 = widgetInteractionHandler;
        VarHandle.storeStoreFence();
        activityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, false, widgetInteractionHandler$startActivityIntent$1, communalTransitionAnimatorController, intent, activityOptions.toBundle(), null);
    }

    @Override // com.android.systemui.communal.util.InteractionHandlerDelegate.IntentStarter
    public final boolean startPendingIntent(View view, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions) {
        Job job = this.job;
        if (job != null) {
            job.cancel(null);
        }
        this.job = null;
        WidgetInteractionHandler widgetInteractionHandler = this.this$0;
        this.job = CoroutineTracingKt.launchTraced$default(widgetInteractionHandler.applicationScope, "WidgetInteractionHandler#monitorForActivityStart", null, null, new WidgetInteractionHandler$delegate$2$startPendingIntent$1(widgetInteractionHandler, null), 6);
        return super.startPendingIntent(view, pendingIntent, intent, activityOptions);
    }
}
