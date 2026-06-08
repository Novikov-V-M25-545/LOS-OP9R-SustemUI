package com.android.systemui.kairos.util;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PartialNameTag implements NameTag {
    public Function0 name;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ PartialNameTag m2300boximpl(Function0 function0) {
        PartialNameTag partialNameTag = new PartialNameTag();
        partialNameTag.name = function0;
        VarHandle.storeStoreFence();
        return partialNameTag;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PartialNameTag) && Intrinsics.areEqual(this.name, ((PartialNameTag) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return "PartialNameTag(name=" + this.name + ")";
    }
}
