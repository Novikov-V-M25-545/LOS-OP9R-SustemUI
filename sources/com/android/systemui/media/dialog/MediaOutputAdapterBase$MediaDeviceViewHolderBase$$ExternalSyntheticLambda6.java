package com.android.systemui.media.dialog;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda6 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((Boolean) ((MediaItem) obj).mMediaDeviceOptional.map(new MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda7()).orElse(Boolean.FALSE)).booleanValue();
    }
}
