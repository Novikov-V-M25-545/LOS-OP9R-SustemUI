package com.android.systemui.qs.composefragment;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.util.animation.UniqueObjectHostView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentComposeKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ MediaHost f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaHost mediaHost = this.f$0;
        Function1 function1 = this.f$1;
        FrameLayout frameLayout = (FrameLayout) obj;
        UniqueObjectHostView uniqueObjectHostView = mediaHost.hostView;
        if (uniqueObjectHostView == null) {
            uniqueObjectHostView = null;
        }
        ViewParent parent = uniqueObjectHostView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && viewGroup != frameLayout) {
            viewGroup.removeView(uniqueObjectHostView);
        }
        if (uniqueObjectHostView.getParent() == null) {
            frameLayout.removeAllViews();
            frameLayout.addView(uniqueObjectHostView, new FrameLayout.LayoutParams(-1, -2));
        }
        function1.invoke(uniqueObjectHostView);
        return Unit.INSTANCE;
    }
}
