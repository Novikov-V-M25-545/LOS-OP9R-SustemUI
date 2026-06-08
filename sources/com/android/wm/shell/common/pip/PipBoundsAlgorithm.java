package com.android.wm.shell.common.pip;

import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import android.view.Gravity;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipBoundsAlgorithm implements PipDisplayLayoutState.DisplayIdListener {
    public float mDefaultAspectRatio;
    public int mDefaultStackGravity;
    public float mMaxAspectRatio;
    public float mMinAspectRatio;
    public PipBoundsState mPipBoundsState;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PhonePipKeepClearAlgorithm mPipKeepClearAlgorithm;
    public PhoneSizeSpecSource mSizeSpecSource;
    public PipSnapAlgorithm mSnapAlgorithm;

    public static Rect getValidSourceHintRect(PictureInPictureParams pictureInPictureParams, Rect rect) {
        Rect sourceRectHint = (pictureInPictureParams == null || !pictureInPictureParams.hasSourceBoundsHint()) ? null : pictureInPictureParams.getSourceRectHint();
        if (sourceRectHint == null || !rect.contains(sourceRectHint)) {
            return null;
        }
        return sourceRectHint;
    }

    public static boolean isSourceRectHintValidForEnterPip(Rect rect, Rect rect2) {
        if (rect == null || rect.isEmpty()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 195527804713777749L, 0, null);
            }
            return false;
        }
        if (rect.width() <= rect2.width() || rect.height() <= rect2.height()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3421291399359087650L, 0, String.valueOf(rect), String.valueOf(rect2));
            }
            return false;
        }
        if (PictureInPictureParams.isSameAspectRatio(rect2, new Rational(rect.width(), rect.height()))) {
            return true;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4209504781583464887L, 0, String.valueOf(rect), String.valueOf(rect2));
        }
        return false;
    }

    public final Rect adjustNormalBoundsToFitMenu(Rect rect, Size size) {
        int height;
        int iRound;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (size == null) {
            return rect;
        }
        if (rect.width() >= size.getWidth() && rect.height() >= size.getHeight()) {
            return rect;
        }
        Rect rect2 = new Rect();
        boolean z = size.getWidth() > rect.width();
        boolean z2 = size.getHeight() > rect.height();
        if (z && z2) {
            if (size.getWidth() / rect.width() > size.getHeight() / rect.height()) {
                iRound = size.getWidth();
                height = Math.round(iRound / pipBoundsState.mAspectRatio);
            } else {
                height = size.getHeight();
                iRound = Math.round(height * pipBoundsState.mAspectRatio);
            }
        } else if (z) {
            iRound = size.getWidth();
            height = Math.round(iRound / pipBoundsState.mAspectRatio);
        } else {
            height = size.getHeight();
            iRound = Math.round(height * pipBoundsState.mAspectRatio);
        }
        rect2.set(0, 0, iRound, height);
        transformBoundsToAspectRatio(rect2, pipBoundsState.mAspectRatio, true, true);
        return rect2;
    }

    public final void dump$1(String str, PrintWriter printWriter) {
        String strConcat = str.concat("  ");
        printWriter.println(str.concat("PipBoundsAlgorithm"));
        printWriter.println(strConcat + "mDefaultAspectRatio=" + this.mDefaultAspectRatio);
        printWriter.println(strConcat + "mMinAspectRatio=" + this.mMinAspectRatio);
        printWriter.println(strConcat + "mMaxAspectRatio=" + this.mMaxAspectRatio);
        printWriter.println(strConcat + "mDefaultStackGravity=" + this.mDefaultStackGravity);
        printWriter.println(strConcat + "mSnapAlgorithm" + this.mSnapAlgorithm);
    }

    public final Rect getDefaultBounds(float f, Size size) {
        PipSnapAlgorithm pipSnapAlgorithm = this.mSnapAlgorithm;
        Rect rect = new Rect();
        if (f != -1.0f && size != null) {
            rect.set(0, 0, size.getWidth(), size.getHeight());
            Rect movementBounds = getMovementBounds(rect);
            pipSnapAlgorithm.getClass();
            PipSnapAlgorithm.applySnapFraction(rect, movementBounds, f);
            return rect;
        }
        Rect rect2 = new Rect();
        getInsetBounds(rect2);
        Size defaultSize = this.mSizeSpecSource.getDefaultSize(this.mDefaultAspectRatio);
        if (f != -1.0f) {
            rect.set(0, 0, defaultSize.getWidth(), defaultSize.getHeight());
            Rect movementBounds2 = getMovementBounds(rect);
            pipSnapAlgorithm.getClass();
            PipSnapAlgorithm.applySnapFraction(rect, movementBounds2, f);
            return rect;
        }
        int i = this.mDefaultStackGravity;
        int width = defaultSize.getWidth();
        int height = defaultSize.getHeight();
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        Gravity.apply(i, width, height, rect2, 0, Math.max(pipBoundsState.mIsImeShowing ? pipBoundsState.mImeHeight : 0, 0), rect);
        return rect;
    }

    public final Rect getEntryDestinationBounds() {
        Rect entryDestinationBoundsIgnoringKeepClearAreas = getEntryDestinationBoundsIgnoringKeepClearAreas();
        Rect rect = new Rect();
        getInsetBounds(rect);
        PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm = this.mPipKeepClearAlgorithm;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        return phonePipKeepClearAlgorithm.findUnoccludedPosition(entryDestinationBoundsIgnoringKeepClearAreas, pipBoundsState.mRestrictedKeepClearAreas, pipBoundsState.getUnrestrictedKeepClearAreas(), rect);
    }

    public final Rect getEntryDestinationBoundsIgnoringKeepClearAreas() {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipBoundsState.PipReentryState pipReentryState = pipBoundsState.mPipReentryState;
        Rect defaultBounds = getDefaultBounds(-1.0f, null);
        if (pipReentryState != null) {
            float f = pipReentryState.mBoundsScale;
            defaultBounds.set(getDefaultBounds(pipReentryState.mSnapFraction, new Size(Math.round(pipBoundsState.mMaxSize.x * f), Math.round(pipBoundsState.mMaxSize.y * f))));
        }
        return transformBoundsToAspectRatioIfValid(defaultBounds, pipBoundsState.mAspectRatio, false, pipReentryState != null);
    }

    public final void getInsetBounds(Rect rect) {
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        rect.set(pipDisplayLayoutState.getInsetBounds(pipDisplayLayoutState.getDisplayLayout()));
    }

    public final Size getMinimalSize(ActivityInfo activityInfo) {
        ActivityInfo.WindowLayout windowLayout;
        PhoneSizeSpecSource phoneSizeSpecSource = this.mSizeSpecSource;
        if (activityInfo == null || (windowLayout = activityInfo.windowLayout) == null || windowLayout.minWidth <= 0 || windowLayout.minHeight <= 0) {
            return null;
        }
        return new Size(Math.max(windowLayout.minWidth, phoneSizeSpecSource.getOverrideMinEdgeSize$1()), Math.max(windowLayout.minHeight, phoneSizeSpecSource.getOverrideMinEdgeSize$1()));
    }

    public final Rect getMovementBounds(Rect rect) {
        return getMovementBounds(rect, true, this.mPipDisplayLayoutState.getDisplayLayout());
    }

    public final float getSnapFraction(Rect rect) {
        return this.mSnapAlgorithm.getSnapFraction(0, rect, getMovementBounds(rect));
    }

    public final boolean isValidPictureInPictureAspectRatio(float f) {
        return Float.compare(this.mMinAspectRatio, f) <= 0 && Float.compare(f, this.mMaxAspectRatio) <= 0;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        reloadResources$1(context);
    }

    public final void reloadResources$1(Context context) {
        Resources resources = context.getResources();
        this.mDefaultAspectRatio = resources.getFloat(R.dimen.config_pictureInPictureDefaultAspectRatio);
        this.mDefaultStackGravity = resources.getInteger(R.integer.config_defaultPictureInPictureGravity);
        this.mMinAspectRatio = resources.getFloat(android.R.dimen.config_signalCutoutWidthFraction);
        this.mMaxAspectRatio = resources.getFloat(android.R.dimen.config_signalCutoutHeightFraction);
    }

    public final void snapToMovementBoundsEdge(Rect rect, DisplayLayout displayLayout) {
        Rect movementBounds = getMovementBounds(rect, true, displayLayout);
        int i = rect.left;
        rect.offsetTo(Math.abs(i - movementBounds.left) < Math.abs(movementBounds.right - i) ? movementBounds.left : movementBounds.right, Math.max(movementBounds.top, Math.min(rect.top, movementBounds.bottom)));
    }

    public final void transformBoundsToAspectRatio(Rect rect, float f, boolean z, boolean z2) {
        Size size;
        PhoneSizeSpecSource phoneSizeSpecSource = this.mSizeSpecSource;
        float snapFraction = this.mSnapAlgorithm.getSnapFraction(this.mPipBoundsState.mStashedState, rect, getMovementBounds(rect));
        if (z || z2) {
            if (new Size(rect.width(), rect.height()).equals(phoneSizeSpecSource.mOverrideMinSize)) {
                size = phoneSizeSpecSource.adjustOverrideMinSizeToAspectRatio(f);
                size.getClass();
            } else {
                float width = r7.getWidth() / phoneSizeSpecSource.getMaxSize(r7.getWidth() / r7.getHeight()).getWidth();
                Size maxSize = phoneSizeSpecSource.getMaxSize(f);
                int iRound = Math.round(maxSize.getWidth() * width);
                int iRound2 = Math.round(maxSize.getHeight() * width);
                int overrideMinEdgeSize$1 = phoneSizeSpecSource.mOverrideMinSize == null ? phoneSizeSpecSource.mDefaultMinSize : phoneSizeSpecSource.getOverrideMinEdgeSize$1();
                if (iRound < overrideMinEdgeSize$1 && f <= 1.0f) {
                    iRound2 = Math.round(overrideMinEdgeSize$1 / f);
                    iRound = overrideMinEdgeSize$1;
                } else if (iRound2 < overrideMinEdgeSize$1 && f > 1.0f) {
                    iRound = Math.round(overrideMinEdgeSize$1 * f);
                    iRound2 = overrideMinEdgeSize$1;
                }
                size = new Size(iRound, iRound2);
            }
        } else {
            size = phoneSizeSpecSource.getDefaultSize(f);
        }
        int iCenterX = (int) (rect.centerX() - (size.getWidth() / 2.0f));
        int iCenterY = (int) (rect.centerY() - (size.getHeight() / 2.0f));
        rect.set(iCenterX, iCenterY, size.getWidth() + iCenterX, size.getHeight() + iCenterY);
        PipSnapAlgorithm.applySnapFraction(rect, getMovementBounds(rect), snapFraction);
    }

    public final Rect transformBoundsToAspectRatioIfValid(Rect rect, float f, boolean z, boolean z2) {
        Rect rect2 = new Rect(rect);
        if (isValidPictureInPictureAspectRatio(f)) {
            transformBoundsToAspectRatio(rect2, f, z, z2);
        }
        return rect2;
    }

    public static Rect getValidSourceHintRect(PictureInPictureParams pictureInPictureParams, Rect rect, Rect rect2) {
        Rect validSourceHintRect = getValidSourceHintRect(pictureInPictureParams, rect);
        if (isSourceRectHintValidForEnterPip(validSourceHintRect, rect2)) {
            return validSourceHintRect;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Rect getMovementBounds(android.graphics.Rect r3, boolean r4, com.android.wm.shell.common.DisplayLayout r5) {
        /*
            r2 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            com.android.wm.shell.common.pip.PipDisplayLayoutState r1 = r2.mPipDisplayLayoutState
            android.graphics.Rect r5 = r1.getInsetBounds(r5)
            r0.set(r5)
            if (r4 == 0) goto L19
            com.android.wm.shell.common.pip.PipBoundsState r2 = r2.mPipBoundsState
            boolean r4 = r2.mIsImeShowing
            if (r4 == 0) goto L19
            int r2 = r2.mImeHeight
            goto L1a
        L19:
            r2 = 0
        L1a:
            getMovementBounds(r3, r0, r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.pip.PipBoundsAlgorithm.getMovementBounds(android.graphics.Rect, boolean, com.android.wm.shell.common.DisplayLayout):android.graphics.Rect");
    }

    public static void getMovementBounds(Rect rect, Rect rect2, Rect rect3, int i) {
        rect3.set(rect2);
        rect3.right = Math.max(rect2.left, rect2.right - rect.width());
        rect3.bottom = Math.max(rect2.top, rect2.bottom - rect.height()) - i;
    }
}
