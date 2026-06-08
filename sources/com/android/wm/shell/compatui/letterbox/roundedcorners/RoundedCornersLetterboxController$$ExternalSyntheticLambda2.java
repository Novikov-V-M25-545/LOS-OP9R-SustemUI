package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.view.View;
import com.android.wm.shell.common.ShellExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RoundedCornersLetterboxController$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ RoundedCornersLetterboxController f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RoundedCornersLetterboxController roundedCornersLetterboxController = this.f$0;
        boolean z = this.f$1;
        RoundedCornersSurface roundedCornersSurface = (RoundedCornersSurface) obj;
        ShellExecutor shellExecutor = roundedCornersLetterboxController.animExecutor;
        View view = roundedCornersSurface.leftTopRoundedCorner;
        if (view != null) {
            RoundedCornersSurface.setCornersVisibility(view, shellExecutor, z);
        }
        View view2 = roundedCornersSurface.rightTopRoundedCorner;
        if (view2 != null) {
            RoundedCornersSurface.setCornersVisibility(view2, shellExecutor, z);
        }
        View view3 = roundedCornersSurface.leftBottomRoundedCorner;
        if (view3 != null) {
            RoundedCornersSurface.setCornersVisibility(view3, shellExecutor, z);
        }
        View view4 = roundedCornersSurface.rightBottomRoundedCorner;
        if (view4 != null) {
            RoundedCornersSurface.setCornersVisibility(view4, shellExecutor, z);
        }
        return Unit.INSTANCE;
    }
}
