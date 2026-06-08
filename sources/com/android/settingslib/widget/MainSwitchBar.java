package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.preference.R$styleable;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MainSwitchBar extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final View mFrameView;
    public final TextView mSummaryView;
    public final CompoundButton mSwitch;
    public final List mSwitchChangeListeners;
    public final TextView mTextView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1();
        public boolean mChecked;
        public boolean mVisible;

        /* JADX INFO: renamed from: com.android.settingslib.widget.MainSwitchBar$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.mChecked = ((Boolean) parcel.readValue(null)).booleanValue();
                savedState.mVisible = ((Boolean) parcel.readValue(null)).booleanValue();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MainSwitchBar.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" checked=");
            sb.append(this.mChecked);
            sb.append(" visible=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mVisible, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.mChecked));
            parcel.writeValue(Boolean.valueOf(this.mVisible));
        }
    }

    public MainSwitchBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.mFrameView.setActivated(z);
        Iterator it = this.mSwitchChangeListeners.iterator();
        while (it.hasNext()) {
            ((CompoundButton.OnCheckedChangeListener) it.next()).onCheckedChanged(this.mSwitch, z);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mSwitch.setChecked(savedState.mChecked);
        boolean z = savedState.mChecked;
        CompoundButton compoundButton = this.mSwitch;
        if (compoundButton != null) {
            compoundButton.setChecked(z);
        }
        this.mFrameView.setActivated(z);
        this.mFrameView.setActivated(savedState.mChecked);
        setVisibility(savedState.mVisible ? 0 : 8);
        this.mSwitch.setOnCheckedChangeListener(savedState.mVisible ? this : null);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mChecked = this.mSwitch.isChecked();
        savedState.mVisible = getVisibility() == 0;
        return savedState;
    }

    @Override // android.view.View
    public final boolean performClick() {
        this.mSwitch.performClick();
        return super.performClick();
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        TextView textView;
        super.setEnabled(z);
        this.mTextView.setEnabled(z);
        this.mSwitch.setEnabled(z);
        this.mFrameView.setEnabled(z);
        this.mFrameView.setActivated(this.mSwitch.isChecked());
        if (!SettingsThemeHelper.isExpressiveTheme(getContext()) || (textView = this.mSummaryView) == null) {
            return;
        }
        textView.setEnabled(z);
    }

    public MainSwitchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MainSwitchBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MainSwitchBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        ArrayList arrayList = new ArrayList();
        this.mSwitchChangeListeners = arrayList;
        boolean zIsExpressiveTheme = SettingsThemeHelper.isExpressiveTheme(context);
        LayoutInflater.from(context).inflate(zIsExpressiveTheme ? R.layout.settingslib_expressive_main_switch_bar : R.layout.settingslib_main_switch_bar, this);
        setFocusable(true);
        setClickable(true);
        this.mFrameView = findViewById(R.id.frame);
        TextView textView = (TextView) findViewById(R.id.switch_text);
        this.mTextView = textView;
        if (zIsExpressiveTheme) {
            this.mSummaryView = (TextView) findViewById(R.id.switch_summary);
        }
        CompoundButton compoundButton = (CompoundButton) findViewById(android.R.id.switch_widget);
        this.mSwitch = compoundButton;
        MainSwitchBar$$ExternalSyntheticLambda0 mainSwitchBar$$ExternalSyntheticLambda0 = new MainSwitchBar$$ExternalSyntheticLambda0();
        mainSwitchBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (!arrayList.contains(mainSwitchBar$$ExternalSyntheticLambda0)) {
            arrayList.add(mainSwitchBar$$ExternalSyntheticLambda0);
        }
        if (compoundButton.getVisibility() == 0) {
            compoundButton.setOnCheckedChangeListener(this);
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, 0, 0);
            CharSequence text = typedArrayObtainStyledAttributes.getText(4);
            if (textView != null) {
                textView.setText(text);
            }
            if (zIsExpressiveTheme) {
                CharSequence text2 = typedArrayObtainStyledAttributes.getText(7);
                TextView textView2 = this.mSummaryView;
                if (textView2 != null) {
                    textView2.setText(text2);
                    this.mSummaryView.setVisibility(TextUtils.isEmpty(text2) ? 8 : 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
