package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceUnlockedInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DeviceUnlockedInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$1
                com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1$2$1 r4 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6f
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                com.android.systemui.deviceentry.shared.model.DeviceEntryRestrictionReason r5 = (com.android.systemui.deviceentry.shared.model.DeviceEntryRestrictionReason) r5
                if (r5 != 0) goto L42
                r5 = -1
                goto L4a
            L42:
                int[] r6 = com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r6[r5]
            L4a:
                r6 = 0
                switch(r5) {
                    case -1: goto L56;
                    case 0: goto L4e;
                    case 1: goto L54;
                    case 2: goto L54;
                    case 3: goto L56;
                    case 4: goto L56;
                    case 5: goto L56;
                    case 6: goto L56;
                    case 7: goto L56;
                    case 8: goto L56;
                    case 9: goto L56;
                    case 10: goto L56;
                    case 11: goto L56;
                    case 12: goto L56;
                    case 13: goto L56;
                    case 14: goto L56;
                    default: goto L4e;
                }
            L4e:
                kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                r4.<init>()
                throw r4
            L54:
                r5 = r3
                goto L57
            L56:
                r5 = r6
            L57:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r2 = 0
                r0.L$0 = r2
                r0.L$1 = r2
                r0.L$2 = r2
                r0.L$3 = r2
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L6f
                return r1
            L6f:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DeviceUnlockedInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ChannelFlowTransformLatest channelFlowTransformLatest = (ChannelFlowTransformLatest) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = channelFlowTransformLatest.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = (DeviceUnlockedInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                DeviceEntryBypassInteractor deviceEntryBypassInteractor = (DeviceEntryBypassInteractor) this.this$0;
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$3$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$3$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$3$2();
                deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$3$2.$deviceEntryBypassInteractor$inlined = deviceEntryBypassInteractor;
                VarHandle.storeStoreFence();
                Object objCollect2 = deviceUnlockedInteractor$special$$inlined$filter$1.collect(deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$3$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor deviceUnlockedInteractor = (DeviceUnlockedInteractor) this.this$0;
                DeviceUnlockedInteractor$handleLockEvents$2$invokeSuspend$$inlined$map$2$2 deviceUnlockedInteractor$handleLockEvents$2$invokeSuspend$$inlined$map$2$2 = new DeviceUnlockedInteractor$handleLockEvents$2$invokeSuspend$$inlined$map$2$2();
                deviceUnlockedInteractor$handleLockEvents$2$invokeSuspend$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                deviceUnlockedInteractor$handleLockEvents$2$invokeSuspend$$inlined$map$2$2.this$0 = deviceUnlockedInteractor;
                VarHandle.storeStoreFence();
                Object objCollect3 = distinctFlowImpl.collect(deviceUnlockedInteractor$handleLockEvents$2$invokeSuspend$$inlined$map$2$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
