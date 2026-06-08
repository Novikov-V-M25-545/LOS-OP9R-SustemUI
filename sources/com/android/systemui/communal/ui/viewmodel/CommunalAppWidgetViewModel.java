package com.android.systemui.communal.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import dagger.Lazy;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetViewModel extends ExclusiveActivatable {
    public Lazy appWidgetHostLazy;
    public CoroutineContext backgroundContext;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass37 listenerDelegateFactory;
    public GlanceableHubMultiUserHelper multiUserHelper;
    public BufferedChannel requests;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            CommunalAppWidgetViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleSetListener(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel r6, int r7, android.appwidget.AppWidgetHost.AppWidgetHostListener r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1 r0 = (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1 r0 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r6 = r0.L$5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$4
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$3
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$2
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            android.appwidget.AppWidgetHost$AppWidgetHostListener r6 = (android.appwidget.AppWidgetHost.AppWidgetHostListener) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> Lad
            goto L99
        L42:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L4a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "CommunalAppWidgetViewModel_"
            r9.<init>(r2)
            r9.append(r7)
            java.lang.String r2 = "#setListenerInner"
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            kotlin.coroutines.CoroutineContext r2 = r6.backgroundContext
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$2 r4 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$2
            r5 = 0
            r4.<init>(r6, r7, r8, r5)
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> Lad
            if (r6 == 0) goto L79
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> Lad
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6     // Catch: java.lang.Throwable -> Lad
            if (r6 == 0) goto L79
            r6.beginCoroutineTrace(r9)     // Catch: java.lang.Throwable -> Lad
        L79:
            r0.L$0 = r5     // Catch: java.lang.Throwable -> Lad
            r0.L$1 = r5     // Catch: java.lang.Throwable -> Lad
            r0.L$2 = r5     // Catch: java.lang.Throwable -> Lad
            r0.L$3 = r5     // Catch: java.lang.Throwable -> Lad
            r0.L$4 = r5     // Catch: java.lang.Throwable -> Lad
            r0.L$5 = r5     // Catch: java.lang.Throwable -> Lad
            r0.I$0 = r7     // Catch: java.lang.Throwable -> Lad
            r6 = 0
            r0.I$1 = r6     // Catch: java.lang.Throwable -> Lad
            r0.I$2 = r6     // Catch: java.lang.Throwable -> Lad
            r0.I$3 = r6     // Catch: java.lang.Throwable -> Lad
            r0.I$4 = r6     // Catch: java.lang.Throwable -> Lad
            r0.label = r3     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)     // Catch: java.lang.Throwable -> Lad
            if (r6 != r1) goto L99
            return r1
        L99:
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r6 == 0) goto Laa
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r6 = r6.get()
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6
            if (r6 == 0) goto Laa
            r6.endCoroutineTrace()
        Laa:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        Lad:
            r6 = move-exception
            boolean r7 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r7 == 0) goto Lbf
            com.android.app.tracing.coroutines.TraceDataThreadLocal r7 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r7 = r7.get()
            com.android.app.tracing.coroutines.TraceStorage r7 = (com.android.app.tracing.coroutines.TraceStorage) r7
            if (r7 == 0) goto Lbf
            r7.endCoroutineTrace()
        Lbf:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleSetListener(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel, int, android.appwidget.AppWidgetHost$AppWidgetHostListener, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleUpdateSize(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel r5, android.util.SizeF r6, android.appwidget.AppWidgetHostView r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1 r0 = (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1 r0 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L4e
            if (r2 != r3) goto L46
            java.lang.Object r5 = r0.L$6
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$5
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$4
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$3
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            android.appwidget.AppWidgetHostView r5 = (android.appwidget.AppWidgetHostView) r5
            java.lang.Object r5 = r0.L$0
            android.util.SizeF r5 = (android.util.SizeF) r5
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> La0
            goto L8c
        L46:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L4e:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = "CommunalAppWidgetViewModel#updateSizeInner"
            kotlin.coroutines.CoroutineContext r5 = r5.backgroundContext
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$2 r2 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$2
            r4 = 0
            r2.<init>(r7, r6, r4)
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> La0
            if (r6 == 0) goto L6c
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> La0
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> La0
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6     // Catch: java.lang.Throwable -> La0
            if (r6 == 0) goto L6c
            r6.beginCoroutineTrace(r8)     // Catch: java.lang.Throwable -> La0
        L6c:
            r0.L$0 = r4     // Catch: java.lang.Throwable -> La0
            r0.L$1 = r4     // Catch: java.lang.Throwable -> La0
            r0.L$2 = r4     // Catch: java.lang.Throwable -> La0
            r0.L$3 = r4     // Catch: java.lang.Throwable -> La0
            r0.L$4 = r4     // Catch: java.lang.Throwable -> La0
            r0.L$5 = r4     // Catch: java.lang.Throwable -> La0
            r0.L$6 = r4     // Catch: java.lang.Throwable -> La0
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> La0
            r0.I$1 = r6     // Catch: java.lang.Throwable -> La0
            r0.I$2 = r6     // Catch: java.lang.Throwable -> La0
            r0.I$3 = r6     // Catch: java.lang.Throwable -> La0
            r0.label = r3     // Catch: java.lang.Throwable -> La0
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r5, r2, r0)     // Catch: java.lang.Throwable -> La0
            if (r5 != r1) goto L8c
            return r1
        L8c:
            boolean r5 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r5 == 0) goto L9d
            com.android.app.tracing.coroutines.TraceDataThreadLocal r5 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r5 = r5.get()
            com.android.app.tracing.coroutines.TraceStorage r5 = (com.android.app.tracing.coroutines.TraceStorage) r5
            if (r5 == 0) goto L9d
            r5.endCoroutineTrace()
        L9d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        La0:
            r5 = move-exception
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r6 == 0) goto Lb2
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r6 = r6.get()
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6
            if (r6 == 0) goto Lb2
            r6.endCoroutineTrace()
        Lb2:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleUpdateSize(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel, android.util.SizeF, android.appwidget.AppWidgetHostView, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$1 r0 = (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$1 r0 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r7 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r7
            r0.<init>(r7)
        L1a:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 == r3) goto L31
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.KotlinNothingValueException r6 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L58
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1 r7 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1
            java.lang.String r2 = "CommunalAppWidgetViewModel#onActivated"
            r7.<init>(r5, r2, r6)
            r0.L$0 = r5
            r6 = 0
            r0.I$0 = r6
            r0.I$1 = r6
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r7)
            if (r6 != r1) goto L58
            return r1
        L58:
            r0.L$0 = r5
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
