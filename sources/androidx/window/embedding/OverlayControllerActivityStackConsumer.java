package androidx.window.embedding;

import androidx.window.reflection.Consumer2;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OverlayControllerActivityStackConsumer implements Consumer2 {
    public OverlayControllerImpl$$ExternalSyntheticLambda1 block;

    @Override // androidx.window.reflection.Consumer2
    public final void accept(Object obj) {
        this.block.invoke((List) obj);
    }
}
