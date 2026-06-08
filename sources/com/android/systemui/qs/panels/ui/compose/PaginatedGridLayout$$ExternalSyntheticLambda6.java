package com.android.systemui.qs.panels.ui.compose;

import com.android.compose.animation.scene.ContentScope;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PaginatedGridLayout$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ContentScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((Boolean) this.f$0.invoke()).booleanValue() && this.f$1.getLayoutState().isIdle(null));
    }
}
