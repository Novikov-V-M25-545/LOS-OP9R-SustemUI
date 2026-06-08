package com.android.systemui.kairos.util;

import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FullNameTag implements NameData {
    public final Lazy name;
    public final String operatorName;

    public FullNameTag(Lazy lazy, String str) {
        this.name = lazy;
        this.operatorName = str;
    }

    public final String toString() {
        return "Name(name=" + this.name.getValue() + ", operatorName=" + this.operatorName + ")";
    }
}
