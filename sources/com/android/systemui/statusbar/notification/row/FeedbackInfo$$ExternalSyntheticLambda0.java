package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FeedbackInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FeedbackInfo f$0;

    public /* synthetic */ FeedbackInfo$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        FeedbackInfo feedbackInfo = this.f$0;
        switch (i) {
            case 0:
                feedbackInfo.mGutsContainer.closeControls(view, false);
                feedbackInfo.handleFeedback(true);
                break;
            default:
                FeedbackInfo.$r8$lambda$pngimGXdXE9MbapRjY8pWAU1A5w(feedbackInfo, view);
                break;
        }
    }
}
