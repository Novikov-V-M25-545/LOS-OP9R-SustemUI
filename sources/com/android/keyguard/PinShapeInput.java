package com.android.keyguard;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PinShapeInput {
    void append();

    void delete();

    View getView();

    void reset();

    void setDrawColor(int i);
}
