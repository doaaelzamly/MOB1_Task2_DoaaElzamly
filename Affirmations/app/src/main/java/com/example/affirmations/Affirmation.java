package com.example.affirmations;

public class Affirmation {

    private final int TextId;
    private final int ImageId;

    public Affirmation(int textId, int imageId) {
        TextId = textId;
        ImageId = imageId;
    }

    public int getTextId() {
        return TextId;
    }

    public int getImageId() {
        return ImageId;
    }
}
