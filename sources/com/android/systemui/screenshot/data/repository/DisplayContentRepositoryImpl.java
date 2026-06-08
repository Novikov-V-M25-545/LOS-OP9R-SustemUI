package com.android.systemui.screenshot.data.repository;

import android.app.IActivityTaskManager;
import com.android.systemui.screenshot.proxy.ScreenshotProxyClient;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayContentRepositoryImpl {
    public final IActivityTaskManager atmService;
    public final CoroutineDispatcher background;
    public final ScreenshotProxyClient screenshotProxy;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$getDisplayContent$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplayContentRepositoryImpl.this.new AnonymousClass2(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            List allRootTaskInfosOnDisplay = DisplayContentRepositoryImpl.this.atmService.getAllRootTaskInfosOnDisplay(this.$displayId);
            DisplayContentRepositoryImpl displayContentRepositoryImpl = DisplayContentRepositoryImpl.this;
            int i2 = this.$displayId;
            allRootTaskInfosOnDisplay.getClass();
            this.L$0 = null;
            this.label = 1;
            Object objAccess$toDisplayTasksModel = DisplayContentRepositoryImpl.access$toDisplayTasksModel(displayContentRepositoryImpl, i2, allRootTaskInfosOnDisplay, this);
            return objAccess$toDisplayTasksModel == coroutineSingletons ? coroutineSingletons : objAccess$toDisplayTasksModel;
        }
    }

    public DisplayContentRepositoryImpl(IActivityTaskManager iActivityTaskManager, ScreenshotProxyClient screenshotProxyClient, CoroutineDispatcher coroutineDispatcher) {
        this.atmService = iActivityTaskManager;
        this.screenshotProxy = screenshotProxyClient;
        this.background = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$toDisplayTasksModel(com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl r4, int r5, java.util.List r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1 r0 = (com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1 r0 = new com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            int r5 = r0.I$1
            java.lang.Object r4 = r0.L$0
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6e
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.screenshot.proxy.ScreenshotProxyClient r4 = r4.screenshotProxy
            r0.L$0 = r6
            r0.I$0 = r5
            r0.I$1 = r5
            r0.label = r3
            r4.getClass()
            kotlin.coroutines.SafeContinuation r7 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r7.<init>(r0)
            com.android.internal.infra.ServiceConnector r4 = r4.proxyConnector
            com.android.systemui.screenshot.proxy.ScreenshotProxyClient$isNotificationShadeExpanded$2$1 r0 = com.android.systemui.screenshot.proxy.ScreenshotProxyClient$isNotificationShadeExpanded$2$1.INSTANCE
            com.android.internal.infra.AndroidFuture r4 = r4.postForResult(r0)
            com.android.systemui.screenshot.proxy.ScreenshotProxyClient$getFocusedDisplay$2$2 r0 = new com.android.systemui.screenshot.proxy.ScreenshotProxyClient$getFocusedDisplay$2$2
            r0.<init>(r3)
            r0.$k = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.whenComplete(r0)
            java.lang.Object r7 = r7.getOrThrow()
            if (r7 != r1) goto L6e
            return r1
        L6e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r4 = r7.booleanValue()
            com.android.systemui.screenshot.data.model.SystemUiState r7 = new com.android.systemui.screenshot.data.model.SystemUiState
            r7.<init>()
            r7.shadeExpanded = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.screenshot.data.model.DisplayContentModel r4 = new com.android.systemui.screenshot.data.model.DisplayContentModel
            r4.<init>()
            r4.displayId = r5
            r4.systemUiState = r7
            r4.rootTasks = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl.access$toDisplayTasksModel(com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl, int, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object getDisplayContent(int i, Continuation continuation) {
        return BuildersKt.withContext(this.background, new AnonymousClass2(i, null), continuation);
    }
}
