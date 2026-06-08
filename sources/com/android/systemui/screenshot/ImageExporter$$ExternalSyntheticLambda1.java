package com.android.systemui.screenshot;

import android.graphics.Bitmap;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ImageExporter f$0;
    public /* synthetic */ Executor f$1;
    public /* synthetic */ File f$2;
    public /* synthetic */ Bitmap f$3;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        ImageExporter imageExporter = this.f$0;
        Executor executor = this.f$1;
        File file = this.f$2;
        Bitmap bitmap = this.f$3;
        imageExporter.getClass();
        ImageExporter$$ExternalSyntheticLambda2 imageExporter$$ExternalSyntheticLambda2 = new ImageExporter$$ExternalSyntheticLambda2();
        imageExporter$$ExternalSyntheticLambda2.f$0 = imageExporter;
        imageExporter$$ExternalSyntheticLambda2.f$1 = file;
        imageExporter$$ExternalSyntheticLambda2.f$2 = bitmap;
        imageExporter$$ExternalSyntheticLambda2.f$3 = completer;
        VarHandle.storeStoreFence();
        executor.execute(imageExporter$$ExternalSyntheticLambda2);
        return "Bitmap#compress";
    }
}
