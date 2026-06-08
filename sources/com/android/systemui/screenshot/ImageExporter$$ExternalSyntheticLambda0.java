package com.android.systemui.screenshot;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ImageExporter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ Executor f$0;
    public /* synthetic */ ImageExporter.Task f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        Executor executor = this.f$0;
        ImageExporter.Task task = this.f$1;
        ImageExporter$$ExternalSyntheticLambda3 imageExporter$$ExternalSyntheticLambda3 = new ImageExporter$$ExternalSyntheticLambda3();
        imageExporter$$ExternalSyntheticLambda3.f$0 = completer;
        imageExporter$$ExternalSyntheticLambda3.f$1 = task;
        VarHandle.storeStoreFence();
        executor.execute(imageExporter$$ExternalSyntheticLambda3);
        return task;
    }
}
