package com.android.systemui.media.remedia.ui.compose;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionDslKt;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Media {
    public static final SceneTransitions Transitions = TransitionDslKt.transitions(new Media$$ExternalSyntheticLambda0(0));

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Elements {
        public static final ElementKey PlayPauseButton = new ElementKey("play_pause", null, null, false, 14, null);
        public static final ElementKey Metadata = new ElementKey("metadata", null, null, false, 14, null);
        public static final ElementKey PrevButton = new ElementKey("prev", null, null, false, 14, null);
        public static final ElementKey NextButton = new ElementKey("next", null, null, false, 14, null);
        public static final ElementKey SeekBarSlider = new ElementKey("seek_bar_slider", null, null, false, 14, null);
        public static final ElementKey OutputSwitcherButton = new ElementKey("output_switcher", null, null, false, 14, null);
        public static final ElementKey mediaCarousel = new ElementKey("media_carousel", null, null, false, 14, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutId {
        public static final /* synthetic */ LayoutId[] $VALUES;
        public static final LayoutId CardForeground;
        public static final LayoutId CardGuts;
        public static final LayoutId CardRevealedContent;

        static {
            LayoutId layoutId = new LayoutId("CardForeground", 0);
            CardForeground = layoutId;
            LayoutId layoutId2 = new LayoutId("CardGuts", 1);
            CardGuts = layoutId2;
            LayoutId layoutId3 = new LayoutId("CardRevealedContent", 2);
            CardRevealedContent = layoutId3;
            LayoutId[] layoutIdArr = {layoutId, layoutId2, layoutId3};
            $VALUES = layoutIdArr;
            EnumEntriesKt.enumEntries(layoutIdArr);
        }

        public static LayoutId valueOf(String str) {
            return (LayoutId) Enum.valueOf(LayoutId.class, str);
        }

        public static LayoutId[] values() {
            return (LayoutId[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Scenes {
        public static final SceneKey Default = new SceneKey("default");
        public static final SceneKey Large = new SceneKey("large");
        public static final SceneKey Compressed = new SceneKey("compressed");
        public static final SceneKey Compact = new SceneKey("compact");
    }

    static {
        SceneTransitions sceneTransitions = SceneTransitions.Empty;
    }
}
