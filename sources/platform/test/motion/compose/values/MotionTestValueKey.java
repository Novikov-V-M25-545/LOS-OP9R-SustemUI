package platform.test.motion.compose.values;

import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MotionTestValueKey {
    public final SemanticsPropertyKey semanticsPropertyKey;

    public MotionTestValueKey(String str) {
        this.semanticsPropertyKey = new SemanticsPropertyKey(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionTestValueKey)) {
            return false;
        }
        return Intrinsics.areEqual(this.semanticsPropertyKey, ((MotionTestValueKey) obj).semanticsPropertyKey);
    }

    public final int hashCode() {
        return this.semanticsPropertyKey.hashCode();
    }
}
