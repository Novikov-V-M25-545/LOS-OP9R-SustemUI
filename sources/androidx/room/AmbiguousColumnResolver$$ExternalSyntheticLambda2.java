package androidx.room;

import androidx.room.AmbiguousColumnResolver;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbiguousColumnResolver$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        List<AmbiguousColumnResolver.Match> list = (List) obj;
        AmbiguousColumnResolver.Solution solution = AmbiguousColumnResolver.Solution.NO_SOLUTION;
        int i = 0;
        int size = 0;
        for (AmbiguousColumnResolver.Match match : list) {
            IntRange intRange = match.resultRange;
            size += ((intRange.last - intRange.first) + 1) - match.resultIndices.size();
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = ((AmbiguousColumnResolver.Match) it.next()).resultRange.first;
        while (it.hasNext()) {
            int i3 = ((AmbiguousColumnResolver.Match) it.next()).resultRange.first;
            if (i2 > i3) {
                i2 = i3;
            }
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = ((AmbiguousColumnResolver.Match) it2.next()).resultRange.last;
        while (it2.hasNext()) {
            int i5 = ((AmbiguousColumnResolver.Match) it2.next()).resultRange.last;
            if (i4 < i5) {
                i4 = i5;
            }
        }
        Iterable intRange2 = new IntRange(i2, i4, 1);
        if (!(intRange2 instanceof Collection) || !((Collection) intRange2).isEmpty()) {
            Iterator it3 = intRange2.iterator();
            int i6 = 0;
            while (((IntProgressionIterator) it3).hasNext) {
                int iNextInt = ((IntIterator) it3).nextInt();
                Iterator it4 = list.iterator();
                int i7 = 0;
                while (true) {
                    if (it4.hasNext()) {
                        IntRange intRange3 = ((AmbiguousColumnResolver.Match) it4.next()).resultRange;
                        if (intRange3.first <= iNextInt && iNextInt <= intRange3.last) {
                            i7++;
                        }
                        if (i7 > 1) {
                            i6++;
                            if (i6 < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                                throw null;
                            }
                        }
                    }
                }
            }
            i = i6;
        }
        AmbiguousColumnResolver.Solution solution2 = new AmbiguousColumnResolver.Solution(list, size, i);
        AmbiguousColumnResolver.Solution solution3 = (AmbiguousColumnResolver.Solution) ref$ObjectRef.element;
        int iCompare = Intrinsics.compare(i, solution3.overlaps);
        if (iCompare == 0) {
            iCompare = Intrinsics.compare(size, solution3.coverageOffset);
        }
        if (iCompare < 0) {
            ref$ObjectRef.element = solution2;
        }
        return Unit.INSTANCE;
    }
}
