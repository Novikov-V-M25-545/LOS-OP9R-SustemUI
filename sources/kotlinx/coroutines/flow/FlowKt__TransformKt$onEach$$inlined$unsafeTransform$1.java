package kotlinx.coroutines.flow;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 implements Flow {
    public /* synthetic */ Object $action$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Function2 $action$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
        
            if (r7.emit(r2, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L4b
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7c
            L33:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3b:
                int r6 = r0.I$0
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r2 = r0.L$2
                java.lang.Object r4 = r0.L$1
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L69
            L4b:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                kotlin.jvm.functions.Function2 r6 = r6.$action$inlined
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r7
                r0.L$3 = r8
                r2 = 0
                r0.I$0 = r2
                r0.label = r4
                java.lang.Object r6 = r6.invoke(r7, r0)
                if (r6 != r1) goto L66
                goto L7b
            L66:
                r6 = r2
                r2 = r7
                r7 = r8
            L69:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r7.emit(r2, r0)
                if (r6 != r1) goto L7c
            L7b:
                return r1
            L7c:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                Function2 function2 = (Function2) this.$action$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$action$inlined = function2;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                ClassReference classReference = (ClassReference) this.$action$inlined;
                FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2 flowKt__TransformKt$filterIsInstance$$inlined$filter$2$2 = new FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2();
                flowKt__TransformKt$filterIsInstance$$inlined$filter$2$2.$this_unsafeFlow = flowCollector;
                flowKt__TransformKt$filterIsInstance$$inlined$filter$2$2.$klass$inlined = classReference;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(flowKt__TransformKt$filterIsInstance$$inlined$filter$2$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = NullSurrogateKt.NULL;
                VolumeDialogSlidersInteractor$special$$inlined$map$1 volumeDialogSlidersInteractor$special$$inlined$map$1 = (VolumeDialogSlidersInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                Function3 function3 = (Function3) this.$action$inlined;
                FlowKt__TransformKt$runningReduce$1$1 flowKt__TransformKt$runningReduce$1$1 = new FlowKt__TransformKt$runningReduce$1$1();
                flowKt__TransformKt$runningReduce$1$1.$accumulator = ref$ObjectRef;
                flowKt__TransformKt$runningReduce$1$1.$operation = function3;
                flowKt__TransformKt$runningReduce$1$1.$this_flow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = volumeDialogSlidersInteractor$special$$inlined$map$1.collect(flowKt__TransformKt$runningReduce$1$1, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
