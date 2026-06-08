package com.android.systemui.common.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.android.systemui.res.R$styleable;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarWithIconButtonsView extends LinearLayout {
    public final ImageView mIconEnd;
    public final ImageView mIconStart;
    public final int mSeekBarChangeMagnitude;
    public final SeekBarChangeListener mSeekBarListener;
    public final SeekBar mSeekbar;
    public boolean mSetProgressFromButtonFlag;
    public String[] mStateLabels;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnSeekBarWithIconButtonsChangeListener extends SeekBar.OnSeekBarChangeListener {
        void onUserInteractionFinalized(SeekBar seekBar, int i);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class SeekBarChangeListener implements SeekBar.OnSeekBarChangeListener {
        public OnSeekBarWithIconButtonsChangeListener mOnSeekBarChangeListener;
        public boolean mSeekByTouch;
        public /* synthetic */ SeekBarWithIconButtonsView this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            SeekBarWithIconButtonsView seekBarWithIconButtonsView = this.this$0;
            if (seekBarWithIconButtonsView.mStateLabels != null) {
                SeekBar seekBar2 = seekBarWithIconButtonsView.mSeekbar;
                int progress = seekBar2.getProgress();
                String[] strArr = seekBarWithIconButtonsView.mStateLabels;
                seekBar2.setStateDescription(progress < strArr.length ? strArr[seekBarWithIconButtonsView.mSeekbar.getProgress()] : "");
            }
            OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarWithIconButtonsChangeListener != null) {
                SeekBarWithIconButtonsView seekBarWithIconButtonsView2 = this.this$0;
                if (seekBarWithIconButtonsView2.mSetProgressFromButtonFlag) {
                    seekBarWithIconButtonsView2.mSetProgressFromButtonFlag = false;
                    onSeekBarWithIconButtonsChangeListener.onProgressChanged(seekBar, i, true);
                    this.mOnSeekBarChangeListener.onUserInteractionFinalized(seekBar, 1);
                } else {
                    onSeekBarWithIconButtonsChangeListener.onProgressChanged(seekBar, i, z);
                    if (!this.mSeekByTouch && z) {
                        this.mOnSeekBarChangeListener.onUserInteractionFinalized(seekBar, 0);
                    }
                }
            }
            this.this$0.updateIconViewIfNeeded(i);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            this.mSeekByTouch = true;
            OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarWithIconButtonsChangeListener != null) {
                onSeekBarWithIconButtonsChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            this.mSeekByTouch = false;
            OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarWithIconButtonsChangeListener != null) {
                onSeekBarWithIconButtonsChangeListener.onStopTrackingTouch(seekBar);
                this.mOnSeekBarChangeListener.onUserInteractionFinalized(seekBar, 0);
            }
        }
    }

    public SeekBarWithIconButtonsView(Context context) {
        this(context, null);
    }

    public OnSeekBarWithIconButtonsChangeListener getOnSeekBarWithIconButtonsChangeListener() {
        return this.mSeekBarListener.mOnSeekBarChangeListener;
    }

    public int getProgress() {
        return this.mSeekbar.getProgress();
    }

    public SeekBarChangeListener getSeekBarChangeListener() {
        return this.mSeekBarListener;
    }

    public SeekBar getSeekbar() {
        return this.mSeekbar;
    }

    public final void setProgress(int i) {
        this.mSeekbar.setProgress(i);
        updateIconViewIfNeeded(this.mSeekbar.getProgress());
    }

    public final void updateIconViewIfNeeded(int i) {
        ImageView imageView = this.mIconStart;
        boolean z = i > 0;
        imageView.setEnabled(z);
        ((ViewGroup) imageView.getParent()).setEnabled(z);
        ImageView imageView2 = this.mIconEnd;
        boolean z2 = i < this.mSeekbar.getMax();
        imageView2.setEnabled(z2);
        ((ViewGroup) imageView2.getParent()).setEnabled(z2);
    }

    public SeekBarWithIconButtonsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeekBarWithIconButtonsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SeekBarWithIconButtonsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSeekBarChangeMagnitude = 1;
        this.mSetProgressFromButtonFlag = false;
        SeekBarChangeListener seekBarChangeListener = new SeekBarChangeListener();
        seekBarChangeListener.this$0 = this;
        seekBarChangeListener.mOnSeekBarChangeListener = null;
        seekBarChangeListener.mSeekByTouch = false;
        VarHandle.storeStoreFence();
        this.mSeekBarListener = seekBarChangeListener;
        this.mStateLabels = null;
        LayoutInflater.from(context).inflate(R.layout.seekbar_with_icon_buttons, (ViewGroup) this, true);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.icon_start_frame);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.icon_end_frame);
        this.mIconStart = (ImageView) findViewById(R.id.icon_start);
        this.mIconEnd = (ImageView) findViewById(R.id.icon_end);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekbar);
        this.mSeekbar = seekBar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeekBarWithIconButtonsView_Layout, i, i2);
            int i3 = typedArrayObtainStyledAttributes.getInt(2, 6);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, 0);
            seekBar.setMax(i3);
            setProgress(i4);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                viewGroup.setContentDescription(context.getString(resourceId));
            }
            if (resourceId2 != 0) {
                viewGroup2.setContentDescription(context.getString(resourceId2));
            }
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
            if (resourceId3 != 0) {
                seekBar.setTickMark(getResources().getDrawable(resourceId3));
            }
            this.mSeekBarChangeMagnitude = typedArrayObtainStyledAttributes.getInt(4, 1);
        } else {
            seekBar.setMax(6);
            setProgress(0);
        }
        seekBar.setOnSeekBarChangeListener(seekBarChangeListener);
        SeekBarWithIconButtonsView$$ExternalSyntheticLambda0 seekBarWithIconButtonsView$$ExternalSyntheticLambda0 = new SeekBarWithIconButtonsView$$ExternalSyntheticLambda0(0);
        seekBarWithIconButtonsView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(seekBarWithIconButtonsView$$ExternalSyntheticLambda0);
        SeekBarWithIconButtonsView$$ExternalSyntheticLambda0 seekBarWithIconButtonsView$$ExternalSyntheticLambda02 = new SeekBarWithIconButtonsView$$ExternalSyntheticLambda0(1);
        seekBarWithIconButtonsView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup2.setOnClickListener(seekBarWithIconButtonsView$$ExternalSyntheticLambda02);
    }
}
