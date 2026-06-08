package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxSurfaceBuilder {
    public final LetterboxConfiguration letterboxConfiguration;

    public LetterboxSurfaceBuilder(LetterboxConfiguration letterboxConfiguration) {
        this.letterboxConfiguration = letterboxConfiguration;
    }

    public static SurfaceControl createSurface$default(LetterboxSurfaceBuilder letterboxSurfaceBuilder, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, String str, String str2) {
        SurfaceControl.Builder builder = new SurfaceControl.Builder();
        letterboxSurfaceBuilder.getClass();
        SurfaceControl surfaceControlBuild = builder.setName(str).setHidden(true).setColorLayer().setParent(surfaceControl).setCallsite(str2).build();
        transaction.setLayer(surfaceControlBuild, -10000).setColorSpaceAgnostic(surfaceControlBuild, true).setColor(surfaceControlBuild, letterboxSurfaceBuilder.letterboxConfiguration.getLetterboxBackgroundColor().getComponents());
        return surfaceControlBuild;
    }
}
