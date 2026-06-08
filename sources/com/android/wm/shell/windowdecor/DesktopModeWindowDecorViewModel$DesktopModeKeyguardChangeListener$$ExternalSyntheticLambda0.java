package com.android.wm.shell.windowdecor;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) obj;
        boolean z3 = false;
        if (windowDecorationWrapper.defaultWindowDecor != null) {
            DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = windowDecorationWrapper.requireDefaultWindowDecor();
            boolean z4 = defaultWindowDecorationRequireDefaultWindowDecor.isKeyguardVisibleAndOccluded;
            if (z && z2) {
                z3 = true;
            }
            defaultWindowDecorationRequireDefaultWindowDecor.isKeyguardVisibleAndOccluded = z3;
            if (z4 != z3) {
                defaultWindowDecorationRequireDefaultWindowDecor.relayout(defaultWindowDecorationRequireDefaultWindowDecor.taskInfo, defaultWindowDecorationRequireDefaultWindowDecor.hasGlobalFocus, defaultWindowDecorationRequireDefaultWindowDecor.exclusionRegion);
                return;
            }
            return;
        }
        if (windowDecorationWrapper.desktopWindowDecor == null) {
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = windowDecorationWrapper.requireDesktopWindowDecor();
        boolean z5 = desktopModeWindowDecorationRequireDesktopWindowDecor.mIsKeyguardVisibleAndOccluded;
        if (z && z2) {
            z3 = true;
        }
        desktopModeWindowDecorationRequireDesktopWindowDecor.mIsKeyguardVisibleAndOccluded = z3;
        if (z5 != z3) {
            desktopModeWindowDecorationRequireDesktopWindowDecor.relayout(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo, desktopModeWindowDecorationRequireDesktopWindowDecor.mHasGlobalFocus, desktopModeWindowDecorationRequireDesktopWindowDecor.mExclusionRegion);
        }
    }
}
