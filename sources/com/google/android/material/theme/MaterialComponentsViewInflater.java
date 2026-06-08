package com.google.android.material.theme;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.app.AppCompatViewInflater;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatPopupWindow;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.widget.TextViewCompat;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView.MaterialArrayAdapter;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MaterialComponentsViewInflater extends AppCompatViewInflater {
    @Override // androidx.appcompat.app.AppCompatViewInflater
    public final AppCompatAutoCompleteTextView createAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        MaterialAutoCompleteTextView materialAutoCompleteTextView = new MaterialAutoCompleteTextView(MaterialThemeOverlay.wrap(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet, R.attr.autoCompleteTextViewStyle);
        new Rect();
        Context context2 = materialAutoCompleteTextView.getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.MaterialAutoCompleteTextView, R.attr.autoCompleteTextViewStyle, R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getInt(0, 0) == 0) {
            materialAutoCompleteTextView.setKeyListener(null);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(2, 0));
        }
        materialAutoCompleteTextView.simpleItemSelectedColor = typedArrayObtainStyledAttributes.getColor(4, 0);
        materialAutoCompleteTextView.simpleItemSelectedRippleColor = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 5);
        materialAutoCompleteTextView.accessibilityManager = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2, null, R.attr.listPopupWindowStyle, 0);
        materialAutoCompleteTextView.modalListPopup = listPopupWindow;
        listPopupWindow.mModal = true;
        AppCompatPopupWindow appCompatPopupWindow = listPopupWindow.mPopup;
        appCompatPopupWindow.setFocusable(true);
        listPopupWindow.mDropDownAnchorView = materialAutoCompleteTextView;
        appCompatPopupWindow.setInputMethodMode(2);
        listPopupWindow.setAdapter(materialAutoCompleteTextView.getAdapter());
        MaterialAutoCompleteTextView.AnonymousClass1 anonymousClass1 = new MaterialAutoCompleteTextView.AnonymousClass1();
        anonymousClass1.this$0 = materialAutoCompleteTextView;
        VarHandle.storeStoreFence();
        listPopupWindow.mItemClickListener = anonymousClass1;
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            materialAutoCompleteTextView.setAdapter(materialAutoCompleteTextView.new MaterialArrayAdapter(materialAutoCompleteTextView.getContext(), resourceId, materialAutoCompleteTextView.getResources().getStringArray(typedArrayObtainStyledAttributes.getResourceId(6, 0))));
        }
        typedArrayObtainStyledAttributes.recycle();
        VarHandle.storeStoreFence();
        return materialAutoCompleteTextView;
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    public final AppCompatButton createButton(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    public final AppCompatCheckBox createCheckBox(Context context, AttributeSet attributeSet) {
        return new MaterialCheckBox(context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    public final AppCompatRadioButton createRadioButton(Context context, AttributeSet attributeSet) {
        return new MaterialRadioButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    public final AppCompatTextView createTextView(Context context, AttributeSet attributeSet) {
        MaterialTextView materialTextView = new MaterialTextView(MaterialThemeOverlay.wrap(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = materialTextView.getContext();
        if (MaterialAttributes.resolveBoolean(R.attr.textAppearanceLineHeightEnabled, context2, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = R$styleable.MaterialTextView;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int[] iArr2 = {1, 2};
            int dimensionPixelSize = -1;
            for (int i = 0; i < 2 && dimensionPixelSize < 0; i++) {
                dimensionPixelSize = MaterialResources.getDimensionPixelSize(context2, typedArrayObtainStyledAttributes, iArr2[i], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (dimensionPixelSize == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, R$styleable.MaterialTextAppearance);
                    Context context3 = materialTextView.getContext();
                    int[] iArr3 = {2, 4};
                    int dimensionPixelSize2 = -1;
                    for (int i2 = 0; i2 < 2 && dimensionPixelSize2 < 0; i2++) {
                        dimensionPixelSize2 = MaterialResources.getDimensionPixelSize(context3, typedArrayObtainStyledAttributes3, iArr3[i2], -1);
                    }
                    typedArrayObtainStyledAttributes3.recycle();
                    if (dimensionPixelSize2 >= 0) {
                        TextViewCompat.setLineHeight(materialTextView, dimensionPixelSize2);
                    }
                }
            }
        }
        return materialTextView;
    }
}
