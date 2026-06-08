package com.android.systemui.qs.panels.shared.model;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceBuilderIterator;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TileRowKt {

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.shared.model.TileRowKt$splitInRowsSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ int $columns;
        final /* synthetic */ List $tiles;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, List list, Continuation continuation) {
            super(continuation);
            this.$columns = i;
            this.$tiles = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$columns, this.$tiles, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceBuilderIterator) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TileRow tileRow;
            Iterator it;
            SequenceBuilderIterator sequenceBuilderIterator = (SequenceBuilderIterator) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = this.$columns;
                tileRow = new TileRow();
                tileRow.columns = i2;
                tileRow.availableColumns = i2;
                tileRow._tiles = new ArrayList();
                VarHandle.storeStoreFence();
                it = this.$tiles.iterator();
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                SizedTile sizedTile = (SizedTile) this.L$3;
                it = (Iterator) this.L$2;
                tileRow = (TileRow) this.L$1;
                ResultKt.throwOnFailure(obj);
                tileRow._tiles.clear();
                int i3 = tileRow.columns;
                tileRow.availableColumns = i3;
                if (i3 - sizedTile.getWidth() >= 0) {
                    tileRow._tiles.add(sizedTile);
                    tileRow.availableColumns -= sizedTile.getWidth();
                }
            }
            while (it.hasNext()) {
                SizedTile sizedTile2 = (SizedTile) it.next();
                if (sizedTile2.getWidth() > this.$columns) {
                    throw new IllegalStateException("Check failed.");
                }
                if (tileRow.availableColumns - sizedTile2.getWidth() < 0) {
                    List list = CollectionsKt.toList(tileRow._tiles);
                    this.L$0 = sequenceBuilderIterator;
                    this.L$1 = tileRow;
                    this.L$2 = it;
                    this.L$3 = sizedTile2;
                    this.label = 1;
                    sequenceBuilderIterator.yield(list, this);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return coroutineSingletons;
                }
                tileRow._tiles.add(sizedTile2);
                tileRow.availableColumns -= sizedTile2.getWidth();
            }
            if (!CollectionsKt.toList(tileRow._tiles).isEmpty()) {
                List list2 = CollectionsKt.toList(tileRow._tiles);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                sequenceBuilderIterator.yield(list2, this);
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return coroutineSingletons;
            }
            return Unit.INSTANCE;
        }
    }

    public static final SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 splitInRowsSequence(int i, List list) {
        return SequencesKt__SequenceBuilderKt.sequence(new AnonymousClass1(i, list, null));
    }
}
