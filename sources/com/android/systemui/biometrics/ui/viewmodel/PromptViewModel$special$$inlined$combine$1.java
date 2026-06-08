package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.PromptPosition;
import com.android.systemui.display.shared.model.DisplayRotation;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptViewModel$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Flow[] $flows$inlined;
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$combine$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    return new Object[this.$flows.length];
                case 1:
                    return new Object[this.$flows.length];
                case 2:
                    return new Object[this.$flows.length];
                case 3:
                    return new Object[this.$flows.length];
                default:
                    return new Object[this.$flows.length];
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$combine$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(3, (Continuation) obj3);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                BiometricModalities biometricModalities = (BiometricModalities) objArr[5];
                DisplayRotation displayRotation = (DisplayRotation) obj5;
                PromptPosition promptPosition = (((Boolean) obj2).booleanValue() || ((Boolean) obj4).booleanValue() || ((Boolean) obj6).booleanValue() || ((PromptKind) obj3).isOnePaneNoSensorLandscapeBiometric()) ? PromptPosition.Bottom : displayRotation == DisplayRotation.ROTATION_90 ? PromptPosition.Right : displayRotation == DisplayRotation.ROTATION_270 ? PromptPosition.Left : (displayRotation == DisplayRotation.ROTATION_180 && biometricModalities.getHasUdfps()) ? PromptPosition.Top : PromptPosition.Bottom;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flowCollector.emit(promptPosition, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ PromptViewModel$special$$inlined$combine$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 3;
        switch (i) {
            case 0:
                Flow[] flowArr = this.$flows$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(continuation, anonymousClass2, new AnonymousClass3(3, null), flowCollector, flowArr);
                return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : unit;
            case 1:
                Flow[] flowArr2 = this.$flows$inlined;
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
                anonymousClass22.$flows = flowArr2;
                VarHandle.storeStoreFence();
                Object objCombineInternal2 = CombineKt.combineInternal(continuation, anonymousClass22, new PromptViewModel$special$$inlined$combine$4$3(3, null), flowCollector, flowArr2);
                return objCombineInternal2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal2 : unit;
            default:
                Flow[] flowArr3 = this.$flows$inlined;
                AnonymousClass2 anonymousClass23 = new AnonymousClass2(4);
                anonymousClass23.$flows = flowArr3;
                VarHandle.storeStoreFence();
                Object objCombineInternal3 = CombineKt.combineInternal(continuation, anonymousClass23, new PromptViewModel$special$$inlined$combine$5$3(3, null), flowCollector, flowArr3);
                return objCombineInternal3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal3 : unit;
        }
    }
}
