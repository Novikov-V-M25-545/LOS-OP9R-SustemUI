package com.android.systemui.biometrics.ui;

import android.graphics.Rect;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricPromptLayoutState {
    public BiometricPromptView activeView;
    public Rect guidelineBounds;
    public boolean hideSensorIcon;
    public Rect iconPosition;
    public Pair iconSize;
    public PromptPosition position;
    public PromptSize size;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricPromptLayoutState)) {
            return false;
        }
        BiometricPromptLayoutState biometricPromptLayoutState = (BiometricPromptLayoutState) obj;
        return this.activeView == biometricPromptLayoutState.activeView && this.position == biometricPromptLayoutState.position && this.size == biometricPromptLayoutState.size && this.hideSensorIcon == biometricPromptLayoutState.hideSensorIcon && Intrinsics.areEqual(this.guidelineBounds, biometricPromptLayoutState.guidelineBounds) && Intrinsics.areEqual(this.iconPosition, biometricPromptLayoutState.iconPosition) && Intrinsics.areEqual(this.iconSize, biometricPromptLayoutState.iconSize);
    }

    public final int hashCode() {
        return this.iconSize.hashCode() + ((this.iconPosition.hashCode() + ((this.guidelineBounds.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((this.size.hashCode() + ((this.position.hashCode() + (this.activeView.hashCode() * 31)) * 31)) * 31, 31, this.hideSensorIcon)) * 31)) * 31);
    }

    public final String toString() {
        return "BiometricPromptLayoutState(activeView=" + this.activeView + ", position=" + this.position + ", size=" + this.size + ", hideSensorIcon=" + this.hideSensorIcon + ", guidelineBounds=" + this.guidelineBounds + ", iconPosition=" + this.iconPosition + ", iconSize=" + this.iconSize + ")";
    }
}
