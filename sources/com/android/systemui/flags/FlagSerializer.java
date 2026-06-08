package com.android.systemui.flags;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FlagSerializer {
    public final Function2 getter;
    public final Function3 setter;
    public final String type;

    public FlagSerializer(String str, Function3 function3, Function2 function2) {
        this.type = str;
        this.setter = function3;
        this.getter = function2;
    }
}
