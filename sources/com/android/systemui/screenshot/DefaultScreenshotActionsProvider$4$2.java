package com.android.systemui.screenshot;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DefaultScreenshotActionsProvider$4$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultScreenshotActionsProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultScreenshotActionsProvider$4$2(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultScreenshotActionsProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultScreenshotActionsProvider$4$2 defaultScreenshotActionsProvider$4$2 = new DefaultScreenshotActionsProvider$4$2(this.this$0, continuation);
        defaultScreenshotActionsProvider$4$2.L$0 = obj;
        return defaultScreenshotActionsProvider$4$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DefaultScreenshotActionsProvider$4$2 defaultScreenshotActionsProvider$4$2 = (DefaultScreenshotActionsProvider$4$2) create((ScreenshotSavedResult) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        defaultScreenshotActionsProvider$4$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenshotSavedResult screenshotSavedResult = (ScreenshotSavedResult) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DefaultScreenshotActionsProvider defaultScreenshotActionsProvider = this.this$0;
        ActionExecutor actionExecutor = defaultScreenshotActionsProvider.actionExecutor;
        ActionIntentCreator actionIntentCreator = defaultScreenshotActionsProvider.actionIntentCreator;
        Uri uri = screenshotSavedResult.uri;
        actionIntentCreator.getClass();
        Intent intent = new Intent(actionIntentCreator.context, (Class<?>) DeleteScreenshotReceiver.class);
        intent.setData(uri);
        PendingIntent broadcast = PendingIntent.getBroadcast(actionIntentCreator.context, uri.hashCode(), intent, 1140850688);
        actionExecutor.getClass();
        try {
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            broadcast.send(broadcastOptionsMakeBasic.toBundle());
            actionExecutor.viewProxy.requestDismissal(null, null);
        } catch (PendingIntent.CanceledException e) {
            Log.e("ActionExecutor", "Intent cancelled", e);
        }
        return Unit.INSTANCE;
    }
}
