package com.android.systemui.qs.pipeline.domain.autoaddable;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.qs.pipeline.data.restoreprocessors.WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1 $this_unsafeTransform$inlined;
    public /* synthetic */ int $userId$inlined;
    public /* synthetic */ WorkTileAutoAddable this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ int $userId$inlined;
        public /* synthetic */ WorkTileAutoAddable this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable r0 = r8.this$0
                boolean r1 = r10 instanceof com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r10
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1 r1 = (com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1 r1 = new com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1
                r1.<init>(r10)
            L1a:
                java.lang.Object r10 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3e
                if (r3 != r4) goto L36
                java.lang.Object r8 = r1.L$4
                com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$RemoveTracking r8 = (com.android.systemui.qs.pipeline.domain.model.AutoAddSignal.RemoveTracking) r8
                java.lang.Object r8 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r1.L$1
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1 r8 = (com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lb1
            L36:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3e:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                kotlin.Unit r9 = (kotlin.Unit) r9
                com.android.systemui.settings.UserTracker r9 = r0.userTracker
                com.android.systemui.settings.UserTrackerImpl r9 = (com.android.systemui.settings.UserTrackerImpl) r9
                java.util.List r9 = r9.getUserProfiles()
                r3 = 0
                if (r9 == 0) goto L57
                boolean r5 = r9.isEmpty()
                if (r5 == 0) goto L57
                goto L98
            L57:
                java.util.Iterator r5 = r9.iterator()
            L5b:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L98
                java.lang.Object r6 = r5.next()
                android.content.pm.UserInfo r6 = (android.content.pm.UserInfo) r6
                int r6 = r6.id
                int r7 = r8.$userId$inlined
                if (r6 != r7) goto L5b
                boolean r8 = r9.isEmpty()
                if (r8 == 0) goto L74
                goto L8b
            L74:
                java.util.Iterator r8 = r9.iterator()
            L78:
                boolean r9 = r8.hasNext()
                if (r9 == 0) goto L8b
                java.lang.Object r9 = r8.next()
                android.content.pm.UserInfo r9 = (android.content.pm.UserInfo) r9
                boolean r9 = r9.isManagedProfile()
                if (r9 == 0) goto L78
                goto L98
            L8b:
                com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$RemoveTracking r8 = new com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$RemoveTracking
                com.android.systemui.qs.pipeline.shared.TileSpec r9 = r0.spec
                r8.<init>()
                r8.spec = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L99
            L98:
                r8 = r3
            L99:
                if (r8 == 0) goto Lb1
                r1.L$0 = r3
                r1.L$1 = r3
                r1.L$2 = r3
                r1.L$3 = r3
                r1.L$4 = r3
                r9 = 0
                r1.I$0 = r9
                r1.label = r4
                java.lang.Object r8 = r10.emit(r8, r1)
                if (r8 != r2) goto Lb1
                return r2
            Lb1:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1 workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1 = this.$this_unsafeTransform$inlined;
        WorkTileAutoAddable workTileAutoAddable = this.this$0;
        int i = this.$userId$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = workTileAutoAddable;
        anonymousClass2.$userId$inlined = i;
        VarHandle.storeStoreFence();
        Object objCollect = workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
