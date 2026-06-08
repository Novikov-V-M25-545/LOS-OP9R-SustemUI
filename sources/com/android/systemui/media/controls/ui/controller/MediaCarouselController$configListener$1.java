package com.android.systemui.media.controls.ui.controller;

import android.content.res.Configuration;
import android.view.ViewGroup;
import com.android.systemui.media.controls.ui.view.MediaScrollView;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$configListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ MediaCarouselController this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if (configuration == null) {
            return;
        }
        MediaCarouselController mediaCarouselController = this.this$0;
        int width = 0;
        ?? r1 = configuration.getLayoutDirection() != 1 ? 0 : 1;
        if (r1 != mediaCarouselController.isRtl) {
            mediaCarouselController.isRtl = r1;
            mediaCarouselController.mediaFrame.setLayoutDirection(r1);
            MediaScrollView mediaScrollView = mediaCarouselController.mediaCarouselScrollHandler.scrollView;
            if (mediaScrollView.isLayoutRtl()) {
                ViewGroup viewGroup = mediaScrollView.contentContainer;
                if (viewGroup == null) {
                    viewGroup = null;
                }
                width = viewGroup.getWidth() - mediaScrollView.getWidth();
            }
            mediaScrollView.setScrollX(width);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        MediaCarouselController mediaCarouselController = this.this$0;
        MediaCarouselController.access$updatePlayers(mediaCarouselController, true);
        mediaCarouselController.inflateSettingsButton();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        MediaCarouselController mediaCarouselController = this.this$0;
        if (Intrinsics.areEqual(mediaCarouselController.carouselLocale, mediaCarouselController.context.getResources().getConfiguration().getLocales().get(0))) {
            return;
        }
        mediaCarouselController.carouselLocale = mediaCarouselController.context.getResources().getConfiguration().getLocales().get(0);
        MediaCarouselController.access$updatePlayers(mediaCarouselController, true);
        mediaCarouselController.inflateSettingsButton();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        MediaCarouselController mediaCarouselController = this.this$0;
        MediaCarouselController.access$updatePlayers(mediaCarouselController, false);
        mediaCarouselController.inflateSettingsButton();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        MediaCarouselController mediaCarouselController = this.this$0;
        MediaCarouselController.access$updatePlayers(mediaCarouselController, false);
        mediaCarouselController.inflateSettingsButton();
    }
}
