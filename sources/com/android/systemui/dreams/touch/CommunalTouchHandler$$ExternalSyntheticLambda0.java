package com.android.systemui.dreams.touch;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalTouchHandler$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalTouchHandler f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        CommunalTouchHandler communalTouchHandler = this.f$0;
        switch (i) {
            case 0:
                communalTouchHandler.mIsEnabled = (Boolean) obj;
                break;
            default:
                communalTouchHandler.getClass();
                communalTouchHandler.mLayoutDirection = ((Integer) obj).intValue();
                break;
        }
    }
}
