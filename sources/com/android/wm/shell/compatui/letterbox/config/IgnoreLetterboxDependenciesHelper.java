package com.android.wm.shell.compatui.letterbox.config;

import android.window.TransitionInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IgnoreLetterboxDependenciesHelper implements LetterboxDependenciesHelper {
    @Override // com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper
    public final boolean shouldSupportInputSurface(TransitionInfo.Change change) {
        return true;
    }
}
