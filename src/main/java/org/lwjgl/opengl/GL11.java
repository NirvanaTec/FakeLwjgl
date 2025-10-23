package org.lwjgl.opengl;

import org.lwjgl.Wrapper;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public final class GL11 {

    public static String glGetString(int name) {
        Wrapper.tick("Nirvana GL11 glGetString {}", name);
        return "";
    }

    public static int glGetTexLevelParameteri(int target, int level, int pname) {
        Wrapper.tick("Nirvana GL11 glGetTexLevelParameteri {}, {}, {}", target, level, pname);
        return -1;
    }

    public static void glTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, IntBuffer pixels) {

    }

    public static void glTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, ByteBuffer pixels) {

    }

    public static void glClearColor(float red, float green, float blue, float alpha) {
        Wrapper.tick("Nirvana GL11 glClearColor {}, {}, {}, {}", red, green, blue, alpha);
    }

    public static int glGenTextures() {
        Wrapper.tick("Nirvana GL11 glGenTextures");
        return 0;
    }

    public static void glDisable(int cap) {
        Wrapper.tick("Nirvana GL11 glDisable {}", cap);
    }

    public static void glDeleteTextures(int texture) {
        Wrapper.tick("Nirvana GL11 glDeleteTextures {}", texture);
    }

    public static void glEnable(int cap) {
        Wrapper.tick("Nirvana GL11 glEnable {}", cap);
    }

    public static void glBindTexture(int target, int texture) {
        Wrapper.tick("Nirvana GL11 glBindTexture {}, {}", target, texture);
    }

    public static void glTexParameteri(int target, int pname, int param) {
        Wrapper.tick("Nirvana GL11 glTexParameteri {}, {}, {}", target, pname, param);
    }

    public static void glBlendFunc(int sfactor, int dfactor) {
        Wrapper.tick("Nirvana GL11 glBlendFunc {}, {}", sfactor, dfactor);
    }

    public static void glTexParameterf(int target, int pname, float param) {
        Wrapper.tick("Nirvana GL11 glTexParameterf {}, {}, {}", target, pname, param);
    }

    public static int glGetError() {
        Wrapper.tick("Nirvana GL11 glGetError");
        return 0;
    }


    public static void glTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, IntBuffer pixels) {
        Wrapper.tick("Nirvana GL11 glTexSubImage2D {}, {}, {}, {}, {}, {}, {}, {}, {}", target, level, xoffset, yoffset, width, height, format, type, pixels.toString());
    }

    public static void glClear(int mask) {
        Wrapper.tick("Nirvana GL11 glClear {}", mask);
    }

    public static void glDepthFunc(int func) {
        Wrapper.tick("Nirvana GL11 glDepthFunc {}", func);
    }

    public static void glAlphaFunc(int func, float ref) {
        Wrapper.tick("Nirvana GL11 glAlphaFunc {}, {}", func, ref);
    }

    public static void glViewport(int x, int y, int width, int height) {
        Wrapper.tick("Nirvana GL11 glViewport {}, {}, {}, {}", x, y, width, height);
    }

    public static void glMatrixMode(int mode) {
        Wrapper.tick("Nirvana GL11 glMatrixMode {}", mode);
    }

    public static void glLoadIdentity() {
        Wrapper.tick("Nirvana GL11 glLoadIdentity");
    }

    public static void glOrtho(double left, double right, double bottom, double top, double zNear, double zFar) {
        Wrapper.tick("Nirvana GL11 glOrtho {}, {}, {}, {}, {}, {}", left, right, bottom, top, zNear, zFar);
    }

    public static void glColor3ub(byte red, byte green, byte blue) {
        Wrapper.tick("Nirvana GL11 glColor3ub {}, {}, {}", red, green, blue);
    }

    public static void glBegin(int mode) {
        Wrapper.tick("Nirvana GL11 glBegin {}", mode);
    }

    public static void glTexCoord2f(float s, float t) {
        Wrapper.tick("Nirvana GL11 glTexCoord2f {}, {}", s, t);
    }

    public static void glPushMatrix() {
        Wrapper.tick("Nirvana GL11 glPushMatrix");
    }

    public static void glVertex2f(float x, float y) {
        Wrapper.tick("Nirvana GL11 glVertex2f {}, {}", x, y);
    }

    public static void glEnd() {
        Wrapper.tick("Nirvana GL11 glEnd");
    }

    public static void glTranslatef(float x, float y, float z) {
        Wrapper.tick("Nirvana GL11 glTranslatef {}, {}, {}", x, y, z);
    }

    public static int glGenLists(int range) {
        Wrapper.tick("Nirvana GL11 glGenLists {}", range);
        return 1;
    }

    public static void glScalef(float x, float y, float z) {
        Wrapper.tick("Nirvana GL11 glScalef {}, {}, {}", x, y, z);
    }

    public static void glNewList(int list, int mode) {
        Wrapper.tick("Nirvana GL11 glNewList {}, {}", list, mode);
    }

    public static void glColor4f(float red, float green, float blue, float alpha) {
        Wrapper.tick("Nirvana GL11 glColor4f {}, {}, {}, {}", red, green, blue, alpha);
    }

    public static void glVertexPointer(int size, int type, int stride, ByteBuffer pointer) {
        Wrapper.tick("Nirvana GL11 glVertexPointer {}, {}, {}, {}", size, type, stride, pointer.toString());
    }

    public static void glVertex3f(float x, float y, float z) {
        Wrapper.tick("Nirvana GL11 glVertex3f {}, {}, {}", x, y, z);
    }

    public static void glPopMatrix() {
        Wrapper.tick("Nirvana GL11 glPopMatrix");
    }

    public static void glEnableClientState(int cap) {
        Wrapper.tick("Nirvana GL11 glEnableClientState {}", cap);
    }

    public static void glDrawArrays(int mode, int first, int count) {
        Wrapper.tick("Nirvana GL11 glDrawArrays {}, {}, {}", mode, first, count);
    }

    public static void glDisableClientState(int cap) {
        Wrapper.tick("Nirvana GL11 glDisableClientState {}", cap);
    }

    public static void glEndList() {
        Wrapper.tick("Nirvana GL11 glEndList");
    }

    public static void glMultMatrix(FloatBuffer m) {
        Wrapper.tick("Nirvana GL11 glMultMatrix {}", m);
    }

    public static void glRotatef(float angle, float x, float y, float z) {
        Wrapper.tick("Nirvana GL11 glRotatef {}, {}, {}, {}", angle, x, y, z);
    }

    public static void glDepthMask(boolean flag) {
        Wrapper.tick("Nirvana GL11 glDepthMask {}", flag);
    }

    public static void glTexCoordPointer(int size, int type, int stride, ByteBuffer pointer) {
        Wrapper.tick("Nirvana GL11 glTexCoordPointer {}, {}, {}, {}", size, type, stride, pointer.toString());
    }

    public static void glColorPointer(int size, int type, int stride, ByteBuffer pointer) {
        Wrapper.tick("Nirvana GL11 glColorPointer {}, {}, {}, {}", size, type, stride, pointer.toString());
    }

    public static void glColorMask(boolean red, boolean green, boolean blue, boolean alpha) {
        Wrapper.tick("Nirvana GL11 glColorMask {}, {}, {}, {}", red, green, blue, alpha);
    }

    public static void glCopyTexSubImage2D(int target, int level, int xoffset, int yoffset, int x, int y, int width, int height) {
        Wrapper.tick("Nirvana GL11 glCopyTexSubImage2D {}, {}, {}, {}, {}, {}, {}, {}", target, level, xoffset, yoffset, x, y, width, height);
    }

    public static void glShadeModel(int mode) {
        Wrapper.tick("Nirvana GL11 glShadeModel {}", mode);
    }

    public static int glGetInteger(int pname) {
        Wrapper.tick("Nirvana GL11 glGetInteger {}", pname);
        return 0;
    }

    public static void glGetInteger(int pname, IntBuffer params) {
        Wrapper.tick("Nirvana GL11 glGetInteger[IntBuffer] {} {}", pname, params.toString());

    }

    public static void glGetFloat(int pname, FloatBuffer params) {
        Wrapper.tick("Nirvana GL11 glGetFloat {} {}", pname, params.toString());
    }

    public static void glFog(int pname, FloatBuffer params) {
        Wrapper.tick("Nirvana GL11 glFog {} {}", pname, params.toString());
    }

    public static void glNormal3f(float nx, float ny, float nz) {
        Wrapper.tick("Nirvana GL11 glNormal3f {}, {}, {}", nx, ny, nz);
    }

    public static void glFogi(int pname, int param) {
        Wrapper.tick("Nirvana GL11 glFogi {}, {}", pname, param);
    }

    public static void glFogf(int pname, float param) {
        Wrapper.tick("Nirvana GL11 glFogf {}, {}", pname, param);
    }

    public static void glColorMaterial(int face, int mode) {
        Wrapper.tick("Nirvana GL11 glColorMaterial {}, {}", face, mode);
    }

    public static void glCallList(int list) {
        Wrapper.tick("Nirvana GL11 glCallList {}", list);
    }

    public static void glNormalPointer(int type, int stride, ByteBuffer pointer) {
        Wrapper.tick("Nirvana GL11 glNormalPointer {}, {}, {}", type, stride, pointer.toString());
    }

    public static void glLight(int light, int pname, FloatBuffer params) {
        Wrapper.tick("Nirvana GL11 glLight {} {}, {}", light, pname, params.toString());
    }

    public static void glLightModel(int pname, FloatBuffer params) {
        Wrapper.tick("Nirvana GL11 glLightModel {} {}", pname, params.toString());
    }

    public static void glPolygonOffset(float factor, float units) {
        Wrapper.tick("Nirvana GL11 glPolygonOffset {}, {}", factor, units);
    }

    public static void glLineWidth(float width) {
        Wrapper.tick("Nirvana GL11 glLineWidth {}", width);
    }

    public static void glDeleteLists(int list, int range) {
        Wrapper.tick("Nirvana GL11 glDeleteLists {} {}", list, range);
    }

}
