package kotlin.sequences;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.saveable.SaverKt$$ExternalSyntheticLambda1;
import com.android.systemui.qs.panels.ui.model.TileGridCellKt$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__AppendableKt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SequencesKt extends SequencesKt__SequencesJVMKt {
    public static ConstrainedOnceSequence asSequence(Iterator it) {
        SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 = new SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1(0);
        sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = it;
        VarHandle.storeStoreFence();
        ConstrainedOnceSequence constrainedOnceSequence = new ConstrainedOnceSequence();
        constrainedOnceSequence.sequenceRef = new AtomicReference(sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1);
        VarHandle.storeStoreFence();
        return constrainedOnceSequence;
    }

    public static FilteringSequence filter(Sequence sequence, Function1 function1) {
        return new FilteringSequence(sequence, true, function1);
    }

    public static FilteringSequence filterNot(Sequence sequence, Function1 function1) {
        return new FilteringSequence(sequence, false, function1);
    }

    public static FlatteningSequence flatMap(Sequence sequence, Function1 function1) {
        return new FlatteningSequence(sequence, function1, SequencesKt___SequencesKt$flatMap$2.INSTANCE);
    }

    public static SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 flatMapIndexedIterable(SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1, TileGridCellKt$$ExternalSyntheticLambda0 tileGridCellKt$$ExternalSyntheticLambda0) {
        return SequencesKt__SequenceBuilderKt.sequence(new SequencesKt__SequencesKt$flatMapIndexed$1(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1, tileGridCellKt$$ExternalSyntheticLambda0, SequencesKt___SequencesKt$flatMapIndexed$1.INSTANCE, null));
    }

    public static FlatteningSequence flatMapIterable(CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1, LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinator$$ExternalSyntheticLambda0) {
        return new FlatteningSequence(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1, lockScreenMinimalismCoordinator$$ExternalSyntheticLambda0, SequencesKt___SequencesKt$flatMap$1.INSTANCE);
    }

    public static final FlatteningSequence flatten(Sequence sequence) {
        SequencesKt__SequencesKt$$ExternalSyntheticLambda2 sequencesKt__SequencesKt$$ExternalSyntheticLambda2 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda2();
        if (!(sequence instanceof TransformingSequence)) {
            return new FlatteningSequence(sequence, new SaverKt$$ExternalSyntheticLambda1(), sequencesKt__SequencesKt$$ExternalSyntheticLambda2);
        }
        TransformingSequence transformingSequence = (TransformingSequence) sequence;
        return new FlatteningSequence(transformingSequence.sequence, transformingSequence.transformer, sequencesKt__SequencesKt$$ExternalSyntheticLambda2);
    }

    public static String joinToString$default(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, int i) throws IOException {
        if ((i & 2) != 0) {
            charSequence2 = "";
        }
        String str = (i & 4) == 0 ? ")" : "";
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : sequence) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            StringsKt__AppendableKt.appendElement(sb, obj, null);
        }
        sb.append((CharSequence) str);
        return sb.toString();
    }

    public static FilteringSequence mapNotNull(Sequence sequence, Function1 function1) {
        return filterNot(new TransformingSequence(sequence, function1), new SequencesKt___SequencesKt$$ExternalSyntheticLambda0());
    }

    public static SequencesKt___SequencesKt$sortedWith$1 sortedWith(Sequence sequence, Comparator comparator) {
        SequencesKt___SequencesKt$sortedWith$1 sequencesKt___SequencesKt$sortedWith$1 = new SequencesKt___SequencesKt$sortedWith$1();
        sequencesKt___SequencesKt$sortedWith$1.$this_sortedWith = sequence;
        sequencesKt___SequencesKt$sortedWith$1.$comparator = comparator;
        VarHandle.storeStoreFence();
        return sequencesKt___SequencesKt$sortedWith$1;
    }

    public static Sequence take(Sequence sequence, int i) {
        if (i >= 0) {
            return i == 0 ? EmptySequence.INSTANCE : sequence instanceof DropTakeSequence ? ((DropTakeSequence) sequence).take(i) : new TakeSequence(sequence, i);
        }
        throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero.").toString());
    }

    public static List toList(Sequence sequence) {
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return EmptyList.INSTANCE;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set toSet(Sequence sequence) {
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return EmptySet.INSTANCE;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singleton(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    public static MergingSequence zip(Sequence sequence, Sequence sequence2) {
        SequencesKt___SequencesKt$$ExternalSyntheticLambda1 sequencesKt___SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda1();
        MergingSequence mergingSequence = new MergingSequence();
        mergingSequence.sequence1 = sequence;
        mergingSequence.sequence2 = sequence2;
        mergingSequence.transform = sequencesKt___SequencesKt$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return mergingSequence;
    }
}
