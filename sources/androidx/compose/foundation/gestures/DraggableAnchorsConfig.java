package androidx.compose.foundation.gestures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DraggableAnchorsConfig {
    public List keys;
    public float[] positions;

    public final void at(Object obj, float f) {
        this.keys.add(obj);
        if (this.positions.length < ((ArrayList) this.keys).size()) {
            this.positions = Arrays.copyOf(this.positions, ((ArrayList) this.keys).size() + 2);
        }
        this.positions[((ArrayList) this.keys).size() - 1] = f;
    }
}
