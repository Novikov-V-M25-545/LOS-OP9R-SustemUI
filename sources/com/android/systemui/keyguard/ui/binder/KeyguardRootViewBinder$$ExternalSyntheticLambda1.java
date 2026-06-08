package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardRootViewBinder$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                View view = (View) ((Map) obj).get(Integer.valueOf(R.id.burn_in_layer));
                if (view != null) {
                    return Float.valueOf(view.getTranslationY());
                }
                return null;
            case 1:
                View view2 = (View) ((Map) obj).get(Integer.valueOf(R.id.burn_in_layer));
                if (view2 != null) {
                    return Float.valueOf(view2.getTranslationX());
                }
                return null;
            default:
                return Float.valueOf(((ViewGroup) obj).getAlpha());
        }
    }
}
