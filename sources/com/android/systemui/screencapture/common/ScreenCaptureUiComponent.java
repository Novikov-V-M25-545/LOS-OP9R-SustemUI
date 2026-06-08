package com.android.systemui.screencapture.common;

import android.view.Display;
import android.view.Window;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ScreenCaptureUiComponent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Builder {
        ScreenCaptureUiComponent build();

        Builder setDisplay(Display display);

        Builder setScope(CoroutineScope coroutineScope);

        Builder setWindow(Window window);
    }

    ScreenCaptureContent getScreenCaptureContent();
}
