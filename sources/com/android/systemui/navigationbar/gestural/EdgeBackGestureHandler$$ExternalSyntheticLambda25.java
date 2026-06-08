package com.android.systemui.navigationbar.gestural;

import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda25 implements Runnable {
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ BackGestureTfClassifierProvider f$1;
    public /* synthetic */ Map f$2;
    public /* synthetic */ float f$3;

    @Override // java.lang.Runnable
    public final void run() {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        BackGestureTfClassifierProvider backGestureTfClassifierProvider = this.f$1;
        Map map = this.f$2;
        float f = this.f$3;
        edgeBackGestureHandler.mUiThreadContext.isCurrentThread();
        edgeBackGestureHandler.mMLModelIsLoading = false;
        if (!edgeBackGestureHandler.mUseMLModel) {
            Log.d("EdgeBackGestureHandler", "Model finished loading but isn't needed.");
            return;
        }
        edgeBackGestureHandler.mBackGestureTfClassifierProvider = backGestureTfClassifierProvider;
        edgeBackGestureHandler.mVocab = map;
        edgeBackGestureHandler.mMLModelThreshold = f;
    }
}
