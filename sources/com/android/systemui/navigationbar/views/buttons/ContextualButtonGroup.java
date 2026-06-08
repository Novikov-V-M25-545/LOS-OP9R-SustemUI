package com.android.systemui.navigationbar.views.buttons;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ContextualButtonGroup extends ButtonDispatcher {
    public List mButtonData;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ButtonData {
        public ContextualButton button;
        public boolean markedVisible;
    }

    public final void setButtonVisibility(int i, boolean z) {
        int i2 = 0;
        while (true) {
            if (i2 >= ((ArrayList) this.mButtonData).size()) {
                i2 = -1;
                break;
            } else if (((ButtonData) ((ArrayList) this.mButtonData).get(i2)).button.mId == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            throw new RuntimeException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Cannot find the button id of ", " in context group"));
        }
        setVisibility(4);
        ((ButtonData) ((ArrayList) this.mButtonData).get(i2)).markedVisible = z;
        boolean z2 = false;
        for (int size = ((ArrayList) this.mButtonData).size() - 1; size >= 0; size--) {
            ButtonData buttonData = (ButtonData) ((ArrayList) this.mButtonData).get(size);
            if (z2 || !buttonData.markedVisible) {
                buttonData.button.setVisibility(4);
            } else {
                buttonData.button.setVisibility(0);
                setVisibility(0);
                z2 = true;
            }
        }
        ((ButtonData) ((ArrayList) this.mButtonData).get(i2)).button.getVisibility();
    }
}
