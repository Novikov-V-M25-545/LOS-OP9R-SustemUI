package com.android.mechanics.spec.builder;

import androidx.collection.MutableLongList;
import androidx.collection.internal.RuntimeHelpersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MutablePlacementList {
    /* JADX INFO: renamed from: last-vzYMgls, reason: not valid java name */
    public static final long m895lastvzYMgls(MutableLongList mutableLongList) {
        int i = mutableLongList._size;
        if (i == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("LongList is empty.");
            throw null;
        }
        long j = mutableLongList.content[i - 1];
        EffectPlacement.m884constructorimpl(j);
        return j;
    }
}
