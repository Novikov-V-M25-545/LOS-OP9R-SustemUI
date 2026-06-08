package com.android.systemui.cursorposition.data.repository;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.cursorposition.data.model.CursorPosition;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputEventListenerBuilder$1$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ SendChannel $channel;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            if (motionEvent.getSource() == 8194 || motionEvent.getSource() == 1048584) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int displayId = motionEvent.getDisplayId();
                CursorPosition cursorPosition = new CursorPosition();
                cursorPosition.x = x;
                cursorPosition.y = y;
                cursorPosition.displayId = displayId;
                VarHandle.storeStoreFence();
                Object objMo2676trySendJP2dKIU = this.$channel.mo2676trySendJP2dKIU(cursorPosition);
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "CursorPositionPerDisplayRepositoryImpl", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
            }
        }
    }
}
