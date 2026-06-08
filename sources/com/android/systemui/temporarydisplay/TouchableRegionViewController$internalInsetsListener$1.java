package com.android.systemui.temporarydisplay;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchableRegionViewController$internalInsetsListener$1 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ Function2 $touchableRegionSetter;
    public /* synthetic */ TouchableRegionViewController this$0;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        this.this$0.tempRect.setEmpty();
        Function2 function2 = this.$touchableRegionSetter;
        TouchableRegionViewController touchableRegionViewController = this.this$0;
        function2.invoke(touchableRegionViewController.mView, touchableRegionViewController.tempRect);
        internalInsetsInfo.touchableRegion.set(this.this$0.tempRect);
    }
}
