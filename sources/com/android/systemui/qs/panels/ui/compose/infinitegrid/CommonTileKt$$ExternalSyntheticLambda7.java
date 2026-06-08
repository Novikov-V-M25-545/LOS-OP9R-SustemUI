package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ Drawable f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = this.f$0;
        MutableState mutableState = this.f$1;
        if (obj2 instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) obj2).forceAnimationOnUI();
        }
        if (((Boolean) mutableState.getValue()).booleanValue()) {
            ((Animatable) obj2).stop();
        }
        return new CommonTileKt$SmallTileContent_8V94_ZQ$lambda$40$lambda$39$$inlined$onDispose$1();
    }
}
