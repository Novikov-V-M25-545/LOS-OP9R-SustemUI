package com.android.wm.shell.common;

import android.graphics.Rect;
import android.view.SurfaceControl;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayDragMoveIndicatorSurface {
    public float cornerRadius;
    public SurfaceControl surface;
    public Visibility visibility;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Visibility {
        public static final /* synthetic */ Visibility[] $VALUES;
        public static final Visibility INVISIBLE;
        public static final Visibility TRANSLUCENT;
        public static final Visibility VISIBLE;

        static {
            Visibility visibility = new Visibility("INVISIBLE", 0);
            INVISIBLE = visibility;
            Visibility visibility2 = new Visibility("TRANSLUCENT", 1);
            TRANSLUCENT = visibility2;
            Visibility visibility3 = new Visibility("VISIBLE", 2);
            VISIBLE = visibility3;
            Visibility[] visibilityArr = {visibility, visibility2, visibility3};
            $VALUES = visibilityArr;
            EnumEntriesKt.enumEntries(visibilityArr);
        }

        public static Visibility valueOf(String str) {
            return (Visibility) Enum.valueOf(Visibility.class, str);
        }

        public static Visibility[] values() {
            return (Visibility[]) $VALUES.clone();
        }
    }

    public final void relayout(Rect rect, SurfaceControl.Transaction transaction, Visibility visibility) {
        Visibility visibility2 = this.visibility;
        Visibility visibility3 = Visibility.INVISIBLE;
        if (visibility2 == visibility3 && visibility == visibility3) {
            return;
        }
        this.visibility = visibility;
        SurfaceControl surfaceControl = this.surface;
        if (surfaceControl == null) {
            return;
        }
        transaction.setCornerRadius(surfaceControl, this.cornerRadius).setPosition(surfaceControl, rect.left, rect.top);
        int iOrdinal = this.visibility.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                transaction.setAlpha(surfaceControl, 0.7f);
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                transaction.setAlpha(surfaceControl, 1.0f);
            }
        }
    }
}
