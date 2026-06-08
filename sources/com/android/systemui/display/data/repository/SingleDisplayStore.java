package com.android.systemui.display.data.repository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SingleDisplayStore implements PerDisplayStore {
    public final Object defaultDisplay;

    public SingleDisplayStore(Object obj) {
        this.defaultDisplay = obj;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        throw null;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object getDefaultDisplay() {
        throw null;
    }
}
