package com.android.wm.shell.compatui.letterbox.config;

import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.data.DesktopRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultLetterboxDependenciesHelper implements LetterboxDependenciesHelper {
    public DesktopRepository desktopRepository;

    @Override // com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper
    public final boolean shouldSupportInputSurface(TransitionInfo.Change change) {
        return !this.desktopRepository.isAnyDeskActive(change.getEndDisplayId());
    }
}
