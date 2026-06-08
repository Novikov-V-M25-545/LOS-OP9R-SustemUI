package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import java.lang.invoke.VarHandle;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
import kotlin.sequences.SequencesKt__SequencesKt$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewKt {
    public static final SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 getAllViews(View view) {
        return SequencesKt__SequenceBuilderKt.sequence(new ViewKt$allViews$1(view, null));
    }

    public static final Sequence getAncestors(View view) {
        ViewParent parent = view.getParent();
        ViewKt$ancestors$1 viewKt$ancestors$1 = ViewKt$ancestors$1.INSTANCE;
        if (parent == null) {
            return EmptySequence.INSTANCE;
        }
        SequencesKt__SequencesKt$$ExternalSyntheticLambda0 sequencesKt__SequencesKt$$ExternalSyntheticLambda0 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda0();
        sequencesKt__SequencesKt$$ExternalSyntheticLambda0.f$0 = parent;
        VarHandle.storeStoreFence();
        return new GeneratorSequence(sequencesKt__SequencesKt$$ExternalSyntheticLambda0, viewKt$ancestors$1);
    }
}
