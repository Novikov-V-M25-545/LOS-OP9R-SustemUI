package com.android.systemui.biometrics.ui.binder;

import android.hardware.biometrics.PromptContentView;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricCustomizedViewBinder$bind$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ PromptContentView $contentView;
    final /* synthetic */ Spaghetti.Callback $legacyCallback;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricCustomizedViewBinder$bind$1(PromptContentView promptContentView, Spaghetti.Callback callback, Continuation continuation) {
        super(3, continuation);
        this.$contentView = promptContentView;
        this.$legacyCallback = callback;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricCustomizedViewBinder$bind$1 biometricCustomizedViewBinder$bind$1 = new BiometricCustomizedViewBinder$bind$1(this.$contentView, this.$legacyCallback, (Continuation) obj3);
        biometricCustomizedViewBinder$bind$1.L$0 = (View) obj2;
        Unit unit = Unit.INSTANCE;
        biometricCustomizedViewBinder$bind$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view = (View) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PromptContentView promptContentView = this.$contentView;
        Unit unit = Unit.INSTANCE;
        if (promptContentView == null) {
            view.setVisibility(8);
            return unit;
        }
        Spaghetti.Callback callback = this.$legacyCallback;
        BiometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0 biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0 = new BiometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0();
        biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.f$0 = view;
        biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.f$1 = promptContentView;
        biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.f$2 = callback;
        VarHandle.storeStoreFence();
        if (view.getWidth() != 0) {
            biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.invoke(Integer.valueOf(view.getMeasuredWidth()));
            return unit;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        BiometricCustomizedViewBinderKt$width$1 biometricCustomizedViewBinderKt$width$1 = new BiometricCustomizedViewBinderKt$width$1();
        biometricCustomizedViewBinderKt$width$1.$this_width = view;
        biometricCustomizedViewBinderKt$width$1.$function = biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnGlobalLayoutListener(biometricCustomizedViewBinderKt$width$1);
        return unit;
    }
}
