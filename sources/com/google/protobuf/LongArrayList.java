package com.google.protobuf;

import java.util.RandomAccess;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LongArrayList extends AbstractProtobufList implements RandomAccess, PrimitiveNonBoxingCollection {
    public final long[] array;

    public abstract void addLong(long j);

    public abstract void ensureIndexInRange$4(int i);
}
