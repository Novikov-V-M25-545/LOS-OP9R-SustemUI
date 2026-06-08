package com.android.systemui.statusbar.notification.shelf.ui.viewbinder;

import android.os.Trace;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerShelfViewBinder;
import com.android.systemui.statusbar.notification.row.ui.viewbinder.ActivatableNotificationViewBinder;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShelfViewBinder {
    public static final NotificationShelfViewBinder INSTANCE = new NotificationShelfViewBinder();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ FalsingManager $falsingManager;
        final /* synthetic */ NotificationIconContainerShelfViewBinder $nicBinder;
        final /* synthetic */ NotificationShelf $shelf;
        final /* synthetic */ NotificationShelfViewModel $viewModel;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FalsingManager falsingManager, NotificationShelf notificationShelf, NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder, NotificationShelfViewModel notificationShelfViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = notificationShelfViewModel;
            this.$shelf = notificationShelf;
            this.$falsingManager = falsingManager;
            this.$nicBinder = notificationIconContainerShelfViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            NotificationShelfViewModel notificationShelfViewModel = this.$viewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$falsingManager, this.$shelf, this.$nicBinder, notificationShelfViewModel, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            ActivatableNotificationViewBinder.bind(this.$viewModel, this.$shelf, this.$falsingManager);
            NotificationShelf notificationShelf = this.$shelf;
            NotificationShelfViewModel notificationShelfViewModel = this.$viewModel;
            NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder = this.$nicBinder;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "NotifShelf#bindShelfIcons");
            }
            try {
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$1$1(notificationIconContainerShelfViewBinder, notificationShelf, null), 7);
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$2(notificationShelfViewModel, notificationShelf, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$3(notificationShelfViewModel, notificationShelf, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$5(notificationShelfViewModel, notificationShelf, null), 7);
                this.L$0 = null;
                this.L$1 = notificationShelf;
                this.L$2 = null;
                this.I$0 = 0;
                this.label = 1;
                NotificationShelfViewBinder.access$registerViewListenersWhileAttached(NotificationShelfViewBinder.INSTANCE, notificationShelf, notificationShelfViewModel, this);
                return coroutineSingletons;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void access$registerViewListenersWhileAttached(com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder r4, com.android.systemui.statusbar.NotificationShelf r5, com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1 r0 = (com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1 r0 = new com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r7 = r0.label
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L42
            if (r7 == r2) goto L2f
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            java.lang.Object r5 = r0.L$1
            com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel r5 = (com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.statusbar.NotificationShelf r5 = (com.android.systemui.statusbar.NotificationShelf) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> L40
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L40
            r4.<init>()     // Catch: java.lang.Throwable -> L40
            throw r4     // Catch: java.lang.Throwable -> L40
        L40:
            r4 = move-exception
            goto L5c
        L42:
            kotlin.ResultKt.throwOnFailure(r4)
            com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$2 r4 = new com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$2     // Catch: java.lang.Throwable -> L40
            r4.<init>()     // Catch: java.lang.Throwable -> L40
            r4.$viewModel = r6     // Catch: java.lang.Throwable -> L40
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L40
            r5.setOnClickListener(r4)     // Catch: java.lang.Throwable -> L40
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L40
            r0.L$1 = r1     // Catch: java.lang.Throwable -> L40
            r0.label = r2     // Catch: java.lang.Throwable -> L40
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L40
            return
        L5c:
            r5.setOnClickListener(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder.access$registerViewListenersWhileAttached(com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder, com.android.systemui.statusbar.NotificationShelf, com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }

    public static Object bind(FalsingManager falsingManager, NotificationShelf notificationShelf, NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder, NotificationShelfViewModel notificationShelfViewModel, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(falsingManager, notificationShelf, notificationIconContainerShelfViewBinder, notificationShelfViewModel, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
