package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.text.LineBreakConfig;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarDelegate$$ExternalSyntheticLambda0;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.CancelableFontCallback;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TypefaceUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CollapsingTextHelper {
    public boolean alignBaselineAtBottom;
    public boolean boundsChanged;
    public final Rect collapsedBounds;
    public Rect collapsedBoundsForPlacement;
    public float collapsedDrawX;
    public float collapsedDrawY;
    public CancelableFontCallback collapsedFontCallback;
    public float collapsedLetterSpacing;
    public ColorStateList collapsedShadowColor;
    public float collapsedShadowDx;
    public float collapsedShadowDy;
    public float collapsedShadowRadius;
    public float collapsedTextBlend;
    public ColorStateList collapsedTextColor;
    public float collapsedTextWidth;
    public Typeface collapsedTypeface;
    public Typeface collapsedTypefaceBold;
    public Typeface collapsedTypefaceDefault;
    public final RectF currentBounds;
    public float currentDrawX;
    public float currentDrawY;
    public float currentLetterSpacing;
    public int currentMaxLines;
    public int currentOffsetY;
    public int currentShadowColor;
    public float currentShadowDx;
    public float currentShadowDy;
    public float currentShadowRadius;
    public float currentTextSize;
    public Typeface currentTypeface;
    public final Rect expandedBounds;
    public float expandedDrawX;
    public float expandedDrawY;
    public CancelableFontCallback expandedFontCallback;
    public float expandedFraction;
    public float expandedLetterSpacing;
    public int expandedLineCount;
    public ColorStateList expandedShadowColor;
    public float expandedShadowDx;
    public float expandedShadowDy;
    public float expandedShadowRadius;
    public float expandedTextBlend;
    public ColorStateList expandedTextColor;
    public Typeface expandedTypeface;
    public Typeface expandedTypefaceBold;
    public Typeface expandedTypefaceDefault;
    public boolean fadeModeEnabled;
    public float fadeModeStartFraction;
    public float fadeModeThresholdFraction;
    public boolean isRtl;
    public TimeInterpolator positionInterpolator;
    public float scale;
    public int[] state;
    public CollapsingToolbarDelegate$$ExternalSyntheticLambda0 staticLayoutBuilderConfigurer;
    public CharSequence text;
    public StaticLayout textLayout;
    public final TextPaint textPaint;
    public TimeInterpolator textSizeInterpolator;
    public CharSequence textToDraw;
    public CharSequence textToDrawCollapsed;
    public final TextPaint tmpPaint;
    public final CollapsingToolbarLayout view;
    public int expandedTextGravity = 16;
    public int collapsedTextGravity = 16;
    public float expandedTextSize = 15.0f;
    public float collapsedTextSize = 15.0f;
    public TextUtils.TruncateAt titleTextEllipsize = TextUtils.TruncateAt.END;
    public boolean isRtlTextDirectionHeuristicsEnabled = true;
    public int expandedMaxLines = 1;
    public final int collapsedMaxLines = 1;
    public float lineSpacingMultiplier = 1.0f;
    public int hyphenationFrequency = 1;
    public final int collapsedHeight = -1;

    /* JADX INFO: renamed from: com.google.android.material.internal.CollapsingTextHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ CollapsingTextHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        public final void apply(Typeface typeface) {
            switch (this.$r8$classId) {
                case 0:
                    CollapsingTextHelper collapsingTextHelper = this.this$0;
                    CancelableFontCallback cancelableFontCallback = collapsingTextHelper.collapsedFontCallback;
                    if (cancelableFontCallback != null) {
                        cancelableFontCallback.cancelled = true;
                    }
                    if (collapsingTextHelper.collapsedTypefaceDefault != typeface) {
                        collapsingTextHelper.collapsedTypefaceDefault = typeface;
                        Typeface typefaceMaybeCopyWithFontWeightAdjustment = TypefaceUtils.maybeCopyWithFontWeightAdjustment(collapsingTextHelper.view.getContext().getResources().getConfiguration(), typeface);
                        collapsingTextHelper.collapsedTypefaceBold = typefaceMaybeCopyWithFontWeightAdjustment;
                        if (typefaceMaybeCopyWithFontWeightAdjustment == null) {
                            typefaceMaybeCopyWithFontWeightAdjustment = collapsingTextHelper.collapsedTypefaceDefault;
                        }
                        collapsingTextHelper.collapsedTypeface = typefaceMaybeCopyWithFontWeightAdjustment;
                        collapsingTextHelper.recalculate(false);
                    }
                    break;
                default:
                    CollapsingTextHelper collapsingTextHelper2 = this.this$0;
                    CancelableFontCallback cancelableFontCallback2 = collapsingTextHelper2.expandedFontCallback;
                    if (cancelableFontCallback2 != null) {
                        cancelableFontCallback2.cancelled = true;
                    }
                    if (collapsingTextHelper2.expandedTypefaceDefault != typeface) {
                        collapsingTextHelper2.expandedTypefaceDefault = typeface;
                        Typeface typefaceMaybeCopyWithFontWeightAdjustment2 = TypefaceUtils.maybeCopyWithFontWeightAdjustment(collapsingTextHelper2.view.getContext().getResources().getConfiguration(), typeface);
                        collapsingTextHelper2.expandedTypefaceBold = typefaceMaybeCopyWithFontWeightAdjustment2;
                        if (typefaceMaybeCopyWithFontWeightAdjustment2 == null) {
                            typefaceMaybeCopyWithFontWeightAdjustment2 = collapsingTextHelper2.expandedTypefaceDefault;
                        }
                        collapsingTextHelper2.expandedTypeface = typefaceMaybeCopyWithFontWeightAdjustment2;
                        collapsingTextHelper2.recalculate(false);
                    }
                    break;
            }
        }
    }

    public CollapsingTextHelper(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.view = collapsingToolbarLayout;
        TextPaint textPaint = new TextPaint(129);
        this.textPaint = textPaint;
        this.tmpPaint = new TextPaint(textPaint);
        this.collapsedBounds = new Rect();
        this.expandedBounds = new Rect();
        this.currentBounds = new RectF();
        float f = this.fadeModeStartFraction;
        this.fadeModeThresholdFraction = AndroidFlingSpline$$ExternalSyntheticOutline0.m(1.0f, f, 0.5f, f);
        maybeUpdateFontWeightAdjustment(collapsingToolbarLayout.getContext().getResources().getConfiguration());
    }

    public static int blendARGB(int i, float f, int i2) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), Math.round((Color.red(i2) * f) + (Color.red(i) * f2)), Math.round((Color.green(i2) * f) + (Color.green(i) * f2)), Math.round((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static float lerp(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return AnimationUtils.lerp(f, f2, f3);
    }

    public static boolean rectEquals(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    public final void calculateCurrentOffsets() {
        float f;
        float f2 = this.expandedFraction;
        if (this.fadeModeEnabled) {
            this.currentBounds.set(f2 < this.fadeModeThresholdFraction ? this.expandedBounds : this.collapsedBounds);
        } else {
            this.currentBounds.left = lerp(this.expandedBounds.left, this.collapsedBounds.left, f2, this.positionInterpolator);
            this.currentBounds.top = lerp(this.expandedDrawY, this.collapsedDrawY, f2, this.positionInterpolator);
            this.currentBounds.right = lerp(this.expandedBounds.right, this.collapsedBounds.right, f2, this.positionInterpolator);
            this.currentBounds.bottom = lerp(this.expandedBounds.bottom, this.collapsedBounds.bottom, f2, this.positionInterpolator);
        }
        boolean z = this.fadeModeEnabled;
        CollapsingToolbarLayout collapsingToolbarLayout = this.view;
        if (!z) {
            this.currentDrawX = lerp(this.expandedDrawX, this.collapsedDrawX, f2, this.positionInterpolator);
            this.currentDrawY = lerp(this.expandedDrawY, this.collapsedDrawY, f2, this.positionInterpolator);
            calculateUsingTextSize(f2, false);
            collapsingToolbarLayout.postInvalidateOnAnimation();
            f = f2;
        } else if (f2 < this.fadeModeThresholdFraction) {
            this.currentDrawX = this.expandedDrawX;
            this.currentDrawY = this.expandedDrawY;
            calculateUsingTextSize(0.0f, false);
            collapsingToolbarLayout.postInvalidateOnAnimation();
            f = 0.0f;
        } else {
            this.currentDrawX = this.collapsedDrawX;
            this.currentDrawY = this.collapsedDrawY - Math.max(0, this.currentOffsetY);
            calculateUsingTextSize(1.0f, false);
            collapsingToolbarLayout.postInvalidateOnAnimation();
            f = 1.0f;
        }
        FastOutSlowInInterpolator fastOutSlowInInterpolator = AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        this.collapsedTextBlend = 1.0f - lerp(0.0f, 1.0f, 1.0f - f2, fastOutSlowInInterpolator);
        collapsingToolbarLayout.postInvalidateOnAnimation();
        this.expandedTextBlend = lerp(1.0f, 0.0f, f2, fastOutSlowInInterpolator);
        collapsingToolbarLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.collapsedTextColor;
        ColorStateList colorStateList2 = this.expandedTextColor;
        if (colorStateList != colorStateList2) {
            this.textPaint.setColor(blendARGB(getCurrentColor(colorStateList2), f, getCurrentColor(this.collapsedTextColor)));
        } else {
            this.textPaint.setColor(getCurrentColor(colorStateList));
        }
        float f3 = this.collapsedLetterSpacing;
        float f4 = this.expandedLetterSpacing;
        if (f3 != f4) {
            this.textPaint.setLetterSpacing(lerp(f4, f3, f2, fastOutSlowInInterpolator));
        } else {
            this.textPaint.setLetterSpacing(f3);
        }
        this.currentShadowRadius = AnimationUtils.lerp(this.expandedShadowRadius, this.collapsedShadowRadius, f2);
        this.currentShadowDx = AnimationUtils.lerp(this.expandedShadowDx, this.collapsedShadowDx, f2);
        this.currentShadowDy = AnimationUtils.lerp(this.expandedShadowDy, this.collapsedShadowDy, f2);
        int iBlendARGB = blendARGB(getCurrentColor(this.expandedShadowColor), f2, getCurrentColor(this.collapsedShadowColor));
        this.currentShadowColor = iBlendARGB;
        this.textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, iBlendARGB);
        if (this.fadeModeEnabled) {
            int alpha = this.textPaint.getAlpha();
            float f5 = this.fadeModeThresholdFraction;
            this.textPaint.setAlpha((int) ((f2 <= f5 ? AnimationUtils.lerp(1.0f, 0.0f, this.fadeModeStartFraction, f5, f2) : AnimationUtils.lerp(0.0f, 1.0f, f5, 1.0f, f2)) * alpha));
            TextPaint textPaint = this.textPaint;
            textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, MaterialColors.compositeARGBWithAlpha(this.currentShadowColor, textPaint.getAlpha()));
        }
        collapsingToolbarLayout.postInvalidateOnAnimation();
    }

    public final void calculateUsingTextSize(float f, boolean z) {
        float f2;
        Typeface typeface;
        float f3;
        boolean z2;
        Layout.Alignment alignment;
        if (this.text == null) {
            return;
        }
        float fWidth = this.collapsedBounds.width();
        float fWidth2 = this.expandedBounds.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f2 = shouldTruncateCollapsedToSingleLine() ? this.collapsedTextSize : this.expandedTextSize;
            f3 = shouldTruncateCollapsedToSingleLine() ? this.collapsedLetterSpacing : this.expandedLetterSpacing;
            this.scale = shouldTruncateCollapsedToSingleLine() ? 1.0f : lerp(this.expandedTextSize, this.collapsedTextSize, f, this.textSizeInterpolator) / this.expandedTextSize;
            if (!shouldTruncateCollapsedToSingleLine()) {
                fWidth = fWidth2;
            }
            typeface = this.collapsedTypeface;
            fWidth2 = fWidth;
        } else {
            f2 = this.expandedTextSize;
            float f4 = this.expandedLetterSpacing;
            typeface = this.expandedTypeface;
            if (Math.abs(f - 0.0f) < 1.0E-5f) {
                this.scale = 1.0f;
            } else {
                this.scale = lerp(this.expandedTextSize, this.collapsedTextSize, f, this.textSizeInterpolator) / this.expandedTextSize;
            }
            float f5 = this.collapsedTextSize / this.expandedTextSize;
            float f6 = fWidth2 * f5;
            if (!z && !this.fadeModeEnabled && f6 > fWidth && shouldTruncateCollapsedToSingleLine()) {
                fWidth2 = Math.min(fWidth / f5, fWidth2);
            }
            f3 = f4;
        }
        int i = this.collapsedMaxLines;
        int i2 = f < 0.5f ? this.expandedMaxLines : i;
        if (fWidth2 > 0.0f) {
            boolean z3 = this.currentTextSize != f2;
            boolean z4 = this.currentLetterSpacing != f3;
            boolean z5 = this.currentTypeface != typeface;
            StaticLayout staticLayout = this.textLayout;
            boolean z6 = z3 || z4 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z5 || (this.currentMaxLines != i2) || this.boundsChanged;
            this.currentTextSize = f2;
            this.currentLetterSpacing = f3;
            this.currentTypeface = typeface;
            this.boundsChanged = false;
            this.currentMaxLines = i2;
            this.textPaint.setLinearText(this.scale != 1.0f);
            z2 = z6;
        } else {
            z2 = false;
        }
        if (this.textToDraw == null || z2) {
            this.textPaint.setTextSize(this.currentTextSize);
            this.textPaint.setTypeface(this.currentTypeface);
            this.textPaint.setLetterSpacing(this.currentLetterSpacing);
            CharSequence charSequence = this.text;
            boolean zIsRtl = this.view.getLayoutDirection() == 1;
            if (this.isRtlTextDirectionHeuristicsEnabled) {
                zIsRtl = (zIsRtl ? TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL : TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR).isRtl(charSequence.length(), charSequence);
            }
            this.isRtl = zIsRtl;
            if ((this.expandedMaxLines <= 1 && i <= 1) || (zIsRtl && !this.fadeModeEnabled)) {
                i2 = 1;
            }
            TextPaint textPaint = this.textPaint;
            CharSequence charSequenceEllipsize = this.text;
            float f7 = fWidth2 * (shouldTruncateCollapsedToSingleLine() ? 1.0f : this.scale);
            boolean z7 = this.isRtl;
            if (i2 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.expandedTextGravity, z7 ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.isRtl ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.isRtl ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            int i3 = (int) f7;
            int length = charSequenceEllipsize.length();
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
            TextUtils.TruncateAt truncateAt = this.titleTextEllipsize;
            float f8 = this.lineSpacingMultiplier;
            int i4 = this.hyphenationFrequency;
            CollapsingToolbarDelegate$$ExternalSyntheticLambda0 collapsingToolbarDelegate$$ExternalSyntheticLambda0 = this.staticLayoutBuilderConfigurer;
            if (charSequenceEllipsize == null) {
                charSequenceEllipsize = "";
            }
            int iMax = Math.max(0, i3);
            if (i2 == 1) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, truncateAt);
            }
            int iMin = Math.min(charSequenceEllipsize.length(), length);
            if (z7 && i2 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
            builderObtain.setAlignment(alignment);
            builderObtain.setIncludePad(false);
            builderObtain.setTextDirection(z7 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            if (truncateAt != null) {
                builderObtain.setEllipsize(truncateAt);
            }
            builderObtain.setMaxLines(i2);
            if (f8 != 1.0f) {
                builderObtain.setLineSpacing(0.0f, f8);
            }
            if (i2 > 1) {
                builderObtain.setHyphenationFrequency(i4);
            }
            if (collapsingToolbarDelegate$$ExternalSyntheticLambda0 != null) {
                builderObtain.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakWordStyle(1).build());
            }
            StaticLayout staticLayoutBuild = builderObtain.build();
            staticLayoutBuild.getClass();
            this.textLayout = staticLayoutBuild;
            this.textToDraw = staticLayoutBuild.getText();
        }
    }

    public final void draw(Canvas canvas) {
        int iSave = canvas.save();
        if (this.textToDraw == null || this.currentBounds.width() <= 0.0f || this.currentBounds.height() <= 0.0f) {
            return;
        }
        this.textPaint.setTextSize(this.currentTextSize);
        float f = this.currentDrawX;
        float f2 = this.currentDrawY;
        float f3 = this.scale;
        if (f3 != 1.0f && !this.fadeModeEnabled) {
            canvas.scale(f3, f3, f, f2);
        }
        if ((this.expandedMaxLines > 1 || this.collapsedMaxLines > 1) && ((!this.isRtl || this.fadeModeEnabled) && shouldTruncateCollapsedToSingleLine() && (!this.fadeModeEnabled || this.expandedFraction > this.fadeModeThresholdFraction))) {
            float lineStart = this.currentDrawX - this.textLayout.getLineStart(0);
            int alpha = this.textPaint.getAlpha();
            canvas.translate(lineStart, f2);
            if (!this.fadeModeEnabled) {
                this.textPaint.setAlpha((int) (this.expandedTextBlend * alpha));
                TextPaint textPaint = this.textPaint;
                textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, MaterialColors.compositeARGBWithAlpha(this.currentShadowColor, textPaint.getAlpha()));
                this.textLayout.draw(canvas);
            }
            if (!this.fadeModeEnabled) {
                this.textPaint.setAlpha((int) (this.collapsedTextBlend * alpha));
            }
            TextPaint textPaint2 = this.textPaint;
            textPaint2.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, MaterialColors.compositeARGBWithAlpha(this.currentShadowColor, textPaint2.getAlpha()));
            int lineBaseline = this.textLayout.getLineBaseline(0);
            CharSequence charSequence = this.textToDrawCollapsed;
            float f4 = lineBaseline;
            canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.textPaint);
            this.textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, this.currentShadowColor);
            if (!this.fadeModeEnabled) {
                String strTrim = this.textToDrawCollapsed.toString().trim();
                if (strTrim.endsWith("…")) {
                    strTrim = strTrim.substring(0, strTrim.length() - 1);
                }
                this.textPaint.setAlpha(alpha);
                canvas.drawText(strTrim, 0, Math.min(this.textLayout.getLineEnd(0), strTrim.length()), 0.0f, f4, (Paint) this.textPaint);
            }
        } else {
            canvas.translate(f, f2);
            this.textLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public final float getCollapsedFullSingleLineHeight() {
        TextPaint textPaint = this.tmpPaint;
        textPaint.setTextSize(this.collapsedTextSize);
        textPaint.setTypeface(this.collapsedTypeface);
        textPaint.setLetterSpacing(this.collapsedLetterSpacing);
        return this.tmpPaint.descent() + (-this.tmpPaint.ascent());
    }

    public final int getCurrentColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.state;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final float getExpandedTextFullSingleLineHeight() {
        TextPaint textPaint = this.tmpPaint;
        textPaint.setTextSize(this.expandedTextSize);
        textPaint.setTypeface(this.expandedTypeface);
        textPaint.setLetterSpacing(this.expandedLetterSpacing);
        return this.tmpPaint.descent() + (-this.tmpPaint.ascent());
    }

    public final void maybeUpdateFontWeightAdjustment(Configuration configuration) {
        Typeface typeface = this.collapsedTypefaceDefault;
        if (typeface != null) {
            this.collapsedTypefaceBold = TypefaceUtils.maybeCopyWithFontWeightAdjustment(configuration, typeface);
        }
        Typeface typeface2 = this.expandedTypefaceDefault;
        if (typeface2 != null) {
            this.expandedTypefaceBold = TypefaceUtils.maybeCopyWithFontWeightAdjustment(configuration, typeface2);
        }
        Typeface typeface3 = this.collapsedTypefaceBold;
        if (typeface3 == null) {
            typeface3 = this.collapsedTypefaceDefault;
        }
        this.collapsedTypeface = typeface3;
        Typeface typeface4 = this.expandedTypefaceBold;
        if (typeface4 == null) {
            typeface4 = this.expandedTypefaceDefault;
        }
        this.expandedTypeface = typeface4;
        recalculate(true);
    }

    public final void recalculate(boolean z) {
        float fMeasureText;
        float f;
        CollapsingToolbarLayout collapsingToolbarLayout = this.view;
        if ((collapsingToolbarLayout.getHeight() <= 0 || collapsingToolbarLayout.getWidth() <= 0) && !z) {
            return;
        }
        calculateUsingTextSize(1.0f, z);
        if (this.textToDraw != null && this.textLayout != null) {
            this.textToDrawCollapsed = shouldTruncateCollapsedToSingleLine() ? TextUtils.ellipsize(this.textToDraw, this.textPaint, this.textLayout.getWidth(), this.titleTextEllipsize) : this.textToDraw;
        }
        CharSequence charSequence = this.textToDrawCollapsed;
        if (charSequence != null) {
            this.collapsedTextWidth = this.textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            this.collapsedTextWidth = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.collapsedTextGravity, this.isRtl ? 1 : 0);
        Rect rect = this.collapsedBoundsForPlacement;
        if (rect == null) {
            rect = this.collapsedBounds;
        }
        int i = absoluteGravity & 112;
        if (i == 48) {
            this.collapsedDrawY = rect.top;
        } else if (i != 80) {
            this.collapsedDrawY = rect.centerY() - ((this.textPaint.descent() - this.textPaint.ascent()) / 2.0f);
        } else {
            this.collapsedDrawY = this.textPaint.ascent() + rect.bottom;
        }
        int i2 = absoluteGravity & 8388615;
        if (i2 == 1) {
            this.collapsedDrawX = rect.centerX() - (this.collapsedTextWidth / 2.0f);
        } else if (i2 != 5) {
            this.collapsedDrawX = rect.left;
        } else {
            this.collapsedDrawX = rect.right - this.collapsedTextWidth;
        }
        if (this.collapsedTextWidth <= this.collapsedBounds.width()) {
            float f2 = this.collapsedDrawX;
            float fMax = Math.max(0.0f, this.collapsedBounds.left - f2) + f2;
            this.collapsedDrawX = fMax;
            this.collapsedDrawX = Math.min(0.0f, this.collapsedBounds.right - (this.collapsedTextWidth + fMax)) + fMax;
        }
        if (getCollapsedFullSingleLineHeight() <= this.collapsedBounds.height()) {
            float f3 = this.collapsedDrawY;
            float fMax2 = Math.max(0.0f, this.collapsedBounds.top - f3) + f3;
            this.collapsedDrawY = fMax2;
            float f4 = this.collapsedBounds.bottom;
            int i3 = this.collapsedHeight;
            if (i3 != -1) {
                f = i3;
            } else {
                TextPaint textPaint = this.tmpPaint;
                textPaint.setTextSize(this.collapsedTextSize);
                textPaint.setTypeface(this.collapsedTypeface);
                textPaint.setLetterSpacing(this.collapsedLetterSpacing);
                f = -this.tmpPaint.ascent();
            }
            this.collapsedDrawY = Math.min(0.0f, f4 - (f + fMax2)) + fMax2;
        }
        calculateUsingTextSize(0.0f, z);
        float height = this.textLayout != null ? r14.getHeight() : 0.0f;
        StaticLayout staticLayout = this.textLayout;
        if (staticLayout == null || this.expandedMaxLines <= 1) {
            CharSequence charSequence2 = this.textToDraw;
            fMeasureText = charSequence2 != null ? this.textPaint.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout.getWidth();
        }
        StaticLayout staticLayout2 = this.textLayout;
        this.expandedLineCount = staticLayout2 != null ? staticLayout2.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.expandedTextGravity, this.isRtl ? 1 : 0);
        int i4 = absoluteGravity2 & 112;
        if (i4 == 48) {
            this.expandedDrawY = this.expandedBounds.top;
        } else if (i4 != 80) {
            this.expandedDrawY = this.expandedBounds.centerY() - (height / 2.0f);
        } else {
            this.expandedDrawY = (this.expandedBounds.bottom - height) + (this.alignBaselineAtBottom ? this.textPaint.descent() : 0.0f);
        }
        int i5 = absoluteGravity2 & 8388615;
        if (i5 == 1) {
            this.expandedDrawX = this.expandedBounds.centerX() - (fMeasureText / 2.0f);
        } else if (i5 != 5) {
            this.expandedDrawX = this.expandedBounds.left;
        } else {
            this.expandedDrawX = this.expandedBounds.right - fMeasureText;
        }
        calculateUsingTextSize(this.expandedFraction, false);
        collapsingToolbarLayout.postInvalidateOnAnimation();
        calculateCurrentOffsets();
    }

    public final void setCollapsedBounds(int i, int i2, int i3, int i4) {
        if (rectEquals(this.collapsedBounds, i, i2, i3, i4)) {
            return;
        }
        this.collapsedBounds.set(i, i2, i3, i4);
        this.boundsChanged = true;
    }

    public final void setCollapsedBoundsForOffsets(int i, int i2, int i3, int i4) {
        if (this.collapsedBoundsForPlacement == null) {
            this.collapsedBoundsForPlacement = new Rect(i, i2, i3, i4);
            this.boundsChanged = true;
        }
        if (rectEquals(this.collapsedBoundsForPlacement, i, i2, i3, i4)) {
            return;
        }
        this.collapsedBoundsForPlacement.set(i, i2, i3, i4);
        this.boundsChanged = true;
    }

    public final void setCollapsedTextAppearance(int i) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.view;
        TextAppearance textAppearance = new TextAppearance(i, collapsingToolbarLayout.getContext());
        ColorStateList colorStateList = textAppearance.textColor;
        if (colorStateList != null) {
            this.collapsedTextColor = colorStateList;
        }
        float f = textAppearance.textSize;
        if (f != 0.0f) {
            this.collapsedTextSize = f;
        }
        ColorStateList colorStateList2 = textAppearance.shadowColor;
        if (colorStateList2 != null) {
            this.collapsedShadowColor = colorStateList2;
        }
        this.collapsedShadowDx = textAppearance.shadowDx;
        this.collapsedShadowDy = textAppearance.shadowDy;
        this.collapsedShadowRadius = textAppearance.shadowRadius;
        this.collapsedLetterSpacing = textAppearance.letterSpacing;
        CancelableFontCallback cancelableFontCallback = this.collapsedFontCallback;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.cancelled = true;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        textAppearance.createFallbackFont();
        this.collapsedFontCallback = new CancelableFontCallback(anonymousClass1, textAppearance.font);
        textAppearance.getFontAsync(collapsingToolbarLayout.getContext(), this.collapsedFontCallback);
        recalculate(false);
    }

    public final void setExpandedBounds(boolean z, int i, int i2, int i3, int i4) {
        if (rectEquals(this.expandedBounds, i, i2, i3, i4) && z == this.alignBaselineAtBottom) {
            return;
        }
        this.expandedBounds.set(i, i2, i3, i4);
        this.boundsChanged = true;
        this.alignBaselineAtBottom = z;
    }

    public final void setExpandedTextAppearance(int i) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.view;
        TextAppearance textAppearance = new TextAppearance(i, collapsingToolbarLayout.getContext());
        ColorStateList colorStateList = textAppearance.textColor;
        if (colorStateList != null) {
            this.expandedTextColor = colorStateList;
        }
        float f = textAppearance.textSize;
        if (f != 0.0f) {
            this.expandedTextSize = f;
        }
        ColorStateList colorStateList2 = textAppearance.shadowColor;
        if (colorStateList2 != null) {
            this.expandedShadowColor = colorStateList2;
        }
        this.expandedShadowDx = textAppearance.shadowDx;
        this.expandedShadowDy = textAppearance.shadowDy;
        this.expandedShadowRadius = textAppearance.shadowRadius;
        this.expandedLetterSpacing = textAppearance.letterSpacing;
        CancelableFontCallback cancelableFontCallback = this.expandedFontCallback;
        int i2 = 1;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.cancelled = true;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        textAppearance.createFallbackFont();
        this.expandedFontCallback = new CancelableFontCallback(anonymousClass1, textAppearance.font);
        textAppearance.getFontAsync(collapsingToolbarLayout.getContext(), this.expandedFontCallback);
        recalculate(false);
    }

    public final boolean shouldTruncateCollapsedToSingleLine() {
        return this.collapsedMaxLines == 1;
    }
}
