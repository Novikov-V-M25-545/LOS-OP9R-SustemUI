package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTextRangeSelector;
import com.airbnb.lottie.model.animatable.AnimatableTextStyle;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.moshi.JsonUtf8Reader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LayerParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    public static final JsonReader.Options TEXT_NAMES = JsonReader.Options.of("d", "a");
    public static final JsonReader.Options EFFECTS_NAMES = JsonReader.Options.of("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Layer parse(JsonUtf8Reader jsonUtf8Reader, LottieComposition lottieComposition) {
        String str;
        boolean z;
        Float f;
        String str2;
        boolean z2;
        long j;
        long j2;
        String strNextName;
        byte b;
        long j3;
        Float f2;
        Float f3;
        String str3;
        Float f4;
        String str4;
        long j4;
        long j5;
        boolean z3;
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue3;
        Float f5;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonUtf8Reader.beginObject();
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        LBlendMode lBlendMode = LBlendMode.NORMAL;
        AnimatableTransform animatableTransform = null;
        Layer.LayerType layerType = null;
        String strNextString = null;
        int iDpScale = 0;
        int iDpScale2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        BlurEffect blurEffect = null;
        DropShadowEffect dropShadowEffect = null;
        AnimatableTextFrame animatableTextFrame = null;
        AnimatableTextProperties animatableTextProperties = null;
        AnimatableFloatValue animatableFloatValue4 = null;
        float fNextDouble5 = 1.0f;
        float fNextDouble6 = 0.0f;
        String strNextString2 = null;
        String strNextString3 = "UNSET";
        boolean z4 = false;
        long jNextInt = 0;
        long jNextInt2 = -1;
        while (jsonUtf8Reader.hasNext()) {
            int i = 1;
            switch (jsonUtf8Reader.selectName(NAMES)) {
                case 0:
                    j3 = jNextInt2;
                    strNextString3 = jsonUtf8Reader.nextString();
                    jNextInt2 = j3;
                    break;
                case 1:
                    f2 = fValueOf;
                    j3 = jNextInt2;
                    jNextInt = jsonUtf8Reader.nextInt();
                    fValueOf = f2;
                    jNextInt2 = j3;
                    break;
                case 2:
                    j3 = jNextInt2;
                    strNextString = jsonUtf8Reader.nextString();
                    jNextInt2 = j3;
                    break;
                case 3:
                    f = fValueOf;
                    str2 = strNextString2;
                    z2 = z4;
                    j = jNextInt2;
                    j2 = jNextInt;
                    int iNextInt = jsonUtf8Reader.nextInt();
                    layerType = iNextInt < 6 ? Layer.LayerType.values()[iNextInt] : Layer.LayerType.UNKNOWN;
                    fValueOf = f;
                    strNextString2 = str2;
                    z4 = z2;
                    jNextInt2 = j;
                    jNextInt = j2;
                    break;
                case 4:
                    f3 = fValueOf;
                    str3 = strNextString2;
                    jNextInt2 = jsonUtf8Reader.nextInt();
                    fValueOf = f3;
                    strNextString2 = str3;
                    break;
                case 5:
                    f4 = fValueOf;
                    str4 = strNextString2;
                    j3 = jNextInt2;
                    iDpScale = (int) (Utils.dpScale() * jsonUtf8Reader.nextInt());
                    fValueOf = f4;
                    strNextString2 = str4;
                    jNextInt2 = j3;
                    break;
                case 6:
                    f4 = fValueOf;
                    str4 = strNextString2;
                    j3 = jNextInt2;
                    iDpScale2 = (int) (Utils.dpScale() * jsonUtf8Reader.nextInt());
                    fValueOf = f4;
                    strNextString2 = str4;
                    jNextInt2 = j3;
                    break;
                case 7:
                    f2 = fValueOf;
                    j3 = jNextInt2;
                    color = Color.parseColor(jsonUtf8Reader.nextString());
                    fValueOf = f2;
                    jNextInt2 = j3;
                    break;
                case 8:
                    j3 = jNextInt2;
                    animatableTransform = AnimatableTransformParser.parse(jsonUtf8Reader, lottieComposition);
                    jNextInt2 = j3;
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    f = fValueOf;
                    str2 = strNextString2;
                    z2 = z4;
                    j = jNextInt2;
                    j2 = jNextInt;
                    int iNextInt2 = jsonUtf8Reader.nextInt();
                    if (iNextInt2 >= Layer.MatteType.values().length) {
                        lottieComposition.addWarning("Unsupported matte type: " + iNextInt2);
                    } else {
                        matteType = Layer.MatteType.values()[iNextInt2];
                        int iOrdinal = matteType.ordinal();
                        if (iOrdinal == 3) {
                            lottieComposition.addWarning("Unsupported matte type: Luma");
                        } else if (iOrdinal == 4) {
                            lottieComposition.addWarning("Unsupported matte type: Luma Inverted");
                        }
                        lottieComposition.maskAndMatteCount++;
                    }
                    fValueOf = f;
                    strNextString2 = str2;
                    z4 = z2;
                    jNextInt2 = j;
                    jNextInt = j2;
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    f = fValueOf;
                    str2 = strNextString2;
                    z2 = z4;
                    j = jNextInt2;
                    j2 = jNextInt;
                    jsonUtf8Reader.beginArray();
                    while (jsonUtf8Reader.hasNext()) {
                        jsonUtf8Reader.beginObject();
                        boolean zNextBoolean2 = false;
                        Mask.MaskMode maskMode = null;
                        AnimatableShapeValue animatableShapeValue = null;
                        AnimatableIntegerValue integer = null;
                        while (jsonUtf8Reader.hasNext()) {
                            strNextName = jsonUtf8Reader.nextName();
                            strNextName.getClass();
                            switch (strNextName) {
                                case "o":
                                    integer = AnimatableValueParser.parseInteger(jsonUtf8Reader, lottieComposition);
                                    break;
                                case "pt":
                                    animatableShapeValue = new AnimatableShapeValue(KeyframesParser.parse(jsonUtf8Reader, lottieComposition, Utils.dpScale(), ShapeDataParser.INSTANCE, false));
                                    break;
                                case "inv":
                                    zNextBoolean2 = jsonUtf8Reader.nextBoolean();
                                    break;
                                case "mode":
                                    String strNextString4 = jsonUtf8Reader.nextString();
                                    strNextString4.getClass();
                                    switch (strNextString4.hashCode()) {
                                        case 97:
                                            b = !strNextString4.equals("a") ? (byte) -1 : (byte) 0;
                                            break;
                                        case 105:
                                            b = !strNextString4.equals("i") ? (byte) -1 : (byte) 1;
                                            break;
                                        case 110:
                                            b = !strNextString4.equals("n") ? (byte) -1 : (byte) 2;
                                            break;
                                        case 115:
                                            b = !strNextString4.equals("s") ? (byte) -1 : (byte) 3;
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    Mask.MaskMode maskMode2 = Mask.MaskMode.MASK_MODE_ADD;
                                    switch (b) {
                                        case 0:
                                            maskMode = maskMode2;
                                            break;
                                        case 1:
                                            lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                                            break;
                                        case 2:
                                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                                            break;
                                        case 3:
                                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            Logger.warning("Unknown mask mode " + strNextName + ". Defaulting to Add.");
                                            maskMode = maskMode2;
                                            break;
                                    }
                                    break;
                                default:
                                    jsonUtf8Reader.skipValue();
                                    break;
                            }
                        }
                        jsonUtf8Reader.endObject();
                        Mask mask = new Mask();
                        mask.maskMode = maskMode;
                        mask.maskPath = animatableShapeValue;
                        mask.opacity = integer;
                        mask.inverted = zNextBoolean2;
                        VarHandle.storeStoreFence();
                        arrayList.add(mask);
                    }
                    lottieComposition.maskAndMatteCount += arrayList.size();
                    jsonUtf8Reader.endArray();
                    fValueOf = f;
                    strNextString2 = str2;
                    z4 = z2;
                    jNextInt2 = j;
                    jNextInt = j2;
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    f = fValueOf;
                    str2 = strNextString2;
                    z2 = z4;
                    j = jNextInt2;
                    j2 = jNextInt;
                    jsonUtf8Reader.beginArray();
                    while (jsonUtf8Reader.hasNext()) {
                        ContentModel contentModel = ContentModelParser.parse(jsonUtf8Reader, lottieComposition);
                        if (contentModel != null) {
                            arrayList2.add(contentModel);
                        }
                    }
                    jsonUtf8Reader.endArray();
                    fValueOf = f;
                    strNextString2 = str2;
                    z4 = z2;
                    jNextInt2 = j;
                    jNextInt = j2;
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    Float f6 = fValueOf;
                    String str5 = strNextString2;
                    boolean z5 = z4;
                    j3 = jNextInt2;
                    jsonUtf8Reader.beginObject();
                    while (jsonUtf8Reader.hasNext()) {
                        int iSelectName = jsonUtf8Reader.selectName(TEXT_NAMES);
                        if (iSelectName == 0) {
                            animatableTextFrame = new AnimatableTextFrame(KeyframesParser.parse(jsonUtf8Reader, lottieComposition, Utils.dpScale(), DocumentDataParser.INSTANCE, false));
                        } else if (iSelectName != 1) {
                            jsonUtf8Reader.skipName();
                            jsonUtf8Reader.skipValue();
                        } else {
                            jsonUtf8Reader.beginArray();
                            if (jsonUtf8Reader.hasNext()) {
                                JsonReader.Options options = AnimatableTextPropertiesParser.PROPERTIES_NAMES;
                                jsonUtf8Reader.beginObject();
                                AnimatableTextStyle animatableTextStyle = null;
                                AnimatableTextRangeSelector animatableTextRangeSelector = null;
                                while (jsonUtf8Reader.hasNext()) {
                                    int iSelectName2 = jsonUtf8Reader.selectName(AnimatableTextPropertiesParser.PROPERTIES_NAMES);
                                    if (iSelectName2 == 0) {
                                        long j6 = jNextInt;
                                        jsonUtf8Reader.beginObject();
                                        AnimatableIntegerValue animatableIntegerValue = null;
                                        AnimatableIntegerValue integer2 = null;
                                        AnimatableIntegerValue integer3 = null;
                                        TextRangeUnits textRangeUnits = null;
                                        while (jsonUtf8Reader.hasNext()) {
                                            int iSelectName3 = jsonUtf8Reader.selectName(AnimatableTextPropertiesParser.ANIMATABLE_RANGE_PROPERTIES_NAMES);
                                            if (iSelectName3 == 0) {
                                                animatableIntegerValue = AnimatableValueParser.parseInteger(jsonUtf8Reader, lottieComposition);
                                            } else if (iSelectName3 == 1) {
                                                integer2 = AnimatableValueParser.parseInteger(jsonUtf8Reader, lottieComposition);
                                            } else if (iSelectName3 == 2) {
                                                integer3 = AnimatableValueParser.parseInteger(jsonUtf8Reader, lottieComposition);
                                            } else if (iSelectName3 != 3) {
                                                jsonUtf8Reader.skipName();
                                                jsonUtf8Reader.skipValue();
                                            } else {
                                                int iNextInt3 = jsonUtf8Reader.nextInt();
                                                TextRangeUnits textRangeUnits2 = TextRangeUnits.INDEX;
                                                if (iNextInt3 != 1 && iNextInt3 != 2) {
                                                    lottieComposition.addWarning("Unsupported text range units: " + iNextInt3);
                                                } else if (iNextInt3 == 1) {
                                                    textRangeUnits = TextRangeUnits.PERCENT;
                                                }
                                                textRangeUnits = textRangeUnits2;
                                            }
                                        }
                                        jsonUtf8Reader.endObject();
                                        if (animatableIntegerValue == null && integer2 != null) {
                                            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(0)));
                                        }
                                        AnimatableTextRangeSelector animatableTextRangeSelector2 = new AnimatableTextRangeSelector();
                                        animatableTextRangeSelector2.start = animatableIntegerValue;
                                        animatableTextRangeSelector2.end = integer2;
                                        animatableTextRangeSelector2.offset = integer3;
                                        animatableTextRangeSelector2.units = textRangeUnits;
                                        VarHandle.storeStoreFence();
                                        animatableTextRangeSelector = animatableTextRangeSelector2;
                                        jNextInt = j6;
                                    } else if (iSelectName2 != 1) {
                                        jsonUtf8Reader.skipName();
                                        jsonUtf8Reader.skipValue();
                                    } else {
                                        jsonUtf8Reader.beginObject();
                                        AnimatableColorValue color2 = null;
                                        AnimatableColorValue color3 = null;
                                        AnimatableFloatValue animatableFloatValue5 = null;
                                        AnimatableFloatValue animatableFloatValue6 = null;
                                        AnimatableIntegerValue integer4 = null;
                                        while (jsonUtf8Reader.hasNext()) {
                                            int iSelectName4 = jsonUtf8Reader.selectName(AnimatableTextPropertiesParser.ANIMATABLE_PROPERTIES_NAMES);
                                            if (iSelectName4 != 0) {
                                                long j7 = jNextInt;
                                                if (iSelectName4 != 1) {
                                                    if (iSelectName4 == 2) {
                                                        animatableFloatValue5 = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, true);
                                                    } else if (iSelectName4 == 3) {
                                                        animatableFloatValue6 = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, true);
                                                    } else if (iSelectName4 != 4) {
                                                        jsonUtf8Reader.skipName();
                                                        jsonUtf8Reader.skipValue();
                                                    } else {
                                                        integer4 = AnimatableValueParser.parseInteger(jsonUtf8Reader, lottieComposition);
                                                    }
                                                    jNextInt = j7;
                                                } else {
                                                    color3 = AnimatableValueParser.parseColor(jsonUtf8Reader, lottieComposition);
                                                    jNextInt = j7;
                                                }
                                            } else {
                                                color2 = AnimatableValueParser.parseColor(jsonUtf8Reader, lottieComposition);
                                            }
                                        }
                                        jsonUtf8Reader.endObject();
                                        AnimatableTextStyle animatableTextStyle2 = new AnimatableTextStyle();
                                        animatableTextStyle2.color = color2;
                                        animatableTextStyle2.stroke = color3;
                                        animatableTextStyle2.strokeWidth = animatableFloatValue5;
                                        animatableTextStyle2.tracking = animatableFloatValue6;
                                        animatableTextStyle2.opacity = integer4;
                                        VarHandle.storeStoreFence();
                                        animatableTextStyle = animatableTextStyle2;
                                    }
                                }
                                j4 = jNextInt;
                                jsonUtf8Reader.endObject();
                                AnimatableTextProperties animatableTextProperties2 = new AnimatableTextProperties();
                                animatableTextProperties2.textStyle = animatableTextStyle;
                                animatableTextProperties2.rangeSelector = animatableTextRangeSelector;
                                VarHandle.storeStoreFence();
                                animatableTextProperties = animatableTextProperties2;
                            } else {
                                j4 = jNextInt;
                            }
                            while (jsonUtf8Reader.hasNext()) {
                                jsonUtf8Reader.skipValue();
                            }
                            jsonUtf8Reader.endArray();
                            jNextInt = j4;
                        }
                    }
                    jsonUtf8Reader.endObject();
                    fValueOf = f6;
                    strNextString2 = str5;
                    z4 = z5;
                    jNextInt2 = j3;
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    Float f7 = fValueOf;
                    String str6 = strNextString2;
                    jsonUtf8Reader.beginArray();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonUtf8Reader.hasNext()) {
                        jsonUtf8Reader.beginObject();
                        while (jsonUtf8Reader.hasNext()) {
                            int iSelectName5 = jsonUtf8Reader.selectName(EFFECTS_NAMES);
                            if (iSelectName5 == 0) {
                                int iNextInt4 = jsonUtf8Reader.nextInt();
                                if (iNextInt4 == 29) {
                                    JsonReader.Options options2 = BlurEffectParser.BLUR_EFFECT_NAMES;
                                    blurEffect = null;
                                    while (jsonUtf8Reader.hasNext()) {
                                        if (jsonUtf8Reader.selectName(BlurEffectParser.BLUR_EFFECT_NAMES) != 0) {
                                            jsonUtf8Reader.skipName();
                                            jsonUtf8Reader.skipValue();
                                        } else {
                                            jsonUtf8Reader.beginArray();
                                            while (jsonUtf8Reader.hasNext()) {
                                                jsonUtf8Reader.beginObject();
                                                boolean z6 = false;
                                                BlurEffect blurEffect2 = null;
                                                while (jsonUtf8Reader.hasNext()) {
                                                    int iSelectName6 = jsonUtf8Reader.selectName(BlurEffectParser.INNER_BLUR_EFFECT_NAMES);
                                                    if (iSelectName6 != 0) {
                                                        boolean z7 = z6;
                                                        if (iSelectName6 != 1) {
                                                            jsonUtf8Reader.skipName();
                                                            jsonUtf8Reader.skipValue();
                                                        } else if (z7) {
                                                            AnimatableFloatValue animatableFloatValue7 = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, true);
                                                            blurEffect2 = new BlurEffect();
                                                            blurEffect2.blurriness = animatableFloatValue7;
                                                            VarHandle.storeStoreFence();
                                                        } else {
                                                            jsonUtf8Reader.skipValue();
                                                        }
                                                        z6 = z7;
                                                    } else {
                                                        z6 = jsonUtf8Reader.nextInt() == 0;
                                                    }
                                                }
                                                jsonUtf8Reader.endObject();
                                                if (blurEffect2 != null) {
                                                    blurEffect = blurEffect2;
                                                }
                                            }
                                            jsonUtf8Reader.endArray();
                                            i = 1;
                                        }
                                    }
                                } else {
                                    if (iNextInt4 == 25) {
                                        DropShadowEffectParser dropShadowEffectParser = new DropShadowEffectParser();
                                        while (jsonUtf8Reader.hasNext()) {
                                            if (jsonUtf8Reader.selectName(DropShadowEffectParser.DROP_SHADOW_EFFECT_NAMES) != 0) {
                                                jsonUtf8Reader.skipName();
                                                jsonUtf8Reader.skipValue();
                                            } else {
                                                jsonUtf8Reader.beginArray();
                                                while (jsonUtf8Reader.hasNext()) {
                                                    jsonUtf8Reader.beginObject();
                                                    String strNextString5 = "";
                                                    while (jsonUtf8Reader.hasNext()) {
                                                        int iSelectName7 = jsonUtf8Reader.selectName(DropShadowEffectParser.INNER_EFFECT_NAMES);
                                                        if (iSelectName7 != 0) {
                                                            boolean z8 = z4;
                                                            if (iSelectName7 == 1) {
                                                                strNextString5.getClass();
                                                                switch (strNextString5) {
                                                                    case "Distance":
                                                                        dropShadowEffectParser.distance = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, true);
                                                                        break;
                                                                    case "Opacity":
                                                                        dropShadowEffectParser.opacity = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, false);
                                                                        break;
                                                                    case "Direction":
                                                                        dropShadowEffectParser.direction = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, false);
                                                                        break;
                                                                    case "Shadow Color":
                                                                        dropShadowEffectParser.color = AnimatableValueParser.parseColor(jsonUtf8Reader, lottieComposition);
                                                                        break;
                                                                    case "Softness":
                                                                        dropShadowEffectParser.radius = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, true);
                                                                        break;
                                                                    default:
                                                                        jsonUtf8Reader.skipValue();
                                                                        break;
                                                                }
                                                            } else {
                                                                jsonUtf8Reader.skipName();
                                                                jsonUtf8Reader.skipValue();
                                                            }
                                                            z4 = z8;
                                                        } else {
                                                            strNextString5 = jsonUtf8Reader.nextString();
                                                        }
                                                    }
                                                    jsonUtf8Reader.endObject();
                                                }
                                                jsonUtf8Reader.endArray();
                                            }
                                        }
                                        z3 = z4;
                                        AnimatableColorValue animatableColorValue = dropShadowEffectParser.color;
                                        if (animatableColorValue == null || (animatableFloatValue = dropShadowEffectParser.opacity) == null || (animatableFloatValue2 = dropShadowEffectParser.direction) == null) {
                                            j5 = jNextInt2;
                                        } else {
                                            j5 = jNextInt2;
                                            AnimatableFloatValue animatableFloatValue8 = dropShadowEffectParser.distance;
                                            if (animatableFloatValue8 != null && (animatableFloatValue3 = dropShadowEffectParser.radius) != null) {
                                                DropShadowEffect dropShadowEffect2 = new DropShadowEffect();
                                                dropShadowEffect2.color = animatableColorValue;
                                                dropShadowEffect2.opacity = animatableFloatValue;
                                                dropShadowEffect2.direction = animatableFloatValue2;
                                                dropShadowEffect2.distance = animatableFloatValue8;
                                                dropShadowEffect2.radius = animatableFloatValue3;
                                                VarHandle.storeStoreFence();
                                                dropShadowEffect = dropShadowEffect2;
                                            }
                                        }
                                        dropShadowEffect = null;
                                    }
                                    z4 = z3;
                                    jNextInt2 = j5;
                                    i = 1;
                                }
                            } else if (iSelectName5 != i) {
                                jsonUtf8Reader.skipName();
                                jsonUtf8Reader.skipValue();
                            } else {
                                arrayList3.add(jsonUtf8Reader.nextString());
                            }
                            z3 = z4;
                            j5 = jNextInt2;
                            z4 = z3;
                            jNextInt2 = j5;
                            i = 1;
                        }
                        jsonUtf8Reader.endObject();
                        i = 1;
                    }
                    jsonUtf8Reader.endArray();
                    lottieComposition.addWarning("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fValueOf = f7;
                    strNextString2 = str6;
                    z4 = z4;
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    f3 = fValueOf;
                    str3 = strNextString2;
                    fNextDouble5 = (float) jsonUtf8Reader.nextDouble();
                    fValueOf = f3;
                    strNextString2 = str3;
                    break;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    f3 = fValueOf;
                    str3 = strNextString2;
                    fNextDouble6 = (float) jsonUtf8Reader.nextDouble();
                    fValueOf = f3;
                    strNextString2 = str3;
                    break;
                case 16:
                    f3 = fValueOf;
                    str3 = strNextString2;
                    fNextDouble3 = (float) (jsonUtf8Reader.nextDouble() * ((double) Utils.dpScale()));
                    fValueOf = f3;
                    strNextString2 = str3;
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    f3 = fValueOf;
                    str3 = strNextString2;
                    fNextDouble4 = (float) (jsonUtf8Reader.nextDouble() * ((double) Utils.dpScale()));
                    fValueOf = f3;
                    strNextString2 = str3;
                    break;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    f5 = fValueOf;
                    fNextDouble = (float) jsonUtf8Reader.nextDouble();
                    fValueOf = f5;
                    break;
                case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                    f5 = fValueOf;
                    fNextDouble2 = (float) jsonUtf8Reader.nextDouble();
                    fValueOf = f5;
                    break;
                case 20:
                    f5 = fValueOf;
                    animatableFloatValue4 = AnimatableValueParser.parseFloat(jsonUtf8Reader, lottieComposition, false);
                    fValueOf = f5;
                    break;
                case 21:
                    strNextString2 = jsonUtf8Reader.nextString();
                    break;
                case 22:
                    zNextBoolean = jsonUtf8Reader.nextBoolean();
                    break;
                case 23:
                    f5 = fValueOf;
                    z4 = jsonUtf8Reader.nextInt() == 1;
                    fValueOf = f5;
                    break;
                case 24:
                    int iNextInt5 = jsonUtf8Reader.nextInt();
                    if (iNextInt5 >= LBlendMode.values().length) {
                        f5 = fValueOf;
                        lottieComposition.addWarning("Unsupported Blend Mode: " + iNextInt5);
                        lBlendMode = lBlendMode;
                    } else {
                        f5 = fValueOf;
                        lBlendMode = LBlendMode.values()[iNextInt5];
                    }
                    fValueOf = f5;
                    break;
                default:
                    jsonUtf8Reader.skipName();
                    jsonUtf8Reader.skipValue();
                    f = fValueOf;
                    str2 = strNextString2;
                    z2 = z4;
                    j = jNextInt2;
                    j2 = jNextInt;
                    fValueOf = f;
                    strNextString2 = str2;
                    z4 = z2;
                    jNextInt2 = j;
                    jNextInt = j2;
                    break;
            }
        }
        Float f8 = fValueOf;
        String str7 = strNextString2;
        boolean z9 = z4;
        long j8 = jNextInt2;
        long j9 = jNextInt;
        jsonUtf8Reader.endObject();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble > 0.0f) {
            str = str7;
            z = z9;
            arrayList4.add(new Keyframe(lottieComposition, f8, f8, null, 0.0f, Float.valueOf(fNextDouble)));
        } else {
            str = str7;
            z = z9;
        }
        if (fNextDouble2 <= 0.0f) {
            fNextDouble2 = lottieComposition.endFrame;
        }
        arrayList4.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fNextDouble2)));
        arrayList4.add(new Keyframe(lottieComposition, f8, f8, null, fNextDouble2, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString3.endsWith(".ai") || "ai".equals(str)) {
            lottieComposition.addWarning("Convert your Illustrator layers to shape layers.");
        }
        if (z) {
            if (animatableTransform == null) {
                animatableTransform = new AnimatableTransform();
            }
            AnimatableTransform animatableTransform2 = animatableTransform;
            animatableTransform2.autoOrient = z;
            animatableTransform = animatableTransform2;
        }
        return new Layer(arrayList2, lottieComposition, strNextString3, j9, layerType, j8, strNextString, arrayList, animatableTransform, iDpScale, iDpScale2, color, fNextDouble5, fNextDouble6, fNextDouble3, fNextDouble4, animatableTextFrame, animatableTextProperties, arrayList4, matteType, animatableFloatValue4, zNextBoolean, blurEffect, dropShadowEffect, lBlendMode);
    }
}
