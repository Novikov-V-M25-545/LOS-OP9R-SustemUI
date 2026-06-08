package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider;
import com.android.wm.shell.R;
import com.google.android.material.slider.Slider;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class AmbientVolumeLayout extends LinearLayout implements AmbientVolumeUi {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ImageView mExpandIcon;
    public boolean mExpandable;
    public boolean mExpanded;
    public int mLaunchSourceId;
    public AmbientVolumeUiController mListener;
    public final Map mSideToMuteStateMap;
    public final HashBiMap mSideToSliderMap;
    public final AmbientVolumeLayout$$ExternalSyntheticLambda0 mSliderOnChangeListener;
    public HearingDevicesUiEventLogger mUiEventLogger;
    public final ImageView mVolumeIcon;
    public int mVolumeLevel;

    public AmbientVolumeLayout(Context context) {
        this(context, null);
    }

    public final void createSlider(int i) {
        if (this.mSideToSliderMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        Context context = ((LinearLayout) this).mContext;
        AmbientVolumeSlider ambientVolumeSlider = new AmbientVolumeSlider(context, null, 0, 0);
        ArrayList arrayList = new ArrayList();
        ambientVolumeSlider.mChangeListeners = arrayList;
        AmbientVolumeSlider.AnonymousClass1 anonymousClass1 = new AmbientVolumeSlider.AnonymousClass1();
        anonymousClass1.this$0 = ambientVolumeSlider;
        VarHandle.storeStoreFence();
        ambientVolumeSlider.mSliderTouchListener = anonymousClass1;
        AmbientVolumeSlider.AnonymousClass2 anonymousClass2 = new AmbientVolumeSlider.AnonymousClass2();
        anonymousClass2.this$0 = ambientVolumeSlider;
        VarHandle.storeStoreFence();
        ambientVolumeSlider.mSliderChangeListener = anonymousClass2;
        ambientVolumeSlider.mTrackingTouch = false;
        LinearLayout.inflate(context, R.layout.hearing_device_ambient_volume_slider, ambientVolumeSlider);
        TextView textView = (TextView) ambientVolumeSlider.requireViewById(R.id.ambient_volume_slider_title);
        ambientVolumeSlider.mTitle = textView;
        Slider slider = (Slider) ambientVolumeSlider.requireViewById(R.id.ambient_volume_slider);
        ambientVolumeSlider.mSlider = slider;
        slider.touchListeners.add(anonymousClass1);
        slider.changeListeners.add(anonymousClass2);
        ambientVolumeSlider.setFocusable(false);
        ambientVolumeSlider.setClickable(false);
        slider.setFocusable(false);
        slider.setClickable(false);
        VarHandle.storeStoreFence();
        AmbientVolumeLayout$$ExternalSyntheticLambda0 ambientVolumeLayout$$ExternalSyntheticLambda0 = this.mSliderOnChangeListener;
        if (ambientVolumeLayout$$ExternalSyntheticLambda0 != null) {
            arrayList.add(ambientVolumeLayout$$ExternalSyntheticLambda0);
        }
        if (i == 0) {
            String string = ((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_control_left);
            textView.setText(string);
            textView.setVisibility(TextUtils.isEmpty(string) ? 8 : 0);
            ambientVolumeSlider.setContentDescription(((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_control_left));
            String string2 = ((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_control_left_description);
            if (slider != null) {
                slider.setContentDescription(string2);
            }
        } else if (i == 1) {
            String string3 = ((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_control_right);
            textView.setText(string3);
            textView.setVisibility(TextUtils.isEmpty(string3) ? 8 : 0);
            ambientVolumeSlider.setContentDescription(((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_control_right));
            String string4 = ((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_control_right_description);
            if (slider != null) {
                slider.setContentDescription(string4);
            }
        } else {
            String string5 = ((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_control_description);
            if (slider != null) {
                slider.setContentDescription(string5);
            }
        }
        this.mSideToSliderMap.put(Integer.valueOf(i), ambientVolumeSlider);
    }

    public ImageView getExpandIcon() {
        return this.mExpandIcon;
    }

    public Map getSliders() {
        return this.mSideToSliderMap;
    }

    public ImageView getVolumeIcon() {
        return this.mVolumeIcon;
    }

    public final int getVolumeLevel(int i) {
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) this.mSideToSliderMap.get(Integer.valueOf(i));
        if (ambientVolumeSlider == null || !ambientVolumeSlider.mSlider.isEnabled() || !ambientVolumeSlider.mSlider.isEnabled()) {
            return 0;
        }
        Slider slider = ambientVolumeSlider.mSlider;
        double d = slider.valueFrom;
        return (int) Math.ceil((((double) slider.getValue()) - d) / ((((double) slider.valueTo) - d) / 4.0d));
    }

    public final boolean isMutable() {
        return this.mSideToMuteStateMap.values().stream().anyMatch(new AmbientVolumeLayout$$ExternalSyntheticLambda5(0));
    }

    public final boolean isMuted() {
        return this.mSideToMuteStateMap.values().stream().allMatch(new AmbientVolumeLayout$$ExternalSyntheticLambda5(1));
    }

    public final void setSliderEnabled(int i, boolean z) {
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) this.mSideToSliderMap.get(Integer.valueOf(i));
        if (ambientVolumeSlider != null) {
            ambientVolumeSlider.setEnabled(z);
            if (!z) {
                Slider slider = ambientVolumeSlider.mSlider;
                slider.setValue(slider.valueFrom);
            }
            updateVolumeLevel();
        }
    }

    public final void setSliderMuteState(int i, int i2) {
        if (i == 999) {
            Set setKeySet = this.mSideToSliderMap.keySet();
            AmbientVolumeLayout$$ExternalSyntheticLambda4 ambientVolumeLayout$$ExternalSyntheticLambda4 = new AmbientVolumeLayout$$ExternalSyntheticLambda4();
            ambientVolumeLayout$$ExternalSyntheticLambda4.f$0 = this;
            ambientVolumeLayout$$ExternalSyntheticLambda4.f$1 = i2;
            VarHandle.storeStoreFence();
            setKeySet.forEach(ambientVolumeLayout$$ExternalSyntheticLambda4);
            return;
        }
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) this.mSideToSliderMap.get(Integer.valueOf(i));
        if (ambientVolumeSlider != null) {
            ((ArrayMap) this.mSideToMuteStateMap).put(Integer.valueOf(i), Integer.valueOf(i2));
            if (i2 == 1) {
                Slider slider = ambientVolumeSlider.mSlider;
                slider.setValue(slider.valueFrom);
            }
            AmbientVolumeSlider ambientVolumeSlider2 = (AmbientVolumeSlider) this.mSideToSliderMap.get(999);
            if (isMuted() && ambientVolumeSlider2 != null) {
                Slider slider2 = ambientVolumeSlider2.mSlider;
                slider2.setValue(slider2.valueFrom);
            }
            updateVolumeLevel();
        }
    }

    public final void updateExpandIcon() {
        this.mExpandIcon.setVisibility(this.mExpandable ? 0 : 8);
        this.mExpandIcon.setRotation(this.mExpanded ? 180.0f : 0.0f);
        if (this.mExpandable) {
            this.mExpandIcon.setContentDescription(((LinearLayout) this).mContext.getString(this.mExpanded ? R.string.hearing_devices_ambient_collapse_controls : R.string.hearing_devices_ambient_expand_controls));
        } else {
            this.mExpandIcon.setContentDescription(null);
        }
    }

    public final void updateVolumeIcon() {
        this.mVolumeIcon.setImageLevel(this.mVolumeLevel);
        if (isMutable()) {
            this.mVolumeIcon.setContentDescription(((LinearLayout) this).mContext.getString(isMuted() ? R.string.hearing_devices_ambient_unmute : R.string.hearing_devices_ambient_mute));
            this.mVolumeIcon.setImportantForAccessibility(1);
        } else {
            this.mVolumeIcon.setContentDescription(null);
            this.mVolumeIcon.setImportantForAccessibility(2);
        }
    }

    public final void updateVolumeLevel() {
        int volumeLevel;
        int volumeLevel2;
        if (this.mExpanded) {
            volumeLevel = getVolumeLevel(0);
            volumeLevel2 = getVolumeLevel(1);
        } else {
            volumeLevel = getVolumeLevel(999);
            volumeLevel2 = volumeLevel;
        }
        this.mVolumeLevel = Math.min(Math.max((volumeLevel * 5) + volumeLevel2, 0), 24);
        updateVolumeIcon();
    }

    public AmbientVolumeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AmbientVolumeLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public AmbientVolumeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSideToSliderMap = HashBiMap.create();
        this.mSideToMuteStateMap = new ArrayMap();
        this.mExpandable = true;
        this.mExpanded = false;
        this.mVolumeLevel = 24;
        AmbientVolumeLayout$$ExternalSyntheticLambda0 ambientVolumeLayout$$ExternalSyntheticLambda0 = new AmbientVolumeLayout$$ExternalSyntheticLambda0();
        ambientVolumeLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSliderOnChangeListener = ambientVolumeLayout$$ExternalSyntheticLambda0;
        LinearLayout.inflate(context, R.layout.hearing_device_ambient_volume_layout, this);
        ImageView imageView = (ImageView) requireViewById(R.id.ambient_volume_icon);
        this.mVolumeIcon = imageView;
        imageView.setImageResource(R.drawable.ic_ambient_volume);
        ImageView imageView2 = this.mVolumeIcon;
        AmbientVolumeLayout$$ExternalSyntheticLambda1 ambientVolumeLayout$$ExternalSyntheticLambda1 = new AmbientVolumeLayout$$ExternalSyntheticLambda1(0);
        ambientVolumeLayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        imageView2.setOnClickListener(ambientVolumeLayout$$ExternalSyntheticLambda1);
        updateVolumeIcon();
        ImageView imageView3 = (ImageView) requireViewById(R.id.ambient_expand_icon);
        this.mExpandIcon = imageView3;
        AmbientVolumeLayout$$ExternalSyntheticLambda1 ambientVolumeLayout$$ExternalSyntheticLambda12 = new AmbientVolumeLayout$$ExternalSyntheticLambda1(1);
        ambientVolumeLayout$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        imageView3.setOnClickListener(ambientVolumeLayout$$ExternalSyntheticLambda12);
        updateExpandIcon();
    }
}
