package com.android.systemui.statusbar.notification.shelf;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShelfIconContainer extends NotificationIconContainer {
    public boolean alignToEnd;

    public NotificationShelfIconContainer(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.android.systemui.statusbar.phone.NotificationIconContainer
    public final float getLeftBound() {
        if (!(this.alignToEnd ^ isLayoutRtl())) {
            return getActualPaddingStart();
        }
        return getActualPaddingStart() + Math.max(getWidth() - getActualWidth(), 0);
    }

    @Override // com.android.systemui.statusbar.phone.NotificationIconContainer
    public float getRightBound() {
        float actualWidth;
        float actualPaddingEnd;
        if (this.alignToEnd ^ isLayoutRtl()) {
            actualWidth = getWidth();
            actualPaddingEnd = getActualPaddingEnd();
        } else {
            actualWidth = getActualWidth();
            actualPaddingEnd = getActualPaddingEnd();
        }
        return actualWidth - actualPaddingEnd;
    }

    @Override // com.android.systemui.statusbar.phone.NotificationIconContainer
    public final float getRtlIconTranslationX(NotificationIconContainer.IconState iconState, View view) {
        float actualWidth;
        int width;
        if (!isLayoutRtl()) {
            return iconState.mXTranslation;
        }
        if (this.alignToEnd ^ isLayoutRtl()) {
            actualWidth = ((getWidth() * 2) - getActualWidth()) - iconState.mXTranslation;
            width = view.getWidth();
        } else {
            actualWidth = getActualWidth() - iconState.mXTranslation;
            width = view.getWidth();
        }
        return actualWidth - width;
    }

    public /* synthetic */ NotificationShelfIconContainer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public NotificationShelfIconContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static /* synthetic */ void isAlignedToRight$annotations() {
    }
}
