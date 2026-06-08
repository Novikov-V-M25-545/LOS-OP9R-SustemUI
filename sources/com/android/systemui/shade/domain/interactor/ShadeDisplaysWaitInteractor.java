package com.android.systemui.shade.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.view.ChoreographerUtilsImpl;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.statusbar.notification.row.NotificationRebindingTracker;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDisplaysWaitInteractor {
    public final ConfigurationRepository configurationRepository;
    public final NotificationRebindingTracker notificationRebindingTracker;
    public final ShadeInteractor shadeInteractor;
    public final WindowRootView shadeRootView;
    public final TrackTracer t;

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNextDoFrameDone$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShadeDisplaysWaitInteractor.this.waitForNextDoFrameDone(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07711 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C07711(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShadeDisplaysWaitInteractor.this.waitForNotificationsRebinding(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForOnMovedToDisplayDispatchedToView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07721 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C07721(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShadeDisplaysWaitInteractor.this.waitForOnMovedToDisplayDispatchedToView(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForShadeExpanded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07731 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C07731(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShadeDisplaysWaitInteractor.this.waitForShadeExpanded(null, this);
        }
    }

    public ShadeDisplaysWaitInteractor(ShadeInteractor shadeInteractor, WindowRootView windowRootView, NotificationRebindingTracker notificationRebindingTracker, ConfigurationRepository configurationRepository) {
        ChoreographerUtilsImpl choreographerUtilsImpl = ChoreographerUtilsImpl.INSTANCE;
        this.shadeInteractor = shadeInteractor;
        this.shadeRootView = windowRootView;
        this.notificationRebindingTracker = notificationRebindingTracker;
        this.configurationRepository = configurationRepository;
        this.t = new TrackTracer("ShadeDisplaysWaitInteractor", 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e7, code lost:
    
        if (r0.waitUntilNextDoFrameDone(r10, r1) == r2) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitForNextDoFrameDone(int r11, java.lang.String r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForNextDoFrameDone(int, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitForNotificationsRebinding(java.lang.String r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.C07711
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$1 r0 = (com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.C07711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$1 r0 = new com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L4a
            if (r2 != r3) goto L42
            int r8 = r0.I$2
            long r1 = r0.J$0
            java.lang.Object r9 = r0.L$4
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r9 = r0.L$3
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r3 = r0.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r0.L$1
            com.android.app.tracing.coroutines.TrackTracer r3 = (com.android.app.tracing.coroutines.TrackTracer) r3
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3f
            goto L9f
        L3f:
            r10 = move-exception
            goto Laf
        L42:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4a:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            java.lang.String r9 = "#waiting for notifications rebinding to finish"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.android.app.tracing.coroutines.TrackTracer r10 = r8.t
            r10.getClass()
            java.lang.String r10 = r10.trackName
            java.util.concurrent.ThreadLocalRandom r2 = java.util.concurrent.ThreadLocalRandom.current()
            int r2 = r2.nextInt()
            r4 = 4096(0x1000, double:2.0237E-320)
            android.os.Trace.asyncTraceForTrackBegin(r4, r10, r9, r2)
            com.android.systemui.statusbar.notification.row.NotificationRebindingTracker r8 = r8.notificationRebindingTracker     // Catch: java.lang.Throwable -> Laa
            kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r8.rebindingInProgressCount     // Catch: java.lang.Throwable -> Laa
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1 r9 = new com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1     // Catch: java.lang.Throwable -> Laa
            r6 = 2
            r7 = 0
            r9.<init>(r6, r7)     // Catch: java.lang.Throwable -> Laa
            r0.L$0 = r7     // Catch: java.lang.Throwable -> Laa
            r0.L$1 = r7     // Catch: java.lang.Throwable -> Laa
            r0.L$2 = r7     // Catch: java.lang.Throwable -> Laa
            r0.L$3 = r10     // Catch: java.lang.Throwable -> Laa
            r0.L$4 = r7     // Catch: java.lang.Throwable -> Laa
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> Laa
            r0.J$0 = r4     // Catch: java.lang.Throwable -> Laa
            r0.I$1 = r6     // Catch: java.lang.Throwable -> Laa
            r0.I$2 = r2     // Catch: java.lang.Throwable -> Laa
            r0.I$3 = r6     // Catch: java.lang.Throwable -> Laa
            r0.label = r3     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r8, r9, r0)     // Catch: java.lang.Throwable -> Laa
            if (r8 != r1) goto L9b
            return r1
        L9b:
            r9 = r10
            r10 = r8
            r8 = r2
            r1 = r4
        L9f:
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Throwable -> L3f
            r10.intValue()     // Catch: java.lang.Throwable -> L3f
            android.os.Trace.asyncTraceForTrackEnd(r1, r9, r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Laa:
            r8 = move-exception
            r9 = r10
            r10 = r8
            r8 = r2
            r1 = r4
        Laf:
            android.os.Trace.asyncTraceForTrackEnd(r1, r9, r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForNotificationsRebinding(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0127, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.first(r0, r2) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9 A[Catch: all -> 0x00f4, TRY_LEAVE, TryCatch #0 {all -> 0x00f4, blocks: (B:28:0x00d3, B:30:0x00d9), top: B:49:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitForOnMovedToDisplayDispatchedToView(final int r13, java.lang.String r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForOnMovedToDisplayDispatchedToView(int, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitForShadeExpanded(java.lang.String r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.C07731
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForShadeExpanded$1 r0 = (com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.C07731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForShadeExpanded$1 r0 = new com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForShadeExpanded$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L4a
            if (r2 != r3) goto L42
            int r8 = r0.I$2
            long r1 = r0.J$0
            java.lang.Object r9 = r0.L$4
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r9 = r0.L$3
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r3 = r0.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r0.L$1
            com.android.app.tracing.coroutines.TrackTracer r3 = (com.android.app.tracing.coroutines.TrackTracer) r3
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3f
            goto La5
        L3f:
            r10 = move-exception
            goto Lb5
        L42:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4a:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            java.lang.String r9 = "#waiting for shade to be fully expanded"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.android.app.tracing.coroutines.TrackTracer r10 = r8.t
            r10.getClass()
            java.lang.String r10 = r10.trackName
            java.util.concurrent.ThreadLocalRandom r2 = java.util.concurrent.ThreadLocalRandom.current()
            int r2 = r2.nextInt()
            r4 = 4096(0x1000, double:2.0237E-320)
            android.os.Trace.asyncTraceForTrackBegin(r4, r10, r9, r2)
            com.android.systemui.shade.domain.interactor.ShadeInteractor r8 = r8.shadeInteractor     // Catch: java.lang.Throwable -> Lb0
            com.android.systemui.shade.domain.interactor.ShadeInteractorImpl r8 = (com.android.systemui.shade.domain.interactor.ShadeInteractorImpl) r8     // Catch: java.lang.Throwable -> Lb0
            com.android.systemui.shade.domain.interactor.BaseShadeInteractor r8 = r8.baseShadeInteractor     // Catch: java.lang.Throwable -> Lb0
            kotlinx.coroutines.flow.StateFlow r8 = r8.getAnyExpansion()     // Catch: java.lang.Throwable -> Lb0
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForShadeExpanded$2$1 r9 = new com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForShadeExpanded$2$1     // Catch: java.lang.Throwable -> Lb0
            r6 = 2
            r7 = 0
            r9.<init>(r6, r7)     // Catch: java.lang.Throwable -> Lb0
            r0.L$0 = r7     // Catch: java.lang.Throwable -> Lb0
            r0.L$1 = r7     // Catch: java.lang.Throwable -> Lb0
            r0.L$2 = r7     // Catch: java.lang.Throwable -> Lb0
            r0.L$3 = r10     // Catch: java.lang.Throwable -> Lb0
            r0.L$4 = r7     // Catch: java.lang.Throwable -> Lb0
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> Lb0
            r0.J$0 = r4     // Catch: java.lang.Throwable -> Lb0
            r0.I$1 = r6     // Catch: java.lang.Throwable -> Lb0
            r0.I$2 = r2     // Catch: java.lang.Throwable -> Lb0
            r0.I$3 = r6     // Catch: java.lang.Throwable -> Lb0
            r0.label = r3     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r8, r9, r0)     // Catch: java.lang.Throwable -> Lb0
            if (r8 != r1) goto La1
            return r1
        La1:
            r9 = r10
            r10 = r8
            r8 = r2
            r1 = r4
        La5:
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Throwable -> L3f
            r10.floatValue()     // Catch: java.lang.Throwable -> L3f
            android.os.Trace.asyncTraceForTrackEnd(r1, r9, r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Lb0:
            r8 = move-exception
            r9 = r10
            r10 = r8
            r8 = r2
            r1 = r4
        Lb5:
            android.os.Trace.asyncTraceForTrackEnd(r1, r9, r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForShadeExpanded(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
