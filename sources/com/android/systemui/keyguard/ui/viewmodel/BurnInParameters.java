package com.android.systemui.keyguard.ui.viewmodel;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$$ExternalSyntheticLambda1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BurnInParameters {
    public final int minViewY;
    public final int topInset;
    public final Function0 translationX;
    public final Function0 translationY;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.BurnInParameters$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Object invoke() {
            switch (this.$r8$classId) {
            }
            return null;
        }
    }

    public BurnInParameters(int i, int i2, Function0 function0, Function0 function02) {
        this.topInset = i;
        this.minViewY = i2;
        this.translationY = function0;
        this.translationX = function02;
    }

    public static BurnInParameters copy$default(BurnInParameters burnInParameters, int i, int i2, Function0 function0, KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda1, int i3) {
        if ((i3 & 1) != 0) {
            i = burnInParameters.topInset;
        }
        if ((i3 & 2) != 0) {
            i2 = burnInParameters.minViewY;
        }
        if ((i3 & 4) != 0) {
            function0 = burnInParameters.translationY;
        }
        Function0 function02 = keyguardRootViewBinder$$ExternalSyntheticLambda1;
        if ((i3 & 8) != 0) {
            function02 = burnInParameters.translationX;
        }
        burnInParameters.getClass();
        return new BurnInParameters(i, i2, function0, function02);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurnInParameters)) {
            return false;
        }
        BurnInParameters burnInParameters = (BurnInParameters) obj;
        return this.topInset == burnInParameters.topInset && this.minViewY == burnInParameters.minViewY && Intrinsics.areEqual(this.translationY, burnInParameters.translationY) && Intrinsics.areEqual(this.translationX, burnInParameters.translationX);
    }

    public final int hashCode() {
        return this.translationX.hashCode() + ((this.translationY.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.minViewY, Integer.hashCode(this.topInset) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.topInset, this.minViewY, "BurnInParameters(topInset=", ", minViewY=", ", translationY=");
        sbM.append(this.translationY);
        sbM.append(", translationX=");
        sbM.append(this.translationX);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ BurnInParameters(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? Integer.MAX_VALUE : i2, AnonymousClass1.INSTANCE, AnonymousClass1.INSTANCE$1);
    }
}
