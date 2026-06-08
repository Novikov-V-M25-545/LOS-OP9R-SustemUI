package com.android.systemui.customization.clocks;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultClockFaceLayout$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Modifier.Companion;
            case 1:
                return Modifier.Companion;
            default:
                FrameLayout frameLayout = new FrameLayout((Context) obj);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                return frameLayout;
        }
    }
}
