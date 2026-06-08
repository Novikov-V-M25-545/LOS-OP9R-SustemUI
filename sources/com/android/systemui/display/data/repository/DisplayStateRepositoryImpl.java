package com.android.systemui.display.data.repository;

import android.content.Context;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.display.shared.model.DisplayRotation;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayStateRepositoryImpl implements DisplayStateRepository {
    public Context context;
    public ReadonlyStateFlow currentDisplayInfo;
    public ReadonlyStateFlow currentDisplaySize;
    public ReadonlyStateFlow currentRotation;
    public ReadonlyStateFlow isInRearDisplayMode;
    public ReadonlyStateFlow isLargeScreen;
    public boolean isReverseDefaultRotation;
    public ReadonlyStateFlow isWideScreen;

    public final DisplayRotation rotationToDisplayRotation(int i) {
        if (this.isReverseDefaultRotation) {
            i = (i + 1) % 4;
        }
        if (i == 0) {
            return DisplayRotation.ROTATION_0;
        }
        if (i == 1) {
            return DisplayRotation.ROTATION_90;
        }
        if (i == 2) {
            return DisplayRotation.ROTATION_180;
        }
        if (i == 3) {
            return DisplayRotation.ROTATION_270;
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid DisplayRotation value: "));
    }
}
