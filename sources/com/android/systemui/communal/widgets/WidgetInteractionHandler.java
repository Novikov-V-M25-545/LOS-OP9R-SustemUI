package com.android.systemui.communal.widgets;

import android.app.PendingIntent;
import android.view.View;
import android.widget.RemoteViews;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor;
import com.android.systemui.communal.util.InteractionHandlerDelegate;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetInteractionHandler implements RemoteViews.InteractionHandler {
    public final ActivityStarter activityStarter;
    public final CoroutineScope applicationScope;
    public final InteractionHandlerDelegate delegate;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final CoroutineContext uiBackgroundContext;
    public final WidgetTrampolineInteractor widgetTrampolineInteractor;

    public WidgetInteractionHandler(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ActivityStarter activityStarter, KeyguardUpdateMonitor keyguardUpdateMonitor, CommunalSceneInteractor communalSceneInteractor, WidgetTrampolineInteractor widgetTrampolineInteractor, LogBuffer logBuffer) {
        this.applicationScope = coroutineScope;
        this.uiBackgroundContext = coroutineContext;
        this.activityStarter = activityStarter;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.widgetTrampolineInteractor = widgetTrampolineInteractor;
        WidgetInteractionHandler$$ExternalSyntheticLambda0 widgetInteractionHandler$$ExternalSyntheticLambda0 = new WidgetInteractionHandler$$ExternalSyntheticLambda0();
        WidgetInteractionHandler$delegate$2 widgetInteractionHandler$delegate$2 = new WidgetInteractionHandler$delegate$2();
        widgetInteractionHandler$delegate$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new InteractionHandlerDelegate(communalSceneInteractor, widgetInteractionHandler$$ExternalSyntheticLambda0, widgetInteractionHandler$delegate$2, new Logger(logBuffer, "WidgetInteractionHandler"));
    }

    public final boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse) {
        return this.delegate.onInteraction(view, pendingIntent, remoteResponse);
    }
}
