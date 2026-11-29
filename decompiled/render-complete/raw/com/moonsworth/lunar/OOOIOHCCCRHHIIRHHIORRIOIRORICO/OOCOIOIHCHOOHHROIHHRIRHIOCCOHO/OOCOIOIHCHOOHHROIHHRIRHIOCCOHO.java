/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.glfw.GLFW
 *  org.lwjgl.glfw.GLFWImage
 */
package com.moonsworth.lunar.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.util.function.Supplier;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final DoubleBuffer RIHOICIRHOHOIICOICCHIOOCCIOCOR = BufferUtils.createDoubleBuffer((int)1);
    private long RCICHHOCHCHHOIOCOHHCHRRHRHHCHO = -1L;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    @Override
    public boolean ORRHOCCIOCCOHRHRRCRHRCROROCIOI(int n) {
        int n2 = GLFW.glfwGetMouseButton((long)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getWindowId(), (int)n);
        return n2 == 1;
    }

    @Override
    public int getX() {
        GLFW.glfwGetCursorPos((long)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getWindowId(), (DoubleBuffer)RIHOICIRHOHOIICOICCHIOOCCIOCOR, null);
        return (int)RIHOICIRHOHOIICOICCHIOOCCIOCOR.get(0);
    }

    @Override
    public int getY() {
        GLFW.glfwGetCursorPos((long)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getWindowId(), null, (DoubleBuffer)RIHOICIRHOHOIICOICCHIOOCCIOCOR);
        return (int)RIHOICIRHOHOIICOICCHIOOCCIOCOR.get(0);
    }

    public Long CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, Supplier<BufferedImage> supplier, int n2, int n3) {
        return switch (n) {
            case 0 -> GLFW.glfwCreateStandardCursor((int)212994);
            case 1 -> GLFW.glfwCreateStandardCursor((int)221187);
            case 2 -> GLFW.glfwCreateStandardCursor((int)221186);
            case 3 -> GLFW.glfwCreateStandardCursor((int)221188);
            case 4 -> GLFW.glfwCreateStandardCursor((int)221189);
            case 5 -> GLFW.glfwCreateStandardCursor((int)221190);
            default -> {
                BufferedImage var5_5 = supplier.get();
                if (var5_5 == null) {
                    yield null;
                }
                ByteBuffer var6_6 = BufferUtils.createByteBuffer((int)(4 * var5_5.getWidth() * var5_5.getHeight()));
                for (int var7_7 = 0; var7_7 < var5_5.getWidth(); ++var7_7) {
                    for (int var8_9 = 0; var8_9 < var5_5.getHeight(); ++var8_9) {
                        var6_6.putInt(var5_5.getRGB(var7_7, var5_5.getHeight() - 1 - var8_9));
                    }
                }
                var6_6.flip();
                GLFWImage var7_8 = GLFWImage.create().width(var5_5.getWidth()).height(var5_5.getHeight()).pixels(var6_6);
                yield GLFW.glfwCreateCursor((GLFWImage)var7_8, (int)n2, (int)n3);
            }
        };
    }

    @Override
    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Object object) {
        GLFW.glfwSetCursor((long)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getWindowId(), (long)((Long)object));
    }

    @Override
    public void CROHHRIOOOCOHICIORIRIHHRIRHRHC() {
        if (this.RCICHHOCHCHHOIOCOHHCHRRHRHHCHO == -1L) {
            this.RCICHHOCHCHHOIOCOHHCHRRHRHHCHO = GLFW.glfwCreateStandardCursor((int)221185);
        }
        GLFW.glfwSetCursor((long)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getWindowId(), (long)this.RCICHHOCHCHHOIOCOHHCHRRHRHHCHO);
    }

    public /* synthetic */ Object CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, Supplier supplier, int n2, int n3) {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(n, supplier, n2, n3);
    }

    static {
    }
}

