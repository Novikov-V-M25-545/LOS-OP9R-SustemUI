package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R$styleable;
import com.android.app.viewcapture.data.ViewNode;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyCycle extends Key {
    public int mCurveFit = 0;
    public int mWaveShape = -1;
    public String mCustomWaveShape = null;
    public float mWavePeriod = Float.NaN;
    public float mWaveOffset = 0.0f;
    public float mWavePhase = 0.0f;
    public float mProgress = Float.NaN;
    public int mWaveVariesBy = -1;
    public float mAlpha = Float.NaN;
    public float mElevation = Float.NaN;
    public float mRotation = Float.NaN;
    public float mTransitionPathRotate = Float.NaN;
    public float mRotationX = Float.NaN;
    public float mRotationY = Float.NaN;
    public float mScaleX = Float.NaN;
    public float mScaleY = Float.NaN;
    public float mTranslationX = Float.NaN;
    public float mTranslationY = Float.NaN;
    public float mTranslationZ = Float.NaN;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Loader {
        public static final SparseIntArray sAttrMap;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            sAttrMap = sparseIntArray;
            sparseIntArray.append(13, 1);
            sparseIntArray.append(11, 2);
            sparseIntArray.append(14, 3);
            sparseIntArray.append(10, 4);
            sparseIntArray.append(19, 5);
            sparseIntArray.append(17, 6);
            sparseIntArray.append(16, 7);
            sparseIntArray.append(20, 8);
            sparseIntArray.append(0, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(5, 11);
            sparseIntArray.append(6, 12);
            sparseIntArray.append(7, 13);
            sparseIntArray.append(15, 14);
            sparseIntArray.append(3, 15);
            sparseIntArray.append(4, 16);
            sparseIntArray.append(1, 17);
            sparseIntArray.append(2, 18);
            sparseIntArray.append(8, 19);
            sparseIntArray.append(12, 20);
            sparseIntArray.append(18, 21);
        }
    }

    public KeyCycle() {
        this.mCustomConstraints = new HashMap();
    }

    public final void addCycleValues(HashMap map) {
        ViewOscillator viewOscillator;
        float f;
        ViewOscillator viewOscillator2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.mCustomConstraints.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.mType == ConstraintAttribute.AttributeType.FLOAT_TYPE && (viewOscillator = (ViewOscillator) map.get(str)) != null) {
                    int i = this.mFramePosition;
                    int i2 = this.mWaveShape;
                    String str2 = this.mCustomWaveShape;
                    int i3 = this.mWaveVariesBy;
                    viewOscillator.mWavePoints.add(new KeyCycleOscillator$WavePoint(this.mWavePeriod, this.mWaveOffset, this.mWavePhase, constraintAttribute.getValueToInterpolate(), i));
                    if (i3 != -1) {
                        viewOscillator.mVariesBy = i3;
                    }
                    viewOscillator.mWaveShape = i2;
                    viewOscillator.setCustom(constraintAttribute);
                    viewOscillator.mWaveString = str2;
                }
            } else {
                switch (str) {
                    case "rotationX":
                        f = this.mRotationX;
                        break;
                    case "rotationY":
                        f = this.mRotationY;
                        break;
                    case "translationX":
                        f = this.mTranslationX;
                        break;
                    case "translationY":
                        f = this.mTranslationY;
                        break;
                    case "translationZ":
                        f = this.mTranslationZ;
                        break;
                    case "progress":
                        f = this.mProgress;
                        break;
                    case "scaleX":
                        f = this.mScaleX;
                        break;
                    case "scaleY":
                        f = this.mScaleY;
                        break;
                    case "rotation":
                        f = this.mRotation;
                        break;
                    case "elevation":
                        f = this.mElevation;
                        break;
                    case "transitionPathRotate":
                        f = this.mTransitionPathRotate;
                        break;
                    case "alpha":
                        f = this.mAlpha;
                        break;
                    case "waveOffset":
                        f = this.mWaveOffset;
                        break;
                    case "wavePhase":
                        f = this.mWavePhase;
                        break;
                    default:
                        str.startsWith("CUSTOM");
                        f = Float.NaN;
                        break;
                }
                float f2 = f;
                if (!Float.isNaN(f2) && (viewOscillator2 = (ViewOscillator) map.get(str)) != null) {
                    int i4 = this.mFramePosition;
                    int i5 = this.mWaveShape;
                    String str3 = this.mCustomWaveShape;
                    int i6 = this.mWaveVariesBy;
                    viewOscillator2.mWavePoints.add(new KeyCycleOscillator$WavePoint(this.mWavePeriod, this.mWaveOffset, this.mWavePhase, f2, i4));
                    if (i6 != -1) {
                        viewOscillator2.mVariesBy = i6;
                    }
                    viewOscillator2.mWaveShape = i5;
                    viewOscillator2.mWaveString = str3;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void addValues(HashMap map) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void getAttributeNames(HashSet hashSet) {
        if (!Float.isNaN(this.mAlpha)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.mElevation)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.mRotation)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.mRotationX)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.mRotationY)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.mScaleX)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.mScaleY)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.mTransitionPathRotate)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.mTranslationX)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.mTranslationY)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.mTranslationZ)) {
            hashSet.add("translationZ");
        }
        if (this.mCustomConstraints.size() > 0) {
            Iterator it = this.mCustomConstraints.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void load(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyCycle);
        SparseIntArray sparseIntArray = Loader.sAttrMap;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            SparseIntArray sparseIntArray2 = Loader.sAttrMap;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.mTargetId);
                        this.mTargetId = resourceId;
                        if (resourceId == -1) {
                            this.mTargetString = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.mTargetString = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.mTargetId = typedArrayObtainStyledAttributes.getResourceId(index, this.mTargetId);
                    }
                    break;
                case 2:
                    this.mFramePosition = typedArrayObtainStyledAttributes.getInt(index, this.mFramePosition);
                    break;
                case 3:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.mCurveFit = typedArrayObtainStyledAttributes.getInteger(index, this.mCurveFit);
                    break;
                case 5:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.mCustomWaveShape = typedArrayObtainStyledAttributes.getString(index);
                        this.mWaveShape = 7;
                    } else {
                        this.mWaveShape = typedArrayObtainStyledAttributes.getInt(index, this.mWaveShape);
                    }
                    break;
                case 6:
                    this.mWavePeriod = typedArrayObtainStyledAttributes.getFloat(index, this.mWavePeriod);
                    break;
                case 7:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 5) {
                        this.mWaveOffset = typedArrayObtainStyledAttributes.getDimension(index, this.mWaveOffset);
                    } else {
                        this.mWaveOffset = typedArrayObtainStyledAttributes.getFloat(index, this.mWaveOffset);
                    }
                    break;
                case 8:
                    this.mWaveVariesBy = typedArrayObtainStyledAttributes.getInt(index, this.mWaveVariesBy);
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    this.mAlpha = typedArrayObtainStyledAttributes.getFloat(index, this.mAlpha);
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    this.mElevation = typedArrayObtainStyledAttributes.getDimension(index, this.mElevation);
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    this.mRotation = typedArrayObtainStyledAttributes.getFloat(index, this.mRotation);
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    this.mRotationX = typedArrayObtainStyledAttributes.getFloat(index, this.mRotationX);
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    this.mRotationY = typedArrayObtainStyledAttributes.getFloat(index, this.mRotationY);
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    this.mTransitionPathRotate = typedArrayObtainStyledAttributes.getFloat(index, this.mTransitionPathRotate);
                    break;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    this.mScaleX = typedArrayObtainStyledAttributes.getFloat(index, this.mScaleX);
                    break;
                case 16:
                    this.mScaleY = typedArrayObtainStyledAttributes.getFloat(index, this.mScaleY);
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    this.mTranslationX = typedArrayObtainStyledAttributes.getDimension(index, this.mTranslationX);
                    break;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    this.mTranslationY = typedArrayObtainStyledAttributes.getDimension(index, this.mTranslationY);
                    break;
                case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                    this.mTranslationZ = typedArrayObtainStyledAttributes.getDimension(index, this.mTranslationZ);
                    break;
                case 20:
                    this.mProgress = typedArrayObtainStyledAttributes.getFloat(index, this.mProgress);
                    break;
                case 21:
                    this.mWavePhase = typedArrayObtainStyledAttributes.getFloat(index, this.mWavePhase) / 360.0f;
                    break;
                default:
                    Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final Key m786clone() {
        KeyCycle keyCycle = new KeyCycle();
        super.copy(this);
        keyCycle.mCurveFit = this.mCurveFit;
        keyCycle.mWaveShape = this.mWaveShape;
        keyCycle.mCustomWaveShape = this.mCustomWaveShape;
        keyCycle.mWavePeriod = this.mWavePeriod;
        keyCycle.mWaveOffset = this.mWaveOffset;
        keyCycle.mWavePhase = this.mWavePhase;
        keyCycle.mProgress = this.mProgress;
        keyCycle.mWaveVariesBy = this.mWaveVariesBy;
        keyCycle.mAlpha = this.mAlpha;
        keyCycle.mElevation = this.mElevation;
        keyCycle.mRotation = this.mRotation;
        keyCycle.mTransitionPathRotate = this.mTransitionPathRotate;
        keyCycle.mRotationX = this.mRotationX;
        keyCycle.mRotationY = this.mRotationY;
        keyCycle.mScaleX = this.mScaleX;
        keyCycle.mScaleY = this.mScaleY;
        keyCycle.mTranslationX = this.mTranslationX;
        keyCycle.mTranslationY = this.mTranslationY;
        keyCycle.mTranslationZ = this.mTranslationZ;
        return keyCycle;
    }
}
