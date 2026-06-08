package com.android.wm.shell.desktopmode.multidesks.animation;

import android.graphics.Rect;
import android.os.SystemProperties;
import android.view.SurfaceControl;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeskSwitchAnimationUtils {
    public static final boolean DEBUG_ANIMATION;
    public static final DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1 DESK_BOUNDS_FROM_X;
    public static final DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1 DESK_BOUNDS_TO_X;
    public static final PhysicsAnimator.SpringConfig FADE_IN_SPRING_CONFIG;
    public static final float FADE_IN_START_FRACTION;
    public static final PhysicsAnimator.SpringConfig FADE_OUT_SPRING_CONFIG;
    public static final float FADE_OUT_START_FRACTION;
    public static final PhysicsAnimator.SpringConfig LATERAL_MOVEMENT_SPRING_CONFIG;
    public static final long WALLPAPER_TRANSLATION_DURATION;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeskAlphaProperty extends FloatPropertyCompat {
        public final SurfaceControl.Transaction tx;

        public DeskAlphaProperty(SurfaceControl.Transaction transaction) {
            this.tx = transaction;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            DeskOpacityChange deskOpacityChange = (DeskOpacityChange) obj;
            if (deskOpacityChange != null) {
                return deskOpacityChange.alpha;
            }
            return 0.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            DeskOpacityChange deskOpacityChange = (DeskOpacityChange) obj;
            deskOpacityChange.alpha = f;
            Iterator it = deskOpacityChange.leashes.iterator();
            while (it.hasNext()) {
                this.tx.setAlpha((SurfaceControl) it.next(), f);
            }
            this.tx.apply();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeskBoundsChange {
        public Rect fromDeskBounds;
        public Rect toDeskBounds;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeskOpacityChange {
        public float alpha;
        public final List leashes;

        public DeskOpacityChange(List list, float f) {
            this.leashes = list;
            this.alpha = f;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1] */
    static {
        DeskSwitchAnimationUtils deskSwitchAnimationUtils = new DeskSwitchAnimationUtils();
        LATERAL_MOVEMENT_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(deskSwitchAnimationUtils.propertyValue("lateral_stiffness", 1000.0f, 800.0f), deskSwitchAnimationUtils.propertyValue("lateral_damping_ratio", 1.0f, 1.0f));
        FADE_OUT_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(deskSwitchAnimationUtils.propertyValue("fade_out_stiffness", 1000.0f, 3800.0f), deskSwitchAnimationUtils.propertyValue("fade_out_damping_ratio", 1.0f, 1.0f));
        FADE_OUT_START_FRACTION = deskSwitchAnimationUtils.propertyValue("fade_out_start_fraction", 1.0f, 0.1f);
        deskSwitchAnimationUtils.propertyValue("fade_out_start_fraction", 1.0f, 0.1f);
        FADE_IN_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(deskSwitchAnimationUtils.propertyValue("fade_in_stiffness", 1000.0f, 800.0f), deskSwitchAnimationUtils.propertyValue("fade_in_damping_ratio", 1.0f, 1.0f));
        FADE_IN_START_FRACTION = deskSwitchAnimationUtils.propertyValue("fade_in_start_fraction", 1.0f, 0.4f);
        deskSwitchAnimationUtils.propertyValue("fade_in_start_fraction", 1.0f, 0.1f);
        WALLPAPER_TRANSLATION_DURATION = deskSwitchAnimationUtils.propertyValue("wallpaper_translation_duration", 1L, 250L);
        DEBUG_ANIMATION = SystemProperties.getBoolean("persist.wm.debug.desktop_transitions.desk_switch.debug_animation_steps", false);
        final int i = 1;
        DESK_BOUNDS_FROM_X = new FloatPropertyCompat() { // from class: com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                Rect rect;
                Rect rect2;
                switch (i) {
                    case 0:
                        DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange = (DeskSwitchAnimationUtils.DeskBoundsChange) obj;
                        if (deskBoundsChange == null || (rect = deskBoundsChange.toDeskBounds) == null) {
                            return -3.4028235E38f;
                        }
                        return rect.left;
                    default:
                        DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange2 = (DeskSwitchAnimationUtils.DeskBoundsChange) obj;
                        if (deskBoundsChange2 == null || (rect2 = deskBoundsChange2.fromDeskBounds) == null) {
                            return -3.4028235E38f;
                        }
                        return rect2.left;
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        Rect rect = ((DeskSwitchAnimationUtils.DeskBoundsChange) obj).toDeskBounds;
                        rect.offsetTo((int) f, rect.top);
                        break;
                    default:
                        Rect rect2 = ((DeskSwitchAnimationUtils.DeskBoundsChange) obj).fromDeskBounds;
                        rect2.offsetTo((int) f, rect2.top);
                        break;
                }
            }
        };
        final int i2 = 0;
        DESK_BOUNDS_TO_X = new FloatPropertyCompat() { // from class: com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                Rect rect;
                Rect rect2;
                switch (i2) {
                    case 0:
                        DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange = (DeskSwitchAnimationUtils.DeskBoundsChange) obj;
                        if (deskBoundsChange == null || (rect = deskBoundsChange.toDeskBounds) == null) {
                            return -3.4028235E38f;
                        }
                        return rect.left;
                    default:
                        DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange2 = (DeskSwitchAnimationUtils.DeskBoundsChange) obj;
                        if (deskBoundsChange2 == null || (rect2 = deskBoundsChange2.fromDeskBounds) == null) {
                            return -3.4028235E38f;
                        }
                        return rect2.left;
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        Rect rect = ((DeskSwitchAnimationUtils.DeskBoundsChange) obj).toDeskBounds;
                        rect.offsetTo((int) f, rect.top);
                        break;
                    default:
                        Rect rect2 = ((DeskSwitchAnimationUtils.DeskBoundsChange) obj).fromDeskBounds;
                        rect2.offsetTo((int) f, rect2.top);
                        break;
                }
            }
        };
    }

    public final float propertyValue(String str, float f, float f2) {
        return SystemProperties.getInt(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("persist.wm.debug.desktop_transitions.desk_switch.", str), (int) (f2 * f)) / f;
    }

    public final long propertyValue(String str, long j, long j2) {
        return SystemProperties.getLong(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("persist.wm.debug.desktop_transitions.desk_switch.", str), j2 * j) / j;
    }

    public static /* synthetic */ void getSYSTEM_PROPERTIES_GROUP$annotations() {
    }
}
