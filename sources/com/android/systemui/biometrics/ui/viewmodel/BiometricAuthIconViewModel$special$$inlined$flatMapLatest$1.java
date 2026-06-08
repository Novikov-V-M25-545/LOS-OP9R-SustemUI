package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1 biometricAuthIconViewModel$special$$inlined$flatMapLatest$1 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowSample;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = ((BiometricAuthIconViewModel.BiometricAuthModalities) obj2).ordinal();
            if (iOrdinal == 0) {
                BiometricAuthIconViewModel biometricAuthIconViewModel = this.this$0;
                DisplayStateInteractorImpl displayStateInteractorImpl = (DisplayStateInteractorImpl) biometricAuthIconViewModel.displayStateInteractor;
                FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(displayStateInteractorImpl.currentRotation, displayStateInteractorImpl.isInRearDisplayMode, biometricAuthIconViewModel.isAuthenticated, biometricAuthIconViewModel.isAuthenticating, biometricAuthIconViewModel.showingError, BiometricAuthIconViewModel$iconAsset$1$3.INSTANCE);
                BiometricAuthIconViewModel biometricAuthIconViewModel2 = this.this$0;
                flowSample = com.android.systemui.util.kotlin.FlowKt.sample(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, biometricAuthIconViewModel2.previousIconWasError, new BiometricAuthIconViewModel$iconAsset$1$4(biometricAuthIconViewModel2, null));
            } else if (iOrdinal == 1) {
                BiometricAuthIconViewModel biometricAuthIconViewModel3 = this.this$0;
                FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2 = FlowKt.combine(biometricAuthIconViewModel3.isAuthenticated, biometricAuthIconViewModel3.isAuthenticating, biometricAuthIconViewModel3.showingError, BiometricAuthIconViewModel$iconAsset$1$7.INSTANCE);
                BiometricAuthIconViewModel biometricAuthIconViewModel4 = this.this$0;
                flowSample = com.android.systemui.util.kotlin.FlowKt.sample(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2, biometricAuthIconViewModel4.previousIconWasError, new BiometricAuthIconViewModel$iconAsset$1$8(biometricAuthIconViewModel4, null));
            } else if (iOrdinal == 2) {
                FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine3 = FlowKt.combine(FlowKt.distinctUntilChanged(this.this$0.isAuthenticated), FlowKt.distinctUntilChanged(this.this$0.isAuthenticating), FlowKt.distinctUntilChanged(this.this$0.isPendingConfirmation), FlowKt.distinctUntilChanged(this.this$0.showingError), BiometricAuthIconViewModel$iconAsset$1$11.INSTANCE);
                BiometricAuthIconViewModel biometricAuthIconViewModel5 = this.this$0;
                flowSample = com.android.systemui.util.kotlin.FlowKt.sample(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine3, biometricAuthIconViewModel5.previousIconWasError, new BiometricAuthIconViewModel$iconAsset$1$12(biometricAuthIconViewModel5, null));
            } else if (iOrdinal == 3) {
                BiometricAuthIconViewModel biometricAuthIconViewModel6 = this.this$0;
                DisplayStateInteractorImpl displayStateInteractorImpl2 = (DisplayStateInteractorImpl) biometricAuthIconViewModel6.displayStateInteractor;
                Flow[] flowArr = {displayStateInteractorImpl2.currentRotation, displayStateInteractorImpl2.isInRearDisplayMode, biometricAuthIconViewModel6.isAuthenticated, biometricAuthIconViewModel6.isAuthenticating, biometricAuthIconViewModel6.isPendingConfirmation, biometricAuthIconViewModel6.showingError};
                BiometricAuthIconViewModel$special$$inlined$combine$1 biometricAuthIconViewModel$special$$inlined$combine$1 = new BiometricAuthIconViewModel$special$$inlined$combine$1(i2);
                biometricAuthIconViewModel$special$$inlined$combine$1.$flows$inlined = flowArr;
                VarHandle.storeStoreFence();
                flowSample = com.android.systemui.util.kotlin.FlowKt.sample(biometricAuthIconViewModel$special$$inlined$combine$1, biometricAuthIconViewModel6.previousIconWasError, new BiometricAuthIconViewModel$iconAsset$1$20(biometricAuthIconViewModel6, null));
            } else if (iOrdinal != 4) {
                flowSample = FlowKt.flowOf(new Integer(-1));
            } else {
                BiometricAuthIconViewModel biometricAuthIconViewModel7 = this.this$0;
                FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine4 = FlowKt.combine(biometricAuthIconViewModel7.isAuthenticated, biometricAuthIconViewModel7.isAuthenticating, biometricAuthIconViewModel7.isPendingConfirmation, biometricAuthIconViewModel7.showingError, BiometricAuthIconViewModel$iconAsset$1$15.INSTANCE);
                BiometricAuthIconViewModel biometricAuthIconViewModel8 = this.this$0;
                flowSample = com.android.systemui.util.kotlin.FlowKt.sample(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine4, biometricAuthIconViewModel8.previousIconWasError, new BiometricAuthIconViewModel$iconAsset$1$16(biometricAuthIconViewModel8, null));
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowSample, this) == coroutineSingletons) {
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
