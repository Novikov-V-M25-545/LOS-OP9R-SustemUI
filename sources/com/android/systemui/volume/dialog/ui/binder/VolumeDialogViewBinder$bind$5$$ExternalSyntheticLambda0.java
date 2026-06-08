package com.android.systemui.volume.dialog.ui.binder;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VolumeDialogViewBinder f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewTreeObserver.InternalInsetsInfo internalInsetsInfo = (ViewTreeObserver.InternalInsetsInfo) obj;
        for (View view : this.f$0.viewModel.touchableBoundsViews) {
            Rect rect = new Rect();
            internalInsetsInfo.setTouchableInsets(3);
            view.getBoundsInWindow(rect, false);
            internalInsetsInfo.touchableRegion.op(rect, Region.Op.UNION);
        }
        return Unit.INSTANCE;
    }
}
