package com.android.systemui.screenshot.message;

import android.content.SharedPreferences;
import android.view.View;
import com.android.systemui.screenshot.MessageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.message.ProfileMessageController;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileMessageController$bindView$1 implements View.OnClickListener {
    public /* synthetic */ MessageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0 $animateOut;
    public /* synthetic */ ProfileMessageController.ProfileFirstRunData $data;
    public /* synthetic */ ProfileMessageController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        this.$animateOut.invoke();
        ProfileFirstRunSettingsImpl profileFirstRunSettingsImpl = this.this$0.firstRunSettings;
        ProfileMessageController.FirstRunProfile firstRunProfile = this.$data.profileType;
        profileFirstRunSettingsImpl.getClass();
        int iOrdinal = firstRunProfile.ordinal();
        if (iOrdinal == 0) {
            str = "work_profile_first_run";
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            str = "private_profile_first_run";
        }
        SharedPreferences.Editor editorEdit = profileFirstRunSettingsImpl.context.getSharedPreferences("com.android.systemui.screenshot", 0).edit();
        editorEdit.putBoolean(str, true);
        editorEdit.apply();
    }
}
