package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Rect f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rect = this.f$0;
        Rect rect2 = this.f$1;
        ViewTreeObserver.InternalInsetsInfo internalInsetsInfo = (ViewTreeObserver.InternalInsetsInfo) obj;
        internalInsetsInfo.setTouchableInsets(3);
        internalInsetsInfo.touchableRegion.union(rect);
        internalInsetsInfo.touchableRegion.union(rect2);
        return Unit.INSTANCE;
    }
}
