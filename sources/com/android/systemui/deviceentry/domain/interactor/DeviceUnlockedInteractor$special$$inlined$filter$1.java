package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceUnlockedInteractor$special$$inlined$filter$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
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
                boolean r0 = r6 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1$2$1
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
                com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1$2$1 r4 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5a
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                r6 = r5
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L5a
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L5a
                return r1
            L5a:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DeviceUnlockedInteractor$special$$inlined$filter$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ReadonlySharedFlow readonlySharedFlow = (ReadonlySharedFlow) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = readonlySharedFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                ChannelFlowTransformLatest channelFlowTransformLatest = (ChannelFlowTransformLatest) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$deviceEntryRestrictionReason$lambda$2$$inlined$map$1$2 deviceUnlockedInteractor$deviceEntryRestrictionReason$lambda$2$$inlined$map$1$2 = new DeviceUnlockedInteractor$deviceEntryRestrictionReason$lambda$2$$inlined$map$1$2();
                deviceUnlockedInteractor$deviceEntryRestrictionReason$lambda$2$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = channelFlowTransformLatest.collect(deviceUnlockedInteractor$deviceEntryRestrictionReason$lambda$2$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$filter$2$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$filter$2$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$filter$2$2();
                deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$filter$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = stateFlow.collect(deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$filter$2$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 = (DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$1$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$1$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$1$2();
                deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1.collect(deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$1$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            case 4:
                DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$1 = (DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$2$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$2$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$2$2();
                deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = deviceEntryFingerprintAuthInteractor$special$$inlined$map$1.collect(deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$2$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
            case 5:
                DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$12 = (DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$4$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$4$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$4$2();
                deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$12.collect(deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$4$2, continuation);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : unit;
            case 6:
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = (DeviceUnlockedInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$5$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$5$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$5$2();
                deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = deviceUnlockedInteractor$special$$inlined$filter$1.collect(deviceUnlockedInteractor$deviceUnlockSource$lambda$13$$inlined$map$5$2, continuation);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : unit;
            case 7:
                DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 = (DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1$2 deviceUnlockedInteractor$handleLockEvents$$inlined$map$1$2 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1$2();
                deviceUnlockedInteractor$handleLockEvents$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect8 = deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1.collect(deviceUnlockedInteractor$handleLockEvents$$inlined$map$1$2, continuation);
                return objCollect8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect8 : unit;
            default:
                ChannelAsFlow channelAsFlow = (ChannelAsFlow) this.$this_unsafeTransform$inlined;
                DeviceUnlockedInteractor$handleLockEvents$$inlined$map$2$2 deviceUnlockedInteractor$handleLockEvents$$inlined$map$2$2 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$map$2$2();
                deviceUnlockedInteractor$handleLockEvents$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect9 = channelAsFlow.collect(deviceUnlockedInteractor$handleLockEvents$$inlined$map$2$2, continuation);
                return objCollect9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect9 : unit;
        }
    }
}
