package com.android.app.displaylib;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* JADX INFO: renamed from: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DisplayRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = (ReadonlyStateFlow) this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl = (DisplayRepositoryImpl) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = displayRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = (FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl$mapElementsLazily$State displayRepositoryImpl$mapElementsLazily$State = (DisplayRepositoryImpl$mapElementsLazily$State) this.this$0;
                DisplayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2 displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2 = new DisplayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2();
                displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2.$emptyInitialState$inlined = displayRepositoryImpl$mapElementsLazily$State;
                VarHandle.storeStoreFence();
                Object objCollect2 = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.collect(displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                Flow flow = this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl2 = (DisplayRepositoryImpl) this.this$0;
                DisplayRepositoryImpl$special$$inlined$map$5$2 displayRepositoryImpl$special$$inlined$map$5$2 = new DisplayRepositoryImpl$special$$inlined$map$5$2();
                displayRepositoryImpl$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                displayRepositoryImpl$special$$inlined$map$5$2.this$0 = displayRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow.collect(displayRepositoryImpl$special$$inlined$map$5$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            default:
                DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$4 = (DisplayRepositoryImpl$special$$inlined$map$4) this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl3 = (DisplayRepositoryImpl) this.this$0;
                DisplayRepositoryImpl$special$$inlined$map$6$2 displayRepositoryImpl$special$$inlined$map$6$2 = new DisplayRepositoryImpl$special$$inlined$map$6$2();
                displayRepositoryImpl$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                displayRepositoryImpl$special$$inlined$map$6$2.this$0 = displayRepositoryImpl3;
                VarHandle.storeStoreFence();
                Object objCollect4 = displayRepositoryImpl$special$$inlined$map$4.collect(displayRepositoryImpl$special$$inlined$map$6$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
        }
    }
}
