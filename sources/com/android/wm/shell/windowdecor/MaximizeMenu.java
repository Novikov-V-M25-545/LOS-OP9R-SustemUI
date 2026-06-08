package com.android.wm.shell.windowdecor;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.util.Property;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.TextView;
import android.window.InputTransferToken;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.ColorKt;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewHostViewContainer;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MaximizeMenu {
    public float cornerRadius;
    public Context decorWindowContext;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public DisplayController displayController;
    public SurfaceControl leash;
    public AdditionalViewHostViewContainer maximizeMenu;
    public MaximizeMenuView maximizeMenuView;
    public int menuPadding;
    public Point menuPosition;
    public Function2 positionSupplier;
    public RootTaskDisplayAreaOrganizer rootTdaOrganizer;
    public SyncTransactionQueue syncQueue;
    public ActivityManager.RunningTaskInfo taskInfo;
    public Supplier transactionSupplier;
    public SurfaceControlViewHost viewHost;
    public WindowDecorationActions windowDecorationActions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MaximizeMenuView implements View.OnClickListener, View.OnTouchListener {
        public View container;
        public DecorThemeUtil decorThemeUtil;
        public DesktopModeUiEventLogger desktopModeUiEventLogger;
        public int fillRadius;
        public Rect hoverTempRect;
        public Rect immersiveFillPaddingRect;
        public Button immersiveToggleButton;
        public TextView immersiveToggleButtonText;
        public DesktopModeEventLogger$Companion$InputMethod lastInputMethod;
        public Rect maximizeFillPaddingRect;
        public Rect maximizeRestoreFillPaddingRect;
        public AnimatorSet menuAnimatorSet;
        public int menuPadding;
        public Function0 onMaximizeMenuClickedListener;
        public Function1 onMenuHoverListener;
        public Function0 onOutsideTouchListener;
        public int outlineRadius;
        public int outlineStroke;
        public CaptionMenuLayout rootView;
        public Button sizeToggleButton;
        public TextView sizeToggleButtonText;
        public SizeToggleDirection sizeToggleDirection;
        public View snapButtonsLayout;
        public Button snapLeftButton;
        public Button snapRightButton;
        public TextView snapWindowText;
        public MenuStyle style;
        public ActivityManager.RunningTaskInfo taskInfo;
        public WindowDecorationActions windowDecorationActions;

        /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.MaximizeMenu$MaximizeMenuView$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements View.OnTouchListener {
            public /* synthetic */ MaximizeMenuView this$0;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 4) {
                    return true;
                }
                Function0 function0 = this.this$0.onOutsideTouchListener;
                if (function0 == null) {
                    return false;
                }
                function0.invoke();
                return false;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class ImmersiveConfig {

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class Hidden extends ImmersiveConfig {
                public static final Hidden INSTANCE = new Hidden();

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof Hidden);
                }

                public final int hashCode() {
                    return -654586471;
                }

                public final String toString() {
                    return "Hidden";
                }
            }

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class Visible extends ImmersiveConfig {
                public ImmersiveToggleDirection direction;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Visible) && this.direction == ((Visible) obj).direction;
                }

                public final int hashCode() {
                    return this.direction.hashCode();
                }

                public final String toString() {
                    return "Visible(direction=" + this.direction + ")";
                }
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ImmersiveToggleDirection {
            public static final /* synthetic */ ImmersiveToggleDirection[] $VALUES;
            public static final ImmersiveToggleDirection ENTER;
            public static final ImmersiveToggleDirection EXIT;

            static {
                ImmersiveToggleDirection immersiveToggleDirection = new ImmersiveToggleDirection("ENTER", 0);
                ENTER = immersiveToggleDirection;
                ImmersiveToggleDirection immersiveToggleDirection2 = new ImmersiveToggleDirection("EXIT", 1);
                EXIT = immersiveToggleDirection2;
                ImmersiveToggleDirection[] immersiveToggleDirectionArr = {immersiveToggleDirection, immersiveToggleDirection2};
                $VALUES = immersiveToggleDirectionArr;
                EnumEntriesKt.enumEntries(immersiveToggleDirectionArr);
            }

            public static ImmersiveToggleDirection valueOf(String str) {
                return (ImmersiveToggleDirection) Enum.valueOf(ImmersiveToggleDirection.class, str);
            }

            public static ImmersiveToggleDirection[] values() {
                return (ImmersiveToggleDirection[]) $VALUES.clone();
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class MenuStyle {
            public int backgroundColor;
            public ImmersiveOption immersiveOption;
            public MaximizeOption maximizeOption;
            public SnapOptions snapOptions;
            public int textColor;

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class ImmersiveOption {
                public StateListDrawable drawable;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof ImmersiveOption) && Intrinsics.areEqual(this.drawable, ((ImmersiveOption) obj).drawable);
                }

                public final int hashCode() {
                    return this.drawable.hashCode();
                }

                public final String toString() {
                    return "ImmersiveOption(drawable=" + this.drawable + ")";
                }
            }

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class MaximizeOption {
                public StateListDrawable drawable;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MaximizeOption) && Intrinsics.areEqual(this.drawable, ((MaximizeOption) obj).drawable);
                }

                public final int hashCode() {
                    return this.drawable.hashCode();
                }

                public final String toString() {
                    return "MaximizeOption(drawable=" + this.drawable + ")";
                }
            }

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class SnapOptions {
                public int activeBackgroundColor;
                public int activeSnapSideColor;
                public int activeStrokeColor;
                public int inactiveBackgroundColor;
                public int inactiveSnapSideColor;
                public int inactiveStrokeColor;
                public int semiActiveSnapSideColor;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof SnapOptions)) {
                        return false;
                    }
                    SnapOptions snapOptions = (SnapOptions) obj;
                    return this.inactiveSnapSideColor == snapOptions.inactiveSnapSideColor && this.semiActiveSnapSideColor == snapOptions.semiActiveSnapSideColor && this.activeSnapSideColor == snapOptions.activeSnapSideColor && this.inactiveStrokeColor == snapOptions.inactiveStrokeColor && this.activeStrokeColor == snapOptions.activeStrokeColor && this.inactiveBackgroundColor == snapOptions.inactiveBackgroundColor && this.activeBackgroundColor == snapOptions.activeBackgroundColor;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.activeBackgroundColor) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.inactiveBackgroundColor, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.activeStrokeColor, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.inactiveStrokeColor, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.activeSnapSideColor, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.semiActiveSnapSideColor, Integer.hashCode(this.inactiveSnapSideColor) * 31, 31), 31), 31), 31), 31);
                }

                public final String toString() {
                    int i = this.inactiveSnapSideColor;
                    int i2 = this.semiActiveSnapSideColor;
                    int i3 = this.activeSnapSideColor;
                    int i4 = this.inactiveStrokeColor;
                    int i5 = this.activeStrokeColor;
                    int i6 = this.inactiveBackgroundColor;
                    int i7 = this.activeBackgroundColor;
                    StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "SnapOptions(inactiveSnapSideColor=", ", semiActiveSnapSideColor=", ", activeSnapSideColor=");
                    ViewPager$$ExternalSyntheticOutline0.m(sbM, i3, ", inactiveStrokeColor=", i4, ", activeStrokeColor=");
                    ViewPager$$ExternalSyntheticOutline0.m(sbM, i5, ", inactiveBackgroundColor=", i6, ", activeBackgroundColor=");
                    return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, i7, ")");
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MenuStyle)) {
                    return false;
                }
                MenuStyle menuStyle = (MenuStyle) obj;
                return this.backgroundColor == menuStyle.backgroundColor && this.textColor == menuStyle.textColor && Intrinsics.areEqual(this.maximizeOption, menuStyle.maximizeOption) && Intrinsics.areEqual(this.immersiveOption, menuStyle.immersiveOption) && Intrinsics.areEqual(this.snapOptions, menuStyle.snapOptions);
            }

            public final int hashCode() {
                return this.snapOptions.hashCode() + ((this.immersiveOption.drawable.hashCode() + ((this.maximizeOption.drawable.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.textColor, Integer.hashCode(this.backgroundColor) * 31, 31)) * 31)) * 31);
            }

            public final String toString() {
                int i = this.backgroundColor;
                int i2 = this.textColor;
                MaximizeOption maximizeOption = this.maximizeOption;
                ImmersiveOption immersiveOption = this.immersiveOption;
                SnapOptions snapOptions = this.snapOptions;
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "MenuStyle(backgroundColor=", ", textColor=", ", maximizeOption=");
                sbM.append(maximizeOption);
                sbM.append(", immersiveOption=");
                sbM.append(immersiveOption);
                sbM.append(", snapOptions=");
                sbM.append(snapOptions);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class SizeToggleDirection {
            public static final /* synthetic */ SizeToggleDirection[] $VALUES;
            public static final SizeToggleDirection MAXIMIZE;
            public static final SizeToggleDirection RESTORE;

            static {
                SizeToggleDirection sizeToggleDirection = new SizeToggleDirection("MAXIMIZE", 0);
                MAXIMIZE = sizeToggleDirection;
                SizeToggleDirection sizeToggleDirection2 = new SizeToggleDirection("RESTORE", 1);
                RESTORE = sizeToggleDirection2;
                SizeToggleDirection[] sizeToggleDirectionArr = {sizeToggleDirection, sizeToggleDirection2};
                $VALUES = sizeToggleDirectionArr;
                EnumEntriesKt.enumEntries(sizeToggleDirectionArr);
            }

            public static SizeToggleDirection valueOf(String str) {
                return (SizeToggleDirection) Enum.valueOf(SizeToggleDirection.class, str);
            }

            public static SizeToggleDirection[] values() {
                return (SizeToggleDirection[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class SnapToHalfSelection {
            public static final /* synthetic */ SnapToHalfSelection[] $VALUES;
            public static final SnapToHalfSelection LEFT;
            public static final SnapToHalfSelection NONE;
            public static final SnapToHalfSelection RIGHT;

            static {
                SnapToHalfSelection snapToHalfSelection = new SnapToHalfSelection("NONE", 0);
                NONE = snapToHalfSelection;
                SnapToHalfSelection snapToHalfSelection2 = new SnapToHalfSelection("LEFT", 1);
                LEFT = snapToHalfSelection2;
                SnapToHalfSelection snapToHalfSelection3 = new SnapToHalfSelection("RIGHT", 2);
                RIGHT = snapToHalfSelection3;
                SnapToHalfSelection[] snapToHalfSelectionArr = {snapToHalfSelection, snapToHalfSelection2, snapToHalfSelection3};
                $VALUES = snapToHalfSelectionArr;
                EnumEntriesKt.enumEntries(snapToHalfSelectionArr);
            }

            public static SnapToHalfSelection valueOf(String str) {
                return (SnapToHalfSelection) Enum.valueOf(SnapToHalfSelection.class, str);
            }

            public static SnapToHalfSelection[] values() {
                return (SnapToHalfSelection[]) $VALUES.clone();
            }
        }

        public final void activateSnapOption(boolean z) {
            View view = this.snapButtonsLayout;
            view.setBackgroundResource(R.drawable.desktop_mode_maximize_menu_layout_background_on_hover);
            GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
            MenuStyle menuStyle = this.style;
            if (menuStyle == null) {
                menuStyle = null;
            }
            gradientDrawable.setColor(menuStyle.snapOptions.activeBackgroundColor);
            int i = this.outlineStroke;
            MenuStyle menuStyle2 = this.style;
            if (menuStyle2 == null) {
                menuStyle2 = null;
            }
            gradientDrawable.setStroke(i, menuStyle2.snapOptions.activeStrokeColor);
            if (z) {
                Drawable background = this.snapLeftButton.getBackground();
                MenuStyle menuStyle3 = this.style;
                if (menuStyle3 == null) {
                    menuStyle3 = null;
                }
                background.setTint(menuStyle3.snapOptions.activeSnapSideColor);
                Drawable background2 = this.snapRightButton.getBackground();
                MenuStyle menuStyle4 = this.style;
                background2.setTint((menuStyle4 != null ? menuStyle4 : null).snapOptions.semiActiveSnapSideColor);
                return;
            }
            Drawable background3 = this.snapRightButton.getBackground();
            MenuStyle menuStyle5 = this.style;
            if (menuStyle5 == null) {
                menuStyle5 = null;
            }
            background3.setTint(menuStyle5.snapOptions.activeSnapSideColor);
            Drawable background4 = this.snapLeftButton.getBackground();
            MenuStyle menuStyle6 = this.style;
            background4.setTint((menuStyle6 != null ? menuStyle6 : null).snapOptions.semiActiveSnapSideColor);
        }

        public final LayerDrawable createMaximizeOrImmersiveButtonDrawable(int i, int i2, int i3, Integer num, Rect rect) {
            ArrayList arrayList = new ArrayList();
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            float[] fArr = new float[8];
            for (int i4 = 0; i4 < 8; i4++) {
                fArr[i4] = this.outlineRadius;
            }
            shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(i);
            shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
            arrayList.add(shapeDrawable);
            if (num != null) {
                int iIntValue = num.intValue();
                ShapeDrawable shapeDrawable2 = new ShapeDrawable();
                float[] fArr2 = new float[8];
                for (int i5 = 0; i5 < 8; i5++) {
                    fArr2[i5] = this.outlineRadius;
                }
                shapeDrawable2.setShape(new RoundRectShape(fArr2, null, null));
                shapeDrawable2.getPaint().setColor(iIntValue);
                shapeDrawable2.getPaint().setStyle(Paint.Style.FILL);
                arrayList.add(shapeDrawable2);
            }
            ShapeDrawable shapeDrawable3 = new ShapeDrawable();
            float[] fArr3 = new float[8];
            for (int i6 = 0; i6 < 8; i6++) {
                fArr3[i6] = this.outlineRadius;
            }
            shapeDrawable3.setShape(new RoundRectShape(fArr3, null, null));
            shapeDrawable3.getPaint().setColor(i3);
            shapeDrawable3.getPaint().setStyle(Paint.Style.FILL);
            arrayList.add(shapeDrawable3);
            ShapeDrawable shapeDrawable4 = new ShapeDrawable();
            float[] fArr4 = new float[8];
            for (int i7 = 0; i7 < 8; i7++) {
                fArr4[i7] = this.fillRadius;
            }
            shapeDrawable4.setShape(new RoundRectShape(fArr4, null, null));
            shapeDrawable4.getPaint().setColor(i2);
            shapeDrawable4.getPaint().setStyle(Paint.Style.FILL);
            arrayList.add(shapeDrawable4);
            LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            if (numberOfLayers == 3) {
                int i8 = this.outlineStroke;
                layerDrawable.setLayerInset(1, i8, i8, i8, i8);
                layerDrawable.setLayerInset(2, rect.left, rect.top, rect.right, rect.bottom);
                return layerDrawable;
            }
            if (numberOfLayers != 4) {
                throw new IllegalStateException(("Unexpected number of layers: " + layerDrawable.getNumberOfLayers()).toString());
            }
            int[] iArr = {1, 2};
            int i9 = this.outlineStroke;
            for (int i10 = 0; i10 < 2; i10++) {
                layerDrawable.setLayerInset(iArr[i10], i9, i9, i9, i9);
            }
            layerDrawable.setLayerInset(3, rect.left, rect.top, rect.right, rect.bottom);
            return layerDrawable;
        }

        public final StateListDrawable createMaximizeOrImmersiveDrawable(int i, ColorScheme colorScheme, Rect rect) {
            long j = colorScheme.primary;
            int iM445toArgb8_81llA = ColorKt.m445toArgb8_81llA(j);
            LayerDrawable layerDrawableCreateMaximizeOrImmersiveButtonDrawable = createMaximizeOrImmersiveButtonDrawable(iM445toArgb8_81llA, iM445toArgb8_81llA, ThemeUtilsKt.withAlpha(ColorKt.m445toArgb8_81llA(j), 31), Integer.valueOf(i), rect);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_focused}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_hovered}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            int[] iArr = StateSet.WILD_CARD;
            long j2 = colorScheme.outlineVariant;
            stateListDrawable.addState(iArr, createMaximizeOrImmersiveButtonDrawable(ThemeUtilsKt.withAlpha(ColorKt.m445toArgb8_81llA(j2), 153), ColorKt.m445toArgb8_81llA(j2), ColorKt.m445toArgb8_81llA(colorScheme.surfaceContainerLow), null, rect));
            return stateListDrawable;
        }

        public final int measureHeight() {
            this.rootView.measure(0, 0);
            return this.rootView.getMeasuredHeight();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int id = view.getId();
            if (id == R.id.maximize_menu_immersive_toggle_button) {
                WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions).onImmersiveOrRestore(runningTaskInfo != null ? runningTaskInfo : null);
            } else if (id == R.id.maximize_menu_size_toggle_button) {
                WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
                ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions2).onMaximizeOrRestore((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.MAXIMIZE_MENU, this.lastInputMethod);
            } else if (id == R.id.maximize_menu_snap_right_button) {
                WindowDecorationActions windowDecorationActions3 = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo3 = this.taskInfo;
                ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions3).onRightSnap((runningTaskInfo3 != null ? runningTaskInfo3 : null).taskId, this.lastInputMethod);
            } else if (id == R.id.maximize_menu_snap_left_button) {
                WindowDecorationActions windowDecorationActions4 = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo4 = this.taskInfo;
                ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions4).onLeftSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, this.lastInputMethod);
            }
            Function0 function0 = this.onMaximizeMenuClickedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod;
            if (motionEvent == null) {
                desktopModeEventLogger$Companion$InputMethod = DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
            } else {
                int toolType = motionEvent.getToolType(motionEvent.findPointerIndex(motionEvent.getPointerId(0)));
                desktopModeEventLogger$Companion$InputMethod = toolType == 2 ? DesktopModeEventLogger$Companion$InputMethod.STYLUS : toolType == 3 ? DesktopModeEventLogger$Companion$InputMethod.MOUSE : (toolType == 1 && motionEvent.getSource() == 8194) ? DesktopModeEventLogger$Companion$InputMethod.TOUCHPAD : (toolType == 1 && motionEvent.getSource() == 4098) ? DesktopModeEventLogger$Companion$InputMethod.TOUCH : DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
            }
            this.lastInputMethod = desktopModeEventLogger$Companion$InputMethod;
            return false;
        }

        public final void updateSplitSnapSelection(SnapToHalfSelection snapToHalfSelection) {
            int iOrdinal = snapToHalfSelection.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    activateSnapOption(true);
                    return;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    activateSnapOption(false);
                    return;
                }
            }
            int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_selected}, new int[0]};
            MenuStyle menuStyle = this.style;
            int i = (menuStyle == null ? null : menuStyle).snapOptions.activeSnapSideColor;
            int i2 = (menuStyle == null ? null : menuStyle).snapOptions.activeSnapSideColor;
            int i3 = (menuStyle == null ? null : menuStyle).snapOptions.activeSnapSideColor;
            if (menuStyle == null) {
                menuStyle = null;
            }
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{i, i2, i3, menuStyle.snapOptions.inactiveSnapSideColor});
            Drawable background = this.snapLeftButton.getBackground();
            if (background != null) {
                background.setTintList(colorStateList);
            }
            Drawable background2 = this.snapRightButton.getBackground();
            if (background2 != null) {
                background2.setTintList(colorStateList);
            }
            View view = this.snapButtonsLayout;
            view.setBackgroundResource(R.drawable.desktop_mode_maximize_menu_layout_background);
            GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
            MenuStyle menuStyle2 = this.style;
            if (menuStyle2 == null) {
                menuStyle2 = null;
            }
            gradientDrawable.setColor(menuStyle2.snapOptions.inactiveBackgroundColor);
            int i4 = this.outlineStroke;
            MenuStyle menuStyle3 = this.style;
            gradientDrawable.setStroke(i4, (menuStyle3 != null ? menuStyle3 : null).snapOptions.inactiveStrokeColor);
        }
    }

    public final void close(Function0 function0) {
        MaximizeMenuView maximizeMenuView = this.maximizeMenuView;
        AdditionalViewHostViewContainer additionalViewHostViewContainer = this.maximizeMenu;
        if (maximizeMenuView != null) {
            MaximizeMenu$$ExternalSyntheticLambda1 maximizeMenu$$ExternalSyntheticLambda1 = new MaximizeMenu$$ExternalSyntheticLambda1();
            maximizeMenu$$ExternalSyntheticLambda1.f$0 = additionalViewHostViewContainer;
            maximizeMenu$$ExternalSyntheticLambda1.f$1 = function0;
            VarHandle.storeStoreFence();
            maximizeMenuView.sizeToggleButton.setLayerType(2, null);
            maximizeMenuView.sizeToggleButtonText.setLayerType(2, null);
            maximizeMenuView.immersiveToggleButton.setLayerType(2, null);
            maximizeMenuView.immersiveToggleButtonText.setLayerType(2, null);
            AnimatorSet animatorSet = maximizeMenuView.menuAnimatorSet;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            maximizeMenuView.menuAnimatorSet = animatorSet2;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maximizeMenuView.rootView, (Property<CaptionMenuLayout, Float>) View.SCALE_Y, 1.0f, 0.8f);
            objectAnimatorOfFloat.setDuration(200L);
            Interpolator interpolator = Interpolators.FAST_OUT_LINEAR_IN;
            objectAnimatorOfFloat.setInterpolator(interpolator);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.8f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(interpolator);
            int i = 1;
            MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1(1);
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1.$this_apply = valueAnimatorOfFloat;
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1.this$0 = maximizeMenuView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.25f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(interpolator);
            MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1(2);
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12.$this_apply = valueAnimatorOfFloat2;
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12.this$0 = maximizeMenuView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(maximizeMenuView.rootView, (Property<CaptionMenuLayout, Float>) View.TRANSLATION_Y, 0.0f, maximizeMenuView.measureHeight() * (-0.19999999f));
            objectAnimatorOfFloat2.setDuration(200L);
            objectAnimatorOfFloat2.setInterpolator(interpolator);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(maximizeMenuView.rootView.getBackground(), "alpha", 255, 0);
            objectAnimatorOfInt.setStartDelay(33L);
            objectAnimatorOfInt.setDuration(50L);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat3.setDuration(50L);
            MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1(3);
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13.$this_apply = valueAnimatorOfFloat3;
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13.this$0 = maximizeMenuView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat3.addUpdateListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(maximizeMenuView.rootView, (Property<CaptionMenuLayout, Float>) View.TRANSLATION_Z, 1.0f, 0.0f);
            objectAnimatorOfFloat3.setDuration(50L);
            animatorSet2.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat, valueAnimatorOfFloat2, objectAnimatorOfFloat2, objectAnimatorOfInt, valueAnimatorOfFloat3, objectAnimatorOfFloat3);
            AnimatorSet animatorSet3 = maximizeMenuView.menuAnimatorSet;
            if (animatorSet3 != null) {
                MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1(i);
                maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1.this$0 = maximizeMenuView;
                maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1.$onEnd$inlined = maximizeMenu$$ExternalSyntheticLambda1;
                VarHandle.storeStoreFence();
                animatorSet3.addListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1);
            }
            AnimatorSet animatorSet4 = maximizeMenuView.menuAnimatorSet;
            if (animatorSet4 != null) {
                animatorSet4.start();
            }
        } else if (additionalViewHostViewContainer != null) {
            additionalViewHostViewContainer.releaseView();
        }
        this.maximizeMenu = null;
        this.maximizeMenuView = null;
    }

    public final void positionMenu(SurfaceControl.Transaction transaction) {
        int measuredWidth;
        Function2 function2 = this.positionSupplier;
        MaximizeMenuView maximizeMenuView = this.maximizeMenuView;
        if (maximizeMenuView != null) {
            maximizeMenuView.rootView.measure(0, 0);
            measuredWidth = maximizeMenuView.rootView.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        Integer numValueOf = Integer.valueOf(measuredWidth);
        MaximizeMenuView maximizeMenuView2 = this.maximizeMenuView;
        Point point = (Point) function2.invoke(numValueOf, Integer.valueOf(maximizeMenuView2 != null ? maximizeMenuView2.measureHeight() : 0));
        this.menuPosition = point;
        SurfaceControl surfaceControl = this.leash;
        if (surfaceControl == null) {
            surfaceControl = null;
        }
        float f = (point == null ? null : point).x;
        if (point == null) {
            point = null;
        }
        transaction.setPosition(surfaceControl, f, point.y);
    }

    public final void show(boolean z, boolean z2, boolean z3, Function1 function1, Function0 function0, Function0 function02) {
        Object obj;
        Rect rect;
        int i;
        if (this.maximizeMenu != null) {
            return;
        }
        WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
        DisplayController displayController = this.displayController;
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.transactionSupplier.get();
        SurfaceControl.Builder builder = new SurfaceControl.Builder();
        this.rootTdaOrganizer.attachToDisplayArea(this.taskInfo.displayId, builder);
        this.leash = builder.setName("Maximize Menu").setContainerLayer().build();
        Configuration configuration = this.taskInfo.configuration;
        SurfaceControl surfaceControl = this.leash;
        if (surfaceControl == null) {
            surfaceControl = null;
        }
        this.viewHost = new SurfaceControlViewHost(this.decorWindowContext, displayController.mDisplayManager.getDisplay(this.taskInfo.displayId), new WindowlessWindowManager(configuration, surfaceControl, (InputTransferToken) null), "MaximizeMenu");
        final Context context = this.decorWindowContext;
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        int i2 = this.taskInfo.displayId;
        DisplayLayout displayLayout = displayController.getDisplayLayout(i2);
        if (displayLayout == null) {
            throw new IllegalStateException(("Could not get display layout for display=" + i2).toString());
        }
        MaximizeMenuView.SizeToggleDirection sizeToggleDirection = DesktopModeUtils.isTaskMaximized(this.taskInfo, displayLayout) ? MaximizeMenuView.SizeToggleDirection.RESTORE : MaximizeMenuView.SizeToggleDirection.MAXIMIZE;
        if (z2) {
            MaximizeMenuView.ImmersiveToggleDirection immersiveToggleDirection = z ? MaximizeMenuView.ImmersiveToggleDirection.EXIT : MaximizeMenuView.ImmersiveToggleDirection.ENTER;
            MaximizeMenuView.ImmersiveConfig.Visible visible = new MaximizeMenuView.ImmersiveConfig.Visible();
            visible.direction = immersiveToggleDirection;
            VarHandle.storeStoreFence();
            obj = visible;
        } else {
            obj = MaximizeMenuView.ImmersiveConfig.Hidden.INSTANCE;
        }
        int i3 = this.menuPadding;
        final MaximizeMenuView maximizeMenuView = new MaximizeMenuView();
        maximizeMenuView.windowDecorationActions = windowDecorationActions;
        maximizeMenuView.desktopModeUiEventLogger = desktopModeUiEventLogger;
        maximizeMenuView.sizeToggleDirection = sizeToggleDirection;
        maximizeMenuView.menuPadding = i3;
        CaptionMenuLayout captionMenuLayout = (CaptionMenuLayout) LayoutInflater.from(context).inflate(R.layout.desktop_mode_window_decor_maximize_menu, (ViewGroup) null);
        maximizeMenuView.rootView = captionMenuLayout;
        maximizeMenuView.container = captionMenuLayout.requireViewById(R.id.container);
        View viewRequireViewById = captionMenuLayout.requireViewById(R.id.maximize_menu_immersive_toggle_container);
        maximizeMenuView.immersiveToggleButtonText = (TextView) captionMenuLayout.requireViewById(R.id.maximize_menu_immersive_toggle_button_text);
        Button button = (Button) captionMenuLayout.requireViewById(R.id.maximize_menu_immersive_toggle_button);
        maximizeMenuView.immersiveToggleButton = button;
        View viewRequireViewById2 = captionMenuLayout.requireViewById(R.id.maximize_menu_size_toggle_container);
        maximizeMenuView.sizeToggleButtonText = (TextView) captionMenuLayout.requireViewById(R.id.maximize_menu_size_toggle_button_text);
        Button button2 = (Button) captionMenuLayout.requireViewById(R.id.maximize_menu_size_toggle_button);
        maximizeMenuView.sizeToggleButton = button2;
        View viewRequireViewById3 = captionMenuLayout.requireViewById(R.id.maximize_menu_snap_container);
        maximizeMenuView.snapWindowText = (TextView) captionMenuLayout.requireViewById(R.id.maximize_menu_snap_window_text);
        maximizeMenuView.snapButtonsLayout = captionMenuLayout.requireViewById(R.id.maximize_menu_snap_menu_layout);
        final int i4 = 0;
        final int i5 = 1;
        boolean z4 = MenuPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
        Button button3 = z4 ? (Button) captionMenuLayout.requireViewById(R.id.maximize_menu_snap_left_button) : (Button) captionMenuLayout.requireViewById(R.id.maximize_menu_snap_right_button);
        maximizeMenuView.snapRightButton = button3;
        Button button4 = z4 ? (Button) captionMenuLayout.requireViewById(R.id.maximize_menu_snap_right_button) : (Button) captionMenuLayout.requireViewById(R.id.maximize_menu_snap_left_button);
        maximizeMenuView.snapLeftButton = button4;
        List<Button> listAsList = Arrays.asList(button4, button3, button, button2);
        maximizeMenuView.decorThemeUtil = new DecorThemeUtil(context);
        maximizeMenuView.outlineRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_buttons_outline_radius);
        maximizeMenuView.outlineStroke = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_buttons_outline_stroke);
        maximizeMenuView.fillRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_buttons_fill_radius);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_immersive_button_fill_padding);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_snap_and_maximize_buttons_fill_padding);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_restore_button_fill_vertical_padding);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_restore_button_fill_horizontal_padding);
        maximizeMenuView.maximizeFillPaddingRect = new Rect(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        maximizeMenuView.maximizeRestoreFillPaddingRect = new Rect(dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3);
        maximizeMenuView.immersiveFillPaddingRect = new Rect(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        maximizeMenuView.hoverTempRect = new Rect();
        maximizeMenuView.lastInputMethod = DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
        MaximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0 maximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0 = new MaximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0();
        maximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0.f$0 = maximizeMenuView;
        VarHandle.storeStoreFence();
        captionMenuLayout.onInterceptHoverListener = maximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0;
        viewRequireViewById.setVisibility(obj instanceof MaximizeMenuView.ImmersiveConfig.Hidden ? 8 : 0);
        viewRequireViewById2.setVisibility(0);
        viewRequireViewById3.setVisibility(z3 ? 0 : 8);
        for (Button button5 : listAsList) {
            button5.setOnClickListener(maximizeMenuView);
            button5.setOnTouchListener(maximizeMenuView);
        }
        CaptionMenuLayout captionMenuLayout2 = maximizeMenuView.rootView;
        MaximizeMenuView.AnonymousClass3 anonymousClass3 = new MaximizeMenuView.AnonymousClass3();
        anonymousClass3.this$0 = maximizeMenuView;
        VarHandle.storeStoreFence();
        captionMenuLayout2.setOnTouchListener(anonymousClass3);
        maximizeMenuView.sizeToggleButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.MaximizeMenu.MaximizeMenuView.4
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                switch (i4) {
                    case 0:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_maximize_restore_text)));
                        view.setClickable(true);
                        break;
                    case 1:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_snap_left_text)));
                        view.setClickable(true);
                        break;
                    default:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_snap_right_text)));
                        view.setClickable(true);
                        break;
                }
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
                switch (i4) {
                    case 0:
                        if (i6 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView2 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger2 = maximizeMenuView2.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo = maximizeMenuView2.taskInfo;
                            if (runningTaskInfo == null) {
                                runningTaskInfo = null;
                            }
                            desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_MAXIMIZE);
                            MaximizeMenuView maximizeMenuView3 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions2 = maximizeMenuView3.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo2 = maximizeMenuView3.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions2).onMaximizeOrRestore((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.MAXIMIZE_MENU, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                    case 1:
                        if (i6 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView4 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger3 = maximizeMenuView4.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo3 = maximizeMenuView4.taskInfo;
                            if (runningTaskInfo3 == null) {
                                runningTaskInfo3 = null;
                            }
                            desktopModeUiEventLogger3.log(runningTaskInfo3, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_LEFT);
                            MaximizeMenuView maximizeMenuView5 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions3 = maximizeMenuView5.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo4 = maximizeMenuView5.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions3).onLeftSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                    default:
                        if (i6 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView6 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger4 = maximizeMenuView6.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo5 = maximizeMenuView6.taskInfo;
                            if (runningTaskInfo5 == null) {
                                runningTaskInfo5 = null;
                            }
                            desktopModeUiEventLogger4.log(runningTaskInfo5, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_RIGHT);
                            MaximizeMenuView maximizeMenuView7 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions4 = maximizeMenuView7.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo6 = maximizeMenuView7.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions4).onRightSnap((runningTaskInfo6 != null ? runningTaskInfo6 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                }
                return super.performAccessibilityAction(view, i6, bundle);
            }
        });
        maximizeMenuView.snapLeftButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.MaximizeMenu.MaximizeMenuView.4
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                switch (i5) {
                    case 0:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_maximize_restore_text)));
                        view.setClickable(true);
                        break;
                    case 1:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_snap_left_text)));
                        view.setClickable(true);
                        break;
                    default:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_snap_right_text)));
                        view.setClickable(true);
                        break;
                }
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
                switch (i5) {
                    case 0:
                        if (i6 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView2 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger2 = maximizeMenuView2.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo = maximizeMenuView2.taskInfo;
                            if (runningTaskInfo == null) {
                                runningTaskInfo = null;
                            }
                            desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_MAXIMIZE);
                            MaximizeMenuView maximizeMenuView3 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions2 = maximizeMenuView3.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo2 = maximizeMenuView3.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions2).onMaximizeOrRestore((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.MAXIMIZE_MENU, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                    case 1:
                        if (i6 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView4 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger3 = maximizeMenuView4.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo3 = maximizeMenuView4.taskInfo;
                            if (runningTaskInfo3 == null) {
                                runningTaskInfo3 = null;
                            }
                            desktopModeUiEventLogger3.log(runningTaskInfo3, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_LEFT);
                            MaximizeMenuView maximizeMenuView5 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions3 = maximizeMenuView5.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo4 = maximizeMenuView5.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions3).onLeftSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                    default:
                        if (i6 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView6 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger4 = maximizeMenuView6.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo5 = maximizeMenuView6.taskInfo;
                            if (runningTaskInfo5 == null) {
                                runningTaskInfo5 = null;
                            }
                            desktopModeUiEventLogger4.log(runningTaskInfo5, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_RIGHT);
                            MaximizeMenuView maximizeMenuView7 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions4 = maximizeMenuView7.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo6 = maximizeMenuView7.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions4).onRightSnap((runningTaskInfo6 != null ? runningTaskInfo6 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                }
                return super.performAccessibilityAction(view, i6, bundle);
            }
        });
        final int i6 = 2;
        maximizeMenuView.snapRightButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.MaximizeMenu.MaximizeMenuView.4
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                switch (i6) {
                    case 0:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_maximize_restore_text)));
                        view.setClickable(true);
                        break;
                    case 1:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_snap_left_text)));
                        view.setClickable(true);
                        break;
                    default:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.maximize_menu_talkback_action_snap_right_text)));
                        view.setClickable(true);
                        break;
                }
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view, int i62, Bundle bundle) {
                switch (i6) {
                    case 0:
                        if (i62 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView2 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger2 = maximizeMenuView2.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo = maximizeMenuView2.taskInfo;
                            if (runningTaskInfo == null) {
                                runningTaskInfo = null;
                            }
                            desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_MAXIMIZE);
                            MaximizeMenuView maximizeMenuView3 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions2 = maximizeMenuView3.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo2 = maximizeMenuView3.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions2).onMaximizeOrRestore((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.MAXIMIZE_MENU, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                    case 1:
                        if (i62 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView4 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger3 = maximizeMenuView4.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo3 = maximizeMenuView4.taskInfo;
                            if (runningTaskInfo3 == null) {
                                runningTaskInfo3 = null;
                            }
                            desktopModeUiEventLogger3.log(runningTaskInfo3, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_LEFT);
                            MaximizeMenuView maximizeMenuView5 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions3 = maximizeMenuView5.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo4 = maximizeMenuView5.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions3).onLeftSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                    default:
                        if (i62 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            MaximizeMenuView maximizeMenuView6 = maximizeMenuView;
                            DesktopModeUiEventLogger desktopModeUiEventLogger4 = maximizeMenuView6.desktopModeUiEventLogger;
                            ActivityManager.RunningTaskInfo runningTaskInfo5 = maximizeMenuView6.taskInfo;
                            if (runningTaskInfo5 == null) {
                                runningTaskInfo5 = null;
                            }
                            desktopModeUiEventLogger4.log(runningTaskInfo5, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_RIGHT);
                            MaximizeMenuView maximizeMenuView7 = maximizeMenuView;
                            WindowDecorationActions windowDecorationActions4 = maximizeMenuView7.windowDecorationActions;
                            ActivityManager.RunningTaskInfo runningTaskInfo6 = maximizeMenuView7.taskInfo;
                            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions4).onRightSnap((runningTaskInfo6 != null ? runningTaskInfo6 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                        }
                        break;
                }
                return super.performAccessibilityAction(view, i62, bundle);
            }
        });
        CharSequence text = context.getResources().getText(maximizeMenuView.sizeToggleDirection == MaximizeMenuView.SizeToggleDirection.RESTORE ? R.string.desktop_mode_maximize_menu_restore_button_text : R.string.desktop_mode_maximize_menu_maximize_button_text);
        maximizeMenuView.sizeToggleButton.setContentDescription(text);
        maximizeMenuView.sizeToggleButtonText.setText(text);
        if (obj instanceof MaximizeMenuView.ImmersiveConfig.Visible) {
            int iOrdinal = ((MaximizeMenuView.ImmersiveConfig.Visible) obj).direction.ordinal();
            if (iOrdinal == 0) {
                i = R.string.desktop_mode_maximize_menu_immersive_button_text;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.string.desktop_mode_maximize_menu_immersive_restore_button_text;
            }
            CharSequence text2 = context.getResources().getText(i);
            maximizeMenuView.immersiveToggleButton.setContentDescription(text2);
            maximizeMenuView.immersiveToggleButtonText.setText(text2);
        }
        maximizeMenuView.sizeToggleButton.setLayerType(1, null);
        maximizeMenuView.sizeToggleButtonText.setLayerType(1, null);
        maximizeMenuView.immersiveToggleButton.setLayerType(1, null);
        maximizeMenuView.immersiveToggleButtonText.setLayerType(1, null);
        VarHandle.storeStoreFence();
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        maximizeMenuView.taskInfo = runningTaskInfo;
        ColorScheme colorScheme = maximizeMenuView.decorThemeUtil.getColorScheme(runningTaskInfo);
        long j = colorScheme.surfaceContainerLow;
        long j2 = colorScheme.outlineVariant;
        long j3 = colorScheme.primary;
        int iM445toArgb8_81llA = ColorKt.m445toArgb8_81llA(j);
        int iM445toArgb8_81llA2 = ColorKt.m445toArgb8_81llA(colorScheme.onSurface);
        int iOrdinal2 = maximizeMenuView.sizeToggleDirection.ordinal();
        if (iOrdinal2 == 0) {
            rect = maximizeMenuView.maximizeFillPaddingRect;
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            rect = maximizeMenuView.maximizeRestoreFillPaddingRect;
        }
        StateListDrawable stateListDrawableCreateMaximizeOrImmersiveDrawable = maximizeMenuView.createMaximizeOrImmersiveDrawable(iM445toArgb8_81llA, colorScheme, rect);
        MaximizeMenuView.MenuStyle.MaximizeOption maximizeOption = new MaximizeMenuView.MenuStyle.MaximizeOption();
        maximizeOption.drawable = stateListDrawableCreateMaximizeOrImmersiveDrawable;
        VarHandle.storeStoreFence();
        StateListDrawable stateListDrawableCreateMaximizeOrImmersiveDrawable2 = maximizeMenuView.createMaximizeOrImmersiveDrawable(iM445toArgb8_81llA, colorScheme, maximizeMenuView.immersiveFillPaddingRect);
        MaximizeMenuView.MenuStyle.ImmersiveOption immersiveOption = new MaximizeMenuView.MenuStyle.ImmersiveOption();
        immersiveOption.drawable = stateListDrawableCreateMaximizeOrImmersiveDrawable2;
        VarHandle.storeStoreFence();
        int iM445toArgb8_81llA3 = ColorKt.m445toArgb8_81llA(j2);
        int iWithAlpha = ThemeUtilsKt.withAlpha(ColorKt.m445toArgb8_81llA(j3), 102);
        int iM445toArgb8_81llA4 = ColorKt.m445toArgb8_81llA(j3);
        int iWithAlpha2 = ThemeUtilsKt.withAlpha(ColorKt.m445toArgb8_81llA(j2), 153);
        int iM445toArgb8_81llA5 = ColorKt.m445toArgb8_81llA(j3);
        int iWithAlpha3 = ThemeUtilsKt.withAlpha(ColorKt.m445toArgb8_81llA(j3), 31);
        MaximizeMenuView.MenuStyle.SnapOptions snapOptions = new MaximizeMenuView.MenuStyle.SnapOptions();
        snapOptions.inactiveSnapSideColor = iM445toArgb8_81llA3;
        snapOptions.semiActiveSnapSideColor = iWithAlpha;
        snapOptions.activeSnapSideColor = iM445toArgb8_81llA4;
        snapOptions.inactiveStrokeColor = iWithAlpha2;
        snapOptions.activeStrokeColor = iM445toArgb8_81llA5;
        snapOptions.inactiveBackgroundColor = iM445toArgb8_81llA;
        snapOptions.activeBackgroundColor = iWithAlpha3;
        VarHandle.storeStoreFence();
        MaximizeMenuView.MenuStyle menuStyle = new MaximizeMenuView.MenuStyle();
        menuStyle.backgroundColor = iM445toArgb8_81llA;
        menuStyle.textColor = iM445toArgb8_81llA2;
        menuStyle.maximizeOption = maximizeOption;
        menuStyle.immersiveOption = immersiveOption;
        menuStyle.snapOptions = snapOptions;
        VarHandle.storeStoreFence();
        maximizeMenuView.style = menuStyle;
        Drawable background = maximizeMenuView.rootView.getBackground();
        MaximizeMenuView.MenuStyle menuStyle2 = maximizeMenuView.style;
        if (menuStyle2 == null) {
            menuStyle2 = null;
        }
        background.setTint(menuStyle2.backgroundColor);
        Button button6 = maximizeMenuView.sizeToggleButton;
        MaximizeMenuView.MenuStyle menuStyle3 = maximizeMenuView.style;
        if (menuStyle3 == null) {
            menuStyle3 = null;
        }
        button6.setBackground(menuStyle3.maximizeOption.drawable);
        TextView textView = maximizeMenuView.sizeToggleButtonText;
        MaximizeMenuView.MenuStyle menuStyle4 = maximizeMenuView.style;
        if (menuStyle4 == null) {
            menuStyle4 = null;
        }
        textView.setTextColor(menuStyle4.textColor);
        Button button7 = maximizeMenuView.immersiveToggleButton;
        MaximizeMenuView.MenuStyle menuStyle5 = maximizeMenuView.style;
        if (menuStyle5 == null) {
            menuStyle5 = null;
        }
        button7.setBackground(menuStyle5.immersiveOption.drawable);
        TextView textView2 = maximizeMenuView.immersiveToggleButtonText;
        MaximizeMenuView.MenuStyle menuStyle6 = maximizeMenuView.style;
        if (menuStyle6 == null) {
            menuStyle6 = null;
        }
        textView2.setTextColor(menuStyle6.textColor);
        TextView textView3 = maximizeMenuView.snapWindowText;
        MaximizeMenuView.MenuStyle menuStyle7 = maximizeMenuView.style;
        if (menuStyle7 == null) {
            menuStyle7 = null;
        }
        textView3.setTextColor(menuStyle7.textColor);
        maximizeMenuView.updateSplitSnapSelection(MaximizeMenuView.SnapToHalfSelection.NONE);
        maximizeMenuView.onMenuHoverListener = function1;
        maximizeMenuView.onOutsideTouchListener = function0;
        maximizeMenuView.onMaximizeMenuClickedListener = function02;
        maximizeMenuView.rootView.measure(0, 0);
        int measuredWidth = maximizeMenuView.rootView.getMeasuredWidth();
        int iMeasureHeight = maximizeMenuView.measureHeight();
        this.menuPosition = (Point) this.positionSupplier.invoke(Integer.valueOf(measuredWidth), Integer.valueOf(iMeasureHeight));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(measuredWidth, iMeasureHeight, 2, 262152, -2);
        layoutParams.setTitle("Maximize Menu for Task=" + this.taskInfo.taskId);
        layoutParams.setTrustedOverlay();
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost == null) {
            surfaceControlViewHost = null;
        }
        surfaceControlViewHost.setView(maximizeMenuView.rootView, layoutParams);
        this.maximizeMenuView = maximizeMenuView;
        SurfaceControl surfaceControl2 = this.leash;
        if (surfaceControl2 == null) {
            surfaceControl2 = null;
        }
        SurfaceControl.Transaction layer = transaction.setLayer(surfaceControl2, 70000);
        SurfaceControl surfaceControl3 = this.leash;
        if (surfaceControl3 == null) {
            surfaceControl3 = null;
        }
        Point point = this.menuPosition;
        float f = (point == null ? null : point).x;
        if (point == null) {
            point = null;
        }
        SurfaceControl.Transaction position = layer.setPosition(surfaceControl3, f, point.y);
        SurfaceControl surfaceControl4 = this.leash;
        if (surfaceControl4 == null) {
            surfaceControl4 = null;
        }
        SurfaceControl.Transaction cornerRadius = position.setCornerRadius(surfaceControl4, this.cornerRadius);
        SurfaceControl surfaceControl5 = this.leash;
        if (surfaceControl5 == null) {
            surfaceControl5 = null;
        }
        cornerRadius.show(surfaceControl5);
        SurfaceControl surfaceControl6 = this.leash;
        if (surfaceControl6 == null) {
            surfaceControl6 = null;
        }
        SurfaceControlViewHost surfaceControlViewHost2 = this.viewHost;
        if (surfaceControlViewHost2 == null) {
            surfaceControlViewHost2 = null;
        }
        this.maximizeMenu = new AdditionalViewHostViewContainer(surfaceControl6, surfaceControlViewHost2, this.transactionSupplier);
        SyncTransactionQueue syncTransactionQueue = this.syncQueue;
        MaximizeMenu$createMaximizeMenu$2 maximizeMenu$createMaximizeMenu$2 = new MaximizeMenu$createMaximizeMenu$2();
        maximizeMenu$createMaximizeMenu$2.$t = transaction;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(maximizeMenu$createMaximizeMenu$2);
        MaximizeMenuView maximizeMenuView2 = this.maximizeMenuView;
        if (maximizeMenuView2 != null) {
            MaximizeMenu$$ExternalSyntheticLambda0 maximizeMenu$$ExternalSyntheticLambda0 = new MaximizeMenu$$ExternalSyntheticLambda0();
            maximizeMenu$$ExternalSyntheticLambda0.f$0 = maximizeMenuView2;
            VarHandle.storeStoreFence();
            maximizeMenuView2.sizeToggleButton.setLayerType(2, null);
            maximizeMenuView2.sizeToggleButtonText.setLayerType(2, null);
            maximizeMenuView2.immersiveToggleButton.setLayerType(2, null);
            maximizeMenuView2.immersiveToggleButtonText.setLayerType(2, null);
            AnimatorSet animatorSet = new AnimatorSet();
            maximizeMenuView2.menuAnimatorSet = animatorSet;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maximizeMenuView2.rootView, (Property<CaptionMenuLayout, Float>) View.SCALE_Y, 0.8f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
            objectAnimatorOfFloat.setInterpolator(interpolator);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(interpolator);
            MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1(0);
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1.$this_apply = valueAnimatorOfFloat;
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1.this$0 = maximizeMenuView2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$2$1);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.25f, 1.0f);
            valueAnimatorOfFloat2.setDuration(300L);
            valueAnimatorOfFloat2.setInterpolator(interpolator);
            MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1(4);
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12.$this_apply = valueAnimatorOfFloat2;
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12.this$0 = maximizeMenuView2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$2$12);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(maximizeMenuView2.rootView, (Property<CaptionMenuLayout, Float>) View.TRANSLATION_Y, maximizeMenuView2.measureHeight() * (-0.19999999f), 0.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(interpolator);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(maximizeMenuView2.rootView.getBackground(), "alpha", 255);
            objectAnimatorOfInt.setDuration(50L);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setDuration(50L);
            valueAnimatorOfFloat3.setStartDelay(33L);
            MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1(5);
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13.$this_apply = valueAnimatorOfFloat3;
            maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13.this$0 = maximizeMenuView2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat3.addUpdateListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$2$13);
            int i7 = 0;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(maximizeMenuView2.rootView, (Property<CaptionMenuLayout, Float>) View.TRANSLATION_Z, 1.0f);
            objectAnimatorOfFloat3.setDuration(50L);
            objectAnimatorOfFloat3.setStartDelay(33L);
            animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat, valueAnimatorOfFloat2, objectAnimatorOfFloat2, objectAnimatorOfInt, valueAnimatorOfFloat3, objectAnimatorOfFloat3);
            AnimatorSet animatorSet2 = maximizeMenuView2.menuAnimatorSet;
            if (animatorSet2 != null) {
                MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1 maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1 = new MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1(i7);
                maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1.this$0 = maximizeMenuView2;
                maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1.$onEnd$inlined = maximizeMenu$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                animatorSet2.addListener(maximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1);
            }
            AnimatorSet animatorSet3 = maximizeMenuView2.menuAnimatorSet;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }
    }
}
