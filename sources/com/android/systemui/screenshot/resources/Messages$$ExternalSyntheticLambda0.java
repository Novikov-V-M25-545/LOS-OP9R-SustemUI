package com.android.systemui.screenshot.resources;

import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Messages$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Messages f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Messages messages = this.f$0;
        switch (i) {
            case 0:
                String string = messages.context.getResources().getString(R.string.screenshot_saving_title);
                if (string != null) {
                    return string;
                }
                throw new IllegalArgumentException("Required value was null.");
            case 1:
                String string2 = messages.context.getResources().getString(R.string.screenshot_saving_work_profile_title);
                if (string2 != null) {
                    return string2;
                }
                throw new IllegalArgumentException("Required value was null.");
            default:
                String string3 = messages.context.getResources().getString(R.string.screenshot_saving_private_profile);
                if (string3 != null) {
                    return string3;
                }
                throw new IllegalArgumentException("Required value was null.");
        }
    }
}
