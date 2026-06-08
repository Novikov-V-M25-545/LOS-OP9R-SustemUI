package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MapNode implements PullNode {
    public final NameData nameData;
    public final Function3 transform;
    public final PullNode upstream;

    public MapNode(NameData nameData, PullNode pullNode, Function3 function3) {
        this.nameData = nameData;
        this.upstream = pullNode;
        this.transform = function3;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.PullNode
    public final Object getPushEvent(EvalScope evalScope) {
        return this.transform.invoke(evalScope, this.upstream.getPushEvent(evalScope), 0);
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
