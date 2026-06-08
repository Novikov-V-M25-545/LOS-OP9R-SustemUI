package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda22 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        long j = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        MediaKt.m2332MetadatauDo3WH8(contentScope, str, str2, j, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
