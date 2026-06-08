package com.android.systemui.biometrics.ui.viewmodel;

import android.R;
import com.airbnb.lottie.model.KeyPath;
import com.android.systemui.biometrics.shared.model.LottieCallback;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SideFpsOverlayViewModel$lottieCallbacks$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SideFpsOverlayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideFpsOverlayViewModel$lottieCallbacks$1(SideFpsOverlayViewModel sideFpsOverlayViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = sideFpsOverlayViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        SideFpsOverlayViewModel$lottieCallbacks$1 sideFpsOverlayViewModel$lottieCallbacks$1 = new SideFpsOverlayViewModel$lottieCallbacks$1(this.this$0, (Continuation) obj3);
        sideFpsOverlayViewModel$lottieCallbacks$1.Z$0 = zBooleanValue;
        return sideFpsOverlayViewModel$lottieCallbacks$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        int color = this.this$0.applicationContext.getColor(R.color.materialColorSecondary);
        int color2 = this.this$0.applicationContext.getColor(R.color.materialColorSecondary);
        int color3 = this.this$0.applicationContext.getColor(R.color.materialColorOnSecondary);
        arrayList.add(new LottieCallback(new KeyPath(".blue600", "**"), color));
        arrayList.add(new LottieCallback(new KeyPath(".blue400", "**"), color2));
        arrayList.add(new LottieCallback(new KeyPath(".black", "**"), color3));
        return arrayList;
    }
}
