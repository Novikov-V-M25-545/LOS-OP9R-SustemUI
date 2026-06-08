package androidx.compose.ui.node;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.layout.Ruler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RulerTrackingMap {
    public MutableScatterSet layoutNodes;
    public final MutableScatterSet newRulers;
    public int size;
    public Ruler[] rulers = new Ruler[32];
    public float[] values = new float[32];
    public byte[] accessFlags = new byte[32];

    public RulerTrackingMap() {
        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
        this.layoutNodes = new MutableScatterSet();
        this.newRulers = new MutableScatterSet();
    }
}
