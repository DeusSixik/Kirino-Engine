package com.cleanroommc.kirino.ecs;

import com.google.common.base.Preconditions;

final class ArrayValues implements PrimitiveValues {

    private final Object[] values;

    public ArrayValues(Object[] values) {
        this.values = Preconditions.checkNotNull(values);
    }

    @Override
    public byte getByte(int column, int row) {
        return (byte) values[column];
    }

    @Override
    public void setByte(int column, int row, byte value) {
        values[column] = value;
    }

    @Override
    public short getShort(int column, int row) {
        return (short) values[column];
    }

    @Override
    public void setShort(int column, int row, short value) {
        values[column] = value;
    }

    @Override
    public int getInt(int column, int row) {
        return (int) values[column];
    }

    @Override
    public void setInt(int column, int row, int value) {
        values[column] = value;
    }

    @Override
    public long getLong(int column, int row) {
        return (long) values[column];
    }

    @Override
    public void setLong(int column, int row, long value) {
        values[column] = value;
    }

    @Override
    public float getFloat(int column, int row) {
        return (float) values[column];
    }

    @Override
    public void setFloat(int column, int row, float value) {
        values[column] = value;
    }

    @Override
    public double getDouble(int column, int row) {
        return (double) values[column];
    }

    @Override
    public void setDouble(int column, int row, double value) {
        values[column] = value;
    }

    @Override
    public boolean getBool(int column, int row) {
        return (boolean) values[column];
    }

    @Override
    public void setBool(int column, int row, boolean value) {
        values[column] = value;
    }
}
