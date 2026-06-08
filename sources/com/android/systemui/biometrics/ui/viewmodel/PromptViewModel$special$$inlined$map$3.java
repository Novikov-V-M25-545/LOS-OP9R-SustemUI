package com.android.systemui.biometrics.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$3;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptViewModel$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PromptSelectorInteractorImpl$special$$inlined$map$3 $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3$2$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3$2$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3$2$1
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
                com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3$2$1 r4 = (com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L66
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Biometric r5 = (com.android.systemui.biometrics.domain.model.BiometricPromptRequest.Biometric) r5
                r6 = 0
                if (r5 == 0) goto L4d
                java.util.List r5 = r5.fallbackOptions
                if (r5 == 0) goto L4d
                int r5 = r5.size()
                if (r5 != r3) goto L4d
                r5 = r3
                goto L4e
            L4d:
                r5 = r6
            L4e:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r2 = 0
                r0.L$0 = r2
                r0.L$1 = r2
                r0.L$2 = r2
                r0.L$3 = r2
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L66
                return r1
            L66:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ PromptViewModel$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$3 = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = promptSelectorInteractorImpl$special$$inlined$map$3.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$32 = this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$map$11$2 promptViewModel$special$$inlined$map$11$2 = new PromptViewModel$special$$inlined$map$11$2();
                promptViewModel$special$$inlined$map$11$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = promptSelectorInteractorImpl$special$$inlined$map$32.collect(promptViewModel$special$$inlined$map$11$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$33 = this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$map$12$2 promptViewModel$special$$inlined$map$12$2 = new PromptViewModel$special$$inlined$map$12$2();
                promptViewModel$special$$inlined$map$12$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = promptSelectorInteractorImpl$special$$inlined$map$33.collect(promptViewModel$special$$inlined$map$12$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$34 = this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$map$13$2 promptViewModel$special$$inlined$map$13$2 = new PromptViewModel$special$$inlined$map$13$2();
                promptViewModel$special$$inlined$map$13$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = promptSelectorInteractorImpl$special$$inlined$map$34.collect(promptViewModel$special$$inlined$map$13$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            case 4:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$35 = this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$map$14$2 promptViewModel$special$$inlined$map$14$2 = new PromptViewModel$special$$inlined$map$14$2();
                promptViewModel$special$$inlined$map$14$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = promptSelectorInteractorImpl$special$$inlined$map$35.collect(promptViewModel$special$$inlined$map$14$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
            case 5:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$36 = this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$map$15$2 promptViewModel$special$$inlined$map$15$2 = new PromptViewModel$special$$inlined$map$15$2();
                promptViewModel$special$$inlined$map$15$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = promptSelectorInteractorImpl$special$$inlined$map$36.collect(promptViewModel$special$$inlined$map$15$2, continuation);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : unit;
            default:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$37 = this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$map$4$2 promptViewModel$special$$inlined$map$4$2 = new PromptViewModel$special$$inlined$map$4$2();
                promptViewModel$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = promptSelectorInteractorImpl$special$$inlined$map$37.collect(promptViewModel$special$$inlined$map$4$2, continuation);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : unit;
        }
    }
}
