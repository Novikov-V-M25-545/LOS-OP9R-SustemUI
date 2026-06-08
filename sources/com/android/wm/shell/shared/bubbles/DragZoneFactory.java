package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.util.TypedValue;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragZoneFactory {
    public final DragToBubbleController.AnonymousClass1 bubbleBarPropertiesProvider;
    public final Context context;
    public final DragToBubbleController.AnonymousClass1 desktopWindowModeChecker;
    public final DeviceConfig deviceConfig;
    public final DragToBubbleController.AnonymousClass1 splitScreenModeChecker;

    public DragZoneFactory(Context context, DeviceConfig deviceConfig, DragToBubbleController.AnonymousClass1 anonymousClass1, DragToBubbleController.AnonymousClass1 anonymousClass12, DragToBubbleController.AnonymousClass1 anonymousClass13) {
        this.context = context;
        this.deviceConfig = deviceConfig;
        this.splitScreenModeChecker = anonymousClass1;
        this.desktopWindowModeChecker = anonymousClass12;
        this.bubbleBarPropertiesProvider = anonymousClass13;
        dpToPx(96);
        dpToPx(12);
        dpToPx(200);
        dpToPx(140);
        dpToPx(512);
        dpToPx(44);
        dpToPx(880);
        dpToPx(300);
        dpToPx(200);
        dpToPx(350);
        dpToPx(25);
        dpToPx(100);
        dpToPx(60);
        dpToPx(60);
        dpToPx(200);
        dpToPx(285);
        dpToPx(150);
        dpToPx(100);
        dpToPx(20);
        dpToPx(100);
        dpToPx(130);
        dpToPx(330);
        dpToPx(578);
        dpToPx(108);
        dpToPx(24);
        dpToPx(24);
        dpToPx(28);
    }

    public final int dpToPx(int i) {
        return (int) TypedValue.applyDimension(1, i, this.context.getResources().getDisplayMetrics());
    }
}
