package com.android.systemui.biometrics.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$3;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$combine$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptViewModel$special$$inlined$map$10 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_unsafeTransform$inlined;
    public /* synthetic */ PromptViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$10$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ PromptViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$10$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0196  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
            /*
                Method dump skipped, instruction units count: 469
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$map$10.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ PromptViewModel$special$$inlined$map$10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$3 = (PromptSelectorInteractorImpl$special$$inlined$map$3) this.$this_unsafeTransform$inlined;
                PromptViewModel promptViewModel = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = promptViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = promptSelectorInteractorImpl$special$$inlined$map$3.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                Flow[] flowArr = (Flow[]) this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$combine$1.AnonymousClass2 anonymousClass22 = new PromptViewModel$special$$inlined$combine$1.AnonymousClass2(1);
                anonymousClass22.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(continuation, anonymousClass22, new PromptViewModel$special$$inlined$combine$2$3(this.this$0, null), flowCollector, flowArr);
                return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : unit;
            default:
                Flow[] flowArr2 = (Flow[]) this.$this_unsafeTransform$inlined;
                PromptViewModel$special$$inlined$combine$1.AnonymousClass2 anonymousClass23 = new PromptViewModel$special$$inlined$combine$1.AnonymousClass2(2);
                anonymousClass23.$flows = flowArr2;
                VarHandle.storeStoreFence();
                Object objCombineInternal2 = CombineKt.combineInternal(continuation, anonymousClass23, new PromptViewModel$special$$inlined$combine$3$3(this.this$0, null), flowCollector, flowArr2);
                return objCombineInternal2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal2 : unit;
        }
    }
}
