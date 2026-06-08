package com.android.wm.shell.hidedisplaycutout;

import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HideDisplayCutoutController$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ HideDisplayCutoutController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        HideDisplayCutoutController hideDisplayCutoutController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        hideDisplayCutoutController.getClass();
        printWriter.print("HideDisplayCutoutController");
        printWriter.println(" states: ");
        printWriter.print("  ");
        printWriter.print("mEnabled=");
        printWriter.println(hideDisplayCutoutController.mEnabled);
        HideDisplayCutoutOrganizer hideDisplayCutoutOrganizer = hideDisplayCutoutController.mOrganizer;
        hideDisplayCutoutOrganizer.getClass();
        printWriter.print("HideDisplayCutoutOrganizer");
        printWriter.println(" states: ");
        synchronized (hideDisplayCutoutOrganizer) {
            printWriter.print("  ");
            printWriter.print("mDisplayAreaMap=");
            printWriter.println(hideDisplayCutoutOrganizer.mDisplayAreaMap);
        }
        printWriter.print("  ");
        printWriter.print("getDisplayBoundsOfNaturalOrientation()=");
        printWriter.println(hideDisplayCutoutOrganizer.getDisplayBoundsOfNaturalOrientation());
        printWriter.print("  ");
        printWriter.print("mDefaultDisplayBounds=");
        printWriter.println(hideDisplayCutoutOrganizer.mDefaultDisplayBounds);
        printWriter.print("  ");
        printWriter.print("mCurrentDisplayBounds=");
        printWriter.println(hideDisplayCutoutOrganizer.mCurrentDisplayBounds);
        printWriter.print("  ");
        printWriter.print("mDefaultCutoutInsets=");
        printWriter.println(hideDisplayCutoutOrganizer.mDefaultCutoutInsets);
        printWriter.print("  ");
        printWriter.print("mCurrentCutoutInsets=");
        printWriter.println(hideDisplayCutoutOrganizer.mCurrentCutoutInsets);
        printWriter.print("  ");
        printWriter.print("mRotation=");
        printWriter.println(hideDisplayCutoutOrganizer.mRotation);
        printWriter.print("  ");
        printWriter.print("mStatusBarHeight=");
        printWriter.println(hideDisplayCutoutOrganizer.mStatusBarHeight);
        printWriter.print("  ");
        printWriter.print("mOffsetX=");
        printWriter.println(hideDisplayCutoutOrganizer.mOffsetX);
        printWriter.print("  ");
        printWriter.print("mOffsetY=");
        printWriter.println(hideDisplayCutoutOrganizer.mOffsetY);
    }
}
