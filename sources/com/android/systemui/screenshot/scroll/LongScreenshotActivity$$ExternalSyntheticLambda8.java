package com.android.systemui.screenshot.scroll;

import android.animation.ValueAnimator;
import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda8 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LongScreenshotActivity f$0;

    public /* synthetic */ LongScreenshotActivity$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Bundle bundle;
        int i = this.$r8$classId;
        LongScreenshotActivity longScreenshotActivity = this.f$0;
        Intent intent = (Intent) obj;
        switch (i) {
            case 0:
                longScreenshotActivity.mActionExecutor.launchIntentAsync(intent, longScreenshotActivity.mScreenshotUserHandle);
                break;
            default:
                int i2 = LongScreenshotActivity.$r8$clinit;
                longScreenshotActivity.getClass();
                if (intent.getComponent() != null) {
                    intent.removeFlags(268435456);
                    intent.removeFlags(32768);
                    longScreenshotActivity.mTransitionView.setImageBitmap(longScreenshotActivity.mOutputBitmap);
                    longScreenshotActivity.mTransitionView.setVisibility(0);
                    longScreenshotActivity.mTransitionView.setTransitionName("screenshot_preview_image");
                    bundle = ActivityOptions.makeSceneTransitionAnimation(longScreenshotActivity, longScreenshotActivity.mTransitionView, "screenshot_preview_image").toBundle();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    View viewFindViewById = longScreenshotActivity.findViewById(R.id.save);
                    View viewFindViewById2 = longScreenshotActivity.findViewById(R.id.cancel);
                    View viewFindViewById3 = longScreenshotActivity.findViewById(R.id.share);
                    View viewFindViewById4 = longScreenshotActivity.findViewById(R.id.edit);
                    LongScreenshotActivity$$ExternalSyntheticLambda10 longScreenshotActivity$$ExternalSyntheticLambda10 = new LongScreenshotActivity$$ExternalSyntheticLambda10();
                    longScreenshotActivity$$ExternalSyntheticLambda10.f$0 = viewFindViewById;
                    longScreenshotActivity$$ExternalSyntheticLambda10.f$1 = viewFindViewById2;
                    longScreenshotActivity$$ExternalSyntheticLambda10.f$2 = viewFindViewById3;
                    longScreenshotActivity$$ExternalSyntheticLambda10.f$3 = viewFindViewById4;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat.addUpdateListener(longScreenshotActivity$$ExternalSyntheticLambda10);
                    valueAnimatorOfFloat.start();
                    longScreenshotActivity.mTransitionStarted = true;
                } else {
                    bundle = null;
                }
                longScreenshotActivity.startActivity(intent, bundle);
                break;
        }
    }
}
