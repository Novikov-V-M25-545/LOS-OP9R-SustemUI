package com.google.android.material.button;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.button.MaterialButtonGroup;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.StateListCornerSize;
import com.google.android.material.shape.StateListShapeAppearanceModel;
import com.google.android.material.shape.StateListSizeChange;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MaterialButtonToggleGroup extends MaterialButtonGroup {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Set checkedIds;
    public final int defaultCheckId;
    public final LinkedHashSet onButtonCheckedListeners;
    public final boolean selectionRequired;
    public final boolean singleSelection;
    public boolean skipCheckedStateTracker;

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.button.MaterialButtonGroup, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        if (materialButton.isUsingOriginalBackground()) {
            materialButton.materialButtonHelper.checkable = true;
        }
        materialButton.accessibilityClassName = (this.singleSelection ? RadioButton.class : ToggleButton.class).getName();
        checkInternal(materialButton.getId(), materialButton.checked);
        ViewCompat.setAccessibilityDelegate(materialButton, new AccessibilityDelegateCompat() { // from class: com.google.android.material.button.MaterialButtonToggleGroup.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                int i2;
                this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat.mInfo);
                int i3 = MaterialButtonToggleGroup.$r8$clinit;
                if (view2 instanceof MaterialButton) {
                    int i4 = 0;
                    i2 = 0;
                    while (true) {
                        MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
                        if (i4 >= materialButtonToggleGroup.getChildCount()) {
                            break;
                        }
                        if (materialButtonToggleGroup.getChildAt(i4) == view2) {
                            break;
                        }
                        if ((materialButtonToggleGroup.getChildAt(i4) instanceof MaterialButton) && materialButtonToggleGroup.getChildAt(i4).getVisibility() != 8) {
                            i2++;
                        }
                        i4++;
                    }
                } else {
                    i2 = -1;
                }
                accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(((MaterialButton) view2).checked, 0, 1, i2, 1));
            }
        });
    }

    public final void checkInternal(int i, boolean z) {
        if (i == -1) {
            InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Button ID is not valid: ", "MButtonToggleGroup");
            return;
        }
        HashSet hashSet = new HashSet(this.checkedIds);
        if (z && !hashSet.contains(Integer.valueOf(i))) {
            if (this.singleSelection && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i));
        } else {
            if (z || !hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            if (!this.selectionRequired || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i));
            }
        }
        updateCheckedIds(hashSet);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.defaultCheckId;
        if (i != -1) {
            updateCheckedIds(Collections.singleton(Integer.valueOf(i)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && getChildAt(i2).getVisibility() != 8) {
                i++;
            }
        }
        accessibilityNodeInfoCompatWrap.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, i, this.singleSelection ? 1 : 2));
    }

    public final void updateCheckedIds(Set set) {
        Set set2 = this.checkedIds;
        this.checkedIds = new HashSet(set);
        for (int i = 0; i < getChildCount(); i++) {
            int id = ((MaterialButton) getChildAt(i)).getId();
            boolean zContains = set.contains(Integer.valueOf(id));
            View viewFindViewById = findViewById(id);
            if (viewFindViewById instanceof MaterialButton) {
                this.skipCheckedStateTracker = true;
                ((MaterialButton) viewFindViewById).setCheckedInternal$1(zContains);
                this.skipCheckedStateTracker = false;
            }
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                set.contains(Integer.valueOf(id));
                Iterator it = this.onButtonCheckedListeners.iterator();
                if (it.hasNext()) {
                    throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
                }
            }
        }
        invalidate();
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i) {
        StateListCornerSize stateListCornerSize;
        XmlResourceParser xml;
        int next;
        int next2;
        super(MaterialThemeOverlay.wrap(MaterialThemeOverlay.wrap(context, attributeSet, i, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, i, R.style.Widget_Material3_MaterialButtonGroup), attributeSet, i);
        this.overflowMode = 0;
        this.originalChildShapeAppearanceModels = new ArrayList();
        this.originalChildStateListShapeAppearanceModels = new ArrayList();
        MaterialButtonGroup.PressedStateTracker pressedStateTracker = new MaterialButtonGroup.PressedStateTracker();
        pressedStateTracker.this$0 = this;
        VarHandle.storeStoreFence();
        this.pressedStateTracker = pressedStateTracker;
        MaterialButtonGroup$$ExternalSyntheticLambda0 materialButtonGroup$$ExternalSyntheticLambda0 = new MaterialButtonGroup$$ExternalSyntheticLambda0();
        materialButtonGroup$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.childOrderComparator = materialButtonGroup$$ExternalSyntheticLambda0;
        this.childShapesDirty = true;
        this.popupMenuItemToButtonMapping = new HashMap();
        this.buttonToMenuItemMapping = new HashMap();
        this.tempOverflowButtonsList = new ArrayList();
        this.overflowButtonsList = new ArrayList();
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.MaterialButtonGroup, i, R.style.Widget_Material3_MaterialButtonGroup, new int[0]);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            StateListSizeChange stateListSizeChange = null;
            if (resourceId != 0 && context2.getResources().getResourceTypeName(resourceId).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId);
                    try {
                        StateListSizeChange stateListSizeChange2 = new StateListSizeChange();
                        stateListSizeChange2.stateSpecs = new int[10][];
                        stateListSizeChange2.sizeChanges = new StateListSizeChange.SizeChange[10];
                        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                        do {
                            next2 = xml.next();
                            if (next2 == 2) {
                                break;
                            }
                        } while (next2 != 1);
                        if (next2 == 2) {
                            if (xml.getName().equals("selector")) {
                                stateListSizeChange2.loadSizeChangeFromItems(context2, xml, attributeSetAsAttributeSet, context2.getTheme());
                            }
                            xml.close();
                            stateListSizeChange = stateListSizeChange2;
                        } else {
                            throw new XmlPullParserException("No start tag found");
                        }
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                }
            }
            this.buttonSizeChange = stateListSizeChange;
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            StateListShapeAppearanceModel stateListShapeAppearanceModelCreate = StateListShapeAppearanceModel.create(context2, typedArrayObtainStyledAttributes, 6);
            this.groupStateListShapeAppearance = stateListShapeAppearanceModelCreate;
            if (stateListShapeAppearanceModelCreate == null) {
                this.groupStateListShapeAppearance = new StateListShapeAppearanceModel.Builder(ShapeAppearanceModel.builder(context2, typedArrayObtainStyledAttributes.getResourceId(6, 0), typedArrayObtainStyledAttributes.getResourceId(7, 0), new AbsoluteCornerSize(0)).build()).build();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(0.0f);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId2 == 0) {
                CornerSize cornerSize = ShapeAppearanceModel.getCornerSize(typedArrayObtainStyledAttributes, 3, absoluteCornerSize);
                stateListCornerSize = new StateListCornerSize();
                stateListCornerSize.addStateCornerSize(StateSet.WILD_CARD, cornerSize);
            } else if (!context2.getResources().getResourceTypeName(resourceId2).equals("xml")) {
                CornerSize cornerSize2 = ShapeAppearanceModel.getCornerSize(typedArrayObtainStyledAttributes, 3, absoluteCornerSize);
                stateListCornerSize = new StateListCornerSize();
                stateListCornerSize.addStateCornerSize(StateSet.WILD_CARD, cornerSize2);
            } else {
                try {
                    xml = context2.getResources().getXml(resourceId2);
                    try {
                        StateListCornerSize stateListCornerSize2 = new StateListCornerSize();
                        AttributeSet attributeSetAsAttributeSet2 = Xml.asAttributeSet(xml);
                        do {
                            next = xml.next();
                            if (next == 2) {
                                break;
                            }
                        } while (next != 1);
                        if (next == 2) {
                            if (xml.getName().equals("selector")) {
                                stateListCornerSize2.loadCornerSizesFromItems(context2, xml, attributeSetAsAttributeSet2, context2.getTheme());
                            }
                            xml.close();
                            stateListCornerSize = stateListCornerSize2;
                        } else {
                            throw new XmlPullParserException("No start tag found");
                        }
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused2) {
                    stateListCornerSize = new StateListCornerSize();
                    stateListCornerSize.addStateCornerSize(StateSet.WILD_CARD, absoluteCornerSize);
                }
            }
            this.innerCornerSize = stateListCornerSize;
        }
        this.spacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        int i2 = typedArrayObtainStyledAttributes.getInt(5, 0);
        if (this.overflowMode != i2) {
            this.overflowMode = i2;
            requestLayout();
            invalidate();
        }
        getResources().getDimensionPixelOffset(R.dimen.m3_btn_group_overflow_item_icon_horizontal_padding);
        typedArrayObtainStyledAttributes.recycle();
        this.onButtonCheckedListeners = new LinkedHashSet();
        this.skipCheckedStateTracker = false;
        this.checkedIds = new HashSet();
        TypedArray typedArrayObtainStyledAttributes2 = ThemeEnforcement.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MaterialButtonToggleGroup, i, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(7, false);
        if (this.singleSelection != z) {
            this.singleSelection = z;
            updateCheckedIds(new HashSet());
        }
        String name = (this.singleSelection ? RadioButton.class : ToggleButton.class).getName();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            ((MaterialButton) getChildAt(i3)).accessibilityClassName = name;
        }
        this.defaultCheckId = typedArrayObtainStyledAttributes2.getResourceId(2, -1);
        this.selectionRequired = typedArrayObtainStyledAttributes2.getBoolean(4, false);
        if (this.innerCornerSize == null) {
            AbsoluteCornerSize absoluteCornerSize2 = new AbsoluteCornerSize(0.0f);
            StateListCornerSize stateListCornerSize3 = new StateListCornerSize();
            stateListCornerSize3.addStateCornerSize(StateSet.WILD_CARD, absoluteCornerSize2);
            this.innerCornerSize = stateListCornerSize3;
        }
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
        setImportantForAccessibility(1);
    }
}
