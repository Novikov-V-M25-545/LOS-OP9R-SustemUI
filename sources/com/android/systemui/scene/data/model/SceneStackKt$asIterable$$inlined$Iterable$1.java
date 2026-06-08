package com.android.systemui.scene.data.model;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneStackKt$asIterable$$inlined$Iterable$1 implements Iterable, KMappedMarker {
    public /* synthetic */ SceneStack $this_asIterable$inlined;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return SequencesKt__SequenceBuilderKt.iterator(new SceneStackKt$asIterable$1$1(this.$this_asIterable$inlined, null));
    }
}
