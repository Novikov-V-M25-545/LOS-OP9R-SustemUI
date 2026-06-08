package com.android.app.displaylib;

import android.view.Display;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface DisplayRepository {
    boolean containsDisplay(int i);

    StateFlow getDefaultDisplayOff();

    Display getDisplay(int i);

    Flow getDisplayAdditionEvent();

    Flow getDisplayChangeEvent();

    StateFlow getDisplayIds();

    Flow getDisplayRemovalEvent();

    StateFlow getDisplays();

    Flow getPendingDisplay();
}
