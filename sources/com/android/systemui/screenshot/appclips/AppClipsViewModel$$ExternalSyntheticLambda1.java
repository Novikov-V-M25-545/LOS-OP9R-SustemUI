package com.android.systemui.screenshot.appclips;

import android.graphics.HardwareRenderer;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.lang.invoke.VarHandle;
import java.util.UUID;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ Drawable f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ UserHandle f$3;

    @Override // java.lang.Runnable
    public final void run() {
        AppClipsViewModel appClipsViewModel = this.f$0;
        Drawable drawable = this.f$1;
        Rect rect = this.f$2;
        UserHandle userHandle = this.f$3;
        appClipsViewModel.getClass();
        RenderNode renderNode = new RenderNode("Screenshot save");
        renderNode.setPosition(0, 0, rect.width(), rect.height());
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        recordingCanvasBeginRecording.translate(-rect.left, -rect.top);
        recordingCanvasBeginRecording.clipRect(rect);
        drawable.draw(recordingCanvasBeginRecording);
        renderNode.endRecording();
        CallbackToFutureAdapter.SafeFuture safeFutureExport = appClipsViewModel.mImageExporter.export(appClipsViewModel.mBgExecutor, UUID.randomUUID(), HardwareRenderer.createHardwareBitmap(renderNode, rect.width(), rect.height()), userHandle, 0, null);
        AppClipsViewModel$$ExternalSyntheticLambda2 appClipsViewModel$$ExternalSyntheticLambda2 = new AppClipsViewModel$$ExternalSyntheticLambda2(0);
        appClipsViewModel$$ExternalSyntheticLambda2.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda2.f$1 = safeFutureExport;
        VarHandle.storeStoreFence();
        safeFutureExport.delegate.addListener(appClipsViewModel$$ExternalSyntheticLambda2, appClipsViewModel.mMainExecutor);
    }
}
