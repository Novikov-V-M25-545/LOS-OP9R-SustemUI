package com.android.compose.animation.scene.transformation;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SharedElementTransformation implements Transformation {
    public ContentKey elevateInContent;
    public boolean enabled;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements Transformation.Factory {
        public ContentKey elevateInContent;
        public boolean enabled;
        public ElementMatcher matcher;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            boolean z = this.enabled;
            ContentKey contentKey = this.elevateInContent;
            SharedElementTransformation sharedElementTransformation = new SharedElementTransformation();
            sharedElementTransformation.enabled = z;
            sharedElementTransformation.elevateInContent = contentKey;
            VarHandle.storeStoreFence();
            return sharedElementTransformation;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedElementTransformation)) {
            return false;
        }
        SharedElementTransformation sharedElementTransformation = (SharedElementTransformation) obj;
        return this.enabled == sharedElementTransformation.enabled && Intrinsics.areEqual(this.elevateInContent, sharedElementTransformation.elevateInContent);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        ContentKey contentKey = this.elevateInContent;
        return iHashCode + (contentKey == null ? 0 : contentKey.identity.hashCode());
    }

    public final String toString() {
        return "SharedElementTransformation(enabled=" + this.enabled + ", elevateInContent=" + this.elevateInContent + ")";
    }
}
