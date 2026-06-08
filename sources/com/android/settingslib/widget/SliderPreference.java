package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R$styleable;
import com.android.wm.shell.R;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.Slider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class SliderPreference extends Preference {
    public final boolean mAdjustable;
    public final AnonymousClass3 mChangeListener;
    public final int mIconEndContentDescriptionId;
    public final int mIconEndId;
    public final int mIconStartContentDescriptionId;
    public final int mIconStartId;
    public int mMax;
    public int mMin;
    public final boolean mShowSliderValue;
    public Slider mSlider;
    public int mSliderIncrement;
    public final AnonymousClass1 mSliderKeyListener;
    public int mSliderValue;
    public final int mTextEndId;
    public final int mTextStartId;
    public final int mThumbElevation;
    public final int mThumbHeight;
    public final int mThumbStrokeWidth;
    public final int mThumbTrackGapSize;
    public final int mThumbWidth;
    public final int mTickRadius;
    public final AnonymousClass2 mTouchListener;
    public final int mTrackHeight;
    public final int mTrackInsideCornerSize;
    public final int mTrackStopIndicatorSize;
    public boolean mTrackingTouch;
    public final boolean mUpdatesContinuously;

    /* JADX INFO: renamed from: com.android.settingslib.widget.SliderPreference$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnKeyListener {
        public /* synthetic */ SliderPreference this$0;

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SliderPreference sliderPreference = this.this$0;
            if ((!sliderPreference.mAdjustable && (i == 21 || i == 22)) || i == 23 || i == 66) {
                return false;
            }
            Slider slider = sliderPreference.mSlider;
            if (slider != null) {
                return slider.onKeyDown(i, keyEvent);
            }
            Log.e("SliderPreference", "Slider view is null and hence cannot be adjusted.");
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.widget.SliderPreference$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Slider.OnSliderTouchListener {
        public /* synthetic */ SliderPreference this$0;

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStartTrackingTouch(BaseSlider baseSlider) {
            this.this$0.mTrackingTouch = true;
        }

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStopTrackingTouch(BaseSlider baseSlider) {
            Slider slider = (Slider) baseSlider;
            SliderPreference sliderPreference = this.this$0;
            sliderPreference.mTrackingTouch = false;
            if (((int) slider.getValue()) != sliderPreference.mSliderValue) {
                sliderPreference.syncValueInternal(slider);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.widget.SliderPreference$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Slider.OnChangeListener {
        public /* synthetic */ SliderPreference this$0;

        @Override // com.google.android.material.slider.Slider.OnChangeListener
        public final void onValueChange(BaseSlider baseSlider, float f, boolean z) {
            Slider slider = (Slider) baseSlider;
            SliderPreference sliderPreference = this.this$0;
            if (z) {
                if (sliderPreference.mUpdatesContinuously || !sliderPreference.mTrackingTouch) {
                    sliderPreference.syncValueInternal(slider);
                }
            }
        }
    }

    public SliderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.itemView.setOnKeyListener(this.mSliderKeyListener);
        preferenceViewHolder.itemView.setClickable(false);
        Slider slider = (Slider) preferenceViewHolder.findViewById(R.id.slider);
        this.mSlider = slider;
        if (slider == null) {
            Log.e("SliderPreference", "Slider is null in onBindViewHolder.");
            return;
        }
        if (this.mShowSliderValue) {
            if (slider.labelBehavior != 0) {
                slider.labelBehavior = 0;
                slider.updateWidgetLayout(true);
            }
        } else if (slider.labelBehavior != 2) {
            slider.labelBehavior = 2;
            slider.updateWidgetLayout(true);
        }
        int i = this.mSliderIncrement;
        if (i != 0) {
            this.mSlider.setStepSize(i);
            Slider slider2 = this.mSlider;
            slider2.getClass();
            if (slider2.tickVisibilityMode != 2) {
                slider2.tickVisibilityMode = 2;
                slider2.postInvalidate();
            }
        } else {
            this.mSliderIncrement = (int) this.mSlider.stepSize;
        }
        CharSequence charSequence = this.mTitle;
        if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(charSequence)) {
            preferenceViewHolder.itemView.setContentDescription(charSequence);
        } else {
            preferenceViewHolder.itemView.setContentDescription(null);
        }
        if (TextUtils.isEmpty(null)) {
            this.mSlider.setStateDescription(null);
        } else {
            this.mSlider.setStateDescription(null);
        }
        Slider slider3 = this.mSlider;
        slider3.valueFrom = this.mMin;
        slider3.dirtyConfig = true;
        slider3.postInvalidate();
        Slider slider4 = this.mSlider;
        slider4.valueTo = this.mMax;
        slider4.dirtyConfig = true;
        slider4.postInvalidate();
        this.mSlider.setValue(this.mSliderValue);
        this.mSlider.touchListeners.clear();
        this.mSlider.touchListeners.add(this.mTouchListener);
        this.mSlider.changeListeners.clear();
        this.mSlider.changeListeners.add(this.mChangeListener);
        this.mSlider.setEnabled(isEnabled());
        this.mSlider.setClickable(this.mSelectable);
        if (SettingsThemeHelper.isExpressiveTheme(this.mContext)) {
            Slider slider5 = this.mSlider;
            int i2 = this.mTrackHeight;
            if (slider5.trackThickness != i2) {
                slider5.trackThickness = i2;
                slider5.inactiveTrackPaint.setStrokeWidth(i2);
                slider5.activeTrackPaint.setStrokeWidth(slider5.trackThickness);
                slider5.updateWidgetLayout(false);
            }
            Slider slider6 = this.mSlider;
            int i3 = this.mTrackInsideCornerSize;
            if (slider6.trackInsideCornerSize != i3) {
                slider6.trackInsideCornerSize = i3;
                slider6.invalidate();
            }
            Slider slider7 = this.mSlider;
            int i4 = this.mTrackStopIndicatorSize;
            if (slider7.trackStopIndicatorSize != i4) {
                slider7.trackStopIndicatorSize = i4;
                slider7.stopIndicatorPaint.setStrokeWidth(i4);
                slider7.invalidate();
            }
            this.mSlider.setThumbWidth(this.mThumbWidth);
            this.mSlider.setThumbHeight(this.mThumbHeight);
            this.mSlider.defaultThumbDrawable.setElevation(this.mThumbElevation);
            Slider slider8 = this.mSlider;
            float f = this.mThumbStrokeWidth;
            MaterialShapeDrawable materialShapeDrawable = slider8.defaultThumbDrawable;
            materialShapeDrawable.drawableState.strokeWidth = f;
            materialShapeDrawable.invalidateSelf();
            slider8.postInvalidate();
            Slider slider9 = this.mSlider;
            int i5 = this.mThumbTrackGapSize;
            if (slider9.thumbTrackGapSize != i5) {
                slider9.thumbTrackGapSize = i5;
                slider9.invalidate();
            }
            Slider slider10 = this.mSlider;
            int i6 = this.mTickRadius;
            if (slider10.tickActiveRadius != i6) {
                slider10.tickActiveRadius = i6;
                slider10.activeTicksPaint.setStrokeWidth(i6 * 2);
                slider10.updateWidgetLayout(false);
            }
            Slider slider11 = this.mSlider;
            int i7 = this.mTickRadius;
            if (slider11.tickInactiveRadius != i7) {
                slider11.tickInactiveRadius = i7;
                slider11.inactiveTicksPaint.setStrokeWidth(i7 * 2);
                slider11.updateWidgetLayout(false);
            }
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.text1);
        int i8 = this.mTextStartId;
        if (i8 > 0 && textView != null) {
            textView.setText(i8);
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(android.R.id.text2);
        int i9 = this.mTextEndId;
        if (i9 > 0 && textView2 != null) {
            textView2.setText(i9);
        }
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.label_frame);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility((this.mTextStartId > 0 || this.mTextEndId > 0) ? 0 : 8);
        }
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R.id.icon_start);
        if (imageView != null && (viewGroup2 = (ViewGroup) imageView.getParent()) != null) {
            if (this.mIconStartId == 0 || this.mSliderIncrement == 0) {
                viewGroup2.setVisibility(8);
            } else {
                if (imageView.getDrawable() == null) {
                    imageView.setImageResource(this.mIconStartId);
                }
                if (this.mIconStartContentDescriptionId != 0) {
                    viewGroup2.setContentDescription(viewGroup2.getContext().getString(this.mIconStartContentDescriptionId));
                }
                SliderPreference$$ExternalSyntheticLambda0 sliderPreference$$ExternalSyntheticLambda0 = new SliderPreference$$ExternalSyntheticLambda0(0);
                sliderPreference$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                viewGroup2.setOnClickListener(sliderPreference$$ExternalSyntheticLambda0);
                viewGroup2.setVisibility(0);
                boolean z = this.mSliderValue > this.mMin;
                imageView.setEnabled(z);
                viewGroup2.setEnabled(z);
            }
        }
        ImageView imageView2 = (ImageView) preferenceViewHolder.findViewById(R.id.icon_end);
        if (imageView2 == null || (viewGroup = (ViewGroup) imageView2.getParent()) == null) {
            return;
        }
        if (this.mIconEndId == 0 || this.mSliderIncrement == 0) {
            viewGroup.setVisibility(8);
            return;
        }
        if (imageView2.getDrawable() == null) {
            imageView2.setImageResource(this.mIconEndId);
        }
        if (this.mIconEndContentDescriptionId != 0) {
            viewGroup.setContentDescription(viewGroup.getContext().getString(this.mIconEndContentDescriptionId));
        }
        SliderPreference$$ExternalSyntheticLambda0 sliderPreference$$ExternalSyntheticLambda02 = new SliderPreference$$ExternalSyntheticLambda0(1);
        sliderPreference$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(sliderPreference$$ExternalSyntheticLambda02);
        viewGroup.setVisibility(0);
        boolean z2 = this.mSliderValue < this.mMax;
        imageView2.setEnabled(z2);
        viewGroup.setEnabled(z2);
    }

    @Override // androidx.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mSliderValue = savedState.mSliderValue;
        this.mMin = savedState.mMin;
        this.mMax = savedState.mMax;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public final Parcelable onSaveInstanceState() {
        super.onSaveInstanceState();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.mPersistent) {
            return absSavedState;
        }
        SavedState savedState = new SavedState();
        savedState.mSliderValue = this.mSliderValue;
        savedState.mMin = this.mMin;
        savedState.mMax = this.mMax;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void onSetInitialValue(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        setValueInternal$1(getPersistedInt(((Integer) obj).intValue()), true);
    }

    public final void setValueInternal$1(int i, boolean z) {
        int i2 = this.mMin;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.mMax;
        if (i > i3) {
            i = i3;
        }
        if (i != this.mSliderValue) {
            this.mSliderValue = i;
            persistInt(i);
            if (z) {
                notifyChanged();
            }
        }
    }

    public final void syncValueInternal(Slider slider) {
        int value = (int) slider.getValue();
        if (value != this.mSliderValue) {
            if (callChangeListener(Integer.valueOf(value))) {
                setValueInternal$1(value, false);
            } else {
                slider.setValue(this.mSliderValue);
            }
        }
    }

    public SliderPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSliderKeyListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mChangeListener = anonymousClass3;
        this.mLayoutResId = R.layout.settingslib_expressive_preference_slider;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeekBarPreference, i, 0);
        this.mMin = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i3 = this.mMin;
        i2 = i2 < i3 ? i3 : i2;
        if (i2 != this.mMax) {
            this.mMax = i2;
            notifyChanged();
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i4 != this.mSliderIncrement) {
            this.mSliderIncrement = Math.min(this.mMax - this.mMin, Math.abs(i4));
            notifyChanged();
        }
        this.mAdjustable = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.mShowSliderValue = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.mUpdatesContinuously = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.android.settingslib.widget.preference.slider.R$styleable.SliderPreference);
        this.mTextStartId = typedArrayObtainStyledAttributes2.getResourceId(5, 0);
        this.mTextEndId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        this.mIconStartId = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
        this.mIconEndId = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        this.mIconStartContentDescriptionId = typedArrayObtainStyledAttributes2.getResourceId(3, 0);
        this.mIconEndContentDescriptionId = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        Resources resources = context.getResources();
        this.mTrackHeight = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_track_height);
        this.mTrackInsideCornerSize = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_track_inside_corner_size);
        this.mTrackStopIndicatorSize = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_track_stop_indicator_size);
        this.mThumbWidth = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_width);
        this.mThumbHeight = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_height);
        this.mThumbElevation = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_elevation);
        this.mThumbStrokeWidth = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_stroke_width);
        this.mThumbTrackGapSize = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_track_gap_size);
        this.mTickRadius = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_tick_radius);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1();
        public int mMax;
        public int mMin;
        public int mSliderValue;

        /* JADX INFO: renamed from: com.android.settingslib.widget.SliderPreference$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mSliderValue = parcel.readInt();
            this.mMin = parcel.readInt();
            this.mMax = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mSliderValue);
            parcel.writeInt(this.mMin);
            parcel.writeInt(this.mMax);
        }

        public SavedState() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }
}
