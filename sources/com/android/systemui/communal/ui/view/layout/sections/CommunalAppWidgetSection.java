package com.android.systemui.communal.ui.view.layout.sections;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.communal.widgets.WidgetInteractionHandler;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetSection {
    public static final Lazy poolSize$delegate;
    public static final Lazy widgetExecutor$delegate;
    public WidgetInteractionHandler interactionHandler;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass36 viewModelFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WidgetAccessibilityDelegate extends View.AccessibilityDelegate {
        public Function0 longClickAction;
        public String longClickLabel;

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), this.longClickLabel.toLowerCase(Locale.ROOT)));
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId()) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            this.longClickAction.invoke();
            return true;
        }
    }

    static {
        final int i = 0;
        poolSize$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (iAvailableProcessors < 2) {
                            iAvailableProcessors = 2;
                        }
                        return Integer.valueOf(iAvailableProcessors);
                    default:
                        Lazy lazy = CommunalAppWidgetSection.poolSize$delegate;
                        return new ThreadPoolExecutor(((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue(), 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                }
            }
        });
        final int i2 = 1;
        widgetExecutor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (iAvailableProcessors < 2) {
                            iAvailableProcessors = 2;
                        }
                        return Integer.valueOf(iAvailableProcessors);
                    default:
                        Lazy lazy = CommunalAppWidgetSection.poolSize$delegate;
                        return new ThreadPoolExecutor(((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue(), 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Widget(boolean r20, kotlin.jvm.functions.Function0 r21, com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent.Widget r22, android.util.SizeF r23, boolean r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection.Widget(boolean, kotlin.jvm.functions.Function0, com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$Widget, android.util.SizeF, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
