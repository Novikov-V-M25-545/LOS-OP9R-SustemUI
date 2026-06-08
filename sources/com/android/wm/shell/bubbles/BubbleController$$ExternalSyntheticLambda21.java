package com.android.wm.shell.bubbles;

import android.content.pm.UserInfo;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda21 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda21(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((UserInfo) obj).id);
            default:
                return Boolean.valueOf(((SplitScreenController) obj).isStatusBarImmersive());
        }
    }
}
