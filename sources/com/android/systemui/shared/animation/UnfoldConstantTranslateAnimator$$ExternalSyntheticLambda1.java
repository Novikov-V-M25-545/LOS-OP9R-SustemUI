package com.android.systemui.shared.animation;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ViewGroup f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate = (UnfoldConstantTranslateAnimator.ViewIdToTranslate) obj;
        View viewFindViewById = this.f$0.findViewById(viewIdToTranslate.viewId);
        if (viewFindViewById == null) {
            return null;
        }
        WeakReference weakReference = new WeakReference(viewFindViewById);
        UnfoldConstantTranslateAnimator.Direction direction = viewIdToTranslate.direction;
        Function2 function2 = viewIdToTranslate.translateFunc;
        UnfoldConstantTranslateAnimator.ViewToTranslate viewToTranslate = new UnfoldConstantTranslateAnimator.ViewToTranslate();
        viewToTranslate.view = weakReference;
        viewToTranslate.direction = direction;
        viewToTranslate.translateFunc = function2;
        VarHandle.storeStoreFence();
        return viewToTranslate;
    }
}
