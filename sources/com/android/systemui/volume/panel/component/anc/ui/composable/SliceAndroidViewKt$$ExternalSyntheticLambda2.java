package com.android.systemui.volume.panel.component.anc.ui.composable;

import android.view.View;
import androidx.slice.Slice;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliceAndroidViewKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Slice f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnWidthChangedLayoutListener onWidthChangedLayoutListener;
        Slice slice = this.f$0;
        Function1 function1 = this.f$1;
        boolean z = this.f$2;
        ComposeSliceView composeSliceView = (ComposeSliceView) obj;
        composeSliceView.setSlice(slice);
        if (function1 != null) {
            onWidthChangedLayoutListener = new OnWidthChangedLayoutListener();
            onWidthChangedLayoutListener.widthChanged = function1;
            VarHandle.storeStoreFence();
        } else {
            onWidthChangedLayoutListener = null;
        }
        View.OnLayoutChangeListener onLayoutChangeListener = composeSliceView.layoutListener;
        if (onLayoutChangeListener != null) {
            composeSliceView.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        composeSliceView.layoutListener = onWidthChangedLayoutListener;
        if (onWidthChangedLayoutListener != null) {
            composeSliceView.addOnLayoutChangeListener(onWidthChangedLayoutListener);
        }
        composeSliceView.enableAccessibility = z;
        return Unit.INSTANCE;
    }
}
