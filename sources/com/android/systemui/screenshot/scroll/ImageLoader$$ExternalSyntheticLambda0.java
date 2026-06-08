package com.android.systemui.screenshot.scroll;

import android.graphics.BitmapFactory;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageLoader$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ File f$0;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        File file = this.f$0;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                ImageLoader$Result imageLoader$Result = new ImageLoader$Result();
                imageLoader$Result.mFilename = file;
                imageLoader$Result.mBitmap = BitmapFactory.decodeStream(bufferedInputStream);
                completer.set(imageLoader$Result);
                bufferedInputStream.close();
                return "BitmapFactory#decodeStream";
            } finally {
            }
        } catch (IOException e) {
            completer.setException(e);
            return "BitmapFactory#decodeStream";
        }
    }
}
