package com.android.compose.animation.scene;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Ancestor {
    public ContentKey inContent;
    public SceneTransitionLayoutImpl layoutImpl;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ancestor)) {
            return false;
        }
        Ancestor ancestor = (Ancestor) obj;
        return Intrinsics.areEqual(this.layoutImpl, ancestor.layoutImpl) && Intrinsics.areEqual(this.inContent, ancestor.inContent);
    }

    public final int hashCode() {
        return this.inContent.identity.hashCode() + (this.layoutImpl.hashCode() * 31);
    }

    public final String toString() {
        return "Ancestor(layoutImpl=" + this.layoutImpl + ", inContent=" + this.inContent + ")";
    }
}
