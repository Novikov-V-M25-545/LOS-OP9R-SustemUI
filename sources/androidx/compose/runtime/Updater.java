package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Updater {
    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m327setimpl(Composer composer, Object obj, Function2 function2) {
        if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), obj)) {
            composer.updateRememberedValue(obj);
            composer.apply(obj, function2);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Updater) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "Updater(composer=null)";
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Composer m326constructorimpl(Composer composer) {
        return composer;
    }
}
