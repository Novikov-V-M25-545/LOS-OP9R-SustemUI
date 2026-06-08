package com.android.systemui.statusbar.notification.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveNotificationsInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlowImpl $this_unsafeTransform$inlined;
    public /* synthetic */ ActiveNotificationsInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ActiveNotificationsInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1 r7 = (com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto Laf
            L30:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore r8 = (com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore) r8
                java.util.List r9 = r8.renderList
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r9 = r9.iterator()
            L4a:
                boolean r4 = r9.hasNext()
                r5 = 0
                if (r4 == 0) goto L9b
                java.lang.Object r4 = r9.next()
                com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore$Key r4 = (com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore.Key) r4
                com.android.systemui.statusbar.notification.shared.ActivePipelineEntryModel r6 = r8.get(r4)
                if (r6 == 0) goto L7e
                boolean r4 = r6 instanceof com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel
                if (r4 == 0) goto L66
                com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel r6 = (com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel) r6
                com.android.systemui.statusbar.notification.shared.ActiveNotificationModel r5 = r6.summary
                goto L72
            L66:
                boolean r4 = r6 instanceof com.android.systemui.statusbar.notification.shared.ActiveNotificationModel
                if (r4 == 0) goto L6e
                r5 = r6
                com.android.systemui.statusbar.notification.shared.ActiveNotificationModel r5 = (com.android.systemui.statusbar.notification.shared.ActiveNotificationModel) r5
                goto L72
            L6e:
                boolean r4 = r6 instanceof com.android.systemui.statusbar.notification.shared.ActiveBundleModel
                if (r4 == 0) goto L78
            L72:
                if (r5 == 0) goto L4a
                r2.add(r5)
                goto L4a
            L78:
                kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
                r7.<init>()
                throw r7
            L7e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                java.lang.String r9 = "Could not find entry with key="
                r8.<init>(r9)
                r8.append(r4)
                java.lang.String r9 = " in active notif store."
                r8.append(r9)
                java.lang.String r8 = r8.toString()
                java.lang.String r8 = r8.toString()
                r7.<init>(r8)
                throw r7
            L9b:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r8 = 0
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r7 = r7.emit(r2, r0)
                if (r7 != r1) goto Laf
                return r1
            Laf:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlowImpl stateFlowImpl = this.$this_unsafeTransform$inlined;
        ActiveNotificationsInteractor activeNotificationsInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = activeNotificationsInteractor;
        VarHandle.storeStoreFence();
        stateFlowImpl.collect(anonymousClass2, continuation);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
