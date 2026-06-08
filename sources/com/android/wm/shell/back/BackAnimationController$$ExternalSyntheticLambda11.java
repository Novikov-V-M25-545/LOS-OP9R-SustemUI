package com.android.wm.shell.back;

import com.android.wm.shell.shared.TransitionUtil;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda11 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Integer num = (Integer) obj;
        switch (this.$r8$classId) {
            case 0:
                int iIntValue = num.intValue();
                return TransitionUtil.isOpeningMode(iIntValue) || TransitionUtil.isClosingMode(iIntValue);
            case 1:
                return TransitionUtil.isClosingMode(num.intValue());
            default:
                return TransitionUtil.isOpeningMode(num.intValue());
        }
    }
}
