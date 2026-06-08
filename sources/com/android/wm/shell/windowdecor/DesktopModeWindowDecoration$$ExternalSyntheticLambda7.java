package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.view.Display;
import com.android.internal.policy.SystemBarUtils;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda7 implements BiFunction {
    public /* synthetic */ int f$0;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        Context context = (Context) obj;
        Display display = (Display) obj2;
        if (this.f$0 == 1) {
            return Integer.valueOf(SystemBarUtils.getStatusBarHeight(context.getResources(), display.getCutout()));
        }
        return Integer.valueOf(WindowDecoration.loadDimensionPixelSize(SystemBarUtils.getDesktopViewAppHeaderHeightId(), context.getResources()));
    }
}
