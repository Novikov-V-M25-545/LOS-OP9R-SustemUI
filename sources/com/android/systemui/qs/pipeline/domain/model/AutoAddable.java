package com.android.systemui.qs.pipeline.domain.model;

import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface AutoAddable {
    Flow autoAddSignal(int i);

    AutoAddTracking getAutoAddTracking();

    String getDescription();
}
