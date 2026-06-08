package com.android.systemui.slice;

import android.net.Uri;
import androidx.slice.SliceViewManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliceViewManagerExtKt$sliceForUri$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SliceViewManager f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ SliceViewManager.SliceCallback f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterSliceCallback(this.f$1, this.f$2);
        return Unit.INSTANCE;
    }
}
