package com.android.systemui.communal.widgets;

import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 implements WidgetConfigurator {
    public /* synthetic */ IGlanceableHubWidgetManagerService.IConfigureWidgetCallback $callback;
    public /* synthetic */ GlanceableHubWidgetManagerService this$0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.communal.widgets.WidgetConfigurator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object configureWidget(int r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1 r0 = (com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1 r0 = new com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r8 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r8
            r0.<init>(r6, r8)
        L1a:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$1
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1 r7 = (com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1) r7
            java.lang.Object r7 = r0.L$0
            kotlinx.coroutines.CompletableDeferred r7 = (kotlinx.coroutines.CompletableDeferred) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: android.os.RemoteException -> L32
            goto L5c
        L32:
            r7 = move-exception
            goto L63
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CompletableDeferredImpl r8 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default()     // Catch: android.os.RemoteException -> L32
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1 r2 = new com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1     // Catch: android.os.RemoteException -> L32
            r2.<init>(r8)     // Catch: android.os.RemoteException -> L32
            com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService$IConfigureWidgetCallback r5 = r6.$callback     // Catch: android.os.RemoteException -> L32
            r5.onConfigureWidget(r7, r2)     // Catch: android.os.RemoteException -> L32
            r0.L$0 = r4     // Catch: android.os.RemoteException -> L32
            r0.L$1 = r4     // Catch: android.os.RemoteException -> L32
            r0.I$0 = r7     // Catch: android.os.RemoteException -> L32
            r0.label = r3     // Catch: android.os.RemoteException -> L32
            java.lang.Object r8 = r8.awaitInternal(r0)     // Catch: android.os.RemoteException -> L32
            if (r8 != r1) goto L5c
            return r1
        L5c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: android.os.RemoteException -> L32
            boolean r6 = r8.booleanValue()     // Catch: android.os.RemoteException -> L32
            goto L8a
        L63:
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService r6 = r6.this$0
            com.android.systemui.log.core.Logger r6 = r6.logger
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 r8 = new com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0
            r0 = 1
            r8.<init>(r0)
            com.android.systemui.log.core.LogLevel r0 = com.android.systemui.log.core.LogLevel.ERROR
            com.android.systemui.log.core.MessageBuffer r1 = r6.getBuffer()
            java.lang.String r2 = r6.getTag()
            com.android.systemui.log.core.LogMessage r8 = r1.obtain(r2, r0, r8, r4)
            java.lang.String r7 = r7.getLocalizedMessage()
            r8.setStr1(r7)
            com.android.systemui.log.core.MessageBuffer r6 = r6.getBuffer()
            r6.commit(r8)
            r6 = 0
        L8a:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1.configureWidget(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
