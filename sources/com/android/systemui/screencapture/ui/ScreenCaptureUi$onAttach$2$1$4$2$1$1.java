package com.android.systemui.screencapture.ui;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiViewModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureUi$onAttach$2$1$4$2$1$1 implements Function1 {
    public /* synthetic */ ScreenCaptureUiViewModel $viewModel;
    public /* synthetic */ ScreenCaptureUi this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
        ScreenCaptureUiViewModel screenCaptureUiViewModel = this.$viewModel;
        boolean z = false;
        if (KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent) == 1) {
            boolean z2 = (keyEvent.isShiftPressed() || keyEvent.isCtrlPressed() || keyEvent.isAltPressed() || keyEvent.isMetaPressed()) ? false : true;
            if (Key.m522equalsimpl0(Key_androidKt.Key(keyEvent.getKeyCode()), Key.Escape) && z2) {
                screenCaptureUiViewModel.interactor.hide(screenCaptureUiViewModel.type);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
