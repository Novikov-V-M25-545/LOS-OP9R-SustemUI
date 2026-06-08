package com.android.systemui.inputdevice.tutorial.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialSchedulerRepository$loadData$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ TutorialSchedulerRepository this$0;

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ TutorialSchedulerRepository this$0;

        /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1$2$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1$2$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1$2$1 r5 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L73
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                androidx.datastore.preferences.core.MutablePreferences r6 = (androidx.datastore.preferences.core.MutablePreferences) r6
                kotlin.reflect.KProperty[] r7 = com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.$$delegatedProperties
                com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.KEYBOARD
                com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r2 = com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getDeviceSchedulerInfo(r6, r7)
                kotlin.Pair r4 = new kotlin.Pair
                r4.<init>(r7, r2)
                com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
                com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r6 = com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getDeviceSchedulerInfo(r6, r7)
                kotlin.Pair r2 = new kotlin.Pair
                r2.<init>(r7, r6)
                kotlin.Pair[] r6 = new kotlin.Pair[]{r4, r2}
                java.util.Map r6 = kotlin.collections.MapsKt.mapOf(r6)
                r7 = 0
                r0.L$0 = r7
                r0.L$1 = r7
                r0.L$2 = r7
                r0.L$3 = r7
                r7 = 0
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r5 = r5.emit(r6, r0)
                if (r5 != r1) goto L73
                return r1
            L73:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$loadData$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        TutorialSchedulerRepository tutorialSchedulerRepository = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = tutorialSchedulerRepository;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
