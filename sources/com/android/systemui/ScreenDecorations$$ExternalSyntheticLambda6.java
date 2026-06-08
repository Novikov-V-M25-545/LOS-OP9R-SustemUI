package com.android.systemui;

import android.view.View;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.OverlayWindow;
import java.util.function.Consumer;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ ScreenDecorations f$0;
    public /* synthetic */ OverlayWindow f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        View view;
        ScreenDecorations screenDecorations = this.f$0;
        OverlayWindow overlayWindow = this.f$1;
        DecorProvider decorProvider = (DecorProvider) obj;
        if (overlayWindow.getView(decorProvider.getViewId()) != null) {
            return;
        }
        int viewId = decorProvider.getViewId();
        OverlayWindow[] overlayWindowArr = screenDecorations.mOverlays;
        if (overlayWindowArr != null) {
            for (OverlayWindow overlayWindow2 : overlayWindowArr) {
                if (overlayWindow2 != null && (view = overlayWindow2.getView(viewId)) != null) {
                    overlayWindow2.rootView.removeView(view);
                    overlayWindow2.viewProviderMap.remove(Integer.valueOf(viewId));
                }
            }
        }
        overlayWindow.viewProviderMap.put(Integer.valueOf(decorProvider.getViewId()), new Pair(decorProvider.inflateView(overlayWindow.context, overlayWindow.rootView, screenDecorations.mRotation, screenDecorations.mTintColor), decorProvider));
    }
}
