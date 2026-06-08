package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxSurfaces implements Iterable, KMappedMarker {
    public SurfaceControl bottomSurface;
    public SurfaceControl leftSurface;
    public SurfaceControl rightSurface;
    public SurfaceControl topSurface;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxSurfaces)) {
            return false;
        }
        LetterboxSurfaces letterboxSurfaces = (LetterboxSurfaces) obj;
        return Intrinsics.areEqual(this.leftSurface, letterboxSurfaces.leftSurface) && Intrinsics.areEqual(this.topSurface, letterboxSurfaces.topSurface) && Intrinsics.areEqual(this.rightSurface, letterboxSurfaces.rightSurface) && Intrinsics.areEqual(this.bottomSurface, letterboxSurfaces.bottomSurface);
    }

    public final int hashCode() {
        SurfaceControl surfaceControl = this.leftSurface;
        int iHashCode = (surfaceControl == null ? 0 : surfaceControl.hashCode()) * 31;
        SurfaceControl surfaceControl2 = this.topSurface;
        int iHashCode2 = (iHashCode + (surfaceControl2 == null ? 0 : surfaceControl2.hashCode())) * 31;
        SurfaceControl surfaceControl3 = this.rightSurface;
        int iHashCode3 = (iHashCode2 + (surfaceControl3 == null ? 0 : surfaceControl3.hashCode())) * 31;
        SurfaceControl surfaceControl4 = this.bottomSurface;
        return iHashCode3 + (surfaceControl4 != null ? surfaceControl4.hashCode() : 0);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Arrays.asList(this.leftSurface, this.topSurface, this.rightSurface, this.bottomSurface).iterator();
    }

    public final String toString() {
        return "LetterboxSurfaces(leftSurface=" + this.leftSurface + ", topSurface=" + this.topSurface + ", rightSurface=" + this.rightSurface + ", bottomSurface=" + this.bottomSurface + ")";
    }
}
