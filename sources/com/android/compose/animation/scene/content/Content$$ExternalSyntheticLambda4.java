package com.android.compose.animation.scene.content;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Content$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Content f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Content content = this.f$0;
        boolean z = this.f$1;
        Function2 function2 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        content.AlwaysComposedContent(z, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
