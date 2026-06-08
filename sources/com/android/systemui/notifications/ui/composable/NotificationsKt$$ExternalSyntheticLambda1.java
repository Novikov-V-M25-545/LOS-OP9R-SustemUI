package com.android.systemui.notifications.ui.composable;

import android.graphics.RectF;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ NotificationStackScrollLayout f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationStackScrollLayout notificationStackScrollLayout;
        ContentScope contentScope = this.f$0;
        NotificationStackScrollLayout notificationStackScrollLayout2 = this.f$1;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
        if (NotificationsKt.shouldUseLockscreenStackBounds(contentScope.getLayoutState().getTransitionState())) {
            LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates);
            Rect rectLocalBoundingBoxOf = layoutCoordinatesFindRootCoordinates.localBoundingBoxOf(layoutCoordinates, true);
            float f = rectLocalBoundingBoxOf.left;
            float f2 = rectLocalBoundingBoxOf.top;
            float f3 = rectLocalBoundingBoxOf.right;
            float f4 = rectLocalBoundingBoxOf.bottom;
            if (f == f3 || f2 == f4) {
                new RectF();
                notificationStackScrollLayout = notificationStackScrollLayout2;
            } else {
                long jMo556localToWindowMKHz9U = layoutCoordinatesFindRootCoordinates.mo556localToWindowMKHz9U((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
                long jMo556localToWindowMKHz9U2 = layoutCoordinatesFindRootCoordinates.mo556localToWindowMKHz9U((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
                long jMo556localToWindowMKHz9U3 = layoutCoordinatesFindRootCoordinates.mo556localToWindowMKHz9U((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
                long jMo556localToWindowMKHz9U4 = layoutCoordinatesFindRootCoordinates.mo556localToWindowMKHz9U((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
                int i = (int) (jMo556localToWindowMKHz9U >> 32);
                int i2 = (int) (jMo556localToWindowMKHz9U2 >> 32);
                int i3 = (int) (jMo556localToWindowMKHz9U4 >> 32);
                notificationStackScrollLayout = notificationStackScrollLayout2;
                int i4 = (int) (jMo556localToWindowMKHz9U3 >> 32);
                int i5 = (int) (jMo556localToWindowMKHz9U & 4294967295L);
                int i6 = (int) (jMo556localToWindowMKHz9U2 & 4294967295L);
                int i7 = (int) (jMo556localToWindowMKHz9U4 & 4294967295L);
                int i8 = (int) (jMo556localToWindowMKHz9U3 & 4294967295L);
                new RectF(Math.min(Float.intBitsToFloat(i), Math.min(Float.intBitsToFloat(i2), Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)))), Math.min(Float.intBitsToFloat(i5), Math.min(Float.intBitsToFloat(i6), Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)))), Math.max(Float.intBitsToFloat(i), Math.max(Float.intBitsToFloat(i2), Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)))), Math.max(Float.intBitsToFloat(i5), Math.max(Float.intBitsToFloat(i6), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)))));
            }
            notificationStackScrollLayout.getClass();
            SceneContainerFlag.isUnexpectedlyInLegacyMode();
        }
        return Unit.INSTANCE;
    }
}
