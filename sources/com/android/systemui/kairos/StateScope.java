package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface StateScope extends TransactionScope {
    StateInit holdStateDeferred(Events events, DeferredValue deferredValue, NameData nameData);
}
