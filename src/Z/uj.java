package Z;

import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlinx.serialization.KSerializer;
import ni.shikatu.kotlinx.serialization.UnknownFieldException;
import ni.shikatu.kotlinx.serialization.descriptors.SerialDescriptor;
import ni.shikatu.kotlinx.serialization.encoding.CompositeDecoder;
import ni.shikatu.kotlinx.serialization.encoding.CompositeEncoder;
import ni.shikatu.kotlinx.serialization.encoding.Decoder;
import ni.shikatu.kotlinx.serialization.encoding.Encoder;
import ni.shikatu.kotlinx.serialization.internal.BooleanSerializer;
import ni.shikatu.kotlinx.serialization.internal.GeneratedSerializer;
import ni.shikatu.kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ni.shikatu.kotlinx.serialization.internal.StringSerializer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final  class uj implements GeneratedSerializer {
    public static final uj a;
    public static final PluginGeneratedSerialDescriptor b;

    static {
        uj ujVar = new uj();
        a = ujVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.windukk.mod.uihide.UiHideRule", ujVar, 6);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("version", false);
        pluginGeneratedSerialDescriptor.addElement("path", true);
        pluginGeneratedSerialDescriptor.addElement("enabled", true);
        b = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, BooleanSerializer.INSTANCE};
    }

    public final Object deserialize(Decoder decoder) {
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        boolean z;
        String str5;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = b;
        CompositeDecoder beginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (beginStructure.decodeSequentially()) {
            str = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
            String decodeStringElement = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 1);
            String decodeStringElement2 = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 2);
            String decodeStringElement3 = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 3);
            String decodeStringElement4 = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 4);
            z = beginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 5);
            str2 = decodeStringElement3;
            str5 = decodeStringElement4;
            str3 = decodeStringElement2;
            str4 = decodeStringElement;
            i = 63;
        } else {
            str = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            boolean z2 = true;
            boolean z3 = false;
            int i2 = 0;
            while (z2) {
                int decodeElementIndex = beginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z2 = false;
                    case 0:
                        str = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                        i2 |= 1;
                    case 1:
                        str9 = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 1);
                        i2 |= 2;
                    case 2:
                        str8 = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 2);
                        i2 |= 4;
                    case 3:
                        str6 = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 3);
                        i2 |= 8;
                    case 4:
                        str7 = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 4);
                        i2 |= 16;
                    case 5:
                        z3 = beginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 5);
                        i2 |= 32;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            int i3 = i2;
            str2 = str6;
            i = i3;
            String str10 = str9;
            str3 = str8;
            str4 = str10;
            z = z3;
            str5 = str7;
        }
        String str11 = str;
        beginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new wj(i, str11, str4, str3, str2, str5, z);
    }

    public final SerialDescriptor getDescriptor() {
        return b;
    }

    public final void serialize(Encoder encoder, Object obj) {
        wj wjVar = (wj) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = b;
        CompositeEncoder beginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        beginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 0, wjVar.a);
        beginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 1, wjVar.b);
        beginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 2, wjVar.c);
        beginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 3, wjVar.d);
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || !Intrinsics.areEqual(wjVar.e, "")) {
            beginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 4, wjVar.e);
        }
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || !wjVar.f) {
            beginStructure.encodeBooleanElement(pluginGeneratedSerialDescriptor, 5, wjVar.f);
        }
        beginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
