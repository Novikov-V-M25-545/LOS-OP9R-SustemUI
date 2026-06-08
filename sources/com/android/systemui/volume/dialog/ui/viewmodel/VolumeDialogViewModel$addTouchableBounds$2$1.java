package com.android.systemui.volume.dialog.ui.viewmodel;

import android.view.View;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogViewModel$addTouchableBounds$2$1 implements Function1 {
    public /* synthetic */ View[] $views;
    public /* synthetic */ VolumeDialogViewModel this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.this$0.touchableBoundsViews.removeAll(ArraysKt.toSet(this.$views));
        return Unit.INSTANCE;
    }
}
