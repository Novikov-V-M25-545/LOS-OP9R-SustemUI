package com.android.systemui.screenshot;

import android.graphics.Bitmap;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ImageExporter f$0;
    public /* synthetic */ File f$1;
    public /* synthetic */ Bitmap f$2;
    public /* synthetic */ CallbackToFutureAdapter.Completer f$3;

    @Override // java.lang.Runnable
    public final void run() {
        ImageExporter imageExporter = this.f$0;
        File file = this.f$1;
        Bitmap bitmap = this.f$2;
        CallbackToFutureAdapter.Completer completer = this.f$3;
        imageExporter.getClass();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(imageExporter.mCompressFormat, imageExporter.mQuality, fileOutputStream);
                completer.set(file);
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            if (file.exists()) {
                file.delete();
            }
            completer.setException(e);
        }
    }
}
