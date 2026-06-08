package com.android.systemui.screenshot.scroll;

import android.graphics.Rect;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LongScreenshotData {
    public String mForegroundAppName;
    public boolean mNeedsMagnification;
    public final AtomicReference mLongScreenshot = new AtomicReference();
    public final AtomicReference mTransitionDestinationCallback = new AtomicReference();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransitionDestination {
        void setTransitionDestination(Rect rect, LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda4);
    }
}
