package com.android.systemui.people.ui.compose;

import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class PeopleScreenKt$PeopleScreen$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onResult;
    final /* synthetic */ PeopleViewModel $viewModel;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.people.ui.compose.PeopleScreenKt$PeopleScreen$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ Function1 $onResult;
        public /* synthetic */ PeopleViewModel $viewModel;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            PeopleViewModel.Result result = (PeopleViewModel.Result) obj;
            if (result != null) {
                this.$viewModel.clearResult.invoke();
                this.$onResult.invoke(result);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeopleScreenKt$PeopleScreen$1$1(PeopleViewModel peopleViewModel, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = peopleViewModel;
        this.$onResult = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PeopleScreenKt$PeopleScreen$1$1(this.$viewModel, this.$onResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((PeopleScreenKt$PeopleScreen$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PeopleViewModel peopleViewModel = this.$viewModel;
            ReadonlyStateFlow readonlyStateFlow = peopleViewModel.result;
            Function1 function1 = this.$onResult;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$viewModel = peopleViewModel;
            anonymousClass1.$onResult = function1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (readonlyStateFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
