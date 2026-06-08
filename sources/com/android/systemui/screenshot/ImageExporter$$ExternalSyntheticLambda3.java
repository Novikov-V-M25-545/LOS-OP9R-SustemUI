package com.android.systemui.screenshot;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ImageExporter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ CallbackToFutureAdapter.Completer f$0;
    public /* synthetic */ ImageExporter.Task f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CallbackToFutureAdapter.Completer completer = this.f$0;
        ImageExporter.Task task = this.f$1;
        Thread.currentThread().setPriority(10);
        try {
            completer.set(task.execute());
        } catch (ImageExporter.ImageExportException | InterruptedException e) {
            completer.setException(e);
        }
    }
}
