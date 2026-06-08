package kotlin.text;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DelimitedRangesSequence implements Sequence {
    public final Function2 getNextMatch;
    public final CharSequence input;
    public final int limit;

    /* JADX INFO: renamed from: kotlin.text.DelimitedRangesSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public int counter;
        public int currentStartIndex;
        public IntRange nextItem;
        public int nextSearchIndex;
        public int nextState;
        public /* synthetic */ DelimitedRangesSequence this$0;

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void calcNext$3() {
            /*
                r7 = this;
                int r0 = r7.nextSearchIndex
                r1 = 0
                if (r0 >= 0) goto Lb
                r7.nextState = r1
                r0 = 0
                r7.nextItem = r0
                return
            Lb:
                kotlin.text.DelimitedRangesSequence r2 = r7.this$0
                int r3 = r2.limit
                r4 = -1
                r5 = 1
                if (r3 <= 0) goto L1a
                int r6 = r7.counter
                int r6 = r6 + r5
                r7.counter = r6
                if (r6 >= r3) goto L22
            L1a:
                java.lang.CharSequence r2 = r2.input
                int r2 = r2.length()
                if (r0 <= r2) goto L36
            L22:
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                kotlin.text.DelimitedRangesSequence r2 = r7.this$0
                java.lang.CharSequence r2 = r2.input
                int r2 = kotlin.text.StringsKt.getLastIndex(r2)
                r0.<init>(r1, r2, r5)
                r7.nextItem = r0
                r7.nextSearchIndex = r4
                goto L83
            L36:
                kotlin.text.DelimitedRangesSequence r0 = r7.this$0
                kotlin.jvm.functions.Function2 r2 = r0.getNextMatch
                java.lang.CharSequence r0 = r0.input
                int r3 = r7.nextSearchIndex
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r0 = r2.invoke(r0, r3)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L5e
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                kotlin.text.DelimitedRangesSequence r2 = r7.this$0
                java.lang.CharSequence r2 = r2.input
                int r2 = kotlin.text.StringsKt.getLastIndex(r2)
                r0.<init>(r1, r2, r5)
                r7.nextItem = r0
                r7.nextSearchIndex = r4
                goto L83
            L5e:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.currentStartIndex
                kotlin.ranges.IntRange r3 = kotlin.ranges.RangesKt.until(r3, r2)
                r7.nextItem = r3
                int r2 = r2 + r0
                r7.currentStartIndex = r2
                if (r0 != 0) goto L80
                r1 = r5
            L80:
                int r2 = r2 + r1
                r7.nextSearchIndex = r2
            L83:
                r7.nextState = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.DelimitedRangesSequence.AnonymousClass1.calcNext$3():void");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.nextState == -1) {
                calcNext$3();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.nextState == -1) {
                calcNext$3();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public DelimitedRangesSequence(CharSequence charSequence, int i, Function2 function2) {
        this.input = charSequence;
        this.limit = i;
        this.getNextMatch = function2;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.nextState = -1;
        int iCoerceIn = RangesKt.coerceIn(0, 0, this.input.length());
        anonymousClass1.currentStartIndex = iCoerceIn;
        anonymousClass1.nextSearchIndex = iCoerceIn;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
