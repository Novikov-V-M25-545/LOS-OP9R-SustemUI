package com.android.systemui.biometrics.ui.viewmodel;

import android.graphics.Rect;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.ui.PromptPosition;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptIconViewModel$iconPosition$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;
    final /* synthetic */ PromptIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptIconViewModel$iconPosition$1(PromptIconViewModel promptIconViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = promptIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        PromptIconViewModel$iconPosition$1 promptIconViewModel$iconPosition$1 = new PromptIconViewModel$iconPosition$1(this.this$0, (Continuation) obj5);
        promptIconViewModel$iconPosition$1.L$0 = (Rect) obj;
        promptIconViewModel$iconPosition$1.L$1 = (PromptSize) obj2;
        promptIconViewModel$iconPosition$1.L$2 = (PromptPosition) obj3;
        promptIconViewModel$iconPosition$1.L$3 = (BiometricModalities) obj4;
        return promptIconViewModel$iconPosition$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Rect rect = (Rect) this.L$0;
        PromptSize promptSize = (PromptSize) this.L$1;
        PromptPosition promptPosition = (PromptPosition) this.L$2;
        BiometricModalities biometricModalities = (BiometricModalities) this.L$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = promptPosition.ordinal();
        if (iOrdinal == 0) {
            return PromptSizeKt.isSmall(promptSize) ? new Rect(0, 0, 0, this.this$0.portraitSmallBottomPadding) : (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) ? new Rect(0, 0, 0, rect.bottom) : new Rect(0, 0, 0, this.this$0.portraitMediumBottomPadding);
        }
        if (iOrdinal == 1) {
            return PromptSizeKt.isSmall(promptSize) ? new Rect(0, 0, 0, this.this$0.portraitSmallBottomPadding) : (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) ? new Rect(0, 0, 0, rect.bottom) : PromptSizeKt.isMedium(promptSize) ? new Rect(0, 0, 0, this.this$0.portraitMediumBottomPadding) : new Rect(0, 0, 0, this.this$0.portraitLargeScreenBottomPadding);
        }
        if (iOrdinal == 2) {
            if (PromptSizeKt.isSmall(promptSize) || biometricModalities.getHasFaceOnly()) {
                PromptIconViewModel promptIconViewModel = this.this$0;
                return new Rect(promptIconViewModel.landscapeSmallHorizontalPadding, 0, 0, promptIconViewModel.landscapeSmallBottomPadding);
            }
            if (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) {
                return new Rect(rect.left, 0, 0, rect.bottom);
            }
            PromptIconViewModel promptIconViewModel2 = this.this$0;
            return new Rect(promptIconViewModel2.landscapeMediumHorizontalPadding, 0, 0, promptIconViewModel2.landscapeMediumBottomPadding);
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (PromptSizeKt.isSmall(promptSize) || biometricModalities.getHasFaceOnly()) {
            PromptIconViewModel promptIconViewModel3 = this.this$0;
            return new Rect(0, 0, promptIconViewModel3.landscapeSmallHorizontalPadding, promptIconViewModel3.landscapeSmallBottomPadding);
        }
        if (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) {
            return new Rect(0, 0, rect.right, rect.bottom);
        }
        PromptIconViewModel promptIconViewModel4 = this.this$0;
        return new Rect(0, 0, promptIconViewModel4.landscapeMediumHorizontalPadding, promptIconViewModel4.landscapeMediumBottomPadding);
    }
}
